package br.com.xpinc.finance.transference.commons.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\"\u0010\fR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b#\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/transference/commons/model/OverdraftData;", "", "", "overdraftAvailable", "overdraftConsumed", "", "overdraftIsActive", "amountWithOverdraft", "balance", "<init>", "(DDZDD)V", "component1", "()D", "component2", "component3", "()Z", "component4", "component5", "copy", "(DDZDD)Lbr/com/xpinc/finance/transference/commons/model/OverdraftData;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "D", "getOverdraftAvailable", "getOverdraftConsumed", "Z", "getOverdraftIsActive", "getAmountWithOverdraft", "getBalance"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OverdraftData {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final double amountWithOverdraft;
    private final double balance;
    private final double overdraftAvailable;
    private final double overdraftConsumed;
    private final boolean overdraftIsActive;

    public OverdraftData(double d, double d2, boolean z, double d3, double d4) {
        this.overdraftAvailable = d;
        this.overdraftConsumed = d2;
        this.overdraftIsActive = z;
        this.amountWithOverdraft = d3;
        this.balance = d4;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.overdraftAvailable;
        double d2 = this.overdraftConsumed;
        boolean z = this.overdraftIsActive;
        double d3 = this.amountWithOverdraft;
        double d4 = this.balance;
        StringBuilder sb = new StringBuilder("OverdraftData(overdraftAvailable=");
        sb.append(d);
        sb.append(", overdraftConsumed=");
        sb.append(d2);
        sb.append(", overdraftIsActive=");
        sb.append(z);
        sb.append(", amountWithOverdraft=");
        sb.append(d3);
        sb.append(", balance=");
        sb.append(d4);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 28 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((((((UByte$$ExternalSyntheticBackport0.m(this.overdraftAvailable) * 31) + UByte$$ExternalSyntheticBackport0.m(this.overdraftConsumed)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.overdraftIsActive)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.amountWithOverdraft)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.balance);
        int i4 = FlutterError + 119;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iM;
        }
        throw null;
    }

    public final boolean getOverdraftIsActive() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.overdraftIsActive;
        int i5 = i3 + 79;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final double getOverdraftConsumed() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        double d = this.overdraftConsumed;
        int i4 = i3 + 97;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double getOverdraftAvailable() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 123;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.overdraftAvailable;
        int i5 = i2 + 77;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getBalance() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        double d = this.balance;
        int i5 = i3 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final double getAmountWithOverdraft() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.amountWithOverdraft;
        int i5 = i3 + 85;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 77;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 81;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 65 / 0;
            }
            return true;
        }
        if (!(other instanceof OverdraftData)) {
            return false;
        }
        OverdraftData overdraftData = (OverdraftData) other;
        if (Double.compare(this.overdraftAvailable, overdraftData.overdraftAvailable) != 0) {
            return false;
        }
        if (Double.compare(this.overdraftConsumed, overdraftData.overdraftConsumed) != 0) {
            int i7 = FlutterError + 11;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (this.overdraftIsActive != overdraftData.overdraftIsActive) {
            return false;
        }
        if (Double.compare(this.amountWithOverdraft, overdraftData.amountWithOverdraft) == 0) {
            return Double.compare(this.balance, overdraftData.balance) == 0;
        }
        int i9 = IsEnabledMessageCompanion;
        int i10 = i9 + 15;
        FlutterError = i10 % 128;
        int i11 = i10 % 2;
        int i12 = i9 + 61;
        FlutterError = i12 % 128;
        int i13 = i12 % 2;
        return false;
    }

    public final OverdraftData copy(double overdraftAvailable, double overdraftConsumed, boolean overdraftIsActive, double amountWithOverdraft, double balance) {
        int i = 2 % 2;
        OverdraftData overdraftData = new OverdraftData(overdraftAvailable, overdraftConsumed, overdraftIsActive, amountWithOverdraft, balance);
        int i2 = IsEnabledMessageCompanion + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 86 / 0;
        }
        return overdraftData;
    }

    public final double component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 41;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        double d = this.balance;
        int i4 = i2 + 13;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.amountWithOverdraft;
        int i5 = i3 + 57;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 84 / 0;
        }
        return d;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 25;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.overdraftIsActive;
        int i5 = i2 + 1;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 73;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.overdraftConsumed;
        int i5 = i2 + 35;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.overdraftAvailable;
        }
        throw null;
    }

    public static /* synthetic */ OverdraftData copy$default(OverdraftData overdraftData, double d, double d2, boolean z, double d3, double d4, int i, Object obj) {
        double d5;
        double d6;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 9;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        double d7 = (i & 1) != 0 ? overdraftData.overdraftAvailable : d;
        double d8 = (i & 2) != 0 ? overdraftData.overdraftConsumed : d2;
        boolean z2 = (i & 4) != 0 ? overdraftData.overdraftIsActive : z;
        if ((i & 8) != 0) {
            int i6 = i4 + 87;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            d5 = overdraftData.amountWithOverdraft;
        } else {
            d5 = d3;
        }
        if ((i & 16) != 0) {
            int i8 = IsEnabledMessageCompanion + 105;
            FlutterError = i8 % 128;
            if (i8 % 2 == 0) {
                double d9 = overdraftData.balance;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            d6 = overdraftData.balance;
        } else {
            d6 = d4;
        }
        return overdraftData.copy(d7, d8, z2, d5, d6);
    }
}
