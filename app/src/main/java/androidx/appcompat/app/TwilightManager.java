package androidx.appcompat.app;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes2.dex */
class TwilightManager {
    private static TwilightManager FlutterError;
    final TwilightState ColorUtils = new TwilightState();
    private final LocationManager ColorUtilsCompanion;
    final Context IsEnabledMessage;

    static TwilightManager ColorUtils(Context context) {
        if (FlutterError == null) {
            Context applicationContext = context.getApplicationContext();
            FlutterError = new TwilightManager(applicationContext, (LocationManager) applicationContext.getSystemService(FirebaseAnalytics.Param.LOCATION));
        }
        return FlutterError;
    }

    private TwilightManager(Context context, LocationManager locationManager) {
        this.IsEnabledMessage = context;
        this.ColorUtilsCompanion = locationManager;
    }

    final Location FlutterError(String str) {
        try {
            if (this.ColorUtilsCompanion.isProviderEnabled(str)) {
                return this.ColorUtilsCompanion.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    static class TwilightState {
        boolean FlutterError;
        long IsEnabledMessageCompanion;

        TwilightState() {
        }
    }
}
