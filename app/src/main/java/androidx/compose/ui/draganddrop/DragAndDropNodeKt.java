package androidx.compose.ui.draganddrop;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.InnerNodeCoordinator;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a.\u0010\n\u001a\u00020\u00002\u0017\u0010\u0007\u001a\u0013\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u0005\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/compose/ui/draganddrop/DragAndDropModifierNode;", "ColorUtils", "()Landroidx/compose/ui/draganddrop/DragAndDropModifierNode;", "Lkotlin/Function1;", "Landroidx/compose/ui/draganddrop/DragAndDropEvent;", "Lkotlin/ParameterName;", "", "p0", "Landroidx/compose/ui/draganddrop/DragAndDropTarget;", "p1", "FlutterError", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/draganddrop/DragAndDropTarget;)Landroidx/compose/ui/draganddrop/DragAndDropModifierNode;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DragAndDropNodeKt {
    public static final DragAndDropModifierNode ColorUtils() {
        return new DragAndDropNode(new Function1<DragAndDropEvent, DragAndDropTarget>() { // from class: androidx.compose.ui.draganddrop.DragAndDropNodeKt$DragAndDropModifierNode$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final DragAndDropTarget invoke(DragAndDropEvent dragAndDropEvent) {
                return null;
            }
        });
    }

    public static final DragAndDropModifierNode FlutterError(final Function1<? super DragAndDropEvent, Boolean> function1, final DragAndDropTarget dragAndDropTarget) {
        return new DragAndDropNode(new Function1<DragAndDropEvent, DragAndDropTarget>() { // from class: androidx.compose.ui.draganddrop.DragAndDropNodeKt$DragAndDropModifierNode$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public final DragAndDropTarget invoke(DragAndDropEvent dragAndDropEvent) {
                if (function1.invoke(dragAndDropEvent).booleanValue()) {
                    return dragAndDropTarget;
                }
                return null;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        });
    }

    public static final /* synthetic */ boolean IsEnabledMessage(DragAndDropModifierNode dragAndDropModifierNode, long j) {
        if (!dragAndDropModifierNode.getWakelockPlusApiCompanion().getToggleMessage()) {
            return false;
        }
        InnerNodeCoordinator isEnabledMessage = DelegatableNodeKt.IsEnabledMessage(dragAndDropModifierNode).ICustomTabsCallback_Parcel.getIsEnabledMessage();
        if (!isEnabledMessage.Messages_gKt()) {
            return false;
        }
        long jToggleMessageCompanion = isEnabledMessage.ToggleMessageCompanion();
        int iColorUtilsCompanion = IntSize.ColorUtilsCompanion(jToggleMessageCompanion);
        int iIsEnabledMessageCompanion = IntSize.IsEnabledMessageCompanion(jToggleMessageCompanion);
        long jColorUtilsCompanion = LayoutCoordinatesKt.ColorUtilsCompanion(isEnabledMessage);
        float fIsEnabledMessageCompanion = Offset.IsEnabledMessageCompanion(jColorUtilsCompanion);
        float fIsEnabledMessage = Offset.IsEnabledMessage(jColorUtilsCompanion);
        float f = iColorUtilsCompanion;
        float f2 = iIsEnabledMessageCompanion;
        float fToggleMessage = Offset.ToggleMessage(j);
        if (fIsEnabledMessageCompanion > fToggleMessage || fToggleMessage > f + fIsEnabledMessageCompanion) {
            return false;
        }
        float fMessages_gKt = Offset.Messages_gKt(j);
        return fIsEnabledMessage <= fMessages_gKt && fMessages_gKt <= f2 + fIsEnabledMessage;
    }
}
