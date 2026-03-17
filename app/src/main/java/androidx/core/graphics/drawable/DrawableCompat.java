package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class DrawableCompat {
    public static Drawable WakelockPlusApi(Drawable drawable) {
        return drawable;
    }

    @Deprecated
    public static void ToggleMessage(Drawable drawable) {
        drawable.jumpToCurrentState();
    }

    public static void FlutterError(Drawable drawable, boolean z) {
        drawable.setAutoMirrored(z);
    }

    public static boolean WakelockPlusApiCompanion(Drawable drawable) {
        return drawable.isAutoMirrored();
    }

    public static void IsEnabledMessage(Drawable drawable, float f, float f2) {
        Api21Impl.ColorUtils(drawable, f, f2);
    }

    public static void ColorUtils(Drawable drawable, int i, int i2, int i3, int i4) {
        Api21Impl.IsEnabledMessage(drawable, i, i2, i3, i4);
    }

    public static void ColorUtils(Drawable drawable, int i) {
        Api21Impl.IsEnabledMessageCompanion(drawable, i);
    }

    public static void ColorUtils(Drawable drawable, ColorStateList colorStateList) {
        Api21Impl.ColorUtils(drawable, colorStateList);
    }

    public static void FlutterError(Drawable drawable, PorterDuff.Mode mode) {
        Api21Impl.ColorUtilsCompanion(drawable, mode);
    }

    public static int ColorUtils(Drawable drawable) {
        return drawable.getAlpha();
    }

    public static void ColorUtilsCompanion(Drawable drawable, Resources.Theme theme) {
        Api21Impl.ColorUtils(drawable, theme);
    }

    public static boolean IsEnabledMessageCompanion(Drawable drawable) {
        return Api21Impl.ColorUtilsCompanion(drawable);
    }

    public static ColorFilter ColorUtilsCompanion(Drawable drawable) {
        return Api21Impl.IsEnabledMessage(drawable);
    }

    public static void FlutterError(Drawable drawable) {
        drawable.clearColorFilter();
    }

    public static void ColorUtils(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Api21Impl.IsEnabledMessageCompanion(drawable, resources, xmlPullParser, attributeSet, theme);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T extends Drawable> T ToggleMessageCompanion(Drawable drawable) {
        return drawable instanceof WrappedDrawable ? (T) ((WrappedDrawable) drawable).IsEnabledMessage() : drawable;
    }

    public static boolean IsEnabledMessageCompanion(Drawable drawable, int i) {
        return Api23Impl.ColorUtilsCompanion(drawable, i);
    }

    public static int IsEnabledMessage(Drawable drawable) {
        return Api23Impl.ColorUtilsCompanion(drawable);
    }

    private DrawableCompat() {
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Api21Impl {
        private Api21Impl() {
        }

        static void ColorUtils(Drawable drawable, float f, float f2) {
            drawable.setHotspot(f, f2);
        }

        static void IsEnabledMessageCompanion(Drawable drawable, int i) {
            drawable.setTint(i);
        }

        static void ColorUtils(Drawable drawable, ColorStateList colorStateList) {
            drawable.setTintList(colorStateList);
        }

        static void ColorUtilsCompanion(Drawable drawable, PorterDuff.Mode mode) {
            drawable.setTintMode(mode);
        }

        static void ColorUtils(Drawable drawable, Resources.Theme theme) {
            drawable.applyTheme(theme);
        }

        static boolean ColorUtilsCompanion(Drawable drawable) {
            return drawable.canApplyTheme();
        }

        static ColorFilter IsEnabledMessage(Drawable drawable) {
            return drawable.getColorFilter();
        }

        static void IsEnabledMessageCompanion(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
        }

        static void IsEnabledMessage(Drawable drawable, int i, int i2, int i3, int i4) {
            drawable.setHotspotBounds(i, i2, i3, i4);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Api23Impl {
        private Api23Impl() {
        }

        static boolean ColorUtilsCompanion(Drawable drawable, int i) {
            return drawable.setLayoutDirection(i);
        }

        static int ColorUtilsCompanion(Drawable drawable) {
            return drawable.getLayoutDirection();
        }
    }
}
