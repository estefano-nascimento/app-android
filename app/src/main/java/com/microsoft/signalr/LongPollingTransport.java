package com.microsoft.signalr;

import com.google.common.net.HttpHeaders;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.subjects.CompletableSubject;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes5.dex */
class LongPollingTransport implements Transport {
    private static final int POLL_TIMEOUT = 100000;
    private final Single<String> accessTokenProvider;
    private final HttpClient client;
    private String closeError;
    private final Map<String, String> headers;
    private OnReceiveCallBack onReceiveCallBack;
    private ExecutorService onReceiveThread;
    private String pollUrl;
    private final HttpClient pollingClient;
    private ExecutorService threadPool;
    private String url;
    private TransportOnClosedCallback onClose = new TransportOnClosedCallback() { // from class: com.microsoft.signalr.LongPollingTransport$$ExternalSyntheticLambda6
        @Override // com.microsoft.signalr.TransportOnClosedCallback
        public final void invoke(String str) {
            LongPollingTransport.lambda$new$0(str);
        }
    };
    private volatile Boolean active = Boolean.FALSE;
    private CompletableSubject receiveLoop = CompletableSubject.ColorUtils();
    private CompletableSubject closeSubject = CompletableSubject.ColorUtils();
    private AtomicBoolean stopCalled = new AtomicBoolean(false);
    private final Logger logger = LoggerFactory.ColorUtils(LongPollingTransport.class);

    static /* synthetic */ void lambda$new$0(String str) {
    }

    public LongPollingTransport(Map<String, String> map, HttpClient httpClient, Single<String> single) {
        this.headers = map;
        this.client = httpClient;
        this.pollingClient = httpClient.cloneWithTimeOut(100000);
        this.accessTokenProvider = single;
    }

    boolean isActive() {
        return this.active.booleanValue();
    }

    private Completable updateHeaderToken() {
        return this.accessTokenProvider.doOnSuccess(new Consumer() { // from class: com.microsoft.signalr.LongPollingTransport$$ExternalSyntheticLambda8
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws Exception {
                this.f$0.m1232xf05d0dc1((String) obj);
            }
        }).ignoreElement();
    }

    /* JADX INFO: renamed from: lambda$updateHeaderToken$1$com-microsoft-signalr-LongPollingTransport, reason: not valid java name */
    /* synthetic */ void m1232xf05d0dc1(String str) throws Exception {
        if (str.isEmpty()) {
            return;
        }
        Map<String, String> map = this.headers;
        StringBuilder sb = new StringBuilder("Bearer ");
        sb.append(str);
        map.put(HttpHeaders.AUTHORIZATION, sb.toString());
    }

    @Override // com.microsoft.signalr.Transport
    public Completable start(final String str) {
        this.active = Boolean.TRUE;
        this.logger.IsEnabledMessage("Starting LongPolling transport.");
        this.url = str;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("&_=");
        sb.append(System.currentTimeMillis());
        String string = sb.toString();
        this.pollUrl = string;
        this.logger.ColorUtils("Polling {}.", string);
        return updateHeaderToken().andThen(Completable.defer(new Callable() { // from class: com.microsoft.signalr.LongPollingTransport$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.m1228lambda$start$6$commicrosoftsignalrLongPollingTransport(str);
            }
        }));
    }

    /* JADX INFO: renamed from: lambda$start$6$com-microsoft-signalr-LongPollingTransport, reason: not valid java name */
    /* synthetic */ CompletableSource m1228lambda$start$6$commicrosoftsignalrLongPollingTransport(final String str) throws Exception {
        HttpRequest httpRequest = new HttpRequest();
        httpRequest.addHeaders(this.headers);
        return this.pollingClient.get(this.pollUrl, httpRequest).flatMapCompletable(new Function() { // from class: com.microsoft.signalr.LongPollingTransport$$ExternalSyntheticLambda4
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return this.f$0.m1227lambda$start$5$commicrosoftsignalrLongPollingTransport(str, (HttpResponse) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$start$5$com-microsoft-signalr-LongPollingTransport, reason: not valid java name */
    /* synthetic */ CompletableSource m1227lambda$start$5$commicrosoftsignalrLongPollingTransport(final String str, HttpResponse httpResponse) throws Exception {
        if (httpResponse.getStatusCode() != 200) {
            this.logger.IsEnabledMessageCompanion("Unexpected response code {}.", Integer.valueOf(httpResponse.getStatusCode()));
            this.active = Boolean.FALSE;
            return Completable.error(new Exception("Failed to connect."));
        }
        this.active = Boolean.TRUE;
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        this.threadPool = executorServiceNewCachedThreadPool;
        executorServiceNewCachedThreadPool.execute(new Runnable() { // from class: com.microsoft.signalr.LongPollingTransport$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m1226lambda$start$4$commicrosoftsignalrLongPollingTransport(str);
            }
        });
        return Completable.complete();
    }

    /* JADX INFO: renamed from: lambda$start$4$com-microsoft-signalr-LongPollingTransport, reason: not valid java name */
    /* synthetic */ void m1226lambda$start$4$commicrosoftsignalrLongPollingTransport(String str) {
        this.onReceiveThread = Executors.newSingleThreadExecutor();
        this.receiveLoop.subscribe(new io.reactivex.functions.Action() { // from class: com.microsoft.signalr.LongPollingTransport$$ExternalSyntheticLambda13
            @Override // io.reactivex.functions.Action
            public final void run() throws Exception {
                this.f$0.m1224lambda$start$2$commicrosoftsignalrLongPollingTransport();
            }
        }, new Consumer() { // from class: com.microsoft.signalr.LongPollingTransport$$ExternalSyntheticLambda1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws Exception {
                this.f$0.m1225lambda$start$3$commicrosoftsignalrLongPollingTransport((Throwable) obj);
            }
        });
        poll(str).subscribeWith(this.receiveLoop);
    }

    /* JADX INFO: renamed from: lambda$start$2$com-microsoft-signalr-LongPollingTransport, reason: not valid java name */
    /* synthetic */ void m1224lambda$start$2$commicrosoftsignalrLongPollingTransport() throws Exception {
        stop().onErrorComplete().subscribe();
    }

    /* JADX INFO: renamed from: lambda$start$3$com-microsoft-signalr-LongPollingTransport, reason: not valid java name */
    /* synthetic */ void m1225lambda$start$3$commicrosoftsignalrLongPollingTransport(Throwable th) throws Exception {
        stop().onErrorComplete().subscribe();
    }

    private Completable poll(final String str) {
        if (this.active.booleanValue()) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("&_=");
            sb.append(System.currentTimeMillis());
            String string = sb.toString();
            this.pollUrl = string;
            this.logger.ColorUtils("Polling {}.", string);
            return updateHeaderToken().andThen(Completable.defer(new Callable() { // from class: com.microsoft.signalr.LongPollingTransport$$ExternalSyntheticLambda11
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f$0.m1222lambda$poll$9$commicrosoftsignalrLongPollingTransport(str);
                }
            }));
        }
        this.logger.IsEnabledMessage("Long Polling transport polling complete.");
        this.receiveLoop.onComplete();
        return Completable.complete();
    }

    /* JADX INFO: renamed from: lambda$poll$9$com-microsoft-signalr-LongPollingTransport, reason: not valid java name */
    /* synthetic */ CompletableSource m1222lambda$poll$9$commicrosoftsignalrLongPollingTransport(final String str) throws Exception {
        HttpRequest httpRequest = new HttpRequest();
        httpRequest.addHeaders(this.headers);
        return this.pollingClient.get(this.pollUrl, httpRequest).flatMapCompletable(new Function() { // from class: com.microsoft.signalr.LongPollingTransport$$ExternalSyntheticLambda2
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return this.f$0.m1221lambda$poll$8$commicrosoftsignalrLongPollingTransport(str, (HttpResponse) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$poll$8$com-microsoft-signalr-LongPollingTransport, reason: not valid java name */
    /* synthetic */ CompletableSource m1221lambda$poll$8$commicrosoftsignalrLongPollingTransport(String str, final HttpResponse httpResponse) throws Exception {
        int statusCode = httpResponse.getStatusCode();
        Boolean bool = Boolean.FALSE;
        if (statusCode == 204) {
            this.logger.ColorUtils("LongPolling transport terminated by server.");
            this.active = bool;
        } else if (httpResponse.getStatusCode() != 200) {
            this.logger.IsEnabledMessageCompanion("Unexpected response code {}.", Integer.valueOf(httpResponse.getStatusCode()));
            this.active = bool;
            StringBuilder sb = new StringBuilder("Unexpected response code ");
            sb.append(httpResponse.getStatusCode());
            sb.append(".");
            this.closeError = sb.toString();
        } else if (httpResponse.getContent() != null) {
            this.logger.IsEnabledMessage("Message received.");
            this.onReceiveThread.submit(new Runnable() { // from class: com.microsoft.signalr.LongPollingTransport$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1220lambda$poll$7$commicrosoftsignalrLongPollingTransport(httpResponse);
                }
            });
        } else {
            this.logger.IsEnabledMessage("Poll timed out, reissuing.");
        }
        return poll(str);
    }

    /* JADX INFO: renamed from: lambda$poll$7$com-microsoft-signalr-LongPollingTransport, reason: not valid java name */
    /* synthetic */ void m1220lambda$poll$7$commicrosoftsignalrLongPollingTransport(HttpResponse httpResponse) {
        m1233lambda$start$0$commicrosoftsignalrWebSocketTransport(httpResponse.getContent());
    }

    @Override // com.microsoft.signalr.Transport
    public Completable send(final ByteBuffer byteBuffer) {
        if (!this.active.booleanValue()) {
            return Completable.error(new Exception("Cannot send unless the transport is active."));
        }
        return updateHeaderToken().andThen(Completable.defer(new Callable() { // from class: com.microsoft.signalr.LongPollingTransport$$ExternalSyntheticLambda5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.m1223lambda$send$10$commicrosoftsignalrLongPollingTransport(byteBuffer);
            }
        }));
    }

    /* JADX INFO: renamed from: lambda$send$10$com-microsoft-signalr-LongPollingTransport, reason: not valid java name */
    /* synthetic */ CompletableSource m1223lambda$send$10$commicrosoftsignalrLongPollingTransport(ByteBuffer byteBuffer) throws Exception {
        HttpRequest httpRequest = new HttpRequest();
        httpRequest.addHeaders(this.headers);
        return this.client.post(this.url, byteBuffer, httpRequest).ignoreElement();
    }

    @Override // com.microsoft.signalr.Transport
    /* JADX INFO: renamed from: onReceive */
    public void m1233lambda$start$0$commicrosoftsignalrWebSocketTransport(ByteBuffer byteBuffer) {
        this.onReceiveCallBack.invoke(byteBuffer);
        this.logger.IsEnabledMessage("OnReceived callback has been invoked.");
    }

    @Override // com.microsoft.signalr.Transport
    public Completable stop() {
        if (this.stopCalled.compareAndSet(false, true)) {
            this.active = Boolean.FALSE;
            updateHeaderToken().andThen(Completable.defer(new Callable() { // from class: com.microsoft.signalr.LongPollingTransport$$ExternalSyntheticLambda9
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f$0.m1230lambda$stop$12$commicrosoftsignalrLongPollingTransport();
                }
            })).doOnError(new Consumer() { // from class: com.microsoft.signalr.LongPollingTransport$$ExternalSyntheticLambda10
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) throws Exception {
                    this.f$0.m1231lambda$stop$13$commicrosoftsignalrLongPollingTransport((Throwable) obj);
                }
            }).subscribe(this.closeSubject);
        }
        return this.closeSubject;
    }

    /* JADX INFO: renamed from: lambda$stop$12$com-microsoft-signalr-LongPollingTransport, reason: not valid java name */
    /* synthetic */ CompletableSource m1230lambda$stop$12$commicrosoftsignalrLongPollingTransport() throws Exception {
        HttpRequest httpRequest = new HttpRequest();
        httpRequest.addHeaders(this.headers);
        return this.pollingClient.delete(this.url, httpRequest).ignoreElement().andThen(this.receiveLoop).doOnComplete(new io.reactivex.functions.Action() { // from class: com.microsoft.signalr.LongPollingTransport$$ExternalSyntheticLambda12
            @Override // io.reactivex.functions.Action
            public final void run() throws Exception {
                this.f$0.m1229lambda$stop$11$commicrosoftsignalrLongPollingTransport();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$stop$11$com-microsoft-signalr-LongPollingTransport, reason: not valid java name */
    /* synthetic */ void m1229lambda$stop$11$commicrosoftsignalrLongPollingTransport() throws Exception {
        cleanup(this.closeError);
    }

    /* JADX INFO: renamed from: lambda$stop$13$com-microsoft-signalr-LongPollingTransport, reason: not valid java name */
    /* synthetic */ void m1231lambda$stop$13$commicrosoftsignalrLongPollingTransport(Throwable th) throws Exception {
        cleanup(th.getMessage());
    }

    private void cleanup(String str) {
        this.logger.ColorUtils("LongPolling transport stopped.");
        ExecutorService executorService = this.onReceiveThread;
        if (executorService != null) {
            executorService.shutdown();
        }
        ExecutorService executorService2 = this.threadPool;
        if (executorService2 != null) {
            executorService2.shutdown();
        }
        this.onClose.invoke(str);
    }

    @Override // com.microsoft.signalr.Transport
    public void setOnReceive(OnReceiveCallBack onReceiveCallBack) {
        this.onReceiveCallBack = onReceiveCallBack;
    }

    @Override // com.microsoft.signalr.Transport
    public void setOnClose(TransportOnClosedCallback transportOnClosedCallback) {
        this.onClose = transportOnClosedCallback;
    }
}
