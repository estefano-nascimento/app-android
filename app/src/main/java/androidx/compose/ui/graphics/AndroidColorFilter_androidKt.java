package androidx.compose.ui.graphics;

import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u001b\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a&\u0010\t\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u000b¢\u0006\u0004\b\u0004\u0010\f*\f\b\u0000\u0010\u0004\"\u00020\u00002\u00020\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroid/graphics/ColorFilter;", "Landroidx/compose/ui/graphics/ColorUtils;", "p0", "Landroidx/compose/ui/graphics/ColorMatrix;", "ColorUtils", "(Landroid/graphics/ColorFilter;)[F", "Landroidx/compose/ui/graphics/Color;", "Landroidx/compose/ui/graphics/BlendMode;", "p1", "ColorUtilsCompanion", "(JI)Landroid/graphics/ColorFilter;", "Landroidx/compose/ui/graphics/ColorFilter;", "(Landroidx/compose/ui/graphics/ColorFilter;)Landroid/graphics/ColorFilter;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidColorFilter_androidKt {
    public static final android.graphics.ColorFilter ColorUtils(ColorFilter colorFilter) {
        return colorFilter.getColorUtilsCompanion();
    }

    public static final android.graphics.ColorFilter ColorUtilsCompanion(long j, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            BlendModeColorFilterHelper blendModeColorFilterHelper = BlendModeColorFilterHelper.INSTANCE;
            return BlendModeColorFilterHelper.eN_(j, i);
        }
        return new PorterDuffColorFilter(ColorKt.FlutterError(j), AndroidBlendMode_androidKt.ColorUtilsCompanion(i));
    }

    public static final float[] ColorUtils(android.graphics.ColorFilter colorFilter) {
        if ((colorFilter instanceof android.graphics.ColorMatrixColorFilter) && 26 <= Build.VERSION.SDK_INT) {
            ColorMatrixFilterHelper colorMatrixFilterHelper = ColorMatrixFilterHelper.INSTANCE;
            return ColorMatrixFilterHelper.IsEnabledMessageCompanion((android.graphics.ColorMatrixColorFilter) colorFilter);
        }
        throw new IllegalArgumentException("Unable to obtain ColorMatrix from Android ColorMatrixColorFilter. This method was invoked on an unsupported Android version");
    }
}
