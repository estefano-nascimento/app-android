package br.com.xpinc.stock.trading.custody.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJ`\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b%\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b&\u0010\u000eR\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b'\u0010\u000eR\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b(\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/trading/custody/presentation/model/StockTradingCustodyUiModel;", "", "", "positionLabel", "positionValue", "averagePriceLabel", "averagePriceValue", "gainLossLabel", "gainLossValue", "totalLabel", "totalValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/custody/presentation/model/StockTradingCustodyUiModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getPositionLabel", "getPositionValue", "getAveragePriceLabel", "getAveragePriceValue", "getGainLossLabel", "getGainLossValue", "getTotalLabel", "getTotalValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingCustodyUiModel {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final String averagePriceLabel;
    private final String averagePriceValue;
    private final String gainLossLabel;
    private final String gainLossValue;
    private final String positionLabel;
    private final String positionValue;
    private final String totalLabel;
    private final String totalValue;

    public StockTradingCustodyUiModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        Intrinsics.checkNotNullParameter(str7, "");
        Intrinsics.checkNotNullParameter(str8, "");
        this.positionLabel = str;
        this.positionValue = str2;
        this.averagePriceLabel = str3;
        this.averagePriceValue = str4;
        this.gainLossLabel = str5;
        this.gainLossValue = str6;
        this.totalLabel = str7;
        this.totalValue = str8;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.positionLabel;
        String str2 = this.positionValue;
        String str3 = this.averagePriceLabel;
        String str4 = this.averagePriceValue;
        String str5 = this.gainLossLabel;
        String str6 = this.gainLossValue;
        String str7 = this.totalLabel;
        String str8 = this.totalValue;
        StringBuilder sb = new StringBuilder("StockTradingCustodyUiModel(positionLabel=");
        sb.append(str);
        sb.append(", positionValue=");
        sb.append(str2);
        sb.append(", averagePriceLabel=");
        sb.append(str3);
        sb.append(", averagePriceValue=");
        sb.append(str4);
        sb.append(", gainLossLabel=");
        sb.append(str5);
        sb.append(", gainLossValue=");
        sb.append(str6);
        sb.append(", totalLabel=");
        sb.append(str7);
        sb.append(", totalValue=");
        sb.append(str8);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((this.positionLabel.hashCode() * 31) + this.positionValue.hashCode()) * 31) + this.averagePriceLabel.hashCode()) * 31) + this.averagePriceValue.hashCode()) * 31) + this.gainLossLabel.hashCode()) * 31) + this.gainLossValue.hashCode()) * 31) + this.totalLabel.hashCode()) * 31) + this.totalValue.hashCode();
        int i4 = IsEnabledMessage + 49;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTotalValue() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 73;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.totalValue;
        int i5 = i2 + 109;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTotalLabel() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.totalLabel;
        int i5 = i3 + 25;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getPositionValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.positionValue;
        }
        throw null;
    }

    public final String getPositionLabel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 91;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.positionLabel;
        int i5 = i2 + 11;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getGainLossValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 57;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.gainLossValue;
        int i5 = i2 + 1;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getGainLossLabel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.gainLossLabel;
        int i4 = i3 + 117;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getAveragePriceValue() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 111;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.averagePriceValue;
            int i4 = 52 / 0;
        } else {
            str = this.averagePriceValue;
        }
        int i5 = i2 + 11;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getAveragePriceLabel() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.averagePriceLabel;
        if (i3 == 0) {
            int i4 = 40 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 13;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof StockTradingCustodyUiModel)) {
            int i4 = ColorUtils + 27;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        StockTradingCustodyUiModel stockTradingCustodyUiModel = (StockTradingCustodyUiModel) other;
        if (!Intrinsics.areEqual(this.positionLabel, stockTradingCustodyUiModel.positionLabel) || (!Intrinsics.areEqual(this.positionValue, stockTradingCustodyUiModel.positionValue))) {
            return false;
        }
        if (!Intrinsics.areEqual(this.averagePriceLabel, stockTradingCustodyUiModel.averagePriceLabel)) {
            int i6 = IsEnabledMessage + 67;
            ColorUtils = i6 % 128;
            return i6 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.averagePriceValue, stockTradingCustodyUiModel.averagePriceValue) || !Intrinsics.areEqual(this.gainLossLabel, stockTradingCustodyUiModel.gainLossLabel)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.gainLossValue, stockTradingCustodyUiModel.gainLossValue)) {
            int i7 = IsEnabledMessage + 93;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.totalLabel, stockTradingCustodyUiModel.totalLabel)) {
            int i9 = ColorUtils + 99;
            IsEnabledMessage = i9 % 128;
            return i9 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.totalValue, stockTradingCustodyUiModel.totalValue)) {
            return false;
        }
        int i10 = IsEnabledMessage + 69;
        ColorUtils = i10 % 128;
        int i11 = i10 % 2;
        return true;
    }

    public final StockTradingCustodyUiModel copy(String positionLabel, String positionValue, String averagePriceLabel, String averagePriceValue, String gainLossLabel, String gainLossValue, String totalLabel, String totalValue) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(positionLabel, "");
        Intrinsics.checkNotNullParameter(positionValue, "");
        Intrinsics.checkNotNullParameter(averagePriceLabel, "");
        Intrinsics.checkNotNullParameter(averagePriceValue, "");
        Intrinsics.checkNotNullParameter(gainLossLabel, "");
        Intrinsics.checkNotNullParameter(gainLossValue, "");
        Intrinsics.checkNotNullParameter(totalLabel, "");
        Intrinsics.checkNotNullParameter(totalValue, "");
        StockTradingCustodyUiModel stockTradingCustodyUiModel = new StockTradingCustodyUiModel(positionLabel, positionValue, averagePriceLabel, averagePriceValue, gainLossLabel, gainLossValue, totalLabel, totalValue);
        int i2 = ColorUtils + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingCustodyUiModel;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.totalValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component7() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.totalLabel;
            int i4 = 90 / 0;
        } else {
            str = this.totalLabel;
        }
        int i5 = i3 + 9;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.gainLossValue;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.gainLossLabel;
        int i4 = i2 + 27;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.averagePriceValue;
        int i5 = i2 + 45;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.averagePriceLabel;
        int i5 = i3 + 125;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 75 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.positionValue;
        int i5 = i3 + 99;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 98 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.positionLabel;
        int i5 = i3 + 63;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 79 / 0;
        }
        return str;
    }

    public static /* synthetic */ StockTradingCustodyUiModel copy$default(StockTradingCustodyUiModel stockTradingCustodyUiModel, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        String str9;
        String str10;
        String str11;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 25;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        String str12 = (i3 % 2 != 0 ? (i & 1) == 0 : (i & 1) == 0) ? str : stockTradingCustodyUiModel.positionLabel;
        if ((i & 2) != 0) {
            int i5 = i4 + 45;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            str9 = stockTradingCustodyUiModel.positionValue;
        } else {
            str9 = str2;
        }
        String str13 = (i & 4) != 0 ? stockTradingCustodyUiModel.averagePriceLabel : str3;
        if ((i & 8) != 0) {
            str10 = stockTradingCustodyUiModel.averagePriceValue;
            int i7 = ColorUtils + 101;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        } else {
            str10 = str4;
        }
        if ((i & 16) != 0) {
            int i9 = IsEnabledMessage + 63;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            str11 = stockTradingCustodyUiModel.gainLossLabel;
        } else {
            str11 = str5;
        }
        return stockTradingCustodyUiModel.copy(str12, str9, str13, str10, str11, (i & 32) != 0 ? stockTradingCustodyUiModel.gainLossValue : str6, (i & 64) != 0 ? stockTradingCustodyUiModel.totalLabel : str7, (i & 128) != 0 ? stockTradingCustodyUiModel.totalValue : str8);
    }
}
