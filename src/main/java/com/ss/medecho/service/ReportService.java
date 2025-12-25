package com.ss.medecho.service;

import com.ss.medecho.config.ReferenceValues;
import com.ss.medecho.model.ReportRequest;
import com.ss.medecho.model.ReportResult;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class ReportService {

    private final ReferenceValues refs;

    public ReportService(ReferenceValues refs) {
        this.refs = refs;
    }

    public ReportResult evaluate(ReportRequest r) {

        ReportResult out = new ReportResult();
        out.setRequest(r);

        // ============================================================
        // 1) COMPUTED METRICS (write-back so later flagging uses them)
        // ============================================================

        if (r.getLvidd() != null && r.getLvids() != null && r.getLvidd() != 0 && r.getFs() == null) {
            double fs = (r.getLvidd() - r.getLvids()) / r.getLvidd() * 100.0;
            double v = round(fs);
            r.setFs(v);
            out.getComputed().put("FS% (computed)", v);
        }

        if (r.getMvE() != null && r.getMvA() != null && r.getMvEaRatio() == null) {
            double ea = (r.getMvA() == 0) ? 0.0 : (r.getMvE() / r.getMvA());
            double v = round(ea);
            r.setMvEaRatio(v);
            out.getComputed().put("MV E/A (computed)", v);
        }

        if (r.getMvPhtMs() != null && r.getMvPhtMs() != 0 && r.getMvAreaByPht() == null) {
            // NOTE: formula constant 220 should ideally be in YAML as a constant if you want 0 hardcode.
            // If you want, we can move it to YAML (e.g. refs.constants.mv_pht_factor).
            double mva = 220.0 / r.getMvPhtMs();
            double v = round(mva);
            r.setMvAreaByPht(v);
            out.getComputed().put("MV Area by PHT (computed)", v);
        }

        // ============================================================
        // 2) RANGE FLAGS (all from YAML)
        // ============================================================

        flagYamlRange(out, "IVSd", r.getIvsd(), "ivsd");
        flagYamlRange(out, "LVIDd", r.getLvidd(), "lvidd");
        flagYamlRange(out, "LVPWd", r.getLvpwd(), "lvpwd");
        flagYamlRange(out, "IVSs", r.getIvss(), "ivss");
        flagYamlRange(out, "LVIDs", r.getLvids(), "lvids");
        flagYamlRange(out, "LVPWs", r.getLvpws(), "lvpws");

        flagYamlRange(out, "FS%", r.getFs(), "fs");
        flagYamlRange(out, "EF%", r.getEf(), "ef");

        flagYamlRange(out, "LV Mass (g)", r.getLvMass(), "lv_mass");
        flagYamlRange(out, "LV Mass Index (g/m²)", r.getLvMassIndex(), "lv_mass_index");

        flagYamlMax(out, "LA Diameter (cm)", r.getLaDiameter(), "la_diameter");

        flagYamlRange(out, "LV EDV (ml)", r.getLvEdv(), "lv_edv");
        flagYamlRange(out, "LV ESV (ml)", r.getLvEsv(), "lv_esv");
        flagYamlRange(out, "LV EDV Index (ml/m²)", r.getLvEdvIndex(), "lv_edv_index");
        flagYamlRange(out, "LV ESV Index (ml/m²)", r.getLvEsvIndex(), "lv_esv_index");

        flagYamlRange(out, "RVD (mm)", r.getRvdMm(), "rvd_mm");
        flagYamlRange(out, "Aortic Root (mm)", r.getAorticRootMm(), "aortic_root_mm");
        flagYamlMax(out, "LA/Ao Ratio", r.getLaAoRatio(), "la_ao_ratio");
        flagYamlMax(out, "RMT", r.getRmtValue(), "rmt");
        flagYamlRange(out, "Stroke Volume (ml)", r.getStrokeVolume(), "stroke_volume");

        // ============================================================
        // 3) DOPPLER / DIASTOLIC (all from YAML)
        // ============================================================

        flagYamlRangeFromMap(out, "MV E (m/s)", r.getMvE(), refs.valve_velocities, "mv");
        flagYamlRange(out, "MV A (m/s)", r.getMvA(), "mv_a");

        flagYamlRange(out, "MV E/A", r.getMvEaRatio(), "mv_ea");

        flagYamlMax(out, "MV PHT (ms)", r.getMvPhtMs(), "mv_pht");
        flagYamlRangeFromMap(out, "MV Area (PHT) (cm²)", r.getMvAreaByPht(), refs.normal_valve_area, "mv");
        flagYamlMax(out, "MV Mean PG (mmHg)", r.getMvMeanPg(), "mv_mean_pg");
        flagYamlMin(out, "MVA (continuity) (cm²)", r.getMvAreaByContEq(), "mv_area_continuity");

        flagYamlRange(out, "PV Vmax (m/s)", r.getPvVmax(), "pv_vmax");
        flagYamlMax(out, "PV PG (mmHg)", r.getPvPg(), "pv_pg");

        flagYamlRangeFromMap(out, "TV Vmax (m/s)", r.getTvVmax(), refs.valve_velocities, "tv");
        flagYamlMax(out, "TV PG (mmHg)", r.getTvPg(), "tv_pg");
        flagYamlRangeFromMap(out, "TV Area (cm²)", r.getTvArea(), refs.normal_valve_area, "tv");

        flagYamlRange(out, "E/A", r.getEaRatio(), "ea_ratio");
        flagYamlRange(out, "Deceleration Time (ms)", r.getDecelTimeMs(), "decel_time");
        flagYamlRange(out, "IVRT (ms)", r.getIvrtMs(), "ivrt");

        // E/e′ category (YAML)
        if (r.getEePrimeRatio() != null
                && refs.categories != null
                && refs.categories.ee_prime != null) {

            double v = r.getEePrimeRatio();
            double normalMax = refs.categories.ee_prime.normal_max;
            double borderlineMax = refs.categories.ee_prime.borderline_max;

            String cat = v < normalMax ? "Normal" : (v <= borderlineMax ? "Borderline" : "Elevated");
            out.getFlags().put("E/e′", cat + " (" + v + ")");
        }

        // GLS category (YAML)
        if (r.getGls() != null
                && refs.categories != null
                && refs.categories.gls != null) {

            double gls = r.getGls();
            double nMin = refs.categories.gls.normal_min;
            double nMax = refs.categories.gls.normal_max;

            String cat = (gls >= nMin && gls <= nMax) ? "Normal" : "Abnormal";
            out.getFlags().put("GLS", cat + " (" + gls + "%)");
        }

        // TAPSE category (YAML)
        if (r.getTapseMm() != null
                && refs.categories != null
                && refs.categories.tapse_mm != null) {

            double t = r.getTapseMm();
            double borderlineMin = refs.categories.tapse_mm.borderline_min;
            double normalMin = refs.categories.tapse_mm.normal_min;

            String cat = (t >= normalMin) ? "Normal" : (t < borderlineMin ? "RV Dysfunction" : "Borderline");
            out.getFlags().put("TAPSE", cat + " (" + t + " mm)");
        }

        // ============================================================
        // 3.1) STENOSIS SEVERITY (YAML)
        // ============================================================

        out.getFlags().put("Mitral Stenosis (severity)", gradeMitralStenosis(r));

        if (refs.stenosis != null
                && refs.stenosis.pulmonic_stenosis != null
                && refs.stenosis.pulmonic_stenosis.peak_gradient != null) {

            out.getFlags().put(
                    "Pulmonic Stenosis (by PG)",
                    gradePeakGradient(r.getPvPg(), refs.stenosis.pulmonic_stenosis.peak_gradient)
            );
        }

        // Tricuspid stenosis block (only if you added it in YAML + ReferenceValues)
        if (refs.stenosis != null && refs.stenosis.tricuspid_stenosis != null) {

            ReferenceValues.TricuspidStenosis ts = refs.stenosis.tricuspid_stenosis;

            if (ts.mean_gradient != null && r.getTvPg() != null) {
                out.getFlags().put(
                        "Tricuspid Stenosis (by Mean PG)",
                        gradeMeanGradient(r.getTvPg(), ts.mean_gradient)
                );
            }

            if (ts.valve_area != null && r.getTvArea() != null) {
                out.getFlags().put(
                        "Tricuspid Stenosis (by Valve Area)",
                        gradeValveAreaTS(r.getTvArea(), ts.valve_area)
                );
            }
        }

        // ============================================================
        // 4) CAROTID DOPPLER (YAML)
        // ============================================================

        carotid(out, "Right",
                r.getRight().getIcaPsv(),
                r.getRight().getIcaEdv(),
                r.getRight().getIcaCcaRatio());

        carotid(out, "Left",
                r.getLeft().getIcaPsv(),
                r.getLeft().getIcaEdv(),
                r.getLeft().getIcaCcaRatio());

        // ============================================================
        // 5) PATIENT BIO DATA
        // ============================================================
        Map<String, Object> p = new LinkedHashMap<>();
        p.put("name", r.getName());
        p.put("age", r.getAge());
        p.put("sex", r.getSex());
        p.put("weightKg", r.getWeightKg());
        p.put("heightCm", r.getHeightCm());
        p.put("bmi", round(r.getBmi()));
        out.setPatient(p);

        // ============================================================
        // 6) SUMMARY
        // ============================================================
        out.setSummary(
                "Patient: " + nullSafe(r.getName()) +
                        " | Age: " + nullSafe(r.getAge()) +
                        " | Sex: " + nullSafe(r.getSex())
        );

        return out;
    }

    // -------------------- YAML flag helpers --------------------

    private void flagYamlRange(ReportResult out, String key, Double v, String yamlKey) {
        if (refs == null || refs.ranges == null) return;
        ReferenceValues.Range range = refs.ranges.get(yamlKey);
        if (range == null) return;
        flagRange(out, key, v, range.min, range.max);
    }

    private void flagYamlRangeFromMap(ReportResult out, String key, Double v,
                                      Map<String, ReferenceValues.Range> map, String yamlKey) {
        if (map == null) return;
        ReferenceValues.Range range = map.get(yamlKey);
        if (range == null) return;
        flagRange(out, key, v, range.min, range.max);
    }

    private void flagYamlMax(ReportResult out, String key, Double v, String yamlKey) {
        if (refs == null || refs.max_limits == null) return;
        ReferenceValues.MaxLimit lim = refs.max_limits.get(yamlKey);
        if (lim == null) return;
        flagMax(out, key, v, lim.max);
    }

    private void flagYamlMin(ReportResult out, String key, Double v, String yamlKey) {
        if (refs == null || refs.min_limits == null) return;
        ReferenceValues.MinLimit lim = refs.min_limits.get(yamlKey);
        if (lim == null) return;
        flagMin(out, key, v, lim.min);
    }

    // -------------------- Stenosis grading (YAML) --------------------

    private String gradePeakGradient(Double pg, ReferenceValues.GradientThresholds t) {
        if (pg == null || t == null) return "—";
        if (pg < t.mild_min) return "Normal (" + pg + ")";
        if (pg < t.moderate_min) return "Mild (" + pg + ")";
        if (pg < t.severe_min) return "Moderate (" + pg + ")";
        return "Severe (" + pg + ")";
    }

    private String gradeMeanGradient(Double mg, ReferenceValues.MeanGradientThresholds t) {
        if (mg == null || t == null) return "—";
        if (mg <= t.mild_max) return "Mild (" + mg + ")";
        if (mg <= t.moderate_max) return "Moderate (" + mg + ")";
        return "Severe (" + mg + ")";
    }

    private String gradeValveAreaTS(Double area, ReferenceValues.ValveAreaSevereThresholds t) {
        if (area == null || t == null) return "—";
        if (area >= t.normal_min && area <= t.normal_max) return "Normal (" + area + ")";
        if (area <= t.severe_max) return "Severe (" + area + ")";
        return "Abnormal (" + area + ")";
    }

    private String gradeMitralStenosis(ReportRequest r) {
        if (refs == null || refs.stenosis == null || refs.stenosis.mitral_stenosis == null) return "—";

        ReferenceValues.MitralStenosis ms = refs.stenosis.mitral_stenosis;

        String gMean = "—";
        if (r.getMvMeanPg() != null && ms.mean_gradient != null) {
            double mean = r.getMvMeanPg();
            if (mean <= ms.mean_gradient.mild_max) gMean = "Mild";
            else if (mean <= ms.mean_gradient.moderate_max) gMean = "Moderate";
            else gMean = "Severe";
            gMean += " (" + mean + ")";
        }

        String gArea = "—";
        if (r.getMvAreaByPht() != null && ms.valve_area != null) {
            double a = r.getMvAreaByPht();
            if (a >= ms.valve_area.normal_min) gArea = "Normal";
            else if (a >= ms.valve_area.mild_min) gArea = "Mild";
            else if (a >= ms.valve_area.moderate_min) gArea = "Moderate";
            else gArea = "Severe";
            gArea += " (" + a + ")";
        }

        String gPht = "—";
        if (r.getMvPhtMs() != null && ms.pht != null) {
            double pht = r.getMvPhtMs();
            if (pht >= ms.pht.normal_min && pht <= ms.pht.normal_max) gPht = "Normal";
            else if (pht >= ms.pht.gray_min && pht <= ms.pht.gray_max) gPht = "Gray";
            else if (pht >= ms.pht.mild_min && pht < ms.pht.mild_max) gPht = "Mild";
            else if (pht >= ms.pht.moderate_min && pht <= ms.pht.moderate_max) gPht = "Moderate";
            else if (pht >= ms.pht.severe_min) gPht = "Severe";
            else gPht = "Abnormal";
            gPht += " (" + pht + ")";
        }

        return "MeanPG=" + gMean + ", MVA=" + gArea + ", PHT=" + gPht;
    }

    // -------------------- Carotid (YAML) --------------------
    private void carotid(ReportResult out, String side, Double psv, Double edv, Double ratio) {

        if (psv == null || edv == null || ratio == null || refs == null || refs.carotid == null) {
            out.getCarotidInterpretation().put(side, "—");
            return;
        }

        ReferenceValues.CarotidNormal n = refs.carotid.normal;
        ReferenceValues.CarotidModerate m = refs.carotid.moderate;
        ReferenceValues.CarotidSevere s = refs.carotid.severe;
        ReferenceValues.CarotidOcclusion o = refs.carotid.occlusion;

        if (n == null || m == null || s == null || o == null) {
            out.getCarotidInterpretation().put(side, "—");
            return;
        }

        String result;

        if (psv < n.psv_max && edv < n.edv_max && ratio < n.ratio_max) {
            result = "Normal (No significant stenosis)";
        } else if (psv >= m.psv_min && psv <= m.psv_max
                && edv >= m.edv_min && edv <= m.edv_max
                && ratio >= m.ratio_min && ratio <= m.ratio_max) {
            result = "Moderate (50–69%) stenosis";
        } else if (psv > s.psv_min && edv > s.edv_min && ratio > s.ratio_min) {
            result = "Severe (≥70%) stenosis";
        } else if (psv <= o.psv_max && edv <= o.edv_max) {
            result = "Complete occlusion";
        } else {
            result = "Indeterminate";
        }

        out.getCarotidInterpretation().put(side, result);
    }

    // -------------------- Low/High helpers --------------------

    private void flagRange(ReportResult out, String key, Double v, double lo, double hi) {
        if (v == null) return;
        if (v >= lo && v <= hi) out.getFlags().put(key, "Normal");
        else out.getFlags().put(key, v < lo ? "Low (" + v + ")" : "High (" + v + ")");
    }

    private void flagMax(ReportResult out, String key, Double v, double max) {
        if (v == null) return;
        out.getFlags().put(key, v <= max ? "Normal" : "High (" + v + ")");
    }

    private void flagMin(ReportResult out, String key, Double v, double min) {
        if (v == null) return;
        out.getFlags().put(key, v >= min ? "Normal" : "Low (" + v + ")");
    }

    private double round(double x) {
        return Math.round(x * 100.0) / 100.0;
    }

    private String nullSafe(Object o) {
        return (o == null) ? "—" : o.toString();
    }
}
