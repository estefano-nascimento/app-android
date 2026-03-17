package androidx.compose.ui.unit;

import androidx.compose.ui.util.MathHelpersKt;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a \u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0005\u001a(\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/unit/Dp;", "p0", "p1", "Landroidx/compose/ui/unit/DpOffset;", "IsEnabledMessageCompanion", "(FF)J", "Landroidx/compose/ui/unit/DpSize;", "ColorUtils", "", "p2", "(FFF)F"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DpKt {
    public static final float IsEnabledMessageCompanion(float f, float f2, float f3) {
        return Dp.FlutterError(MathHelpersKt.FlutterError(f, f2, f3));
    }

    public static final long IsEnabledMessageCompanion(float f, float f2) {
        return DpOffset.IsEnabledMessage((((long) Float.floatToRawIntBits(f2)) & KeyboardMap.kValueMask) | (((long) Float.floatToRawIntBits(f)) << 32));
    }

    public static final long ColorUtils(float f, float f2) {
        return DpSize.ColorUtilsCompanion((((long) Float.floatToRawIntBits(f2)) & KeyboardMap.kValueMask) | (((long) Float.floatToRawIntBits(f)) << 32));
    }
}
