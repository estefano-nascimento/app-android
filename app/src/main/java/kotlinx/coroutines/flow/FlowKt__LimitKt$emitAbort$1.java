package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "emitAbort$FlowKt__LimitKt", ColorUtilsCompanion = "Limit.kt", FlutterError = "kotlinx.coroutines.flow.FlowKt__LimitKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {73}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$emitAbort"})
final class FlowKt__LimitKt$emitAbort$1<T> extends ContinuationImpl {
    Object ColorUtils;
    int ColorUtilsCompanion;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        return FlowKt__LimitKt.IsEnabledMessageCompanion(null, null, this);
    }

    FlowKt__LimitKt$emitAbort$1(Continuation<? super FlowKt__LimitKt$emitAbort$1> continuation) {
        super(continuation);
    }
}
