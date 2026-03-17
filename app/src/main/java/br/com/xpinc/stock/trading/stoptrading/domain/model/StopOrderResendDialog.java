package br.com.xpinc.stock.trading.stoptrading.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/domain/model/StopOrderResendDialog;", "", "", "title", "description", "checkBoxDescription", "buttonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/stoptrading/domain/model/StopOrderResendDialog;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "getCheckBoxDescription", "getButtonText"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StopOrderResendDialog {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final String buttonText;
    private final String checkBoxDescription;
    private final String description;
    private final String title;

    public StopOrderResendDialog(String str, String str2, String str3, String str4) {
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
        StringBuilder sb = new StringBuilder("StopOrderResendDialog(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", checkBoxDescription=");
        sb.append(str3);
        sb.append(", buttonText=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.checkBoxDescription.hashCode()) * 31) + this.buttonText.hashCode();
        int i4 = ColorUtilsCompanion + 33;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 49;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 43;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.description;
        if (i3 != 0) {
            int i4 = 29 / 0;
        }
        return str;
    }

    public final String getCheckBoxDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 73;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.checkBoxDescription;
        int i5 = i2 + 15;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getButtonText() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.buttonText;
        int i5 = i3 + 61;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StopOrderResendDialog)) {
            return false;
        }
        StopOrderResendDialog stopOrderResendDialog = (StopOrderResendDialog) other;
        if (!Intrinsics.areEqual(this.title, stopOrderResendDialog.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.description, stopOrderResendDialog.description)) {
            int i2 = FlutterError + 97;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.checkBoxDescription, stopOrderResendDialog.checkBoxDescription)) {
            int i4 = FlutterError + 75;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.buttonText, stopOrderResendDialog.buttonText)) {
            return true;
        }
        int i6 = ColorUtilsCompanion + 61;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final StopOrderResendDialog copy(String title, String description, String checkBoxDescription, String buttonText) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(checkBoxDescription, "");
        Intrinsics.checkNotNullParameter(buttonText, "");
        StopOrderResendDialog stopOrderResendDialog = new StopOrderResendDialog(title, description, checkBoxDescription, buttonText);
        int i2 = ColorUtilsCompanion + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return stopOrderResendDialog;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.buttonText;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.checkBoxDescription;
        int i4 = i3 + 3;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 117;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 19;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 111;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 94 / 0;
        }
        return str;
    }

    public static /* synthetic */ StopOrderResendDialog copy$default(StopOrderResendDialog stopOrderResendDialog, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 29;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0 && (i & 1) != 0) {
            str = stopOrderResendDialog.title;
        }
        if ((i & 2) != 0) {
            str2 = stopOrderResendDialog.description;
            int i5 = i3 + 69;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 4) != 0) {
            str3 = stopOrderResendDialog.checkBoxDescription;
        }
        if ((i & 8) != 0) {
            int i7 = i3 + 11;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                String str5 = stopOrderResendDialog.buttonText;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str4 = stopOrderResendDialog.buttonText;
        }
        return stopOrderResendDialog.copy(str, str2, str3, str4);
    }
}
