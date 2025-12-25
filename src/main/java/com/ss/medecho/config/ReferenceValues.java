package com.ss.medecho.config;

import java.util.Map;

public class ReferenceValues {

    public Map<String, Range> ranges;
    public Map<String, MaxLimit> max_limits;
    public Map<String, MinLimit> min_limits;

    public Map<String, Range> valve_velocities;
    public Map<String, Range> normal_valve_area;

    public Categories categories;
    public Stenosis stenosis;
    public Carotid carotid;

    public static class Range {
        public Double min;
        public Double max;
        public String unit;
    }

    public static class MaxLimit {
        public Double max;
        public String unit;
    }

    public static class MinLimit {
        public Double min;
        public String unit;
    }

    // ---------------- Categories ----------------
    public static class Categories {
        public EePrime ee_prime;
        public Gls gls;
        public Tapse tapse_mm;
    }

    public static class EePrime {
        public Double normal_max;
        public Double borderline_max;
        public String unit;
    }

    public static class Gls {
        public Double normal_min;
        public Double normal_max;
        public String unit;
    }

    public static class Tapse {
        public Double borderline_min;
        public Double normal_min;
        public String unit;
    }

    // ---------------- Stenosis ----------------
    public static class Stenosis {
        public AorticStenosis aortic_stenosis;
        public PulmonicStenosis pulmonic_stenosis;
        public MitralStenosis mitral_stenosis;
        public TricuspidStenosis tricuspid_stenosis;
    }

    public static class AorticStenosis {
        public Thresholds vmax;
    }

    public static class PulmonicStenosis {
        public GradientThresholds peak_gradient;
    }

    public static class MitralStenosis {
        public MeanGradientThresholds mean_gradient;
        public ValveAreaThresholds valve_area;
        public PhtThresholds pht;
    }

    public static class TricuspidStenosis {
        public MeanGradientThresholds mean_gradient;
        public ValveAreaSevereThresholds valve_area;
    }

    public static class Thresholds {
        public Double normal_max;
        public Double moderate_max;
        public Double severe_min;
        public String unit;
    }

    public static class GradientThresholds {
        public Double mild_min;
        public Double moderate_min;
        public Double severe_min;
        public String unit;
    }

    public static class MeanGradientThresholds {
        public Double mild_max;
        public Double moderate_max;
        public Double severe_min;
        public String unit;
    }

    public static class ValveAreaThresholds {
        public Double normal_min;
        public Double mild_min;
        public Double moderate_min;
        public Double severe_max;
        public String unit;
    }

    public static class ValveAreaSevereThresholds {
        public Double normal_min;
        public Double normal_max;
        public Double severe_max;
        public String unit;
    }

    public static class PhtThresholds {
        public Double normal_min;
        public Double normal_max;
        public Double gray_min;
        public Double gray_max;
        public Double mild_min;
        public Double mild_max;
        public Double moderate_min;
        public Double moderate_max;
        public Double severe_min;
        public String unit;
    }

    // ---------------- Carotid ----------------
    public static class Carotid {
        public CarotidNormal normal;
        public CarotidModerate moderate;
        public CarotidSevere severe;
        public CarotidOcclusion occlusion;
    }

    public static class CarotidNormal {
        public Double psv_max;
        public Double edv_max;
        public Double ratio_max;
    }

    public static class CarotidModerate {
        public Double psv_min;
        public Double psv_max;
        public Double edv_min;
        public Double edv_max;
        public Double ratio_min;
        public Double ratio_max;
    }

    public static class CarotidSevere {
        public Double psv_min;
        public Double edv_min;
        public Double ratio_min;
    }

    public static class CarotidOcclusion {
        public Double psv_max;
        public Double edv_max;
    }
}
