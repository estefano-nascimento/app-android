package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "last", ColorUtilsCompanion = "Reduce.kt", FlutterError = "kotlinx.coroutines.flow.FlowKt__ReduceKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {155}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"result"})
final class FlowKt__ReduceKt$last$1<T> extends ContinuationImpl {
    Object ColorUtils;
    /* synthetic */ Object IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return FlowKt.IsEnabledMessageCompanion((Flow) null, this);
    }

    FlowKt__ReduceKt$last$1(Continuation<? super FlowKt__ReduceKt$last$1> continuation) {
        super(continuation);
    }
}
