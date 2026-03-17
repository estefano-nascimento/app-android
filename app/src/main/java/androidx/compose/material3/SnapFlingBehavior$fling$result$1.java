package androidx.compose.material3;

import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.gestures.ScrollScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Landroidx/compose/material3/AnimationResult;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SnapFlingBehavior.kt", FlutterError = "androidx.compose.material3.SnapFlingBehavior$fling$result$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {97, 99}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class SnapFlingBehavior$fling$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AnimationResult<Float, AnimationVector1D>>, Object> {
    final /* synthetic */ SnapFlingBehavior ColorUtils;
    int FlutterError;
    final /* synthetic */ ScrollScope IsEnabledMessage;
    final /* synthetic */ float IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.FlutterError;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return (AnimationResult) obj;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return (AnimationResult) obj;
        }
        ResultKt.throwOnFailure(obj);
        if (Math.abs(this.IsEnabledMessageCompanion) <= Math.abs(this.ColorUtils.WakelockPlusApi)) {
            this.FlutterError = 1;
            obj = SnapFlingBehavior.ColorUtils(this.ColorUtils, this.IsEnabledMessage, this.IsEnabledMessageCompanion, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (AnimationResult) obj;
        }
        this.FlutterError = 2;
        obj = SnapFlingBehavior.IsEnabledMessageCompanion(this.ColorUtils, this.IsEnabledMessage, this.IsEnabledMessageCompanion, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        return (AnimationResult) obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super AnimationResult<Float, AnimationVector1D>> continuation) {
        return ((SnapFlingBehavior$fling$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SnapFlingBehavior$fling$result$1(this.IsEnabledMessageCompanion, this.ColorUtils, this.IsEnabledMessage, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SnapFlingBehavior$fling$result$1(float f, SnapFlingBehavior snapFlingBehavior, ScrollScope scrollScope, Continuation<? super SnapFlingBehavior$fling$result$1> continuation) {
        super(2, continuation);
        this.IsEnabledMessageCompanion = f;
        this.ColorUtils = snapFlingBehavior;
        this.IsEnabledMessage = scrollScope;
    }
}
