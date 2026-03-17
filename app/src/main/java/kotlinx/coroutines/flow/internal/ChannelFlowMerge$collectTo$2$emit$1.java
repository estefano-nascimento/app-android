package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "emit", ColorUtilsCompanion = "Merge.kt", FlutterError = "kotlinx.coroutines.flow.internal.ChannelFlowMerge$collectTo$2", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {66}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"this", "inner"})
final class ChannelFlowMerge$collectTo$2$emit$1 extends ContinuationImpl {
    final /* synthetic */ ChannelFlowMerge$collectTo$2<T> ColorUtils;
    Object ColorUtilsCompanion;
    int FlutterError;
    Object IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return this.ColorUtils.emit(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChannelFlowMerge$collectTo$2$emit$1(ChannelFlowMerge$collectTo$2<? super T> channelFlowMerge$collectTo$2, Continuation<? super ChannelFlowMerge$collectTo$2$emit$1> continuation) {
        super(continuation);
        this.ColorUtils = channelFlowMerge$collectTo$2;
    }
}
