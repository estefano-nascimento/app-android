package androidx.compose.foundation.gestures;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R@\u0010\u001c\u001a.\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\t\u0012\u00070\u0017¢\u0006\u0002\b\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0015¢\u0006\u0002\b\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR@\u0010\r\u001a.\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\t\u0012\u00070\u001e¢\u0006\u0002\b\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0015¢\u0006\u0002\b\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0011R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010!\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&"}, d2 = {"Landroidx/compose/foundation/gestures/Draggable2DElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/gestures/Draggable2DNode;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lkotlin/Function1;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "ColorUtils", "Lkotlin/jvm/functions/Function1;", "FlutterError", "IsEnabledMessage", "Z", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "IsEnabledMessageCompanion", "Lkotlin/Function3;", "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/ParameterName;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function3;", "Landroidx/compose/ui/unit/Velocity;", "ToggleMessageCompanion", "Lkotlin/Function0;", "Messages_gKt", "Lkotlin/jvm/functions/Function0;", "WakelockPlusApi", "Landroidx/compose/foundation/gestures/Draggable2DState;", "ToggleMessage", "Landroidx/compose/foundation/gestures/Draggable2DState;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Draggable2DElement extends ModifierNodeElement<Draggable2DNode> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function1<PointerInputChange, Boolean> FlutterError;
    private final Function3<CoroutineScope, Offset, Continuation<? super Unit>, Object> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableInteractionSource IsEnabledMessageCompanion;
    private final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function3<CoroutineScope, Velocity, Continuation<? super Unit>, Object> ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Function0<Boolean> WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Draggable2DState Messages_gKt;
    private final boolean ToggleMessageCompanion;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        boolean z;
        Draggable2DNode draggable2DNode = (Draggable2DNode) node;
        Draggable2DState draggable2DState = this.Messages_gKt;
        Function1<PointerInputChange, Boolean> function1 = this.FlutterError;
        boolean z2 = this.IsEnabledMessage;
        MutableInteractionSource mutableInteractionSource = this.IsEnabledMessageCompanion;
        Function0<Boolean> function0 = this.WakelockPlusApi;
        Function3<CoroutineScope, Offset, Continuation<? super Unit>, Object> function3 = this.ColorUtilsCompanion;
        Function3<CoroutineScope, Velocity, Continuation<? super Unit>, Object> function32 = this.ColorUtils;
        boolean z3 = this.ToggleMessageCompanion;
        boolean z4 = true;
        if (Intrinsics.areEqual(draggable2DNode.ColorUtilsCompanion, draggable2DState)) {
            z = false;
        } else {
            draggable2DNode.ColorUtilsCompanion = draggable2DState;
            z = true;
        }
        ((AbstractDraggableNode) draggable2DNode).ColorUtilsCompanion = function1;
        if (((AbstractDraggableNode) draggable2DNode).WakelockPlusApiCompanion != z2) {
            ((AbstractDraggableNode) draggable2DNode).WakelockPlusApiCompanion = z2;
            if (!z2) {
                draggable2DNode.ColorUtils();
            }
        } else {
            z4 = z;
        }
        if (!Intrinsics.areEqual(((AbstractDraggableNode) draggable2DNode).ToggleMessage, mutableInteractionSource)) {
            draggable2DNode.ColorUtils();
            ((AbstractDraggableNode) draggable2DNode).ToggleMessage = mutableInteractionSource;
        }
        ((AbstractDraggableNode) draggable2DNode).WakelockPlusApiCompanionExternalSyntheticLambda0 = function0;
        ((AbstractDraggableNode) draggable2DNode).ToggleMessageCompanion = function3;
        ((AbstractDraggableNode) draggable2DNode).Messages_gKt = function32;
        if (((AbstractDraggableNode) draggable2DNode).WakelockPlusApiCompanioncodec2 != z3) {
            ((AbstractDraggableNode) draggable2DNode).WakelockPlusApiCompanioncodec2 = z3;
        } else if (!z4) {
            return;
        }
        draggable2DNode.getWakelockPlusApiCodec().FlutterError();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || getClass() != p0.getClass()) {
            return false;
        }
        Draggable2DElement draggable2DElement = (Draggable2DElement) p0;
        return Intrinsics.areEqual(this.Messages_gKt, draggable2DElement.Messages_gKt) && Intrinsics.areEqual(this.FlutterError, draggable2DElement.FlutterError) && this.IsEnabledMessage == draggable2DElement.IsEnabledMessage && Intrinsics.areEqual(this.IsEnabledMessageCompanion, draggable2DElement.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.WakelockPlusApi, draggable2DElement.WakelockPlusApi) && Intrinsics.areEqual(this.ColorUtilsCompanion, draggable2DElement.ColorUtilsCompanion) && Intrinsics.areEqual(this.ColorUtils, draggable2DElement.ColorUtils) && this.ToggleMessageCompanion == draggable2DElement.ToggleMessageCompanion;
    }

    public final int hashCode() {
        int iHashCode = this.Messages_gKt.hashCode();
        int iHashCode2 = this.FlutterError.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
        MutableInteractionSource mutableInteractionSource = this.IsEnabledMessageCompanion;
        int iHashCode3 = mutableInteractionSource != null ? mutableInteractionSource.hashCode() : 0;
        int iHashCode4 = this.WakelockPlusApi.hashCode();
        return (((((((((((((iHashCode * 31) + iHashCode2) * 31) + iM) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + this.ColorUtilsCompanion.hashCode()) * 31) + this.ColorUtils.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ToggleMessageCompanion);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new Draggable2DNode(this.Messages_gKt, this.FlutterError, this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.WakelockPlusApi, this.ColorUtilsCompanion, this.ColorUtils, this.ToggleMessageCompanion);
    }
}
