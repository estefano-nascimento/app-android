package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "animate", ColorUtilsCompanion = "SuspendAnimation.kt", FlutterError = "androidx.compose.animation.core.SuspendAnimationKt", IsEnabledMessage = {0, 0, 0, 0, 1, 1, 1, 1}, IsEnabledMessageCompanion = {239, 278}, ToggleMessage = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"}, ToggleMessageCompanion = {"$this$animate", "animation", "block", "lateInitScope", "$this$animate", "animation", "block", "lateInitScope"})
final class SuspendAnimationKt$animate$4<T, V extends AnimationVector> extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    int IsEnabledMessageCompanion;
    /* synthetic */ Object WakelockPlusApi;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.WakelockPlusApi = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return SuspendAnimationKt.IsEnabledMessage(null, null, 0L, null, this);
    }

    SuspendAnimationKt$animate$4(Continuation<? super SuspendAnimationKt$animate$4> continuation) {
        super(continuation);
    }
}
