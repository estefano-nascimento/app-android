package br.com.xpinc.financeui.bankcontacts.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u000f"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/service/model/BeneficiaryLimitResponse;", "", "", "value", "limitRequested", "limitConsumed", "Lbr/com/xpinc/financeui/bankcontacts/service/model/BeneficiaryCurrentLimitResponse;", "limitActual", "<init>", "(DDDLbr/com/xpinc/financeui/bankcontacts/service/model/BeneficiaryCurrentLimitResponse;)V", "component1", "()D", "component2", "component3", "component4", "()Lbr/com/xpinc/financeui/bankcontacts/service/model/BeneficiaryCurrentLimitResponse;", "copy", "(DDDLbr/com/xpinc/financeui/bankcontacts/service/model/BeneficiaryCurrentLimitResponse;)Lbr/com/xpinc/financeui/bankcontacts/service/model/BeneficiaryLimitResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "D", "getValue", "getLimitRequested", "getLimitConsumed", "Lbr/com/xpinc/financeui/bankcontacts/service/model/BeneficiaryCurrentLimitResponse;", "getLimitActual"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BeneficiaryLimitResponse {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final BeneficiaryCurrentLimitResponse limitActual;
    private final double limitConsumed;
    private final double limitRequested;
    private final double value;

    public BeneficiaryLimitResponse(double d, double d2, double d3, BeneficiaryCurrentLimitResponse beneficiaryCurrentLimitResponse) {
        Intrinsics.checkNotNullParameter(beneficiaryCurrentLimitResponse, "");
        this.value = d;
        this.limitRequested = d2;
        this.limitConsumed = d3;
        this.limitActual = beneficiaryCurrentLimitResponse;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.value;
        double d2 = this.limitRequested;
        double d3 = this.limitConsumed;
        BeneficiaryCurrentLimitResponse beneficiaryCurrentLimitResponse = this.limitActual;
        StringBuilder sb = new StringBuilder("BeneficiaryLimitResponse(value=");
        sb.append(d);
        sb.append(", limitRequested=");
        sb.append(d2);
        sb.append(", limitConsumed=");
        sb.append(d3);
        sb.append(", limitActual=");
        sb.append(beneficiaryCurrentLimitResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((((UByte$$ExternalSyntheticBackport0.m(this.value) * 31) + UByte$$ExternalSyntheticBackport0.m(this.limitRequested)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.limitConsumed)) * 31) + this.limitActual.hashCode();
        int i4 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 28 / 0;
        }
        return iM;
    }

    public final double getValue() {
        double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 105;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            d = this.value;
            int i4 = 13 / 0;
        } else {
            d = this.value;
        }
        int i5 = i2 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getLimitRequested() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.limitRequested;
        }
        int i3 = 23 / 0;
        return this.limitRequested;
    }

    public final double getLimitConsumed() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 77;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        double d = this.limitConsumed;
        int i5 = i2 + 19;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final BeneficiaryCurrentLimitResponse getLimitActual() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 99;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        BeneficiaryCurrentLimitResponse beneficiaryCurrentLimitResponse = this.limitActual;
        int i5 = i2 + 21;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return beneficiaryCurrentLimitResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 75;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 67;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof BeneficiaryLimitResponse)) {
            return false;
        }
        BeneficiaryLimitResponse beneficiaryLimitResponse = (BeneficiaryLimitResponse) other;
        if (Double.compare(this.value, beneficiaryLimitResponse.value) != 0) {
            return false;
        }
        if (Double.compare(this.limitRequested, beneficiaryLimitResponse.limitRequested) != 0) {
            int i7 = IsEnabledMessage;
            int i8 = i7 + 67;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            int i10 = i7 + 7;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (Double.compare(this.limitConsumed, beneficiaryLimitResponse.limitConsumed) != 0) {
            int i12 = IsEnabledMessage + 121;
            IsEnabledMessageCompanion = i12 % 128;
            if (i12 % 2 != 0) {
                return false;
            }
            throw null;
        }
        if (Intrinsics.areEqual(this.limitActual, beneficiaryLimitResponse.limitActual)) {
            return true;
        }
        int i13 = IsEnabledMessage + 119;
        IsEnabledMessageCompanion = i13 % 128;
        int i14 = i13 % 2;
        return false;
    }

    public final BeneficiaryLimitResponse copy(double value, double limitRequested, double limitConsumed, BeneficiaryCurrentLimitResponse limitActual) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(limitActual, "");
        BeneficiaryLimitResponse beneficiaryLimitResponse = new BeneficiaryLimitResponse(value, limitRequested, limitConsumed, limitActual);
        int i2 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return beneficiaryLimitResponse;
    }

    public final BeneficiaryCurrentLimitResponse component4() {
        BeneficiaryCurrentLimitResponse beneficiaryCurrentLimitResponse;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            beneficiaryCurrentLimitResponse = this.limitActual;
            int i4 = 45 / 0;
        } else {
            beneficiaryCurrentLimitResponse = this.limitActual;
        }
        int i5 = i3 + 51;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return beneficiaryCurrentLimitResponse;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.limitConsumed;
        int i4 = i3 + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.limitRequested;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.value;
        int i5 = i3 + 1;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public static /* synthetic */ BeneficiaryLimitResponse copy$default(BeneficiaryLimitResponse beneficiaryLimitResponse, double d, double d2, double d3, BeneficiaryCurrentLimitResponse beneficiaryCurrentLimitResponse, int i, Object obj) {
        double d4;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 3;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        double d5 = (i & 1) != 0 ? beneficiaryLimitResponse.value : d;
        if ((i & 2) != 0) {
            int i6 = i4 + 37;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            d4 = beneficiaryLimitResponse.limitRequested;
        } else {
            d4 = d2;
        }
        BeneficiaryLimitResponse beneficiaryLimitResponseCopy = beneficiaryLimitResponse.copy(d5, d4, (i & 4) != 0 ? beneficiaryLimitResponse.limitConsumed : d3, (i & 8) != 0 ? beneficiaryLimitResponse.limitActual : beneficiaryCurrentLimitResponse);
        int i8 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        return beneficiaryLimitResponseCopy;
    }
}
