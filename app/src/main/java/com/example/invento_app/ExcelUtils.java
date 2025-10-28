package com.example.invento_app;

import android.Manifest;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.widget.Toast;

import androidx.core.content.ContextCompat;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ExcelUtils {

public static void exportToDownloads(List<ScanRequest> scanRequests, Context context) {
	Workbook workbook = new XSSFWorkbook();
	Sheet sheet = workbook.createSheet("Scan Data");

	// Create header row
	Row headerRow = sheet.createRow(0);
	Cell headerCell;

	headerCell = headerRow.createCell(0);
	headerCell.setCellValue("Zone");

	headerCell = headerRow.createCell(1);
	headerCell.setCellValue("Barcode");

	headerCell = headerRow.createCell(2);
	headerCell.setCellValue("Quantité");

	// Populate data rows
	int rowIndex = 1;
	for (ScanRequest request : scanRequests) {
		Row row = sheet.createRow(rowIndex++);

		Cell cell = row.createCell(0);
		cell.setCellValue(request.getZone());

		cell = row.createCell(1);
		cell.setCellValue(request.getBarcode());

		cell = row.createCell(2);
		cell.setCellValue(request.getScanCount());
	}

	// Write the workbook to a ByteArrayOutputStream
	try (ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
		workbook.write(bos);
		byte[] data = bos.toByteArray();

		// Create a unique file name with date and time
		String fileName = generateFileName();

		// Save the file to the Downloads directory
		saveToDownloads(fileName, data, context);
	} catch (IOException e) {
		e.printStackTrace();
		Toast.makeText(context, "Erreur lors de l'écriture du fichier Excel : " + e.getMessage(), Toast.LENGTH_LONG).show();
	}
}

private static String generateFileName() {
	// Format: ScanData_yyyyMMdd_HHmm.xlsx
	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd-HH:mm_", Locale.getDefault());
	String timestamp = sdf.format(new Date());
	return "ScanData_" + timestamp + ".xlsx";
}

private static void saveToDownloads(String fileName, byte[] data, Context context) {
	if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
		// Use MediaStore API for Android 10 and above
		ContentValues values = new ContentValues();
		values.put(MediaStore.Downloads.DISPLAY_NAME, fileName);
		values.put(MediaStore.Downloads.MIME_TYPE, "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
		values.put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS);

		try (OutputStream outputStream = context.getContentResolver().openOutputStream(
				context.getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values))) {
			if (outputStream != null) {
				outputStream.write(data);
				outputStream.flush();
				Toast.makeText(context, "Fichier enregistré dans Downloads: " + fileName, Toast.LENGTH_LONG).show();
			}
		} catch (IOException e) {
			e.printStackTrace();
			Toast.makeText(context, "Erreur lors de l'enregistrement du fichier : " + e.getMessage(), Toast.LENGTH_LONG).show();
		}
	} else {
		// For Android 9 and below
		// Check for external storage write permission
		if (ContextCompat.checkSelfPermission(context, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
			Toast.makeText(context, "L'autorisation de stockage n'est pas accordée.", Toast.LENGTH_LONG).show();
			return;
		}

		// Get the Downloads directory
		File downloadDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
		if (!downloadDir.exists()) {
			downloadDir.mkdirs(); // Ensure the directory exists
		}

		File file = new File(downloadDir, fileName);

		try (FileOutputStream fos = new FileOutputStream(file)) {
			fos.write(data);
			fos.flush();
			Toast.makeText(context, "Fichier enregistré dans Downloads: " + fileName, Toast.LENGTH_LONG).show();
		} catch (IOException e) {
			e.printStackTrace();
			Toast.makeText(context, "Erreur lors de l'enregistrement du fichier : " + e.getMessage(), Toast.LENGTH_LONG).show();
		}
	}
}
}
