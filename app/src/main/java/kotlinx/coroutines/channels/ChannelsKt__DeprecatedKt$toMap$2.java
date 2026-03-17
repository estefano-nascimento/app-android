package kotlinx.coroutines.channels;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "toMap", ColorUtilsCompanion = "Deprecated.kt", FlutterError = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {487}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {FirebaseAnalytics.Param.DESTINATION, "$this$consume$iv$iv"})
final class ChannelsKt__DeprecatedKt$toMap$2<K, V, M extends Map<? super K, ? super V>> extends ContinuationImpl {
    Object ColorUtils;
    int ColorUtilsCompanion;
    Object FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        return ChannelsKt.IsEnabledMessageCompanion((ReceiveChannel) null, (Map) null, this);
    }

    ChannelsKt__DeprecatedKt$toMap$2(Continuation<? super ChannelsKt__DeprecatedKt$toMap$2> continuation) {
        super(continuation);
    }
}
