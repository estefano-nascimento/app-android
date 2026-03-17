package androidx.compose.foundation.relocation;

import android.view.View;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/foundation/relocation/BringIntoViewParent;", "IsEnabledMessage", "(Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;)Landroidx/compose/foundation/relocation/BringIntoViewParent;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BringIntoViewResponder_androidKt {
    public static final BringIntoViewParent IsEnabledMessage(final CompositionLocalConsumerModifierNode compositionLocalConsumerModifierNode) {
        return new BringIntoViewParent() { // from class: androidx.compose.foundation.relocation.BringIntoViewResponder_androidKt$defaultBringIntoViewParent$1
            @Override // androidx.compose.foundation.relocation.BringIntoViewParent
            public final Object IsEnabledMessageCompanion(LayoutCoordinates layoutCoordinates, Function0<Rect> function0, Continuation<? super Unit> continuation) {
                View view = (View) CompositionLocalConsumerModifierNodeKt.ColorUtils(compositionLocalConsumerModifierNode, AndroidCompositionLocals_androidKt.ToggleMessage());
                long jColorUtilsCompanion = LayoutCoordinatesKt.ColorUtilsCompanion(layoutCoordinates);
                Rect rectInvoke = function0.invoke();
                Rect rectColorUtils = rectInvoke != null ? rectInvoke.ColorUtils(jColorUtilsCompanion) : null;
                if (rectColorUtils != null) {
                    view.requestRectangleOnScreen(BringIntoViewResponder_androidKt.ColorUtilsCompanion(rectColorUtils), false);
                }
                return Unit.INSTANCE;
            }
        };
    }

    public static final /* synthetic */ android.graphics.Rect ColorUtilsCompanion(Rect rect) {
        return new android.graphics.Rect((int) rect.getColorUtils(), (int) rect.getFlutterError(), (int) rect.getIsEnabledMessageCompanion(), (int) rect.getIsEnabledMessage());
    }
}
