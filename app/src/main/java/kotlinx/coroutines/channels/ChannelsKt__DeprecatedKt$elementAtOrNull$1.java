package kotlinx.coroutines.channels;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "elementAtOrNull", ColorUtilsCompanion = "Deprecated.kt", FlutterError = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", IsEnabledMessage = {0, 0, 0}, IsEnabledMessageCompanion = {53}, ToggleMessage = {"L$0", "I$0", "I$1"}, ToggleMessageCompanion = {"$this$consume$iv", FirebaseAnalytics.Param.INDEX, "count"})
final class ChannelsKt__DeprecatedKt$elementAtOrNull$1<E> extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    int FlutterError;
    int IsEnabledMessage;
    int IsEnabledMessageCompanion;
    /* synthetic */ Object WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.WakelockPlusApiCompanion = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return ChannelsKt__DeprecatedKt.ColorUtils((ReceiveChannel) null, 0, this);
    }

    ChannelsKt__DeprecatedKt$elementAtOrNull$1(Continuation<? super ChannelsKt__DeprecatedKt$elementAtOrNull$1> continuation) {
        super(continuation);
    }
}
