package br.com.xpinc.trading.orderdetail.presentation.model;

import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailCancelDialog;", "", "", "title", "description", "buttonTextPositive", "buttonTextNegative", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailCancelDialog;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "getButtonTextPositive", "getButtonTextNegative"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderDetailCancelDialog {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final String buttonTextNegative;
    private final String buttonTextPositive;
    private final String description;
    private final String title;

    public StockTradingOrderDetailCancelDialog(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.title = str;
        this.description = str2;
        this.buttonTextPositive = str3;
        this.buttonTextNegative = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.buttonTextPositive;
        String str4 = this.buttonTextNegative;
        StringBuilder sb = new StringBuilder("StockTradingOrderDetailCancelDialog(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", buttonTextPositive=");
        sb.append(str3);
        sb.append(", buttonTextNegative=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        FlutterError = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (((((this.title.hashCode() + 98) >>> this.description.hashCode()) - 44) >>> this.buttonTextPositive.hashCode()) + PaymentManager.ERROR_TRANSACTION_TIMED_OUT) >> this.buttonTextNegative.hashCode() : (((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.buttonTextPositive.hashCode()) * 31) + this.buttonTextNegative.hashCode();
        int i3 = ColorUtilsCompanion + 101;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        throw null;
    }

    public final String getDescription() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.description;
            int i4 = 26 / 0;
        } else {
            str = this.description;
        }
        int i5 = i3 + 35;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getButtonTextPositive() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.buttonTextPositive;
        int i5 = i3 + 23;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getButtonTextNegative() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 65;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.buttonTextNegative;
        int i5 = i2 + 113;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 31 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingOrderDetailCancelDialog)) {
            int i5 = i3 + 123;
            ColorUtilsCompanion = i5 % 128;
            return i5 % 2 != 0;
        }
        StockTradingOrderDetailCancelDialog stockTradingOrderDetailCancelDialog = (StockTradingOrderDetailCancelDialog) other;
        if (!Intrinsics.areEqual(this.title, stockTradingOrderDetailCancelDialog.title)) {
            int i6 = ColorUtilsCompanion + 97;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.description, stockTradingOrderDetailCancelDialog.description)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.buttonTextPositive, stockTradingOrderDetailCancelDialog.buttonTextPositive)) {
            int i8 = ColorUtilsCompanion + 1;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.buttonTextNegative, stockTradingOrderDetailCancelDialog.buttonTextNegative)) {
            return true;
        }
        int i10 = ColorUtilsCompanion + 111;
        int i11 = i10 % 128;
        FlutterError = i11;
        int i12 = i10 % 2;
        int i13 = i11 + 103;
        ColorUtilsCompanion = i13 % 128;
        int i14 = i13 % 2;
        return false;
    }

    public final StockTradingOrderDetailCancelDialog copy(String title, String description, String buttonTextPositive, String buttonTextNegative) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(buttonTextPositive, "");
        Intrinsics.checkNotNullParameter(buttonTextNegative, "");
        StockTradingOrderDetailCancelDialog stockTradingOrderDetailCancelDialog = new StockTradingOrderDetailCancelDialog(title, description, buttonTextPositive, buttonTextNegative);
        int i2 = ColorUtilsCompanion + 25;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 53 / 0;
        }
        return stockTradingOrderDetailCancelDialog;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 25;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.buttonTextNegative;
        int i5 = i2 + 63;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.buttonTextPositive;
        if (i3 == 0) {
            int i4 = 41 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 67;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 95 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 9;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 77 / 0;
        }
        return str;
    }

    public static /* synthetic */ StockTradingOrderDetailCancelDialog copy$default(StockTradingOrderDetailCancelDialog stockTradingOrderDetailCancelDialog, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError;
            int i4 = i3 + 43;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                String str5 = stockTradingOrderDetailCancelDialog.title;
                throw null;
            }
            String str6 = stockTradingOrderDetailCancelDialog.title;
            int i5 = i3 + 87;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str = str6;
        }
        if ((i & 2) != 0) {
            int i7 = FlutterError + 11;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            str2 = stockTradingOrderDetailCancelDialog.description;
        }
        if ((i & 4) != 0) {
            str3 = stockTradingOrderDetailCancelDialog.buttonTextPositive;
        }
        if ((i & 8) != 0) {
            int i9 = ColorUtilsCompanion + 69;
            int i10 = i9 % 128;
            FlutterError = i10;
            int i11 = i9 % 2;
            str4 = stockTradingOrderDetailCancelDialog.buttonTextNegative;
            int i12 = i10 + 117;
            ColorUtilsCompanion = i12 % 128;
            int i13 = i12 % 2;
        }
        return stockTradingOrderDetailCancelDialog.copy(str, str2, str3, str4);
    }
}
