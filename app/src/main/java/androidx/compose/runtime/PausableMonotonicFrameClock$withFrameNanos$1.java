package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "withFrameNanos", ColorUtilsCompanion = "PausableMonotonicFrameClock.kt", FlutterError = "androidx.compose.runtime.PausableMonotonicFrameClock", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {62, 63}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"this", "onFrame"})
final class PausableMonotonicFrameClock$withFrameNanos$1<R> extends ContinuationImpl {
    /* synthetic */ Object ColorUtils;
    Object ColorUtilsCompanion;
    final /* synthetic */ PausableMonotonicFrameClock FlutterError;
    Object IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtils = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return this.FlutterError.FlutterError(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PausableMonotonicFrameClock$withFrameNanos$1(PausableMonotonicFrameClock pausableMonotonicFrameClock, Continuation<? super PausableMonotonicFrameClock$withFrameNanos$1> continuation) {
        super(continuation);
        this.FlutterError = pausableMonotonicFrameClock;
    }
}
