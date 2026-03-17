package com.baseflow.geolocator.location;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import androidx.core.location.LocationListenerCompat;
import androidx.core.location.LocationManagerCompat;
import androidx.core.location.LocationRequestCompat;
import com.baseflow.geolocator.errors.ErrorCallback;
import com.baseflow.geolocator.errors.ErrorCodes;
import com.baseflow.geolocator.location.LocationClient;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
class LocationManagerClient implements LocationClient, LocationListenerCompat {
    public Context ColorUtils;
    private ErrorCallback ColorUtilsCompanion;
    private boolean FlutterError = false;
    private Location IsEnabledMessage;
    private String IsEnabledMessageCompanion;
    private final LocationManager Messages_gKt;
    private final NmeaClient ToggleMessageCompanion;
    private final LocationOptions WakelockPlusApi;
    private PositionChangedCallback WakelockPlusApiCompanion;

    @Override // com.baseflow.geolocator.location.LocationClient
    public final boolean IsEnabledMessageCompanion(int i, int i2) {
        return false;
    }

    @Override // androidx.core.location.LocationListenerCompat, android.location.LocationListener
    public void onProviderEnabled(String str) {
    }

    public LocationManagerClient(Context context, LocationOptions locationOptions) {
        this.Messages_gKt = (LocationManager) context.getSystemService(FirebaseAnalytics.Param.LOCATION);
        this.WakelockPlusApi = locationOptions;
        this.ColorUtils = context;
        this.ToggleMessageCompanion = new NmeaClient(context, locationOptions);
    }

    private static boolean ColorUtils(Location location, Location location2) {
        if (location2 == null) {
            return true;
        }
        long time = location.getTime() - location2.getTime();
        boolean z = time > 120000;
        boolean z2 = time < -120000;
        boolean z3 = time > 0;
        if (z) {
            return true;
        }
        if (z2) {
            return false;
        }
        float accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        boolean z4 = accuracy > 0.0f;
        boolean z5 = accuracy < 0.0f;
        boolean z6 = accuracy > 200.0f;
        boolean zEquals = location.getProvider() != null ? location.getProvider().equals(location2.getProvider()) : false;
        if (z5) {
            return true;
        }
        if (!z3 || z4) {
            return z3 && !z6 && zEquals;
        }
        return true;
    }

    /* JADX INFO: renamed from: com.baseflow.geolocator.location.LocationManagerClient$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ColorUtilsCompanion;

        static {
            int[] iArr = new int[LocationAccuracy.values().length];
            ColorUtilsCompanion = iArr;
            try {
                iArr[LocationAccuracy.lowest.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ColorUtilsCompanion[LocationAccuracy.low.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ColorUtilsCompanion[LocationAccuracy.high.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ColorUtilsCompanion[LocationAccuracy.best.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                ColorUtilsCompanion[LocationAccuracy.bestForNavigation.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                ColorUtilsCompanion[LocationAccuracy.medium.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @Override // com.baseflow.geolocator.location.LocationClient
    public final void ColorUtils(LocationServiceListener locationServiceListener) {
        if (this.Messages_gKt == null) {
            locationServiceListener.ColorUtilsCompanion(false);
        } else {
            locationServiceListener.ColorUtilsCompanion(LocationClient.CC.IsEnabledMessageCompanion(this.ColorUtils));
        }
    }

    @Override // com.baseflow.geolocator.location.LocationClient
    public final void IsEnabledMessageCompanion(PositionChangedCallback positionChangedCallback, ErrorCallback errorCallback) {
        Iterator<String> it = this.Messages_gKt.getProviders(true).iterator();
        Location location = null;
        while (it.hasNext()) {
            Location lastKnownLocation = this.Messages_gKt.getLastKnownLocation(it.next());
            if (lastKnownLocation != null && ColorUtils(lastKnownLocation, location)) {
                location = lastKnownLocation;
            }
        }
        positionChangedCallback.IsEnabledMessage(location);
    }

    @Override // com.baseflow.geolocator.location.LocationClient
    public final void FlutterError() {
        this.FlutterError = false;
        this.ToggleMessageCompanion.IsEnabledMessageCompanion();
        this.Messages_gKt.removeUpdates(this);
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        synchronized (this) {
            if (ColorUtils(location, this.IsEnabledMessage)) {
                this.IsEnabledMessage = location;
                if (this.WakelockPlusApiCompanion != null) {
                    this.ToggleMessageCompanion.FlutterError(location);
                    this.WakelockPlusApiCompanion.IsEnabledMessage(this.IsEnabledMessage);
                }
            }
        }
    }

    @Override // androidx.core.location.LocationListenerCompat, android.location.LocationListener
    public void onStatusChanged(String str, int i, Bundle bundle) {
        if (i == 2) {
            onProviderEnabled(str);
        } else if (i == 0) {
            onProviderDisabled(str);
        }
    }

    @Override // androidx.core.location.LocationListenerCompat, android.location.LocationListener
    public void onProviderDisabled(String str) {
        if (str.equals(this.IsEnabledMessageCompanion)) {
            if (this.FlutterError) {
                this.Messages_gKt.removeUpdates(this);
            }
            ErrorCallback errorCallback = this.ColorUtilsCompanion;
            if (errorCallback != null) {
                errorCallback.ColorUtils(ErrorCodes.locationServicesDisabled);
            }
            this.IsEnabledMessageCompanion = null;
        }
    }

    @Override // com.baseflow.geolocator.location.LocationClient
    public final void ColorUtils(Activity activity, PositionChangedCallback positionChangedCallback, ErrorCallback errorCallback) {
        long j;
        float f;
        String str;
        if (!LocationClient.CC.IsEnabledMessageCompanion(this.ColorUtils)) {
            errorCallback.ColorUtils(ErrorCodes.locationServicesDisabled);
            return;
        }
        this.WakelockPlusApiCompanion = positionChangedCallback;
        this.ColorUtilsCompanion = errorCallback;
        LocationAccuracy locationAccuracy = LocationAccuracy.best;
        LocationOptions locationOptions = this.WakelockPlusApi;
        int i = 102;
        if (locationOptions != null) {
            float f2 = locationOptions.ColorUtils;
            LocationAccuracy locationAccuracy2 = this.WakelockPlusApi.FlutterError;
            j = locationAccuracy2 == LocationAccuracy.lowest ? Long.MAX_VALUE : this.WakelockPlusApi.ColorUtilsCompanion;
            int i2 = AnonymousClass1.ColorUtilsCompanion[locationAccuracy2.ordinal()];
            if (i2 == 1 || i2 == 2) {
                i = 104;
            } else if (i2 == 3 || i2 == 4 || i2 == 5) {
                i = 100;
            }
            f = f2;
            locationAccuracy = locationAccuracy2;
        } else {
            j = 0;
            f = 0.0f;
        }
        List<String> providers = this.Messages_gKt.getProviders(true);
        if (locationAccuracy == LocationAccuracy.lowest) {
            str = "passive";
        } else {
            str = "fused";
            if (!providers.contains("fused") || Build.VERSION.SDK_INT < 31) {
                str = "gps";
                if (!providers.contains("gps")) {
                    str = "network";
                    if (!providers.contains("network")) {
                        str = !providers.isEmpty() ? providers.get(0) : null;
                    }
                }
            }
        }
        this.IsEnabledMessageCompanion = str;
        if (str == null) {
            errorCallback.ColorUtils(ErrorCodes.locationServicesDisabled);
            return;
        }
        LocationRequestCompat locationRequestCompatIsEnabledMessageCompanion = new LocationRequestCompat.Builder(j).ColorUtils(f).ColorUtilsCompanion(i).IsEnabledMessageCompanion();
        this.FlutterError = true;
        this.ToggleMessageCompanion.IsEnabledMessage();
        LocationManagerCompat.FlutterError(this.Messages_gKt, this.IsEnabledMessageCompanion, locationRequestCompatIsEnabledMessageCompanion, this, Looper.getMainLooper());
    }

    @Override // androidx.core.location.LocationListenerCompat, android.location.LocationListener
    public /* synthetic */ void onLocationChanged(List list) {
        LocationListenerCompat.CC.FlutterError(this, list);
    }

    @Override // androidx.core.location.LocationListenerCompat, android.location.LocationListener
    public /* synthetic */ void onFlushComplete(int i) {
        LocationListenerCompat.CC.FlutterError(this, i);
    }
}
