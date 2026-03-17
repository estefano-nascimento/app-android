package kotlinx.coroutines.channels;

import com.appsflyer.AppsFlyerProperties;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "fixedPeriodTicker", ColorUtilsCompanion = "TickerChannels.kt", FlutterError = "kotlinx.coroutines.channels.TickerChannelsKt", IsEnabledMessage = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3}, IsEnabledMessageCompanion = {84, 88, 94, 96}, ToggleMessage = {"L$0", "J$0", "J$1", "L$0", "J$0", "J$1", "L$0", "J$0", "J$1", "L$0", "J$0", "J$1"}, ToggleMessageCompanion = {AppsFlyerProperties.CHANNEL, "delayMillis", "deadline", AppsFlyerProperties.CHANNEL, "deadline", "delayNs", AppsFlyerProperties.CHANNEL, "deadline", "delayNs", AppsFlyerProperties.CHANNEL, "deadline", "delayNs"})
final class TickerChannelsKt$fixedPeriodTicker$1 extends ContinuationImpl {
    long ColorUtils;
    long ColorUtilsCompanion;
    int FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return TickerChannelsKt.IsEnabledMessageCompanion(0L, 0L, null, this);
    }

    TickerChannelsKt$fixedPeriodTicker$1(Continuation<? super TickerChannelsKt$fixedPeriodTicker$1> continuation) {
        super(continuation);
    }
}
