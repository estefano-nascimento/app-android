package com.baseflow.geolocator.location;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.GoogleApiAvailability;
import io.flutter.plugin.common.PluginRegistry;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes9.dex */
public class GeolocationManager implements PluginRegistry.ActivityResultListener {
    public final List<LocationClient> FlutterError = new CopyOnWriteArrayList();

    public static LocationClient FlutterError(Context context, boolean z, LocationOptions locationOptions) {
        if (z) {
            return new LocationManagerClient(context, locationOptions);
        }
        if (FlutterError(context)) {
            return new FusedLocationClient(context, locationOptions);
        }
        return new LocationManagerClient(context, locationOptions);
    }

    private static boolean FlutterError(Context context) {
        return GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context) == 0;
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public boolean onActivityResult(int i, int i2, Intent intent) {
        Iterator<LocationClient> it = this.FlutterError.iterator();
        while (it.hasNext()) {
            if (it.next().IsEnabledMessageCompanion(i, i2)) {
                return true;
            }
        }
        return false;
    }
}
