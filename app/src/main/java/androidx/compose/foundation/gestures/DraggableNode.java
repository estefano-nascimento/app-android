package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B»\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\r\u00122\u0010\u0017\u001a.\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\t\u0012\u00070\u0011¢\u0006\u0002\b\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u000f¢\u0006\u0002\b\u0016\u00122\u0010\u0019\u001a.\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\t\u0012\u00070\u0018¢\u0006\u0002\b\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u000f¢\u0006\u0002\b\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ9\u0010\u001f\u001a\u00020\u00142'\u0010\u0003\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u001d¢\u0006\u0002\b\u0016H\u0096@¢\u0006\u0004\b\u001f\u0010 JÁ\u0001\u0010!\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\r22\u0010\u0017\u001a.\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\t\u0012\u00070\u0011¢\u0006\u0002\b\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u000f¢\u0006\u0002\b\u001622\u0010\u0019\u001a.\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\t\u0012\u00070\u0018¢\u0006\u0002\b\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u000f¢\u0006\u0002\b\u00162\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\u001cJ\u001c\u0010#\u001a\u00020\u0014*\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\"H\u0096@¢\u0006\u0004\b#\u0010$R\u0014\u0010\u001f\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020(8\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010#\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u00102\u001a\u00020.8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b+\u00101R\u0016\u0010!\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b3\u00104"}, d2 = {"Landroidx/compose/foundation/gestures/DraggableNode;", "Landroidx/compose/foundation/gestures/AbstractDraggableNode;", "Landroidx/compose/foundation/gestures/DraggableState;", "p0", "Lkotlin/Function1;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "", "p1", "Landroidx/compose/foundation/gestures/Orientation;", "p2", "p3", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "p4", "Lkotlin/Function0;", "p5", "Lkotlin/Function3;", "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/ParameterName;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "p6", "Landroidx/compose/ui/unit/Velocity;", "p7", "p8", "<init>", "(Landroidx/compose/foundation/gestures/DraggableState;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/gestures/Orientation;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Z)V", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/AbstractDragScope;", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ColorUtilsCompanion", "Landroidx/compose/foundation/gestures/DragEvent$DragDelta;", "FlutterError", "(Landroidx/compose/foundation/gestures/AbstractDragScope;Landroidx/compose/foundation/gestures/DragEvent$DragDelta;)Ljava/lang/Object;", "Landroidx/compose/foundation/gestures/DraggableNode$abstractDragScope$1;", "ToggleMessage", "Landroidx/compose/foundation/gestures/DraggableNode$abstractDragScope$1;", "Landroidx/compose/foundation/gestures/DragScope;", "Messages_gKt", "Landroidx/compose/foundation/gestures/DragScope;", "IsEnabledMessage", "WakelockPlusApiCompanion", "Landroidx/compose/foundation/gestures/Orientation;", "Landroidx/compose/foundation/gestures/PointerDirectionConfig;", "WakelockPlusApiCodec", "Landroidx/compose/foundation/gestures/PointerDirectionConfig;", "()Landroidx/compose/foundation/gestures/PointerDirectionConfig;", "ColorUtils", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/foundation/gestures/DraggableState;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DraggableNode extends AbstractDraggableNode {

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    DragScope IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final DraggableNode$abstractDragScope$1 IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final PointerDirectionConfig ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private Orientation FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private DraggableState ColorUtilsCompanion;

    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.compose.foundation.gestures.DraggableNode$abstractDragScope$1] */
    public DraggableNode(DraggableState draggableState, Function1<? super PointerInputChange, Boolean> function1, Orientation orientation, boolean z, MutableInteractionSource mutableInteractionSource, Function0<Boolean> function0, Function3<? super CoroutineScope, ? super Offset, ? super Continuation<? super Unit>, ? extends Object> function3, Function3<? super CoroutineScope, ? super Velocity, ? super Continuation<? super Unit>, ? extends Object> function32, boolean z2) {
        super(function1, z, mutableInteractionSource, function0, function3, function32, z2);
        this.ColorUtilsCompanion = draggableState;
        this.FlutterError = orientation;
        this.IsEnabledMessage = DraggableKt.ColorUtilsCompanion;
        this.IsEnabledMessageCompanion = new AbstractDragScope() { // from class: androidx.compose.foundation.gestures.DraggableNode$abstractDragScope$1
            @Override // androidx.compose.foundation.gestures.AbstractDragScope
            public final void ColorUtilsCompanion(long p0) {
                this.ColorUtils.IsEnabledMessage.ColorUtils(DraggableKt.IsEnabledMessageCompanion(p0, this.ColorUtils.FlutterError));
            }
        };
        this.ColorUtils = DragGestureDetectorKt.ColorUtils(this.FlutterError);
    }

    @Override // androidx.compose.foundation.gestures.AbstractDraggableNode
    public final Object IsEnabledMessageCompanion(Function2<? super AbstractDragScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(MutatePriority.UserInput, new DraggableNode$drag$2(this, function2, null), continuation);
        return objColorUtilsCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objColorUtilsCompanion : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.gestures.AbstractDraggableNode
    public final Object FlutterError(AbstractDragScope abstractDragScope, DragEvent.DragDelta dragDelta) {
        abstractDragScope.ColorUtilsCompanion(dragDelta.getFlutterError());
        return Unit.INSTANCE;
    }

    public final void ColorUtilsCompanion(DraggableState p0, Function1<? super PointerInputChange, Boolean> p1, Orientation p2, boolean p3, MutableInteractionSource p4, Function0<Boolean> p5, Function3<? super CoroutineScope, ? super Offset, ? super Continuation<? super Unit>, ? extends Object> p6, Function3<? super CoroutineScope, ? super Velocity, ? super Continuation<? super Unit>, ? extends Object> p7, boolean p8) {
        boolean z;
        boolean z2 = true;
        if (Intrinsics.areEqual(this.ColorUtilsCompanion, p0)) {
            z = false;
        } else {
            this.ColorUtilsCompanion = p0;
            z = true;
        }
        ((AbstractDraggableNode) this).ColorUtilsCompanion = p1;
        if (this.FlutterError != p2) {
            this.FlutterError = p2;
            z = true;
        }
        if (((AbstractDraggableNode) this).WakelockPlusApiCompanion != p3) {
            ((AbstractDraggableNode) this).WakelockPlusApiCompanion = p3;
            if (!p3) {
                ColorUtils();
            }
        } else {
            z2 = z;
        }
        if (!Intrinsics.areEqual(((AbstractDraggableNode) this).ToggleMessage, p4)) {
            ColorUtils();
            ((AbstractDraggableNode) this).ToggleMessage = p4;
        }
        ((AbstractDraggableNode) this).WakelockPlusApiCompanionExternalSyntheticLambda0 = p5;
        ((AbstractDraggableNode) this).ToggleMessageCompanion = p6;
        ((AbstractDraggableNode) this).Messages_gKt = p7;
        if (((AbstractDraggableNode) this).WakelockPlusApiCompanioncodec2 != p8) {
            ((AbstractDraggableNode) this).WakelockPlusApiCompanioncodec2 = p8;
        } else if (!z2) {
            return;
        }
        getWakelockPlusApiCodec().FlutterError();
    }

    @Override // androidx.compose.foundation.gestures.AbstractDraggableNode
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final PointerDirectionConfig getColorUtils() {
        return this.ColorUtils;
    }
}
