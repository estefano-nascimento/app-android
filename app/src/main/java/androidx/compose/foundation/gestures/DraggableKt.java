package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.input.pointer.util.VelocityTrackerKt;
import androidx.compose.ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001aG\u0010\u0005\u001a\u00020\u000b*\u00020\t2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00002\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00020\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u000f\"\u0014\u0010\u0005\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Lkotlin/Function1;", "", "", "p0", "Landroidx/compose/foundation/gestures/DraggableState;", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/DraggableState;", "ColorUtils", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;)Landroidx/compose/foundation/gestures/DraggableState;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "", "Landroidx/compose/ui/input/pointer/PointerId;", "p1", "p2", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Lkotlin/jvm/functions/Function1;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/gestures/DragScope;", "ColorUtilsCompanion", "Landroidx/compose/foundation/gestures/DragScope;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DraggableKt {
    private static final DragScope ColorUtilsCompanion = new DragScope() { // from class: androidx.compose.foundation.gestures.DraggableKt$NoOpDragScope$1
        @Override // androidx.compose.foundation.gestures.DragScope
        public final void ColorUtils(float p0) {
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:36:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b4 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x01f0 -> B:76:0x0250). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0235 -> B:71:0x023e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x0276 -> B:38:0x0165). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object FlutterError(androidx.compose.ui.input.pointer.AwaitPointerEventScope r21, kotlin.jvm.functions.Function1 r22, kotlin.jvm.functions.Function0 r23, androidx.compose.ui.input.pointer.util.VelocityTracker r24, androidx.compose.foundation.gestures.PointerDirectionConfig r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instruction units count: 674
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DraggableKt.FlutterError(androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.ui.input.pointer.util.VelocityTracker, androidx.compose.foundation.gestures.PointerDirectionConfig, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final DraggableState IsEnabledMessageCompanion(Function1<? super Float, Unit> function1) {
        return new DefaultDraggableState(function1);
    }

    public static final DraggableState ColorUtils(Function1<? super Float, Unit> function1, Composer composer) {
        composer.IsEnabledMessage(-183245213);
        final State stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(function1, composer, 0);
        composer.IsEnabledMessage(-492369756);
        DefaultDraggableState defaultDraggableStateICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (defaultDraggableStateICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            defaultDraggableStateICustomTabsCallback_Parcel = new DefaultDraggableState(new Function1<Float, Unit>() { // from class: androidx.compose.foundation.gestures.DraggableKt$rememberDraggableState$1$1
                public final void FlutterError(float f) {
                    stateIsEnabledMessageCompanion.getIsEnabledMessage().invoke(Float.valueOf(f));
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Float f) {
                    FlutterError(f.floatValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }
            });
            composer.FlutterError(defaultDraggableStateICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        DraggableState draggableState = (DraggableState) defaultDraggableStateICustomTabsCallback_Parcel;
        composer.Messages_gKt();
        return draggableState;
    }

    public static /* synthetic */ Modifier IsEnabledMessageCompanion(Modifier modifier, DraggableState draggableState, Orientation orientation, boolean z, MutableInteractionSource mutableInteractionSource, boolean z2, Function3 function3, Function3 function32, boolean z3, int i) {
        boolean z4 = (i & 4) != 0 ? true : z;
        MutableInteractionSource mutableInteractionSource2 = (i & 8) != 0 ? null : mutableInteractionSource;
        final boolean z5 = (i & 16) != 0 ? false : z2;
        return modifier.FlutterError(new DraggableElement(draggableState, new Function1<PointerInputChange, Boolean>() { // from class: androidx.compose.foundation.gestures.DraggableKt$draggable$3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PointerInputChange pointerInputChange) {
                return Boolean.TRUE;
            }
        }, orientation, z4, mutableInteractionSource2, new Function0<Boolean>() { // from class: androidx.compose.foundation.gestures.DraggableKt$draggable$4
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(z5);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        }, (i & 32) != 0 ? new DraggableKt$draggable$1(null) : function3, new DraggableKt$draggable$5((i & 64) != 0 ? new DraggableKt$draggable$2(null) : function32, orientation, null), (i & 128) != 0 ? false : z3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00fa, code lost:
    
        if (r3.invoke(r14).booleanValue() != false) goto L47;
     */
    /* JADX WARN: Path cross not found for [B:45:0x00f0, B:35:0x00c8], limit reached: 69 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x008b -> B:24:0x0091). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object IsEnabledMessageCompanion(androidx.compose.ui.input.pointer.AwaitPointerEventScope r18, kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> r19, long r20, kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.pointer.PointerInputChange, kotlin.Unit> r22, kotlin.coroutines.Continuation<? super java.lang.Boolean> r23) {
        /*
            Method dump skipped, instruction units count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DraggableKt.IsEnabledMessageCompanion(androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.jvm.functions.Function1, long, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final /* synthetic */ Object ColorUtils(AwaitPointerEventScope awaitPointerEventScope, PointerInputChange pointerInputChange, long j, final VelocityTracker velocityTracker, final SendChannel sendChannel, final boolean z, Function1 function1, Continuation continuation) {
        sendChannel.ColorUtilsCompanion(new DragEvent.DragStarted(Offset.ColorUtilsCompanion(pointerInputChange.getIsEnabledMessage(), OffsetKt.ColorUtils(Offset.ToggleMessage(j) * Math.signum(Offset.ToggleMessage(pointerInputChange.getIsEnabledMessage())), Offset.Messages_gKt(j) * Math.signum(Offset.Messages_gKt(pointerInputChange.getIsEnabledMessage())))), null));
        sendChannel.ColorUtilsCompanion(new DragEvent.DragDelta(z ? Offset.IsEnabledMessageCompanion(j, -1.0f) : j, null));
        return IsEnabledMessageCompanion(awaitPointerEventScope, function1, pointerInputChange.getColorUtils(), new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.gestures.DraggableKt$awaitDrag$2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(PointerInputChange pointerInputChange2) {
                ColorUtils(pointerInputChange2);
                return Unit.INSTANCE;
            }

            public final void ColorUtils(PointerInputChange pointerInputChange2) {
                VelocityTrackerKt.IsEnabledMessage(velocityTracker, pointerInputChange2);
                if (PointerEventKt.IsEnabledMessage(pointerInputChange2)) {
                    return;
                }
                long jWakelockPlusApiCompanion = PointerEventKt.WakelockPlusApiCompanion(pointerInputChange2);
                pointerInputChange2.ColorUtilsCompanion.ColorUtils = true;
                pointerInputChange2.ColorUtilsCompanion.IsEnabledMessageCompanion = true;
                SendChannel<DragEvent> sendChannel2 = sendChannel;
                if (z) {
                    jWakelockPlusApiCompanion = Offset.IsEnabledMessageCompanion(jWakelockPlusApiCompanion, -1.0f);
                }
                sendChannel2.ColorUtilsCompanion(new DragEvent.DragDelta(jWakelockPlusApiCompanion, null));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        }, continuation);
    }

    public static final /* synthetic */ float IsEnabledMessageCompanion(long j, Orientation orientation) {
        return orientation == Orientation.Vertical ? Offset.Messages_gKt(j) : Offset.ToggleMessage(j);
    }

    public static final /* synthetic */ float FlutterError(long j, Orientation orientation) {
        return orientation == Orientation.Vertical ? Velocity.IsEnabledMessage(j) : Velocity.IsEnabledMessageCompanion(j);
    }
}
