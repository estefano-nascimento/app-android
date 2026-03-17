package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b&\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0016J\u0010\u0010\u001e\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ`\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u000e2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b%\u0010\u0018J\u0010\u0010&\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b&\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b+\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010\u0018R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b/\u0010\u001aR\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00100\u001a\u0004\b1\u0010\u001cR\u001a\u0010\r\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010*\u001a\u0004\b2\u0010\u0016R\u001a\u0010\u000f\u001a\u00020\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00103\u001a\u0004\b4\u0010\u001f"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/DigitalAccountTransferenceContextResponse;", "", "", "amount", "amountWithOverdraft", "", "lastChangeDate", "", "brand", "", "accountCode", "Lbr/com/xpinc/finance/transference/service/model/OverdraftTransactionResponse;", "overdraft", "closestDate", "", "closestDateIsToday", "<init>", "(DDLjava/lang/String;IJLbr/com/xpinc/finance/transference/service/model/OverdraftTransactionResponse;Ljava/lang/String;Z)V", "component1", "()D", "component2", "component3", "()Ljava/lang/String;", "component4", "()I", "component5", "()J", "component6", "()Lbr/com/xpinc/finance/transference/service/model/OverdraftTransactionResponse;", "component7", "component8", "()Z", "copy", "(DDLjava/lang/String;IJLbr/com/xpinc/finance/transference/service/model/OverdraftTransactionResponse;Ljava/lang/String;Z)Lbr/com/xpinc/finance/transference/service/model/DigitalAccountTransferenceContextResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "D", "getAmount", "getAmountWithOverdraft", "Ljava/lang/String;", "getLastChangeDate", "I", "getBrand", "J", "getAccountCode", "Lbr/com/xpinc/finance/transference/service/model/OverdraftTransactionResponse;", "getOverdraft", "getClosestDate", "Z", "getClosestDateIsToday"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DigitalAccountTransferenceContextResponse {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final long accountCode;
    private final double amount;
    private final double amountWithOverdraft;
    private final int brand;
    private final String closestDate;
    private final boolean closestDateIsToday;
    private final String lastChangeDate;
    private final OverdraftTransactionResponse overdraft;

    public DigitalAccountTransferenceContextResponse(double d, double d2, String str, int i, long j, OverdraftTransactionResponse overdraftTransactionResponse, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(overdraftTransactionResponse, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.amount = d;
        this.amountWithOverdraft = d2;
        this.lastChangeDate = str;
        this.brand = i;
        this.accountCode = j;
        this.overdraft = overdraftTransactionResponse;
        this.closestDate = str2;
        this.closestDateIsToday = z;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.amount;
        double d2 = this.amountWithOverdraft;
        String str = this.lastChangeDate;
        int i2 = this.brand;
        long j = this.accountCode;
        OverdraftTransactionResponse overdraftTransactionResponse = this.overdraft;
        String str2 = this.closestDate;
        boolean z = this.closestDateIsToday;
        StringBuilder sb = new StringBuilder("DigitalAccountTransferenceContextResponse(amount=");
        sb.append(d);
        sb.append(", amountWithOverdraft=");
        sb.append(d2);
        sb.append(", lastChangeDate=");
        sb.append(str);
        sb.append(", brand=");
        sb.append(i2);
        sb.append(", accountCode=");
        sb.append(j);
        sb.append(", overdraft=");
        sb.append(overdraftTransactionResponse);
        sb.append(", closestDate=");
        sb.append(str2);
        sb.append(", closestDateIsToday=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 35;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((((((((((((UByte$$ExternalSyntheticBackport0.m(this.amount) * 31) + UByte$$ExternalSyntheticBackport0.m(this.amountWithOverdraft)) * 31) + this.lastChangeDate.hashCode()) * 31) + this.brand) * 31) + UByte$$ExternalSyntheticBackport0.m(this.accountCode)) * 31) + this.overdraft.hashCode()) * 31) + this.closestDate.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.closestDateIsToday);
        int i4 = FlutterError + 69;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iM;
    }

    public final OverdraftTransactionResponse getOverdraft() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        OverdraftTransactionResponse overdraftTransactionResponse = this.overdraft;
        if (i3 != 0) {
            int i4 = 44 / 0;
        }
        return overdraftTransactionResponse;
    }

    public final String getLastChangeDate() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 15;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.lastChangeDate;
            int i4 = 87 / 0;
        } else {
            str = this.lastChangeDate;
        }
        int i5 = i2 + 81;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 52 / 0;
        }
        return str;
    }

    public final boolean getClosestDateIsToday() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.closestDateIsToday;
        int i5 = i3 + 79;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getClosestDate() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.closestDate;
        int i5 = i3 + 21;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 14 / 0;
        }
        return str;
    }

    public final int getBrand() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 79;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.brand;
        int i6 = i2 + 93;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final double getAmountWithOverdraft() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 109;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.amountWithOverdraft;
        int i5 = i2 + 97;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final double getAmount() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 119;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        double d = this.amount;
        int i4 = i2 + 21;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final long getAccountCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        long j = this.accountCode;
        int i4 = i3 + 103;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return j;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DigitalAccountTransferenceContextResponse)) {
            return false;
        }
        DigitalAccountTransferenceContextResponse digitalAccountTransferenceContextResponse = (DigitalAccountTransferenceContextResponse) other;
        if (Double.compare(this.amount, digitalAccountTransferenceContextResponse.amount) != 0) {
            int i4 = FlutterError + 27;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Double.compare(this.amountWithOverdraft, digitalAccountTransferenceContextResponse.amountWithOverdraft) != 0) {
            int i6 = FlutterError + 33;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.lastChangeDate, digitalAccountTransferenceContextResponse.lastChangeDate) || this.brand != digitalAccountTransferenceContextResponse.brand || this.accountCode != digitalAccountTransferenceContextResponse.accountCode || !Intrinsics.areEqual(this.overdraft, digitalAccountTransferenceContextResponse.overdraft)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.closestDate, digitalAccountTransferenceContextResponse.closestDate))) {
            return this.closestDateIsToday == digitalAccountTransferenceContextResponse.closestDateIsToday;
        }
        int i8 = FlutterError + 39;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final DigitalAccountTransferenceContextResponse copy(double amount, double amountWithOverdraft, String lastChangeDate, int brand, long accountCode, OverdraftTransactionResponse overdraft, String closestDate, boolean closestDateIsToday) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(lastChangeDate, "");
        Intrinsics.checkNotNullParameter(overdraft, "");
        Intrinsics.checkNotNullParameter(closestDate, "");
        DigitalAccountTransferenceContextResponse digitalAccountTransferenceContextResponse = new DigitalAccountTransferenceContextResponse(amount, amountWithOverdraft, lastChangeDate, brand, accountCode, overdraft, closestDate, closestDateIsToday);
        int i2 = FlutterError + 71;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return digitalAccountTransferenceContextResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.closestDateIsToday;
        int i5 = i3 + 19;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 55;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.closestDate;
        int i5 = i2 + 17;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final OverdraftTransactionResponse component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 99;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        OverdraftTransactionResponse overdraftTransactionResponse = this.overdraft;
        int i4 = i2 + 125;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return overdraftTransactionResponse;
    }

    public final long component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 81;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        long j = this.accountCode;
        int i5 = i2 + 51;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 99 / 0;
        }
        return j;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.brand;
        int i6 = i3 + 93;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 79;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.lastChangeDate;
        int i4 = i2 + 59;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        double d = this.amountWithOverdraft;
        int i4 = i3 + 5;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        double d = this.amount;
        int i5 = i3 + 119;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public static /* synthetic */ DigitalAccountTransferenceContextResponse copy$default(DigitalAccountTransferenceContextResponse digitalAccountTransferenceContextResponse, double d, double d2, String str, int i, long j, OverdraftTransactionResponse overdraftTransactionResponse, String str2, boolean z, int i2, Object obj) {
        double d3;
        String str3;
        int i3;
        long j2;
        int i4 = 2 % 2;
        int i5 = ColorUtilsCompanion;
        int i6 = i5 + 53;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        double d4 = (i2 & 1) != 0 ? digitalAccountTransferenceContextResponse.amount : d;
        Object obj2 = null;
        if ((i2 & 2) != 0) {
            int i8 = i5 + 1;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                double d5 = digitalAccountTransferenceContextResponse.amountWithOverdraft;
                throw null;
            }
            d3 = digitalAccountTransferenceContextResponse.amountWithOverdraft;
            int i9 = i5 + 67;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
        } else {
            d3 = d2;
        }
        if ((i2 & 4) != 0) {
            int i11 = i5 + 107;
            FlutterError = i11 % 128;
            int i12 = i11 % 2;
            str3 = digitalAccountTransferenceContextResponse.lastChangeDate;
        } else {
            str3 = str;
        }
        if ((i2 & 8) != 0) {
            int i13 = FlutterError + 39;
            ColorUtilsCompanion = i13 % 128;
            if (i13 % 2 == 0) {
                int i14 = digitalAccountTransferenceContextResponse.brand;
                obj2.hashCode();
                throw null;
            }
            i3 = digitalAccountTransferenceContextResponse.brand;
        } else {
            i3 = i;
        }
        if ((i2 & 16) != 0) {
            j2 = digitalAccountTransferenceContextResponse.accountCode;
            int i15 = ColorUtilsCompanion + 37;
            FlutterError = i15 % 128;
            int i16 = i15 % 2;
        } else {
            j2 = j;
        }
        return digitalAccountTransferenceContextResponse.copy(d4, d3, str3, i3, j2, (i2 & 32) != 0 ? digitalAccountTransferenceContextResponse.overdraft : overdraftTransactionResponse, (i2 & 64) != 0 ? digitalAccountTransferenceContextResponse.closestDate : str2, (i2 & 128) != 0 ? digitalAccountTransferenceContextResponse.closestDateIsToday : z);
    }
}
