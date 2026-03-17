package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\b"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixCoordinatesResponse;", "", "", "lat", "lng", "<init>", "(DD)V", "component1", "()D", "component2", "copy", "(DD)Lbr/com/xpinc/pix/pix_service/model/PixCoordinatesResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "D", "getLat", "getLng"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixCoordinatesResponse {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final double lat;
    private final double lng;

    public PixCoordinatesResponse(double d, double d2) {
        this.lat = d;
        this.lng = d2;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.lat;
        double d2 = this.lng;
        StringBuilder sb = new StringBuilder("PixCoordinatesResponse(lat=");
        sb.append(d);
        sb.append(", lng=");
        sb.append(d2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iM = (UByte$$ExternalSyntheticBackport0.m(this.lat) * 31) + UByte$$ExternalSyntheticBackport0.m(this.lng);
        int i4 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iM;
        }
        throw null;
    }

    public final double getLng() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 77;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.lng;
        int i4 = i2 + 13;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double getLat() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.lat;
        int i5 = i3 + 29;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 34 / 0;
        }
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixCoordinatesResponse)) {
            return false;
        }
        PixCoordinatesResponse pixCoordinatesResponse = (PixCoordinatesResponse) other;
        if (Double.compare(this.lat, pixCoordinatesResponse.lat) == 0) {
            return Double.compare(this.lng, pixCoordinatesResponse.lng) == 0;
        }
        int i3 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i3 % 128;
        return i3 % 2 != 0;
    }

    public final PixCoordinatesResponse copy(double lat, double lng) {
        int i = 2 % 2;
        PixCoordinatesResponse pixCoordinatesResponse = new PixCoordinatesResponse(lat, lng);
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixCoordinatesResponse;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.lng;
        if (i4 != 0) {
            int i5 = 79 / 0;
        }
        int i6 = i3 + 33;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return d;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.lat;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PixCoordinatesResponse copy$default(PixCoordinatesResponse pixCoordinatesResponse, double d, double d2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 61;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 21;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            d = pixCoordinatesResponse.lat;
            if (i7 == 0) {
                int i8 = 92 / 0;
            }
        }
        if ((i & 2) != 0) {
            d2 = pixCoordinatesResponse.lng;
            int i9 = ColorUtilsCompanion + 27;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
        }
        return pixCoordinatesResponse.copy(d, d2);
    }
}
