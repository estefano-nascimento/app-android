package kotlinx.coroutines.reactive;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "flowProcessing", ColorUtilsCompanion = "ReactiveFlow.kt", FlutterError = "kotlinx.coroutines.reactive.FlowSubscription", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {209}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class FlowSubscription$flowProcessing$1 extends ContinuationImpl {
    Object ColorUtilsCompanion;
    final /* synthetic */ FlowSubscription<T> FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return this.FlutterError.ColorUtils((Continuation<? super Unit>) this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowSubscription$flowProcessing$1(FlowSubscription<T> flowSubscription, Continuation<? super FlowSubscription$flowProcessing$1> continuation) {
        super(continuation);
        this.FlutterError = flowSubscription;
    }
}
