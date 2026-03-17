package androidx.compose.ui.geometry;

import androidx.compose.ui.geometry.Offset;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0014\u0010\u0007\u001a\u00020\u0006*\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u0015\u0010\n\u001a\u00020\t*\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"", "p0", "p1", "Landroidx/compose/ui/geometry/Size;", "ColorUtils", "(FF)J", "Landroidx/compose/ui/geometry/Rect;", "FlutterError", "(J)Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/geometry/Offset;", "IsEnabledMessageCompanion", "(J)J"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SizeKt {
    public static final Rect FlutterError(long j) {
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        return RectKt.ColorUtilsCompanion(Offset.Companion.IsEnabledMessageCompanion(), j);
    }

    public static final long IsEnabledMessageCompanion(long j) {
        return OffsetKt.ColorUtils(Size.IsEnabledMessage(j) / 2.0f, Size.FlutterError(j) / 2.0f);
    }

    public static final long ColorUtils(float f, float f2) {
        return Size.IsEnabledMessageCompanion((((long) Float.floatToRawIntBits(f2)) & KeyboardMap.kValueMask) | (((long) Float.floatToRawIntBits(f)) << 32));
    }
}
