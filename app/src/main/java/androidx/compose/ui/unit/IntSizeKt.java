package androidx.compose.ui.unit;

import androidx.compose.ui.geometry.SizeKt;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001d\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0014\u0010\u0007\u001a\u00020\u0006*\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u0015\u0010\u0004\u001a\u00020\t*\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\n\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"", "p0", "p1", "Landroidx/compose/ui/unit/IntSize;", "FlutterError", "(II)J", "Landroidx/compose/ui/geometry/Size;", "IsEnabledMessageCompanion", "(J)J", "Landroidx/compose/ui/unit/IntOffset;", "IsEnabledMessage"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class IntSizeKt {
    public static final long FlutterError(int i, int i2) {
        return IntSize.FlutterError((((long) i2) & KeyboardMap.kValueMask) | (((long) i) << 32));
    }

    public static final long IsEnabledMessage(long j) {
        return IntOffsetKt.ColorUtilsCompanion(IntSize.ColorUtilsCompanion(j) / 2, IntSize.IsEnabledMessageCompanion(j) / 2);
    }

    public static final long IsEnabledMessageCompanion(long j) {
        return SizeKt.ColorUtils(IntSize.ColorUtilsCompanion(j), IntSize.IsEnabledMessageCompanion(j));
    }
}
