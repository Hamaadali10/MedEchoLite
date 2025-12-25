package com.ss.medecho.model;

import java.util.LinkedHashMap;
import java.util.Map;

public class ReportResult {

    private ReportRequest request;

    private Map<String, String> flags = new LinkedHashMap<>();
    private Map<String, Double> computed = new LinkedHashMap<>();
    private Map<String, String> carotidInterpretation = new LinkedHashMap<>();
    private Map<String, Object> patient = new LinkedHashMap<>();

    private String summary;

    public ReportRequest getRequest() {
        return request;
    }

    public void setRequest(ReportRequest request) {
        this.request = request;
    }

    public Map<String, String> getFlags() {
        return flags;
    }

    public void setFlags(Map<String, String> flags) {
        this.flags = (flags == null) ? new LinkedHashMap<>() : flags;
    }

    public Map<String, Double> getComputed() {
        return computed;
    }

    public void setComputed(Map<String, Double> computed) {
        this.computed = (computed == null) ? new LinkedHashMap<>() : computed;
    }

    public Map<String, String> getCarotidInterpretation() {
        return carotidInterpretation;
    }

    public void setCarotidInterpretation(Map<String, String> carotidInterpretation) {
        this.carotidInterpretation = (carotidInterpretation == null) ? new LinkedHashMap<>() : carotidInterpretation;
    }

    public Map<String, Object> getPatient() {
        return patient;
    }

    public void setPatient(Map<String, Object> patient) {
        this.patient = (patient == null) ? new LinkedHashMap<>() : patient;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }
}
