package androidx.compose.ui.geometry;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.util.MathHelpersKt;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a(\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u0015\u0010\u0007\u001a\u00020\t*\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\u0004\u0010\n\"\u0015\u0010\u000b\u001a\u00020\t*\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\n\"\u0015\u0010\f\u001a\u00020\t*\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"", "p0", "p1", "Landroidx/compose/ui/geometry/Offset;", "ColorUtils", "(FF)J", "p2", "ColorUtilsCompanion", "(JJF)J", "", "(J)Z", "IsEnabledMessage", "FlutterError"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class OffsetKt {
    public static final long ColorUtilsCompanion(long j, long j2, float f) {
        float fFlutterError = MathHelpersKt.FlutterError(Offset.ToggleMessage(j), Offset.ToggleMessage(j2), f);
        float fFlutterError2 = MathHelpersKt.FlutterError(Offset.Messages_gKt(j), Offset.Messages_gKt(j2), f);
        return Offset.ColorUtils((Float.floatToRawIntBits(fFlutterError) << 32) | (((long) Float.floatToRawIntBits(fFlutterError2)) & KeyboardMap.kValueMask));
    }

    public static final boolean ColorUtils(long j) {
        float fToggleMessage = Offset.ToggleMessage(j);
        if (!Float.isInfinite(fToggleMessage) && !Float.isNaN(fToggleMessage)) {
            float fMessages_gKt = Offset.Messages_gKt(j);
            if (!Float.isInfinite(fMessages_gKt) && !Float.isNaN(fMessages_gKt)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean IsEnabledMessage(long j) {
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        return j != Offset.Companion.ColorUtilsCompanion();
    }

    public static final boolean ColorUtilsCompanion(long j) {
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        return j == Offset.Companion.ColorUtilsCompanion();
    }

    public static final long ColorUtils(float f, float f2) {
        return Offset.ColorUtils((((long) Float.floatToRawIntBits(f2)) & KeyboardMap.kValueMask) | (((long) Float.floatToRawIntBits(f)) << 32));
    }
}
