package androidx.compose.foundation;

import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.modifier.ModifierLocalKt;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\"0\u0010\b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00010\u00008\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "", "ColorUtilsCompanion", "Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "ColorUtils", "()Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "FlutterError"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FocusedBoundsKt {
    private static final ProvidableModifierLocal<Function1<LayoutCoordinates, Unit>> ColorUtilsCompanion = ModifierLocalKt.ColorUtils(new Function0<Function1<? super LayoutCoordinates, ? extends Unit>>() { // from class: androidx.compose.foundation.FocusedBoundsKt$ModifierLocalFocusedBoundsObserver$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final Function1<LayoutCoordinates, Unit> invoke() {
            return null;
        }
    });

    public static final ProvidableModifierLocal<Function1<LayoutCoordinates, Unit>> ColorUtils() {
        return ColorUtilsCompanion;
    }
}
