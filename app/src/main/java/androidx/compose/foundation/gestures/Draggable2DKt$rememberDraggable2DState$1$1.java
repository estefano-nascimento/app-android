package androidx.compose.foundation.gestures;

import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/geometry/Offset;", "p0", "", "ColorUtilsCompanion", "(J)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class Draggable2DKt$rememberDraggable2DState$1$1 extends Lambda implements Function1<Offset, Unit> {
    final /* synthetic */ State<Function1<Offset, Unit>> $ColorUtilsCompanion;

    public final void ColorUtilsCompanion(long j) {
        this.$ColorUtilsCompanion.IsEnabledMessage().invoke(Offset.ColorUtilsCompanion(j));
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Offset offset) {
        ColorUtilsCompanion(offset.ColorUtils);
        return Unit.INSTANCE;
    }
}
