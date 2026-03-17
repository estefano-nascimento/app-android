package br.com.xpinc.finance.digitalaccount.home.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ2\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/data/model/InvestmentAccountWidgetPortfolio;", "", "", "label", "balance", "balancePrefix", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/digitalaccount/home/data/model/InvestmentAccountWidgetPortfolio;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getBalance", "getBalancePrefix"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InvestmentAccountWidgetPortfolio {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final String balance;
    private final String balancePrefix;
    private final String label;

    public InvestmentAccountWidgetPortfolio(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        this.label = str;
        this.balance = str2;
        this.balancePrefix = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        String str2 = this.balance;
        String str3 = this.balancePrefix;
        StringBuilder sb = new StringBuilder("InvestmentAccountWidgetPortfolio(label=");
        sb.append(str);
        sb.append(", balance=");
        sb.append(str2);
        sb.append(", balancePrefix=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.label.hashCode();
        String str = this.balance;
        if (str == null) {
            int i4 = ColorUtilsCompanion;
            int i5 = i4 + 71;
            FlutterError = i5 % 128;
            iHashCode = i5 % 2 == 0 ? 1 : 0;
            int i6 = i4 + 23;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 4 / 3;
            }
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.balancePrefix;
        return (((iHashCode2 * 31) + iHashCode) * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 65;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 47;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBalancePrefix() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.balancePrefix;
        int i5 = i3 + 45;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBalance() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.balance;
        int i4 = i3 + 95;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 44 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 43;
            FlutterError = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof InvestmentAccountWidgetPortfolio)) {
            int i3 = FlutterError + 39;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        InvestmentAccountWidgetPortfolio investmentAccountWidgetPortfolio = (InvestmentAccountWidgetPortfolio) other;
        if (!Intrinsics.areEqual(this.label, investmentAccountWidgetPortfolio.label) || !Intrinsics.areEqual(this.balance, investmentAccountWidgetPortfolio.balance)) {
            return false;
        }
        if (Intrinsics.areEqual(this.balancePrefix, investmentAccountWidgetPortfolio.balancePrefix)) {
            return true;
        }
        int i5 = ColorUtilsCompanion + 89;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final InvestmentAccountWidgetPortfolio copy(String label, String balance, String balancePrefix) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(label, "");
        InvestmentAccountWidgetPortfolio investmentAccountWidgetPortfolio = new InvestmentAccountWidgetPortfolio(label, balance, balancePrefix);
        int i2 = ColorUtilsCompanion + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return investmentAccountWidgetPortfolio;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.balancePrefix;
        }
        throw null;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.balance;
            int i4 = 19 / 0;
        } else {
            str = this.balance;
        }
        int i5 = i3 + 45;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.label;
        }
        throw null;
    }

    public static /* synthetic */ InvestmentAccountWidgetPortfolio copy$default(InvestmentAccountWidgetPortfolio investmentAccountWidgetPortfolio, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 7;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = investmentAccountWidgetPortfolio.label;
            int i5 = i4 + 1;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            int i7 = ColorUtilsCompanion + 9;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                String str4 = investmentAccountWidgetPortfolio.balance;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = investmentAccountWidgetPortfolio.balance;
        }
        if ((i & 4) != 0) {
            int i8 = ColorUtilsCompanion + 55;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            str3 = investmentAccountWidgetPortfolio.balancePrefix;
        }
        return investmentAccountWidgetPortfolio.copy(str, str2, str3);
    }
}
