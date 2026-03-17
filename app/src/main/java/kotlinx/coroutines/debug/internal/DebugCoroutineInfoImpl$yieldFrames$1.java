package kotlinx.coroutines.debug.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "yieldFrames", ColorUtilsCompanion = "DebugCoroutineInfoImpl.kt", FlutterError = "kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl", IsEnabledMessage = {0, 0, 0}, IsEnabledMessageCompanion = {163}, ToggleMessage = {"L$0", "L$1", "L$2"}, ToggleMessageCompanion = {"this", "$this$yieldFrames", "frame"})
final class DebugCoroutineInfoImpl$yieldFrames$1 extends ContinuationImpl {
    int ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    final /* synthetic */ DebugCoroutineInfoImpl WakelockPlusApi;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return DebugCoroutineInfoImpl.IsEnabledMessage(this.WakelockPlusApi, null, null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DebugCoroutineInfoImpl$yieldFrames$1(DebugCoroutineInfoImpl debugCoroutineInfoImpl, Continuation<? super DebugCoroutineInfoImpl$yieldFrames$1> continuation) {
        super(continuation);
        this.WakelockPlusApi = debugCoroutineInfoImpl;
    }
}
