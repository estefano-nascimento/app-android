package br.com.xpinc.stock.trading.newturbotrade.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/presentation/model/StockTurboTradeDialogModel;", "", "", "title", "description", "negativeText", "positiveText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/newturbotrade/presentation/model/StockTurboTradeDialogModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "getNegativeText", "getPositiveText"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTurboTradeDialogModel {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String description;
    private final String negativeText;
    private final String positiveText;
    private final String title;

    public StockTurboTradeDialogModel(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.title = str;
        this.description = str2;
        this.negativeText = str3;
        this.positiveText = str4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockTurboTradeDialogModel(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = ColorUtilsCompanion + 61;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 21;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str3 = "";
        }
        this(str, str2, str3, str4);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.negativeText;
        String str4 = this.positiveText;
        StringBuilder sb = new StringBuilder("StockTurboTradeDialogModel(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", negativeText=");
        sb.append(str3);
        sb.append(", positiveText=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.negativeText.hashCode()) * 31) + this.positiveText.hashCode();
        int i4 = ColorUtilsCompanion + 69;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 113;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 31;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getPositiveText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.positiveText;
        int i5 = i3 + 71;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 14 / 0;
        }
        return str;
    }

    public final String getNegativeText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 121;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.negativeText;
        int i5 = i2 + 35;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.description;
        int i4 = i3 + 19;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 95;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof StockTurboTradeDialogModel)) {
            int i4 = ColorUtilsCompanion + 51;
            IsEnabledMessage = i4 % 128;
            return i4 % 2 != 0;
        }
        StockTurboTradeDialogModel stockTurboTradeDialogModel = (StockTurboTradeDialogModel) other;
        if (!Intrinsics.areEqual(this.title, stockTurboTradeDialogModel.title) || !Intrinsics.areEqual(this.description, stockTurboTradeDialogModel.description) || !Intrinsics.areEqual(this.negativeText, stockTurboTradeDialogModel.negativeText)) {
            return false;
        }
        if (Intrinsics.areEqual(this.positiveText, stockTurboTradeDialogModel.positiveText)) {
            return true;
        }
        int i5 = ColorUtilsCompanion + 25;
        int i6 = i5 % 128;
        IsEnabledMessage = i6;
        int i7 = i5 % 2;
        int i8 = i6 + 95;
        ColorUtilsCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 3 / 0;
        }
        return false;
    }

    public final StockTurboTradeDialogModel copy(String title, String description, String negativeText, String positiveText) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(negativeText, "");
        Intrinsics.checkNotNullParameter(positiveText, "");
        StockTurboTradeDialogModel stockTurboTradeDialogModel = new StockTurboTradeDialogModel(title, description, negativeText, positiveText);
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTurboTradeDialogModel;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.positiveText;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.negativeText;
        if (i3 == 0) {
            int i4 = 19 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.description;
        }
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.title;
            int i4 = 68 / 0;
        } else {
            str = this.title;
        }
        int i5 = i3 + 65;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 83 / 0;
        }
        return str;
    }

    public static /* synthetic */ StockTurboTradeDialogModel copy$default(StockTurboTradeDialogModel stockTurboTradeDialogModel, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 85;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = stockTurboTradeDialogModel.title;
        }
        if ((i & 2) != 0) {
            str2 = stockTurboTradeDialogModel.description;
        }
        Object obj2 = null;
        if ((i & 4) != 0) {
            int i5 = i4 + 5;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                String str5 = stockTurboTradeDialogModel.negativeText;
                obj2.hashCode();
                throw null;
            }
            str3 = stockTurboTradeDialogModel.negativeText;
        }
        if ((i & 8) != 0) {
            int i6 = i4 + 121;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                String str6 = stockTurboTradeDialogModel.positiveText;
                throw null;
            }
            str4 = stockTurboTradeDialogModel.positiveText;
        }
        StockTurboTradeDialogModel stockTurboTradeDialogModelCopy = stockTurboTradeDialogModel.copy(str, str2, str3, str4);
        int i7 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 == 0) {
            return stockTurboTradeDialogModelCopy;
        }
        throw null;
    }
}
