package com.baseflow.geolocator.permission;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.baseflow.geolocator.errors.ErrorCallback;
import com.baseflow.geolocator.errors.ErrorCodes;
import com.baseflow.geolocator.errors.PermissionUndefinedException;
import io.flutter.plugin.common.PluginRegistry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class PermissionManager implements PluginRegistry.RequestPermissionsResultListener {
    public ErrorCallback ColorUtils;
    public PermissionResultCallback FlutterError;
    public Activity IsEnabledMessageCompanion;

    public static LocationPermission IsEnabledMessageCompanion(Context context) throws PermissionUndefinedException {
        Iterator<String> it = FlutterError(context).iterator();
        while (it.hasNext()) {
            if (ContextCompat.checkSelfPermission(context, it.next()) == 0) {
                if (Build.VERSION.SDK_INT < 29) {
                    return LocationPermission.always;
                }
                if (!PermissionUtils.ColorUtils(context, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                    return LocationPermission.whileInUse;
                }
                if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_BACKGROUND_LOCATION") == 0) {
                    return LocationPermission.always;
                }
                return LocationPermission.whileInUse;
            }
        }
        return LocationPermission.denied;
    }

    @Override // io.flutter.plugin.common.PluginRegistry.RequestPermissionsResultListener
    public boolean onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        int iIndexOf;
        if (i != 109) {
            return false;
        }
        Activity activity = this.IsEnabledMessageCompanion;
        if (activity == null) {
            ErrorCallback errorCallback = this.ColorUtils;
            if (errorCallback != null) {
                errorCallback.ColorUtils(ErrorCodes.activityMissing);
            }
            return false;
        }
        try {
            List<String> listFlutterError = FlutterError(activity);
            if (iArr.length == 0) {
                return false;
            }
            LocationPermission locationPermission = LocationPermission.denied;
            byte b = -1;
            boolean z = false;
            boolean z2 = false;
            for (String str : listFlutterError) {
                int iIndexOf2 = Arrays.asList(strArr).indexOf(str);
                if (iIndexOf2 >= 0) {
                    z = true;
                }
                if (iArr[iIndexOf2] == 0) {
                    b = 0;
                }
                if (ActivityCompat.IsEnabledMessage(this.IsEnabledMessageCompanion, str)) {
                    z2 = true;
                }
            }
            if (!z) {
                return false;
            }
            if (b == 0) {
                if (Build.VERSION.SDK_INT < 29 || ((iIndexOf = Arrays.asList(strArr).indexOf("android.permission.ACCESS_BACKGROUND_LOCATION")) >= 0 && iArr[iIndexOf] == 0)) {
                    locationPermission = LocationPermission.always;
                } else {
                    locationPermission = LocationPermission.whileInUse;
                }
            } else if (!z2) {
                locationPermission = LocationPermission.deniedForever;
            }
            PermissionResultCallback permissionResultCallback = this.FlutterError;
            if (permissionResultCallback != null) {
                permissionResultCallback.ColorUtils(locationPermission);
            }
            return true;
        } catch (PermissionUndefinedException unused) {
            ErrorCallback errorCallback2 = this.ColorUtils;
            if (errorCallback2 != null) {
                errorCallback2.ColorUtils(ErrorCodes.permissionDefinitionsNotFound);
            }
            return false;
        }
    }

    public static List<String> FlutterError(Context context) throws PermissionUndefinedException {
        boolean zColorUtils = PermissionUtils.ColorUtils(context, "android.permission.ACCESS_FINE_LOCATION");
        boolean zColorUtils2 = PermissionUtils.ColorUtils(context, "android.permission.ACCESS_COARSE_LOCATION");
        if (!zColorUtils && !zColorUtils2) {
            throw new PermissionUndefinedException();
        }
        ArrayList arrayList = new ArrayList();
        if (zColorUtils) {
            arrayList.add("android.permission.ACCESS_FINE_LOCATION");
        }
        if (zColorUtils2) {
            arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
        }
        return arrayList;
    }
}
