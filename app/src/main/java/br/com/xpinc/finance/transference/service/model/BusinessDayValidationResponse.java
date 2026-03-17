package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/BusinessDayValidationResponse;", "", "", "date", "", "hasDateBeenChanged", "<init>", "(Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lbr/com/xpinc/finance/transference/service/model/BusinessDayValidationResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDate", "Z", "getHasDateBeenChanged"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BusinessDayValidationResponse {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String date;
    private final boolean hasDateBeenChanged;

    public BusinessDayValidationResponse(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        this.date = str;
        this.hasDateBeenChanged = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.date;
        boolean z = this.hasDateBeenChanged;
        StringBuilder sb = new StringBuilder("BusinessDayValidationResponse(date=");
        sb.append(str);
        sb.append(", hasDateBeenChanged=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 28 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.date.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.hasDateBeenChanged);
        int i4 = ColorUtils + 97;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final boolean getHasDateBeenChanged() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.hasDateBeenChanged;
        if (i3 == 0) {
            int i4 = 7 / 0;
        }
        return z;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 9;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.date;
        int i5 = i2 + 85;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 29 / 0;
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if ((!(r7 instanceof br.com.xpinc.finance.transference.service.model.BusinessDayValidationResponse)) == true) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        r7 = (br.com.xpinc.finance.transference.service.model.BusinessDayValidationResponse) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.date, r7.date) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        if (r6.hasDateBeenChanged == r7.hasDateBeenChanged) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
    
        r3 = r3 + 35;
        br.com.xpinc.finance.transference.service.model.BusinessDayValidationResponse.FlutterError = r3 % 128;
        r3 = r3 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r1 = r1 + 7;
        br.com.xpinc.finance.transference.service.model.BusinessDayValidationResponse.ColorUtils = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.service.model.BusinessDayValidationResponse.FlutterError
            int r2 = r1 + 5
            int r3 = r2 % 128
            br.com.xpinc.finance.transference.service.model.BusinessDayValidationResponse.ColorUtils = r3
            int r2 = r2 % r0
            r4 = 1
            r5 = 0
            if (r2 != 0) goto L16
            r2 = 68
            int r2 = r2 / r5
            if (r6 != r7) goto L20
            goto L18
        L16:
            if (r6 != r7) goto L20
        L18:
            int r1 = r1 + 7
            int r7 = r1 % 128
            br.com.xpinc.finance.transference.service.model.BusinessDayValidationResponse.ColorUtils = r7
            int r1 = r1 % r0
            return r4
        L20:
            boolean r1 = r7 instanceof br.com.xpinc.finance.transference.service.model.BusinessDayValidationResponse
            r1 = r1 ^ r4
            if (r1 == r4) goto L3a
            br.com.xpinc.finance.transference.service.model.BusinessDayValidationResponse r7 = (br.com.xpinc.finance.transference.service.model.BusinessDayValidationResponse) r7
            java.lang.String r0 = r6.date
            java.lang.String r1 = r7.date
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L32
            return r5
        L32:
            boolean r0 = r6.hasDateBeenChanged
            boolean r7 = r7.hasDateBeenChanged
            if (r0 == r7) goto L39
            return r5
        L39:
            return r4
        L3a:
            int r3 = r3 + 35
            int r7 = r3 % 128
            br.com.xpinc.finance.transference.service.model.BusinessDayValidationResponse.FlutterError = r7
            int r3 = r3 % r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.service.model.BusinessDayValidationResponse.equals(java.lang.Object):boolean");
    }

    public final BusinessDayValidationResponse copy(String date, boolean hasDateBeenChanged) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(date, "");
        BusinessDayValidationResponse businessDayValidationResponse = new BusinessDayValidationResponse(date, hasDateBeenChanged);
        int i2 = ColorUtils + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return businessDayValidationResponse;
    }

    public final boolean component2() {
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 119;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            z = this.hasDateBeenChanged;
            int i4 = 94 / 0;
        } else {
            z = this.hasDateBeenChanged;
        }
        int i5 = i2 + 41;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.date;
        if (i3 == 0) {
            int i4 = 6 / 0;
        }
        return str;
    }

    public static /* synthetic */ BusinessDayValidationResponse copy$default(BusinessDayValidationResponse businessDayValidationResponse, String str, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 5;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str = businessDayValidationResponse.date;
        }
        if ((i & 2) != 0) {
            z = businessDayValidationResponse.hasDateBeenChanged;
            int i6 = i4 + 25;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
        return businessDayValidationResponse.copy(str, z);
    }
}
