package com.example.wifisecurityanalyzer.controller;

import com.example.wifisecurityanalyzer.model.AnalysisResult;
import com.example.wifisecurityanalyzer.model.WifiScanRequest;
import com.example.wifisecurityanalyzer.service.WifiSecurityService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class WebController {

    private final WifiSecurityService wifiSecurityService;

    public WebController(WifiSecurityService wifiSecurityService) {
        this.wifiSecurityService = wifiSecurityService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("scanRequest", defaultRequest());
        return "index";
    }

    @PostMapping("/analyze")
    public String analyze(@Valid @ModelAttribute("scanRequest") WifiScanRequest scanRequest,
                          BindingResult bindingResult,
                          Model model) {
        if (bindingResult.hasErrors()) {
            return "index";
        }

        AnalysisResult result = wifiSecurityService.analyze(scanRequest);
        model.addAttribute("result", result);
        return "index";
    }

    private WifiScanRequest defaultRequest() {
        WifiScanRequest request = new WifiScanRequest();
        request.setSsid("Home-WiFi");
        request.setEncryptionType("WPA2");
        request.setPasswordLength(12);
        request.setConnectedDevices(8);
        request.setFirmwareAgeMonths(6);
        request.setFirewallEnabled(true);
        request.setGuestNetworkEnabled(true);
        return request;
    }
}
