package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "firstOrNull", ColorUtilsCompanion = "Reduce.kt", FlutterError = "kotlinx.coroutines.flow.FlowKt__ReduceKt", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {183}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"result", "collector$iv"})
final class FlowKt__ReduceKt$firstOrNull$1<T> extends ContinuationImpl {
    /* synthetic */ Object ColorUtilsCompanion;
    Object FlutterError;
    int IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return FlowKt.ColorUtils((Flow) null, this);
    }

    FlowKt__ReduceKt$firstOrNull$1(Continuation<? super FlowKt__ReduceKt$firstOrNull$1> continuation) {
        super(continuation);
    }
}
