package com.example.wifisecurityanalyzer.model;

import java.util.List;

public class AnalysisResult {
    private final String ssid;
    private final int securityScore;
    private final RiskLevel riskLevel;
    private final String summary;
    private final List<String> strengths;
    private final List<String> risks;
    private final List<SecurityRecommendation> recommendations;

    public AnalysisResult(String ssid,
                          int securityScore,
                          RiskLevel riskLevel,
                          String summary,
                          List<String> strengths,
                          List<String> risks,
                          List<SecurityRecommendation> recommendations) {
        this.ssid = ssid;
        this.securityScore = securityScore;
        this.riskLevel = riskLevel;
        this.summary = summary;
        this.strengths = strengths;
        this.risks = risks;
        this.recommendations = recommendations;
    }

    public String getSsid() {
        return ssid;
    }

    public int getSecurityScore() {
        return securityScore;
    }

    public RiskLevel getRiskLevel() {
        return riskLevel;
    }

    public String getSummary() {
        return summary;
    }

    public List<String> getStrengths() {
        return strengths;
    }

    public List<String> getRisks() {
        return risks;
    }

    public List<SecurityRecommendation> getRecommendations() {
        return recommendations;
    }
}
