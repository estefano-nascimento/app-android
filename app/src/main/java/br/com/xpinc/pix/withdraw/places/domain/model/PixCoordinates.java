package br.com.xpinc.pix.withdraw.places.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\b"}, d2 = {"Lbr/com/xpinc/pix/withdraw/places/domain/model/PixCoordinates;", "", "", "lat", "lng", "<init>", "(DD)V", "component1", "()D", "component2", "copy", "(DD)Lbr/com/xpinc/pix/withdraw/places/domain/model/PixCoordinates;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "D", "getLat", "getLng"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixCoordinates {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final double lat;
    private final double lng;

    public PixCoordinates(double d, double d2) {
        this.lat = d;
        this.lng = d2;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.lat;
        double d2 = this.lng;
        StringBuilder sb = new StringBuilder("PixCoordinates(lat=");
        sb.append(d);
        sb.append(", lng=");
        sb.append(d2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i2 % 128;
        return i2 % 2 != 0 ? (UByte$$ExternalSyntheticBackport0.m(this.lat) * 74) >> UByte$$ExternalSyntheticBackport0.m(this.lng) : (UByte$$ExternalSyntheticBackport0.m(this.lat) * 31) + UByte$$ExternalSyntheticBackport0.m(this.lng);
    }

    public final double getLng() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.lng;
        }
        int i3 = 30 / 0;
        return this.lng;
    }

    public final double getLat() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        double d = this.lat;
        int i5 = i3 + 81;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r8 instanceof br.com.xpinc.pix.withdraw.places.domain.model.PixCoordinates) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r8 = (br.com.xpinc.pix.withdraw.places.domain.model.PixCoordinates) r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (java.lang.Double.compare(r7.lat, r8.lat) == 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        r8 = br.com.xpinc.pix.withdraw.places.domain.model.PixCoordinates.IsEnabledMessageCompanion + 1;
        r1 = r8 % 128;
        br.com.xpinc.pix.withdraw.places.domain.model.PixCoordinates.IsEnabledMessage = r1;
        r8 = r8 % 2;
        r1 = r1 + 45;
        br.com.xpinc.pix.withdraw.places.domain.model.PixCoordinates.IsEnabledMessageCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0040, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0049, code lost:
    
        if (java.lang.Double.compare(r7.lng, r8.lng) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r7 == r8) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r7 == r8) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r1 = r1 + 101;
        br.com.xpinc.pix.withdraw.places.domain.model.PixCoordinates.IsEnabledMessageCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r8) {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.pix.withdraw.places.domain.model.PixCoordinates.IsEnabledMessage
            int r2 = r1 + 9
            int r3 = r2 % 128
            br.com.xpinc.pix.withdraw.places.domain.model.PixCoordinates.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L16
            r2 = 54
            int r2 = r2 / r4
            if (r7 != r8) goto L20
            goto L18
        L16:
            if (r7 != r8) goto L20
        L18:
            int r1 = r1 + 101
            int r8 = r1 % 128
            br.com.xpinc.pix.withdraw.places.domain.model.PixCoordinates.IsEnabledMessageCompanion = r8
            int r1 = r1 % r0
            return r3
        L20:
            boolean r1 = r8 instanceof br.com.xpinc.pix.withdraw.places.domain.model.PixCoordinates
            if (r1 != 0) goto L25
            return r4
        L25:
            br.com.xpinc.pix.withdraw.places.domain.model.PixCoordinates r8 = (br.com.xpinc.pix.withdraw.places.domain.model.PixCoordinates) r8
            double r1 = r7.lat
            double r5 = r8.lat
            int r1 = java.lang.Double.compare(r1, r5)
            if (r1 == 0) goto L41
            int r8 = br.com.xpinc.pix.withdraw.places.domain.model.PixCoordinates.IsEnabledMessageCompanion
            int r8 = r8 + r3
            int r1 = r8 % 128
            br.com.xpinc.pix.withdraw.places.domain.model.PixCoordinates.IsEnabledMessage = r1
            int r8 = r8 % r0
            int r1 = r1 + 45
            int r8 = r1 % 128
            br.com.xpinc.pix.withdraw.places.domain.model.PixCoordinates.IsEnabledMessageCompanion = r8
            int r1 = r1 % r0
            return r4
        L41:
            double r0 = r7.lng
            double r5 = r8.lng
            int r8 = java.lang.Double.compare(r0, r5)
            if (r8 == 0) goto L4c
            return r4
        L4c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.withdraw.places.domain.model.PixCoordinates.equals(java.lang.Object):boolean");
    }

    public final PixCoordinates copy(double lat, double lng) {
        int i = 2 % 2;
        PixCoordinates pixCoordinates = new PixCoordinates(lat, lng);
        int i2 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return pixCoordinates;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.lng;
        if (i4 == 0) {
            int i5 = 59 / 0;
        }
        int i6 = i3 + 111;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return d;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.lat;
        if (i4 == 0) {
            int i5 = 55 / 0;
        }
        int i6 = i3 + 37;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return d;
    }

    public static /* synthetic */ PixCoordinates copy$default(PixCoordinates pixCoordinates, double d, double d2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 117;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 43;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            d = pixCoordinates.lat;
        }
        if ((i & 2) != 0) {
            d2 = pixCoordinates.lng;
            int i8 = i3 + 115;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
        }
        return pixCoordinates.copy(d, d2);
    }
}
