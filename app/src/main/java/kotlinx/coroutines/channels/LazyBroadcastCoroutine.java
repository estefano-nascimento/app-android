package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.intrinsics.CancellableKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n"}, d2 = {"Lkotlinx/coroutines/channels/LazyBroadcastCoroutine;", "E", "Lkotlinx/coroutines/channels/BroadcastCoroutine;", "", "WakelockPlusApiCompanioncodec2", "()V", "Lkotlinx/coroutines/channels/ReceiveChannel;", "IsEnabledMessageCompanion", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "Lkotlin/coroutines/Continuation;", "Lkotlin/coroutines/Continuation;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class LazyBroadcastCoroutine<E> extends BroadcastCoroutine<E> {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Continuation<Unit> FlutterError;

    @Override // kotlinx.coroutines.channels.BroadcastCoroutine, kotlinx.coroutines.channels.BroadcastChannel
    public final ReceiveChannel<E> IsEnabledMessageCompanion() {
        ReceiveChannel<E> receiveChannelIsEnabledMessageCompanion = WakelockPlusApiCodec().IsEnabledMessageCompanion();
        start();
        return receiveChannelIsEnabledMessageCompanion;
    }

    @Override // kotlinx.coroutines.JobSupport
    public final void WakelockPlusApiCompanioncodec2() {
        CancellableKt.IsEnabledMessageCompanion(this.FlutterError, this);
    }
}
