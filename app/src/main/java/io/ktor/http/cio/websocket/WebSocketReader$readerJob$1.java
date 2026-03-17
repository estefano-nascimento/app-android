package io.ktor.http.cio.websocket;

import io.ktor.http.cio.websocket.WebSocketReader;
import io.ktor.util.cio.ChannelIOException;
import io.ktor.utils.io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "WebSocketReader.kt", FlutterError = "io.ktor.http.cio.websocket.WebSocketReader$readerJob$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {41}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"buffer"})
final class WebSocketReader$readerJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ObjectPool $pool;
    Object L$0;
    int label;
    final /* synthetic */ WebSocketReader this$0;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        ByteBuffer byteBuffer;
        WebSocketReader.FrameTooBigException e;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ByteBuffer byteBuffer2 = (ByteBuffer) this.$pool.borrow();
                try {
                    WebSocketReader webSocketReader = this.this$0;
                    this.L$0 = byteBuffer2;
                    this.label = 1;
                    if (webSocketReader.readLoop(byteBuffer2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (WebSocketReader.FrameTooBigException e2) {
                    byteBuffer = byteBuffer2;
                    e = e2;
                    this.this$0.queue.ColorUtilsCompanion((Throwable) e);
                    this.$pool.recycle(byteBuffer);
                    this.this$0.queue.ColorUtilsCompanion((Throwable) null);
                    return Unit.INSTANCE;
                } catch (ChannelIOException unused) {
                    byteBuffer = byteBuffer2;
                    this.this$0.queue.cancel(null);
                    this.$pool.recycle(byteBuffer);
                    this.this$0.queue.ColorUtilsCompanion((Throwable) null);
                    return Unit.INSTANCE;
                } catch (ClosedChannelException | CancellationException unused2) {
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
                byteBuffer = byteBuffer2;
            } else if (i == 1) {
                byteBuffer = (ByteBuffer) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (WebSocketReader.FrameTooBigException e3) {
                    e = e3;
                    this.this$0.queue.ColorUtilsCompanion((Throwable) e);
                } catch (ChannelIOException unused3) {
                    this.this$0.queue.cancel(null);
                } catch (ClosedChannelException | CancellationException unused4) {
                } catch (Throwable th3) {
                    th = th3;
                    throw th;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.$pool.recycle(byteBuffer);
            this.this$0.queue.ColorUtilsCompanion((Throwable) null);
            return Unit.INSTANCE;
        } catch (Throwable th4) {
            this.$pool.recycle(coroutine_suspended);
            this.this$0.queue.ColorUtilsCompanion((Throwable) null);
            throw th4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WebSocketReader$readerJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "");
        return new WebSocketReader$readerJob$1(this.this$0, this.$pool, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebSocketReader$readerJob$1(WebSocketReader webSocketReader, ObjectPool objectPool, Continuation continuation) {
        super(2, continuation);
        this.this$0 = webSocketReader;
        this.$pool = objectPool;
    }
}
