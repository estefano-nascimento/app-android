package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "emit", ColorUtilsCompanion = "Transform.kt", FlutterError = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {109, 110}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class FlowKt__TransformKt$runningFold$1$1$emit$1 extends ContinuationImpl {
    Object ColorUtils;
    final /* synthetic */ FlowKt__TransformKt$runningFold$1$1<T> ColorUtilsCompanion;
    Object FlutterError;
    int IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.ColorUtilsCompanion.emit(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FlowKt__TransformKt$runningFold$1$1$emit$1(FlowKt__TransformKt$runningFold$1$1<? super T> flowKt__TransformKt$runningFold$1$1, Continuation<? super FlowKt__TransformKt$runningFold$1$1$emit$1> continuation) {
        super(continuation);
        this.ColorUtilsCompanion = flowKt__TransformKt$runningFold$1$1;
    }
}
