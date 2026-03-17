package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.PointerInputChange;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputChange;", "p0", "", "FlutterError", "(Landroidx/compose/ui/input/pointer/PointerInputChange;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class Draggable2DKt$draggable2D$3 extends Lambda implements Function1<PointerInputChange, Boolean> {
    public static final Draggable2DKt$draggable2D$3 IsEnabledMessage = new Draggable2DKt$draggable2D$3();

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(PointerInputChange pointerInputChange) {
        return Boolean.TRUE;
    }

    Draggable2DKt$draggable2D$3() {
        super(1);
    }
}
