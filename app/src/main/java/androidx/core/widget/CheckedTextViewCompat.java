package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CheckedTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class CheckedTextViewCompat {
    private CheckedTextViewCompat() {
    }

    public static void ColorUtilsCompanion(CheckedTextView checkedTextView, ColorStateList colorStateList) {
        Api21Impl.ColorUtilsCompanion(checkedTextView, colorStateList);
    }

    public static void ColorUtils(CheckedTextView checkedTextView, PorterDuff.Mode mode) {
        Api21Impl.FlutterError(checkedTextView, mode);
    }

    public static Drawable FlutterError(CheckedTextView checkedTextView) {
        return checkedTextView.getCheckMarkDrawable();
    }

    static class Api21Impl {
        private Api21Impl() {
        }

        static void ColorUtilsCompanion(CheckedTextView checkedTextView, ColorStateList colorStateList) {
            checkedTextView.setCheckMarkTintList(colorStateList);
        }

        static void FlutterError(CheckedTextView checkedTextView, PorterDuff.Mode mode) {
            checkedTextView.setCheckMarkTintMode(mode);
        }
    }
}
