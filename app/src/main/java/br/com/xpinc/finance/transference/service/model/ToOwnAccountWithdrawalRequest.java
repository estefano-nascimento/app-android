package br.com.xpinc.finance.transference.service.model;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014JJ\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0003\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0010R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010\u0014R\u001a\u0010\n\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b(\u0010\u0014"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/ToOwnAccountWithdrawalRequest;", "", "", "amount", "Lbr/com/xpinc/finance/transference/service/model/BankData;", "bank", "", "", "signatureKeys", "schedulingDate", "externalId", "<init>", "(DLbr/com/xpinc/finance/transference/service/model/BankData;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()D", "component2", "()Lbr/com/xpinc/finance/transference/service/model/BankData;", "component3", "()Ljava/util/List;", "component4", "()Ljava/lang/String;", "component5", "copy", "(DLbr/com/xpinc/finance/transference/service/model/BankData;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/transference/service/model/ToOwnAccountWithdrawalRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "D", "getAmount", "Lbr/com/xpinc/finance/transference/service/model/BankData;", "getBank", "Ljava/util/List;", "getSignatureKeys", "Ljava/lang/String;", "getSchedulingDate", "getExternalId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToOwnAccountWithdrawalRequest {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final double amount;
    private final BankData bank;
    private final String externalId;
    private final String schedulingDate;
    private final List<String> signatureKeys;

    public ToOwnAccountWithdrawalRequest(double d, BankData bankData, @Json(name = "SignatureKeys") List<String> list, String str, String str2) {
        Intrinsics.checkNotNullParameter(bankData, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.amount = d;
        this.bank = bankData;
        this.signatureKeys = list;
        this.schedulingDate = str;
        this.externalId = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.amount;
        BankData bankData = this.bank;
        List<String> list = this.signatureKeys;
        String str = this.schedulingDate;
        String str2 = this.externalId;
        StringBuilder sb = new StringBuilder("ToOwnAccountWithdrawalRequest(amount=");
        sb.append(d);
        sb.append(", bank=");
        sb.append(bankData);
        sb.append(", signatureKeys=");
        sb.append(list);
        sb.append(", schedulingDate=");
        sb.append(str);
        sb.append(", externalId=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 121;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.amount);
        int iHashCode2 = this.bank.hashCode();
        int iHashCode3 = this.signatureKeys.hashCode();
        String str = this.schedulingDate;
        if (str == null) {
            int i4 = ColorUtils + 109;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return (((((((iM * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode) * 31) + this.externalId.hashCode();
    }

    public final List<String> getSignatureKeys() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<String> list = this.signatureKeys;
        int i5 = i3 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSchedulingDate() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 79;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.schedulingDate;
            int i4 = 60 / 0;
        } else {
            str = this.schedulingDate;
        }
        int i5 = i2 + 51;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getExternalId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 75;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.externalId;
        int i5 = i2 + 95;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final BankData getBank() {
        BankData bankData;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 19;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            bankData = this.bank;
            int i4 = 93 / 0;
        } else {
            bankData = this.bank;
        }
        int i5 = i2 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bankData;
    }

    public final double getAmount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.amount;
        }
        int i3 = 49 / 0;
        return this.amount;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 45;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof ToOwnAccountWithdrawalRequest)) {
            return false;
        }
        ToOwnAccountWithdrawalRequest toOwnAccountWithdrawalRequest = (ToOwnAccountWithdrawalRequest) other;
        if (Double.compare(this.amount, toOwnAccountWithdrawalRequest.amount) != 0) {
            int i7 = ColorUtils + 71;
            IsEnabledMessageCompanion = i7 % 128;
            return i7 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.bank, toOwnAccountWithdrawalRequest.bank)) {
            int i8 = ColorUtils + 99;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.signatureKeys, toOwnAccountWithdrawalRequest.signatureKeys)) {
            return false;
        }
        if (Intrinsics.areEqual(this.schedulingDate, toOwnAccountWithdrawalRequest.schedulingDate)) {
            return !(Intrinsics.areEqual(this.externalId, toOwnAccountWithdrawalRequest.externalId) ^ true);
        }
        int i10 = IsEnabledMessageCompanion + 13;
        ColorUtils = i10 % 128;
        return i10 % 2 != 0;
    }

    public final ToOwnAccountWithdrawalRequest copy(double amount, BankData bank, @Json(name = "SignatureKeys") List<String> signatureKeys, String schedulingDate, String externalId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bank, "");
        Intrinsics.checkNotNullParameter(signatureKeys, "");
        Intrinsics.checkNotNullParameter(externalId, "");
        ToOwnAccountWithdrawalRequest toOwnAccountWithdrawalRequest = new ToOwnAccountWithdrawalRequest(amount, bank, signatureKeys, schedulingDate, externalId);
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return toOwnAccountWithdrawalRequest;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 7;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.externalId;
        int i5 = i2 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 37;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.schedulingDate;
            int i4 = 63 / 0;
        } else {
            str = this.schedulingDate;
        }
        int i5 = i2 + 119;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<String> component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<String> list = this.signatureKeys;
        int i4 = i3 + 77;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final BankData component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        BankData bankData = this.bank;
        int i5 = i2 + 105;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return bankData;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 71;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.amount;
        int i5 = i2 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ToOwnAccountWithdrawalRequest copy$default(ToOwnAccountWithdrawalRequest toOwnAccountWithdrawalRequest, double d, BankData bankData, List list, String str, String str2, int i, Object obj) {
        double d2;
        BankData bankData2;
        List list2;
        String str3;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 21;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0 && (i & 1) != 0) {
            d2 = toOwnAccountWithdrawalRequest.amount;
            int i5 = i3 + 85;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        } else {
            d2 = d;
        }
        if ((i & 2) != 0) {
            int i7 = i3 + 67;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            bankData2 = toOwnAccountWithdrawalRequest.bank;
        } else {
            bankData2 = bankData;
        }
        if ((i & 4) != 0) {
            int i9 = i3 + 23;
            ColorUtils = i9 % 128;
            if (i9 % 2 != 0) {
                list2 = toOwnAccountWithdrawalRequest.signatureKeys;
                int i10 = 17 / 0;
            } else {
                list2 = toOwnAccountWithdrawalRequest.signatureKeys;
            }
        } else {
            list2 = list;
        }
        String str4 = (i & 8) != 0 ? toOwnAccountWithdrawalRequest.schedulingDate : str;
        if ((i & 16) != 0) {
            int i11 = i3 + 99;
            ColorUtils = i11 % 128;
            if (i11 % 2 != 0) {
                String str5 = toOwnAccountWithdrawalRequest.externalId;
                throw null;
            }
            str3 = toOwnAccountWithdrawalRequest.externalId;
        } else {
            str3 = str2;
        }
        return toOwnAccountWithdrawalRequest.copy(d2, bankData2, list2, str4, str3);
    }
}
