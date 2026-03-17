package com.baseflow.geolocator.location;

import android.app.Activity;
import android.content.Context;
import android.location.LocationManager;
import com.baseflow.geolocator.errors.ErrorCallback;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes9.dex */
public interface LocationClient {
    void ColorUtils(Activity activity, PositionChangedCallback positionChangedCallback, ErrorCallback errorCallback);

    void ColorUtils(LocationServiceListener locationServiceListener);

    void FlutterError();

    void IsEnabledMessageCompanion(PositionChangedCallback positionChangedCallback, ErrorCallback errorCallback);

    boolean IsEnabledMessageCompanion(int i, int i2);

    /* JADX INFO: renamed from: com.baseflow.geolocator.location.LocationClient$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean IsEnabledMessageCompanion(Context context) {
            LocationManager locationManager = (LocationManager) context.getSystemService(FirebaseAnalytics.Param.LOCATION);
            return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
        }
    }
}
