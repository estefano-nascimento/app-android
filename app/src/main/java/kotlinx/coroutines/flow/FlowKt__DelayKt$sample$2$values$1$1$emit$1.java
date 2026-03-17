package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$values$1;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "emit", ColorUtilsCompanion = "Delay.kt", FlutterError = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$values$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {279}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class FlowKt__DelayKt$sample$2$values$1$1$emit$1 extends ContinuationImpl {
    final /* synthetic */ FlowKt__DelayKt$sample$2$values$1.AnonymousClass1<T> ColorUtils;
    /* synthetic */ Object FlutterError;
    int IsEnabledMessage;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.ColorUtils.emit(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FlowKt__DelayKt$sample$2$values$1$1$emit$1(FlowKt__DelayKt$sample$2$values$1.AnonymousClass1<? super T> anonymousClass1, Continuation<? super FlowKt__DelayKt$sample$2$values$1$1$emit$1> continuation) {
        super(continuation);
        this.ColorUtils = anonymousClass1;
    }
}
