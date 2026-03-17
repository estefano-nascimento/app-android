package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.foundation.interaction.DragInteraction;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.PointerInputModifierNode;
import androidx.compose.ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B«\u0001\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b\u00122\u0010\u0015\u001a.\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\t\u0012\u00070\u000f¢\u0006\u0002\b\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00130\r¢\u0006\u0002\b\u0014\u00122\u0010\u0017\u001a.\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\t\u0012\u00070\u0016¢\u0006\u0002\b\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00130\r¢\u0006\u0002\b\u0014\u0012\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0012¢\u0006\u0004\b\u001b\u0010\u001cJ9\u0010\u001f\u001a\u00020\u00122'\u0010\u0007\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u001d¢\u0006\u0002\b\u0014H¦@¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0012H\u0016¢\u0006\u0004\b!\u0010\u001cJ\u000f\u0010\"\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\"\u0010\u001cJ*\u0010&\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020#2\u0006\u0010\b\u001a\u00020$2\u0006\u0010\n\u001a\u00020%H\u0016ø\u0001\u0000¢\u0006\u0004\b&\u0010'J\u001c\u0010)\u001a\u00020\u0012*\u00020\u001e2\u0006\u0010\u0007\u001a\u00020(H¦@¢\u0006\u0004\b)\u0010*R \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010+R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\"\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b.\u0010+R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u0002000/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u0010\u001f\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010,\u001a\u00020\u00068\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u001f\u00106R\u0018\u0010\"\u001a\u0004\u0018\u00010\t8\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b)\u00107R\u0016\u00109\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00106RB\u0010!\u001a.\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\t\u0012\u00070\u000f¢\u0006\u0002\b\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00130\r¢\u0006\u0002\b\u00148\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u001b\u0010:RB\u00101\u001a.\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\t\u0012\u00070\u0016¢\u0006\u0002\b\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00130\r¢\u0006\u0002\b\u00148\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b&\u0010:R\u0014\u0010=\u001a\u00020;8'X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010<R\u001a\u0010B\u001a\u00020>8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b8\u0010AR\u0016\u0010?\u001a\u00020\u00068\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b!\u00106R\u001c\u00104\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b8\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b9\u0010-R\u0014\u00108\u001a\u00020C8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bB\u0010D\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/gestures/AbstractDraggableNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Lkotlin/Function1;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "", "p0", "p1", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "p2", "Lkotlin/Function0;", "p3", "Lkotlin/Function3;", "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/ParameterName;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "p4", "Landroidx/compose/ui/unit/Velocity;", "p5", "p6", "<init>", "(Lkotlin/jvm/functions/Function1;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Z)V", "ColorUtils", "()V", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/AbstractDragScope;", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ToggleMessageCompanion", "ToggleMessage", "Landroidx/compose/ui/input/pointer/PointerEvent;", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "Landroidx/compose/ui/unit/IntSize;", "IsEnabledMessage", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "Landroidx/compose/foundation/gestures/DragEvent$DragDelta;", "FlutterError", "(Landroidx/compose/foundation/gestures/AbstractDragScope;Landroidx/compose/foundation/gestures/DragEvent$DragDelta;)Ljava/lang/Object;", "Lkotlin/jvm/functions/Function1;", "WakelockPlusApiCompanion", "Lkotlin/jvm/functions/Function0;", "ColorUtilsCompanion", "Lkotlinx/coroutines/channels/Channel;", "Landroidx/compose/foundation/gestures/DragEvent;", "Messages_gKt", "Lkotlinx/coroutines/channels/Channel;", "Landroidx/compose/foundation/interaction/DragInteraction$Start;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/foundation/interaction/DragInteraction$Start;", "Z", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApi", "Lkotlin/jvm/functions/Function3;", "Landroidx/compose/foundation/gestures/PointerDirectionConfig;", "()Landroidx/compose/foundation/gestures/PointerDirectionConfig;", "ArtificialStackFrames", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "()Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "WakelockPlusApiCodec", "Landroidx/compose/ui/input/pointer/util/VelocityTracker;", "Landroidx/compose/ui/input/pointer/util/VelocityTracker;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class AbstractDraggableNode extends DelegatingNode implements PointerInputModifierNode, CompositionLocalConsumerModifierNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    Function3<? super CoroutineScope, ? super Offset, ? super Continuation<? super Unit>, ? extends Object> ToggleMessageCompanion;
    Function1<? super PointerInputChange, Boolean> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    MutableInteractionSource ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    Function3<? super CoroutineScope, ? super Velocity, ? super Continuation<? super Unit>, ? extends Object> Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    boolean WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    boolean WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    Function0<Boolean> WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private DragInteraction.Start IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private boolean WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Function1<PointerInputChange, Boolean> ColorUtils = new Function1<PointerInputChange, Boolean>() { // from class: androidx.compose.foundation.gestures.AbstractDraggableNode$_canDrag$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(PointerInputChange pointerInputChange) {
            return this.ColorUtils.ColorUtilsCompanion.invoke(pointerInputChange);
        }

        {
            super(1);
        }
    };

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Function0<Boolean> IsEnabledMessage = new Function0<Boolean>() { // from class: androidx.compose.foundation.gestures.AbstractDraggableNode$_startDragImmediately$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda0.invoke();
        }

        {
            super(0);
        }
    };

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final VelocityTracker WakelockPlusApiCompanionExternalSyntheticLambda1 = new VelocityTracker();

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final SuspendingPointerInputModifierNode WakelockPlusApiCodec = (SuspendingPointerInputModifierNode) ColorUtils(SuspendingPointerInputFilterKt.IsEnabledMessage(new AbstractDraggableNode$pointerInputNode$1(this, null)));

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Channel<DragEvent> FlutterError = ChannelKt.ColorUtilsCompanion(Integer.MAX_VALUE, null, 6);

    public abstract Object FlutterError(AbstractDragScope abstractDragScope, DragEvent.DragDelta dragDelta);

    public abstract PointerDirectionConfig IsEnabledMessage();

    public abstract Object IsEnabledMessageCompanion(Function2<? super AbstractDragScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation);

    /* JADX WARN: Removed duplicated region for block: B:34:0x00c4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object ColorUtilsCompanion(androidx.compose.foundation.gestures.AbstractDraggableNode r8, kotlinx.coroutines.CoroutineScope r9, androidx.compose.foundation.gestures.DragEvent.DragStarted r10, kotlin.coroutines.Continuation r11) {
        /*
            boolean r0 = r11 instanceof androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStart$1
            if (r0 == 0) goto L14
            r0 = r11
            androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStart$1 r0 = (androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStart$1) r0
            int r1 = r0.ColorUtilsCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r11 = r0.ColorUtilsCompanion
            int r11 = r11 + r2
            r0.ColorUtilsCompanion = r11
            goto L19
        L14:
            androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStart$1 r0 = new androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStart$1
            r0.<init>(r8, r11)
        L19:
            java.lang.Object r11 = r0.WakelockPlusApi
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtilsCompanion
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L5f
            if (r2 == r5) goto L4d
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lc5
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L39:
            java.lang.Object r8 = r0.ColorUtils
            androidx.compose.foundation.interaction.DragInteraction$Start r8 = (androidx.compose.foundation.interaction.DragInteraction.Start) r8
            java.lang.Object r9 = r0.IsEnabledMessage
            androidx.compose.foundation.gestures.DragEvent$DragStarted r9 = (androidx.compose.foundation.gestures.DragEvent.DragStarted) r9
            java.lang.Object r10 = r0.IsEnabledMessageCompanion
            kotlinx.coroutines.CoroutineScope r10 = (kotlinx.coroutines.CoroutineScope) r10
            java.lang.Object r2 = r0.FlutterError
            androidx.compose.foundation.gestures.AbstractDraggableNode r2 = (androidx.compose.foundation.gestures.AbstractDraggableNode) r2
            kotlin.ResultKt.throwOnFailure(r11)
            goto La2
        L4d:
            java.lang.Object r8 = r0.IsEnabledMessage
            r10 = r8
            androidx.compose.foundation.gestures.DragEvent$DragStarted r10 = (androidx.compose.foundation.gestures.DragEvent.DragStarted) r10
            java.lang.Object r8 = r0.IsEnabledMessageCompanion
            r9 = r8
            kotlinx.coroutines.CoroutineScope r9 = (kotlinx.coroutines.CoroutineScope) r9
            java.lang.Object r8 = r0.FlutterError
            androidx.compose.foundation.gestures.AbstractDraggableNode r8 = (androidx.compose.foundation.gestures.AbstractDraggableNode) r8
            kotlin.ResultKt.throwOnFailure(r11)
            goto L80
        L5f:
            kotlin.ResultKt.throwOnFailure(r11)
            androidx.compose.foundation.interaction.DragInteraction$Start r11 = r8.IsEnabledMessageCompanion
            if (r11 == 0) goto L80
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r8.ToggleMessage
            if (r2 == 0) goto L80
            androidx.compose.foundation.interaction.DragInteraction$Cancel r6 = new androidx.compose.foundation.interaction.DragInteraction$Cancel
            r6.<init>(r11)
            androidx.compose.foundation.interaction.Interaction r6 = (androidx.compose.foundation.interaction.Interaction) r6
            r0.FlutterError = r8
            r0.IsEnabledMessageCompanion = r9
            r0.IsEnabledMessage = r10
            r0.ColorUtilsCompanion = r5
            java.lang.Object r11 = r2.IsEnabledMessage(r6, r0)
            if (r11 != r1) goto L80
            return r1
        L80:
            androidx.compose.foundation.interaction.DragInteraction$Start r11 = new androidx.compose.foundation.interaction.DragInteraction$Start
            r11.<init>()
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r8.ToggleMessage
            if (r2 == 0) goto La7
            r5 = r11
            androidx.compose.foundation.interaction.Interaction r5 = (androidx.compose.foundation.interaction.Interaction) r5
            r0.FlutterError = r8
            r0.IsEnabledMessageCompanion = r9
            r0.IsEnabledMessage = r10
            r0.ColorUtils = r11
            r0.ColorUtilsCompanion = r4
            java.lang.Object r2 = r2.IsEnabledMessage(r5, r0)
            if (r2 != r1) goto L9d
            return r1
        L9d:
            r2 = r8
            r8 = r11
            r7 = r10
            r10 = r9
            r9 = r7
        La2:
            r11 = r8
            r8 = r2
            r7 = r10
            r10 = r9
            r9 = r7
        La7:
            r8.IsEnabledMessageCompanion = r11
            kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r8 = r8.ToggleMessageCompanion
            long r10 = r10.getColorUtilsCompanion()
            androidx.compose.ui.geometry.Offset r10 = androidx.compose.ui.geometry.Offset.ColorUtilsCompanion(r10)
            r11 = 0
            r0.FlutterError = r11
            r0.IsEnabledMessageCompanion = r11
            r0.IsEnabledMessage = r11
            r0.ColorUtils = r11
            r0.ColorUtilsCompanion = r3
            java.lang.Object r8 = r8.invoke(r9, r10, r0)
            if (r8 != r1) goto Lc5
            return r1
        Lc5:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractDraggableNode.ColorUtilsCompanion(androidx.compose.foundation.gestures.AbstractDraggableNode, kotlinx.coroutines.CoroutineScope, androidx.compose.foundation.gestures.DragEvent$DragStarted, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object IsEnabledMessage(androidx.compose.foundation.gestures.AbstractDraggableNode r8, kotlinx.coroutines.CoroutineScope r9, androidx.compose.foundation.gestures.DragEvent.DragStopped r10, kotlin.coroutines.Continuation r11) {
        /*
            boolean r0 = r11 instanceof androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStop$1
            if (r0 == 0) goto L14
            r0 = r11
            androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStop$1 r0 = (androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStop$1) r0
            int r1 = r0.ColorUtilsCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r11 = r0.ColorUtilsCompanion
            int r11 = r11 + r2
            r0.ColorUtilsCompanion = r11
            goto L19
        L14:
            androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStop$1 r0 = new androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStop$1
            r0.<init>(r8, r11)
        L19:
            java.lang.Object r11 = r0.IsEnabledMessageCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtilsCompanion
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L49
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            kotlin.ResultKt.throwOnFailure(r11)
            goto L85
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            java.lang.Object r8 = r0.FlutterError
            androidx.compose.foundation.gestures.DragEvent$DragStopped r8 = (androidx.compose.foundation.gestures.DragEvent.DragStopped) r8
            java.lang.Object r9 = r0.IsEnabledMessage
            kotlinx.coroutines.CoroutineScope r9 = (kotlinx.coroutines.CoroutineScope) r9
            java.lang.Object r10 = r0.ColorUtils
            androidx.compose.foundation.gestures.AbstractDraggableNode r10 = (androidx.compose.foundation.gestures.AbstractDraggableNode) r10
            kotlin.ResultKt.throwOnFailure(r11)
            r7 = r10
            r10 = r8
            r8 = r7
            goto L6a
        L49:
            kotlin.ResultKt.throwOnFailure(r11)
            androidx.compose.foundation.interaction.DragInteraction$Start r11 = r8.IsEnabledMessageCompanion
            if (r11 == 0) goto L6c
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r8.ToggleMessage
            if (r2 == 0) goto L6a
            androidx.compose.foundation.interaction.DragInteraction$Stop r6 = new androidx.compose.foundation.interaction.DragInteraction$Stop
            r6.<init>(r11)
            androidx.compose.foundation.interaction.Interaction r6 = (androidx.compose.foundation.interaction.Interaction) r6
            r0.ColorUtils = r8
            r0.IsEnabledMessage = r9
            r0.FlutterError = r10
            r0.ColorUtilsCompanion = r4
            java.lang.Object r11 = r2.IsEnabledMessage(r6, r0)
            if (r11 != r1) goto L6a
            return r1
        L6a:
            r8.IsEnabledMessageCompanion = r5
        L6c:
            kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super androidx.compose.ui.unit.Velocity, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r8 = r8.Messages_gKt
            long r10 = r10.getColorUtils()
            androidx.compose.ui.unit.Velocity r10 = androidx.compose.ui.unit.Velocity.FlutterError(r10)
            r0.ColorUtils = r5
            r0.IsEnabledMessage = r5
            r0.FlutterError = r5
            r0.ColorUtilsCompanion = r3
            java.lang.Object r8 = r8.invoke(r9, r10, r0)
            if (r8 != r1) goto L85
            return r1
        L85:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractDraggableNode.IsEnabledMessage(androidx.compose.foundation.gestures.AbstractDraggableNode, kotlinx.coroutines.CoroutineScope, androidx.compose.foundation.gestures.DragEvent$DragStopped, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object IsEnabledMessage(androidx.compose.foundation.gestures.AbstractDraggableNode r9, kotlinx.coroutines.CoroutineScope r10, kotlin.coroutines.Continuation r11) {
        /*
            boolean r0 = r11 instanceof androidx.compose.foundation.gestures.AbstractDraggableNode$processDragCancel$1
            if (r0 == 0) goto L14
            r0 = r11
            androidx.compose.foundation.gestures.AbstractDraggableNode$processDragCancel$1 r0 = (androidx.compose.foundation.gestures.AbstractDraggableNode$processDragCancel$1) r0
            int r1 = r0.ColorUtilsCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r11 = r0.ColorUtilsCompanion
            int r11 = r11 + r2
            r0.ColorUtilsCompanion = r11
            goto L19
        L14:
            androidx.compose.foundation.gestures.AbstractDraggableNode$processDragCancel$1 r0 = new androidx.compose.foundation.gestures.AbstractDraggableNode$processDragCancel$1
            r0.<init>(r9, r11)
        L19:
            java.lang.Object r11 = r0.IsEnabledMessageCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtilsCompanion
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L45
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            kotlin.ResultKt.throwOnFailure(r11)
            goto L7f
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L36:
            java.lang.Object r9 = r0.ColorUtils
            kotlinx.coroutines.CoroutineScope r9 = (kotlinx.coroutines.CoroutineScope) r9
            java.lang.Object r10 = r0.IsEnabledMessage
            androidx.compose.foundation.gestures.AbstractDraggableNode r10 = (androidx.compose.foundation.gestures.AbstractDraggableNode) r10
            kotlin.ResultKt.throwOnFailure(r11)
            r8 = r10
            r10 = r9
            r9 = r8
            goto L64
        L45:
            kotlin.ResultKt.throwOnFailure(r11)
            androidx.compose.foundation.interaction.DragInteraction$Start r11 = r9.IsEnabledMessageCompanion
            if (r11 == 0) goto L66
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r9.ToggleMessage
            if (r2 == 0) goto L64
            androidx.compose.foundation.interaction.DragInteraction$Cancel r6 = new androidx.compose.foundation.interaction.DragInteraction$Cancel
            r6.<init>(r11)
            androidx.compose.foundation.interaction.Interaction r6 = (androidx.compose.foundation.interaction.Interaction) r6
            r0.IsEnabledMessage = r9
            r0.ColorUtils = r10
            r0.ColorUtilsCompanion = r4
            java.lang.Object r11 = r2.IsEnabledMessage(r6, r0)
            if (r11 != r1) goto L64
            return r1
        L64:
            r9.IsEnabledMessageCompanion = r5
        L66:
            kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super androidx.compose.ui.unit.Velocity, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r9 = r9.Messages_gKt
            androidx.compose.ui.unit.Velocity$Companion r11 = androidx.compose.ui.unit.Velocity.INSTANCE
            long r6 = androidx.compose.ui.unit.Velocity.Companion.FlutterError()
            androidx.compose.ui.unit.Velocity r11 = androidx.compose.ui.unit.Velocity.FlutterError(r6)
            r0.IsEnabledMessage = r5
            r0.ColorUtils = r5
            r0.ColorUtilsCompanion = r3
            java.lang.Object r9 = r9.invoke(r10, r11, r0)
            if (r9 != r1) goto L7f
            return r1
        L7f:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractDraggableNode.IsEnabledMessage(androidx.compose.foundation.gestures.AbstractDraggableNode, kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final /* synthetic */ void ToggleMessage(AbstractDraggableNode abstractDraggableNode) {
        abstractDraggableNode.WakelockPlusApi = true;
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(abstractDraggableNode.CoroutineDebuggingKt(), null, null, new AbstractDraggableNode$startListeningForEvents$1(abstractDraggableNode, null), 3, null);
    }

    public AbstractDraggableNode(Function1<? super PointerInputChange, Boolean> function1, boolean z, MutableInteractionSource mutableInteractionSource, Function0<Boolean> function0, Function3<? super CoroutineScope, ? super Offset, ? super Continuation<? super Unit>, ? extends Object> function3, Function3<? super CoroutineScope, ? super Velocity, ? super Continuation<? super Unit>, ? extends Object> function32, boolean z2) {
        this.ColorUtilsCompanion = function1;
        this.WakelockPlusApiCompanion = z;
        this.ToggleMessage = mutableInteractionSource;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = function0;
        this.ToggleMessageCompanion = function3;
        this.Messages_gKt = function32;
        this.WakelockPlusApiCompanioncodec2 = z2;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void ToggleMessage() {
        this.WakelockPlusApi = false;
        ColorUtils();
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public void IsEnabledMessage(PointerEvent p0, PointerEventPass p1, long p2) {
        this.WakelockPlusApiCodec.IsEnabledMessage(p0, p1, p2);
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public void ToggleMessageCompanion() {
        this.WakelockPlusApiCodec.ToggleMessageCompanion();
    }

    public final void ColorUtils() {
        DragInteraction.Start start = this.IsEnabledMessageCompanion;
        if (start != null) {
            MutableInteractionSource mutableInteractionSource = this.ToggleMessage;
            if (mutableInteractionSource != null) {
                mutableInteractionSource.FlutterError(new DragInteraction.Cancel(start));
            }
            this.IsEnabledMessageCompanion = null;
        }
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public /* synthetic */ boolean WakelockPlusApi() {
        return PointerInputModifierNode.CC.ColorUtils();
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

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from getter */
    public final SuspendingPointerInputModifierNode getWakelockPlusApiCodec() {
        return this.WakelockPlusApiCodec;
    }
}
