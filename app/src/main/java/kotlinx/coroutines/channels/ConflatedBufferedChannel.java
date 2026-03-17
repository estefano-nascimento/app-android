package kotlinx.coroutines.channels;

import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.internal.ConcurrentLinkedListNode;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.selects.SelectInstance;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B9\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\"\b\u0002\u0010\u0007\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\n¢\u0006\u0002\u0010\u000bJ\u001e\u0010\u000f\u001a\u00020\t2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\u0019\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0015J\u001b\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00028\u0000H\u0090@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0015J\r\u0010\u0018\u001a\u00020\rH\u0010¢\u0006\u0002\b\u0019J&\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\u0006\u0010\u0012\u001a\u00028\u0000H\u0016ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ.\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u001f\u001a\u00020\rH\u0002ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b \u0010!J&\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\u0006\u0010\u0012\u001a\u00028\u0000H\u0002ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b#\u0010\u001dJ.\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u001f\u001a\u00020\rH\u0002ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b%\u0010!R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006&"}, d2 = {"Lkotlinx/coroutines/channels/ConflatedBufferedChannel;", "E", "Lkotlinx/coroutines/channels/BufferedChannel;", "capacity", "", "onBufferOverflow", "Lkotlinx/coroutines/channels/BufferOverflow;", "onUndeliveredElement", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "(ILkotlinx/coroutines/channels/BufferOverflow;Lkotlin/jvm/functions/Function1;)V", "isConflatedDropOldest", "", "()Z", "registerSelectForSend", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "element", "", "send", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendBroadcast", "sendBroadcast$kotlinx_coroutines_core", "shouldSendSuspend", "shouldSendSuspend$kotlinx_coroutines_core", "trySend", "Lkotlinx/coroutines/channels/ChannelResult;", "trySend-JP2dKIU", "(Ljava/lang/Object;)Ljava/lang/Object;", "trySendDropLatest", "isSendOp", "trySendDropLatest-Mj0NB7M", "(Ljava/lang/Object;Z)Ljava/lang/Object;", "trySendDropOldest", "trySendDropOldest-JP2dKIU", "trySendImpl", "trySendImpl-Mj0NB7M", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class ConflatedBufferedChannel<E> extends BufferedChannel<E> {
    private final BufferOverflow ColorUtils;
    private final int ColorUtilsCompanion;

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public final boolean _CREATION() {
        return false;
    }

    public /* synthetic */ ConflatedBufferedChannel(int i, BufferOverflow bufferOverflow, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, bufferOverflow, (i2 & 4) != 0 ? null : function1);
    }

    public ConflatedBufferedChannel(int i, BufferOverflow bufferOverflow, Function1<? super E, Unit> function1) {
        super(i, function1);
        this.ColorUtilsCompanion = i;
        this.ColorUtils = bufferOverflow;
        if (bufferOverflow == BufferOverflow.SUSPEND) {
            StringBuilder sb = new StringBuilder("This implementation does not support suspension for senders, use ");
            sb.append(Reflection.getOrCreateKotlinClass(BufferedChannel.class).getSimpleName());
            sb.append(" instead");
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (i > 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("Buffered channel capacity must be at least 1, but ");
        sb2.append(i);
        sb2.append(" was specified");
        throw new IllegalArgumentException(sb2.toString().toString());
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    protected final boolean WakelockPlusApiCompanioncodec2() {
        return this.ColorUtils == BufferOverflow.DROP_OLDEST;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.SendChannel
    public final Object ColorUtilsCompanion(E e) {
        return this.ColorUtils == BufferOverflow.DROP_LATEST ? ColorUtilsCompanion((Object) e, false) : IsEnabledMessageCompanion(e);
    }

    private final Object ColorUtilsCompanion(E e, boolean z) {
        Function1<E, Unit> function1;
        UndeliveredElementException undeliveredElementExceptionIsEnabledMessageCompanion;
        Object objColorUtilsCompanion = super.ColorUtilsCompanion(e);
        if (ChannelResult.WakelockPlusApi(objColorUtilsCompanion) || ChannelResult.Messages_gKt(objColorUtilsCompanion)) {
            return objColorUtilsCompanion;
        }
        if (z && (function1 = this.Messages_gKt) != null && (undeliveredElementExceptionIsEnabledMessageCompanion = OnUndeliveredElementKt.IsEnabledMessageCompanion(function1, e, null)) != null) {
            throw undeliveredElementExceptionIsEnabledMessageCompanion;
        }
        ChannelResult.Companion companion = ChannelResult.INSTANCE;
        return ChannelResult.Companion.ColorUtils(Unit.INSTANCE);
    }

    private final Object IsEnabledMessageCompanion(E e) {
        ChannelSegment channelSegment;
        Symbol symbol = BufferedChannelKt.IsEnabledMessageCompanion;
        ConflatedBufferedChannel<E> conflatedBufferedChannel = this;
        ChannelSegment channelSegment2 = (ChannelSegment) BufferedChannel.WakelockPlusApiCompanion.get(conflatedBufferedChannel);
        while (true) {
            long andIncrement = BufferedChannel.IsEnabledMessageCompanion.getAndIncrement(conflatedBufferedChannel);
            long j = andIncrement & 1152921504606846975L;
            boolean zIsEnabledMessage = conflatedBufferedChannel.IsEnabledMessage(andIncrement, false);
            long j2 = j / ((long) BufferedChannelKt.ColorUtils);
            int i = (int) (j % ((long) BufferedChannelKt.ColorUtils));
            if (channelSegment2.Messages_gKt != j2) {
                ChannelSegment channelSegmentColorUtilsCompanion = BufferedChannel.ColorUtilsCompanion(conflatedBufferedChannel, j2, channelSegment2);
                if (channelSegmentColorUtilsCompanion != null) {
                    channelSegment = channelSegmentColorUtilsCompanion;
                } else if (zIsEnabledMessage) {
                    ChannelResult.Companion companion = ChannelResult.INSTANCE;
                    return ChannelResult.Companion.ColorUtils(Messages_gKt());
                }
            } else {
                channelSegment = channelSegment2;
            }
            int iColorUtils = BufferedChannel.ColorUtils(conflatedBufferedChannel, channelSegment, i, e, j, symbol, zIsEnabledMessage);
            if (iColorUtils == 0) {
                ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment, null);
                ChannelResult.Companion companion2 = ChannelResult.INSTANCE;
                return ChannelResult.Companion.ColorUtils(Unit.INSTANCE);
            }
            if (iColorUtils == 1) {
                ChannelResult.Companion companion3 = ChannelResult.INSTANCE;
                return ChannelResult.Companion.ColorUtils(Unit.INSTANCE);
            }
            if (iColorUtils == 2) {
                if (!zIsEnabledMessage) {
                    ColorUtils((channelSegment.Messages_gKt * ((long) BufferedChannelKt.ColorUtils)) + ((long) i));
                    ChannelResult.Companion companion4 = ChannelResult.INSTANCE;
                    return ChannelResult.Companion.ColorUtils(Unit.INSTANCE);
                }
                if (Segment.ColorUtils.incrementAndGet(channelSegment) == channelSegment.IsEnabledMessage()) {
                    channelSegment.FlutterError();
                }
                ChannelResult.Companion companion5 = ChannelResult.INSTANCE;
                return ChannelResult.Companion.ColorUtils(Messages_gKt());
            }
            if (iColorUtils == 3) {
                throw new IllegalStateException("unexpected".toString());
            }
            if (iColorUtils == 4) {
                if (j < conflatedBufferedChannel.WakelockPlusApi()) {
                    ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment, null);
                }
                ChannelResult.Companion companion6 = ChannelResult.INSTANCE;
                return ChannelResult.Companion.ColorUtils(Messages_gKt());
            }
            if (iColorUtils == 5) {
                ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment, null);
            }
            channelSegment2 = channelSegment;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.BufferedChannel
    protected final void FlutterError(SelectInstance<?> selectInstance, Object obj) {
        Object objColorUtilsCompanion = ColorUtilsCompanion(obj);
        if (!(objColorUtilsCompanion instanceof ChannelResult.Failed)) {
            selectInstance.IsEnabledMessage(Unit.INSTANCE);
        } else {
            if (objColorUtilsCompanion instanceof ChannelResult.Closed) {
                ChannelResult.FlutterError(objColorUtilsCompanion);
                selectInstance.IsEnabledMessage(BufferedChannelKt._BOUNDARY());
                return;
            }
            throw new IllegalStateException("unreachable".toString());
        }
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.SendChannel
    public final Object IsEnabledMessage(E e, Continuation<? super Unit> continuation) throws Throwable {
        UndeliveredElementException undeliveredElementExceptionIsEnabledMessageCompanion;
        Object objColorUtilsCompanion = this.ColorUtils == BufferOverflow.DROP_LATEST ? ColorUtilsCompanion((Object) e, true) : IsEnabledMessageCompanion(e);
        if (objColorUtilsCompanion instanceof ChannelResult.Closed) {
            ChannelResult.FlutterError(objColorUtilsCompanion);
            Function1<E, Unit> function1 = this.Messages_gKt;
            if (function1 != null && (undeliveredElementExceptionIsEnabledMessageCompanion = OnUndeliveredElementKt.IsEnabledMessageCompanion(function1, e, null)) != null) {
                ExceptionsKt.addSuppressed(undeliveredElementExceptionIsEnabledMessageCompanion, Messages_gKt());
                throw undeliveredElementExceptionIsEnabledMessageCompanion;
            }
            throw Messages_gKt();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public final Object ColorUtilsCompanion(E e, Continuation<? super Boolean> continuation) {
        Object objColorUtilsCompanion = this.ColorUtils == BufferOverflow.DROP_LATEST ? ColorUtilsCompanion((Object) e, true) : IsEnabledMessageCompanion(e);
        if (!(objColorUtilsCompanion instanceof ChannelResult.Failed)) {
            return Boxing.boxBoolean(true);
        }
        return Boxing.boxBoolean(false);
    }
}
