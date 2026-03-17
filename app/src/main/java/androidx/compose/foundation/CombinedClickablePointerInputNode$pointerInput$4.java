package androidx.compose.foundation;

import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.ui.geometry.Offset;
import com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@"}, d2 = {"Landroidx/compose/foundation/gestures/PressGestureScope;", "Landroidx/compose/ui/geometry/Offset;", "offset", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Clickable.kt", FlutterError = "androidx.compose.foundation.CombinedClickablePointerInputNode$pointerInput$4", IsEnabledMessage = {}, IsEnabledMessageCompanion = {AnalyticsListener.EVENT_PLAYER_RELEASED}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class CombinedClickablePointerInputNode$pointerInput$4 extends SuspendLambda implements Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object ColorUtils;
    int ColorUtilsCompanion;
    /* synthetic */ long FlutterError;
    final /* synthetic */ CombinedClickablePointerInputNode IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ColorUtilsCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PressGestureScope pressGestureScope = (PressGestureScope) this.ColorUtils;
            long j = this.FlutterError;
            if (((AbstractClickablePointerInputNode) this.IsEnabledMessage).FlutterError) {
                this.ColorUtilsCompanion = 1;
                if (this.IsEnabledMessage.ColorUtils(pressGestureScope, j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(PressGestureScope pressGestureScope, Offset offset, Continuation<? super Unit> continuation) {
        long j = offset.ColorUtils;
        CombinedClickablePointerInputNode$pointerInput$4 combinedClickablePointerInputNode$pointerInput$4 = new CombinedClickablePointerInputNode$pointerInput$4(this.IsEnabledMessage, continuation);
        combinedClickablePointerInputNode$pointerInput$4.ColorUtils = pressGestureScope;
        combinedClickablePointerInputNode$pointerInput$4.FlutterError = j;
        return combinedClickablePointerInputNode$pointerInput$4.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CombinedClickablePointerInputNode$pointerInput$4(CombinedClickablePointerInputNode combinedClickablePointerInputNode, Continuation<? super CombinedClickablePointerInputNode$pointerInput$4> continuation) {
        super(3, continuation);
        this.IsEnabledMessage = combinedClickablePointerInputNode;
    }
}
