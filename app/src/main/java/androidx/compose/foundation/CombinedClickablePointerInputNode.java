package androidx.compose.foundation;

import androidx.compose.foundation.AbstractClickableNode;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJK\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0014\u0010\u0012\u001a\u00020\u0007*\u00020\u0011H\u0094@¢\u0006\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u001e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014"}, d2 = {"Landroidx/compose/foundation/CombinedClickablePointerInputNode;", "Landroidx/compose/foundation/AbstractClickablePointerInputNode;", "", "p0", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "p1", "Lkotlin/Function0;", "", "p2", "Landroidx/compose/foundation/AbstractClickableNode$InteractionData;", "p3", "p4", "p5", "<init>", "(ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/AbstractClickableNode$InteractionData;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "FlutterError", "(ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "ColorUtils", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/jvm/functions/Function0;", "IsEnabledMessageCompanion", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class CombinedClickablePointerInputNode extends AbstractClickablePointerInputNode {
    private Function0<Unit> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Function0<Unit> ColorUtilsCompanion;

    public CombinedClickablePointerInputNode(boolean z, MutableInteractionSource mutableInteractionSource, Function0<Unit> function0, AbstractClickableNode.InteractionData interactionData, Function0<Unit> function02, Function0<Unit> function03) {
        super(z, mutableInteractionSource, function0, interactionData, null);
        this.ColorUtilsCompanion = function02;
        this.ColorUtils = function03;
    }

    @Override // androidx.compose.foundation.AbstractClickablePointerInputNode
    protected final Object ColorUtils(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        AbstractClickableNode.InteractionData interactionDataColorUtils = getIsEnabledMessage();
        long jIsEnabledMessage = IntSizeKt.IsEnabledMessage(pointerInputScope.getIsEnabledMessageCompanion());
        interactionDataColorUtils.ColorUtils = OffsetKt.ColorUtils(IntOffset.ColorUtilsCompanion(jIsEnabledMessage), IntOffset.ToggleMessageCompanion(jIsEnabledMessage));
        Object objIsEnabledMessageCompanion = TapGestureDetectorKt.IsEnabledMessageCompanion(pointerInputScope, (!((AbstractClickablePointerInputNode) this).FlutterError || this.ColorUtils == null) ? null : new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.CombinedClickablePointerInputNode$pointerInput$2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Offset offset) {
                IsEnabledMessageCompanion(offset.ColorUtils);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(long j) {
                Function0 function0 = this.ColorUtils.ColorUtils;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            {
                super(1);
            }
        }, (!((AbstractClickablePointerInputNode) this).FlutterError || this.ColorUtilsCompanion == null) ? null : new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.CombinedClickablePointerInputNode$pointerInput$3
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Offset offset) {
                IsEnabledMessageCompanion(offset.ColorUtils);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(long j) {
                Function0 function0 = this.FlutterError.ColorUtilsCompanion;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            {
                super(1);
            }
        }, new CombinedClickablePointerInputNode$pointerInput$4(this, null), new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.CombinedClickablePointerInputNode$pointerInput$5
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Offset offset) {
                IsEnabledMessage(offset.ColorUtils);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(long j) {
                if (((AbstractClickablePointerInputNode) this.IsEnabledMessageCompanion).FlutterError) {
                    ((AbstractClickablePointerInputNode) this.IsEnabledMessageCompanion).ColorUtilsCompanion.invoke();
                }
            }

            {
                super(1);
            }
        }, continuation);
        return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : Unit.INSTANCE;
    }

    public final void FlutterError(boolean p0, MutableInteractionSource p1, Function0<Unit> p2, Function0<Unit> p3, Function0<Unit> p4) {
        boolean z;
        ((AbstractClickablePointerInputNode) this).ColorUtilsCompanion = p2;
        IsEnabledMessage(p1);
        if (((AbstractClickablePointerInputNode) this).FlutterError != p0) {
            ((AbstractClickablePointerInputNode) this).FlutterError = p0;
            z = true;
        } else {
            z = false;
        }
        if ((this.ColorUtilsCompanion == null) != (p3 == null)) {
            z = true;
        }
        this.ColorUtilsCompanion = p3;
        boolean z2 = (this.ColorUtils == null) == (p4 == null) ? z : true;
        this.ColorUtils = p4;
        if (z2) {
            ColorUtilsCompanion();
        }
    }
}
