package com.example.wifisecurityanalyzer.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class WifiScanRequest {

    @NotBlank(message = "Network name is required")
    @Size(min = 2, max = 64, message = "SSID must be between 2 and 64 characters")
    private String ssid;

    @NotBlank(message = "Encryption type is required")
    private String encryptionType;

    @NotNull(message = "Password length is required")
    @Min(value = 0, message = "Password length cannot be negative")
    @Max(value = 128, message = "Password length looks invalid")
    private Integer passwordLength;

    private boolean defaultRouterPassword;
    private boolean wpsEnabled;
    private boolean hiddenNetwork;
    private boolean guestNetworkEnabled;
    private boolean firewallEnabled;

    @NotNull(message = "Connected devices count is required")
    @Min(value = 0, message = "Connected devices cannot be negative")
    @Max(value = 500, message = "Connected devices count looks invalid")
    private Integer connectedDevices;

    @NotNull(message = "Firmware age is required")
    @Min(value = 0, message = "Firmware age cannot be negative")
    @Max(value = 120, message = "Firmware age should be in months")
    private Integer firmwareAgeMonths;

    public String getSsid() {
        return ssid;
    }

    public void setSsid(String ssid) {
        this.ssid = ssid;
    }

    public String getEncryptionType() {
        return encryptionType;
    }

    public void setEncryptionType(String encryptionType) {
        this.encryptionType = encryptionType;
    }

    public Integer getPasswordLength() {
        return passwordLength;
    }

    public void setPasswordLength(Integer passwordLength) {
        this.passwordLength = passwordLength;
    }

    public boolean isDefaultRouterPassword() {
        return defaultRouterPassword;
    }

    public void setDefaultRouterPassword(boolean defaultRouterPassword) {
        this.defaultRouterPassword = defaultRouterPassword;
    }

    public boolean isWpsEnabled() {
        return wpsEnabled;
    }

    public void setWpsEnabled(boolean wpsEnabled) {
        this.wpsEnabled = wpsEnabled;
    }

    public boolean isHiddenNetwork() {
        return hiddenNetwork;
    }

    public void setHiddenNetwork(boolean hiddenNetwork) {
        this.hiddenNetwork = hiddenNetwork;
    }

    public boolean isGuestNetworkEnabled() {
        return guestNetworkEnabled;
    }

    public void setGuestNetworkEnabled(boolean guestNetworkEnabled) {
        this.guestNetworkEnabled = guestNetworkEnabled;
    }

    public boolean isFirewallEnabled() {
        return firewallEnabled;
    }

    public void setFirewallEnabled(boolean firewallEnabled) {
        this.firewallEnabled = firewallEnabled;
    }

    public Integer getConnectedDevices() {
        return connectedDevices;
    }

    public void setConnectedDevices(Integer connectedDevices) {
        this.connectedDevices = connectedDevices;
    }

    public Integer getFirmwareAgeMonths() {
        return firmwareAgeMonths;
    }

    public void setFirmwareAgeMonths(Integer firmwareAgeMonths) {
        this.firmwareAgeMonths = firmwareAgeMonths;
    }
}
