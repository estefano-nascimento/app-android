package kotlinx.coroutines.reactive;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 176)
@DebugMetadata(ColorUtils = "collect", ColorUtilsCompanion = "Channel.kt", FlutterError = "kotlinx.coroutines.reactive.ChannelKt", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {119}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"action", "$this$consume$iv$iv"})
final class ChannelKt$collect$1<T> extends ContinuationImpl {
    Object ColorUtils;
    int ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;
    Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        return ChannelKt.ColorUtilsCompanion(this);
    }

    ChannelKt$collect$1(Continuation<? super ChannelKt$collect$1> continuation) {
        super(continuation);
    }
}
