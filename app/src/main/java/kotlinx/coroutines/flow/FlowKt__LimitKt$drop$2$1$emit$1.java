package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "emit", ColorUtilsCompanion = "Limit.kt", FlutterError = "kotlinx.coroutines.flow.FlowKt__LimitKt$drop$2$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {25}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class FlowKt__LimitKt$drop$2$1$emit$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtils;
    final /* synthetic */ FlowKt__LimitKt$drop$2$1<T> IsEnabledMessage;
    int IsEnabledMessageCompanion;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtils = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return this.IsEnabledMessage.emit(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FlowKt__LimitKt$drop$2$1$emit$1(FlowKt__LimitKt$drop$2$1<? super T> flowKt__LimitKt$drop$2$1, Continuation<? super FlowKt__LimitKt$drop$2$1$emit$1> continuation) {
        super(continuation);
        this.IsEnabledMessage = flowKt__LimitKt$drop$2$1;
    }
}
