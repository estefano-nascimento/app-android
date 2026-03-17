package androidx.compose.material;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\"\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0007¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\"\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0003\u001a\u0004\b\u0006\u0010\u0005"}, d2 = {"Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/ui/unit/Dp;", "ColorUtilsCompanion", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "ColorUtils", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "FlutterError", "Landroidx/compose/material/ElevationOverlay;", "IsEnabledMessage"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ElevationOverlayKt {
    private static final ProvidableCompositionLocal<ElevationOverlay> ColorUtils = CompositionLocalKt.IsEnabledMessage(new Function0<ElevationOverlay>() { // from class: androidx.compose.material.ElevationOverlayKt$LocalElevationOverlay$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final ElevationOverlay invoke() {
            return DefaultElevationOverlay.INSTANCE;
        }
    });
    private static final ProvidableCompositionLocal<Dp> ColorUtilsCompanion = CompositionLocalKt.ColorUtils(new Function0<Dp>() { // from class: androidx.compose.material.ElevationOverlayKt$LocalAbsoluteElevation$1
        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ Dp invoke() {
            return Dp.IsEnabledMessageCompanion(ColorUtils());
        }

        public final float ColorUtils() {
            return Dp.FlutterError(0.0f);
        }
    });

    public static final ProvidableCompositionLocal<ElevationOverlay> FlutterError() {
        return ColorUtils;
    }

    public static final ProvidableCompositionLocal<Dp> ColorUtils() {
        return ColorUtilsCompanion;
    }
}
