package com.example.invento_app;

public class ScanRequest {
private String barcode;
private int scanCount;
private String deviceId;
private String zone;

public ScanRequest(String barcode, int scanCount, String deviceId, String zone) {
	this.barcode = barcode;
	this.scanCount = scanCount;
	this.deviceId = deviceId;
	this.zone = zone;
}

public String getBarcode() {
	return barcode;
}

public void setBarcode(String barcode) {
	this.barcode = barcode;
}

public int getScanCount() {
	return scanCount;
}

public void setScanCount(int scanCount) {
	this.scanCount = scanCount;
}

public String getDeviceId() {
	return deviceId;
}

public void setDeviceId(String deviceId) {
	this.deviceId = deviceId;
}

public String getZone() {
	return zone;
}

public void setZone(String zone) {
	this.zone = zone;
}
}
