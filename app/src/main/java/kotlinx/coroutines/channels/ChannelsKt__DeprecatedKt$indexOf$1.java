package kotlinx.coroutines.channels;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "indexOf", ColorUtilsCompanion = "Deprecated.kt", FlutterError = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", IsEnabledMessage = {0, 0, 0}, IsEnabledMessageCompanion = {487}, ToggleMessage = {"L$0", "L$1", "L$2"}, ToggleMessageCompanion = {"element", FirebaseAnalytics.Param.INDEX, "$this$consume$iv$iv"})
final class ChannelsKt__DeprecatedKt$indexOf$1<E> extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    int IsEnabledMessageCompanion;
    /* synthetic */ Object ToggleMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ToggleMessageCompanion = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return ChannelsKt__DeprecatedKt.ColorUtilsCompanion((ReceiveChannel) null, (Object) null, this);
    }

    ChannelsKt__DeprecatedKt$indexOf$1(Continuation<? super ChannelsKt__DeprecatedKt$indexOf$1> continuation) {
        super(continuation);
    }
}
