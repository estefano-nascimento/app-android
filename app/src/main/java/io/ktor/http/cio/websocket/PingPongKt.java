package io.ktor.http.cio.websocket;

import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import io.ktor.http.cio.websocket.Frame;
import io.ktor.util.cio.ByteBufferPoolKt;
import io.ktor.utils.io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.channels.ActorKt;
import kotlinx.coroutines.channels.ActorScope;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001aE\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\t*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013\u001a5\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\t*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00110\t2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0004\b\u0015\u0010\u0016\u001a5\u0010\u0018\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00140\t2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\"\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Ljava/nio/charset/CharsetEncoder;", "Ljava/nio/ByteBuffer;", "buffer", "", "content", "", "encodeOrFail", "(Ljava/nio/charset/CharsetEncoder;Ljava/nio/ByteBuffer;Ljava/lang/String;)V", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/channels/SendChannel;", "Lio/ktor/http/cio/websocket/Frame;", "outgoing", "", "periodMillis", "timeoutMillis", "Lio/ktor/utils/io/pool/ObjectPool;", "pool", "Lio/ktor/http/cio/websocket/Frame$Pong;", "pinger", "(Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/channels/SendChannel;JJLio/ktor/utils/io/pool/ObjectPool;)Lkotlinx/coroutines/channels/SendChannel;", "Lio/ktor/http/cio/websocket/Frame$Ping;", "ponger", "(Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/channels/SendChannel;Lio/ktor/utils/io/pool/ObjectPool;)Lkotlinx/coroutines/channels/SendChannel;", "encoder", "sendPing", "(Lkotlinx/coroutines/channels/SendChannel;Ljava/nio/ByteBuffer;Ljava/nio/charset/CharsetEncoder;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/CoroutineName;", "PingerCoroutineName", "Lkotlinx/coroutines/CoroutineName;", "PongerCoroutineName"}, k = 2, mv = {1, 4, 1})
public final class PingPongKt {
    private static final CoroutineName PongerCoroutineName = new CoroutineName("ws-ponger");
    private static final CoroutineName PingerCoroutineName = new CoroutineName("ws-pinger");

    /* JADX INFO: renamed from: io.ktor.http.cio.websocket.PingPongKt$ponger$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/ActorScope;", "Lio/ktor/http/cio/websocket/Frame$Ping;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PingPong.kt", FlutterError = "io.ktor.http.cio.websocket.PingPongKt$ponger$1", IsEnabledMessage = {0, 0, 1, 1}, IsEnabledMessageCompanion = {TsExtractor.TS_STREAM_TYPE_DTS, 35}, ToggleMessage = {"L$1", "L$2", "L$1", "L$2"}, ToggleMessageCompanion = {"$this$consume$iv$iv", "cause$iv$iv", "$this$consume$iv$iv", "cause$iv$iv"})
    static final class C04691 extends SuspendLambda implements Function2<ActorScope<Frame.Ping>, Continuation<? super Unit>, Object> {
        final /* synthetic */ SendChannel $outgoing;
        final /* synthetic */ ObjectPool $pool;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: Removed duplicated region for block: B:22:0x0068 A[Catch: all -> 0x009e, TryCatch #2 {all -> 0x009e, blocks: (B:7:0x001f, B:17:0x004f, B:20:0x0060, B:22:0x0068, B:25:0x0098, B:12:0x003b, B:16:0x0049), top: B:38:0x0009, outer: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0098 A[Catch: all -> 0x009e, TRY_LEAVE, TryCatch #2 {all -> 0x009e, blocks: (B:7:0x001f, B:17:0x004f, B:20:0x0060, B:22:0x0068, B:25:0x0098, B:12:0x003b, B:16:0x0049), top: B:38:0x0009, outer: #1 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0095 -> B:17:0x004f). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.label
                r2 = 0
                r3 = 1
                r4 = 2
                if (r1 == 0) goto L3f
                if (r1 == r3) goto L2b
                if (r1 != r4) goto L23
                java.lang.Object r1 = r11.L$3
                kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
                java.lang.Object r5 = r11.L$2
                java.lang.Throwable r5 = (java.lang.Throwable) r5
                java.lang.Object r6 = r11.L$1
                kotlinx.coroutines.channels.ReceiveChannel r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6
                java.lang.Object r7 = r11.L$0
                io.ktor.http.cio.websocket.PingPongKt$ponger$1 r7 = (io.ktor.http.cio.websocket.PingPongKt.C04691) r7
                kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> L9e
                goto L4f
            L23:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L2b:
                java.lang.Object r1 = r11.L$3
                kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
                java.lang.Object r5 = r11.L$2
                java.lang.Throwable r5 = (java.lang.Throwable) r5
                java.lang.Object r6 = r11.L$1
                kotlinx.coroutines.channels.ReceiveChannel r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6
                java.lang.Object r7 = r11.L$0
                io.ktor.http.cio.websocket.PingPongKt$ponger$1 r7 = (io.ktor.http.cio.websocket.PingPongKt.C04691) r7
                kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> L9e
                goto L60
            L3f:
                kotlin.ResultKt.throwOnFailure(r12)
                java.lang.Object r12 = r11.L$0
                kotlinx.coroutines.channels.ActorScope r12 = (kotlinx.coroutines.channels.ActorScope) r12
                r6 = r12
                kotlinx.coroutines.channels.ReceiveChannel r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> La5
                kotlinx.coroutines.channels.ChannelIterator r1 = r6.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> L9e
                r7 = r11
                r5 = r2
            L4f:
                r11.L$0 = r7     // Catch: java.lang.Throwable -> L9e
                r11.L$1 = r6     // Catch: java.lang.Throwable -> L9e
                r11.L$2 = r5     // Catch: java.lang.Throwable -> L9e
                r11.L$3 = r1     // Catch: java.lang.Throwable -> L9e
                r11.label = r3     // Catch: java.lang.Throwable -> L9e
                java.lang.Object r12 = r1.ColorUtils(r7)     // Catch: java.lang.Throwable -> L9e
                if (r12 != r0) goto L60
                return r0
            L60:
                java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch: java.lang.Throwable -> L9e
                boolean r12 = r12.booleanValue()     // Catch: java.lang.Throwable -> L9e
                if (r12 == 0) goto L98
                java.lang.Object r12 = r1.IsEnabledMessage()     // Catch: java.lang.Throwable -> L9e
                io.ktor.http.cio.websocket.Frame$Ping r12 = (io.ktor.http.cio.websocket.Frame.Ping) r12     // Catch: java.lang.Throwable -> L9e
                java.nio.ByteBuffer r12 = r12.getBuffer()     // Catch: java.lang.Throwable -> L9e
                io.ktor.utils.io.pool.ObjectPool r8 = r11.$pool     // Catch: java.lang.Throwable -> L9e
                r9 = 0
                java.nio.ByteBuffer r12 = io.ktor.util.NIOKt.copy$default(r12, r8, r9, r4, r2)     // Catch: java.lang.Throwable -> L9e
                kotlinx.coroutines.channels.SendChannel r8 = r11.$outgoing     // Catch: java.lang.Throwable -> L9e
                io.ktor.http.cio.websocket.Frame$Pong r9 = new io.ktor.http.cio.websocket.Frame$Pong     // Catch: java.lang.Throwable -> L9e
                io.ktor.http.cio.websocket.PingPongKt$ponger$1$invokeSuspend$$inlined$consumeEach$lambda$1 r10 = new io.ktor.http.cio.websocket.PingPongKt$ponger$1$invokeSuspend$$inlined$consumeEach$lambda$1     // Catch: java.lang.Throwable -> L9e
                r10.<init>()     // Catch: java.lang.Throwable -> L9e
                kotlinx.coroutines.DisposableHandle r10 = (kotlinx.coroutines.DisposableHandle) r10     // Catch: java.lang.Throwable -> L9e
                r9.<init>(r12, r10)     // Catch: java.lang.Throwable -> L9e
                r11.L$0 = r7     // Catch: java.lang.Throwable -> L9e
                r11.L$1 = r6     // Catch: java.lang.Throwable -> L9e
                r11.L$2 = r5     // Catch: java.lang.Throwable -> L9e
                r11.L$3 = r1     // Catch: java.lang.Throwable -> L9e
                r11.label = r4     // Catch: java.lang.Throwable -> L9e
                java.lang.Object r12 = r8.IsEnabledMessage(r9, r11)     // Catch: java.lang.Throwable -> L9e
                if (r12 != r0) goto L4f
                return r0
            L98:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L9e
                kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r6, r5)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> La5
                goto La5
            L9e:
                r12 = move-exception
                throw r12     // Catch: java.lang.Throwable -> La0
            La0:
                r0 = move-exception
                kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r6, r12)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> La5
                throw r0     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> La5
            La5:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.websocket.PingPongKt.C04691.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ActorScope<Frame.Ping> actorScope, Continuation<? super Unit> continuation) {
            return ((C04691) create(actorScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.checkNotNullParameter(continuation, "");
            C04691 c04691 = new C04691(this.$pool, this.$outgoing, continuation);
            c04691.L$0 = obj;
            return c04691;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04691(ObjectPool objectPool, SendChannel sendChannel, Continuation continuation) {
            super(2, continuation);
            this.$pool = objectPool;
            this.$outgoing = sendChannel;
        }
    }

    public static /* synthetic */ SendChannel ponger$default(CoroutineScope coroutineScope, SendChannel sendChannel, ObjectPool objectPool, int i, Object obj) {
        if ((i & 2) != 0) {
            objectPool = ByteBufferPoolKt.getKtorDefaultPool();
        }
        return ponger(coroutineScope, sendChannel, objectPool);
    }

    public static final SendChannel<Frame.Ping> ponger(CoroutineScope coroutineScope, SendChannel<? super Frame.Pong> sendChannel, ObjectPool<ByteBuffer> objectPool) {
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        Intrinsics.checkNotNullParameter(sendChannel, "");
        Intrinsics.checkNotNullParameter(objectPool, "");
        return ActorKt.IsEnabledMessageCompanion(coroutineScope, PongerCoroutineName, 5, CoroutineStart.LAZY, new C04691(objectPool, sendChannel, null), 8);
    }

    public static /* synthetic */ SendChannel pinger$default(CoroutineScope coroutineScope, SendChannel sendChannel, long j, long j2, ObjectPool objectPool, int i, Object obj) {
        if ((i & 8) != 0) {
            objectPool = ByteBufferPoolKt.getKtorDefaultPool();
        }
        return pinger(coroutineScope, sendChannel, j, j2, objectPool);
    }

    public static final SendChannel<Frame.Pong> pinger(CoroutineScope coroutineScope, SendChannel<? super Frame> sendChannel, long j, long j2, ObjectPool<ByteBuffer> objectPool) {
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        Intrinsics.checkNotNullParameter(sendChannel, "");
        Intrinsics.checkNotNullParameter(objectPool, "");
        final CompletableJob completableJobIsEnabledMessage$default = JobKt__JobKt.IsEnabledMessage$default(null, 1, null);
        SendChannel<Frame.Pong> sendChannelIsEnabledMessageCompanion = ActorKt.IsEnabledMessageCompanion(coroutineScope, completableJobIsEnabledMessage$default.plus(PingerCoroutineName), Integer.MAX_VALUE, CoroutineStart.LAZY, new PingPongKt$pinger$result$1(objectPool, j, j2, sendChannel, null), 8);
        CoroutineContext.Element element = coroutineScope.getCoroutineContext().get(Job.FlutterError);
        Intrinsics.checkNotNull(element);
        ((Job) element).invokeOnCompletion(new Function1<Throwable, Unit>() { // from class: io.ktor.http.cio.websocket.PingPongKt.pinger.1
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                completableJobIsEnabledMessage$default.cancel((CancellationException) null);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            {
                super(1);
            }
        });
        return sendChannelIsEnabledMessageCompanion;
    }

    static final /* synthetic */ Object sendPing(SendChannel<? super Frame.Ping> sendChannel, ByteBuffer byteBuffer, CharsetEncoder charsetEncoder, String str, Continuation<? super Unit> continuation) throws CharacterCodingException {
        byteBuffer.clear();
        charsetEncoder.reset();
        encodeOrFail(charsetEncoder, byteBuffer, str);
        byteBuffer.flip();
        Object objIsEnabledMessage = sendChannel.IsEnabledMessage(new Frame.Ping(byteBuffer), continuation);
        return objIsEnabledMessage == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessage : Unit.INSTANCE;
    }

    private static final void encodeOrFail(CharsetEncoder charsetEncoder, ByteBuffer byteBuffer, String str) throws CharacterCodingException {
        CoderResult coderResultEncode = charsetEncoder.encode(CharBuffer.wrap(str), byteBuffer, true);
        if (coderResultEncode.isError()) {
            coderResultEncode.throwException();
        } else if (coderResultEncode.isOverflow()) {
            coderResultEncode.throwException();
        }
    }
}
