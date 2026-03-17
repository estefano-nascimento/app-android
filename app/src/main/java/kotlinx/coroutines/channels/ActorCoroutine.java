package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandlerKt;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.Job;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0012\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B%\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Lkotlinx/coroutines/channels/ActorCoroutine;", "E", "Lkotlinx/coroutines/channels/ChannelCoroutine;", "Lkotlinx/coroutines/channels/ActorScope;", "Lkotlin/coroutines/CoroutineContext;", "p0", "Lkotlinx/coroutines/channels/Channel;", "p1", "", "p2", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/channels/Channel;Z)V", "", "WakelockPlusApiCompanion", "(Ljava/lang/Throwable;)Z", "", "ToggleMessageCompanion", "(Ljava/lang/Throwable;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class ActorCoroutine<E> extends ChannelCoroutine<E> implements ActorScope<E> {
    public ActorCoroutine(CoroutineContext coroutineContext, Channel<E> channel, boolean z) {
        super(coroutineContext, channel, false, z);
        ColorUtils((Job) coroutineContext.get(Job.FlutterError));
    }

    @Override // kotlinx.coroutines.JobSupport
    public final void ToggleMessageCompanion(Throwable p0) {
        Channel<E> channelArtificialStackFrames = ArtificialStackFrames();
        if (p0 != null) {
            cancellationExceptionIsEnabledMessage = p0 instanceof CancellationException ? (CancellationException) p0 : null;
            if (cancellationExceptionIsEnabledMessage == null) {
                StringBuilder sb = new StringBuilder();
                sb.append(DebugStringsKt.FlutterError((Object) this));
                sb.append(" was cancelled");
                cancellationExceptionIsEnabledMessage = ExceptionsKt.IsEnabledMessage(sb.toString(), p0);
            }
        }
        channelArtificialStackFrames.cancel(cancellationExceptionIsEnabledMessage);
    }

    @Override // kotlinx.coroutines.JobSupport
    public final boolean WakelockPlusApiCompanion(Throwable p0) {
        CoroutineExceptionHandlerKt.ColorUtils(getColorUtilsCompanion(), p0);
        return true;
    }
}
