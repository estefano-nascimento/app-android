package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/gestures/AndroidConfig;", "Landroidx/compose/foundation/gestures/ScrollConfig;", "<init>", "()V", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/input/pointer/PointerEvent;", "p0", "Landroidx/compose/ui/unit/IntSize;", "p1", "Landroidx/compose/ui/geometry/Offset;", "ColorUtilsCompanion", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/input/pointer/PointerEvent;)J"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class AndroidConfig implements ScrollConfig {
    public static final AndroidConfig INSTANCE = new AndroidConfig();

    private AndroidConfig() {
    }

    @Override // androidx.compose.foundation.gestures.ScrollConfig
    public final long ColorUtilsCompanion(Density p0, PointerEvent p1) {
        List<PointerInputChange> listColorUtils = p1.ColorUtils();
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        Offset offsetColorUtilsCompanion = Offset.ColorUtilsCompanion(Offset.Companion.IsEnabledMessageCompanion());
        int size = listColorUtils.size();
        for (int i = 0; i < size; i++) {
            offsetColorUtilsCompanion = Offset.ColorUtilsCompanion(Offset.ColorUtils(offsetColorUtilsCompanion.ColorUtils, listColorUtils.get(i).getWakelockPlusApiCompanioncodec2()));
        }
        return Offset.IsEnabledMessageCompanion(offsetColorUtilsCompanion.ColorUtils, -p0.IsEnabledMessageCompanion(Dp.FlutterError(64.0f)));
    }
}
