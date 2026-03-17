package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CompoundButton;

/* JADX INFO: loaded from: classes2.dex */
public final class CompoundButtonCompat {
    private CompoundButtonCompat() {
    }

    public static void ColorUtils(CompoundButton compoundButton, ColorStateList colorStateList) {
        Api21Impl.ColorUtilsCompanion(compoundButton, colorStateList);
    }

    public static ColorStateList IsEnabledMessage(CompoundButton compoundButton) {
        return Api21Impl.ColorUtils(compoundButton);
    }

    public static void FlutterError(CompoundButton compoundButton, PorterDuff.Mode mode) {
        Api21Impl.IsEnabledMessage(compoundButton, mode);
    }

    public static Drawable FlutterError(CompoundButton compoundButton) {
        return Api23Impl.IsEnabledMessageCompanion(compoundButton);
    }

    static class Api21Impl {
        private Api21Impl() {
        }

        static void ColorUtilsCompanion(CompoundButton compoundButton, ColorStateList colorStateList) {
            compoundButton.setButtonTintList(colorStateList);
        }

        static ColorStateList ColorUtils(CompoundButton compoundButton) {
            return compoundButton.getButtonTintList();
        }

        static void IsEnabledMessage(CompoundButton compoundButton, PorterDuff.Mode mode) {
            compoundButton.setButtonTintMode(mode);
        }
    }

    static class Api23Impl {
        private Api23Impl() {
        }

        static Drawable IsEnabledMessageCompanion(CompoundButton compoundButton) {
            return compoundButton.getButtonDrawable();
        }
    }
}
