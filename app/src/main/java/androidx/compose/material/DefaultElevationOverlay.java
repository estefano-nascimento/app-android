package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/material/DefaultElevationOverlay;", "Landroidx/compose/material/ElevationOverlay;", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "p0", "Landroidx/compose/ui/unit/Dp;", "p1", "ColorUtils", "(JFLandroidx/compose/runtime/Composer;I)J"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DefaultElevationOverlay implements ElevationOverlay {
    public static final DefaultElevationOverlay INSTANCE = new DefaultElevationOverlay();

    private DefaultElevationOverlay() {
    }

    @Override // androidx.compose.material.ElevationOverlay
    public final long ColorUtils(long j, float f, Composer composer, int i) {
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        Colors colorsFlutterError = MaterialTheme.FlutterError(composer);
        if (Dp.FlutterError(f, Dp.FlutterError(0.0f)) <= 0 || colorsFlutterError.ArtificialStackFrames()) {
            return j;
        }
        int i2 = (i & 14) | (i & 112);
        return ColorKt.FlutterError(Color.FlutterError(ColorsKt.IsEnabledMessage(j, composer), ((((float) Math.log(f + 1.0f)) * 4.5f) + 2.0f) / 100.0f), j);
    }
}
