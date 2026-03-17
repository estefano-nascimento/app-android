package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JN\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0013J\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\rR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b!\u0010\rR\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Response;", "", "", "amount", "dateTime", "processDate", "correlationId", "beneficiaryName", "", "status", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()I", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Response;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getAmount", "getDateTime", "getProcessDate", "getCorrelationId", "getBeneficiaryName", "I", "getStatus"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransferenceUsingAgencyAndAccountV2Response {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String amount;
    private final String beneficiaryName;
    private final String correlationId;
    private final String dateTime;
    private final String processDate;
    private final int status;

    public TransferenceUsingAgencyAndAccountV2Response(String str, String str2, String str3, String str4, String str5, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.amount = str;
        this.dateTime = str2;
        this.processDate = str3;
        this.correlationId = str4;
        this.beneficiaryName = str5;
        this.status = i;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.amount;
        String str2 = this.dateTime;
        String str3 = this.processDate;
        String str4 = this.correlationId;
        String str5 = this.beneficiaryName;
        int i2 = this.status;
        StringBuilder sb = new StringBuilder("TransferenceUsingAgencyAndAccountV2Response(amount=");
        sb.append(str);
        sb.append(", dateTime=");
        sb.append(str2);
        sb.append(", processDate=");
        sb.append(str3);
        sb.append(", correlationId=");
        sb.append(str4);
        sb.append(", beneficiaryName=");
        sb.append(str5);
        sb.append(", status=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.amount.hashCode();
        String str = this.dateTime;
        if (str == null) {
            int i4 = IsEnabledMessageCompanion + 37;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return (((((((((iHashCode2 * 31) + iHashCode) * 31) + this.processDate.hashCode()) * 31) + this.correlationId.hashCode()) * 31) + this.beneficiaryName.hashCode()) * 31) + this.status;
    }

    public final int getStatus() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 1;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.status;
        int i6 = i2 + 47;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getProcessDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.processDate;
        int i5 = i3 + 3;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 93 / 0;
        }
        return str;
    }

    public final String getDateTime() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.dateTime;
        int i5 = i3 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getCorrelationId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.correlationId;
        int i5 = i3 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 88 / 0;
        }
        return str;
    }

    public final String getBeneficiaryName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 61;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.beneficiaryName;
        int i5 = i2 + 93;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAmount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.amount;
        int i5 = i3 + 119;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferenceUsingAgencyAndAccountV2Response)) {
            return false;
        }
        TransferenceUsingAgencyAndAccountV2Response transferenceUsingAgencyAndAccountV2Response = (TransferenceUsingAgencyAndAccountV2Response) other;
        if (!Intrinsics.areEqual(this.amount, transferenceUsingAgencyAndAccountV2Response.amount) || !Intrinsics.areEqual(this.dateTime, transferenceUsingAgencyAndAccountV2Response.dateTime)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.processDate, transferenceUsingAgencyAndAccountV2Response.processDate)) {
            int i4 = IsEnabledMessageCompanion + 5;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.correlationId, transferenceUsingAgencyAndAccountV2Response.correlationId)) {
            return false;
        }
        if (Intrinsics.areEqual(this.beneficiaryName, transferenceUsingAgencyAndAccountV2Response.beneficiaryName)) {
            return this.status == transferenceUsingAgencyAndAccountV2Response.status;
        }
        int i6 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final TransferenceUsingAgencyAndAccountV2Response copy(String amount, String dateTime, String processDate, String correlationId, String beneficiaryName, int status) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(amount, "");
        Intrinsics.checkNotNullParameter(processDate, "");
        Intrinsics.checkNotNullParameter(correlationId, "");
        Intrinsics.checkNotNullParameter(beneficiaryName, "");
        TransferenceUsingAgencyAndAccountV2Response transferenceUsingAgencyAndAccountV2Response = new TransferenceUsingAgencyAndAccountV2Response(amount, dateTime, processDate, correlationId, beneficiaryName, status);
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 81 / 0;
        }
        return transferenceUsingAgencyAndAccountV2Response;
    }

    public final int component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.status;
        int i6 = i3 + 1;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 8 / 0;
        }
        return i5;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.beneficiaryName;
        if (i3 != 0) {
            int i4 = 59 / 0;
        }
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.correlationId;
        if (i3 != 0) {
            int i4 = 81 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.processDate;
        if (i3 == 0) {
            int i4 = 27 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.dateTime;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 11;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.amount;
        int i5 = i2 + 81;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ TransferenceUsingAgencyAndAccountV2Response copy$default(TransferenceUsingAgencyAndAccountV2Response transferenceUsingAgencyAndAccountV2Response, String str, String str2, String str3, String str4, String str5, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            str = transferenceUsingAgencyAndAccountV2Response.amount;
        }
        String str6 = str;
        if ((i2 & 2) != 0) {
            str2 = transferenceUsingAgencyAndAccountV2Response.dateTime;
        }
        String str7 = str2;
        if ((i2 & 4) != 0) {
            str3 = transferenceUsingAgencyAndAccountV2Response.processDate;
        }
        String str8 = str3;
        if ((i2 & 8) != 0) {
            int i4 = IsEnabledMessage + 103;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            str4 = transferenceUsingAgencyAndAccountV2Response.correlationId;
        }
        String str9 = str4;
        if ((i2 & 16) != 0) {
            int i6 = IsEnabledMessageCompanion + 31;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str5 = transferenceUsingAgencyAndAccountV2Response.beneficiaryName;
        }
        String str10 = str5;
        if ((i2 & 32) != 0) {
            i = transferenceUsingAgencyAndAccountV2Response.status;
            int i8 = IsEnabledMessage + 95;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
        }
        return transferenceUsingAgencyAndAccountV2Response.copy(str6, str7, str8, str9, str10, i);
    }
}
