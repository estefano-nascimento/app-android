package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.DisplayMetrics;
import androidx.compose.ui.graphics.ImageBitmapConfig;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a:\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\r\u001a\u00020\f*\u00020\t¢\u0006\u0004\b\r\u0010\u000e\u001a\u0011\u0010\u000f\u001a\u00020\t*\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0016\u0010\u0012\u001a\u00020\u0011*\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0012\u001a\u00020\u0003*\u00020\u0011H\u0000¢\u0006\u0004\b\u0012\u0010\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"", "p0", "p1", "Landroidx/compose/ui/graphics/ImageBitmapConfig;", "p2", "", "p3", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "p4", "Landroidx/compose/ui/graphics/ImageBitmap;", "ColorUtils", "(IIIZLandroidx/compose/ui/graphics/colorspace/ColorSpace;)Landroidx/compose/ui/graphics/ImageBitmap;", "Landroid/graphics/Bitmap;", "FlutterError", "(Landroidx/compose/ui/graphics/ImageBitmap;)Landroid/graphics/Bitmap;", "IsEnabledMessageCompanion", "(Landroid/graphics/Bitmap;)Landroidx/compose/ui/graphics/ImageBitmap;", "Landroid/graphics/Bitmap$Config;", "ColorUtilsCompanion", "(I)Landroid/graphics/Bitmap$Config;", "(Landroid/graphics/Bitmap$Config;)I"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidImageBitmap_androidKt {
    public static final ImageBitmap IsEnabledMessageCompanion(Bitmap bitmap) {
        return new AndroidImageBitmap(bitmap);
    }

    public static final ImageBitmap ColorUtils(int i, int i2, int i3, boolean z, ColorSpace colorSpace) {
        Bitmap bitmapCreateBitmap;
        Bitmap.Config configColorUtilsCompanion = ColorUtilsCompanion(i3);
        if (Build.VERSION.SDK_INT >= 26) {
            bitmapCreateBitmap = Api26Bitmap.IsEnabledMessageCompanion(i, i2, i3, true, colorSpace);
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap((DisplayMetrics) null, i, i2, configColorUtilsCompanion);
            bitmapCreateBitmap.setHasAlpha(true);
        }
        return new AndroidImageBitmap(bitmapCreateBitmap);
    }

    public static final Bitmap FlutterError(ImageBitmap imageBitmap) {
        if (imageBitmap instanceof AndroidImageBitmap) {
            return ((AndroidImageBitmap) imageBitmap).getIsEnabledMessageCompanion();
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    public static final Bitmap.Config ColorUtilsCompanion(int i) {
        ImageBitmapConfig.Companion companion = ImageBitmapConfig.INSTANCE;
        if (!ImageBitmapConfig.FlutterError(i, ImageBitmapConfig.Companion.FlutterError())) {
            ImageBitmapConfig.Companion companion2 = ImageBitmapConfig.INSTANCE;
            if (ImageBitmapConfig.FlutterError(i, ImageBitmapConfig.Companion.IsEnabledMessageCompanion())) {
                return Bitmap.Config.ALPHA_8;
            }
            ImageBitmapConfig.Companion companion3 = ImageBitmapConfig.INSTANCE;
            if (ImageBitmapConfig.FlutterError(i, ImageBitmapConfig.Companion.IsEnabledMessage())) {
                return Bitmap.Config.RGB_565;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                ImageBitmapConfig.Companion companion4 = ImageBitmapConfig.INSTANCE;
                if (ImageBitmapConfig.FlutterError(i, ImageBitmapConfig.Companion.ColorUtilsCompanion())) {
                    return Bitmap.Config.RGBA_F16;
                }
            }
            if (Build.VERSION.SDK_INT >= 26) {
                ImageBitmapConfig.Companion companion5 = ImageBitmapConfig.INSTANCE;
                if (ImageBitmapConfig.FlutterError(i, ImageBitmapConfig.Companion.ColorUtils())) {
                    return Bitmap.Config.HARDWARE;
                }
            }
        }
        return Bitmap.Config.ARGB_8888;
    }

    public static final int ColorUtilsCompanion(Bitmap.Config config) {
        if (config == Bitmap.Config.ALPHA_8) {
            ImageBitmapConfig.Companion companion = ImageBitmapConfig.INSTANCE;
            return ImageBitmapConfig.Companion.IsEnabledMessageCompanion();
        }
        if (config == Bitmap.Config.RGB_565) {
            ImageBitmapConfig.Companion companion2 = ImageBitmapConfig.INSTANCE;
            return ImageBitmapConfig.Companion.IsEnabledMessage();
        }
        if (config == Bitmap.Config.ARGB_4444) {
            ImageBitmapConfig.Companion companion3 = ImageBitmapConfig.INSTANCE;
            return ImageBitmapConfig.Companion.FlutterError();
        }
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.RGBA_F16) {
            ImageBitmapConfig.Companion companion4 = ImageBitmapConfig.INSTANCE;
            return ImageBitmapConfig.Companion.ColorUtilsCompanion();
        }
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            ImageBitmapConfig.Companion companion5 = ImageBitmapConfig.INSTANCE;
            return ImageBitmapConfig.Companion.ColorUtils();
        }
        ImageBitmapConfig.Companion companion6 = ImageBitmapConfig.INSTANCE;
        return ImageBitmapConfig.Companion.FlutterError();
    }
}
