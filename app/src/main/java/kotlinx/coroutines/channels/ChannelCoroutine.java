package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.AbstractCoroutine;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.selects.SelectClause1;
import kotlinx.coroutines.selects.SelectClause2;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u0004B-\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0003H\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\r\u0010\u0010J\u001d\u0010\r\u001a\u00020\u00032\u000e\u0010\u0006\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012¢\u0006\u0004\b\r\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u000fH\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0010J+\u0010\u0016\u001a\u00020\u00032\u0019\u0010\u0006\u001a\u0015\u0012\u000b\u0012\t\u0018\u00010\u000f¢\u0006\u0002\b\u0018\u0012\u0004\u0012\u00020\u00030\u0017H\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0019J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0096\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00028\u0000H\u0097\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00018\u0000H\u0097\u0001¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010!\u001a\u00028\u0000H\u0096Aø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#H\u0096Aø\u0001\u0000¢\u0006\u0004\b$\u0010\"J\u0015\u0010\u0014\u001a\u0004\u0018\u00018\u0000H\u0097Aø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\"J\u001b\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00028\u0000H\u0096Aø\u0001\u0000¢\u0006\u0004\b\u001d\u0010%J\u0019\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000#H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b&\u0010 J!\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030#2\u0006\u0010\u0006\u001a\u00028\u0000H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010'R \u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0005X\u0084\u0004¢\u0006\f\n\u0004\b\u0016\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048G¢\u0006\u0006\u001a\u0004\b\u0016\u0010*R\u0014\u0010\u001d\u001a\u00020\b8\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b+\u0010,R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000-8\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b.\u0010/R#\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000#0-8\u0017X\u0096\u0005ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b0\u0010/R&\u00104\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000002018\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001d\u00103\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/coroutines/channels/ChannelCoroutine;", "E", "Lkotlinx/coroutines/AbstractCoroutine;", "", "Lkotlinx/coroutines/channels/Channel;", "Lkotlin/coroutines/CoroutineContext;", "p0", "p1", "", "p2", "p3", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/channels/Channel;ZZ)V", "cancel", "()V", "", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/FlutterError;", "(Ljava/util/concurrent/CancellationException;)V", "ColorUtils", "(Ljava/lang/Throwable;)V", "ColorUtilsCompanion", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlinx/coroutines/channels/ChannelIterator;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Lkotlinx/coroutines/channels/ChannelIterator;", "IsEnabledMessage", "(Ljava/lang/Object;)Z", "ICustomTabsCallbackDefault", "()Ljava/lang/Object;", "FlutterError", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/ChannelResult;", "IsEnabledMessageCompanion", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ICustomTabsCallback", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/Channel;", "ArtificialStackFrames", "()Lkotlinx/coroutines/channels/Channel;", "W_", "()Z", "Lkotlinx/coroutines/selects/SelectClause1;", "ToggleMessage", "()Lkotlinx/coroutines/selects/SelectClause1;", "WakelockPlusApiCompanion", "Lkotlinx/coroutines/selects/SelectClause2;", "Lkotlinx/coroutines/channels/SendChannel;", "()Lkotlinx/coroutines/selects/SelectClause2;", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class ChannelCoroutine<E> extends AbstractCoroutine<Unit> implements Channel<E> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Channel<E> IsEnabledMessageCompanion;

    public ChannelCoroutine(CoroutineContext coroutineContext, Channel<E> channel, boolean z, boolean z2) {
        super(coroutineContext, z, z2);
        this.IsEnabledMessageCompanion = channel;
    }

    public final Channel<E> ColorUtilsCompanion() {
        return this;
    }

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.Job
    public final void cancel(CancellationException p0) throws Throwable {
        if (isCancelled()) {
            return;
        }
        if (p0 == null) {
            ChannelCoroutine<E> channelCoroutine = this;
            p0 = new JobCancellationException(channelCoroutine.FlutterError(), null, channelCoroutine);
        }
        ColorUtils((Throwable) p0);
    }

    @Override // kotlinx.coroutines.JobSupport
    public final void ColorUtils(Throwable p0) {
        CancellationException cancellationExceptionColorUtils = ColorUtils(p0, null);
        this.IsEnabledMessageCompanion.cancel(cancellationExceptionColorUtils);
        IsEnabledMessage((Throwable) cancellationExceptionColorUtils);
    }

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.Job
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ void cancel() throws Throwable {
        ChannelCoroutine<E> channelCoroutine = this;
        ColorUtils((Throwable) new JobCancellationException(channelCoroutine.FlutterError(), null, channelCoroutine));
    }

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.Job
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public final /* synthetic */ boolean cancel(Throwable p0) throws Throwable {
        ChannelCoroutine<E> channelCoroutine = this;
        ColorUtils((Throwable) new JobCancellationException(channelCoroutine.FlutterError(), null, channelCoroutine));
        return true;
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public Object ColorUtilsCompanion(E p0) {
        return this.IsEnabledMessageCompanion.ColorUtilsCompanion(p0);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final Object ICustomTabsCallback() {
        return this.IsEnabledMessageCompanion.ICustomTabsCallback();
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public Object IsEnabledMessage(E e, Continuation<? super Unit> continuation) {
        return this.IsEnabledMessageCompanion.IsEnabledMessage(e, continuation);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @ReplaceWith(expression = "receiveCatching().getOrNull()", imports = {}))
    public final Object ColorUtils(Continuation<? super E> continuation) {
        return this.IsEnabledMessageCompanion.ColorUtils(continuation);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final Object IsEnabledMessageCompanion(Continuation<? super ChannelResult<? extends E>> continuation) {
        Object objIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(continuation);
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        return objIsEnabledMessageCompanion;
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final Object FlutterError(Continuation<? super E> continuation) {
        return this.IsEnabledMessageCompanion.FlutterError(continuation);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @ReplaceWith(expression = "tryReceive().getOrNull()", imports = {}))
    public final E ICustomTabsCallbackDefault() {
        return this.IsEnabledMessageCompanion.ICustomTabsCallbackDefault();
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @ReplaceWith(expression = "trySend(element).isSuccess", imports = {}))
    public boolean IsEnabledMessage(E p0) {
        return this.IsEnabledMessageCompanion.IsEnabledMessage(p0);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final ChannelIterator<E> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final boolean W_() {
        return this.IsEnabledMessageCompanion.W_();
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final void ColorUtilsCompanion(Function1<? super Throwable, Unit> p0) {
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(p0);
    }

    protected final Channel<E> ArtificialStackFrames() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public SelectClause2<E, SendChannel<E>> IsEnabledMessage() {
        return this.IsEnabledMessageCompanion.IsEnabledMessage();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final SelectClause1<ChannelResult<E>> WakelockPlusApiCompanion() {
        return this.IsEnabledMessageCompanion.WakelockPlusApiCompanion();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final SelectClause1<E> ToggleMessage() {
        return this.IsEnabledMessageCompanion.ToggleMessage();
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public boolean ColorUtilsCompanion(Throwable p0) {
        return this.IsEnabledMessageCompanion.ColorUtilsCompanion(p0);
    }
}
