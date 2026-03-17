package kotlinx.coroutines.rx2;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 176)
@DebugMetadata(ColorUtils = "collect", ColorUtilsCompanion = "RxChannel.kt", FlutterError = "kotlinx.coroutines.rx2.RxChannelKt", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {103}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"action", "$this$consume$iv$iv"})
final class RxChannelKt$collect$2<T> extends ContinuationImpl {
    int ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return RxChannelKt.IsEnabledMessageCompanion(this);
    }

    RxChannelKt$collect$2(Continuation<? super RxChannelKt$collect$2> continuation) {
        super(continuation);
    }
}
