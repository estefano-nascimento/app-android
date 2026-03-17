package androidx.compose.ui.draganddrop;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.node.TraversableNodeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001c2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u001cB\"\u0012\u0019\u0010\b\u001a\u0015\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\rJ\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0013R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016R'\u0010\u0015\u001a\u0015\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0018R\u001a\u0010\u0011\u001a\u00020\u00198\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u0012\u0010\u001b"}, d2 = {"Landroidx/compose/ui/draganddrop/DragAndDropNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/TraversableNode;", "Landroidx/compose/ui/draganddrop/DragAndDropModifierNode;", "Lkotlin/Function1;", "Landroidx/compose/ui/draganddrop/DragAndDropEvent;", "Lkotlin/ParameterName;", "Landroidx/compose/ui/draganddrop/DragAndDropTarget;", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/draganddrop/DragAndDropEvent;)Z", "", "ToggleMessage", "()V", "ColorUtilsCompanion", "IsEnabledMessage", "(Landroidx/compose/ui/draganddrop/DragAndDropEvent;)V", "ColorUtils", "FlutterError", "Landroidx/compose/ui/draganddrop/DragAndDropModifierNode;", "Lkotlin/jvm/functions/Function1;", "Landroidx/compose/ui/draganddrop/DragAndDropTarget;", "", "Ljava/lang/Object;", "()Ljava/lang/Object;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DragAndDropNode extends Modifier.Node implements TraversableNode, DragAndDropModifierNode {
    public static final int IsEnabledMessage = 8;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function1<DragAndDropEvent, DragAndDropTarget> FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private DragAndDropModifierNode IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Object ColorUtilsCompanion = Companion.DragAndDropTraversableKey.INSTANCE;
    private DragAndDropTarget IsEnabledMessageCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    public DragAndDropNode(Function1<? super DragAndDropEvent, ? extends DragAndDropTarget> function1) {
        this.FlutterError = function1;
    }

    public final boolean IsEnabledMessageCompanion(final DragAndDropEvent p0) {
        if (!getToggleMessage()) {
            return false;
        }
        if (this.IsEnabledMessageCompanion != null) {
            throw new IllegalStateException("DragAndDropTarget self reference must be null at the start of a drag and drop session".toString());
        }
        this.IsEnabledMessageCompanion = this.FlutterError.invoke(p0);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        TraversableNodeKt.IsEnabledMessage(this, new Function1<DragAndDropNode, Boolean>() { // from class: androidx.compose.ui.draganddrop.DragAndDropNode$acceptDragAndDropTransfer$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(DragAndDropNode dragAndDropNode) {
                Ref.BooleanRef booleanRef2 = booleanRef;
                boolean z = booleanRef2.element;
                boolean zIsEnabledMessageCompanion = dragAndDropNode.IsEnabledMessageCompanion(p0);
                DragAndDropNode dragAndDropNode2 = this;
                if (zIsEnabledMessageCompanion) {
                    DelegatableNodeKt.FlutterError((DelegatableNode) dragAndDropNode2).getICustomTabsCallbackDefault().FlutterError(dragAndDropNode);
                }
                Unit unit = Unit.INSTANCE;
                booleanRef2.element = z | zIsEnabledMessageCompanion;
                return Boolean.TRUE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        return booleanRef.element || this.IsEnabledMessageCompanion != null;
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final void FlutterError(final DragAndDropEvent p0) {
        DragAndDropModifierNode dragAndDropModifierNode;
        DragAndDropModifierNode dragAndDropModifierNode2 = this.IsEnabledMessage;
        if (dragAndDropModifierNode2 == null || !DragAndDropNodeKt.IsEnabledMessage(dragAndDropModifierNode2, DragAndDrop_androidKt.IsEnabledMessage(p0))) {
            DragAndDropNode dragAndDropNode = this;
            if (dragAndDropNode.getWakelockPlusApiCompanion().getToggleMessage()) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                TraversableNodeKt.FlutterError(dragAndDropNode, Companion.DragAndDropTraversableKey.INSTANCE, new Function1<TraversableNode, TraversableNode.Companion.TraverseDescendantsAction>() { // from class: androidx.compose.ui.draganddrop.DragAndDropNode$onMoved$$inlined$firstChildOrNull$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
                    public final TraversableNode.Companion.TraverseDescendantsAction invoke(TraversableNode traversableNode) {
                        if (traversableNode instanceof DragAndDropModifierNode) {
                            DragAndDropModifierNode dragAndDropModifierNode3 = (DragAndDropModifierNode) traversableNode;
                            if (DelegatableNodeKt.FlutterError((DelegatableNode) this).getICustomTabsCallbackDefault().ColorUtilsCompanion(dragAndDropModifierNode3) && DragAndDropNodeKt.IsEnabledMessage(dragAndDropModifierNode3, DragAndDrop_androidKt.IsEnabledMessage(p0))) {
                                objectRef.element = traversableNode;
                                return TraversableNode.Companion.TraverseDescendantsAction.CancelTraversal;
                            }
                        }
                        return TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                });
                dragAndDropModifierNode = (DragAndDropModifierNode) objectRef.element;
            } else {
                dragAndDropModifierNode = null;
            }
        } else {
            dragAndDropModifierNode = dragAndDropModifierNode2;
        }
        if (dragAndDropModifierNode != null && dragAndDropModifierNode2 == null) {
            DragAndDropTarget dragAndDropTarget = this.IsEnabledMessageCompanion;
            if (dragAndDropTarget != null) {
                dragAndDropTarget.ColorUtils(p0);
            }
            dragAndDropModifierNode.FlutterError(p0);
        } else if (dragAndDropModifierNode == null && dragAndDropModifierNode2 != null) {
            dragAndDropModifierNode2.ColorUtils(p0);
            DragAndDropTarget dragAndDropTarget2 = this.IsEnabledMessageCompanion;
            if (dragAndDropTarget2 != null) {
                dragAndDropTarget2.FlutterError(p0);
            }
        } else if (!Intrinsics.areEqual(dragAndDropModifierNode, dragAndDropModifierNode2)) {
            if (dragAndDropModifierNode2 != null) {
                dragAndDropModifierNode2.ColorUtils(p0);
            }
            if (dragAndDropModifierNode != null) {
                dragAndDropModifierNode.FlutterError(p0);
            }
        } else if (dragAndDropModifierNode != null) {
            dragAndDropModifierNode.FlutterError(p0);
        } else {
            DragAndDropTarget dragAndDropTarget3 = this.IsEnabledMessageCompanion;
            if (dragAndDropTarget3 != null) {
                dragAndDropTarget3.FlutterError(p0);
            }
        }
        this.IsEnabledMessage = dragAndDropModifierNode;
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final void ColorUtils(DragAndDropEvent p0) {
        DragAndDropTarget dragAndDropTarget = this.IsEnabledMessageCompanion;
        if (dragAndDropTarget != null) {
            dragAndDropTarget.ColorUtils(p0);
        }
        DragAndDropModifierNode dragAndDropModifierNode = this.IsEnabledMessage;
        if (dragAndDropModifierNode != null) {
            dragAndDropModifierNode.ColorUtils(p0);
        }
        this.IsEnabledMessage = null;
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final boolean ColorUtilsCompanion(DragAndDropEvent p0) {
        DragAndDropModifierNode dragAndDropModifierNode = this.IsEnabledMessage;
        if (dragAndDropModifierNode != null) {
            return dragAndDropModifierNode.ColorUtilsCompanion(p0);
        }
        DragAndDropTarget dragAndDropTarget = this.IsEnabledMessageCompanion;
        if (dragAndDropTarget != null) {
            return dragAndDropTarget.ColorUtilsCompanion(p0);
        }
        return false;
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final void IsEnabledMessage(final DragAndDropEvent p0) {
        if (getWakelockPlusApiCompanion().getToggleMessage()) {
            TraversableNodeKt.IsEnabledMessage(this, new Function1<DragAndDropNode, Boolean>() { // from class: androidx.compose.ui.draganddrop.DragAndDropNode$onEnded$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(DragAndDropNode dragAndDropNode) {
                    dragAndDropNode.IsEnabledMessage(p0);
                    return Boolean.TRUE;
                }

                {
                    super(1);
                }
            });
            DragAndDropTarget dragAndDropTarget = this.IsEnabledMessageCompanion;
            if (dragAndDropTarget != null) {
                dragAndDropTarget.IsEnabledMessage(p0);
            }
            this.IsEnabledMessageCompanion = null;
            this.IsEnabledMessage = null;
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void ToggleMessage() {
        this.IsEnabledMessageCompanion = null;
        this.IsEnabledMessage = null;
    }

    @Override // androidx.compose.ui.node.TraversableNode
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final Object getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
