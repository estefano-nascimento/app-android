package androidx.compose.ui.unit;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0007\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0003H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\t\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0003H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\t\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"", "p0", "p1", "Landroidx/compose/ui/unit/IntOffset;", "ColorUtilsCompanion", "(II)J", "Landroidx/compose/ui/geometry/Offset;", "FlutterError", "(JJ)J", "IsEnabledMessage"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class IntOffsetKt {
    public static final long ColorUtilsCompanion(int i, int i2) {
        return IntOffset.FlutterError((((long) i2) & KeyboardMap.kValueMask) | (((long) i) << 32));
    }

    public static final long IsEnabledMessage(long j, long j2) {
        return OffsetKt.ColorUtils(Offset.ToggleMessage(j) + IntOffset.ColorUtilsCompanion(j2), Offset.Messages_gKt(j) + IntOffset.ToggleMessageCompanion(j2));
    }

    public static final long FlutterError(long j, long j2) {
        return OffsetKt.ColorUtils(Offset.ToggleMessage(j) - IntOffset.ColorUtilsCompanion(j2), Offset.Messages_gKt(j) - IntOffset.ToggleMessageCompanion(j2));
    }
}
