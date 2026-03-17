package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "emit", ColorUtilsCompanion = "Errors.kt", FlutterError = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$2", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {158}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class FlowKt__ErrorsKt$catchImpl$2$emit$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtils;
    final /* synthetic */ FlowKt__ErrorsKt$catchImpl$2<T> ColorUtilsCompanion;
    Object FlutterError;
    int IsEnabledMessageCompanion;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtils = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return this.ColorUtilsCompanion.emit(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FlowKt__ErrorsKt$catchImpl$2$emit$1(FlowKt__ErrorsKt$catchImpl$2<? super T> flowKt__ErrorsKt$catchImpl$2, Continuation<? super FlowKt__ErrorsKt$catchImpl$2$emit$1> continuation) {
        super(continuation);
        this.ColorUtilsCompanion = flowKt__ErrorsKt$catchImpl$2;
    }
}
