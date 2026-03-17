package androidx.appcompat.widget;

import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class TooltipCompat {
    public static void FlutterError(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            Api26Impl.ColorUtilsCompanion(view, charSequence);
        } else {
            TooltipCompatHandler.FlutterError(view, charSequence);
        }
    }

    private TooltipCompat() {
    }

    static class Api26Impl {
        private Api26Impl() {
        }

        static void ColorUtilsCompanion(View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }
}
