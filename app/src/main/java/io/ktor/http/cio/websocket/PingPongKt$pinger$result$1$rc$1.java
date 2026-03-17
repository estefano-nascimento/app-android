package io.ktor.http.cio.websocket;

import java.nio.ByteBuffer;
import java.nio.charset.CharsetEncoder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ActorScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PingPong.kt", FlutterError = "io.ktor.http.cio.websocket.PingPongKt$pinger$result$1$rc$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {80, 84}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class PingPongKt$pinger$result$1$rc$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ByteBuffer $buffer;
    final /* synthetic */ CharsetEncoder $encoder;
    final /* synthetic */ String $pingMessage;
    final /* synthetic */ ActorScope $this_actor;
    int label;
    final /* synthetic */ PingPongKt$pinger$result$1 this$0;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0041 -> B:16:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r7)
            goto L44
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1a:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L39
        L1e:
            kotlin.ResultKt.throwOnFailure(r7)
            io.ktor.http.cio.websocket.PingPongKt$pinger$result$1 r7 = r6.this$0
            kotlinx.coroutines.channels.SendChannel r7 = r7.$outgoing
            java.nio.ByteBuffer r1 = r6.$buffer
            java.nio.charset.CharsetEncoder r4 = r6.$encoder
            java.lang.String r5 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            java.lang.String r5 = r6.$pingMessage
            r6.label = r3
            java.lang.Object r7 = io.ktor.http.cio.websocket.PingPongKt.sendPing(r7, r1, r4, r5, r6)
            if (r7 != r0) goto L39
            return r0
        L39:
            kotlinx.coroutines.channels.ActorScope r7 = r6.$this_actor
            r6.label = r2
            java.lang.Object r7 = r7.FlutterError(r6)
            if (r7 != r0) goto L44
            return r0
        L44:
            io.ktor.http.cio.websocket.Frame$Pong r7 = (io.ktor.http.cio.websocket.Frame.Pong) r7
            java.nio.ByteBuffer r7 = r7.getBuffer()
            java.nio.charset.Charset r1 = kotlin.text.Charsets.ISO_8859_1
            java.lang.String r7 = io.ktor.util.NIOKt.decodeString(r7, r1)
            java.lang.String r1 = r6.$pingMessage
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r1)
            if (r7 == 0) goto L39
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.websocket.PingPongKt$pinger$result$1$rc$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PingPongKt$pinger$result$1$rc$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "");
        return new PingPongKt$pinger$result$1$rc$1(this.this$0, this.$this_actor, this.$buffer, this.$encoder, this.$pingMessage, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PingPongKt$pinger$result$1$rc$1(PingPongKt$pinger$result$1 pingPongKt$pinger$result$1, ActorScope actorScope, ByteBuffer byteBuffer, CharsetEncoder charsetEncoder, String str, Continuation continuation) {
        super(2, continuation);
        this.this$0 = pingPongKt$pinger$result$1;
        this.$this_actor = actorScope;
        this.$buffer = byteBuffer;
        this.$encoder = charsetEncoder;
        this.$pingMessage = str;
    }
}
