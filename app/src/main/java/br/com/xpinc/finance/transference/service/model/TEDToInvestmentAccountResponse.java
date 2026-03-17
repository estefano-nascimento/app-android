package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JL\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0013J\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\rR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b!\u0010\rR\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/TEDToInvestmentAccountResponse;", "", "", "amount", "dateTime", "beneficiaryName", "processDate", "correlationId", "", "status", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()I", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lbr/com/xpinc/finance/transference/service/model/TEDToInvestmentAccountResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getAmount", "getDateTime", "getBeneficiaryName", "getProcessDate", "getCorrelationId", "I", "getStatus"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TEDToInvestmentAccountResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String amount;
    private final String beneficiaryName;
    private final String correlationId;
    private final String dateTime;
    private final String processDate;
    private final int status;

    public TEDToInvestmentAccountResponse(String str, String str2, String str3, String str4, String str5, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.amount = str;
        this.dateTime = str2;
        this.beneficiaryName = str3;
        this.processDate = str4;
        this.correlationId = str5;
        this.status = i;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.amount;
        String str2 = this.dateTime;
        String str3 = this.beneficiaryName;
        String str4 = this.processDate;
        String str5 = this.correlationId;
        int i2 = this.status;
        StringBuilder sb = new StringBuilder("TEDToInvestmentAccountResponse(amount=");
        sb.append(str);
        sb.append(", dateTime=");
        sb.append(str2);
        sb.append(", beneficiaryName=");
        sb.append(str3);
        sb.append(", processDate=");
        sb.append(str4);
        sb.append(", correlationId=");
        sb.append(str5);
        sb.append(", status=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.amount.hashCode() * 31) + this.dateTime.hashCode()) * 31) + this.beneficiaryName.hashCode()) * 31) + this.processDate.hashCode()) * 31) + this.correlationId.hashCode()) * 31) + this.status;
        int i4 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final int getStatus() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 39;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = this.status;
        int i5 = i2 + 95;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    public final String getProcessDate() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.processDate;
            int i4 = 40 / 0;
        } else {
            str = this.processDate;
        }
        int i5 = i3 + 7;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 43 / 0;
        }
        return str;
    }

    public final String getDateTime() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 51;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.dateTime;
        int i5 = i2 + 25;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getCorrelationId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 19;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.correlationId;
        int i5 = i2 + 41;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 60 / 0;
        }
        return str;
    }

    public final String getBeneficiaryName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.beneficiaryName;
        int i4 = i3 + 87;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getAmount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 55;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.amount;
        int i5 = i2 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof TEDToInvestmentAccountResponse)) {
            int i2 = IsEnabledMessageCompanion + 109;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        TEDToInvestmentAccountResponse tEDToInvestmentAccountResponse = (TEDToInvestmentAccountResponse) other;
        if (!Intrinsics.areEqual(this.amount, tEDToInvestmentAccountResponse.amount)) {
            int i4 = ColorUtilsCompanion + 5;
            int i5 = i4 % 128;
            IsEnabledMessageCompanion = i5;
            boolean z = i4 % 2 == 0;
            int i6 = i5 + 13;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return z;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!Intrinsics.areEqual(this.dateTime, tEDToInvestmentAccountResponse.dateTime)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.beneficiaryName, tEDToInvestmentAccountResponse.beneficiaryName)) {
            int i7 = IsEnabledMessageCompanion + 29;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.processDate, tEDToInvestmentAccountResponse.processDate) || !Intrinsics.areEqual(this.correlationId, tEDToInvestmentAccountResponse.correlationId)) {
            return false;
        }
        if (this.status == tEDToInvestmentAccountResponse.status) {
            return true;
        }
        int i9 = ColorUtilsCompanion + 47;
        IsEnabledMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final TEDToInvestmentAccountResponse copy(String amount, String dateTime, String beneficiaryName, String processDate, String correlationId, int status) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(amount, "");
        Intrinsics.checkNotNullParameter(dateTime, "");
        Intrinsics.checkNotNullParameter(beneficiaryName, "");
        Intrinsics.checkNotNullParameter(processDate, "");
        Intrinsics.checkNotNullParameter(correlationId, "");
        TEDToInvestmentAccountResponse tEDToInvestmentAccountResponse = new TEDToInvestmentAccountResponse(amount, dateTime, beneficiaryName, processDate, correlationId, status);
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return tEDToInvestmentAccountResponse;
        }
        throw null;
    }

    public final int component6() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 79;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 == 0) {
            i = this.status;
            int i5 = 72 / 0;
        } else {
            i = this.status;
        }
        int i6 = i4 + 125;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 47;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.correlationId;
        int i4 = i2 + 37;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 13;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.processDate;
        int i5 = i2 + 91;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 81;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.beneficiaryName;
        int i5 = i2 + 123;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 35;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.dateTime;
        int i5 = i2 + 61;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.amount;
        int i5 = i3 + 105;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 24 / 0;
        }
        return str;
    }

    public static /* synthetic */ TEDToInvestmentAccountResponse copy$default(TEDToInvestmentAccountResponse tEDToInvestmentAccountResponse, String str, String str2, String str3, String str4, String str5, int i, int i2, Object obj) {
        String str6;
        String str7;
        int i3;
        int i4 = 2 % 2;
        int i5 = ColorUtilsCompanion + 105;
        int i6 = i5 % 128;
        IsEnabledMessageCompanion = i6;
        String str8 = (i5 % 2 != 0 ? (i2 & 1) == 0 : (i2 & 1) == 0) ? str : tEDToInvestmentAccountResponse.amount;
        String str9 = (i2 & 2) != 0 ? tEDToInvestmentAccountResponse.dateTime : str2;
        if ((i2 & 4) != 0) {
            int i7 = i6 + 17;
            int i8 = i7 % 128;
            ColorUtilsCompanion = i8;
            if (i7 % 2 != 0) {
                str6 = tEDToInvestmentAccountResponse.beneficiaryName;
                int i9 = 56 / 0;
            } else {
                str6 = tEDToInvestmentAccountResponse.beneficiaryName;
            }
            int i10 = i8 + 49;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 == 0) {
                int i11 = 2 / 5;
            }
        } else {
            str6 = str3;
        }
        if ((i2 & 8) != 0) {
            int i12 = IsEnabledMessageCompanion + 77;
            ColorUtilsCompanion = i12 % 128;
            if (i12 % 2 != 0) {
                str7 = tEDToInvestmentAccountResponse.processDate;
                int i13 = 63 / 0;
            } else {
                str7 = tEDToInvestmentAccountResponse.processDate;
            }
        } else {
            str7 = str4;
        }
        String str10 = (i2 & 16) != 0 ? tEDToInvestmentAccountResponse.correlationId : str5;
        if ((i2 & 32) != 0) {
            int i14 = ColorUtilsCompanion + 83;
            IsEnabledMessageCompanion = i14 % 128;
            if (i14 % 2 == 0) {
                i3 = tEDToInvestmentAccountResponse.status;
                int i15 = 36 / 0;
            } else {
                i3 = tEDToInvestmentAccountResponse.status;
            }
        } else {
            i3 = i;
        }
        TEDToInvestmentAccountResponse tEDToInvestmentAccountResponseCopy = tEDToInvestmentAccountResponse.copy(str8, str9, str6, str7, str10, i3);
        int i16 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i16 % 128;
        if (i16 % 2 != 0) {
            return tEDToInvestmentAccountResponseCopy;
        }
        throw null;
    }
}
