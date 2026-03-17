package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "receiveCatching-JP2dKIU$suspendImpl", ColorUtilsCompanion = "BufferedChannel.kt", FlutterError = "kotlinx.coroutines.channels.BufferedChannel", IsEnabledMessage = {}, IsEnabledMessageCompanion = {739}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class BufferedChannel$receiveCatching$1<E> extends ContinuationImpl {
    int ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;
    final /* synthetic */ BufferedChannel<E> IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        Object objColorUtils = BufferedChannel.ColorUtils(this.IsEnabledMessageCompanion, this);
        return objColorUtils == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objColorUtils : ChannelResult.IsEnabledMessage(objColorUtils);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BufferedChannel$receiveCatching$1(BufferedChannel<E> bufferedChannel, Continuation<? super BufferedChannel$receiveCatching$1> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = bufferedChannel;
    }
}
