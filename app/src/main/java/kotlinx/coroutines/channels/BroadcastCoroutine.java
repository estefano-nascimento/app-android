package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.AbstractCoroutine;
import kotlinx.coroutines.CoroutineExceptionHandlerKt;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.selects.SelectClause2;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0012\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0012\u0004\u0012\u00028\u00000\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\t\u001a\u00020\u00032\u000e\u0010\u0007\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f¢\u0006\u0004\b\t\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\nJ5\u0010\u0010\u001a\u00020\u00032#\u0010\u0007\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00030\u0011H\u0096\u0001¢\u0006\u0004\b\u0010\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0097\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0096\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00028\u0000H\u0096Aø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u001eJ!\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u001f2\u0006\u0010\u0007\u001a\u00028\u0000H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010 R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0005X\u0084\u0004¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000$8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010\u0016\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010\u001c\u001a\u00020\b8\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b)\u0010(R&\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000$0*8\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0016\u0010+\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/coroutines/channels/BroadcastCoroutine;", "E", "Lkotlinx/coroutines/AbstractCoroutine;", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lkotlinx/coroutines/channels/BroadcastChannel;", "", "p0", "", "cancel", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/FlutterError;", "(Ljava/util/concurrent/CancellationException;)V", "ColorUtils", "(Ljava/lang/Throwable;)V", "ColorUtilsCompanion", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "cause", "(Lkotlin/jvm/functions/Function1;)V", "IsEnabledMessage", "(Ljava/lang/Object;)Z", "p1", "FlutterError", "(Ljava/lang/Throwable;Z)V", "Lkotlinx/coroutines/channels/ReceiveChannel;", "IsEnabledMessageCompanion", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/ChannelResult;", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/BroadcastChannel;", "WakelockPlusApiCodec", "()Lkotlinx/coroutines/channels/BroadcastChannel;", "Lkotlinx/coroutines/channels/SendChannel;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()Lkotlinx/coroutines/channels/SendChannel;", "isActive", "()Z", "W_", "Lkotlinx/coroutines/selects/SelectClause2;", "()Lkotlinx/coroutines/selects/SelectClause2;"}, k = 1, mv = {1, 8, 0}, xi = 48)
class BroadcastCoroutine<E> extends AbstractCoroutine<Unit> implements ProducerScope<E>, BroadcastChannel<E> {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final BroadcastChannel<E> ColorUtilsCompanion;

    @Override // kotlinx.coroutines.AbstractCoroutine
    public final /* synthetic */ void a_(Unit unit) {
        this.ColorUtilsCompanion.ColorUtilsCompanion((Throwable) null);
    }

    @Override // kotlinx.coroutines.AbstractCoroutine, kotlinx.coroutines.JobSupport, kotlinx.coroutines.Job
    public boolean isActive() {
        return super.isActive();
    }

    @Override // kotlinx.coroutines.channels.ProducerScope
    public final SendChannel<E> WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this;
    }

    @Override // kotlinx.coroutines.JobSupport
    public final void ColorUtils(Throwable p0) {
        CancellationException cancellationExceptionColorUtils = ColorUtils(p0, null);
        this.ColorUtilsCompanion.cancel(cancellationExceptionColorUtils);
        IsEnabledMessage((Throwable) cancellationExceptionColorUtils);
    }

    @Override // kotlinx.coroutines.AbstractCoroutine
    public final void FlutterError(Throwable p0, boolean p1) {
        if (this.ColorUtilsCompanion.ColorUtilsCompanion(p0) || p1) {
            return;
        }
        CoroutineExceptionHandlerKt.ColorUtils(getColorUtilsCompanion(), p0);
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final boolean ColorUtilsCompanion(Throwable p0) {
        boolean zColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(p0);
        start();
        return zColorUtilsCompanion;
    }

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.Job
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public final /* synthetic */ boolean cancel(Throwable p0) throws Throwable {
        if (p0 == null) {
            BroadcastCoroutine<E> broadcastCoroutine = this;
            p0 = new JobCancellationException(broadcastCoroutine.FlutterError(), null, broadcastCoroutine);
        }
        ColorUtils(p0);
        return true;
    }

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.Job
    public final void cancel(CancellationException p0) throws Throwable {
        if (p0 == null) {
            BroadcastCoroutine<E> broadcastCoroutine = this;
            p0 = new JobCancellationException(broadcastCoroutine.FlutterError(), null, broadcastCoroutine);
        }
        ColorUtils((Throwable) p0);
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final Object ColorUtilsCompanion(E p0) {
        return this.ColorUtilsCompanion.ColorUtilsCompanion(p0);
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final Object IsEnabledMessage(E e, Continuation<? super Unit> continuation) {
        return this.ColorUtilsCompanion.IsEnabledMessage(e, continuation);
    }

    @Override // kotlinx.coroutines.channels.BroadcastChannel
    public ReceiveChannel<E> IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion.IsEnabledMessageCompanion();
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @ReplaceWith(expression = "trySend(element).isSuccess", imports = {}))
    public final boolean IsEnabledMessage(E p0) {
        return this.ColorUtilsCompanion.IsEnabledMessage(p0);
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final boolean W_() {
        return this.ColorUtilsCompanion.W_();
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final void ColorUtilsCompanion(Function1<? super Throwable, Unit> p0) {
        this.ColorUtilsCompanion.ColorUtilsCompanion(p0);
    }

    protected final BroadcastChannel<E> WakelockPlusApiCodec() {
        return this.ColorUtilsCompanion;
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final SelectClause2<E, SendChannel<E>> IsEnabledMessage() {
        return this.ColorUtilsCompanion.IsEnabledMessage();
    }
}
