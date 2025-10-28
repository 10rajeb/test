package com.example.invento_app;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.util.List;

public class MainActivity extends AppCompatActivity {

// License Information:
    /*
    ** 10Rajeb Internal Use License**

    **Terms and Conditions:**

    1. **Usage**: This software is provided solely for the internal use of 10Rajeb employees. It may not be used for any commercial purposes outside of 10Rajeb, nor may it be redistributed or sold.

    2. **Restrictions**:
        - You may not sell, sublicense, or distribute this software to any third party.
        - Unauthorized use, duplication, or distribution of this software may result in legal action.

    3. **Legal Action**:
        - If this software is used, sold, or otherwise distributed outside of its intended scope, legal action will be pursued to the fullest extent permitted by law.

    4. **Support**:
        - Support is only provided to 10Rajeb employees. For support or inquiries, please contact [mehdimasbah@gmail.com](mailto:mehdimasbah@gmail.com).

    **By using this software, you agree to comply with these terms.**

    For more details, please contact [mehdimasbah@gmail.com](mailto:mehdimasbah@gmail.com).
    */

private EditText editTextZone;
private EditText editTextBarcode;
private EditText editTextScanCount;
private Button buttonOK;
private Button buttonQuit;
private AppDataRepository dataRepository;

private static final int REQUEST_WRITE_STORAGE = 112;

@Override
protected void onCreate(Bundle savedInstanceState) {
	super.onCreate(savedInstanceState);
	setContentView(R.layout.activity_main);

	editTextZone = findViewById(R.id.editTextZone);
	editTextBarcode = findViewById(R.id.editTextBarcode);
	editTextScanCount = findViewById(R.id.editTextScanCount);
	buttonOK = findViewById(R.id.buttonOK);
	buttonQuit = findViewById(R.id.buttonQuit);
	dataRepository = AppDataRepository.getInstance();

	checkPermissions();
	setupEditTextFocusListeners();
	setupButtons();
}

private void checkPermissions() {
	if (ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
			!= PackageManager.PERMISSION_GRANTED) {
		ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE},
				REQUEST_WRITE_STORAGE);
	}
}

@Override
public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
	super.onRequestPermissionsResult(requestCode, permissions, grantResults);
	if (requestCode == REQUEST_WRITE_STORAGE) {
		if (grantResults.length > 0 && grantResults[0] != PackageManager.PERMISSION_GRANTED) {
			Toast.makeText(this, "Autorisation de stockage refusée.", Toast.LENGTH_SHORT).show();
		}
	}
}

private void setupEditTextFocusListeners() {
	editTextZone.setOnFocusChangeListener((v, hasFocus) -> {
		if (hasFocus) {
			hideKeyboard();
		}
	});

	editTextBarcode.setOnFocusChangeListener((v, hasFocus) -> {
		if (hasFocus) {
			hideKeyboard();
		}
	});

	editTextScanCount.setOnFocusChangeListener((v, hasFocus) -> {
		if (hasFocus) {
			hideKeyboard();
		}
	});
}

private void setupButtons() {
	buttonOK.setOnClickListener(v -> onOKClicked());
	buttonQuit.setOnClickListener(v -> onQuitClicked());
}

private void onOKClicked() {
	String zone = editTextZone.getText().toString();
	String barcode = editTextBarcode.getText().toString();
	String scanCountStr = editTextScanCount.getText().toString();

	if (zone.isEmpty() || barcode.isEmpty() || scanCountStr.isEmpty()) {
		Toast.makeText(this, "Veuillez Remplir Tous les Champs", Toast.LENGTH_SHORT).show();
		return;
	}

	int scanCount;
	try {
		scanCount = Integer.parseInt(scanCountStr);
	} catch (NumberFormatException e) {
		Toast.makeText(this, "Veuillez entrer un nombre valide pour le nombre de scans", Toast.LENGTH_SHORT).show();
		return;
	}

	// Add scan request to the repository
	ScanRequest request = new ScanRequest(barcode, scanCount, "", zone);
	dataRepository.addScanRequest(request);

	// Clear the scan count field
	editTextScanCount.setText("");

	// Move focus to the barcode field
	editTextBarcode.setText("");
	editTextBarcode.requestFocus();

	// Hide the keyboard
	hideKeyboard();
}


private void onQuitClicked() {
	List<ScanRequest> scanDataList = dataRepository.getScanDataList();
	// Check if there are no scan requests to export
	if (scanDataList.isEmpty()) {
		Toast.makeText(this, "Aucune donnée à exporter.", Toast.LENGTH_SHORT).show();
		return; // Exit the method if there are no scan requests
	}

	// Check if permission is granted before exporting
	if (ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
			== PackageManager.PERMISSION_GRANTED) {
		ExcelUtils.exportToDownloads(scanDataList, this); // Correct method call
		dataRepository.clearData();
		editTextZone.setText("");
	} else {
		Toast.makeText(this, "L'autorisation d'écriture sur le stockage est requise", Toast.LENGTH_SHORT).show();
	}
}

private void hideKeyboard() {
	View view = this.getCurrentFocus();
	if (view != null) {
		InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
		imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
	}
}
}