package com.example.wifisecurityanalyzer.service;

import com.example.wifisecurityanalyzer.model.AnalysisResult;
import com.example.wifisecurityanalyzer.model.RiskLevel;
import com.example.wifisecurityanalyzer.model.SecurityRecommendation;
import com.example.wifisecurityanalyzer.model.WifiScanRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class WifiSecurityService {

    public AnalysisResult analyze(WifiScanRequest request) {
        int score = 100;
        List<String> strengths = new ArrayList<>();
        List<String> risks = new ArrayList<>();
        List<SecurityRecommendation> recommendations = new ArrayList<>();

        String encryption = request.getEncryptionType().trim().toUpperCase();

        switch (encryption) {
            case "WPA3" -> strengths.add("WPA3 is the strongest mainstream encryption option in the analyzer.");
            case "WPA2" -> {
                score -= 8;
                strengths.add("WPA2 still provides a reasonable baseline when configured correctly.");
                recommendations.add(new SecurityRecommendation(
                        "Consider upgrading to WPA3",
                        "If your router supports it, WPA3 adds stronger protection than WPA2 for modern devices.",
                        "Medium"
                ));
            }
            case "WEP" -> {
                score -= 45;
                risks.add("WEP is outdated and should not be used on a modern Wi‑Fi network.");
                recommendations.add(new SecurityRecommendation(
                        "Replace WEP immediately",
                        "Move to WPA3 or at least WPA2 because WEP is considered weak and obsolete.",
                        "Critical"
                ));
            }
            case "OPEN" -> {
                score -= 60;
                risks.add("Open Wi‑Fi has no password-based access control.");
                recommendations.add(new SecurityRecommendation(
                        "Enable encryption",
                        "Set WPA3 or WPA2 with a strong password to stop unauthorized access.",
                        "Critical"
                ));
            }
            default -> {
                score -= 20;
                risks.add("Unknown encryption type was provided, so the network cannot be trusted confidently.");
                recommendations.add(new SecurityRecommendation(
                        "Verify router security mode",
                        "Check the router admin panel and confirm the exact security protocol in use.",
                        "High"
                ));
            }
        }

        if (request.getPasswordLength() != null) {
            if (request.getPasswordLength() >= 14) {
                strengths.add("The Wi‑Fi password length looks strong.");
            } else if (request.getPasswordLength() >= 8) {
                score -= 10;
                risks.add("The Wi‑Fi password may be acceptable but is shorter than ideal.");
                recommendations.add(new SecurityRecommendation(
                        "Use a longer Wi‑Fi password",
                        "Aim for a passphrase of 14 or more characters with letters, numbers, and symbols.",
                        "High"
                ));
            } else {
                score -= 25;
                risks.add("The Wi‑Fi password is too short and increases brute-force risk.");
                recommendations.add(new SecurityRecommendation(
                        "Strengthen password length",
                        "Create a much longer passphrase and avoid dictionary words or predictable patterns.",
                        "Critical"
                ));
            }
        }

        if (request.isDefaultRouterPassword()) {
            score -= 20;
            risks.add("The router admin password appears to still be the default value.");
            recommendations.add(new SecurityRecommendation(
                    "Change the router admin password",
                    "Replace the default admin password with a unique password used only for the router panel.",
                    "Critical"
            ));
        } else {
            strengths.add("The router admin password is not marked as default.");
        }

        if (request.isWpsEnabled()) {
            score -= 15;
            risks.add("WPS is enabled, which can increase exposure on some routers.");
            recommendations.add(new SecurityRecommendation(
                    "Disable WPS",
                    "Turn off Wi‑Fi Protected Setup in the router settings unless there is a strong reason to keep it on.",
                    "High"
            ));
        } else {
            strengths.add("WPS is disabled.");
        }

        if (request.isHiddenNetwork()) {
            strengths.add("Hidden SSID adds a small privacy barrier, though it should not be treated as primary protection.");
        }

        if (request.isGuestNetworkEnabled()) {
            strengths.add("Guest network support helps isolate visitor devices from the main network.");
        } else {
            recommendations.add(new SecurityRecommendation(
                    "Enable a guest network",
                    "Use a separate guest network for visitors and IoT devices to reduce risk on the main LAN.",
                    "Medium"
            ));
        }

        if (request.isFirewallEnabled()) {
            strengths.add("Router firewall is enabled.");
        } else {
            score -= 12;
            risks.add("The router firewall is disabled or not confirmed.");
            recommendations.add(new SecurityRecommendation(
                    "Enable the router firewall",
                    "Switch on the built-in firewall from the router admin panel to improve baseline protection.",
                    "High"
            ));
        }

        if (request.getConnectedDevices() != null) {
            if (request.getConnectedDevices() > 25) {
                score -= 10;
                risks.add("A high number of connected devices may make the network harder to monitor.");
                recommendations.add(new SecurityRecommendation(
                        "Audit connected devices",
                        "Review the client list and remove or block unknown devices from the router dashboard.",
                        "Medium"
                ));
            } else if (request.getConnectedDevices() <= 10) {
                strengths.add("The number of connected devices is manageable for manual review.");
            }
        }

        if (request.getFirmwareAgeMonths() != null) {
            if (request.getFirmwareAgeMonths() <= 3) {
                strengths.add("Router firmware appears recently updated.");
            } else if (request.getFirmwareAgeMonths() <= 12) {
                score -= 8;
                risks.add("The router firmware is not very recent.");
                recommendations.add(new SecurityRecommendation(
                        "Plan a firmware update",
                        "Check the vendor site or router panel for the latest security patches.",
                        "Medium"
                ));
            } else {
                score -= 20;
                risks.add("The router firmware is old and may miss security patches.");
                recommendations.add(new SecurityRecommendation(
                        "Update router firmware urgently",
                        "Install the latest vendor firmware after confirming compatibility and backing up settings.",
                        "Critical"
                ));
            }
        }

        score = Math.max(0, Math.min(100, score));

        RiskLevel level = determineRiskLevel(score);
        String summary = buildSummary(request.getSsid(), score, level, risks, strengths);

        return new AnalysisResult(
                request.getSsid(),
                score,
                level,
                summary,
                strengths,
                risks,
                recommendations
        );
    }

    private RiskLevel determineRiskLevel(int score) {
        if (score >= 85) {
            return RiskLevel.LOW;
        }
        if (score >= 65) {
            return RiskLevel.MEDIUM;
        }
        if (score >= 40) {
            return RiskLevel.HIGH;
        }
        return RiskLevel.CRITICAL;
    }

    private String buildSummary(String ssid,
                                int score,
                                RiskLevel level,
                                List<String> risks,
                                List<String> strengths) {
        if (level == RiskLevel.LOW) {
            return "The network '" + ssid + "' looks comparatively well configured in this defensive analyzer. Keep reviewing firmware, passwords, and device access regularly.";
        }
        if (level == RiskLevel.MEDIUM) {
            return "The network '" + ssid + "' has a decent baseline but still shows gaps that should be improved soon.";
        }
        if (level == RiskLevel.HIGH) {
            return "The network '" + ssid + "' shows several meaningful security weaknesses. Review the flagged items before relying on it heavily.";
        }
        if (!risks.isEmpty()) {
            return "The network '" + ssid + "' is in a critical state in this analyzer because multiple core protections are weak or missing.";
        }
        return "The network '" + ssid + "' needs immediate security attention.";
    }
}
