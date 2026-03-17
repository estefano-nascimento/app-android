package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 176)
@DebugMetadata(ColorUtils = "emit", ColorUtilsCompanion = "Reduce.kt", FlutterError = "kotlinx.coroutines.flow.FlowKt__ReduceKt$fold$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {45}, ToggleMessage = {}, ToggleMessageCompanion = {})
public final class FlowKt__ReduceKt$fold$2$emit$1 extends ContinuationImpl {
    final /* synthetic */ FlowKt__ReduceKt$fold$2<T> ColorUtils;
    int ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;
    Object IsEnabledMessage;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        return this.ColorUtils.emit(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__ReduceKt$fold$2$emit$1(FlowKt__ReduceKt$fold$2<? super T> flowKt__ReduceKt$fold$2, Continuation<? super FlowKt__ReduceKt$fold$2$emit$1> continuation) {
        super(continuation);
        this.ColorUtils = flowKt__ReduceKt$fold$2;
    }
}
