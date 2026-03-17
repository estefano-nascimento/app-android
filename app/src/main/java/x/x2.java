package x;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
public final class x2 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final String ToggleMessage(Location location) {
        try {
            Result.Companion companion = Result.INSTANCE;
            if (location == null) {
                return "_NC_";
            }
            return String.valueOf(Build.VERSION.SDK_INT >= 31 ? location.isMock() : location.isFromMockProvider());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Object objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
            if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
                objM1872constructorimpl = "_EC_";
            }
            return (String) objM1872constructorimpl;
        }
    }

    public static final String ToggleMessageCompanion(Location location) {
        Object objM1872constructorimpl;
        String string;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (Build.VERSION.SDK_INT < 26 || location == null || (string = Float.valueOf(location.getVerticalAccuracyMeters()).toString()) == null) {
                string = "_NC_";
            }
            objM1872constructorimpl = Result.m1872constructorimpl(string);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            objM1872constructorimpl = "_EC_";
        }
        return (String) objM1872constructorimpl;
    }

    public static final String WakelockPlusApiCompanion(Location location) {
        String string;
        return (location == null || (string = Long.valueOf(location.getTime()).toString()) == null) ? "_NC_" : string;
    }

    public static final String WakelockPlusApi(Location location) {
        Object objM1872constructorimpl;
        String string;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (location == null || (string = Float.valueOf(location.getSpeed()).toString()) == null) {
                string = "_NC_";
            }
            objM1872constructorimpl = Result.m1872constructorimpl(string);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            objM1872constructorimpl = "_EC_";
        }
        return (String) objM1872constructorimpl;
    }

    public static final String Messages_gKt(Location location) {
        Object objM1872constructorimpl;
        String string;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (Build.VERSION.SDK_INT < 26 || location == null || (string = Float.valueOf(location.getSpeedAccuracyMetersPerSecond()).toString()) == null) {
                string = "_NC_";
            }
            objM1872constructorimpl = Result.m1872constructorimpl(string);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            objM1872constructorimpl = "_EC_";
        }
        return (String) objM1872constructorimpl;
    }

    public static final String ColorUtils(Location location) {
        String provider = location != null ? location.getProvider() : null;
        return provider == null ? "_NC_" : provider;
    }

    public static final String IsEnabledMessage(Location location) {
        String string;
        return (location == null || (string = Double.valueOf(location.getLongitude()).toString()) == null) ? "_NC_" : string;
    }

    public static final String ColorUtilsCompanion(Location location) {
        String string;
        return (location == null || (string = Double.valueOf(location.getLatitude()).toString()) == null) ? "_NC_" : string;
    }

    public static final String FlutterError(Location location) {
        String string;
        return (location == null || (string = Float.valueOf(location.getAccuracy()).toString()) == null) ? "_NC_" : string;
    }

    public static final LinkedHashMap IsEnabledMessage(LocationManager locationManager) {
        Intrinsics.checkNotNullParameter(locationManager, "");
        List<String> allProviders = locationManager.getAllProviders();
        Intrinsics.checkNotNullExpressionValue(allProviders, "");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(allProviders, 10)), 16));
        for (Object obj : allProviders) {
            linkedHashMap.put(obj, Boolean.valueOf(locationManager.isProviderEnabled((String) obj)));
        }
        return linkedHashMap;
    }

    public static final String IsEnabledMessageCompanion(Location location) {
        String string;
        return (location == null || (string = Double.valueOf(location.getAltitude()).toString()) == null) ? "_NC_" : string;
    }

    public static final String IsEnabledMessageCompanion(Context context) {
        Object objM1872constructorimpl;
        Intrinsics.checkNotNullParameter(context, "");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(String.valueOf(y0.ColorUtilsCompanion(context).isProviderEnabled("gps") ? 1 : 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            objM1872constructorimpl = "_EC_";
        }
        return (String) objM1872constructorimpl;
    }
}
