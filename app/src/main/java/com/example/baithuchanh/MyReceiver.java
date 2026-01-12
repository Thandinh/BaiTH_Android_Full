package com.example.baithuchanh;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import android.widget.Toast;

public class MyReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals(Intent.ACTION_AIRPLANE_MODE_CHANGED)) {
            boolean isOn = Settings.Global.getInt(
                    context.getContentResolver(),
                    Settings.Global.AIRPLANE_MODE_ON, 0) != 0;

            if (isOn) {
                Toast.makeText(context, "Airplane Mode ON ✈️", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(context, "Airplane Mode OFF 📡", Toast.LENGTH_LONG).show();
            }
        }
    }
}
