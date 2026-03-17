package kotlinx.coroutines.channels;

import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 176)
@DebugMetadata(ColorUtils = "consumeEach", ColorUtilsCompanion = "Channels.common.kt", FlutterError = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {TsExtractor.TS_STREAM_TYPE_HDMV_DTS}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"action", "channel$iv"})
final class ChannelsKt__Channels_commonKt$consumeEach$3<E> extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    int IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return ChannelsKt__Channels_commonKt.ColorUtilsCompanion(this);
    }

    ChannelsKt__Channels_commonKt$consumeEach$3(Continuation<? super ChannelsKt__Channels_commonKt$consumeEach$3> continuation) {
        super(continuation);
    }
}
