package kotlinx.coroutines.reactive;

import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "takeNextOrNull", ColorUtilsCompanion = "ReactiveFlow.kt", FlutterError = "kotlinx.coroutines.reactive.ReactiveSubscriber", IsEnabledMessage = {}, IsEnabledMessageCompanion = {TsExtractor.TS_STREAM_TYPE_AC3}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class ReactiveSubscriber$takeNextOrNull$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtils;
    int FlutterError;
    final /* synthetic */ ReactiveSubscriber<T> IsEnabledMessageCompanion;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtils = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return this.IsEnabledMessageCompanion.IsEnabledMessage(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReactiveSubscriber$takeNextOrNull$1(ReactiveSubscriber<T> reactiveSubscriber, Continuation<? super ReactiveSubscriber$takeNextOrNull$1> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = reactiveSubscriber;
    }
}
