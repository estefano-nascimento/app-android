package kotlinx.coroutines.flow;

import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 176)
@DebugMetadata(ColorUtils = "emit", ColorUtilsCompanion = "Limit.kt", FlutterError = "kotlinx.coroutines.flow.FlowKt__LimitKt$collectWhile$collector$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {TsExtractor.TS_STREAM_TYPE_HDMV_DTS}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
public final class FlowKt__LimitKt$collectWhile$collector$1$emit$1 extends ContinuationImpl {
    Object ColorUtilsCompanion;
    int FlutterError;
    final /* synthetic */ FlowKt__LimitKt$collectWhile$collector$1 IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return this.IsEnabledMessage.emit(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__LimitKt$collectWhile$collector$1$emit$1(FlowKt__LimitKt$collectWhile$collector$1 flowKt__LimitKt$collectWhile$collector$1, Continuation<? super FlowKt__LimitKt$collectWhile$collector$1$emit$1> continuation) {
        super(continuation);
        this.IsEnabledMessage = flowKt__LimitKt$collectWhile$collector$1;
    }
}
