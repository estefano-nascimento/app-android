package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountFutureStatementEntry;", "", "", "date", "label", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountFutureStatementEntry;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDate", "getLabel", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InvestmentAccountFutureStatementEntry {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String date;
    private final String label;
    private final String value;

    public InvestmentAccountFutureStatementEntry(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.date = str;
        this.label = str2;
        this.value = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.date;
        String str2 = this.label;
        String str3 = this.value;
        StringBuilder sb = new StringBuilder("InvestmentAccountFutureStatementEntry(date=");
        sb.append(str);
        sb.append(", label=");
        sb.append(str2);
        sb.append(", value=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 83;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.date.hashCode() * 31) + this.label.hashCode()) * 31) + this.value.hashCode();
        int i4 = FlutterError + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 99;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 39;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 41 / 0;
        }
        return str;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.label;
        }
        throw null;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 121;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.date;
        int i5 = i2 + 47;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 61;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof InvestmentAccountFutureStatementEntry)) {
            int i3 = ColorUtils + 63;
            FlutterError = i3 % 128;
            return i3 % 2 != 0;
        }
        InvestmentAccountFutureStatementEntry investmentAccountFutureStatementEntry = (InvestmentAccountFutureStatementEntry) other;
        if (!Intrinsics.areEqual(this.date, investmentAccountFutureStatementEntry.date)) {
            return false;
        }
        if (Intrinsics.areEqual(this.label, investmentAccountFutureStatementEntry.label)) {
            return Intrinsics.areEqual(this.value, investmentAccountFutureStatementEntry.value);
        }
        int i4 = ColorUtils + 109;
        FlutterError = i4 % 128;
        return i4 % 2 != 0;
    }

    public final InvestmentAccountFutureStatementEntry copy(String date, String label, String value) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(date, "");
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(value, "");
        InvestmentAccountFutureStatementEntry investmentAccountFutureStatementEntry = new InvestmentAccountFutureStatementEntry(date, label, value);
        int i2 = FlutterError + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 56 / 0;
        }
        return investmentAccountFutureStatementEntry;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 55;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 77;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 55;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 71;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.date;
        int i5 = i2 + 19;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 85 / 0;
        }
        return str;
    }

    public static /* synthetic */ InvestmentAccountFutureStatementEntry copy$default(InvestmentAccountFutureStatementEntry investmentAccountFutureStatementEntry, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 7;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0 && (i & 1) != 0) {
            str = investmentAccountFutureStatementEntry.date;
        }
        if ((i & 2) != 0) {
            int i5 = i3 + 53;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str2 = investmentAccountFutureStatementEntry.label;
            if (i6 != 0) {
                int i7 = 8 / 0;
            }
        }
        if ((i & 4) != 0) {
            str3 = investmentAccountFutureStatementEntry.value;
        }
        return investmentAccountFutureStatementEntry.copy(str, str2, str3);
    }
}
