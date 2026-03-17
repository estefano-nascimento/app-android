package kotlinx.coroutines.channels;

import com.google.common.primitives.Longs;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.internal.SystemPropsKt__SystemProps_commonKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0005\u001a3\u0010\u0004\u001a \u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0001\"\u0004\b\u0000\u0010\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\t\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b\"\u001a\u0010\f\u001a\u00020\u00068\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\n\u0010\u000b\"\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\b\"\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010\b\"\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\b\"\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\b\"\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\b\"\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\b\"\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\b\"\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\b\"\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\b\"\u001c\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\"\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\b\"\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\n\u0010\b\"\u0014\u0010\u001e\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\b\"\u0014\u0010\u001f\u001a\u00020\u00108\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012\"\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\b\"\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\b"}, d2 = {"E", "Lkotlin/reflect/KFunction2;", "", "Lkotlinx/coroutines/channels/ChannelSegment;", "ICustomTabsCallback", "()Lkotlin/reflect/KFunction;", "Lkotlinx/coroutines/internal/Symbol;", "IsEnabledMessageCompanion", "Lkotlinx/coroutines/internal/Symbol;", "FlutterError", "_BOUNDARY", "()Lkotlinx/coroutines/internal/Symbol;", "IsEnabledMessage", "ColorUtilsCompanion", "ToggleMessageCompanion", "ColorUtils", "", "ToggleMessage", "I", "WakelockPlusApiCompanion", "WakelockPlusApi", "Messages_gKt", "WakelockPlusApiCodec", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanioncodec2", "", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lkotlinx/coroutines/channels/ChannelSegment;", "CoroutineDebuggingKt", "ICustomTabsCallbackDefault", "_CREATION"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BufferedChannelKt {
    private static final ChannelSegment<Object> WakelockPlusApiCompanionExternalSyntheticLambda0 = new ChannelSegment<>(-1, null, null, 0);
    public static final int ColorUtils = SystemPropsKt__SystemProps_commonKt.FlutterError$default("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);
    private static final int ToggleMessage = SystemPropsKt__SystemProps_commonKt.FlutterError$default("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12, null);
    public static final Symbol IsEnabledMessageCompanion = new Symbol("BUFFERED");
    private static final Symbol WakelockPlusApiCodec = new Symbol("SHOULD_BUFFER");
    private static final Symbol CoroutineDebuggingKt = new Symbol("S_RESUMING_BY_RCV");
    private static final Symbol _BOUNDARY = new Symbol("RESUMING_BY_EB");
    private static final Symbol WakelockPlusApiCompanionExternalSyntheticLambda1 = new Symbol("POISONED");
    private static final Symbol ToggleMessageCompanion = new Symbol("DONE_RCV");
    private static final Symbol Messages_gKt = new Symbol("INTERRUPTED_SEND");
    private static final Symbol WakelockPlusApi = new Symbol("INTERRUPTED_RCV");
    private static final Symbol FlutterError = new Symbol("CHANNEL_CLOSED");
    private static final Symbol ICustomTabsCallback = new Symbol("SUSPEND");
    private static final Symbol _CREATION = new Symbol("SUSPEND_NO_WAITER");
    private static final Symbol WakelockPlusApiCompanion = new Symbol("FAILED");
    private static final Symbol WakelockPlusApiCompanioncodec2 = new Symbol("NO_RECEIVE_RESULT");
    private static final Symbol ColorUtilsCompanion = new Symbol("CLOSE_HANDLER_CLOSED");
    private static final Symbol IsEnabledMessage = new Symbol("CLOSE_HANDLER_INVOKED");
    private static final Symbol ArtificialStackFrames = new Symbol("NO_CLOSE_CAUSE");

    public static final /* synthetic */ long ColorUtilsCompanion(long j, boolean z) {
        return (z ? Longs.MAX_POWER_OF_TWO : 0L) + j;
    }

    public static final /* synthetic */ long FlutterError(long j, int i) {
        return (((long) i) << 60) + j;
    }

    public static final /* synthetic */ long IsEnabledMessageCompanion(int i) {
        if (i == 0) {
            return 0L;
        }
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        return Long.MAX_VALUE;
    }

    public static final <E> KFunction<ChannelSegment<E>> ICustomTabsCallback() {
        return BufferedChannelKt$createSegmentFunction$1.FlutterError;
    }

    public static final /* synthetic */ ChannelSegment IsEnabledMessage(long j, ChannelSegment channelSegment) {
        BufferedChannel<E> bufferedChannel = channelSegment.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(bufferedChannel);
        return new ChannelSegment(j, channelSegment, bufferedChannel, 0);
    }

    public static final /* synthetic */ boolean ColorUtilsCompanion(CancellableContinuation cancellableContinuation, Object obj, Function1 function1) {
        Object objIsEnabledMessageCompanion = cancellableContinuation.IsEnabledMessageCompanion(obj, null, function1);
        if (objIsEnabledMessageCompanion == null) {
            return false;
        }
        cancellableContinuation.IsEnabledMessage(objIsEnabledMessageCompanion);
        return true;
    }

    static /* synthetic */ boolean IsEnabledMessage(CancellableContinuation cancellableContinuation, Object obj) {
        Object objIsEnabledMessageCompanion = cancellableContinuation.IsEnabledMessageCompanion(obj, null, null);
        if (objIsEnabledMessageCompanion == null) {
            return false;
        }
        cancellableContinuation.IsEnabledMessage(objIsEnabledMessageCompanion);
        return true;
    }

    public static final Symbol _BOUNDARY() {
        return FlutterError;
    }
}
