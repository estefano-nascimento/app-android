package androidx.core.graphics;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes2.dex */
public final class Insets {
    public static final Insets ColorUtilsCompanion = new Insets(0, 0, 0, 0);
    public final int ColorUtils;
    public final int FlutterError;
    public final int IsEnabledMessage;
    public final int IsEnabledMessageCompanion;

    private Insets(int i, int i2, int i3, int i4) {
        this.IsEnabledMessageCompanion = i;
        this.IsEnabledMessage = i2;
        this.FlutterError = i3;
        this.ColorUtils = i4;
    }

    public static Insets ColorUtils(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? ColorUtilsCompanion : new Insets(i, i2, i3, i4);
    }

    public static Insets FlutterError(Rect rect) {
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? ColorUtilsCompanion : new Insets(i, i2, i3, i4);
    }

    public static Insets IsEnabledMessageCompanion(Insets insets, Insets insets2) {
        int iMax = Math.max(insets.IsEnabledMessageCompanion, insets2.IsEnabledMessageCompanion);
        int iMax2 = Math.max(insets.IsEnabledMessage, insets2.IsEnabledMessage);
        int iMax3 = Math.max(insets.FlutterError, insets2.FlutterError);
        int iMax4 = Math.max(insets.ColorUtils, insets2.ColorUtils);
        if (iMax == 0 && iMax2 == 0 && iMax3 == 0 && iMax4 == 0) {
            return ColorUtilsCompanion;
        }
        return new Insets(iMax, iMax2, iMax3, iMax4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Insets insets = (Insets) obj;
        return this.ColorUtils == insets.ColorUtils && this.IsEnabledMessageCompanion == insets.IsEnabledMessageCompanion && this.FlutterError == insets.FlutterError && this.IsEnabledMessage == insets.IsEnabledMessage;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", top=");
        sb.append(this.IsEnabledMessage);
        sb.append(", right=");
        sb.append(this.FlutterError);
        sb.append(", bottom=");
        sb.append(this.ColorUtils);
        sb.append('}');
        return sb.toString();
    }

    public static Insets is_(android.graphics.Insets insets) {
        int i = insets.left;
        int i2 = insets.top;
        int i3 = insets.right;
        int i4 = insets.bottom;
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? ColorUtilsCompanion : new Insets(i, i2, i3, i4);
    }

    public static class Api29Impl {
        private Api29Impl() {
        }

        public static android.graphics.Insets it_(int i, int i2, int i3, int i4) {
            return android.graphics.Insets.of(i, i2, i3, i4);
        }
    }

    public final int hashCode() {
        return (((((this.IsEnabledMessageCompanion * 31) + this.IsEnabledMessage) * 31) + this.FlutterError) * 31) + this.ColorUtils;
    }
}
