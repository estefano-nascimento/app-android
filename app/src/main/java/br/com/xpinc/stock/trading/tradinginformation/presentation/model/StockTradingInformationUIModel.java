package br.com.xpinc.stock.trading.tradinginformation.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/trading/tradinginformation/presentation/model/StockTradingInformationUIModel;", "", "", "valueLote", "valueAction", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/tradinginformation/presentation/model/StockTradingInformationUIModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getValueLote", "setValueLote", "(Ljava/lang/String;)V", "getValueAction", "setValueAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingInformationUIModel {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private String valueAction;
    private String valueLote;

    public StockTradingInformationUIModel(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.valueLote = str;
        this.valueAction = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockTradingInformationUIModel(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion + 123;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 3 / 2;
            } else {
                int i4 = 2 % 2;
            }
            str = "";
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 29;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
            str2 = "";
        }
        this(str, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.valueLote;
        String str2 = this.valueAction;
        StringBuilder sb = new StringBuilder("StockTradingInformationUIModel(valueLote=");
        sb.append(str);
        sb.append(", valueAction=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setValueLote(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.valueLote = str;
        int i4 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setValueAction(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.valueAction = str;
        int i4 = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.valueLote.hashCode() * 31) + this.valueAction.hashCode();
        int i4 = IsEnabledMessageCompanion + 11;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getValueLote() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.valueLote;
        int i5 = i3 + 1;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getValueAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.valueAction;
        int i5 = i3 + 5;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 1;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i2 + 91;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (!(other instanceof StockTradingInformationUIModel)) {
            int i8 = i4 + 71;
            IsEnabledMessageCompanion = i8 % 128;
            return i8 % 2 != 0;
        }
        StockTradingInformationUIModel stockTradingInformationUIModel = (StockTradingInformationUIModel) other;
        if (!Intrinsics.areEqual(this.valueLote, stockTradingInformationUIModel.valueLote)) {
            return false;
        }
        if (Intrinsics.areEqual(this.valueAction, stockTradingInformationUIModel.valueAction)) {
            return true;
        }
        int i9 = IsEnabledMessageCompanion + 35;
        int i10 = i9 % 128;
        ColorUtilsCompanion = i10;
        int i11 = i9 % 2;
        int i12 = i10 + 115;
        IsEnabledMessageCompanion = i12 % 128;
        int i13 = i12 % 2;
        return false;
    }

    public final StockTradingInformationUIModel copy(String valueLote, String valueAction) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(valueLote, "");
        Intrinsics.checkNotNullParameter(valueAction, "");
        StockTradingInformationUIModel stockTradingInformationUIModel = new StockTradingInformationUIModel(valueLote, valueAction);
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 31 / 0;
        }
        return stockTradingInformationUIModel;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.valueAction;
        int i5 = i3 + 43;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 99 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.valueLote;
        int i5 = i3 + 105;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ StockTradingInformationUIModel copy$default(StockTradingInformationUIModel stockTradingInformationUIModel, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 27;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = stockTradingInformationUIModel.valueLote;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessageCompanion + 75;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str2 = stockTradingInformationUIModel.valueAction;
        }
        return stockTradingInformationUIModel.copy(str, str2);
    }

    public StockTradingInformationUIModel() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
