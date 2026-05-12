package com.example.wifisecurityanalyzer.controller;

import com.example.wifisecurityanalyzer.model.AnalysisResult;
import com.example.wifisecurityanalyzer.model.WifiScanRequest;
import com.example.wifisecurityanalyzer.service.WifiSecurityService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/wifi")
public class ApiController {

    private final WifiSecurityService wifiSecurityService;

    public ApiController(WifiSecurityService wifiSecurityService) {
        this.wifiSecurityService = wifiSecurityService;
    }

    @PostMapping("/analyze")
    public ResponseEntity<AnalysisResult> analyze(@Valid @RequestBody WifiScanRequest request) {
        return ResponseEntity.ok(wifiSecurityService.analyze(request));
    }
}
