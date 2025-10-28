package com.example.invento_app;

import java.util.ArrayList;
import java.util.List;

public class AppDataRepository {
private static AppDataRepository instance;
private final List<ScanRequest> scanRequests;

private AppDataRepository() {
	scanRequests = new ArrayList<>();
}

public static synchronized AppDataRepository getInstance() {
	if (instance == null) {
		instance = new AppDataRepository();
	}
	return instance;
}

public void addScanRequest(ScanRequest scanRequest) {
	// Add new scan request without aggregating count
	scanRequests.add(scanRequest);
}

public List<ScanRequest> getScanDataList() {
	return new ArrayList<>(scanRequests);
}


public void clearData() {
	scanRequests.clear();
}
}
