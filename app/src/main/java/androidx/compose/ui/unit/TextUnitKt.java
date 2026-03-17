package androidx.compose.ui.unit;

import androidx.compose.ui.util.MathHelpersKt;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u001a \u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001a\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a(\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\u000e\"\u0015\u0010\u0005\u001a\u00020\u000f*\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u0015\u0010\b\u001a\u00020\u0004*\u00020\u00128G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0013\"\u0015\u0010\u000b\u001a\u00020\u0004*\u00020\u00008G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0014\"\u0015\u0010\u0010\u001a\u00020\u0004*\u00020\u00158G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"", "p0", "Landroidx/compose/ui/unit/TextUnitType;", "p1", "Landroidx/compose/ui/unit/TextUnit;", "IsEnabledMessage", "(FJ)J", "", "FlutterError", "(J)V", "p2", "ColorUtilsCompanion", "(JJF)J", "", "(JF)J", "", "ColorUtils", "(J)Z", "", "(D)J", "(F)J", "", "(I)J"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextUnitKt {
    public static final boolean ColorUtils(long j) {
        return TextUnit.FlutterError(j) == 0;
    }

    public static final long FlutterError(long j, float f) {
        return TextUnit.ColorUtils(j | (((long) Float.floatToIntBits(f)) & KeyboardMap.kValueMask));
    }

    public static final long IsEnabledMessage(float f, long j) {
        return TextUnit.ColorUtils(j | (((long) Float.floatToIntBits(f)) & KeyboardMap.kValueMask));
    }

    public static final void FlutterError(long j) {
        if (!(!(TextUnit.FlutterError(j) == 0))) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.".toString());
        }
    }

    public static final long ColorUtils(double d) {
        return TextUnit.ColorUtils((((long) Float.floatToIntBits((float) d)) & KeyboardMap.kValueMask) | 4294967296L);
    }

    public static final long ColorUtilsCompanion(float f) {
        return TextUnit.ColorUtils((((long) Float.floatToIntBits(f)) & KeyboardMap.kValueMask) | 4294967296L);
    }

    public static final long ColorUtilsCompanion(int i) {
        return TextUnit.ColorUtils((((long) Float.floatToIntBits(i)) & KeyboardMap.kValueMask) | 4294967296L);
    }

    public static final long ColorUtilsCompanion(long j, long j2, float f) {
        if (TextUnit.FlutterError(j) == 0 || TextUnit.FlutterError(j2) == 0) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.".toString());
        }
        if (TextUnitType.IsEnabledMessage(TextUnit.ColorUtilsCompanion(j), TextUnit.ColorUtilsCompanion(j2))) {
            return TextUnit.ColorUtils((((long) Float.floatToIntBits(MathHelpersKt.FlutterError(TextUnit.IsEnabledMessage(j), TextUnit.IsEnabledMessage(j2), f))) & KeyboardMap.kValueMask) | TextUnit.FlutterError(j));
        }
        StringBuilder sb = new StringBuilder("Cannot perform operation for ");
        sb.append((Object) TextUnitType.ColorUtils(TextUnit.ColorUtilsCompanion(j)));
        sb.append(" and ");
        sb.append((Object) TextUnitType.ColorUtils(TextUnit.ColorUtilsCompanion(j2)));
        throw new IllegalArgumentException(sb.toString().toString());
    }
}
