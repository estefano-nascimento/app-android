package io.ktor.http.cio.websocket;

import io.ktor.http.cio.websocket.CloseReason;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.CoroutineName;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a@\u0010\u0007\u001a\u00020\u0003*\u00020\u00002'\u0010\u0006\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001¢\u0006\u0002\b\u0005H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\"\u0014\u0010\u000f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/http/cio/websocket/DefaultWebSocketSession;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "handler", "run", "(Lio/ktor/http/cio/websocket/DefaultWebSocketSession;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/CoroutineName;", "IncomingProcessorCoroutineName", "Lkotlinx/coroutines/CoroutineName;", "Lio/ktor/http/cio/websocket/CloseReason;", "NORMAL_CLOSE", "Lio/ktor/http/cio/websocket/CloseReason;", "OutgoingProcessorCoroutineName"}, k = 2, mv = {1, 4, 1})
public final class DefaultWebSocketSessionImplKt {
    private static final CoroutineName IncomingProcessorCoroutineName = new CoroutineName("ws-incoming-processor");
    private static final CoroutineName OutgoingProcessorCoroutineName = new CoroutineName("ws-outgoing-processor");
    private static final CloseReason NORMAL_CLOSE = new CloseReason(CloseReason.Codes.NORMAL, "OK");

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @io.ktor.util.InternalAPI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object run(io.ktor.http.cio.websocket.DefaultWebSocketSession r7, kotlin.jvm.functions.Function2<? super io.ktor.http.cio.websocket.DefaultWebSocketSession, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            boolean r0 = r9 instanceof io.ktor.http.cio.websocket.DefaultWebSocketSessionImplKt.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r9
            io.ktor.http.cio.websocket.DefaultWebSocketSessionImplKt$run$1 r0 = (io.ktor.http.cio.websocket.DefaultWebSocketSessionImplKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 + r2
            r0.label = r9
            goto L19
        L14:
            io.ktor.http.cio.websocket.DefaultWebSocketSessionImplKt$run$1 r0 = new io.ktor.http.cio.websocket.DefaultWebSocketSessionImplKt$run$1
            r0.<init>(r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L49
            if (r2 == r6) goto L41
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            kotlin.ResultKt.throwOnFailure(r9)
            goto L73
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            java.lang.Object r7 = r0.L$0
            io.ktor.http.cio.websocket.DefaultWebSocketSession r7 = (io.ktor.http.cio.websocket.DefaultWebSocketSession) r7
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L65
            goto L73
        L41:
            java.lang.Object r7 = r0.L$0
            io.ktor.http.cio.websocket.DefaultWebSocketSession r7 = (io.ktor.http.cio.websocket.DefaultWebSocketSession) r7
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L65
            goto L57
        L49:
            kotlin.ResultKt.throwOnFailure(r9)
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L65
            r0.label = r6     // Catch: java.lang.Throwable -> L65
            java.lang.Object r8 = r8.invoke(r7, r0)     // Catch: java.lang.Throwable -> L65
            if (r8 != r1) goto L57
            return r1
        L57:
            r8 = r7
            io.ktor.http.cio.websocket.WebSocketSession r8 = (io.ktor.http.cio.websocket.WebSocketSession) r8     // Catch: java.lang.Throwable -> L65
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L65
            r0.label = r4     // Catch: java.lang.Throwable -> L65
            java.lang.Object r7 = io.ktor.http.cio.websocket.WebSocketSessionKt.close$default(r8, r5, r0, r6, r5)     // Catch: java.lang.Throwable -> L65
            if (r7 != r1) goto L73
            return r1
        L65:
            r8 = move-exception
            io.ktor.http.cio.websocket.WebSocketSession r7 = (io.ktor.http.cio.websocket.WebSocketSession) r7
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r7 = io.ktor.http.cio.websocket.WebSocketSessionKt.closeExceptionally(r7, r8, r0)
            if (r7 != r1) goto L73
            return r1
        L73:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.websocket.DefaultWebSocketSessionImplKt.run(io.ktor.http.cio.websocket.DefaultWebSocketSession, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.websocket.DefaultWebSocketSessionImplKt$run$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\b\u001a\u0004\u0018\u00010\u0004*\u00020\u00002'\u0010\u0006\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001¢\u0006\u0002\b\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0087@¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lio/ktor/http/cio/websocket/DefaultWebSocketSession;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "handler", "continuation", "run", "(Lio/ktor/http/cio/websocket/DefaultWebSocketSession;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "run", ColorUtilsCompanion = "DefaultWebSocketSessionImpl.kt", FlutterError = "io.ktor.http.cio.websocket.DefaultWebSocketSessionImplKt", IsEnabledMessage = {0, 1}, IsEnabledMessageCompanion = {266, 267, 269}, ToggleMessage = {"L$0", "L$0"}, ToggleMessageCompanion = {"$this$run", "$this$run"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultWebSocketSessionImplKt.run(null, null, this);
        }

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }
    }
}
