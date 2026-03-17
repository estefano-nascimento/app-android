package kotlinx.coroutines.reactive;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "collectImpl", ColorUtilsCompanion = "ReactiveFlow.kt", FlutterError = "kotlinx.coroutines.reactive.PublisherAsFlow", IsEnabledMessage = {0, 0, 0, 0, 1, 1, 1, 1}, IsEnabledMessageCompanion = {98, 100}, ToggleMessage = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0"}, ToggleMessageCompanion = {"this", "collector", "subscriber", "consumed", "this", "collector", "subscriber", "consumed"})
final class PublisherAsFlow$collectImpl$1 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    long FlutterError;
    int IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    final /* synthetic */ PublisherAsFlow<T> ToggleMessage;
    /* synthetic */ Object WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.WakelockPlusApiCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.ToggleMessage.FlutterError(null, null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PublisherAsFlow$collectImpl$1(PublisherAsFlow<T> publisherAsFlow, Continuation<? super PublisherAsFlow$collectImpl$1> continuation) {
        super(continuation);
        this.ToggleMessage = publisherAsFlow;
    }
}
