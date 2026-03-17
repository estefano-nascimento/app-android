package br.com.xpinc.financeui.bankcontacts.detail.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JD\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u0013"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/BeneficiaryLimit;", "", "", "value", "limitRequested", "limitConsumed", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/BeneficiaryCurrentLimit;", "limitActual", "", "taxIdNumber", "<init>", "(DDDLbr/com/xpinc/financeui/bankcontacts/detail/domain/model/BeneficiaryCurrentLimit;Ljava/lang/String;)V", "component1", "()D", "component2", "component3", "component4", "()Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/BeneficiaryCurrentLimit;", "component5", "()Ljava/lang/String;", "copy", "(DDDLbr/com/xpinc/financeui/bankcontacts/detail/domain/model/BeneficiaryCurrentLimit;Ljava/lang/String;)Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/BeneficiaryLimit;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "D", "getValue", "getLimitRequested", "getLimitConsumed", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/BeneficiaryCurrentLimit;", "getLimitActual", "Ljava/lang/String;", "getTaxIdNumber"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BeneficiaryLimit {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final BeneficiaryCurrentLimit limitActual;
    private final double limitConsumed;
    private final double limitRequested;
    private final String taxIdNumber;
    private final double value;

    public BeneficiaryLimit(double d, double d2, double d3, BeneficiaryCurrentLimit beneficiaryCurrentLimit, String str) {
        Intrinsics.checkNotNullParameter(beneficiaryCurrentLimit, "");
        this.value = d;
        this.limitRequested = d2;
        this.limitConsumed = d3;
        this.limitActual = beneficiaryCurrentLimit;
        this.taxIdNumber = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BeneficiaryLimit(double d, double d2, double d3, BeneficiaryCurrentLimit beneficiaryCurrentLimit, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str2;
        if ((i & 16) != 0) {
            int i2 = ColorUtils + 7;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 53;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str2 = null;
        } else {
            str2 = str;
        }
        this(d, d2, d3, beneficiaryCurrentLimit, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.value;
        double d2 = this.limitRequested;
        double d3 = this.limitConsumed;
        BeneficiaryCurrentLimit beneficiaryCurrentLimit = this.limitActual;
        String str = this.taxIdNumber;
        StringBuilder sb = new StringBuilder("BeneficiaryLimit(value=");
        sb.append(d);
        sb.append(", limitRequested=");
        sb.append(d2);
        sb.append(", limitConsumed=");
        sb.append(d3);
        sb.append(", limitActual=");
        sb.append(beneficiaryCurrentLimit);
        sb.append(", taxIdNumber=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 111;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.value);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.limitRequested);
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.limitConsumed);
        int iHashCode = this.limitActual.hashCode();
        String str = this.taxIdNumber;
        if (str == null) {
            int i5 = IsEnabledMessageCompanion + 89;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            i = 0;
        } else {
            int iHashCode2 = str.hashCode();
            int i7 = ColorUtils + 79;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            i = iHashCode2;
        }
        return (((((((iM * 31) + iM2) * 31) + iM3) * 31) + iHashCode) * 31) + i;
    }

    public final double getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.value;
        if (i4 == 0) {
            int i5 = 97 / 0;
        }
        int i6 = i3 + 21;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 46 / 0;
        }
        return d;
    }

    public final String getTaxIdNumber() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.taxIdNumber;
        int i5 = i2 + 1;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final double getLimitRequested() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.limitRequested;
        }
        throw null;
    }

    public final double getLimitConsumed() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 35;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.limitConsumed;
        int i5 = i2 + 79;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final BeneficiaryCurrentLimit getLimitActual() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 111;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        BeneficiaryCurrentLimit beneficiaryCurrentLimit = this.limitActual;
        int i5 = i2 + 49;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return beneficiaryCurrentLimit;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof BeneficiaryLimit)) {
            return false;
        }
        BeneficiaryLimit beneficiaryLimit = (BeneficiaryLimit) other;
        if (Double.compare(this.value, beneficiaryLimit.value) != 0 || Double.compare(this.limitRequested, beneficiaryLimit.limitRequested) != 0 || Double.compare(this.limitConsumed, beneficiaryLimit.limitConsumed) != 0) {
            return false;
        }
        if (Intrinsics.areEqual(this.limitActual, beneficiaryLimit.limitActual)) {
            return Intrinsics.areEqual(this.taxIdNumber, beneficiaryLimit.taxIdNumber);
        }
        int i4 = IsEnabledMessageCompanion + 87;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final BeneficiaryLimit copy(double value, double limitRequested, double limitConsumed, BeneficiaryCurrentLimit limitActual, String taxIdNumber) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(limitActual, "");
        BeneficiaryLimit beneficiaryLimit = new BeneficiaryLimit(value, limitRequested, limitConsumed, limitActual, taxIdNumber);
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return beneficiaryLimit;
    }

    public final String component5() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.taxIdNumber;
            int i4 = 40 / 0;
        } else {
            str = this.taxIdNumber;
        }
        int i5 = i3 + 9;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final BeneficiaryCurrentLimit component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        BeneficiaryCurrentLimit beneficiaryCurrentLimit = this.limitActual;
        int i5 = i3 + 33;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return beneficiaryCurrentLimit;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.limitConsumed;
        int i5 = i3 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 46 / 0;
        }
        return d;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.limitRequested;
        int i5 = i3 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.value;
        int i5 = i3 + 97;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ BeneficiaryLimit copy$default(BeneficiaryLimit beneficiaryLimit, double d, double d2, double d3, BeneficiaryCurrentLimit beneficiaryCurrentLimit, String str, int i, Object obj) {
        double d4;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 95;
        ColorUtils = i4 % 128;
        double d5 = (i4 % 2 != 0 ? (i & 1) == 0 : (i & 1) == 0) ? d : beneficiaryLimit.value;
        if ((i & 2) != 0) {
            d4 = beneficiaryLimit.limitRequested;
            int i5 = i3 + 65;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        } else {
            d4 = d2;
        }
        return beneficiaryLimit.copy(d5, d4, (i & 4) != 0 ? beneficiaryLimit.limitConsumed : d3, (i & 8) != 0 ? beneficiaryLimit.limitActual : beneficiaryCurrentLimit, (i & 16) != 0 ? beneficiaryLimit.taxIdNumber : str);
    }
}
