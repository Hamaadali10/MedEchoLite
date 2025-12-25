package com.ss.medecho.model;

import jakarta.validation.constraints.*;

public class ReportRequest {

    // ----------------------
    // Patient Info
    // ----------------------
    @Size(max = 200, message = "Name too long")
    private String name;

    @Min(value = 0, message = "Age must be >= 0")
    @Max(value = 150, message = "Age must be <= 150")
    private Integer age;

    @Size(max = 20, message = "Sex too long")
    private String sex;

    @DecimalMin(value = "0.0", inclusive = true, message = "Weight must be >= 0")
    @DecimalMax(value = "400.0", inclusive = true, message = "Weight too high")
    private Double weightKg;

    @DecimalMin(value = "0.0", inclusive = true, message = "Height must be >= 0")
    @DecimalMax(value = "300.0", inclusive = true, message = "Height too high")
    private Double heightCm;

    // ----------------------
    // M-Mode / LV / LA
    // ----------------------
    private Double ivsd;
    private Double lvidd;
    private Double lvpwd;
    private Double ivss;
    private Double lvids;
    private Double lvpws;

    private Double fs;
    private Double ef;

    private Double lvMass;
    private Double lvMassIndex;

    private Double laDiameter;
    private Double lvEdv;
    private Double lvEsv;
    private Double lvEdvIndex;
    private Double lvEsvIndex;

    private Double rvdMm;
    private Double aorticRootMm;
    private Double laAoRatio;
    private Double rmtValue;
    private Double strokeVolume;

    // ----------------------
    // Doppler
    // ----------------------
    private Double mvE;
    private Double mvA;
    private Double mvEaRatio;
    private Double mvPhtMs;
    private Double mvAreaByPht;
    private Double mvMeanPg;
    private Double mvAreaByContEq;

    private Double pvVmax;
    private Double pvPg;

    private Double tvVmax;
    private Double tvPg;
    private Double tvArea;

    // ----------------------
    // Diastolic / Other
    // ----------------------
    private Double eaRatio;
    private Double eePrimeRatio;
    private Double decelTimeMs;
    private Double ivrtMs;

    private Double gls;
    private Double tapseMm;

    // ----------------------
    // Carotid (nested)
    // ----------------------
    public static class CarotidSide {
        private String side;
        private Double icaPsv;
        private Double icaEdv;
        private Double icaCcaRatio;

        private Double intimaMedia;
        private String findings;
        private Double ccaPsv;
        private Double ecaPsv;
        private String vertebralFlow;
        private String waveform;

        public String getSide() { return side; }
        public void setSide(String side) { this.side = side; }

        public Double getIcaPsv() { return icaPsv; }
        public void setIcaPsv(Double icaPsv) { this.icaPsv = icaPsv; }

        public Double getIcaEdv() { return icaEdv; }
        public void setIcaEdv(Double icaEdv) { this.icaEdv = icaEdv; }

        public Double getIcaCcaRatio() { return icaCcaRatio; }
        public void setIcaCcaRatio(Double icaCcaRatio) { this.icaCcaRatio = icaCcaRatio; }

        public Double getIntimaMedia() { return intimaMedia; }
        public void setIntimaMedia(Double intimaMedia) { this.intimaMedia = intimaMedia; }

        public String getFindings() { return findings; }
        public void setFindings(String findings) { this.findings = findings; }

        public Double getCcaPsv() { return ccaPsv; }
        public void setCcaPsv(Double ccaPsv) { this.ccaPsv = ccaPsv; }

        public Double getEcaPsv() { return ecaPsv; }
        public void setEcaPsv(Double ecaPsv) { this.ecaPsv = ecaPsv; }

        public String getVertebralFlow() { return vertebralFlow; }
        public void setVertebralFlow(String vertebralFlow) { this.vertebralFlow = vertebralFlow; }

        public String getWaveform() { return waveform; }
        public void setWaveform(String waveform) { this.waveform = waveform; }
    }

    // ✅ ensure these are never null
    private CarotidSide right = new CarotidSide();
    private CarotidSide left = new CarotidSide();

    public double getBmi() {
        if (weightKg == null || heightCm == null || heightCm == 0) return 0.0;
        double m = heightCm / 100.0;
        return weightKg / (m * m);
    }

    // ----------------------
    // Getters/Setters
    // ----------------------
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public String getSex() { return sex; }
    public void setSex(String sex) { this.sex = sex; }

    public Double getWeightKg() { return weightKg; }
    public void setWeightKg(Double weightKg) { this.weightKg = weightKg; }

    public Double getHeightCm() { return heightCm; }
    public void setHeightCm(Double heightCm) { this.heightCm = heightCm; }

    public Double getIvsd() { return ivsd; }
    public void setIvsd(Double ivsd) { this.ivsd = ivsd; }

    public Double getLvidd() { return lvidd; }
    public void setLvidd(Double lvidd) { this.lvidd = lvidd; }

    public Double getLvpwd() { return lvpwd; }
    public void setLvpwd(Double lvpwd) { this.lvpwd = lvpwd; }

    public Double getIvss() { return ivss; }
    public void setIvss(Double ivss) { this.ivss = ivss; }

    public Double getLvids() { return lvids; }
    public void setLvids(Double lvids) { this.lvids = lvids; }

    public Double getLvpws() { return lvpws; }
    public void setLvpws(Double lvpws) { this.lvpws = lvpws; }

    public Double getFs() { return fs; }
    public void setFs(Double fs) { this.fs = fs; }

    public Double getEf() { return ef; }
    public void setEf(Double ef) { this.ef = ef; }

    public Double getLvMass() { return lvMass; }
    public void setLvMass(Double lvMass) { this.lvMass = lvMass; }

    public Double getLvMassIndex() { return lvMassIndex; }
    public void setLvMassIndex(Double lvMassIndex) { this.lvMassIndex = lvMassIndex; }

    public Double getLaDiameter() { return laDiameter; }
    public void setLaDiameter(Double laDiameter) { this.laDiameter = laDiameter; }

    public Double getLvEdv() { return lvEdv; }
    public void setLvEdv(Double lvEdv) { this.lvEdv = lvEdv; }

    public Double getLvEsv() { return lvEsv; }
    public void setLvEsv(Double lvEsv) { this.lvEsv = lvEsv; }

    public Double getLvEdvIndex() { return lvEdvIndex; }
    public void setLvEdvIndex(Double lvEdvIndex) { this.lvEdvIndex = lvEdvIndex; }

    public Double getLvEsvIndex() { return lvEsvIndex; }
    public void setLvEsvIndex(Double lvEsvIndex) { this.lvEsvIndex = lvEsvIndex; }

    public Double getRvdMm() { return rvdMm; }
    public void setRvdMm(Double rvdMm) { this.rvdMm = rvdMm; }

    public Double getAorticRootMm() { return aorticRootMm; }
    public void setAorticRootMm(Double aorticRootMm) { this.aorticRootMm = aorticRootMm; }

    public Double getLaAoRatio() { return laAoRatio; }
    public void setLaAoRatio(Double laAoRatio) { this.laAoRatio = laAoRatio; }

    public Double getRmtValue() { return rmtValue; }
    public void setRmtValue(Double rmtValue) { this.rmtValue = rmtValue; }

    public Double getStrokeVolume() { return strokeVolume; }
    public void setStrokeVolume(Double strokeVolume) { this.strokeVolume = strokeVolume; }

    public Double getMvE() { return mvE; }
    public void setMvE(Double mvE) { this.mvE = mvE; }

    public Double getMvA() { return mvA; }
    public void setMvA(Double mvA) { this.mvA = mvA; }

    public Double getMvEaRatio() { return mvEaRatio; }
    public void setMvEaRatio(Double mvEaRatio) { this.mvEaRatio = mvEaRatio; }

    public Double getMvPhtMs() { return mvPhtMs; }
    public void setMvPhtMs(Double mvPhtMs) { this.mvPhtMs = mvPhtMs; }

    public Double getMvAreaByPht() { return mvAreaByPht; }
    public void setMvAreaByPht(Double mvAreaByPht) { this.mvAreaByPht = mvAreaByPht; }

    public Double getMvMeanPg() { return mvMeanPg; }
    public void setMvMeanPg(Double mvMeanPg) { this.mvMeanPg = mvMeanPg; }

    public Double getMvAreaByContEq() { return mvAreaByContEq; }
    public void setMvAreaByContEq(Double mvAreaByContEq) { this.mvAreaByContEq = mvAreaByContEq; }

    public Double getPvVmax() { return pvVmax; }
    public void setPvVmax(Double pvVmax) { this.pvVmax = pvVmax; }

    public Double getPvPg() { return pvPg; }
    public void setPvPg(Double pvPg) { this.pvPg = pvPg; }

    public Double getTvVmax() { return tvVmax; }
    public void setTvVmax(Double tvVmax) { this.tvVmax = tvVmax; }

    public Double getTvPg() { return tvPg; }
    public void setTvPg(Double tvPg) { this.tvPg = tvPg; }

    public Double getTvArea() { return tvArea; }
    public void setTvArea(Double tvArea) { this.tvArea = tvArea; }

    public Double getEaRatio() { return eaRatio; }
    public void setEaRatio(Double eaRatio) { this.eaRatio = eaRatio; }

    public Double getEePrimeRatio() { return eePrimeRatio; }
    public void setEePrimeRatio(Double eePrimeRatio) { this.eePrimeRatio = eePrimeRatio; }

    public Double getDecelTimeMs() { return decelTimeMs; }
    public void setDecelTimeMs(Double decelTimeMs) { this.decelTimeMs = decelTimeMs; }

    public Double getIvrtMs() { return ivrtMs; }
    public void setIvrtMs(Double ivrtMs) { this.ivrtMs = ivrtMs; }

    public Double getGls() { return gls; }
    public void setGls(Double gls) { this.gls = gls; }

    public Double getTapseMm() { return tapseMm; }
    public void setTapseMm(Double tapseMm) { this.tapseMm = tapseMm; }

    public CarotidSide getRight() { return right; }
    public void setRight(CarotidSide right) { this.right = (right == null ? new CarotidSide() : right); }

    public CarotidSide getLeft() { return left; }
    public void setLeft(CarotidSide left) { this.left = (left == null ? new CarotidSide() : left); }
}
