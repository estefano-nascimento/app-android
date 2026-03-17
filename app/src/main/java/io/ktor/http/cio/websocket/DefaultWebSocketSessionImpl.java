package io.ktor.http.cio.websocket;

import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.appsamurai.storyly.exoplayer2.common.C;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.http.ContentDisposition;
import io.ktor.http.cio.websocket.CloseReason;
import io.ktor.http.cio.websocket.DefaultWebSocketSession;
import io.ktor.http.cio.websocket.Frame;
import io.ktor.util.cio.ByteBufferPoolKt;
import io.ktor.utils.io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes2.dex */
@WebSocketInternalAPI
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0007\u0018\u0000 j2\u00020\u00012\u00020\u0002:\u0001jB3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u0010H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u00102\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u0010H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0014J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u001d\u0010!\u001a\u00020 2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020 H\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010)\u001a\u00020\u00102\b\u0010(\u001a\u0004\u0018\u00010'H\u0082@ø\u0001\u0000¢\u0006\u0004\b)\u0010*J!\u0010.\u001a\u00020\u00102\u0010\u0010-\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030,0+H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0010H\u0017¢\u0006\u0004\b0\u0010$J\u000f\u00102\u001a\u000201H\u0002¢\u0006\u0004\b2\u00103R$\u00105\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030,048\u0002X\u0083\u0004¢\u0006\f\n\u0004\b5\u00106\u0012\u0004\b7\u0010$R\"\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'088\u0017X\u0097\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020'0=8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010A\u001a\u00020@8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010D\u001a\u00020C8\u0017X\u0097\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR$\u0010K\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030,0+8WX\u0097\u0004¢\u0006\f\u0012\u0004\bJ\u0010$\u001a\u0004\bH\u0010IR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\u000e0L8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020\u000e0O8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010QR$\u0010W\u001a\u0002012\u0006\u0010S\u001a\u0002018W@WX\u0096\u000e¢\u0006\f\u001a\u0004\bT\u00103\"\u0004\bU\u0010VR$\u0010\\\u001a\u00020\u00042\u0006\u0010S\u001a\u00020\u00048W@WX\u0096\u000e¢\u0006\f\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001d8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020\u000e0L8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b`\u0010NR*\u0010b\u001a\u00020\u00042\u0006\u0010a\u001a\u00020\u00048\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010Y\"\u0004\be\u0010[R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\t\u0010fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010gR\"\u0010\u0006\u001a\u00020\u00048\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010c\u001a\u0004\bh\u0010Y\"\u0004\bi\u0010[\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/http/cio/websocket/DefaultWebSocketSessionImpl;", "Lio/ktor/http/cio/websocket/DefaultWebSocketSession;", "Lio/ktor/http/cio/websocket/WebSocketSession;", "raw", "", "pingInterval", "timeoutMillis", "Lio/ktor/utils/io/pool/ObjectPool;", "Ljava/nio/ByteBuffer;", "pool", "<init>", "(Lio/ktor/http/cio/websocket/WebSocketSession;JJLio/ktor/utils/io/pool/ObjectPool;)V", "Lio/ktor/utils/io/core/BytePacketBuilder;", "packet", "Lio/ktor/http/cio/websocket/Frame;", "frame", "", "checkMaxFrameSize", "(Lio/ktor/utils/io/core/BytePacketBuilder;Lio/ktor/http/cio/websocket/Frame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flush", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "message", "goingAway", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "outgoingProcessorLoop", "processIncomingExtensions", "(Lio/ktor/http/cio/websocket/Frame;)Lio/ktor/http/cio/websocket/Frame;", "processOutgoingExtensions", "Lkotlinx/coroutines/channels/SendChannel;", "Lio/ktor/http/cio/websocket/Frame$Ping;", "ponger", "Lkotlinx/coroutines/Job;", "runIncomingProcessor", "(Lkotlinx/coroutines/channels/SendChannel;)Lkotlinx/coroutines/Job;", "runOrCancelPinger", "()V", "runOutgoingProcessor", "()Lkotlinx/coroutines/Job;", "Lio/ktor/http/cio/websocket/CloseReason;", Constants.REASON, "sendCloseSequence", "(Lio/ktor/http/cio/websocket/CloseReason;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lio/ktor/http/cio/websocket/WebSocketExtension;", "negotiatedExtensions", "start", "(Ljava/util/List;)V", "terminate", "", "tryClose", "()Z", "", "_extensions", "Ljava/util/List;", "get_extensions$annotations", "Lkotlinx/coroutines/Deferred;", "closeReason", "Lkotlinx/coroutines/Deferred;", "getCloseReason", "()Lkotlinx/coroutines/Deferred;", "Lkotlinx/coroutines/CompletableDeferred;", "closeReasonRef", "Lkotlinx/coroutines/CompletableDeferred;", "Lkotlinx/coroutines/CompletableJob;", "context", "Lkotlinx/coroutines/CompletableJob;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "getExtensions", "()Ljava/util/List;", "getExtensions$annotations", EventHubConstants.EventDataKeys.EXTENSIONS, "Lkotlinx/coroutines/channels/Channel;", "filtered", "Lkotlinx/coroutines/channels/Channel;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "getIncoming", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "incoming", "value", "getMasking", "setMasking", "(Z)V", "masking", "getMaxFrameSize", "()J", "setMaxFrameSize", "(J)V", "maxFrameSize", "getOutgoing", "()Lkotlinx/coroutines/channels/SendChannel;", "outgoing", "outgoingToBeProcessed", "newValue", "pingIntervalMillis", "J", "getPingIntervalMillis", "setPingIntervalMillis", "Lio/ktor/utils/io/pool/ObjectPool;", "Lio/ktor/http/cio/websocket/WebSocketSession;", "getTimeoutMillis", "setTimeoutMillis", "Companion"}, k = 1, mv = {1, 4, 1})
public final class DefaultWebSocketSessionImpl implements DefaultWebSocketSession, WebSocketSession {
    private final List<WebSocketExtension<?>> _extensions;
    private final Deferred<CloseReason> closeReason;
    private final CompletableDeferred<CloseReason> closeReasonRef;
    private volatile int closed;
    private final CompletableJob context;
    private final CoroutineContext coroutineContext;
    private final Channel<Frame> filtered;
    private final Channel<Frame> outgoingToBeProcessed;
    private long pingIntervalMillis;
    volatile Object pinger;
    private final ObjectPool<ByteBuffer> pool;
    private final WebSocketSession raw;
    private volatile int started;
    private long timeoutMillis;
    private static final Frame.Pong EmptyPong = new Frame.Pong(new byte[0], NonDisposableHandle.INSTANCE);
    static final AtomicReferenceFieldUpdater pinger$FU = AtomicReferenceFieldUpdater.newUpdater(DefaultWebSocketSessionImpl.class, Object.class, "pinger");
    private static final AtomicIntegerFieldUpdater closed$FU = AtomicIntegerFieldUpdater.newUpdater(DefaultWebSocketSessionImpl.class, "closed");
    private static final AtomicIntegerFieldUpdater started$FU = AtomicIntegerFieldUpdater.newUpdater(DefaultWebSocketSessionImpl.class, "started");

    @ExperimentalWebSocketExtensionApi
    public static /* synthetic */ void getExtensions$annotations() {
    }

    @ExperimentalWebSocketExtensionApi
    private static /* synthetic */ void get_extensions$annotations() {
    }

    public DefaultWebSocketSessionImpl(WebSocketSession webSocketSession, long j, long j2, ObjectPool<ByteBuffer> objectPool) {
        Intrinsics.checkNotNullParameter(webSocketSession, "");
        Intrinsics.checkNotNullParameter(objectPool, "");
        this.raw = webSocketSession;
        this.timeoutMillis = j2;
        this.pool = objectPool;
        this.pinger = null;
        CompletableDeferred<CloseReason> completableDeferredIsEnabledMessageCompanion = CompletableDeferredKt.IsEnabledMessageCompanion();
        this.closeReasonRef = completableDeferredIsEnabledMessageCompanion;
        this.filtered = ChannelKt.ColorUtilsCompanion(8, null, 6);
        this.outgoingToBeProcessed = ChannelKt.ColorUtilsCompanion(8, null, 6);
        this.closed = 0;
        CompletableJob completableJobIsEnabledMessage = JobKt.IsEnabledMessage((Job) webSocketSession.getCoroutineContext().get(Job.FlutterError));
        this.context = completableJobIsEnabledMessage;
        this._extensions = new ArrayList();
        this.started = 0;
        this.coroutineContext = webSocketSession.getCoroutineContext().plus(completableJobIsEnabledMessage).plus(new CoroutineName("ws-default"));
        this.closeReason = completableDeferredIsEnabledMessageCompanion;
        this.pingIntervalMillis = j;
    }

    @Override // io.ktor.http.cio.websocket.WebSocketSession
    public final Object send(Frame frame, Continuation<? super Unit> continuation) {
        return DefaultWebSocketSession.DefaultImpls.send(this, frame, continuation);
    }

    public /* synthetic */ DefaultWebSocketSessionImpl(WebSocketSession webSocketSession, long j, long j2, ObjectPool objectPool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(webSocketSession, (i & 2) != 0 ? -1L : j, (i & 4) != 0 ? C.DEFAULT_SEEK_FORWARD_INCREMENT_MS : j2, (i & 8) != 0 ? ByteBufferPoolKt.getKtorDefaultPool() : objectPool);
    }

    @Override // io.ktor.http.cio.websocket.WebSocketSession
    public final ReceiveChannel<Frame> getIncoming() {
        return this.filtered;
    }

    @Override // io.ktor.http.cio.websocket.WebSocketSession
    public final SendChannel<Frame> getOutgoing() {
        return this.outgoingToBeProcessed;
    }

    @Override // io.ktor.http.cio.websocket.WebSocketSession
    public final boolean getMasking() {
        return this.raw.getMasking();
    }

    @Override // io.ktor.http.cio.websocket.WebSocketSession
    public final void setMasking(boolean z) {
        this.raw.setMasking(z);
    }

    @Override // io.ktor.http.cio.websocket.WebSocketSession
    public final long getMaxFrameSize() {
        return this.raw.getMaxFrameSize();
    }

    @Override // io.ktor.http.cio.websocket.WebSocketSession
    public final void setMaxFrameSize(long j) {
        this.raw.setMaxFrameSize(j);
    }

    @Override // io.ktor.http.cio.websocket.DefaultWebSocketSession
    public final void start(List<? extends WebSocketExtension<?>> negotiatedExtensions) {
        Intrinsics.checkNotNullParameter(negotiatedExtensions, "");
        if (!started$FU.compareAndSet(this, 0, 1)) {
            throw new IllegalStateException("WebSocket session is already started.".toString());
        }
        this._extensions.addAll(negotiatedExtensions);
        runOrCancelPinger();
        runIncomingProcessor(PingPongKt.ponger(this, getOutgoing(), this.pool));
        runOutgoingProcessor();
    }

    @Override // io.ktor.http.cio.websocket.DefaultWebSocketSession
    public final void setPingIntervalMillis(long j) {
        this.pingIntervalMillis = j;
        runOrCancelPinger();
    }

    public static /* synthetic */ Object goingAway$default(DefaultWebSocketSessionImpl defaultWebSocketSessionImpl, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "Server is going down";
        }
        return defaultWebSocketSessionImpl.goingAway(str, continuation);
    }

    public final Object goingAway(String str, Continuation<? super Unit> continuation) throws Throwable {
        Object objSendCloseSequence = sendCloseSequence(new CloseReason(CloseReason.Codes.GOING_AWAY, str), continuation);
        return objSendCloseSequence == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendCloseSequence : Unit.INSTANCE;
    }

    @Override // io.ktor.http.cio.websocket.WebSocketSession
    public final Object flush(Continuation<? super Unit> continuation) {
        Object objFlush = this.raw.flush(continuation);
        return objFlush == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFlush : Unit.INSTANCE;
    }

    @Override // io.ktor.http.cio.websocket.WebSocketSession
    @Deprecated(message = "Use cancel() instead.", replaceWith = @ReplaceWith(expression = "cancel()", imports = {"kotlinx.coroutines.cancel"}))
    public final void terminate() {
        this.context.cancel((CancellationException) null);
        CoroutineScopeKt.IsEnabledMessage(this.raw, (CancellationException) null);
    }

    private final Job runIncomingProcessor(SendChannel<? super Frame.Ping> ponger) {
        return BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this, DefaultWebSocketSessionImplKt.IncomingProcessorCoroutineName.plus(Dispatchers.ColorUtils()), null, new C04661(ponger, null), 2, null);
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl$runIncomingProcessor$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "DefaultWebSocketSessionImpl.kt", FlutterError = "io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl$runIncomingProcessor$1", IsEnabledMessage = {0, 0, 1, 1, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6}, IsEnabledMessageCompanion = {277, 114, 156, 118, 119, 121, 141, 156, 156, 156, 156}, ToggleMessage = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$3", "L$4", "L$0", "L$1", "L$3", "L$4", "L$0", "L$1", "L$3", "L$4", "L$6", "L$0", "L$1", "L$3", "L$4"}, ToggleMessageCompanion = {"last", "closeFramePresented", "last", "closeFramePresented", "last", "closeFramePresented", "$this$consume$iv$iv", "cause$iv$iv", "last", "closeFramePresented", "$this$consume$iv$iv", "cause$iv$iv", "last", "closeFramePresented", "$this$consume$iv$iv", "cause$iv$iv", "frame", "last", "closeFramePresented", "$this$consume$iv$iv", "cause$iv$iv"})
    static final class C04661 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SendChannel $ponger;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: Code restructure failed: missing block: B:159:0x010b, code lost:
        
            r0 = r7;
            r7 = r9;
            r9 = r10;
            r10 = r11;
            r11 = r12;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Not initialized variable reg: 10, insn: 0x02e4: MOVE (r11 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:111:0x02e2 */
        /* JADX WARN: Not initialized variable reg: 11, insn: 0x02e3: MOVE (r12 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:111:0x02e2 */
        /* JADX WARN: Not initialized variable reg: 8, insn: 0x02e2: MOVE (r9 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]), block:B:111:0x02e2 */
        /* JADX WARN: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0121 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0122  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x012f A[Catch: all -> 0x02df, TRY_LEAVE, TryCatch #7 {all -> 0x02df, blocks: (B:33:0x010b, B:37:0x0127, B:39:0x012f, B:42:0x0139, B:44:0x0149, B:45:0x014d, B:49:0x0167, B:64:0x01af, B:66:0x01b7, B:69:0x01cd, B:73:0x01d5, B:76:0x01ed, B:97:0x0299), top: B:156:0x010b }] */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0179  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x018d  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x0219 A[Catch: all -> 0x0295, TryCatch #1 {all -> 0x0295, blocks: (B:80:0x0213, B:82:0x0219, B:84:0x021f, B:85:0x0225, B:87:0x023c, B:89:0x0242, B:92:0x026f), top: B:147:0x0213 }] */
        /* JADX WARN: Removed duplicated region for block: B:87:0x023c A[Catch: all -> 0x0295, TryCatch #1 {all -> 0x0295, blocks: (B:80:0x0213, B:82:0x0219, B:84:0x021f, B:85:0x0225, B:87:0x023c, B:89:0x0242, B:92:0x026f), top: B:147:0x0213 }] */
        /* JADX WARN: Removed duplicated region for block: B:97:0x0299 A[Catch: all -> 0x02df, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x02df, blocks: (B:33:0x010b, B:37:0x0127, B:39:0x012f, B:42:0x0139, B:44:0x0149, B:45:0x014d, B:49:0x0167, B:64:0x01af, B:66:0x01b7, B:69:0x01cd, B:73:0x01d5, B:76:0x01ed, B:97:0x0299), top: B:156:0x010b }] */
        /* JADX WARN: Type inference failed for: r13v12, types: [T, io.ktor.utils.io.core.BytePacketBuilder] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x01b5 -> B:10:0x0041). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x01ea -> B:10:0x0041). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r25) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 994
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl.C04661.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04661) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.checkNotNullParameter(continuation, "");
            return DefaultWebSocketSessionImpl.this.new C04661(this.$ponger, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04661(SendChannel sendChannel, Continuation continuation) {
            super(2, continuation);
            this.$ponger = sendChannel;
        }
    }

    private final Job runOutgoingProcessor() {
        return BuildersKt.ColorUtilsCompanion(this, DefaultWebSocketSessionImplKt.OutgoingProcessorCoroutineName.plus(Dispatchers.ColorUtils()), CoroutineStart.UNDISPATCHED, new C04671(null));
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "DefaultWebSocketSessionImpl.kt", FlutterError = "io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {166, 176, 176, 176, 176, 176, 173, 176, 176}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class C04671 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        /* JADX WARN: Removed duplicated region for block: B:22:0x0055 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 312
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl.C04671.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04671) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.checkNotNullParameter(continuation, "");
            return DefaultWebSocketSessionImpl.this.new C04671(continuation);
        }

        C04671(Continuation continuation) {
            super(2, continuation);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0069 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00b0 -> B:14:0x0037). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final /* synthetic */ java.lang.Object outgoingProcessorLoop(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl.C04651
            if (r0 == 0) goto L14
            r0 = r10
            io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl$outgoingProcessorLoop$1 r0 = (io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl.C04651) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.label
            int r10 = r10 + r2
            r0.label = r10
            goto L19
        L14:
            io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl$outgoingProcessorLoop$1 r0 = new io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl$outgoingProcessorLoop$1
            r0.<init>(r10)
        L19:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L53
            if (r2 == r5) goto L47
            if (r2 == r4) goto L42
            if (r2 != r3) goto L3a
            java.lang.Object r2 = r0.L$1
            kotlinx.coroutines.channels.ChannelIterator r2 = (kotlinx.coroutines.channels.ChannelIterator) r2
            java.lang.Object r6 = r0.L$0
            io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl r6 = (io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl) r6
            kotlin.ResultKt.throwOnFailure(r10)
        L37:
            r10 = r2
            r2 = r6
            goto L5d
        L3a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L42:
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lb3
        L47:
            java.lang.Object r2 = r0.L$1
            kotlinx.coroutines.channels.ChannelIterator r2 = (kotlinx.coroutines.channels.ChannelIterator) r2
            java.lang.Object r6 = r0.L$0
            io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl r6 = (io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl) r6
            kotlin.ResultKt.throwOnFailure(r10)
            goto L6e
        L53:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlinx.coroutines.channels.Channel<io.ktor.http.cio.websocket.Frame> r10 = r9.outgoingToBeProcessed
            kotlinx.coroutines.channels.ChannelIterator r10 = r10.WakelockPlusApiCompanionExternalSyntheticLambda1()
            r2 = r9
        L5d:
            r0.L$0 = r2
            r0.L$1 = r10
            r0.label = r5
            java.lang.Object r6 = r10.ColorUtils(r0)
            if (r6 != r1) goto L6a
            return r1
        L6a:
            r8 = r2
            r2 = r10
            r10 = r6
            r6 = r8
        L6e:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto Lb3
            java.lang.Object r10 = r2.IsEnabledMessage()
            io.ktor.http.cio.websocket.Frame r10 = (io.ktor.http.cio.websocket.Frame) r10
            boolean r7 = r10 instanceof io.ktor.http.cio.websocket.Frame.Close
            if (r7 == 0) goto L94
            io.ktor.http.cio.websocket.Frame$Close r10 = (io.ktor.http.cio.websocket.Frame.Close) r10
            io.ktor.http.cio.websocket.CloseReason r10 = io.ktor.http.cio.websocket.FrameCommonKt.readReason(r10)
            r2 = 0
            r0.L$0 = r2
            r0.L$1 = r2
            r0.label = r4
            java.lang.Object r10 = r6.sendCloseSequence(r10, r0)
            if (r10 != r1) goto Lb3
            return r1
        L94:
            boolean r7 = r10 instanceof io.ktor.http.cio.websocket.Frame.Text
            if (r7 != 0) goto L9c
            boolean r7 = r10 instanceof io.ktor.http.cio.websocket.Frame.Binary
            if (r7 == 0) goto La0
        L9c:
            io.ktor.http.cio.websocket.Frame r10 = r6.processOutgoingExtensions(r10)
        La0:
            io.ktor.http.cio.websocket.WebSocketSession r7 = r6.raw
            kotlinx.coroutines.channels.SendChannel r7 = r7.getOutgoing()
            r0.L$0 = r6
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r10 = r7.IsEnabledMessage(r10, r0)
            if (r10 != r1) goto L37
            return r1
        Lb3:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl.outgoingProcessorLoop(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final /* synthetic */ java.lang.Object sendCloseSequence(io.ktor.http.cio.websocket.CloseReason r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl.C04681
            if (r0 == 0) goto L14
            r0 = r6
            io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl$sendCloseSequence$1 r0 = (io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl.C04681) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 + r2
            r0.label = r6
            goto L19
        L14:
            io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl$sendCloseSequence$1 r0 = new io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl$sendCloseSequence$1
            r0.<init>(r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r5 = r0.L$1
            io.ktor.http.cio.websocket.CloseReason r5 = (io.ktor.http.cio.websocket.CloseReason) r5
            java.lang.Object r0 = r0.L$0
            io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl r0 = (io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl) r0
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L32
            goto L80
        L32:
            r6 = move-exception
            goto L8a
        L34:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3c:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = r4.tryClose()
            if (r6 != 0) goto L48
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L48:
            kotlinx.coroutines.CompletableJob r6 = r4.context
            r6.IsEnabledMessage()
            if (r5 != 0) goto L58
            io.ktor.http.cio.websocket.CloseReason r5 = new io.ktor.http.cio.websocket.CloseReason
            io.ktor.http.cio.websocket.CloseReason$Codes r6 = io.ktor.http.cio.websocket.CloseReason.Codes.NORMAL
            java.lang.String r2 = ""
            r5.<init>(r6, r2)
        L58:
            r4.runOrCancelPinger()     // Catch: java.lang.Throwable -> L88
            short r6 = r5.getCode()     // Catch: java.lang.Throwable -> L88
            io.ktor.http.cio.websocket.CloseReason$Codes r2 = io.ktor.http.cio.websocket.CloseReason.Codes.CLOSED_ABNORMALLY     // Catch: java.lang.Throwable -> L88
            short r2 = r2.getCode()     // Catch: java.lang.Throwable -> L88
            if (r6 == r2) goto L7f
            io.ktor.http.cio.websocket.WebSocketSession r6 = r4.raw     // Catch: java.lang.Throwable -> L88
            kotlinx.coroutines.channels.SendChannel r6 = r6.getOutgoing()     // Catch: java.lang.Throwable -> L88
            io.ktor.http.cio.websocket.Frame$Close r2 = new io.ktor.http.cio.websocket.Frame$Close     // Catch: java.lang.Throwable -> L88
            r2.<init>(r5)     // Catch: java.lang.Throwable -> L88
            r0.L$0 = r4     // Catch: java.lang.Throwable -> L88
            r0.L$1 = r5     // Catch: java.lang.Throwable -> L88
            r0.label = r3     // Catch: java.lang.Throwable -> L88
            java.lang.Object r6 = r6.IsEnabledMessage(r2, r0)     // Catch: java.lang.Throwable -> L88
            if (r6 != r1) goto L7f
            return r1
        L7f:
            r0 = r4
        L80:
            kotlinx.coroutines.CompletableDeferred<io.ktor.http.cio.websocket.CloseReason> r6 = r0.closeReasonRef
            r6.ColorUtilsCompanion(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L88:
            r6 = move-exception
            r0 = r4
        L8a:
            kotlinx.coroutines.CompletableDeferred<io.ktor.http.cio.websocket.CloseReason> r0 = r0.closeReasonRef
            r0.ColorUtilsCompanion(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl.sendCloseSequence(io.ktor.http.cio.websocket.CloseReason, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final boolean tryClose() {
        return closed$FU.compareAndSet(this, 0, 1);
    }

    private final void runOrCancelPinger() {
        SendChannel<Frame.Pong> sendChannelPinger;
        do {
            long pingIntervalMillis = getPingIntervalMillis();
            sendChannelPinger = (this.closed == 0 && pingIntervalMillis >= 0) ? PingPongKt.pinger(this, this.raw.getOutgoing(), pingIntervalMillis, getTimeoutMillis(), this.pool) : null;
            SendChannel sendChannel = (SendChannel) pinger$FU.getAndSet(this, sendChannelPinger);
            if (sendChannel != null) {
                sendChannel.ColorUtilsCompanion((Throwable) null);
            }
            if (sendChannelPinger != null) {
                sendChannelPinger.IsEnabledMessage(EmptyPong);
            }
            if (this.closed == 0) {
                return;
            }
        } while (sendChannelPinger != null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final /* synthetic */ java.lang.Object checkMaxFrameSize(io.ktor.utils.io.core.BytePacketBuilder r9, io.ktor.http.cio.websocket.Frame r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) throws io.ktor.http.cio.websocket.WebSocketReader.FrameTooBigException {
        /*
            r8 = this;
            boolean r0 = r11 instanceof io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r11
            io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl$checkMaxFrameSize$1 r0 = (io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r11 = r0.label
            int r11 = r11 + r2
            r0.label = r11
            goto L19
        L14:
            io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl$checkMaxFrameSize$1 r0 = new io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl$checkMaxFrameSize$1
            r0.<init>(r11)
        L19:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 == r3) goto L2e
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L2e:
            int r9 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r11)
            goto L8d
        L34:
            kotlin.ResultKt.throwOnFailure(r11)
            java.nio.ByteBuffer r10 = r10.getBuffer()
            int r10 = r10.remaining()
            if (r9 == 0) goto L50
            int r11 = r9.getSize()
            java.lang.Integer r11 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r11)
            if (r11 == 0) goto L50
            int r11 = r11.intValue()
            goto L51
        L50:
            r11 = 0
        L51:
            int r10 = r10 + r11
            long r4 = (long) r10
            long r6 = r8.getMaxFrameSize()
            int r11 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r11 <= 0) goto L96
            if (r9 == 0) goto L60
            r9.release()
        L60:
            io.ktor.http.cio.websocket.CloseReason$Codes r9 = io.ktor.http.cio.websocket.CloseReason.Codes.TOO_BIG
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r2 = "Frame is too big: "
            r11.<init>(r2)
            r11.append(r10)
            java.lang.String r2 = ". Max size is "
            r11.append(r2)
            long r4 = r8.getMaxFrameSize()
            r11.append(r4)
            io.ktor.http.cio.websocket.CloseReason r2 = new io.ktor.http.cio.websocket.CloseReason
            java.lang.String r11 = r11.toString()
            r2.<init>(r9, r11)
            r0.I$0 = r10
            r0.label = r3
            java.lang.Object r9 = io.ktor.http.cio.websocket.WebSocketSessionKt.close(r8, r2, r0)
            if (r9 != r1) goto L8c
            return r1
        L8c:
            r9 = r10
        L8d:
            io.ktor.http.cio.websocket.WebSocketReader$FrameTooBigException r10 = new io.ktor.http.cio.websocket.WebSocketReader$FrameTooBigException
            long r0 = (long) r9
            r10.<init>(r0)
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            throw r10
        L96:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl.checkMaxFrameSize(io.ktor.utils.io.core.BytePacketBuilder, io.ktor.http.cio.websocket.Frame, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ExperimentalWebSocketExtensionApi
    public final Frame processIncomingExtensions(Frame frame) {
        Iterator<T> it = getExtensions().iterator();
        while (it.hasNext()) {
            frame = ((WebSocketExtension) it.next()).processIncomingFrame(frame);
        }
        return frame;
    }

    @ExperimentalWebSocketExtensionApi
    private final Frame processOutgoingExtensions(Frame frame) {
        Iterator<T> it = getExtensions().iterator();
        while (it.hasNext()) {
            frame = ((WebSocketExtension) it.next()).processOutgoingFrame(frame);
        }
        return frame;
    }

    @Override // io.ktor.http.cio.websocket.DefaultWebSocketSession
    public final void setTimeoutMillis(long j) {
        this.timeoutMillis = j;
    }

    @Override // io.ktor.http.cio.websocket.DefaultWebSocketSession
    public final long getTimeoutMillis() {
        return this.timeoutMillis;
    }

    @Override // io.ktor.http.cio.websocket.DefaultWebSocketSession
    public final long getPingIntervalMillis() {
        return this.pingIntervalMillis;
    }

    @Override // io.ktor.http.cio.websocket.WebSocketSession
    public final List<WebSocketExtension<?>> getExtensions() {
        return this._extensions;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl$checkMaxFrameSize$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0082@¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lio/ktor/utils/io/core/BytePacketBuilder;", "packet", "Lio/ktor/http/cio/websocket/Frame;", "frame", "Lkotlin/coroutines/Continuation;", "", "continuation", "", "checkMaxFrameSize", "(Lio/ktor/utils/io/core/BytePacketBuilder;Lio/ktor/http/cio/websocket/Frame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "checkMaxFrameSize", ColorUtilsCompanion = "DefaultWebSocketSessionImpl.kt", FlutterError = "io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {243}, ToggleMessage = {"I$0"}, ToggleMessageCompanion = {ContentDisposition.Parameters.Size})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultWebSocketSessionImpl.this.checkMaxFrameSize(null, null, this);
        }

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl$outgoingProcessorLoop$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0082@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/coroutines/Continuation;", "", "continuation", "", "outgoingProcessorLoop", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "outgoingProcessorLoop", ColorUtilsCompanion = "DefaultWebSocketSessionImpl.kt", FlutterError = "io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl", IsEnabledMessage = {0, 2}, IsEnabledMessageCompanion = {182, 185, 193}, ToggleMessage = {"L$0", "L$0"}, ToggleMessageCompanion = {"this", "this"})
    static final class C04651 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultWebSocketSessionImpl.this.outgoingProcessorLoop(this);
        }

        C04651(Continuation continuation) {
            super(continuation);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl$sendCloseSequence$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0082@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lio/ktor/http/cio/websocket/CloseReason;", Constants.REASON, "Lkotlin/coroutines/Continuation;", "", "continuation", "", "sendCloseSequence", "(Lio/ktor/http/cio/websocket/CloseReason;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "sendCloseSequence", ColorUtilsCompanion = "DefaultWebSocketSessionImpl.kt", FlutterError = "io.ktor.http.cio.websocket.DefaultWebSocketSessionImpl", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {206}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"this", "reasonToSend"})
    static final class C04681 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultWebSocketSessionImpl.this.sendCloseSequence(null, this);
        }

        C04681(Continuation continuation) {
            super(continuation);
        }
    }

    @Override // io.ktor.http.cio.websocket.DefaultWebSocketSession
    public final Deferred<CloseReason> getCloseReason() {
        return this.closeReason;
    }
}
