package androidx.compose.material;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0007¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/ui/graphics/Color;", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "ColorUtils", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "FlutterError"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ContentColorKt {
    private static final ProvidableCompositionLocal<Color> IsEnabledMessageCompanion = CompositionLocalKt.ColorUtils(new Function0<Color>() { // from class: androidx.compose.material.ContentColorKt$LocalContentColor$1
        public final long ColorUtilsCompanion() {
            Color.Companion companion = Color.INSTANCE;
            return Color.Companion.IsEnabledMessageCompanion();
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ Color invoke() {
            return Color.ColorUtilsCompanion(ColorUtilsCompanion());
        }
    });

    public static final ProvidableCompositionLocal<Color> ColorUtils() {
        return IsEnabledMessageCompanion;
    }
}
