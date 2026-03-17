package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0003\u0010\n"}, d2 = {"Landroidx/compose/ui/graphics/Color;", "IsEnabledMessage", "J", "ColorUtils", "Landroidx/compose/foundation/text/selection/TextSelectionColors;", "FlutterError", "Landroidx/compose/foundation/text/selection/TextSelectionColors;", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "ColorUtilsCompanion", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "()Landroidx/compose/runtime/ProvidableCompositionLocal;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextSelectionColorsKt {
    private static final ProvidableCompositionLocal<TextSelectionColors> ColorUtilsCompanion = CompositionLocalKt.ColorUtils(new Function0<TextSelectionColors>() { // from class: androidx.compose.foundation.text.selection.TextSelectionColorsKt$LocalTextSelectionColors$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final TextSelectionColors invoke() {
            return TextSelectionColorsKt.FlutterError;
        }
    });
    private static final TextSelectionColors FlutterError;
    private static final long IsEnabledMessage;

    static {
        long jIsEnabledMessageCompanion = ColorKt.IsEnabledMessageCompanion(4282550004L);
        IsEnabledMessage = jIsEnabledMessageCompanion;
        FlutterError = new TextSelectionColors(jIsEnabledMessageCompanion, Color.FlutterError(jIsEnabledMessageCompanion, 0.4f), null);
    }

    public static final ProvidableCompositionLocal<TextSelectionColors> ColorUtils() {
        return ColorUtilsCompanion;
    }
}
