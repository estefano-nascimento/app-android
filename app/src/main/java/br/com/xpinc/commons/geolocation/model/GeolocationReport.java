package br.com.xpinc.commons.geolocation.model;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\"\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b#\u0010\u000b"}, d2 = {"Lbr/com/xpinc/commons/geolocation/model/GeolocationReport;", "", "", "accuracyInMeters", "", Constants.TIMESTAMP, "geoLatitude", "geoLongitude", "<init>", "(DJDD)V", "component1", "()D", "component2", "()J", "component3", "component4", "copy", "(DJDD)Lbr/com/xpinc/commons/geolocation/model/GeolocationReport;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "D", "getAccuracyInMeters", "setAccuracyInMeters", "(D)V", "J", "getTimestamp", "getGeoLatitude", "getGeoLongitude"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GeolocationReport {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private double accuracyInMeters;
    private final double geoLatitude;
    private final double geoLongitude;
    private final long timestamp;

    public GeolocationReport(double d, long j, double d2, double d3) {
        this.accuracyInMeters = d;
        this.timestamp = j;
        this.geoLatitude = d2;
        this.geoLongitude = d3;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.accuracyInMeters;
        long j = this.timestamp;
        double d2 = this.geoLatitude;
        double d3 = this.geoLongitude;
        StringBuilder sb = new StringBuilder("GeolocationReport(accuracyInMeters=");
        sb.append(d);
        sb.append(", timestamp=");
        sb.append(j);
        sb.append(", geoLatitude=");
        sb.append(d2);
        sb.append(", geoLongitude=");
        sb.append(d3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 27 / 0;
        }
        return string;
    }

    public final void setAccuracyInMeters(double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 59;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.accuracyInMeters = d;
        int i5 = i2 + 63;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((((UByte$$ExternalSyntheticBackport0.m(this.accuracyInMeters) * 31) + UByte$$ExternalSyntheticBackport0.m(this.timestamp)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.geoLatitude)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.geoLongitude);
        int i4 = ColorUtils + 19;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iM;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long getTimestamp() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 109;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        long j = this.timestamp;
        int i5 = i2 + 101;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 45 / 0;
        }
        return j;
    }

    public final double getGeoLongitude() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.geoLongitude;
        int i4 = i3 + 97;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double getGeoLatitude() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.geoLatitude;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getAccuracyInMeters() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 53;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.accuracyInMeters;
        int i5 = i2 + 31;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 83;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof GeolocationReport)) {
            int i7 = i2 + 85;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        GeolocationReport geolocationReport = (GeolocationReport) other;
        if (Double.compare(this.accuracyInMeters, geolocationReport.accuracyInMeters) != 0) {
            int i9 = ColorUtilsCompanion + 25;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (this.timestamp != geolocationReport.timestamp) {
            return false;
        }
        if (Double.compare(this.geoLatitude, geolocationReport.geoLatitude) != 0) {
            int i11 = ColorUtils + 87;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (Double.compare(this.geoLongitude, geolocationReport.geoLongitude) == 0) {
            return true;
        }
        int i13 = ColorUtilsCompanion + 91;
        ColorUtils = i13 % 128;
        int i14 = i13 % 2;
        return false;
    }

    public final GeolocationReport copy(double accuracyInMeters, long timestamp, double geoLatitude, double geoLongitude) {
        int i = 2 % 2;
        GeolocationReport geolocationReport = new GeolocationReport(accuracyInMeters, timestamp, geoLatitude, geoLongitude);
        int i2 = ColorUtilsCompanion + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return geolocationReport;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 51;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.geoLongitude;
        int i5 = i2 + 49;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        double d = this.geoLatitude;
        int i5 = i3 + 13;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final long component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        long j = this.timestamp;
        int i5 = i3 + 33;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return j;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.accuracyInMeters;
        }
        throw null;
    }

    public static /* synthetic */ GeolocationReport copy$default(GeolocationReport geolocationReport, double d, long j, double d2, double d3, int i, Object obj) {
        double d4;
        double d5;
        double d6;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            d4 = geolocationReport.accuracyInMeters;
            int i3 = ColorUtils + 23;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            d4 = d;
        }
        long j2 = (i & 2) != 0 ? geolocationReport.timestamp : j;
        if ((i & 4) != 0) {
            d5 = geolocationReport.geoLatitude;
            int i5 = ColorUtilsCompanion + 111;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        } else {
            d5 = d2;
        }
        if ((i & 8) != 0) {
            int i7 = ColorUtils;
            int i8 = i7 + 1;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            d6 = geolocationReport.geoLongitude;
            int i10 = i7 + 115;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
        } else {
            d6 = d3;
        }
        return geolocationReport.copy(d4, j2, d5, d6);
    }
}
