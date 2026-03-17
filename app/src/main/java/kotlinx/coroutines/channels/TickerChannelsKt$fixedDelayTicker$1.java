package kotlinx.coroutines.channels;

import com.appsflyer.AppsFlyerProperties;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "fixedDelayTicker", ColorUtilsCompanion = "TickerChannels.kt", FlutterError = "kotlinx.coroutines.channels.TickerChannelsKt", IsEnabledMessage = {0, 0, 1, 1, 2, 2}, IsEnabledMessageCompanion = {106, 108, 109}, ToggleMessage = {"L$0", "J$0", "L$0", "J$0", "L$0", "J$0"}, ToggleMessageCompanion = {AppsFlyerProperties.CHANNEL, "delayMillis", AppsFlyerProperties.CHANNEL, "delayMillis", AppsFlyerProperties.CHANNEL, "delayMillis"})
final class TickerChannelsKt$fixedDelayTicker$1 extends ContinuationImpl {
    int ColorUtils;
    /* synthetic */ Object ColorUtilsCompanion;
    Object FlutterError;
    long IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return TickerChannelsKt.FlutterError(0L, 0L, null, this);
    }

    TickerChannelsKt$fixedDelayTicker$1(Continuation<? super TickerChannelsKt$fixedDelayTicker$1> continuation) {
        super(continuation);
    }
}
