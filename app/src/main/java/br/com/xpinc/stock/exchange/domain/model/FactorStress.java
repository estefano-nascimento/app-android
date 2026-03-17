package br.com.xpinc.stock.exchange.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJL\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\rR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\r\"\u0004\b\u001f\u0010 R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010$R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010!\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010$R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0012\"\u0004\b)\u0010*R$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010!\u001a\u0004\b+\u0010\u000f\"\u0004\b,\u0010$"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/FactorStress;", "", "", "stock", "", "stress", "valueCerm", "", "codeFactorCerm", "factorCerm", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Double;", "component3", "component4", "()Ljava/lang/Integer;", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;)Lbr/com/xpinc/stock/exchange/domain/model/FactorStress;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getStock", "setStock", "(Ljava/lang/String;)V", "Ljava/lang/Double;", "getStress", "setStress", "(Ljava/lang/Double;)V", "getValueCerm", "setValueCerm", "Ljava/lang/Integer;", "getCodeFactorCerm", "setCodeFactorCerm", "(Ljava/lang/Integer;)V", "getFactorCerm", "setFactorCerm"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FactorStress {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private Integer codeFactorCerm;
    private Double factorCerm;
    private String stock;
    private Double stress;
    private Double valueCerm;

    public FactorStress(String str, Double d, Double d2, Integer num, Double d3) {
        this.stock = str;
        this.stress = d;
        this.valueCerm = d2;
        this.codeFactorCerm = num;
        this.factorCerm = d3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FactorStress(String str, Double d, Double d2, Integer num, Double d3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Double d4;
        Double d5;
        Integer num2;
        Double d6;
        String str2 = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessageCompanion + 109;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            d4 = null;
        } else {
            d4 = d;
        }
        if ((i & 4) != 0) {
            int i5 = FlutterError + 25;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            d5 = null;
        } else {
            d5 = d2;
        }
        if ((i & 8) != 0) {
            int i7 = FlutterError + 11;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                throw null;
            }
            num2 = null;
        } else {
            num2 = num;
        }
        if ((i & 16) != 0) {
            int i8 = 2 % 2;
            d6 = null;
        } else {
            d6 = d3;
        }
        this(str2, d4, d5, num2, d6);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.stock;
        Double d = this.stress;
        Double d2 = this.valueCerm;
        Integer num = this.codeFactorCerm;
        Double d3 = this.factorCerm;
        StringBuilder sb = new StringBuilder("FactorStress(stock=");
        sb.append(str);
        sb.append(", stress=");
        sb.append(d);
        sb.append(", valueCerm=");
        sb.append(d2);
        sb.append(", codeFactorCerm=");
        sb.append(num);
        sb.append(", factorCerm=");
        sb.append(d3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final void setValueCerm(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.valueCerm = d;
        int i5 = i3 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 9 / 0;
        }
    }

    public final void setStress(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.stress = d;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setStock(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.stock = str;
        if (i3 != 0) {
            int i4 = 90 / 0;
        }
    }

    public final void setFactorCerm(Double d) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.factorCerm = d;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setCodeFactorCerm(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.codeFactorCerm = num;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0 ? (str = this.stock) != null : (str = this.stock) != null) {
            iHashCode = str.hashCode();
            int i3 = FlutterError + 27;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            iHashCode = 0;
        }
        Double d = this.stress;
        if (d == null) {
            int i5 = IsEnabledMessageCompanion + 119;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = d.hashCode();
        }
        Double d2 = this.valueCerm;
        int iHashCode4 = d2 == null ? 0 : d2.hashCode();
        Integer num = this.codeFactorCerm;
        if (num == null) {
            iHashCode3 = 1;
            int i7 = IsEnabledMessageCompanion + 1;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                iHashCode3 = 0;
            }
        } else {
            iHashCode3 = num.hashCode();
        }
        Double d3 = this.factorCerm;
        return (((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode4) * 31) + iHashCode3) * 31) + (d3 != null ? d3.hashCode() : 0);
    }

    public final Double getValueCerm() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 51;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.valueCerm;
        int i4 = i2 + 17;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double getStress() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.stress;
        int i5 = i3 + 35;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 67 / 0;
        }
        return d;
    }

    public final String getStock() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.stock;
        }
        throw null;
    }

    public final Double getFactorCerm() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.factorCerm;
        int i5 = i3 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final Integer getCodeFactorCerm() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.codeFactorCerm;
        int i5 = i3 + 17;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 19;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof FactorStress)) {
            int i4 = IsEnabledMessageCompanion + 105;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        FactorStress factorStress = (FactorStress) other;
        if (!Intrinsics.areEqual(this.stock, factorStress.stock)) {
            int i6 = FlutterError + 95;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 26 / 0;
            }
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.stress, (Object) factorStress.stress)) {
            int i8 = IsEnabledMessageCompanion + 11;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.valueCerm, (Object) factorStress.valueCerm)) {
            int i10 = FlutterError + 77;
            IsEnabledMessageCompanion = i10 % 128;
            return i10 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.codeFactorCerm, factorStress.codeFactorCerm)) {
            int i11 = FlutterError + 93;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (Intrinsics.areEqual((Object) this.factorCerm, (Object) factorStress.factorCerm)) {
            return true;
        }
        int i13 = IsEnabledMessageCompanion + 15;
        FlutterError = i13 % 128;
        int i14 = i13 % 2;
        return false;
    }

    public final FactorStress copy(String stock, Double stress, Double valueCerm, Integer codeFactorCerm, Double factorCerm) {
        int i = 2 % 2;
        FactorStress factorStress = new FactorStress(stock, stress, valueCerm, codeFactorCerm, factorCerm);
        int i2 = FlutterError + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return factorStress;
    }

    public final Double component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.factorCerm;
        }
        throw null;
    }

    public final Integer component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.codeFactorCerm;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.valueCerm;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.stress;
        int i5 = i3 + 105;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 15;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.stock;
        int i5 = i2 + 1;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ FactorStress copy$default(FactorStress factorStress, String str, Double d, Double d2, Integer num, Double d3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 49;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            str = factorStress.stock;
        }
        String str2 = str;
        if ((i & 2) != 0) {
            d = factorStress.stress;
        }
        Double d4 = d;
        if ((i & 4) != 0) {
            d2 = factorStress.valueCerm;
        }
        Double d5 = d2;
        if ((i & 8) != 0) {
            int i5 = FlutterError + 61;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            num = factorStress.codeFactorCerm;
        }
        Integer num2 = num;
        if ((i & 16) != 0) {
            d3 = factorStress.factorCerm;
        }
        return factorStress.copy(str2, d4, d5, num2, d3);
    }

    public FactorStress() {
        this(null, null, null, null, null, 31, null);
    }
}
