package br.com.xpinc.finance.digitalaccount.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/service/model/IsFlutterHomeAvailableResponse;", "", "", "result", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/finance/digitalaccount/service/model/IsFlutterHomeAvailableResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getResult"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class IsFlutterHomeAvailableResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final boolean result;

    public IsFlutterHomeAvailableResponse(boolean z) {
        this.result = z;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.result;
        StringBuilder sb = new StringBuilder("IsFlutterHomeAvailableResponse(result=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.result;
        if (i3 != 0) {
            return UByte$$ExternalSyntheticBackport0.m(z);
        }
        UByte$$ExternalSyntheticBackport0.m(z);
        throw null;
    }

    public final boolean getResult() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 91;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.result;
        int i5 = i2 + 59;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 107;
            FlutterError = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof IsFlutterHomeAvailableResponse)) {
            return false;
        }
        if (this.result != ((IsFlutterHomeAvailableResponse) other).result) {
            int i3 = FlutterError + 31;
            ColorUtils = i3 % 128;
            return i3 % 2 != 0;
        }
        int i4 = FlutterError + 35;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    public final IsFlutterHomeAvailableResponse copy(boolean result) {
        int i = 2 % 2;
        IsFlutterHomeAvailableResponse isFlutterHomeAvailableResponse = new IsFlutterHomeAvailableResponse(result);
        int i2 = FlutterError + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return isFlutterHomeAvailableResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.result;
        int i4 = i3 + 85;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public static /* synthetic */ IsFlutterHomeAvailableResponse copy$default(IsFlutterHomeAvailableResponse isFlutterHomeAvailableResponse, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 125;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            z = isFlutterHomeAvailableResponse.result;
            int i6 = i3 + 11;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
        IsFlutterHomeAvailableResponse isFlutterHomeAvailableResponseCopy = isFlutterHomeAvailableResponse.copy(z);
        int i8 = ColorUtils + 41;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        return isFlutterHomeAvailableResponseCopy;
    }
}
