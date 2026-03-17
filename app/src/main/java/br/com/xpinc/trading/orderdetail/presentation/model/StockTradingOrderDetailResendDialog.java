package br.com.xpinc.trading.orderdetail.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailResendDialog;", "", "", "title", "description", "checkBoxDescription", "buttonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailResendDialog;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "getCheckBoxDescription", "getButtonText"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderDetailResendDialog {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String buttonText;
    private final String checkBoxDescription;
    private final String description;
    private final String title;

    public StockTradingOrderDetailResendDialog(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.title = str;
        this.description = str2;
        this.checkBoxDescription = str3;
        this.buttonText = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.checkBoxDescription;
        String str4 = this.buttonText;
        StringBuilder sb = new StringBuilder("StockTradingOrderDetailResendDialog(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", checkBoxDescription=");
        sb.append(str3);
        sb.append(", buttonText=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.checkBoxDescription.hashCode()) * 31) + this.buttonText.hashCode();
        int i4 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 35 / 0;
        }
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 29;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        throw null;
    }

    public final String getCheckBoxDescription() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 67;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.checkBoxDescription;
            int i4 = 73 / 0;
        } else {
            str = this.checkBoxDescription;
        }
        int i5 = i2 + 7;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getButtonText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 63;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.buttonText;
        int i5 = i2 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 107;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i2 + 33;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (!(other instanceof StockTradingOrderDetailResendDialog)) {
            int i8 = i4 + 45;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        StockTradingOrderDetailResendDialog stockTradingOrderDetailResendDialog = (StockTradingOrderDetailResendDialog) other;
        if (!Intrinsics.areEqual(this.title, stockTradingOrderDetailResendDialog.title)) {
            int i10 = IsEnabledMessage + 93;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.description, stockTradingOrderDetailResendDialog.description)) {
            return Intrinsics.areEqual(this.checkBoxDescription, stockTradingOrderDetailResendDialog.checkBoxDescription) && Intrinsics.areEqual(this.buttonText, stockTradingOrderDetailResendDialog.buttonText);
        }
        int i12 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i12 % 128;
        int i13 = i12 % 2;
        return false;
    }

    public final StockTradingOrderDetailResendDialog copy(String title, String description, String checkBoxDescription, String buttonText) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(checkBoxDescription, "");
        Intrinsics.checkNotNullParameter(buttonText, "");
        StockTradingOrderDetailResendDialog stockTradingOrderDetailResendDialog = new StockTradingOrderDetailResendDialog(title, description, checkBoxDescription, buttonText);
        int i2 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderDetailResendDialog;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 95;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.buttonText;
        int i5 = i2 + 125;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 88 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.checkBoxDescription;
        int i4 = i3 + 5;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 18 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 117;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 99;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 44 / 0;
        }
        return str;
    }

    public static /* synthetic */ StockTradingOrderDetailResendDialog copy$default(StockTradingOrderDetailResendDialog stockTradingOrderDetailResendDialog, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 57;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                str = stockTradingOrderDetailResendDialog.title;
                int i7 = 52 / 0;
            } else {
                str = stockTradingOrderDetailResendDialog.title;
            }
        }
        if ((i & 2) != 0) {
            int i8 = i3 + 67;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            str2 = stockTradingOrderDetailResendDialog.description;
        }
        if ((i & 4) != 0) {
            str3 = stockTradingOrderDetailResendDialog.checkBoxDescription;
        }
        if ((i & 8) != 0) {
            int i10 = i3 + 39;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            str4 = stockTradingOrderDetailResendDialog.buttonText;
        }
        return stockTradingOrderDetailResendDialog.copy(str, str2, str3, str4);
    }
}
