package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001f\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b \u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/OverdraftDataVO;", "", "", "overdraftAvailable", "", "overdraftIsActive", "amountWithOverdraft", "balance", "<init>", "(DZDD)V", "component1", "()D", "component2", "()Z", "component3", "component4", "copy", "(DZDD)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/OverdraftDataVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "D", "getOverdraftAvailable", "Z", "getOverdraftIsActive", "getAmountWithOverdraft", "getBalance"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OverdraftDataVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final double amountWithOverdraft;
    private final double balance;
    private final double overdraftAvailable;
    private final boolean overdraftIsActive;

    public OverdraftDataVO(double d, boolean z, double d2, double d3) {
        this.overdraftAvailable = d;
        this.overdraftIsActive = z;
        this.amountWithOverdraft = d2;
        this.balance = d3;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.overdraftAvailable;
        boolean z = this.overdraftIsActive;
        double d2 = this.amountWithOverdraft;
        double d3 = this.balance;
        StringBuilder sb = new StringBuilder("OverdraftDataVO(overdraftAvailable=");
        sb.append(d);
        sb.append(", overdraftIsActive=");
        sb.append(z);
        sb.append(", amountWithOverdraft=");
        sb.append(d2);
        sb.append(", balance=");
        sb.append(d3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        ColorUtilsCompanion = i2 % 128;
        int iM = i2 % 2 == 0 ? (((((UByte$$ExternalSyntheticBackport0.m(this.overdraftAvailable) >>> 14) >>> UByte$$ExternalSyntheticBackport0.m(this.overdraftIsActive)) >>> 89) / UByte$$ExternalSyntheticBackport0.m(this.amountWithOverdraft)) / 15) / UByte$$ExternalSyntheticBackport0.m(this.balance) : (((((UByte$$ExternalSyntheticBackport0.m(this.overdraftAvailable) * 31) + UByte$$ExternalSyntheticBackport0.m(this.overdraftIsActive)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.amountWithOverdraft)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.balance);
        int i3 = ColorUtilsCompanion + 83;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 43 / 0;
        }
        return iM;
    }

    public final boolean getOverdraftIsActive() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 23;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        boolean z = this.overdraftIsActive;
        int i4 = i2 + 33;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    public final double getOverdraftAvailable() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 95;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.overdraftAvailable;
        int i5 = i2 + 61;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 33 / 0;
        }
        return d;
    }

    public final double getBalance() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 55;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        double d = this.balance;
        int i4 = i2 + 81;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final double getAmountWithOverdraft() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.amountWithOverdraft;
        int i5 = i3 + 43;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 105;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            int i4 = i2 + 57;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(other instanceof OverdraftDataVO)) {
            int i6 = i2 + 47;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        OverdraftDataVO overdraftDataVO = (OverdraftDataVO) other;
        if (Double.compare(this.overdraftAvailable, overdraftDataVO.overdraftAvailable) != 0) {
            return false;
        }
        if (this.overdraftIsActive != overdraftDataVO.overdraftIsActive) {
            int i8 = ColorUtils + 29;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (Double.compare(this.amountWithOverdraft, overdraftDataVO.amountWithOverdraft) != 0) {
            int i10 = ColorUtils + 39;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (Double.compare(this.balance, overdraftDataVO.balance) != 0) {
            int i12 = ColorUtilsCompanion + 47;
            ColorUtils = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        int i14 = ColorUtilsCompanion + 47;
        ColorUtils = i14 % 128;
        if (i14 % 2 == 0) {
            return true;
        }
        throw null;
    }

    public final OverdraftDataVO copy(double overdraftAvailable, boolean overdraftIsActive, double amountWithOverdraft, double balance) {
        int i = 2 % 2;
        OverdraftDataVO overdraftDataVO = new OverdraftDataVO(overdraftAvailable, overdraftIsActive, amountWithOverdraft, balance);
        int i2 = ColorUtilsCompanion + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return overdraftDataVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        double d = this.balance;
        int i4 = i3 + 65;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.amountWithOverdraft;
        int i5 = i3 + 47;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.overdraftIsActive;
        int i5 = i3 + 99;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 25;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.overdraftAvailable;
        int i4 = i2 + 21;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public static /* synthetic */ OverdraftDataVO copy$default(OverdraftDataVO overdraftDataVO, double d, boolean z, double d2, double d3, int i, Object obj) {
        double d4;
        double d5;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 31;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            d4 = overdraftDataVO.overdraftAvailable;
        } else {
            d4 = d;
        }
        boolean z2 = (i & 2) != 0 ? overdraftDataVO.overdraftIsActive : z;
        double d6 = (i & 4) != 0 ? overdraftDataVO.amountWithOverdraft : d2;
        if ((i & 8) != 0) {
            int i5 = ColorUtilsCompanion + 15;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                d5 = overdraftDataVO.balance;
                int i6 = 1 / 0;
            } else {
                d5 = overdraftDataVO.balance;
            }
        } else {
            d5 = d3;
        }
        return overdraftDataVO.copy(d4, z2, d6, d5);
    }
}
