package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes2.dex */
public class ImageViewCompat {
    public static ColorStateList ColorUtilsCompanion(ImageView imageView) {
        return Api21Impl.ColorUtilsCompanion(imageView);
    }

    public static void IsEnabledMessage(ImageView imageView, ColorStateList colorStateList) {
        Api21Impl.ColorUtilsCompanion(imageView, colorStateList);
    }

    public static PorterDuff.Mode IsEnabledMessage(ImageView imageView) {
        return Api21Impl.IsEnabledMessage(imageView);
    }

    public static void ColorUtilsCompanion(ImageView imageView, PorterDuff.Mode mode) {
        Api21Impl.ColorUtilsCompanion(imageView, mode);
    }

    private ImageViewCompat() {
    }

    static class Api21Impl {
        private Api21Impl() {
        }

        static ColorStateList ColorUtilsCompanion(ImageView imageView) {
            return imageView.getImageTintList();
        }

        static void ColorUtilsCompanion(ImageView imageView, ColorStateList colorStateList) {
            imageView.setImageTintList(colorStateList);
        }

        static PorterDuff.Mode IsEnabledMessage(ImageView imageView) {
            return imageView.getImageTintMode();
        }

        static void ColorUtilsCompanion(ImageView imageView, PorterDuff.Mode mode) {
            imageView.setImageTintMode(mode);
        }
    }
}
