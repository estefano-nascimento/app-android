package kotlinx.coroutines.flow;

import com.appsflyer.AppsFlyerProperties;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "emitAllImpl$FlowKt__ChannelsKt", ColorUtilsCompanion = "Channels.kt", FlutterError = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", IsEnabledMessage = {0, 0, 0, 1, 1, 1}, IsEnabledMessageCompanion = {36, 37}, ToggleMessage = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0"}, ToggleMessageCompanion = {"$this$emitAllImpl", AppsFlyerProperties.CHANNEL, "consume", "$this$emitAllImpl", AppsFlyerProperties.CHANNEL, "consume"})
final class FlowKt__ChannelsKt$emitAllImpl$1<T> extends ContinuationImpl {
    Object ColorUtils;
    boolean ColorUtilsCompanion;
    Object FlutterError;
    int IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    /* synthetic */ Object WakelockPlusApi;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.WakelockPlusApi = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return FlowKt__ChannelsKt.ColorUtilsCompanion(null, null, false, this);
    }

    FlowKt__ChannelsKt$emitAllImpl$1(Continuation<? super FlowKt__ChannelsKt$emitAllImpl$1> continuation) {
        super(continuation);
    }
}
