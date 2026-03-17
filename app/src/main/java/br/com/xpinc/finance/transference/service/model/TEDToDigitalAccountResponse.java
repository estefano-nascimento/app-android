package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JX\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0015J\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b\"\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b#\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b$\u0010\u000fR\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b\u000b\u0010\u0017"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/TEDToDigitalAccountResponse;", "", "", "amount", "requestDate", "beneficiaryName", "processDate", "correlationId", "", "status", "", "isBalanceBelowOneHundred", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()I", "component7", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)Lbr/com/xpinc/finance/transference/service/model/TEDToDigitalAccountResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getAmount", "getRequestDate", "getBeneficiaryName", "getProcessDate", "getCorrelationId", "I", "getStatus", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TEDToDigitalAccountResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String amount;
    private final String beneficiaryName;
    private final String correlationId;
    private final boolean isBalanceBelowOneHundred;
    private final String processDate;
    private final String requestDate;
    private final int status;

    public TEDToDigitalAccountResponse(String str, String str2, String str3, String str4, String str5, int i, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.amount = str;
        this.requestDate = str2;
        this.beneficiaryName = str3;
        this.processDate = str4;
        this.correlationId = str5;
        this.status = i;
        this.isBalanceBelowOneHundred = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TEDToDigitalAccountResponse(String str, String str2, String str3, String str4, String str5, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z2;
        if ((i2 & 64) != 0) {
            int i3 = ColorUtils;
            int i4 = i3 + 125;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 41;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 2 % 2;
            }
            z2 = false;
        } else {
            z2 = z;
        }
        this(str, str2, str3, str4, str5, i, z2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.amount;
        String str2 = this.requestDate;
        String str3 = this.beneficiaryName;
        String str4 = this.processDate;
        String str5 = this.correlationId;
        int i2 = this.status;
        boolean z = this.isBalanceBelowOneHundred;
        StringBuilder sb = new StringBuilder("TEDToDigitalAccountResponse(amount=");
        sb.append(str);
        sb.append(", requestDate=");
        sb.append(str2);
        sb.append(", beneficiaryName=");
        sb.append(str3);
        sb.append(", processDate=");
        sb.append(str4);
        sb.append(", correlationId=");
        sb.append(str5);
        sb.append(", status=");
        sb.append(i2);
        sb.append(", isBalanceBelowOneHundred=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 101;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final boolean isBalanceBelowOneHundred() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 103;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isBalanceBelowOneHundred;
        int i5 = i2 + 59;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.amount.hashCode();
        String str = this.requestDate;
        if (str == null) {
            int i4 = ColorUtils + 5;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int iHashCode3 = (((((((((((iHashCode2 * 31) + iHashCode) * 31) + this.beneficiaryName.hashCode()) * 31) + this.processDate.hashCode()) * 31) + this.correlationId.hashCode()) * 31) + this.status) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isBalanceBelowOneHundred);
        int i6 = ColorUtils + 53;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return iHashCode3;
        }
        throw null;
    }

    public final int getStatus() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 15;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.status;
        int i6 = i2 + 113;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final String getRequestDate() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 17;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.requestDate;
        int i5 = i2 + 5;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getProcessDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.processDate;
        }
        throw null;
    }

    public final String getCorrelationId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.correlationId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getBeneficiaryName() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.beneficiaryName;
        int i5 = i3 + 97;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAmount() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.amount;
        if (i3 == 0) {
            int i4 = 70 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof TEDToDigitalAccountResponse)) {
            int i2 = FlutterError + 27;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        TEDToDigitalAccountResponse tEDToDigitalAccountResponse = (TEDToDigitalAccountResponse) other;
        if (!Intrinsics.areEqual(this.amount, tEDToDigitalAccountResponse.amount)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.requestDate, tEDToDigitalAccountResponse.requestDate)) {
            int i4 = FlutterError + 53;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.beneficiaryName, tEDToDigitalAccountResponse.beneficiaryName) || !Intrinsics.areEqual(this.processDate, tEDToDigitalAccountResponse.processDate)) {
            return false;
        }
        if (Intrinsics.areEqual(this.correlationId, tEDToDigitalAccountResponse.correlationId)) {
            return this.status == tEDToDigitalAccountResponse.status && this.isBalanceBelowOneHundred == tEDToDigitalAccountResponse.isBalanceBelowOneHundred;
        }
        int i6 = ColorUtils;
        int i7 = i6 + 65;
        FlutterError = i7 % 128;
        boolean z = i7 % 2 == 0;
        int i8 = i6 + 3;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        return z;
    }

    public final TEDToDigitalAccountResponse copy(String amount, String requestDate, String beneficiaryName, String processDate, String correlationId, int status, boolean isBalanceBelowOneHundred) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(amount, "");
        Intrinsics.checkNotNullParameter(beneficiaryName, "");
        Intrinsics.checkNotNullParameter(processDate, "");
        Intrinsics.checkNotNullParameter(correlationId, "");
        TEDToDigitalAccountResponse tEDToDigitalAccountResponse = new TEDToDigitalAccountResponse(amount, requestDate, beneficiaryName, processDate, correlationId, status, isBalanceBelowOneHundred);
        int i2 = FlutterError + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return tEDToDigitalAccountResponse;
    }

    public final boolean component7() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 43;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        boolean z = this.isBalanceBelowOneHundred;
        int i4 = i2 + 95;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final int component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.status;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.correlationId;
        if (i3 != 0) {
            int i4 = 82 / 0;
        }
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.processDate;
        int i5 = i3 + 111;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.beneficiaryName;
        int i4 = i3 + 95;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.requestDate;
        int i5 = i3 + 9;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.amount;
        int i4 = i2 + 9;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ TEDToDigitalAccountResponse copy$default(TEDToDigitalAccountResponse tEDToDigitalAccountResponse, String str, String str2, String str3, String str4, String str5, int i, boolean z, int i2, Object obj) {
        String str6;
        String str7;
        int i3;
        boolean z2;
        int i4 = 2 % 2;
        Object obj2 = null;
        if ((i2 & 1) != 0) {
            int i5 = ColorUtils + 79;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                String str8 = tEDToDigitalAccountResponse.amount;
                obj2.hashCode();
                throw null;
            }
            str6 = tEDToDigitalAccountResponse.amount;
        } else {
            str6 = str;
        }
        String str9 = (i2 & 2) != 0 ? tEDToDigitalAccountResponse.requestDate : str2;
        String str10 = (i2 & 4) != 0 ? tEDToDigitalAccountResponse.beneficiaryName : str3;
        String str11 = (i2 & 8) != 0 ? tEDToDigitalAccountResponse.processDate : str4;
        if ((i2 & 16) != 0) {
            int i6 = ColorUtils + 121;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str7 = tEDToDigitalAccountResponse.correlationId;
        } else {
            str7 = str5;
        }
        if ((i2 & 32) != 0) {
            int i8 = FlutterError;
            int i9 = i8 + 45;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            i3 = tEDToDigitalAccountResponse.status;
            int i11 = i8 + 43;
            ColorUtils = i11 % 128;
            int i12 = i11 % 2;
        } else {
            i3 = i;
        }
        if ((i2 & 64) != 0) {
            int i13 = FlutterError + 59;
            ColorUtils = i13 % 128;
            if (i13 % 2 != 0) {
                boolean z3 = tEDToDigitalAccountResponse.isBalanceBelowOneHundred;
                throw null;
            }
            z2 = tEDToDigitalAccountResponse.isBalanceBelowOneHundred;
        } else {
            z2 = z;
        }
        return tEDToDigitalAccountResponse.copy(str6, str9, str10, str11, str7, i3, z2);
    }
}
