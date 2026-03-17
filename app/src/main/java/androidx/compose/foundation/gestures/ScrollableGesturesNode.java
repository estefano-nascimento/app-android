package androidx.compose.foundation.gestures;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0011\u001a\u00020\u000e8\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u00128\u0006¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0013\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0017\u0010\u000f\u001a\u00020\b8\u0007¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u000f\u0010\u001cR@\u0010&\u001a.\b\u0001\u0012\u0004\u0012\u00020\u001e\u0012\t\u0012\u00070\u001f¢\u0006\u0002\b \u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!\u0012\u0006\u0012\u0004\u0018\u00010#0\u001d¢\u0006\u0002\b$8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010%R\u0014\u0010\u001a\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010\u0017\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u0019\u0010*R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060+8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010,"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableGesturesNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/foundation/gestures/ScrollingLogic;", "p0", "Landroidx/compose/foundation/gestures/Orientation;", "p1", "", "p2", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "p3", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "p4", "<init>", "(Landroidx/compose/foundation/gestures/ScrollingLogic;Landroidx/compose/foundation/gestures/Orientation;ZLandroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;Landroidx/compose/foundation/interaction/MutableInteractionSource;)V", "Landroidx/compose/foundation/gestures/DraggableNode;", "ColorUtils", "Landroidx/compose/foundation/gestures/DraggableNode;", "ColorUtilsCompanion", "Landroidx/compose/foundation/gestures/ScrollDraggableState;", "IsEnabledMessageCompanion", "Landroidx/compose/foundation/gestures/ScrollDraggableState;", "FlutterError", "Z", "WakelockPlusApiCompanion", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "IsEnabledMessage", "ToggleMessage", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "()Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "Lkotlin/Function3;", "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/compose/ui/unit/Velocity;", "Lkotlin/ParameterName;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function3;", "WakelockPlusApi", "Landroidx/compose/foundation/gestures/Orientation;", "Messages_gKt", "Landroidx/compose/foundation/gestures/ScrollingLogic;", "()Landroidx/compose/foundation/gestures/ScrollingLogic;", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ScrollableGesturesNode extends DelegatingNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final DraggableNode ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final Function3<CoroutineScope, Velocity, Continuation<? super Unit>, Object> WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final Function0<Boolean> Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final ScrollDraggableState FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final ScrollingLogic WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final NestedScrollDispatcher ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Orientation ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final MutableInteractionSource IsEnabledMessage;

    public ScrollableGesturesNode(ScrollingLogic scrollingLogic, Orientation orientation, boolean z, NestedScrollDispatcher nestedScrollDispatcher, MutableInteractionSource mutableInteractionSource) {
        this.WakelockPlusApiCompanion = scrollingLogic;
        this.ToggleMessage = orientation;
        this.IsEnabledMessageCompanion = z;
        this.ColorUtils = nestedScrollDispatcher;
        this.IsEnabledMessage = mutableInteractionSource;
        ColorUtils(new MouseWheelScrollNode(scrollingLogic));
        ScrollDraggableState scrollDraggableState = new ScrollDraggableState(scrollingLogic);
        this.FlutterError = scrollDraggableState;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: androidx.compose.foundation.gestures.ScrollableGesturesNode$startDragImmediately$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                OverscrollEffect overscrollEffect;
                ScrollingLogic wakelockPlusApiCompanion = this.ColorUtils.getWakelockPlusApiCompanion();
                return Boolean.valueOf(wakelockPlusApiCompanion.WakelockPlusApi.ToggleMessage() || wakelockPlusApiCompanion.FlutterError.getIsEnabledMessage().booleanValue() || ((overscrollEffect = wakelockPlusApiCompanion.ColorUtilsCompanion) != null && overscrollEffect.ColorUtilsCompanion()));
            }

            {
                super(0);
            }
        };
        this.Messages_gKt = function0;
        ScrollableGesturesNode$onDragStopped$1 scrollableGesturesNode$onDragStopped$1 = new ScrollableGesturesNode$onDragStopped$1(this, null);
        this.WakelockPlusApi = scrollableGesturesNode$onDragStopped$1;
        this.ColorUtilsCompanion = (DraggableNode) ColorUtils(new DraggableNode(scrollDraggableState, ScrollableKt.ColorUtils, orientation, z, mutableInteractionSource, function0, ScrollableKt.ColorUtilsCompanion, scrollableGesturesNode$onDragStopped$1, false));
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final ScrollingLogic getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final NestedScrollDispatcher getColorUtils() {
        return this.ColorUtils;
    }
}
