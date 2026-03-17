package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "toList", ColorUtilsCompanion = "Channels.common.kt", FlutterError = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {149}, ToggleMessage = {"L$1", "L$2"}, ToggleMessageCompanion = {"$this$toList_u24lambda_u243", "$this$consume$iv$iv"})
final class ChannelsKt__Channels_commonKt$toList$1<E> extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    int IsEnabledMessageCompanion;
    /* synthetic */ Object ToggleMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ToggleMessage = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return ChannelsKt.WakelockPlusApiCompanionExternalSyntheticLambda0(null, this);
    }

    ChannelsKt__Channels_commonKt$toList$1(Continuation<? super ChannelsKt__Channels_commonKt$toList$1> continuation) {
        super(continuation);
    }
}
