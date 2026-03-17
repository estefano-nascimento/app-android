package com.microsoft.signalr;

import io.reactivex.Completable;
import io.reactivex.functions.Consumer;
import java.nio.ByteBuffer;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes5.dex */
class WebSocketTransport implements Transport {
    private static final String HTTP = "http";
    private static final String HTTPS = "https";
    private static final String WS = "ws";
    private static final String WSS = "wss";
    private HttpClient client;
    private Map<String, String> headers;
    private final Logger logger = LoggerFactory.ColorUtils(WebSocketTransport.class);
    private TransportOnClosedCallback onClose;
    private OnReceiveCallBack onReceiveCallBack;
    private String url;
    private WebSocketWrapper webSocketClient;

    public WebSocketTransport(Map<String, String> map, HttpClient httpClient) {
        this.client = httpClient;
        this.headers = map;
    }

    private String formatUrl(String str) {
        if (str.startsWith(HTTPS)) {
            StringBuilder sb = new StringBuilder(WSS);
            sb.append(str.substring(5));
            return sb.toString();
        }
        if (!str.startsWith(HTTP)) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(WS);
        sb2.append(str.substring(4));
        return sb2.toString();
    }

    @Override // com.microsoft.signalr.Transport
    public Completable start(String str) {
        this.url = formatUrl(str);
        this.logger.IsEnabledMessage("Starting Websocket connection.");
        WebSocketWrapper webSocketWrapperCreateWebSocket = this.client.createWebSocket(this.url, this.headers);
        this.webSocketClient = webSocketWrapperCreateWebSocket;
        webSocketWrapperCreateWebSocket.setOnReceive(new OnReceiveCallBack() { // from class: com.microsoft.signalr.WebSocketTransport$$ExternalSyntheticLambda1
            @Override // com.microsoft.signalr.OnReceiveCallBack
            public final void invoke(ByteBuffer byteBuffer) {
                this.f$0.m1233lambda$start$0$commicrosoftsignalrWebSocketTransport(byteBuffer);
            }
        });
        this.webSocketClient.setOnClose(new WebSocketOnClosedCallback() { // from class: com.microsoft.signalr.WebSocketTransport$$ExternalSyntheticLambda2
            @Override // com.microsoft.signalr.WebSocketOnClosedCallback
            public final void invoke(Integer num, String str2) {
                this.f$0.m1234lambda$start$1$commicrosoftsignalrWebSocketTransport(num, str2);
            }
        });
        return this.webSocketClient.start().doOnComplete(new io.reactivex.functions.Action() { // from class: com.microsoft.signalr.WebSocketTransport$$ExternalSyntheticLambda3
            @Override // io.reactivex.functions.Action
            public final void run() throws Exception {
                this.f$0.m1235lambda$start$2$commicrosoftsignalrWebSocketTransport();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$start$1$com-microsoft-signalr-WebSocketTransport, reason: not valid java name */
    /* synthetic */ void m1234lambda$start$1$commicrosoftsignalrWebSocketTransport(Integer num, String str) {
        if (this.onClose != null) {
            onClose(num, str);
        }
    }

    /* JADX INFO: renamed from: lambda$start$2$com-microsoft-signalr-WebSocketTransport, reason: not valid java name */
    /* synthetic */ void m1235lambda$start$2$commicrosoftsignalrWebSocketTransport() throws Exception {
        this.logger.IsEnabledMessage("WebSocket transport connected to: {}.", this.url);
    }

    @Override // com.microsoft.signalr.Transport
    public Completable send(ByteBuffer byteBuffer) {
        return this.webSocketClient.send(byteBuffer);
    }

    @Override // com.microsoft.signalr.Transport
    public void setOnReceive(OnReceiveCallBack onReceiveCallBack) {
        this.onReceiveCallBack = onReceiveCallBack;
        this.logger.IsEnabledMessage("OnReceived callback has been set.");
    }

    @Override // com.microsoft.signalr.Transport
    /* JADX INFO: renamed from: onReceive, reason: merged with bridge method [inline-methods] */
    public void m1233lambda$start$0$commicrosoftsignalrWebSocketTransport(ByteBuffer byteBuffer) {
        this.onReceiveCallBack.invoke(byteBuffer);
    }

    /* JADX INFO: renamed from: lambda$stop$3$com-microsoft-signalr-WebSocketTransport, reason: not valid java name */
    /* synthetic */ void m1236lambda$stop$3$commicrosoftsignalrWebSocketTransport(Throwable th) throws Exception {
        this.logger.ColorUtils("WebSocket connection stopped.");
    }

    @Override // com.microsoft.signalr.Transport
    public Completable stop() {
        return this.webSocketClient.stop().doOnEvent(new Consumer() { // from class: com.microsoft.signalr.WebSocketTransport$$ExternalSyntheticLambda0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws Exception {
                this.f$0.m1236lambda$stop$3$commicrosoftsignalrWebSocketTransport((Throwable) obj);
            }
        });
    }

    void onClose(Integer num, String str) {
        if (num == null || num.intValue() != 1000) {
            this.onClose.invoke(str);
        } else {
            this.onClose.invoke(null);
        }
    }

    @Override // com.microsoft.signalr.Transport
    public void setOnClose(TransportOnClosedCallback transportOnClosedCallback) {
        this.onClose = transportOnClosedCallback;
    }

    String getUrl() {
        return this.url;
    }
}
