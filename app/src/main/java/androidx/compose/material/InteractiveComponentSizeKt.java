package androidx.compose.material;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\"\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038G¢\u0006\f\n\u0004\b\u0001\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038GX\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0005\"\u0014\u0010\u0001\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/compose/ui/Modifier;", "ColorUtils", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "FlutterError", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "IsEnabledMessage", "Landroidx/compose/ui/unit/DpSize;", "ColorUtilsCompanion", "J"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class InteractiveComponentSizeKt {
    private static final ProvidableCompositionLocal<Boolean> ColorUtils;
    private static final long ColorUtilsCompanion;
    private static final ProvidableCompositionLocal<Boolean> IsEnabledMessage;

    public static final Modifier ColorUtils(Modifier modifier) {
        return modifier.FlutterError(MinimumInteractiveModifier.INSTANCE);
    }

    static {
        ProvidableCompositionLocal<Boolean> providableCompositionLocalIsEnabledMessage = CompositionLocalKt.IsEnabledMessage(new Function0<Boolean>() { // from class: androidx.compose.material.InteractiveComponentSizeKt$LocalMinimumInteractiveComponentEnforcement$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.TRUE;
            }
        });
        ColorUtils = providableCompositionLocalIsEnabledMessage;
        IsEnabledMessage = providableCompositionLocalIsEnabledMessage;
        ColorUtilsCompanion = DpKt.ColorUtils(Dp.FlutterError(48.0f), Dp.FlutterError(48.0f));
    }

    public static final ProvidableCompositionLocal<Boolean> FlutterError() {
        return ColorUtils;
    }
}
