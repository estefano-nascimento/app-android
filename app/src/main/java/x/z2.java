package x;

import android.content.Context;
import android.os.Looper;
import androidx.core.app.ActivityCompat;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class z2 implements k, f {
    public final FusedLocationProviderClient ColorUtils;
    public final Context ColorUtilsCompanion;
    public y2 FlutterError;
    public final m4 IsEnabledMessage;
    public final v IsEnabledMessageCompanion;
    public final AtomicBoolean ToggleMessage;

    private void ColorUtils() {
        AtomicBoolean atomicBoolean;
        if (this.ToggleMessage.get()) {
            return;
        }
        boolean z = false;
        LocationRequest.Builder granularity = new LocationRequest.Builder(100, TimeUnit.SECONDS.toMillis(15L)).setGranularity(0);
        Intrinsics.checkNotNullExpressionValue(granularity, "");
        LocationRequest locationRequestBuild = granularity.build();
        Intrinsics.checkNotNullExpressionValue(locationRequestBuild, "");
        if (ActivityCompat.checkSelfPermission(this.ColorUtilsCompanion, "android.permission.ACCESS_FINE_LOCATION") == 0 || ActivityCompat.checkSelfPermission(this.ColorUtilsCompanion, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            FusedLocationProviderClient fusedLocationProviderClient = this.ColorUtils;
            y2 y2Var = this.FlutterError;
            if (y2Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                y2Var = null;
            }
            fusedLocationProviderClient.requestLocationUpdates(locationRequestBuild, y2Var, Looper.getMainLooper());
            atomicBoolean = this.ToggleMessage;
            z = true;
        } else {
            atomicBoolean = this.ToggleMessage;
        }
        atomicBoolean.set(z);
    }

    private void WakelockPlusApi() {
        if (ActivityCompat.checkSelfPermission(this.ColorUtilsCompanion, "android.permission.ACCESS_FINE_LOCATION") == 0 || ActivityCompat.checkSelfPermission(this.ColorUtilsCompanion, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            if (this.ToggleMessage.get()) {
                return;
            }
            ColorUtils();
        } else if (this.ToggleMessage.get()) {
            ToggleMessage();
        }
    }

    @Override // x.k
    public final void FlutterError() {
        this.FlutterError = new y2(this);
    }

    @Override // x.f
    public final void IsEnabledMessageCompanion() {
        WakelockPlusApi();
    }

    private void ToggleMessage() {
        if (this.ToggleMessage.get()) {
            FusedLocationProviderClient fusedLocationProviderClient = this.ColorUtils;
            y2 y2Var = this.FlutterError;
            if (y2Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                y2Var = null;
            }
            fusedLocationProviderClient.removeLocationUpdates(y2Var);
            this.ToggleMessage.set(false);
        }
    }

    @Override // x.k
    public final void ColorUtilsCompanion() {
        ToggleMessage();
    }

    @Override // x.k
    public final void IsEnabledMessage() {
        WakelockPlusApi();
    }

    public z2(Context context, v vVar, n4 n4Var) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(vVar, "");
        Intrinsics.checkNotNullParameter(n4Var, "");
        this.ColorUtilsCompanion = context;
        this.IsEnabledMessageCompanion = vVar;
        this.IsEnabledMessage = n4Var;
        FusedLocationProviderClient fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(context);
        Intrinsics.checkNotNullExpressionValue(fusedLocationProviderClient, "");
        this.ColorUtils = fusedLocationProviderClient;
        this.ToggleMessage = new AtomicBoolean(false);
    }
}
