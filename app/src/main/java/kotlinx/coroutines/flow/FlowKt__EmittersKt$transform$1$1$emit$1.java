package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$transform$1;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 176)
@DebugMetadata(ColorUtils = "emit", ColorUtilsCompanion = "Emitters.kt", FlutterError = "kotlinx.coroutines.flow.FlowKt__EmittersKt$transform$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {42}, ToggleMessage = {}, ToggleMessageCompanion = {})
public final class FlowKt__EmittersKt$transform$1$1$emit$1 extends ContinuationImpl {
    int ColorUtils;
    /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ FlowKt__EmittersKt$transform$1.AnonymousClass1<T> IsEnabledMessageCompanion;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return this.IsEnabledMessageCompanion.emit(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__EmittersKt$transform$1$1$emit$1(FlowKt__EmittersKt$transform$1.AnonymousClass1<? super T> anonymousClass1, Continuation<? super FlowKt__EmittersKt$transform$1$1$emit$1> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = anonymousClass1;
    }
}
