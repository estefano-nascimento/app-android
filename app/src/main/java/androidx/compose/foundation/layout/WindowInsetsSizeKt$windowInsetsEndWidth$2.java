package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/foundation/layout/WindowInsets;", "Landroidx/compose/ui/unit/LayoutDirection;", "p0", "Landroidx/compose/ui/unit/Density;", "p1", "", "ColorUtilsCompanion", "(Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class WindowInsetsSizeKt$windowInsetsEndWidth$2 extends Lambda implements Function3<WindowInsets, LayoutDirection, Density, Integer> {
    public static final WindowInsetsSizeKt$windowInsetsEndWidth$2 IsEnabledMessageCompanion = new WindowInsetsSizeKt$windowInsetsEndWidth$2();

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
    public final Integer invoke(WindowInsets windowInsets, LayoutDirection layoutDirection, Density density) {
        int iIsEnabledMessageCompanion;
        if (layoutDirection == LayoutDirection.Rtl) {
            iIsEnabledMessageCompanion = windowInsets.ColorUtilsCompanion(density, layoutDirection);
        } else {
            iIsEnabledMessageCompanion = windowInsets.IsEnabledMessageCompanion(density, layoutDirection);
        }
        return Integer.valueOf(iIsEnabledMessageCompanion);
    }

    WindowInsetsSizeKt$windowInsetsEndWidth$2() {
        super(3);
    }
}
