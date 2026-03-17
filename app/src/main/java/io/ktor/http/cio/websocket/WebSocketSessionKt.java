package io.ktor.http.cio.websocket;

import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.http.cio.websocket.CloseReason;
import io.ktor.http.cio.websocket.Frame;
import io.ktor.util.InternalAPI;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u001a!\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\b\u001a\u001f\u0010\t\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\b\u001a3\u0010\r\u001a\u00028\u0000\"\f\b\u0000\u0010\u000b*\u0006\u0012\u0002\b\u00030\n*\u00020\u00002\u0010\u0010\r\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\fH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a5\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\f\b\u0000\u0010\u000b*\u0006\u0012\u0002\b\u00030\n*\u00020\u00002\u0010\u0010\r\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\fH\u0007¢\u0006\u0004\b\u000f\u0010\u000e\u001a\u001f\u0010\u0012\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0012\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0014H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/http/cio/websocket/WebSocketSession;", "Lio/ktor/http/cio/websocket/CloseReason;", Constants.REASON, "", "close", "(Lio/ktor/http/cio/websocket/WebSocketSession;Lio/ktor/http/cio/websocket/CloseReason;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "cause", "(Lio/ktor/http/cio/websocket/WebSocketSession;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closeExceptionally", "Lio/ktor/http/cio/websocket/WebSocketExtension;", "T", "Lio/ktor/http/cio/websocket/WebSocketExtensionFactory;", "extension", "(Lio/ktor/http/cio/websocket/WebSocketSession;Lio/ktor/http/cio/websocket/WebSocketExtensionFactory;)Lio/ktor/http/cio/websocket/WebSocketExtension;", "extensionOrNull", "", "content", "send", "(Lio/ktor/http/cio/websocket/WebSocketSession;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "(Lio/ktor/http/cio/websocket/WebSocketSession;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 2, mv = {1, 4, 1})
public final class WebSocketSessionKt {
    @ExperimentalWebSocketExtensionApi
    public static final <T extends WebSocketExtension<?>> T extension(WebSocketSession webSocketSession, WebSocketExtensionFactory<?, T> webSocketExtensionFactory) {
        Intrinsics.checkNotNullParameter(webSocketSession, "");
        Intrinsics.checkNotNullParameter(webSocketExtensionFactory, "");
        T t = (T) extensionOrNull(webSocketSession, webSocketExtensionFactory);
        if (t != null) {
            return t;
        }
        StringBuilder sb = new StringBuilder("Extension ");
        sb.append(webSocketExtensionFactory);
        sb.append(" not found.");
        throw new IllegalStateException(sb.toString().toString());
    }

    @ExperimentalWebSocketExtensionApi
    public static final <T extends WebSocketExtension<?>> T extensionOrNull(WebSocketSession webSocketSession, WebSocketExtensionFactory<?, T> webSocketExtensionFactory) {
        Object next;
        Intrinsics.checkNotNullParameter(webSocketSession, "");
        Intrinsics.checkNotNullParameter(webSocketExtensionFactory, "");
        Iterator<T> it = webSocketSession.getExtensions().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((WebSocketExtension) next).getFactory().getKey() == webSocketExtensionFactory.getKey()) {
                break;
            }
        }
        return (T) (next instanceof WebSocketExtension ? next : null);
    }

    public static final Object send(WebSocketSession webSocketSession, String str, Continuation<? super Unit> continuation) {
        Object objSend = webSocketSession.send(new Frame.Text(str), continuation);
        return objSend == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
    }

    public static final Object send(WebSocketSession webSocketSession, byte[] bArr, Continuation<? super Unit> continuation) {
        Object objSend = webSocketSession.send(new Frame.Binary(true, bArr), continuation);
        return objSend == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object close(io.ktor.http.cio.websocket.WebSocketSession r5, io.ktor.http.cio.websocket.CloseReason r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            boolean r0 = r7 instanceof io.ktor.http.cio.websocket.WebSocketSessionKt.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r7
            io.ktor.http.cio.websocket.WebSocketSessionKt$close$1 r0 = (io.ktor.http.cio.websocket.WebSocketSessionKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 + r2
            r0.label = r7
            goto L19
        L14:
            io.ktor.http.cio.websocket.WebSocketSessionKt$close$1 r0 = new io.ktor.http.cio.websocket.WebSocketSessionKt$close$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L5e
            goto L5e
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            java.lang.Object r5 = r0.L$0
            io.ktor.http.cio.websocket.WebSocketSession r5 = (io.ktor.http.cio.websocket.WebSocketSession) r5
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L5e
            goto L52
        L3d:
            kotlin.ResultKt.throwOnFailure(r7)
            io.ktor.http.cio.websocket.Frame$Close r7 = new io.ktor.http.cio.websocket.Frame$Close     // Catch: java.lang.Throwable -> L5e
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L5e
            io.ktor.http.cio.websocket.Frame r7 = (io.ktor.http.cio.websocket.Frame) r7     // Catch: java.lang.Throwable -> L5e
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L5e
            r0.label = r4     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r6 = r5.send(r7, r0)     // Catch: java.lang.Throwable -> L5e
            if (r6 != r1) goto L52
            return r1
        L52:
            r6 = 0
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L5e
            r0.label = r3     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r5 = r5.flush(r0)     // Catch: java.lang.Throwable -> L5e
            if (r5 != r1) goto L5e
            return r1
        L5e:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.websocket.WebSocketSessionKt.close(io.ktor.http.cio.websocket.WebSocketSession, io.ktor.http.cio.websocket.CloseReason, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object close$default(WebSocketSession webSocketSession, CloseReason closeReason, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            closeReason = new CloseReason(CloseReason.Codes.NORMAL, "");
        }
        return close(webSocketSession, closeReason, (Continuation<? super Unit>) continuation);
    }

    @Deprecated(message = "Close with reason or terminate instead.")
    public static final Object close(WebSocketSession webSocketSession, Throwable th, Continuation<? super Unit> continuation) {
        if (th == null) {
            Object objClose$default = close$default(webSocketSession, null, continuation, 1, null);
            if (objClose$default == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objClose$default;
            }
        } else {
            Object objCloseExceptionally = closeExceptionally(webSocketSession, th, continuation);
            if (objCloseExceptionally == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objCloseExceptionally;
            }
        }
        return Unit.INSTANCE;
    }

    @InternalAPI
    public static final Object closeExceptionally(WebSocketSession webSocketSession, Throwable th, Continuation<? super Unit> continuation) {
        Object objClose = close(webSocketSession, th instanceof CancellationException ? new CloseReason(CloseReason.Codes.NORMAL, "") : new CloseReason(CloseReason.Codes.INTERNAL_ERROR, th.toString()), continuation);
        return objClose == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objClose : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.websocket.WebSocketSessionKt$close$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0086@"}, d2 = {"Lio/ktor/http/cio/websocket/WebSocketSession;", "Lio/ktor/http/cio/websocket/CloseReason;", Constants.REASON, "Lkotlin/coroutines/Continuation;", "", "continuation", "", "close"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "close", ColorUtilsCompanion = "WebSocketSession.kt", FlutterError = "io.ktor.http.cio.websocket.WebSocketSessionKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {106, 107}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$close"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebSocketSessionKt.close((WebSocketSession) null, (CloseReason) null, this);
        }

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }
    }
}
