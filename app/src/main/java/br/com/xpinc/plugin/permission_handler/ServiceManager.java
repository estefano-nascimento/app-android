package br.com.xpinc.plugin.permission_handler;

import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;

/* JADX INFO: loaded from: classes8.dex */
final class ServiceManager {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @FunctionalInterface
    interface SuccessCallback {
        void ColorUtils(int i);
    }

    ServiceManager() {
    }

    static void IsEnabledMessageCompanion(int i, Context context, SuccessCallback successCallback, ErrorCallback errorCallback) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if (context == null) {
            errorCallback.IsEnabledMessageCompanion("PermissionHandler.ServiceManager", "Android context cannot be null.");
            return;
        }
        if (i != 3 && i != 4) {
            int i6 = i3 + 25;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0 ? i != 5 : i != 2) {
                if (i == 21) {
                    successCallback.ColorUtils(ColorUtils(context) ? 1 : 0);
                }
                if (i != 8) {
                    if (i == 16) {
                        int i7 = IsEnabledMessage + 47;
                        FlutterError = i7 % 128;
                        if (i7 % 2 != 0) {
                            successCallback.ColorUtils(0);
                            return;
                        } else {
                            successCallback.ColorUtils(1);
                            return;
                        }
                    }
                    successCallback.ColorUtils(2);
                    return;
                }
                PackageManager packageManager = context.getPackageManager();
                if (packageManager.hasSystemFeature("android.hardware.telephony")) {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    if (telephonyManager == null || telephonyManager.getPhoneType() == 0) {
                        successCallback.ColorUtils(2);
                        return;
                    }
                    Intent intent = new Intent("android.intent.action.CALL");
                    intent.setData(Uri.parse("tel:123123"));
                    if (packageManager.queryIntentActivities(intent, 0).isEmpty()) {
                        successCallback.ColorUtils(2);
                        return;
                    } else if (telephonyManager.getSimState() != 5) {
                        successCallback.ColorUtils(0);
                        return;
                    } else {
                        successCallback.ColorUtils(1);
                        return;
                    }
                }
                int i8 = IsEnabledMessage + 93;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                successCallback.ColorUtils(2);
                return;
            }
        }
        successCallback.ColorUtils(FlutterError(context) ? 1 : 0);
    }

    private static boolean FlutterError(Context context) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0 ? Build.VERSION.SDK_INT < 28 : Build.VERSION.SDK_INT < 28) {
            return ColorUtilsCompanion(context);
        }
        LocationManager locationManager = (LocationManager) context.getSystemService(LocationManager.class);
        if (locationManager == null) {
            return false;
        }
        boolean zIsLocationEnabled = locationManager.isLocationEnabled();
        int i3 = FlutterError + 37;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return zIsLocationEnabled;
        }
        throw null;
    }

    private static boolean ColorUtilsCompanion(Context context) {
        int i = 2 % 2;
        boolean z = false;
        try {
            if (Settings.Secure.getInt(context.getContentResolver(), "location_mode") != 0) {
                int i2 = FlutterError + 57;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                z = true;
            }
            int i4 = IsEnabledMessage + 39;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return z;
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    private static boolean ColorUtils(Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabled = ((BluetoothManager) context.getSystemService("bluetooth")).getAdapter().isEnabled();
        int i4 = FlutterError + 51;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return zIsEnabled;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
