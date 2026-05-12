# WiFi Security Analyzer

A safe defensive final-year style Spring Boot project that analyzes common Wi‑Fi security settings through a frontend dashboard and a backend risk engine.

## Features
- Spring Boot + Maven project
- Clean frontend dashboard with Thymeleaf
- Working backend analysis service
- REST API endpoint for JSON analysis
- Risk score from 0 to 100
- Risk level: LOW, MEDIUM, HIGH, CRITICAL
- Recommendations for encryption, WPS, firmware, password strength, guest network, firewall, and connected devices

## Tech Stack
- Java 17
- Spring Boot 4.0.5
- Spring MVC
- Thymeleaf
- Jakarta Validation
- Maven

## Project Structure
- `src/main/java/com/example/wifisecurityanalyzer` → Java source code
- `src/main/resources/templates` → HTML pages
- `src/main/resources/static/css` → CSS styling
- `src/main/resources/application.properties` → app configuration

## How to Run in IntelliJ IDEA
1. Extract the ZIP file.
2. Open IntelliJ IDEA.
3. Click **Open** and select the extracted `wifi-security-analyzer` folder.
4. Let IntelliJ import the Maven project.
5. Make sure JDK **17 or higher** is selected.
6. Open `WifiSecurityAnalyzerApplication.java`.
7. Run the main class.
8. Visit: `http://localhost:8080`

## REST API
### Endpoint
`POST /api/wifi/analyze`

### Sample JSON
```json
{
  "ssid": "OfficeNet",
  "encryptionType": "WPA3",
  "passwordLength": 16,
  "defaultRouterPassword": false,
  "wpsEnabled": false,
  "hiddenNetwork": false,
  "guestNetworkEnabled": true,
  "firewallEnabled": true,
  "connectedDevices": 12,
  "firmwareAgeMonths": 2
}
```

## Notes
- This tool is for defensive analysis and awareness.
- It does not scan nearby networks directly.
- It uses user-provided settings to evaluate likely security posture.

## Suggested Future Improvements
- Add login/authentication
- Save scan history with MySQL or PostgreSQL
- Export PDF report
- Add charts and admin dashboard
- Add router vendor profile suggestions
