package kotlinx.coroutines.channels;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "receiveCatchingOnNoWaiterSuspend-GKJJFZk", ColorUtilsCompanion = "BufferedChannel.kt", FlutterError = "kotlinx.coroutines.channels.BufferedChannel", IsEnabledMessage = {0, 0, 0, 0}, IsEnabledMessageCompanion = {3056}, ToggleMessage = {"L$0", "L$1", "I$0", "J$0"}, ToggleMessageCompanion = {"this", "segment", FirebaseAnalytics.Param.INDEX, "r"})
final class BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 extends ContinuationImpl {
    int ColorUtils;
    Object ColorUtilsCompanion;
    int FlutterError;
    long IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    final /* synthetic */ BufferedChannel<E> ToggleMessage;
    /* synthetic */ Object WakelockPlusApi;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.WakelockPlusApi = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        Object objIsEnabledMessageCompanion = this.ToggleMessage.IsEnabledMessageCompanion((ChannelSegment) null, 0, 0L, (Continuation) this);
        return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : ChannelResult.IsEnabledMessage(objIsEnabledMessageCompanion);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(BufferedChannel<E> bufferedChannel, Continuation<? super BufferedChannel$receiveCatchingOnNoWaiterSuspend$1> continuation) {
        super(continuation);
        this.ToggleMessage = bufferedChannel;
    }
}
