#include <WiFi.h>
void setup() {
    Serial.begin(9600);
    int n = WiFi.scanNetworks();
    for(int i=0; i<n; i++) {
        Serial.println(WiFi.SSID(i));
    }
}
void loop() {}


