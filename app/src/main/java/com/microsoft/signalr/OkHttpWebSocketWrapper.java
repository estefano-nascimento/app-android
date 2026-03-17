package com.microsoft.signalr;

import io.reactivex.Completable;
import io.reactivex.subjects.CompletableSubject;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes5.dex */
class OkHttpWebSocketWrapper extends WebSocketWrapper {
    private OkHttpClient client;
    private Map<String, String> headers;
    private WebSocketOnClosedCallback onClose;
    private OnReceiveCallBack onReceive;
    private String url;
    private WebSocket websocketClient;
    private CompletableSubject startSubject = CompletableSubject.ColorUtils();
    private CompletableSubject closeSubject = CompletableSubject.ColorUtils();
    private final ReentrantLock stateLock = new ReentrantLock();
    private final Logger logger = LoggerFactory.ColorUtils(OkHttpWebSocketWrapper.class);

    public OkHttpWebSocketWrapper(String str, Map<String, String> map, OkHttpClient okHttpClient) {
        this.url = str;
        this.headers = map;
        this.client = okHttpClient;
    }

    @Override // com.microsoft.signalr.WebSocketWrapper
    public Completable start() {
        Headers.Builder builder = new Headers.Builder();
        for (String str : this.headers.keySet()) {
            builder.add(str, this.headers.get(str));
        }
        this.websocketClient = this.client.newWebSocket(new Request.Builder().url(this.url).headers(builder.build()).build(), new SignalRWebSocketListener());
        return this.startSubject;
    }

    @Override // com.microsoft.signalr.WebSocketWrapper
    public Completable stop() {
        this.websocketClient.close(1000, "HubConnection stopped.");
        return this.closeSubject;
    }

    @Override // com.microsoft.signalr.WebSocketWrapper
    public Completable send(ByteBuffer byteBuffer) {
        this.websocketClient.send(ByteString.FlutterError(byteBuffer));
        return Completable.complete();
    }

    class SignalRWebSocketListener extends WebSocketListener {
        private SignalRWebSocketListener() {
        }

        @Override // okhttp3.WebSocketListener
        public void onOpen(WebSocket webSocket, Response response) {
            OkHttpWebSocketWrapper.this.stateLock.lock();
            try {
                OkHttpWebSocketWrapper.this.startSubject.onComplete();
            } finally {
                OkHttpWebSocketWrapper.this.stateLock.unlock();
            }
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, String str) {
            OkHttpWebSocketWrapper.this.onReceive.invoke(ByteBuffer.wrap(str.getBytes(StandardCharsets.UTF_8)));
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, ByteString byteString) {
            OkHttpWebSocketWrapper.this.onReceive.invoke(byteString.IsEnabledMessageCompanion());
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
        @Override // okhttp3.WebSocketListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onClosing(okhttp3.WebSocket r5, int r6, java.lang.String r7) {
            /*
                r4 = this;
                com.microsoft.signalr.OkHttpWebSocketWrapper r0 = com.microsoft.signalr.OkHttpWebSocketWrapper.this
                java.util.concurrent.locks.ReentrantLock r0 = com.microsoft.signalr.OkHttpWebSocketWrapper.access$100(r0)
                r0.lock()
                com.microsoft.signalr.OkHttpWebSocketWrapper r0 = com.microsoft.signalr.OkHttpWebSocketWrapper.this     // Catch: java.lang.Throwable -> L79
                io.reactivex.subjects.CompletableSubject r0 = com.microsoft.signalr.OkHttpWebSocketWrapper.access$200(r0)     // Catch: java.lang.Throwable -> L79
                java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.CompletableSubject$CompletableDisposable[]> r1 = r0.ColorUtils     // Catch: java.lang.Throwable -> L79
                java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L79
                io.reactivex.subjects.CompletableSubject$CompletableDisposable[] r2 = io.reactivex.subjects.CompletableSubject.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L79
                if (r1 != r2) goto L1f
                java.lang.Throwable r0 = r0.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L79
                if (r0 != 0) goto L1f
                r0 = 1
                goto L20
            L1f:
                r0 = 0
            L20:
                com.microsoft.signalr.OkHttpWebSocketWrapper r1 = com.microsoft.signalr.OkHttpWebSocketWrapper.this
                java.util.concurrent.locks.ReentrantLock r1 = com.microsoft.signalr.OkHttpWebSocketWrapper.access$100(r1)
                r1.unlock()
                com.microsoft.signalr.OkHttpWebSocketWrapper r1 = com.microsoft.signalr.OkHttpWebSocketWrapper.this
                org.slf4j.Logger r1 = com.microsoft.signalr.OkHttpWebSocketWrapper.access$400(r1)
                java.lang.String r2 = "WebSocket closing with status code '{}' and reason '{}'."
                java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
                r1.ColorUtils(r2, r3, r7)
                if (r0 == 0) goto L47
                com.microsoft.signalr.OkHttpWebSocketWrapper r0 = com.microsoft.signalr.OkHttpWebSocketWrapper.this
                com.microsoft.signalr.WebSocketOnClosedCallback r0 = com.microsoft.signalr.OkHttpWebSocketWrapper.access$500(r0)
                java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
                r0.invoke(r6, r7)
            L47:
                com.microsoft.signalr.OkHttpWebSocketWrapper r6 = com.microsoft.signalr.OkHttpWebSocketWrapper.this     // Catch: java.lang.Throwable -> L6e
                java.util.concurrent.locks.ReentrantLock r6 = com.microsoft.signalr.OkHttpWebSocketWrapper.access$100(r6)     // Catch: java.lang.Throwable -> L6e
                r6.lock()     // Catch: java.lang.Throwable -> L6e
                com.microsoft.signalr.OkHttpWebSocketWrapper r6 = com.microsoft.signalr.OkHttpWebSocketWrapper.this     // Catch: java.lang.Throwable -> L6e
                io.reactivex.subjects.CompletableSubject r6 = com.microsoft.signalr.OkHttpWebSocketWrapper.access$600(r6)     // Catch: java.lang.Throwable -> L6e
                r6.onComplete()     // Catch: java.lang.Throwable -> L6e
                com.microsoft.signalr.OkHttpWebSocketWrapper r6 = com.microsoft.signalr.OkHttpWebSocketWrapper.this
                java.util.concurrent.locks.ReentrantLock r6 = com.microsoft.signalr.OkHttpWebSocketWrapper.access$100(r6)
                r6.unlock()
                r6 = 0
                r4.checkStartFailure(r6)
                r6 = 1000(0x3e8, float:1.401E-42)
                java.lang.String r7 = ""
                r5.close(r6, r7)
                return
            L6e:
                r5 = move-exception
                com.microsoft.signalr.OkHttpWebSocketWrapper r6 = com.microsoft.signalr.OkHttpWebSocketWrapper.this
                java.util.concurrent.locks.ReentrantLock r6 = com.microsoft.signalr.OkHttpWebSocketWrapper.access$100(r6)
                r6.unlock()
                throw r5
            L79:
                r5 = move-exception
                com.microsoft.signalr.OkHttpWebSocketWrapper r6 = com.microsoft.signalr.OkHttpWebSocketWrapper.this
                java.util.concurrent.locks.ReentrantLock r6 = com.microsoft.signalr.OkHttpWebSocketWrapper.access$100(r6)
                r6.unlock()
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.microsoft.signalr.OkHttpWebSocketWrapper.SignalRWebSocketListener.onClosing(okhttp3.WebSocket, int, java.lang.String):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
        @Override // okhttp3.WebSocketListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onFailure(okhttp3.WebSocket r2, java.lang.Throwable r3, okhttp3.Response r4) {
            /*
                r1 = this;
                com.microsoft.signalr.OkHttpWebSocketWrapper r2 = com.microsoft.signalr.OkHttpWebSocketWrapper.this
                org.slf4j.Logger r2 = com.microsoft.signalr.OkHttpWebSocketWrapper.access$400(r2)
                java.lang.String r4 = "WebSocket closed from an error."
                r2.ColorUtils(r4, r3)
                com.microsoft.signalr.OkHttpWebSocketWrapper r2 = com.microsoft.signalr.OkHttpWebSocketWrapper.this     // Catch: java.lang.Throwable -> L6b
                java.util.concurrent.locks.ReentrantLock r2 = com.microsoft.signalr.OkHttpWebSocketWrapper.access$100(r2)     // Catch: java.lang.Throwable -> L6b
                r2.lock()     // Catch: java.lang.Throwable -> L6b
                com.microsoft.signalr.OkHttpWebSocketWrapper r2 = com.microsoft.signalr.OkHttpWebSocketWrapper.this     // Catch: java.lang.Throwable -> L6b
                io.reactivex.subjects.CompletableSubject r2 = com.microsoft.signalr.OkHttpWebSocketWrapper.access$600(r2)     // Catch: java.lang.Throwable -> L6b
                java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.CompletableSubject$CompletableDisposable[]> r4 = r2.ColorUtils     // Catch: java.lang.Throwable -> L6b
                java.lang.Object r4 = r4.get()     // Catch: java.lang.Throwable -> L6b
                io.reactivex.subjects.CompletableSubject$CompletableDisposable[] r0 = io.reactivex.subjects.CompletableSubject.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L6b
                if (r4 != r0) goto L29
                java.lang.Throwable r2 = r2.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L6b
                if (r2 != 0) goto L29
                goto L37
            L29:
                com.microsoft.signalr.OkHttpWebSocketWrapper r2 = com.microsoft.signalr.OkHttpWebSocketWrapper.this     // Catch: java.lang.Throwable -> L6b
                io.reactivex.subjects.CompletableSubject r2 = com.microsoft.signalr.OkHttpWebSocketWrapper.access$600(r2)     // Catch: java.lang.Throwable -> L6b
                java.lang.RuntimeException r4 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L6b
                r4.<init>(r3)     // Catch: java.lang.Throwable -> L6b
                r2.onError(r4)     // Catch: java.lang.Throwable -> L6b
            L37:
                com.microsoft.signalr.OkHttpWebSocketWrapper r2 = com.microsoft.signalr.OkHttpWebSocketWrapper.this     // Catch: java.lang.Throwable -> L6b
                io.reactivex.subjects.CompletableSubject r2 = com.microsoft.signalr.OkHttpWebSocketWrapper.access$200(r2)     // Catch: java.lang.Throwable -> L6b
                java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.CompletableSubject$CompletableDisposable[]> r4 = r2.ColorUtils     // Catch: java.lang.Throwable -> L6b
                java.lang.Object r4 = r4.get()     // Catch: java.lang.Throwable -> L6b
                io.reactivex.subjects.CompletableSubject$CompletableDisposable[] r0 = io.reactivex.subjects.CompletableSubject.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L6b
                if (r4 != r0) goto L4d
                java.lang.Throwable r2 = r2.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L6b
                if (r2 != 0) goto L4d
                r2 = 1
                goto L4e
            L4d:
                r2 = 0
            L4e:
                com.microsoft.signalr.OkHttpWebSocketWrapper r4 = com.microsoft.signalr.OkHttpWebSocketWrapper.this
                java.util.concurrent.locks.ReentrantLock r4 = com.microsoft.signalr.OkHttpWebSocketWrapper.access$100(r4)
                r4.unlock()
                if (r2 == 0) goto L67
                com.microsoft.signalr.OkHttpWebSocketWrapper r2 = com.microsoft.signalr.OkHttpWebSocketWrapper.this
                com.microsoft.signalr.WebSocketOnClosedCallback r2 = com.microsoft.signalr.OkHttpWebSocketWrapper.access$500(r2)
                r4 = 0
                java.lang.String r0 = r3.getMessage()
                r2.invoke(r4, r0)
            L67:
                r1.checkStartFailure(r3)
                return
            L6b:
                r2 = move-exception
                com.microsoft.signalr.OkHttpWebSocketWrapper r3 = com.microsoft.signalr.OkHttpWebSocketWrapper.this
                java.util.concurrent.locks.ReentrantLock r3 = com.microsoft.signalr.OkHttpWebSocketWrapper.access$100(r3)
                r3.unlock()
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.microsoft.signalr.OkHttpWebSocketWrapper.SignalRWebSocketListener.onFailure(okhttp3.WebSocket, java.lang.Throwable, okhttp3.Response):void");
        }

        private void checkStartFailure(Throwable th) {
            OkHttpWebSocketWrapper.this.stateLock.lock();
            try {
                CompletableSubject completableSubject = OkHttpWebSocketWrapper.this.startSubject;
                if (completableSubject.ColorUtils.get() != CompletableSubject.ColorUtilsCompanion || completableSubject.IsEnabledMessageCompanion != null) {
                    OkHttpWebSocketWrapper.this.startSubject.onError(new RuntimeException("There was an error starting the WebSocket transport.", th));
                }
            } finally {
                OkHttpWebSocketWrapper.this.stateLock.unlock();
            }
        }
    }

    @Override // com.microsoft.signalr.WebSocketWrapper
    public void setOnReceive(OnReceiveCallBack onReceiveCallBack) {
        this.onReceive = onReceiveCallBack;
    }

    @Override // com.microsoft.signalr.WebSocketWrapper
    public void setOnClose(WebSocketOnClosedCallback webSocketOnClosedCallback) {
        this.onClose = webSocketOnClosedCallback;
    }
}
