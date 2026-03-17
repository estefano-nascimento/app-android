package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "collectTo", ColorUtilsCompanion = "Builders.kt", FlutterError = "kotlinx.coroutines.flow.CallbackFlowBuilder", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {334}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"scope"})
final class CallbackFlowBuilder$collectTo$1 extends ContinuationImpl {
    int ColorUtilsCompanion;
    final /* synthetic */ CallbackFlowBuilder<T> FlutterError;
    Object IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        return this.FlutterError.FlutterError(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallbackFlowBuilder$collectTo$1(CallbackFlowBuilder<T> callbackFlowBuilder, Continuation<? super CallbackFlowBuilder$collectTo$1> continuation) {
        super(continuation);
        this.FlutterError = callbackFlowBuilder;
    }
}
