package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "emit", ColorUtilsCompanion = "Count.kt", FlutterError = "kotlinx.coroutines.flow.FlowKt__CountKt$count$4", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {30}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class FlowKt__CountKt$count$4$emit$1 extends ContinuationImpl {
    int ColorUtils;
    Object ColorUtilsCompanion;
    /* synthetic */ Object IsEnabledMessage;
    final /* synthetic */ FlowKt__CountKt$count$4<T> IsEnabledMessageCompanion;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return this.IsEnabledMessageCompanion.emit(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FlowKt__CountKt$count$4$emit$1(FlowKt__CountKt$count$4<? super T> flowKt__CountKt$count$4, Continuation<? super FlowKt__CountKt$count$4$emit$1> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = flowKt__CountKt$count$4;
    }
}
