package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "first", ColorUtilsCompanion = "Reduce.kt", FlutterError = "kotlinx.coroutines.flow.FlowKt__ReduceKt", IsEnabledMessage = {0, 0, 0}, IsEnabledMessageCompanion = {183}, ToggleMessage = {"L$0", "L$1", "L$2"}, ToggleMessageCompanion = {"predicate", "result", "collector$iv"})
final class FlowKt__ReduceKt$first$3<T> extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;
    Object IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return FlowKt.IsEnabledMessageCompanion((Flow) null, (Function2) null, this);
    }

    FlowKt__ReduceKt$first$3(Continuation<? super FlowKt__ReduceKt$first$3> continuation) {
        super(continuation);
    }
}
