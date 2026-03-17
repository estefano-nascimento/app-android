package br.com.xpinc.stock.trading.order.presentation.model;

import com.adobe.marketing.mobile.services.ui.alert.views.AlertTestTags;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderDialogUIModel;", "", "", "title", "description", AlertTestTags.POSITIVE_BUTTON, AlertTestTags.NEGATIVE_BUTTON, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderDialogUIModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "getPositiveButton", "getNegativeButton"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderDialogUIModel {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String description;
    private final String negativeButton;
    private final String positiveButton;
    private final String title;

    public StockTradingOrderDialogUIModel(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.title = str;
        this.description = str2;
        this.positiveButton = str3;
        this.negativeButton = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.positiveButton;
        String str4 = this.negativeButton;
        StringBuilder sb = new StringBuilder("StockTradingOrderDialogUIModel(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", positiveButton=");
        sb.append(str3);
        sb.append(", negativeButton=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.positiveButton.hashCode()) * 31) + this.negativeButton.hashCode();
        int i4 = FlutterError + 41;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 89;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getPositiveButton() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.positiveButton;
        int i5 = i3 + 11;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getNegativeButton() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.negativeButton;
        int i4 = i3 + 79;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 78 / 0;
        }
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 77;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 57;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingOrderDialogUIModel)) {
            return false;
        }
        StockTradingOrderDialogUIModel stockTradingOrderDialogUIModel = (StockTradingOrderDialogUIModel) other;
        if (!Intrinsics.areEqual(this.title, stockTradingOrderDialogUIModel.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.description, stockTradingOrderDialogUIModel.description)) {
            int i3 = FlutterError + 19;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.positiveButton, stockTradingOrderDialogUIModel.positiveButton)) {
            int i5 = FlutterError + 95;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.negativeButton, stockTradingOrderDialogUIModel.negativeButton)) {
            return true;
        }
        int i7 = FlutterError + 105;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final StockTradingOrderDialogUIModel copy(String title, String description, String positiveButton, String negativeButton) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(positiveButton, "");
        Intrinsics.checkNotNullParameter(negativeButton, "");
        StockTradingOrderDialogUIModel stockTradingOrderDialogUIModel = new StockTradingOrderDialogUIModel(title, description, positiveButton, negativeButton);
        int i2 = FlutterError + 97;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTradingOrderDialogUIModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.negativeButton;
        int i5 = i3 + 73;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 121;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.positiveButton;
        int i5 = i2 + 115;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 15;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 99;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 10 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 51;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 19;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ StockTradingOrderDialogUIModel copy$default(StockTradingOrderDialogUIModel stockTradingOrderDialogUIModel, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 125;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = stockTradingOrderDialogUIModel.title;
        }
        if ((i & 2) != 0) {
            str2 = stockTradingOrderDialogUIModel.description;
        }
        if ((i & 4) != 0) {
            str3 = stockTradingOrderDialogUIModel.positiveButton;
        }
        if ((i & 8) != 0) {
            str4 = stockTradingOrderDialogUIModel.negativeButton;
            int i6 = i3 + 95;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
        return stockTradingOrderDialogUIModel.copy(str, str2, str3, str4);
    }
}
