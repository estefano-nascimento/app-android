package androidx.compose.material3;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\"\u001d\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038G¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038GX\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006\"\u0014\u0010\u0007\u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u000b"}, d2 = {"Landroidx/compose/ui/Modifier;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "", "FlutterError", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "ColorUtils", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "IsEnabledMessage", "Landroidx/compose/ui/unit/DpSize;", "J"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class InteractiveComponentSizeKt {
    private static final ProvidableCompositionLocal<Boolean> ColorUtils;
    private static final ProvidableCompositionLocal<Boolean> FlutterError;
    private static final long IsEnabledMessageCompanion;

    public static final Modifier IsEnabledMessageCompanion(Modifier modifier) {
        return modifier.FlutterError(MinimumInteractiveModifier.INSTANCE);
    }

    static {
        ProvidableCompositionLocal<Boolean> providableCompositionLocalIsEnabledMessage = CompositionLocalKt.IsEnabledMessage(new Function0<Boolean>() { // from class: androidx.compose.material3.InteractiveComponentSizeKt$LocalMinimumInteractiveComponentEnforcement$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.TRUE;
            }
        });
        FlutterError = providableCompositionLocalIsEnabledMessage;
        ColorUtils = providableCompositionLocalIsEnabledMessage;
        IsEnabledMessageCompanion = DpKt.ColorUtils(Dp.FlutterError(48.0f), Dp.FlutterError(48.0f));
    }

    public static final ProvidableCompositionLocal<Boolean> ColorUtils() {
        return FlutterError;
    }
}
