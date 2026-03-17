package x;

import android.content.ContentResolver;
import android.content.Context;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.nfc.NfcManager;
import android.os.Build;
import android.provider.Settings;
import androidx.core.content.ContextCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class y0 {
    public static final boolean Messages_gKt(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        return ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    public static final boolean WakelockPlusApi(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        return ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    public static final NfcManager ColorUtils(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService("nfc");
        Intrinsics.checkNotNull(systemService, "");
        return (NfcManager) systemService;
    }

    public static final LocationManager ColorUtilsCompanion(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService(FirebaseAnalytics.Param.LOCATION);
        Intrinsics.checkNotNull(systemService, "");
        return (LocationManager) systemService;
    }

    public static final String IsEnabledMessageCompanion(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public static final String IsEnabledMessage(Context context) {
        w0 w0Var;
        String str;
        Intrinsics.checkNotNullParameter(context, "");
        int i = Build.VERSION.SDK_INT;
        ContentResolver contentResolver = context.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "");
        if (i > 24) {
            w0Var = w0.GLOBAL;
            str = "device_name";
        } else {
            w0Var = w0.SECURE;
            str = "bluetooth_name";
        }
        return x0.IsEnabledMessage(contentResolver, str, w0Var, "_IV_");
    }

    public static final ConnectivityManager FlutterError(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getApplicationContext().getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "");
        return (ConnectivityManager) systemService;
    }
}
