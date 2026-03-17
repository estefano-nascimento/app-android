package androidx.compose.ui.input.pointer;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerEventType;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.PointerInputModifierNode;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.node.TraversableNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0019\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\rJ*\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0018\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001a\u001a\u00020\u00058\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\u00078\u0007@GX\u0086\f¢\u0006\u0006\n\u0004\b\u0018\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001f8\u0017X\u0096D¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerHoverIconModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/TraversableNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/input/pointer/PointerIcon;", "p0", "", "p1", "<init>", "(Landroidx/compose/ui/input/pointer/PointerIcon;Z)V", "", "WakelockPlusApiCodec", "()V", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanionExternalSyntheticLambda0", "IPostMessageServiceDefault", "()Landroidx/compose/ui/input/pointer/PointerHoverIconModifierNode;", "ToggleMessageCompanion", "ToggleMessage", "Landroidx/compose/ui/input/pointer/PointerEvent;", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "Landroidx/compose/ui/unit/IntSize;", "p2", "IsEnabledMessage", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "ColorUtilsCompanion", "Z", "ColorUtils", "Landroidx/compose/ui/input/pointer/PointerIcon;", "FlutterError", "", "IsEnabledMessageCompanion", "Ljava/lang/String;", "WakelockPlusApiCompanioncodec2", "()Ljava/lang/String;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PointerHoverIconModifierNode extends Modifier.Node implements TraversableNode, PointerInputModifierNode, CompositionLocalConsumerModifierNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    PointerIcon ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    boolean IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtils = "androidx.compose.ui.input.pointer.PointerHoverIcon";

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void ToggleMessageCompanion() {
    }

    public PointerHoverIconModifierNode(PointerIcon pointerIcon, boolean z) {
        this.ColorUtilsCompanion = pointerIcon;
        this.FlutterError = z;
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void IsEnabledMessage(PointerEvent p0, PointerEventPass p1, long p2) {
        if (p1 == PointerEventPass.Main) {
            int i = p0.ColorUtils;
            PointerEventType.Companion companion = PointerEventType.INSTANCE;
            if (PointerEventType.ColorUtils(i, PointerEventType.Companion.ColorUtilsCompanion())) {
                this.IsEnabledMessage = true;
                WakelockPlusApiCompanionExternalSyntheticLambda0();
                return;
            }
            int i2 = p0.ColorUtils;
            PointerEventType.Companion companion2 = PointerEventType.INSTANCE;
            if (PointerEventType.ColorUtils(i2, PointerEventType.Companion.IsEnabledMessage())) {
                this.IsEnabledMessage = false;
                WakelockPlusApiCompanionExternalSyntheticLambda1();
            }
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void ToggleMessage() {
        this.IsEnabledMessage = false;
        WakelockPlusApiCompanionExternalSyntheticLambda1();
        super.ToggleMessage();
    }

    final void WakelockPlusApiCodec() {
        PointerIcon pointerIcon;
        PointerHoverIconModifierNode pointerHoverIconModifierNodeIPostMessageServiceDefault = IPostMessageServiceDefault();
        if (pointerHoverIconModifierNodeIPostMessageServiceDefault == null || (pointerIcon = pointerHoverIconModifierNodeIPostMessageServiceDefault.ColorUtilsCompanion) == null) {
            pointerIcon = this.ColorUtilsCompanion;
        }
        PointerIconService pointerIconService = (PointerIconService) CompositionLocalConsumerModifierNodeKt.ColorUtils(this, CompositionLocalsKt.WakelockPlusApiCompanion());
        if (pointerIconService != null) {
            pointerIconService.ColorUtilsCompanion(pointerIcon);
        }
    }

    final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        if (!this.FlutterError) {
            TraversableNodeKt.IsEnabledMessageCompanion(this, new Function1<PointerHoverIconModifierNode, TraversableNode.Companion.TraverseDescendantsAction>() { // from class: androidx.compose.ui.input.pointer.PointerHoverIconModifierNode$displayIconIfDescendantsDoNotHavePriority$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                public final TraversableNode.Companion.TraverseDescendantsAction invoke(PointerHoverIconModifierNode pointerHoverIconModifierNode) {
                    if (pointerHoverIconModifierNode.IsEnabledMessage) {
                        booleanRef.element = false;
                        return TraversableNode.Companion.TraverseDescendantsAction.CancelTraversal;
                    }
                    return TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal;
                }

                {
                    super(1);
                }
            });
        }
        if (booleanRef.element) {
            WakelockPlusApiCodec();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final PointerHoverIconModifierNode IPostMessageServiceDefault() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        TraversableNodeKt.ColorUtils(this, new Function1<PointerHoverIconModifierNode, Boolean>() { // from class: androidx.compose.ui.input.pointer.PointerHoverIconModifierNode$findOverridingAncestorNode$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PointerHoverIconModifierNode pointerHoverIconModifierNode) {
                if (pointerHoverIconModifierNode.FlutterError && pointerHoverIconModifierNode.IsEnabledMessage) {
                    objectRef.element = pointerHoverIconModifierNode;
                }
                return Boolean.TRUE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        return (PointerHoverIconModifierNode) objectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        Unit unit;
        PointerIconService pointerIconService;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        TraversableNodeKt.ColorUtils(this, new Function1<PointerHoverIconModifierNode, Boolean>() { // from class: androidx.compose.ui.input.pointer.PointerHoverIconModifierNode$displayIconFromAncestorNodeWithCursorInBoundsOrDefaultIcon$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PointerHoverIconModifierNode pointerHoverIconModifierNode) {
                if (objectRef.element == null && pointerHoverIconModifierNode.IsEnabledMessage) {
                    objectRef.element = pointerHoverIconModifierNode;
                } else if (objectRef.element != null && pointerHoverIconModifierNode.FlutterError && pointerHoverIconModifierNode.IsEnabledMessage) {
                    objectRef.element = pointerHoverIconModifierNode;
                }
                return Boolean.TRUE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        PointerHoverIconModifierNode pointerHoverIconModifierNode = (PointerHoverIconModifierNode) objectRef.element;
        if (pointerHoverIconModifierNode != null) {
            pointerHoverIconModifierNode.WakelockPlusApiCodec();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit != null || (pointerIconService = (PointerIconService) CompositionLocalConsumerModifierNodeKt.ColorUtils(this, CompositionLocalsKt.WakelockPlusApiCompanion())) == null) {
            return;
        }
        pointerIconService.ColorUtilsCompanion(null);
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final /* synthetic */ boolean WakelockPlusApi() {
        return PointerInputModifierNode.CC.ColorUtils();
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final /* synthetic */ void WakelockPlusApiCompanion() {
        PointerInputModifierNode.CC.ColorUtilsCompanion(this);
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final /* synthetic */ void Messages_gKt() {
        PointerInputModifierNode.CC.IsEnabledMessageCompanion(this);
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final /* synthetic */ boolean k_() {
        return PointerInputModifierNode.CC.ColorUtilsCompanion();
    }

    @Override // androidx.compose.ui.node.TraversableNode
    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from getter and merged with bridge method [inline-methods] */
    public final String IsEnabledMessage() {
        return this.ColorUtils;
    }
}
