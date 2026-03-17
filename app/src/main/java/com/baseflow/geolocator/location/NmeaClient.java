package com.baseflow.geolocator.location;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.location.OnNmeaMessageListener;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Calendar;

/* JADX INFO: loaded from: classes9.dex */
public class NmeaClient {
    private final Context ColorUtils;
    Calendar ColorUtilsCompanion;
    private final LocationManager FlutterError;
    private boolean IsEnabledMessage = false;
    String IsEnabledMessageCompanion;
    private OnNmeaMessageListener Messages_gKt;
    private final LocationOptions ToggleMessage;

    public NmeaClient(Context context, LocationOptions locationOptions) {
        this.ColorUtils = context;
        this.ToggleMessage = locationOptions;
        this.FlutterError = (LocationManager) context.getSystemService(FirebaseAnalytics.Param.LOCATION);
        if (Build.VERSION.SDK_INT >= 24) {
            this.Messages_gKt = new OnNmeaMessageListener() { // from class: com.baseflow.geolocator.location.NmeaClient$$ExternalSyntheticLambda2
                @Override // android.location.OnNmeaMessageListener
                public final void onNmeaMessage(String str, long j) {
                    NmeaClient nmeaClient = this.ColorUtils;
                    if (str.startsWith("$GPGGA")) {
                        nmeaClient.IsEnabledMessageCompanion = str;
                        nmeaClient.ColorUtilsCompanion = Calendar.getInstance();
                    }
                }
            };
        }
    }

    public final void FlutterError(Location location) {
        if (location == null || this.IsEnabledMessageCompanion == null || this.ToggleMessage == null || !this.IsEnabledMessage) {
            return;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.add(13, -5);
        Calendar calendar2 = this.ColorUtilsCompanion;
        if ((calendar2 == null || !calendar2.before(calendar)) && this.ToggleMessage.IsEnabledMessageCompanion) {
            String[] strArrSplit = this.IsEnabledMessageCompanion.split(",");
            if (!strArrSplit[0].startsWith("$GPGGA") || strArrSplit.length <= 9 || strArrSplit[9].isEmpty()) {
                return;
            }
            double d = Double.parseDouble(strArrSplit[9]);
            if (location.getExtras() == null) {
                location.setExtras(Bundle.EMPTY);
            }
            location.getExtras().putDouble("geolocator_mslAltitude", d);
        }
    }

    public final void IsEnabledMessage() {
        LocationOptions locationOptions;
        LocationManager locationManager;
        if (this.IsEnabledMessage || (locationOptions = this.ToggleMessage) == null || !locationOptions.IsEnabledMessageCompanion || Build.VERSION.SDK_INT < 24 || (locationManager = this.FlutterError) == null) {
            return;
        }
        locationManager.addNmeaListener(this.Messages_gKt, (Handler) null);
        this.IsEnabledMessage = true;
    }

    public final void IsEnabledMessageCompanion() {
        LocationManager locationManager;
        LocationOptions locationOptions = this.ToggleMessage;
        if (locationOptions == null || !locationOptions.IsEnabledMessageCompanion || Build.VERSION.SDK_INT < 24 || (locationManager = this.FlutterError) == null) {
            return;
        }
        locationManager.removeNmeaListener(this.Messages_gKt);
        this.IsEnabledMessage = false;
    }
}
