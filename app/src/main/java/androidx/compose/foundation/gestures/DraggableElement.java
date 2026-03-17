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

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0012\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B»\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e\u00122\u0010\u0018\u001a.\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0010¢\u0006\u0002\b\u0017\u00122\u0010\u001a\u001a.\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\t\u0012\u00070\u0019¢\u0006\u0002\b\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0010¢\u0006\u0002\b\u0017\u0012\u0006\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001e\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R \u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R@\u0010(\u001a.\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0010¢\u0006\u0002\b\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010+R@\u0010#\u001a.\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\t\u0012\u00070\u0019¢\u0006\u0002\b\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0010¢\u0006\u0002\b\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010.\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010,\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010&R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00100R\u0014\u00101\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102"}, d2 = {"Landroidx/compose/foundation/gestures/DraggableElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/gestures/DraggableNode;", "Landroidx/compose/foundation/gestures/DraggableState;", "p0", "Lkotlin/Function1;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "", "p1", "Landroidx/compose/foundation/gestures/Orientation;", "p2", "p3", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "p4", "Lkotlin/Function0;", "p5", "Lkotlin/Function3;", "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/ParameterName;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "p6", "Landroidx/compose/ui/unit/Velocity;", "p7", "p8", "<init>", "(Landroidx/compose/foundation/gestures/DraggableState;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/gestures/Orientation;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Z)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function1;", "ColorUtils", "Z", "FlutterError", "IsEnabledMessageCompanion", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "IsEnabledMessage", "Lkotlin/jvm/functions/Function3;", "WakelockPlusApiCompanion", "Landroidx/compose/foundation/gestures/Orientation;", "Messages_gKt", "ToggleMessageCompanion", "Lkotlin/jvm/functions/Function0;", "ToggleMessage", "Landroidx/compose/foundation/gestures/DraggableState;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DraggableElement extends ModifierNodeElement<DraggableNode> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final boolean FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function1<PointerInputChange, Boolean> ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function3<CoroutineScope, Offset, Continuation<? super Unit>, Object> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function3<CoroutineScope, Velocity, Continuation<? super Unit>, Object> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableInteractionSource IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Function0<Boolean> ToggleMessageCompanion;
    private final DraggableState ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final boolean WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Orientation Messages_gKt;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* bridge */ /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        ((DraggableNode) node).ColorUtilsCompanion(this.ToggleMessage, this.ColorUtils, this.Messages_gKt, this.FlutterError, this.IsEnabledMessage, this.ToggleMessageCompanion, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.WakelockPlusApiCompanion);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DraggableElement(DraggableState draggableState, Function1<? super PointerInputChange, Boolean> function1, Orientation orientation, boolean z, MutableInteractionSource mutableInteractionSource, Function0<Boolean> function0, Function3<? super CoroutineScope, ? super Offset, ? super Continuation<? super Unit>, ? extends Object> function3, Function3<? super CoroutineScope, ? super Velocity, ? super Continuation<? super Unit>, ? extends Object> function32, boolean z2) {
        this.ToggleMessage = draggableState;
        this.ColorUtils = function1;
        this.Messages_gKt = orientation;
        this.FlutterError = z;
        this.IsEnabledMessage = mutableInteractionSource;
        this.ToggleMessageCompanion = function0;
        this.IsEnabledMessageCompanion = function3;
        this.ColorUtilsCompanion = function32;
        this.WakelockPlusApiCompanion = z2;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || getClass() != p0.getClass()) {
            return false;
        }
        DraggableElement draggableElement = (DraggableElement) p0;
        return Intrinsics.areEqual(this.ToggleMessage, draggableElement.ToggleMessage) && Intrinsics.areEqual(this.ColorUtils, draggableElement.ColorUtils) && this.Messages_gKt == draggableElement.Messages_gKt && this.FlutterError == draggableElement.FlutterError && Intrinsics.areEqual(this.IsEnabledMessage, draggableElement.IsEnabledMessage) && Intrinsics.areEqual(this.ToggleMessageCompanion, draggableElement.ToggleMessageCompanion) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, draggableElement.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.ColorUtilsCompanion, draggableElement.ColorUtilsCompanion) && this.WakelockPlusApiCompanion == draggableElement.WakelockPlusApiCompanion;
    }

    public final int hashCode() {
        int iHashCode = this.ToggleMessage.hashCode();
        int iHashCode2 = this.ColorUtils.hashCode();
        int iHashCode3 = this.Messages_gKt.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.FlutterError);
        MutableInteractionSource mutableInteractionSource = this.IsEnabledMessage;
        int iHashCode4 = mutableInteractionSource != null ? mutableInteractionSource.hashCode() : 0;
        int iHashCode5 = this.ToggleMessageCompanion.hashCode();
        return (((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iM) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + this.ColorUtilsCompanion.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.WakelockPlusApiCompanion);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new DraggableNode(this.ToggleMessage, this.ColorUtils, this.Messages_gKt, this.FlutterError, this.IsEnabledMessage, this.ToggleMessageCompanion, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.WakelockPlusApiCompanion);
    }
}
