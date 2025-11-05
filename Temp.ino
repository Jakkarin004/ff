#include <MD_Parola.h>
#include <MD_MAX72xx.h>
#include <SPI.h>

#define MAX_DEVICES 4 // กำหนดจำนวนอุปกรณ์ MAX7219 ที่ใช้
#define CLK_PIN   13 // กำหนดขา CLK เป็นขา 13
#define DATA_PIN  11 // กำหนดขา DATA เป็นขา 11
#define CS_PIN    10 // กำหนดขา CS เป็นขา 10

// กำหนดขนาดของ LED matrix เป็น 32x16
#define HARDWARE_TYPE MD_MAX72XX::FC16_HW
#define MAX_ZONES 1

MD_Parola P = MD_Parola(CS_PIN, MAX_DEVICES);
MD_MAX72XX M = MD_MAX72XX(HARDWARE_TYPE, DATA_PIN, CLK_PIN, CS_PIN, MAX_DEVICES);

void setup() {
  M.begin();
  P.begin(MAX_ZONES); // ระบุจำนวนโซนที่ใช้งาน
  P.displayText("Hello", PA_CENTER, 1000, 0, PA_PRINT, PA_NO_EFFECT); 
}

void loop() {
  P.displayAnimate();
}
