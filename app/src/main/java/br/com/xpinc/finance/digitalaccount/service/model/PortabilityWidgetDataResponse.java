package br.com.xpinc.finance.digitalaccount.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/service/model/PortabilityWidgetDataResponse;", "", "", "bankCode", "bankName", "Lbr/com/xpinc/finance/digitalaccount/service/model/PortabilityWidgetStatusResponse;", "status", "daysLeft", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/digitalaccount/service/model/PortabilityWidgetStatusResponse;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/finance/digitalaccount/service/model/PortabilityWidgetStatusResponse;", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/digitalaccount/service/model/PortabilityWidgetStatusResponse;Ljava/lang/String;)Lbr/com/xpinc/finance/digitalaccount/service/model/PortabilityWidgetDataResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getBankCode", "getBankName", "Lbr/com/xpinc/finance/digitalaccount/service/model/PortabilityWidgetStatusResponse;", "getStatus", "getDaysLeft"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PortabilityWidgetDataResponse {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String bankCode;
    private final String bankName;
    private final String daysLeft;
    private final PortabilityWidgetStatusResponse status;

    public PortabilityWidgetDataResponse(String str, String str2, PortabilityWidgetStatusResponse portabilityWidgetStatusResponse, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(portabilityWidgetStatusResponse, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.bankCode = str;
        this.bankName = str2;
        this.status = portabilityWidgetStatusResponse;
        this.daysLeft = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.bankCode;
        String str2 = this.bankName;
        PortabilityWidgetStatusResponse portabilityWidgetStatusResponse = this.status;
        String str3 = this.daysLeft;
        StringBuilder sb = new StringBuilder("PortabilityWidgetDataResponse(bankCode=");
        sb.append(str);
        sb.append(", bankName=");
        sb.append(str2);
        sb.append(", status=");
        sb.append(portabilityWidgetStatusResponse);
        sb.append(", daysLeft=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.bankCode.hashCode() * 31) + this.bankName.hashCode()) * 31) + this.status.hashCode()) * 31) + this.daysLeft.hashCode();
        int i4 = ColorUtils + 19;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 38 / 0;
        }
        return iHashCode;
    }

    public final PortabilityWidgetStatusResponse getStatus() {
        PortabilityWidgetStatusResponse portabilityWidgetStatusResponse;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 31;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            portabilityWidgetStatusResponse = this.status;
            int i4 = 33 / 0;
        } else {
            portabilityWidgetStatusResponse = this.status;
        }
        int i5 = i2 + 25;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return portabilityWidgetStatusResponse;
    }

    public final String getDaysLeft() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.daysLeft;
        }
        throw null;
    }

    public final String getBankName() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 47;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.bankName;
            int i4 = 19 / 0;
        } else {
            str = this.bankName;
        }
        int i5 = i2 + 111;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBankCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.bankCode;
        int i5 = i3 + 117;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 55 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortabilityWidgetDataResponse)) {
            return false;
        }
        PortabilityWidgetDataResponse portabilityWidgetDataResponse = (PortabilityWidgetDataResponse) other;
        if (!Intrinsics.areEqual(this.bankCode, portabilityWidgetDataResponse.bankCode)) {
            int i4 = ColorUtils + 113;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.bankName, portabilityWidgetDataResponse.bankName)) {
            int i6 = ColorUtils + 65;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.status, portabilityWidgetDataResponse.status)) {
            return Intrinsics.areEqual(this.daysLeft, portabilityWidgetDataResponse.daysLeft);
        }
        int i8 = ColorUtils + 107;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final PortabilityWidgetDataResponse copy(String bankCode, String bankName, PortabilityWidgetStatusResponse status, String daysLeft) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankCode, "");
        Intrinsics.checkNotNullParameter(bankName, "");
        Intrinsics.checkNotNullParameter(status, "");
        Intrinsics.checkNotNullParameter(daysLeft, "");
        PortabilityWidgetDataResponse portabilityWidgetDataResponse = new PortabilityWidgetDataResponse(bankCode, bankName, status, daysLeft);
        int i2 = FlutterError + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 11 / 0;
        }
        return portabilityWidgetDataResponse;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.daysLeft;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PortabilityWidgetStatusResponse component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 105;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        PortabilityWidgetStatusResponse portabilityWidgetStatusResponse = this.status;
        int i5 = i2 + 83;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return portabilityWidgetStatusResponse;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.bankName;
        int i5 = i2 + 115;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 1;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.bankCode;
        int i4 = i2 + 117;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PortabilityWidgetDataResponse copy$default(PortabilityWidgetDataResponse portabilityWidgetDataResponse, String str, String str2, PortabilityWidgetStatusResponse portabilityWidgetStatusResponse, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 109;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            str = portabilityWidgetDataResponse.bankCode;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtils + 95;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str2 = portabilityWidgetDataResponse.bankName;
        }
        if ((i & 4) != 0) {
            portabilityWidgetStatusResponse = portabilityWidgetDataResponse.status;
        }
        if ((i & 8) != 0) {
            str3 = portabilityWidgetDataResponse.daysLeft;
            int i7 = FlutterError + 39;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
        }
        return portabilityWidgetDataResponse.copy(str, str2, portabilityWidgetStatusResponse, str3);
    }
}
