package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "count", ColorUtilsCompanion = "Count.kt", FlutterError = "kotlinx.coroutines.flow.FlowKt__CountKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {29}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"i"})
final class FlowKt__CountKt$count$3<T> extends ContinuationImpl {
    int FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return FlowKt.FlutterError((Flow) null, (Function2) null, this);
    }

    FlowKt__CountKt$count$3(Continuation<? super FlowKt__CountKt$count$3> continuation) {
        super(continuation);
    }
}
