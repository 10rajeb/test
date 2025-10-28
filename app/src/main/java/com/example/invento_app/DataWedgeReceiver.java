package com.example.invento_app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class DataWedgeReceiver extends BroadcastReceiver {
@Override
public void onReceive(Context context, Intent intent) {
	if (intent != null) {
		String action = intent.getAction();
		if (action != null && action.equals("com.example.invento_app.ACTION")) {
			String barcodeData = intent.getStringExtra("com.symbol.datawedge.data_string");
			if (barcodeData != null) {
				Intent newIntent = new Intent(context, MainActivity.class);
				newIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
				newIntent.putExtra("barcode", barcodeData);
				context.startActivity(newIntent);
			}
		}
	}
}
}
