package androidx.compose.foundation.text.selection;

import androidx.compose.ui.input.pointer.PointerInputChange;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputChange;", "p0", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/input/pointer/PointerInputChange;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class SelectionGesturesKt$mouseSelection$shouldConsumeUp$1 extends Lambda implements Function1<PointerInputChange, Unit> {
    final /* synthetic */ MouseSelectionObserver $ColorUtilsCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(PointerInputChange pointerInputChange) {
        ColorUtilsCompanion(pointerInputChange);
        return Unit.INSTANCE;
    }

    public final void ColorUtilsCompanion(PointerInputChange pointerInputChange) {
        if (this.$ColorUtilsCompanion.IsEnabledMessageCompanion(pointerInputChange.getIsEnabledMessage())) {
            pointerInputChange.ColorUtilsCompanion.ColorUtils = true;
            pointerInputChange.ColorUtilsCompanion.IsEnabledMessageCompanion = true;
        }
    }
}
