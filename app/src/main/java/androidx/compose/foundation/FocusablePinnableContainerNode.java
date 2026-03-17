package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.PinnableContainer;
import androidx.compose.ui.layout.PinnableContainerKt;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\u0005J\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\n\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Landroidx/compose/foundation/FocusablePinnableContainerNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/node/ObserverModifierNode;", "<init>", "()V", "", "j_", "i_", "Landroidx/compose/ui/layout/PinnableContainer;", "ColorUtils", "()Landroidx/compose/ui/layout/PinnableContainer;", "", "ColorUtilsCompanion", "Z", "Landroidx/compose/ui/layout/PinnableContainer$PinnedHandle;", "IsEnabledMessage", "Landroidx/compose/ui/layout/PinnableContainer$PinnedHandle;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class FocusablePinnableContainerNode extends Modifier.Node implements CompositionLocalConsumerModifierNode, ObserverModifierNode {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    boolean ColorUtils;
    PinnableContainer.PinnedHandle IsEnabledMessage;

    final PinnableContainer ColorUtils() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ObserverModifierNodeKt.ColorUtils(this, new Function0<Unit>() { // from class: androidx.compose.foundation.FocusablePinnableContainerNode$retrievePinnableContainer$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessageCompanion();
                return Unit.INSTANCE;
            }

            /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.Object] */
            public final void IsEnabledMessageCompanion() {
                objectRef.element = CompositionLocalConsumerModifierNodeKt.ColorUtils(this, PinnableContainerKt.IsEnabledMessage());
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        });
        return (PinnableContainer) objectRef.element;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void i_() {
        PinnableContainer.PinnedHandle pinnedHandle = this.IsEnabledMessage;
        if (pinnedHandle != null) {
            pinnedHandle.WakelockPlusApi();
        }
        this.IsEnabledMessage = null;
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void j_() {
        PinnableContainer pinnableContainerColorUtils = ColorUtils();
        if (this.ColorUtils) {
            PinnableContainer.PinnedHandle pinnedHandle = this.IsEnabledMessage;
            if (pinnedHandle != null) {
                pinnedHandle.WakelockPlusApi();
            }
            this.IsEnabledMessage = pinnableContainerColorUtils != null ? pinnableContainerColorUtils.WakelockPlusApiCompanion() : null;
        }
    }
}
