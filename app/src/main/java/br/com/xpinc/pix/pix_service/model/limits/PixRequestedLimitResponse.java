package br.com.xpinc.pix.pix_service.model.limits;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/limits/PixRequestedLimitResponse;", "", "", "applyTime", "requestedTime", "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;D)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()D", "copy", "(Ljava/lang/String;Ljava/lang/String;D)Lbr/com/xpinc/pix/pix_service/model/limits/PixRequestedLimitResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getApplyTime", "getRequestedTime", "D", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixRequestedLimitResponse {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final String applyTime;
    private final String requestedTime;
    private final double value;

    public PixRequestedLimitResponse(String str, String str2, double d) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.applyTime = str;
        this.requestedTime = str2;
        this.value = d;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.applyTime;
        String str2 = this.requestedTime;
        double d = this.value;
        StringBuilder sb = new StringBuilder("PixRequestedLimitResponse(applyTime=");
        sb.append(str);
        sb.append(", requestedTime=");
        sb.append(str2);
        sb.append(", value=");
        sb.append(d);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtils = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (((this.applyTime.hashCode() * 74) - this.requestedTime.hashCode()) / 120) >>> UByte$$ExternalSyntheticBackport0.m(this.value) : (((this.applyTime.hashCode() * 31) + this.requestedTime.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.value);
        int i3 = ColorUtils + 91;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final double getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.value;
        }
        throw null;
    }

    public final String getRequestedTime() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            str = this.requestedTime;
            int i4 = 59 / 0;
        } else {
            str = this.requestedTime;
        }
        int i5 = i3 + 111;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getApplyTime() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.applyTime;
        if (i3 != 0) {
            int i4 = 28 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 69;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixRequestedLimitResponse)) {
            int i5 = i2 + 29;
            IsEnabledMessageCompanion = i5 % 128;
            return i5 % 2 != 0;
        }
        PixRequestedLimitResponse pixRequestedLimitResponse = (PixRequestedLimitResponse) other;
        if (!Intrinsics.areEqual(this.applyTime, pixRequestedLimitResponse.applyTime)) {
            int i6 = IsEnabledMessageCompanion + 23;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.requestedTime, pixRequestedLimitResponse.requestedTime)) {
            int i8 = IsEnabledMessageCompanion + 119;
            ColorUtils = i8 % 128;
            return i8 % 2 == 0;
        }
        if (Double.compare(this.value, pixRequestedLimitResponse.value) == 0) {
            return true;
        }
        int i9 = IsEnabledMessageCompanion + 31;
        ColorUtils = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final PixRequestedLimitResponse copy(String applyTime, String requestedTime, double value) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(applyTime, "");
        Intrinsics.checkNotNullParameter(requestedTime, "");
        PixRequestedLimitResponse pixRequestedLimitResponse = new PixRequestedLimitResponse(applyTime, requestedTime, value);
        int i2 = ColorUtils + 99;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return pixRequestedLimitResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.value;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 75;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.requestedTime;
        int i4 = i2 + 59;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.applyTime;
        if (i3 != 0) {
            int i4 = 42 / 0;
        }
        return str;
    }

    public static /* synthetic */ PixRequestedLimitResponse copy$default(PixRequestedLimitResponse pixRequestedLimitResponse, String str, String str2, double d, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 17;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0 && (i & 1) != 0) {
            str = pixRequestedLimitResponse.applyTime;
        }
        if ((i & 2) != 0) {
            str2 = pixRequestedLimitResponse.requestedTime;
            int i5 = i3 + 87;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 4) != 0) {
            d = pixRequestedLimitResponse.value;
        }
        return pixRequestedLimitResponse.copy(str, str2, d);
    }
}
