package br.com.xpinc.stock.services.cancellation.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationFooter;", "", "", "button", "Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationCheckbox;", "checkbox", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationCheckbox;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationCheckbox;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationCheckbox;)Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationFooter;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getButton", "Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationCheckbox;", "getCheckbox"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CancellationFooter {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final String button;
    private final CancellationCheckbox checkbox;

    public CancellationFooter(String str, CancellationCheckbox cancellationCheckbox) {
        Intrinsics.checkNotNullParameter(str, "");
        this.button = str;
        this.checkbox = cancellationCheckbox;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CancellationFooter(String str, CancellationCheckbox cancellationCheckbox, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtilsCompanion + 113;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 7;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            cancellationCheckbox = null;
        }
        this(str, cancellationCheckbox);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.button;
        CancellationCheckbox cancellationCheckbox = this.checkbox;
        StringBuilder sb = new StringBuilder("CancellationFooter(button=");
        sb.append(str);
        sb.append(", checkbox=");
        sb.append(cancellationCheckbox);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 59;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = FlutterError + 25;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int iHashCode = this.button.hashCode();
        CancellationCheckbox cancellationCheckbox = this.checkbox;
        if (cancellationCheckbox == null) {
            i = 0;
        } else {
            int iHashCode2 = cancellationCheckbox.hashCode();
            int i5 = FlutterError + 115;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            i = iHashCode2;
        }
        return (iHashCode * 31) + i;
    }

    public final CancellationCheckbox getCheckbox() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 103;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        CancellationCheckbox cancellationCheckbox = this.checkbox;
        int i5 = i2 + 17;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 51 / 0;
        }
        return cancellationCheckbox;
    }

    public final String getButton() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.button;
        int i4 = i3 + 5;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof CancellationFooter)) {
            return false;
        }
        CancellationFooter cancellationFooter = (CancellationFooter) other;
        if (!Intrinsics.areEqual(this.button, cancellationFooter.button)) {
            int i3 = ColorUtilsCompanion + 71;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.checkbox, cancellationFooter.checkbox)) {
            return false;
        }
        int i5 = FlutterError + 107;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return true;
        }
        obj.hashCode();
        throw null;
    }

    public final CancellationFooter copy(String button, CancellationCheckbox checkbox) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(button, "");
        CancellationFooter cancellationFooter = new CancellationFooter(button, checkbox);
        int i2 = FlutterError + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 14 / 0;
        }
        return cancellationFooter;
    }

    public final CancellationCheckbox component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        CancellationCheckbox cancellationCheckbox = this.checkbox;
        int i4 = i3 + 97;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 30 / 0;
        }
        return cancellationCheckbox;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 15;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.button;
        int i5 = i2 + 13;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 68 / 0;
        }
        return str;
    }

    public static /* synthetic */ CancellationFooter copy$default(CancellationFooter cancellationFooter, String str, CancellationCheckbox cancellationCheckbox, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 61;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 55;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = cancellationFooter.button;
            if (i7 != 0) {
                int i8 = 20 / 0;
            }
        }
        if ((i & 2) != 0) {
            int i9 = ColorUtilsCompanion + 73;
            int i10 = i9 % 128;
            FlutterError = i10;
            int i11 = i9 % 2;
            cancellationCheckbox = cancellationFooter.checkbox;
            int i12 = i10 + 31;
            ColorUtilsCompanion = i12 % 128;
            int i13 = i12 % 2;
        }
        CancellationFooter cancellationFooterCopy = cancellationFooter.copy(str, cancellationCheckbox);
        int i14 = ColorUtilsCompanion + 27;
        FlutterError = i14 % 128;
        if (i14 % 2 == 0) {
            int i15 = 42 / 0;
        }
        return cancellationFooterCopy;
    }
}
