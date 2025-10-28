package com.example.invento_app;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

private static final int SPLASH_DURATION = 3000; // Duration in milliseconds (3 seconds)
private static final String EXTRA_PROFILENAME  = "10RInventoryApp";
private static final String ACTION_DATAWEDGE = "com.symbol.datawedge.api.ACTION";
private static final String EXTRA_SET_CONFIG = "com.symbol.datawedge.api.SET_CONFIG";
private static final String EXTRA_CREATE_PROFILE = "com.symbol.datawedge.api.CREATE_PROFILE";
private static final String EXTRA_KEY_APPLICATION_NAME = "com.symbol.datawedge.api.APPLICATION_NAME";
private static final String EXTRA_KEY_NOTIFICATION_TYPE = "com.symbol.datawedge.api.NOTIFICATION_TYPE";
private static final String EXTRA_SOFT_SCAN_TRIGGER = "com.symbol.datawedge.api.SOFT_SCAN_TRIGGER";
private static final String EXTRA_RESULT_NOTIFICATION = "com.symbol.datawedge.api.NOTIFICATION";
private static final String EXTRA_REGISTER_NOTIFICATION = "com.symbol.datawedge.api.REGISTER_FOR_NOTIFICATION";

@Override
protected void onCreate(Bundle savedInstanceState) {
	super.onCreate(savedInstanceState);
	setContentView(R.layout.activity_splash);

	ImageView logo = findViewById(R.id.logoImageView);

	// Load and start the spinning animation
	Animation spinAnimation = AnimationUtils.loadAnimation(this, R.anim.spin_animation);
	logo.startAnimation(spinAnimation);

	// Create and configure DataWedge profile
	createDataWedgeProfile();

	// Delay to move to MainActivity
	new Handler().postDelayed(() -> {
		Intent intent = new Intent(SplashActivity.this, MainActivity.class);
		startActivity(intent);
		finish();
	}, SPLASH_DURATION);
}

private void createDataWedgeProfile() {
	// Create profile
	Intent createProfileIntent = new Intent();
	createProfileIntent.setAction(ACTION_DATAWEDGE);
	createProfileIntent.putExtra(EXTRA_CREATE_PROFILE, EXTRA_PROFILENAME);
	sendBroadcast(createProfileIntent);

	// Configure profile
	Bundle profileConfig = new Bundle();
	profileConfig.putString("PROFILE_NAME", EXTRA_PROFILENAME);
	profileConfig.putString("PROFILE_ENABLED", "true");
	profileConfig.putString("CONFIG_MODE", "CREATE_IF_NOT_EXIST");

	// Configure barcode input plugin
	Bundle barcodeConfig = new Bundle();
	barcodeConfig.putString("PLUGIN_NAME", "BARCODE");
	barcodeConfig.putString("RESET_CONFIG", "true");
	profileConfig.putBundle("PLUGIN_CONFIG", barcodeConfig);

	// Associate profile with this app
	Bundle appConfig = new Bundle();
	appConfig.putString("PACKAGE_NAME", getPackageName());
	appConfig.putStringArray("ACTIVITY_LIST", new String[]{"*"});
	profileConfig.putParcelableArray("APP_LIST", new Bundle[]{appConfig});

	// Configure intent output
	Bundle intentConfig = new Bundle();
	intentConfig.putString("PLUGIN_NAME", "INTENT");
	intentConfig.putString("RESET_CONFIG", "true");
	Bundle intentProps = new Bundle();
	intentProps.putString("intent_output_enabled", "true");
	intentProps.putString("intent_action", "com.example.invento_app.ACTION");
	intentProps.putString("intent_delivery", "2");
	intentConfig.putBundle("PARAM_LIST", intentProps);
	profileConfig.putBundle("PLUGIN_CONFIG", intentConfig);

	// Apply profile configuration
	Intent setConfigIntent = new Intent();
	setConfigIntent.setAction(ACTION_DATAWEDGE);
	setConfigIntent.putExtra(EXTRA_SET_CONFIG, profileConfig);
	sendBroadcast(setConfigIntent);

	// Register for notifications
	Intent registerNotificationIntent = new Intent();
	registerNotificationIntent.setAction(ACTION_DATAWEDGE);
	registerNotificationIntent.putExtra(EXTRA_REGISTER_NOTIFICATION, EXTRA_RESULT_NOTIFICATION);
	sendBroadcast(registerNotificationIntent);

	Toast.makeText(getApplicationContext(), "DataWedge profile created and configured.", Toast.LENGTH_LONG).show();
}
}
