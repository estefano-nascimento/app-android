package androidx.compose.foundation;

import androidx.compose.foundation.AbstractClickableNode;
import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode;
import androidx.compose.ui.modifier.ModifierLocal;
import androidx.compose.ui.modifier.ModifierLocalMap;
import androidx.compose.ui.modifier.ModifierLocalModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.PointerInputModifierNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b2\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B1\b\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J*\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0014H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0004¢\u0006\u0004\b\u0017\u0010\u0011J\u001f\u0010\u001a\u001a\u00020\n*\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u0019H\u0084@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0014\u0010\u001a\u001a\u00020\n*\u00020\u001cH¤@¢\u0006\u0004\b\u001a\u0010\u001dR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020\u00058\u0005@\u0005X\u0084\f¢\u0006\u0006\n\u0004\b\u0015\u0010 R\u001a\u0010\u0015\u001a\u00020\f8\u0005X\u0084\u0004¢\u0006\f\n\u0004\b\u0017\u0010\"\u001a\u0004\b\u001a\u0010#R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u00078\u0004@\u0005X\u0085\u000e¢\u0006\f\n\u0004\b\u001a\u0010$\"\u0004\b\u0015\u0010%R\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0005@\u0005X\u0085\f¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0014\u0010)\u001a\u00020&8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b'\u0010(\u0082\u0001\u0002*+\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/AbstractClickablePointerInputNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "", "p0", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "p1", "Lkotlin/Function0;", "", "p2", "Landroidx/compose/foundation/AbstractClickableNode$InteractionData;", "p3", "<init>", "(ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/AbstractClickableNode$InteractionData;)V", "ToggleMessageCompanion", "()V", "Landroidx/compose/ui/input/pointer/PointerEvent;", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "Landroidx/compose/ui/unit/IntSize;", "IsEnabledMessage", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "ColorUtilsCompanion", "Landroidx/compose/foundation/gestures/PressGestureScope;", "Landroidx/compose/ui/geometry/Offset;", "ColorUtils", "(Landroidx/compose/foundation/gestures/PressGestureScope;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function0;", "Z", "FlutterError", "Landroidx/compose/foundation/AbstractClickableNode$InteractionData;", "()Landroidx/compose/foundation/AbstractClickableNode$InteractionData;", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;)V", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "ToggleMessage", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "Messages_gKt", "Landroidx/compose/foundation/ClickablePointerInputNode;", "Landroidx/compose/foundation/CombinedClickablePointerInputNode;"}, k = 1, mv = {1, 8, 0}, xi = 48)
abstract class AbstractClickablePointerInputNode extends DelegatingNode implements ModifierLocalModifierNode, CompositionLocalConsumerModifierNode, PointerInputModifierNode {
    private MutableInteractionSource ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AbstractClickableNode.InteractionData IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    Function0<Unit> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    boolean FlutterError;
    private final Function0<Boolean> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final SuspendingPointerInputModifierNode Messages_gKt;

    protected abstract Object ColorUtils(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation);

    private AbstractClickablePointerInputNode(boolean z, MutableInteractionSource mutableInteractionSource, Function0<Unit> function0, AbstractClickableNode.InteractionData interactionData) {
        this.FlutterError = z;
        this.ColorUtils = mutableInteractionSource;
        this.ColorUtilsCompanion = function0;
        this.IsEnabledMessage = interactionData;
        this.IsEnabledMessageCompanion = new Function0<Boolean>() { // from class: androidx.compose.foundation.AbstractClickablePointerInputNode$delayPressInteraction$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(((Boolean) this.ColorUtilsCompanion.ColorUtilsCompanion(ScrollableKt.WakelockPlusApi())).booleanValue() || Clickable_androidKt.ColorUtilsCompanion(this.ColorUtilsCompanion));
            }

            {
                super(0);
            }
        };
        this.Messages_gKt = (SuspendingPointerInputModifierNode) ColorUtils(SuspendingPointerInputFilterKt.IsEnabledMessage(new AbstractClickablePointerInputNode$pointerInputNode$1(this, null)));
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public void IsEnabledMessage(PointerEvent p0, PointerEventPass p1, long p2) {
        this.Messages_gKt.IsEnabledMessage(p0, p1, p2);
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public void ToggleMessageCompanion() {
        this.Messages_gKt.ToggleMessageCompanion();
    }

    protected final Object ColorUtils(PressGestureScope pressGestureScope, long j, Continuation<? super Unit> continuation) {
        Object objFlutterError;
        MutableInteractionSource mutableInteractionSource = this.ColorUtils;
        return (mutableInteractionSource == null || (objFlutterError = ClickableKt.FlutterError(pressGestureScope, j, mutableInteractionSource, this.IsEnabledMessage, this.IsEnabledMessageCompanion, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objFlutterError;
    }

    protected final void ColorUtilsCompanion() {
        this.Messages_gKt.FlutterError();
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public /* synthetic */ boolean WakelockPlusApi() {
        return PointerInputModifierNode.CC.ColorUtils();
    }

    protected final void IsEnabledMessage(MutableInteractionSource mutableInteractionSource) {
        this.ColorUtils = mutableInteractionSource;
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public /* synthetic */ void WakelockPlusApiCompanion() {
        PointerInputModifierNode.CC.ColorUtilsCompanion(this);
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public /* synthetic */ void Messages_gKt() {
        PointerInputModifierNode.CC.IsEnabledMessageCompanion(this);
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public /* synthetic */ boolean k_() {
        return PointerInputModifierNode.CC.ColorUtilsCompanion();
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode
    /* JADX INFO: renamed from: IsEnabledMessage */
    public /* synthetic */ ModifierLocalMap getIsEnabledMessage() {
        return ModifierLocalModifierNode.CC.ColorUtils();
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    protected final AbstractClickableNode.InteractionData getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode, androidx.compose.ui.modifier.ModifierLocalReadScope
    public /* synthetic */ Object ColorUtilsCompanion(ModifierLocal modifierLocal) {
        return ModifierLocalModifierNode.CC.IsEnabledMessage(this, modifierLocal);
    }

    public /* synthetic */ AbstractClickablePointerInputNode(boolean z, MutableInteractionSource mutableInteractionSource, Function0 function0, AbstractClickableNode.InteractionData interactionData, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, mutableInteractionSource, function0, interactionData);
    }
}
