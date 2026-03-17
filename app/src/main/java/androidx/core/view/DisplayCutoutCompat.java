package androidx.core.view;

import android.os.Build;
import android.view.DisplayCutout;
import androidx.core.graphics.Insets;
import androidx.core.util.ObjectsCompat;

/* JADX INFO: loaded from: classes2.dex */
public final class DisplayCutoutCompat {
    private final DisplayCutout IsEnabledMessage;

    private DisplayCutoutCompat(DisplayCutout displayCutout) {
        this.IsEnabledMessage = displayCutout;
    }

    public final int ColorUtilsCompanion() {
        if (Build.VERSION.SDK_INT >= 28) {
            return Api28Impl.kf_(this.IsEnabledMessage);
        }
        return 0;
    }

    public final int IsEnabledMessage() {
        if (Build.VERSION.SDK_INT >= 28) {
            return Api28Impl.kc_(this.IsEnabledMessage);
        }
        return 0;
    }

    public final int FlutterError() {
        if (Build.VERSION.SDK_INT >= 28) {
            return Api28Impl.kd_(this.IsEnabledMessage);
        }
        return 0;
    }

    public final int ColorUtils() {
        if (Build.VERSION.SDK_INT >= 28) {
            return Api28Impl.ke_(this.IsEnabledMessage);
        }
        return 0;
    }

    public final Insets IsEnabledMessageCompanion() {
        if (Build.VERSION.SDK_INT >= 30) {
            return Insets.is_(Api30Impl.kg_(this.IsEnabledMessage));
        }
        return Insets.ColorUtilsCompanion;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return ObjectsCompat.IsEnabledMessageCompanion(this.IsEnabledMessage, ((DisplayCutoutCompat) obj).IsEnabledMessage);
    }

    public final int hashCode() {
        DisplayCutout displayCutout = this.IsEnabledMessage;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DisplayCutoutCompat{");
        sb.append(this.IsEnabledMessage);
        sb.append("}");
        return sb.toString();
    }

    static DisplayCutoutCompat kb_(DisplayCutout displayCutout) {
        if (displayCutout == null) {
            return null;
        }
        return new DisplayCutoutCompat(displayCutout);
    }

    static class Api28Impl {
        private Api28Impl() {
        }

        static int kf_(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetTop();
        }

        static int kc_(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetBottom();
        }

        static int kd_(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetLeft();
        }

        static int ke_(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetRight();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api30Impl {
        private Api30Impl() {
        }

        static android.graphics.Insets kg_(DisplayCutout displayCutout) {
            return displayCutout.getWaterfallInsets();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api29Impl {
        private Api29Impl() {
        }
    }
}
