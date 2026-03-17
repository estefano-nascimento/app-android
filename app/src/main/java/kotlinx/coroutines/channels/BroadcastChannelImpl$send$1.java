package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "send", ColorUtilsCompanion = "BroadcastChannel.kt", FlutterError = "kotlinx.coroutines.channels.BroadcastChannelImpl", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {230}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"this", "element"})
final class BroadcastChannelImpl$send$1 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    int FlutterError;
    Object IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;
    final /* synthetic */ BroadcastChannelImpl<E> Messages_gKt;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return this.Messages_gKt.IsEnabledMessage((Object) null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BroadcastChannelImpl$send$1(BroadcastChannelImpl<E> broadcastChannelImpl, Continuation<? super BroadcastChannelImpl$send$1> continuation) {
        super(continuation);
        this.Messages_gKt = broadcastChannelImpl;
    }
}
