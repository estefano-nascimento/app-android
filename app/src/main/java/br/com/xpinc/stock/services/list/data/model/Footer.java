package br.com.xpinc.stock.services.list.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/services/list/data/model/Footer;", "", "Lbr/com/xpinc/stock/services/list/data/model/Button;", "button", "Lbr/com/xpinc/stock/services/list/data/model/CheckBox;", "checkBox", "<init>", "(Lbr/com/xpinc/stock/services/list/data/model/Button;Lbr/com/xpinc/stock/services/list/data/model/CheckBox;)V", "component1", "()Lbr/com/xpinc/stock/services/list/data/model/Button;", "component2", "()Lbr/com/xpinc/stock/services/list/data/model/CheckBox;", "copy", "(Lbr/com/xpinc/stock/services/list/data/model/Button;Lbr/com/xpinc/stock/services/list/data/model/CheckBox;)Lbr/com/xpinc/stock/services/list/data/model/Footer;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/stock/services/list/data/model/Button;", "getButton", "Lbr/com/xpinc/stock/services/list/data/model/CheckBox;", "getCheckBox"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Footer {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Button button;
    private final CheckBox checkBox;

    public Footer(Button button, CheckBox checkBox) {
        this.button = button;
        this.checkBox = checkBox;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Footer(Button button, CheckBox checkBox, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError + 7;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 11 / 0;
            }
            button = null;
        }
        if ((i & 2) != 0) {
            int i4 = FlutterError + 59;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 49 / 0;
            }
            int i6 = 2 % 2;
            checkBox = null;
        }
        this(button, checkBox);
    }

    public final String toString() {
        int i = 2 % 2;
        Button button = this.button;
        CheckBox checkBox = this.checkBox;
        StringBuilder sb = new StringBuilder("Footer(button=");
        sb.append(button);
        sb.append(", checkBox=");
        sb.append(checkBox);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        Button button;
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        int i3 = i2 % 128;
        FlutterError = i3;
        int iHashCode2 = 0;
        if (i2 % 2 == 0) {
            button = this.button;
            iHashCode = 1;
            if (button != null) {
                iHashCode2 = 1;
                iHashCode = iHashCode2;
                iHashCode2 = button.hashCode();
            }
            int i4 = i3 + 27;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            button = this.button;
            if (button == null) {
                iHashCode = 0;
                int i42 = i3 + 27;
                IsEnabledMessageCompanion = i42 % 128;
                int i52 = i42 % 2;
            }
            iHashCode = iHashCode2;
            iHashCode2 = button.hashCode();
        }
        CheckBox checkBox = this.checkBox;
        if (checkBox != null) {
            iHashCode = checkBox.hashCode();
        }
        return (iHashCode2 * 31) + iHashCode;
    }

    public final CheckBox getCheckBox() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.checkBox;
        }
        throw null;
    }

    public final Button getButton() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Button button = this.button;
        if (i3 == 0) {
            int i4 = 5 / 0;
        }
        return button;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 115;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof Footer)) {
            return false;
        }
        Footer footer = (Footer) other;
        if (!Intrinsics.areEqual(this.button, footer.button)) {
            int i4 = IsEnabledMessageCompanion + 3;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return false;
            }
            throw null;
        }
        if (Intrinsics.areEqual(this.checkBox, footer.checkBox)) {
            return true;
        }
        int i5 = IsEnabledMessageCompanion + 89;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final Footer copy(Button button, CheckBox checkBox) {
        int i = 2 % 2;
        Footer footer = new Footer(button, checkBox);
        int i2 = IsEnabledMessageCompanion + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return footer;
    }

    public final CheckBox component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 59;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        CheckBox checkBox = this.checkBox;
        int i4 = i2 + 73;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return checkBox;
        }
        throw null;
    }

    public final Button component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Button button = this.button;
        int i4 = i3 + 49;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return button;
    }

    public static /* synthetic */ Footer copy$default(Footer footer, Button button, CheckBox checkBox, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 45;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            button = footer.button;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessageCompanion + 87;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            checkBox = footer.checkBox;
        }
        return footer.copy(button, checkBox);
    }

    public Footer() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
