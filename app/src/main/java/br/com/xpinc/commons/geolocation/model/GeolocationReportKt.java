package br.com.xpinc.commons.geolocation.model;

import android.location.Location;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/location/Location;", "Lbr/com/xpinc/commons/geolocation/model/GeolocationReport;", "FlutterError", "(Landroid/location/Location;)Lbr/com/xpinc/commons/geolocation/model/GeolocationReport;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class GeolocationReportKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public static final GeolocationReport FlutterError(Location location) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(location, "");
        GeolocationReport geolocationReport = new GeolocationReport(location.getAccuracy(), location.getTime(), location.getLatitude(), location.getLongitude());
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 92 / 0;
        }
        return geolocationReport;
    }
}
