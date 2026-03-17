package br.com.xpinc.stock.exchange.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0010J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0010Jj\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b \u0010\u0012J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b)\u0010\u0010R\"\u0010\b\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010$\u001a\u0004\b*\u0010\u0010\"\u0004\b+\u0010,R\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b-\u0010\u0010R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010$\u001a\u0004\b.\u0010\u0010R\u001a\u0010\u000b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b/\u0010\u0010R\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b0\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/Limit;", "", "", "checkSpecial", "", "clientCode", "currentAccountBalance", "directionalHazard", "exposition", "hedge", "totalPatrimony", "warrantiesAvailable", "warrantiesUsed", "<init>", "(DIDDDDDDD)V", "component1", "()D", "component2", "()I", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(DIDDDDDDD)Lbr/com/xpinc/stock/exchange/domain/model/Limit;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "D", "getCheckSpecial", "I", "getClientCode", "getCurrentAccountBalance", "getDirectionalHazard", "getExposition", "setExposition", "(D)V", "getHedge", "getTotalPatrimony", "getWarrantiesAvailable", "getWarrantiesUsed"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Limit {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final double checkSpecial;
    private final int clientCode;
    private final double currentAccountBalance;
    private final double directionalHazard;
    private double exposition;
    private final double hedge;
    private final double totalPatrimony;
    private final double warrantiesAvailable;
    private final double warrantiesUsed;

    public Limit(double d, int i, double d2, double d3, double d4, double d5, double d6, double d7, double d8) {
        this.checkSpecial = d;
        this.clientCode = i;
        this.currentAccountBalance = d2;
        this.directionalHazard = d3;
        this.exposition = d4;
        this.hedge = d5;
        this.totalPatrimony = d6;
        this.warrantiesAvailable = d7;
        this.warrantiesUsed = d8;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.checkSpecial;
        int i2 = this.clientCode;
        double d2 = this.currentAccountBalance;
        double d3 = this.directionalHazard;
        double d4 = this.exposition;
        double d5 = this.hedge;
        double d6 = this.totalPatrimony;
        double d7 = this.warrantiesAvailable;
        double d8 = this.warrantiesUsed;
        StringBuilder sb = new StringBuilder("Limit(checkSpecial=");
        sb.append(d);
        sb.append(", clientCode=");
        sb.append(i2);
        sb.append(", currentAccountBalance=");
        sb.append(d2);
        sb.append(", directionalHazard=");
        sb.append(d3);
        sb.append(", exposition=");
        sb.append(d4);
        sb.append(", hedge=");
        sb.append(d5);
        sb.append(", totalPatrimony=");
        sb.append(d6);
        sb.append(", warrantiesAvailable=");
        sb.append(d7);
        sb.append(", warrantiesUsed=");
        sb.append(d8);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final void setExposition(double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 109;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.exposition = d;
        int i5 = i2 + 37;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((((((((((((((UByte$$ExternalSyntheticBackport0.m(this.checkSpecial) * 31) + this.clientCode) * 31) + UByte$$ExternalSyntheticBackport0.m(this.currentAccountBalance)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.directionalHazard)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.exposition)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.hedge)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.totalPatrimony)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.warrantiesAvailable)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.warrantiesUsed);
        int i4 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iM;
    }

    public final double getWarrantiesUsed() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 107;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.warrantiesUsed;
        int i5 = i2 + 79;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getWarrantiesAvailable() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.warrantiesAvailable;
        }
        throw null;
    }

    public final double getTotalPatrimony() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.totalPatrimony;
        }
        int i3 = 50 / 0;
        return this.totalPatrimony;
    }

    public final double getHedge() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.hedge;
        int i5 = i3 + 103;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getExposition() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.exposition;
        if (i4 != 0) {
            int i5 = 21 / 0;
        }
        int i6 = i3 + 103;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return d;
    }

    public final double getDirectionalHazard() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 99;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.directionalHazard;
        int i5 = i2 + 85;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getCurrentAccountBalance() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 9;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.currentAccountBalance;
        int i5 = i2 + 105;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final int getClientCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 81;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.clientCode;
        int i6 = i2 + 71;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final double getCheckSpecial() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.checkSpecial;
        int i5 = i2 + 85;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 49 / 0;
        }
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 79;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i2 + 35;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (!(other instanceof Limit)) {
            int i8 = i4 + 33;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        Limit limit = (Limit) other;
        if (Double.compare(this.checkSpecial, limit.checkSpecial) != 0) {
            int i10 = ColorUtilsCompanion + 101;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (this.clientCode != limit.clientCode) {
            return false;
        }
        if (Double.compare(this.currentAccountBalance, limit.currentAccountBalance) != 0) {
            int i12 = IsEnabledMessageCompanion + 5;
            ColorUtilsCompanion = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        if (Double.compare(this.directionalHazard, limit.directionalHazard) != 0 || Double.compare(this.exposition, limit.exposition) != 0 || Double.compare(this.hedge, limit.hedge) != 0) {
            return false;
        }
        if (Double.compare(this.totalPatrimony, limit.totalPatrimony) != 0) {
            int i14 = ColorUtilsCompanion + 11;
            IsEnabledMessageCompanion = i14 % 128;
            return i14 % 2 != 0;
        }
        if (Double.compare(this.warrantiesAvailable, limit.warrantiesAvailable) == 0) {
            return Double.compare(this.warrantiesUsed, limit.warrantiesUsed) == 0;
        }
        int i15 = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i15 % 128;
        int i16 = i15 % 2;
        return false;
    }

    public final Limit copy(double checkSpecial, int clientCode, double currentAccountBalance, double directionalHazard, double exposition, double hedge, double totalPatrimony, double warrantiesAvailable, double warrantiesUsed) {
        int i = 2 % 2;
        Limit limit = new Limit(checkSpecial, clientCode, currentAccountBalance, directionalHazard, exposition, hedge, totalPatrimony, warrantiesAvailable, warrantiesUsed);
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return limit;
    }

    public final double component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.warrantiesUsed;
        }
        throw null;
    }

    public final double component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        double d = this.warrantiesAvailable;
        int i5 = i3 + 69;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        double d = this.totalPatrimony;
        if (i4 == 0) {
            int i5 = 19 / 0;
        }
        int i6 = i3 + 3;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return d;
    }

    public final double component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 123;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        double d = this.hedge;
        int i4 = i2 + 13;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        double d = this.exposition;
        int i5 = i3 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final double component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        double d = this.directionalHazard;
        int i5 = i3 + 107;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.currentAccountBalance;
        }
        throw null;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.clientCode;
        int i6 = i3 + 55;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 63 / 0;
        }
        return i5;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.checkSpecial;
        int i5 = i3 + 105;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 92 / 0;
        }
        return d;
    }

    public static /* synthetic */ Limit copy$default(Limit limit, double d, int i, double d2, double d3, double d4, double d5, double d6, double d7, double d8, int i2, Object obj) {
        double d9;
        double d10;
        double d11;
        double d12;
        double d13;
        double d14;
        double d15;
        double d16;
        double d17;
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i4 = IsEnabledMessageCompanion + 89;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                d9 = limit.checkSpecial;
                int i5 = 81 / 0;
            } else {
                d9 = limit.checkSpecial;
            }
        } else {
            d9 = d;
        }
        int i6 = (i2 & 2) != 0 ? limit.clientCode : i;
        if ((i2 & 4) != 0) {
            int i7 = ColorUtilsCompanion;
            int i8 = i7 + 65;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            d10 = limit.currentAccountBalance;
            int i10 = i7 + 75;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
        } else {
            d10 = d2;
        }
        double d18 = (i2 & 8) != 0 ? limit.directionalHazard : d3;
        if ((i2 & 16) != 0) {
            int i12 = IsEnabledMessageCompanion + 105;
            ColorUtilsCompanion = i12 % 128;
            int i13 = i12 % 2;
            d11 = limit.exposition;
        } else {
            d11 = d4;
        }
        double d19 = (i2 & 32) != 0 ? limit.hedge : d5;
        if ((i2 & 64) != 0) {
            int i14 = ColorUtilsCompanion + 121;
            IsEnabledMessageCompanion = i14 % 128;
            if (i14 % 2 != 0) {
                double d20 = limit.totalPatrimony;
                throw null;
            }
            d12 = d9;
            d13 = limit.totalPatrimony;
        } else {
            d12 = d9;
            d13 = d6;
        }
        if ((i2 & 128) != 0) {
            int i15 = IsEnabledMessageCompanion;
            int i16 = i15 + 105;
            d14 = d13;
            ColorUtilsCompanion = i16 % 128;
            if (i16 % 2 == 0) {
                double d21 = limit.warrantiesAvailable;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            d15 = limit.warrantiesAvailable;
            int i17 = i15 + 113;
            ColorUtilsCompanion = i17 % 128;
            int i18 = i17 % 2;
        } else {
            d14 = d13;
            d15 = d7;
        }
        if ((i2 & 256) != 0) {
            int i19 = ColorUtilsCompanion + 13;
            IsEnabledMessageCompanion = i19 % 128;
            int i20 = i19 % 2;
            d16 = d15;
            d17 = limit.warrantiesUsed;
        } else {
            d16 = d15;
            d17 = d8;
        }
        return limit.copy(d12, i6, d10, d18, d11, d19, d14, d16, d17);
    }
}
