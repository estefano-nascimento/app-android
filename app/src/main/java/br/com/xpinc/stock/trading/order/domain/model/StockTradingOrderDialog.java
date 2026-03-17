package br.com.xpinc.stock.trading.order.domain.model;

import com.adobe.marketing.mobile.services.ui.alert.views.AlertTestTags;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderDialog;", "", "", "title", "description", AlertTestTags.POSITIVE_BUTTON, AlertTestTags.NEGATIVE_BUTTON, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderDialog;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "getPositiveButton", "getNegativeButton"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderDialog {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String description;
    private final String negativeButton;
    private final String positiveButton;
    private final String title;

    public StockTradingOrderDialog(String str, String str2, String str3, String str4) {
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
        StringBuilder sb = new StringBuilder("StockTradingOrderDialog(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", positiveButton=");
        sb.append(str3);
        sb.append(", negativeButton=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.positiveButton.hashCode()) * 31) + this.negativeButton.hashCode();
        int i4 = IsEnabledMessage + 47;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 103;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getPositiveButton() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.positiveButton;
        int i5 = i3 + 97;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getNegativeButton() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.negativeButton;
        int i5 = i3 + 73;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 121;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 47 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        Object obj = null;
        if (!(other instanceof StockTradingOrderDialog)) {
            int i2 = IsEnabledMessage + 5;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
        StockTradingOrderDialog stockTradingOrderDialog = (StockTradingOrderDialog) other;
        if (!Intrinsics.areEqual(this.title, stockTradingOrderDialog.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.description, stockTradingOrderDialog.description)) {
            int i3 = ColorUtils + 123;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.positiveButton, stockTradingOrderDialog.positiveButton)) {
            return false;
        }
        if (Intrinsics.areEqual(this.negativeButton, stockTradingOrderDialog.negativeButton)) {
            return true;
        }
        int i5 = IsEnabledMessage + 47;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return false;
        }
        obj.hashCode();
        throw null;
    }

    public final StockTradingOrderDialog copy(String title, String description, String positiveButton, String negativeButton) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(positiveButton, "");
        Intrinsics.checkNotNullParameter(negativeButton, "");
        StockTradingOrderDialog stockTradingOrderDialog = new StockTradingOrderDialog(title, description, positiveButton, negativeButton);
        int i2 = IsEnabledMessage + 31;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingOrderDialog;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.negativeButton;
        int i4 = i3 + 19;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.positiveButton;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 79;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.title;
            int i4 = 84 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 111;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 98 / 0;
        }
        return str;
    }

    public static /* synthetic */ StockTradingOrderDialog copy$default(StockTradingOrderDialog stockTradingOrderDialog, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 111;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            str = stockTradingOrderDialog.title;
        }
        if ((i & 2) != 0) {
            int i8 = i3 + 119;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            str2 = stockTradingOrderDialog.description;
        }
        if ((i & 4) != 0) {
            str3 = stockTradingOrderDialog.positiveButton;
        }
        if ((i & 8) != 0) {
            int i10 = ColorUtils + 17;
            IsEnabledMessage = i10 % 128;
            if (i10 % 2 != 0) {
                String str5 = stockTradingOrderDialog.negativeButton;
                throw null;
            }
            str4 = stockTradingOrderDialog.negativeButton;
        }
        return stockTradingOrderDialog.copy(str, str2, str3, str4);
    }
}
