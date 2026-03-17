package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "onSubscription", ColorUtilsCompanion = "Share.kt", FlutterError = "kotlinx.coroutines.flow.SubscribedFlowCollector", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {419, 423}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"this", "safeCollector"})
final class SubscribedFlowCollector$onSubscription$1 extends ContinuationImpl {
    int ColorUtils;
    Object ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;
    final /* synthetic */ SubscribedFlowCollector<T> IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return this.IsEnabledMessage.ColorUtilsCompanion(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SubscribedFlowCollector$onSubscription$1(SubscribedFlowCollector<T> subscribedFlowCollector, Continuation<? super SubscribedFlowCollector$onSubscription$1> continuation) {
        super(continuation);
        this.IsEnabledMessage = subscribedFlowCollector;
    }
}
