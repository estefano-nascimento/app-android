package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJL\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0011J\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\"\u0010\rR\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b#\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/TransferenceToOtherXPAccountResponse;", "", "", "amount", "dateTime", "beneficiaryName", "", "status", "processDate", "correlationId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()I", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/transference/service/model/TransferenceToOtherXPAccountResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getAmount", "getDateTime", "getBeneficiaryName", "I", "getStatus", "getProcessDate", "getCorrelationId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransferenceToOtherXPAccountResponse {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final String amount;
    private final String beneficiaryName;
    private final String correlationId;
    private final String dateTime;
    private final String processDate;
    private final int status;

    public TransferenceToOtherXPAccountResponse(String str, String str2, String str3, int i, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.amount = str;
        this.dateTime = str2;
        this.beneficiaryName = str3;
        this.status = i;
        this.processDate = str4;
        this.correlationId = str5;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.amount;
        String str2 = this.dateTime;
        String str3 = this.beneficiaryName;
        int i2 = this.status;
        String str4 = this.processDate;
        String str5 = this.correlationId;
        StringBuilder sb = new StringBuilder("TransferenceToOtherXPAccountResponse(amount=");
        sb.append(str);
        sb.append(", dateTime=");
        sb.append(str2);
        sb.append(", beneficiaryName=");
        sb.append(str3);
        sb.append(", status=");
        sb.append(i2);
        sb.append(", processDate=");
        sb.append(str4);
        sb.append(", correlationId=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 103;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.amount.hashCode() * 31) + this.dateTime.hashCode()) * 31) + this.beneficiaryName.hashCode()) * 31) + this.status) * 31) + this.processDate.hashCode()) * 31) + this.correlationId.hashCode();
        int i4 = ColorUtilsCompanion + 29;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 50 / 0;
        }
        return iHashCode;
    }

    public final int getStatus() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.status;
        int i5 = i3 + 71;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final String getProcessDate() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 5;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.processDate;
        int i5 = i2 + 71;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getDateTime() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 51;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.dateTime;
        int i5 = i2 + 25;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getCorrelationId() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.correlationId;
        if (i3 != 0) {
            int i4 = 61 / 0;
        }
        return str;
    }

    public final String getBeneficiaryName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.beneficiaryName;
        int i5 = i3 + 23;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAmount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.amount;
        int i5 = i2 + 119;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 7;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 123;
            FlutterError = i5 % 128;
            return i5 % 2 != 0;
        }
        if (!(!(other instanceof TransferenceToOtherXPAccountResponse))) {
            TransferenceToOtherXPAccountResponse transferenceToOtherXPAccountResponse = (TransferenceToOtherXPAccountResponse) other;
            if (Intrinsics.areEqual(this.amount, transferenceToOtherXPAccountResponse.amount)) {
                if (!Intrinsics.areEqual(this.dateTime, transferenceToOtherXPAccountResponse.dateTime)) {
                    return false;
                }
                if (!Intrinsics.areEqual(this.beneficiaryName, transferenceToOtherXPAccountResponse.beneficiaryName)) {
                    int i6 = FlutterError + 1;
                    ColorUtilsCompanion = i6 % 128;
                    return i6 % 2 != 0;
                }
                if (this.status != transferenceToOtherXPAccountResponse.status) {
                    int i7 = FlutterError + 125;
                    ColorUtilsCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    return false;
                }
                if (!Intrinsics.areEqual(this.processDate, transferenceToOtherXPAccountResponse.processDate)) {
                    return false;
                }
                Object obj = null;
                if (Intrinsics.areEqual(this.correlationId, transferenceToOtherXPAccountResponse.correlationId)) {
                    int i9 = ColorUtilsCompanion + 35;
                    FlutterError = i9 % 128;
                    if (i9 % 2 != 0) {
                        return true;
                    }
                    throw null;
                }
                int i10 = ColorUtilsCompanion + 23;
                int i11 = i10 % 128;
                FlutterError = i11;
                int i12 = i10 % 2;
                int i13 = i11 + 63;
                ColorUtilsCompanion = i13 % 128;
                if (i13 % 2 == 0) {
                    return false;
                }
                obj.hashCode();
                throw null;
            }
            int i14 = FlutterError + 3;
            ColorUtilsCompanion = i14 % 128;
            int i15 = i14 % 2;
        }
        return false;
    }

    public final TransferenceToOtherXPAccountResponse copy(String amount, String dateTime, String beneficiaryName, int status, String processDate, String correlationId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(amount, "");
        Intrinsics.checkNotNullParameter(dateTime, "");
        Intrinsics.checkNotNullParameter(beneficiaryName, "");
        Intrinsics.checkNotNullParameter(processDate, "");
        Intrinsics.checkNotNullParameter(correlationId, "");
        TransferenceToOtherXPAccountResponse transferenceToOtherXPAccountResponse = new TransferenceToOtherXPAccountResponse(amount, dateTime, beneficiaryName, status, processDate, correlationId);
        int i2 = FlutterError + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return transferenceToOtherXPAccountResponse;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 19;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.correlationId;
        int i5 = i2 + 107;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 125;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.processDate;
        int i5 = i2 + 121;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.status;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 89;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.beneficiaryName;
        int i5 = i2 + 59;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.dateTime;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.amount;
        int i4 = i3 + 55;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ TransferenceToOtherXPAccountResponse copy$default(TransferenceToOtherXPAccountResponse transferenceToOtherXPAccountResponse, String str, String str2, String str3, int i, String str4, String str5, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i4 = ColorUtilsCompanion + 105;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                String str6 = transferenceToOtherXPAccountResponse.amount;
                throw null;
            }
            str = transferenceToOtherXPAccountResponse.amount;
        }
        String str7 = str;
        if ((i2 & 2) != 0) {
            str2 = transferenceToOtherXPAccountResponse.dateTime;
        }
        String str8 = str2;
        if ((i2 & 4) != 0) {
            str3 = transferenceToOtherXPAccountResponse.beneficiaryName;
        }
        String str9 = str3;
        if ((i2 & 8) != 0) {
            i = transferenceToOtherXPAccountResponse.status;
        }
        int i5 = i;
        if ((i2 & 16) != 0) {
            str4 = transferenceToOtherXPAccountResponse.processDate;
        }
        String str10 = str4;
        if ((i2 & 32) != 0) {
            str5 = transferenceToOtherXPAccountResponse.correlationId;
            int i6 = ColorUtilsCompanion + 93;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
        return transferenceToOtherXPAccountResponse.copy(str7, str8, str9, i5, str10, str5);
    }
}
