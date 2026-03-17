package com.microsoft.signalr;

import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.net.HttpHeaders;
import com.google.gson.stream.JsonReader;
import com.tencent.could.huiyansdk.overseas.HuiYanOsConfig;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.subjects.CompletableSubject;
import io.reactivex.subjects.ReplaySubject;
import io.reactivex.subjects.SingleSubject;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import okhttp3.OkHttpClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes5.dex */
public class HubConnection implements AutoCloseable {
    private static final int MAX_NEGOTIATE_ATTEMPTS = 100;
    private static final byte RECORD_SEPARATOR = 30;
    private static final List<Type> emptyArray = new ArrayList();
    private final Single<String> accessTokenProvider;
    private String baseUrl;
    private final OnReceiveCallBack callback;
    private final Transport customTransport;
    private long handshakeResponseTimeout;
    private final Map<String, String> headers;
    private final HttpClient httpClient;
    private long keepAliveInterval;
    private final Logger logger;
    private List<OnClosedCallback> onClosedCallbackList;
    private final HubProtocol protocol;
    private long serverTimeout;
    private final boolean skipNegotiate;
    private final ReconnectingConnectionState state;
    private long tickRate;
    private final TransportEnum transportEnum;
    private final CallbackMap handlers = new CallbackMap();
    private final int negotiateVersion = 1;

    public String getConnectionId() {
        ConnectionState connectionStateUnsynchronized = this.state.getConnectionStateUnsynchronized(Boolean.TRUE);
        if (connectionStateUnsynchronized != null) {
            return connectionStateUnsynchronized.connectionId;
        }
        return null;
    }

    Transport getTransport() {
        return this.state.getConnectionState().transport;
    }

    HubConnection(String str, Transport transport, boolean z, HttpClient httpClient, HubProtocol hubProtocol, Single<String> single, long j, Map<String, String> map, TransportEnum transportEnum, Action1<OkHttpClient.Builder> action1) {
        Logger loggerColorUtils = LoggerFactory.ColorUtils(HubConnection.class);
        this.logger = loggerColorUtils;
        this.keepAliveInterval = C.DEFAULT_SEEK_FORWARD_INCREMENT_MS;
        this.serverTimeout = HuiYanOsConfig.LONG_CHECK_OVERSEAS_DEFAULT_TIME_OUT;
        this.handshakeResponseTimeout = C.DEFAULT_SEEK_FORWARD_INCREMENT_MS;
        this.tickRate = 1000L;
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("A valid url is required.");
        }
        this.state = new ReconnectingConnectionState(loggerColorUtils);
        this.baseUrl = str;
        this.protocol = hubProtocol;
        if (single != null) {
            this.accessTokenProvider = single;
        } else {
            this.accessTokenProvider = Single.just("");
        }
        if (httpClient != null) {
            this.httpClient = httpClient;
        } else {
            this.httpClient = new DefaultHttpClient(action1);
        }
        if (transport != null) {
            this.transportEnum = TransportEnum.ALL;
            this.customTransport = transport;
        } else if (transportEnum != null) {
            this.transportEnum = transportEnum;
            this.customTransport = null;
        } else {
            this.transportEnum = TransportEnum.ALL;
            this.customTransport = null;
        }
        if (j > 0) {
            this.handshakeResponseTimeout = j;
        }
        this.headers = map;
        this.skipNegotiate = z;
        this.callback = new OnReceiveCallBack() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda25
            @Override // com.microsoft.signalr.OnReceiveCallBack
            public final void invoke(ByteBuffer byteBuffer) {
                this.f$0.m1208lambda$new$0$commicrosoftsignalrHubConnection(byteBuffer);
            }
        };
    }

    private Single<NegotiateResponse> handleNegotiate(String str, final Map<String, String> map) {
        HttpRequest httpRequest = new HttpRequest();
        httpRequest.addHeaders(map);
        return this.httpClient.post(Negotiate.resolveNegotiateUrl(str, 1), httpRequest).map(new Function() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda3
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return HubConnection.lambda$handleNegotiate$1(map, (HttpResponse) obj);
            }
        });
    }

    static /* synthetic */ NegotiateResponse lambda$handleNegotiate$1(Map map, HttpResponse httpResponse) throws Exception {
        if (httpResponse.getStatusCode() != 200) {
            throw new RuntimeException(String.format("Unexpected status code returned from negotiate: %d %s.", Integer.valueOf(httpResponse.getStatusCode()), httpResponse.getStatusText()));
        }
        NegotiateResponse negotiateResponse = new NegotiateResponse(new JsonReader(new StringReader(new String(httpResponse.getContent().array(), StandardCharsets.UTF_8))));
        if (negotiateResponse.getError() != null) {
            throw new RuntimeException(negotiateResponse.getError());
        }
        if (negotiateResponse.getAccessToken() != null) {
            StringBuilder sb = new StringBuilder("Bearer ");
            sb.append(negotiateResponse.getAccessToken());
            map.put(HttpHeaders.AUTHORIZATION, sb.toString());
        }
        return negotiateResponse;
    }

    public HubConnectionState getConnectionState() {
        return this.state.getHubConnectionState();
    }

    public void setBaseUrl(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("The HubConnection url must be a valid url.");
        }
        if (this.state.getHubConnectionState() != HubConnectionState.DISCONNECTED) {
            throw new IllegalStateException("The HubConnection must be in the disconnected state to change the url.");
        }
        this.baseUrl = str;
    }

    public Completable start() {
        Single singleAndThen;
        ReconnectingConnectionState reconnectingConnectionState;
        Completable completable;
        final CompletableSubject completableSubjectColorUtils = CompletableSubject.ColorUtils();
        this.state.lock.lock();
        try {
            if (this.state.getHubConnectionState() != HubConnectionState.DISCONNECTED) {
                this.logger.ColorUtils("The connection is in the '{}' state. Waiting for in-progress start to complete or completing this start immediately.", this.state.getHubConnectionState());
                Completable completable2 = this.state.getConnectionStateUnsynchronized(Boolean.FALSE).startTask;
                reconnectingConnectionState = this.state;
                completable = completable2;
            } else {
                this.state.changeState(HubConnectionState.DISCONNECTED, HubConnectionState.CONNECTING);
                final CompletableSubject completableSubjectColorUtils2 = CompletableSubject.ColorUtils();
                final HashMap map = new HashMap();
                map.put(UserAgentHelper.getUserAgentName(), UserAgentHelper.createUserAgentString());
                Map<String, String> map2 = this.headers;
                if (map2 != null) {
                    map.putAll(map2);
                }
                final ConnectionState connectionState = new ConnectionState(this);
                this.state.setConnectionState(connectionState);
                connectionState.startTask = completableSubjectColorUtils;
                this.accessTokenProvider.subscribe(new Consumer() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda22
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) throws Exception {
                        HubConnection.lambda$start$2(map, completableSubjectColorUtils2, (String) obj);
                    }
                }, new Consumer() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda33
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        completableSubjectColorUtils2.onError((Throwable) obj);
                    }
                });
                if (!this.skipNegotiate) {
                    singleAndThen = completableSubjectColorUtils2.andThen(Single.defer(new Callable() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda38
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return this.f$0.m1211lambda$start$4$commicrosoftsignalrHubConnection(map);
                        }
                    }));
                } else {
                    singleAndThen = completableSubjectColorUtils2.andThen(Single.defer(new Callable() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda39
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return this.f$0.m1212lambda$start$5$commicrosoftsignalrHubConnection();
                        }
                    }));
                }
                singleAndThen.flatMapCompletable(new Function() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda40
                    @Override // io.reactivex.functions.Function
                    public final Object apply(Object obj) {
                        return this.f$0.m1209lambda$start$10$commicrosoftsignalrHubConnection(map, connectionState, (NegotiateResponse) obj);
                    }
                }).subscribe(new io.reactivex.functions.Action() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda41
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        completableSubjectColorUtils.onComplete();
                    }
                }, new Consumer() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda42
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) throws Exception {
                        this.f$0.m1210lambda$start$12$commicrosoftsignalrHubConnection(connectionState, completableSubjectColorUtils, (Throwable) obj);
                    }
                });
                reconnectingConnectionState = this.state;
                completable = completableSubjectColorUtils;
            }
            reconnectingConnectionState.lock.unlock();
            return completable;
        } catch (Throwable th) {
            this.state.lock.unlock();
            throw th;
        }
    }

    static /* synthetic */ void lambda$start$2(Map map, CompletableSubject completableSubject, String str) throws Exception {
        if (str != null && !str.isEmpty()) {
            StringBuilder sb = new StringBuilder("Bearer ");
            sb.append(str);
            map.put(HttpHeaders.AUTHORIZATION, sb.toString());
        }
        completableSubject.onComplete();
    }

    /* JADX INFO: renamed from: lambda$start$4$com-microsoft-signalr-HubConnection, reason: not valid java name */
    /* synthetic */ SingleSource m1211lambda$start$4$commicrosoftsignalrHubConnection(Map map) throws Exception {
        return startNegotiate(this.baseUrl, 0, map);
    }

    /* JADX INFO: renamed from: lambda$start$5$com-microsoft-signalr-HubConnection, reason: not valid java name */
    /* synthetic */ SingleSource m1212lambda$start$5$commicrosoftsignalrHubConnection() throws Exception {
        return Single.just(new NegotiateResponse(this.baseUrl));
    }

    /* JADX INFO: renamed from: lambda$start$10$com-microsoft-signalr-HubConnection, reason: not valid java name */
    /* synthetic */ CompletableSource m1209lambda$start$10$commicrosoftsignalrHubConnection(Map map, final ConnectionState connectionState, final NegotiateResponse negotiateResponse) throws Exception {
        this.logger.IsEnabledMessage("Starting HubConnection.");
        Transport webSocketTransport = this.customTransport;
        if (webSocketTransport == null) {
            webSocketTransport = AnonymousClass1.$SwitchMap$com$microsoft$signalr$TransportEnum[(this.skipNegotiate ? this.transportEnum : negotiateResponse.getChosenTransport()).ordinal()] != 1 ? new WebSocketTransport(map, this.httpClient) : new LongPollingTransport(map, this.httpClient, negotiateResponse.getAccessToken() != null ? Single.just(negotiateResponse.getAccessToken()) : this.accessTokenProvider);
        }
        connectionState.transport = webSocketTransport;
        webSocketTransport.setOnReceive(this.callback);
        webSocketTransport.setOnClose(new TransportOnClosedCallback() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda9
            @Override // com.microsoft.signalr.TransportOnClosedCallback
            public final void invoke(String str) {
                this.f$0.m1213lambda$start$6$commicrosoftsignalrHubConnection(str);
            }
        });
        return webSocketTransport.start(negotiateResponse.getFinalUrl()).andThen(Completable.defer(new Callable() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda10
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.m1216lambda$start$9$commicrosoftsignalrHubConnection(connectionState, negotiateResponse);
            }
        }));
    }

    /* JADX INFO: renamed from: com.microsoft.signalr.HubConnection$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$microsoft$signalr$HubMessageType;
        static final /* synthetic */ int[] $SwitchMap$com$microsoft$signalr$TransportEnum;

        static {
            int[] iArr = new int[TransportEnum.values().length];
            $SwitchMap$com$microsoft$signalr$TransportEnum = iArr;
            try {
                iArr[TransportEnum.LONG_POLLING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            int[] iArr2 = new int[HubMessageType.values().length];
            $SwitchMap$com$microsoft$signalr$HubMessageType = iArr2;
            try {
                iArr2[HubMessageType.INVOCATION_BINDING_FAILURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$microsoft$signalr$HubMessageType[HubMessageType.INVOCATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$microsoft$signalr$HubMessageType[HubMessageType.CLOSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$microsoft$signalr$HubMessageType[HubMessageType.PING.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$microsoft$signalr$HubMessageType[HubMessageType.COMPLETION.ordinal()] = 5;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$microsoft$signalr$HubMessageType[HubMessageType.STREAM_ITEM.ordinal()] = 6;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$microsoft$signalr$HubMessageType[HubMessageType.STREAM_INVOCATION.ordinal()] = 7;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$microsoft$signalr$HubMessageType[HubMessageType.CANCEL_INVOCATION.ordinal()] = 8;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX INFO: renamed from: lambda$start$9$com-microsoft-signalr-HubConnection, reason: not valid java name */
    /* synthetic */ CompletableSource m1216lambda$start$9$commicrosoftsignalrHubConnection(final ConnectionState connectionState, final NegotiateResponse negotiateResponse) throws Exception {
        Completable completableAndThen;
        ByteBuffer byteBufferCreateHandshakeRequestMessage = HandshakeProtocol.createHandshakeRequestMessage(new HandshakeRequestMessage(this.protocol.getName(), this.protocol.getVersion()));
        this.state.lock();
        try {
            if (this.state.hubConnectionState != HubConnectionState.CONNECTING) {
                completableAndThen = Completable.error(new RuntimeException("Connection closed while trying to connect."));
            } else {
                completableAndThen = connectionState.transport.send(byteBufferCreateHandshakeRequestMessage).andThen(Completable.defer(new Callable() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda26
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return this.f$0.m1215lambda$start$8$commicrosoftsignalrHubConnection(connectionState, negotiateResponse);
                    }
                }));
            }
            return completableAndThen;
        } finally {
            this.state.unlock();
        }
    }

    /* JADX INFO: renamed from: lambda$start$8$com-microsoft-signalr-HubConnection, reason: not valid java name */
    /* synthetic */ CompletableSource m1215lambda$start$8$commicrosoftsignalrHubConnection(final ConnectionState connectionState, final NegotiateResponse negotiateResponse) throws Exception {
        this.state.lock();
        try {
            ConnectionState connectionStateUnsynchronized = this.state.getConnectionStateUnsynchronized(Boolean.TRUE);
            if (connectionStateUnsynchronized == null || connectionStateUnsynchronized != connectionState) {
                return Completable.error(new RuntimeException("Connection closed while sending handshake."));
            }
            connectionState.timeoutHandshakeResponse(this.handshakeResponseTimeout, TimeUnit.MILLISECONDS);
            this.state.unlock();
            return connectionState.handshakeResponseSubject.andThen(Completable.defer(new Callable() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda21
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f$0.m1214lambda$start$7$commicrosoftsignalrHubConnection(connectionState, negotiateResponse);
                }
            }));
        } finally {
            this.state.unlock();
        }
    }

    /* JADX INFO: renamed from: lambda$start$7$com-microsoft-signalr-HubConnection, reason: not valid java name */
    /* synthetic */ CompletableSource m1214lambda$start$7$commicrosoftsignalrHubConnection(ConnectionState connectionState, NegotiateResponse negotiateResponse) throws Exception {
        this.state.lock();
        try {
            ConnectionState connectionStateUnsynchronized = this.state.getConnectionStateUnsynchronized(Boolean.TRUE);
            if (connectionStateUnsynchronized == null || connectionStateUnsynchronized != connectionState) {
                return Completable.error(new RuntimeException("Connection closed while waiting for handshake."));
            }
            this.state.changeState(HubConnectionState.CONNECTING, HubConnectionState.CONNECTED);
            this.logger.ColorUtils("HubConnection started.");
            connectionState.resetServerTimeout();
            if (negotiateResponse.getChosenTransport() != TransportEnum.LONG_POLLING) {
                connectionState.activatePingTimer();
            }
            this.state.unlock();
            return Completable.complete();
        } finally {
            this.state.unlock();
        }
    }

    /* JADX INFO: renamed from: lambda$start$12$com-microsoft-signalr-HubConnection, reason: not valid java name */
    /* synthetic */ void m1210lambda$start$12$commicrosoftsignalrHubConnection(ConnectionState connectionState, CompletableSubject completableSubject, Throwable th) throws Exception {
        this.state.lock();
        try {
            if (this.state.getConnectionStateUnsynchronized(Boolean.TRUE) == connectionState) {
                this.state.changeState(HubConnectionState.CONNECTING, HubConnectionState.DISCONNECTED);
            }
        } catch (Exception unused) {
        } catch (Throwable th2) {
            this.state.unlock();
            throw th2;
        }
        this.state.unlock();
        completableSubject.onError(th);
    }

    private Single<NegotiateResponse> startNegotiate(final String str, final int i, final Map<String, String> map) {
        if (this.state.getHubConnectionState() != HubConnectionState.CONNECTING) {
            throw new RuntimeException("HubConnection trying to negotiate when not in the CONNECTING state.");
        }
        return handleNegotiate(str, map).flatMap(new Function() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda36
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return this.f$0.m1217lambda$startNegotiate$13$commicrosoftsignalrHubConnection(i, str, map, (NegotiateResponse) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$startNegotiate$13$com-microsoft-signalr-HubConnection, reason: not valid java name */
    /* synthetic */ SingleSource m1217lambda$startNegotiate$13$commicrosoftsignalrHubConnection(int i, String str, Map map, NegotiateResponse negotiateResponse) throws Exception {
        String connectionId;
        if (negotiateResponse.getRedirectUrl() != null && i >= 100) {
            throw new RuntimeException("Negotiate redirection limit exceeded.");
        }
        if (negotiateResponse.getRedirectUrl() == null) {
            Set<String> availableTransports = negotiateResponse.getAvailableTransports();
            if (this.transportEnum == TransportEnum.ALL) {
                if (availableTransports.contains("WebSockets")) {
                    negotiateResponse.setChosenTransport(TransportEnum.WEBSOCKETS);
                } else if (availableTransports.contains("LongPolling")) {
                    negotiateResponse.setChosenTransport(TransportEnum.LONG_POLLING);
                } else {
                    throw new RuntimeException("There were no compatible transports on the server.");
                }
            } else {
                if ((this.transportEnum == TransportEnum.WEBSOCKETS && !availableTransports.contains("WebSockets")) || (this.transportEnum == TransportEnum.LONG_POLLING && !availableTransports.contains("LongPolling"))) {
                    throw new RuntimeException("There were no compatible transports on the server.");
                }
                negotiateResponse.setChosenTransport(this.transportEnum);
            }
            if (negotiateResponse.getVersion() > 0) {
                this.state.getConnectionState().connectionId = negotiateResponse.getConnectionId();
                connectionId = negotiateResponse.getConnectionToken();
            } else {
                connectionId = negotiateResponse.getConnectionId();
                this.state.getConnectionState().connectionId = connectionId;
            }
            StringBuilder sb = new StringBuilder("id=");
            sb.append(connectionId);
            negotiateResponse.setFinalUrl(Utils.appendQueryString(str, sb.toString()));
            return Single.just(negotiateResponse);
        }
        return startNegotiate(negotiateResponse.getRedirectUrl(), i + 1, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Completable stop(String str) {
        this.state.lock();
        try {
            if (this.state.getHubConnectionState() == HubConnectionState.DISCONNECTED) {
                return Completable.complete();
            }
            if (str != null) {
                this.state.getConnectionStateUnsynchronized(Boolean.FALSE).stopError = str;
                this.logger.IsEnabledMessageCompanion("HubConnection disconnected with an error: {}.", str);
            } else {
                this.logger.IsEnabledMessage("Stopping HubConnection.");
            }
            Transport transport = this.state.getConnectionStateUnsynchronized(Boolean.FALSE).transport;
            this.state.unlock();
            Completable completableStop = transport.stop();
            completableStop.onErrorComplete().subscribe();
            return completableStop;
        } finally {
            this.state.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ReceiveLoop, reason: merged with bridge method [inline-methods] */
    public void m1208lambda$new$0$commicrosoftsignalrHubConnection(ByteBuffer byteBuffer) {
        this.state.lock();
        try {
            ConnectionState connectionState = this.state.getConnectionState();
            connectionState.resetServerTimeout();
            connectionState.handleHandshake(byteBuffer);
            if (byteBuffer.hasRemaining()) {
                List<HubMessage> messages = this.protocol.parseMessages(byteBuffer, connectionState);
                this.state.unlock();
                for (HubMessage hubMessage : messages) {
                    this.logger.ColorUtils("Received message of type {}.", hubMessage.getMessageType());
                    switch (AnonymousClass1.$SwitchMap$com$microsoft$signalr$HubMessageType[hubMessage.getMessageType().ordinal()]) {
                        case 1:
                            InvocationBindingFailureMessage invocationBindingFailureMessage = (InvocationBindingFailureMessage) hubMessage;
                            this.logger.IsEnabledMessage("Failed to bind arguments received in invocation '{}' of '{}'.", invocationBindingFailureMessage.getInvocationId(), invocationBindingFailureMessage.getTarget(), invocationBindingFailureMessage.getException());
                            break;
                        case 2:
                            InvocationMessage invocationMessage = (InvocationMessage) hubMessage;
                            List<InvocationHandler> list = this.handlers.get(invocationMessage.getTarget());
                            if (list != null) {
                                Iterator<InvocationHandler> it = list.iterator();
                                while (it.hasNext()) {
                                    try {
                                        it.next().getAction().invoke(invocationMessage.getArguments());
                                    } catch (Exception e) {
                                        this.logger.IsEnabledMessage("Invoking client side method '{}' failed:", invocationMessage.getTarget(), e);
                                    }
                                }
                            } else {
                                this.logger.ColorUtilsCompanion("Failed to find handler for '{}' method.", invocationMessage.getTarget());
                            }
                            break;
                        case 3:
                            this.logger.ColorUtils("Close message received from server.");
                            stop(((CloseMessage) hubMessage).getError());
                            break;
                        case 5:
                            CompletionMessage completionMessage = (CompletionMessage) hubMessage;
                            InvocationRequest invocationRequestTryRemoveInvocation = connectionState.tryRemoveInvocation(completionMessage.getInvocationId());
                            if (invocationRequestTryRemoveInvocation == null) {
                                this.logger.ColorUtilsCompanion("Dropped unsolicited Completion message for invocation '{}'.", completionMessage.getInvocationId());
                            } else {
                                invocationRequestTryRemoveInvocation.complete(completionMessage);
                            }
                            break;
                        case 6:
                            StreamItem streamItem = (StreamItem) hubMessage;
                            InvocationRequest invocation = connectionState.getInvocation(streamItem.getInvocationId());
                            if (invocation == null) {
                                this.logger.ColorUtilsCompanion("Dropped unsolicited Completion message for invocation '{}'.", streamItem.getInvocationId());
                            } else {
                                invocation.addItem(streamItem);
                            }
                            break;
                        case 7:
                        case 8:
                            this.logger.IsEnabledMessageCompanion("This client does not support {} messages.", hubMessage.getMessageType());
                            throw new UnsupportedOperationException(String.format("The message type %s is not supported yet.", hubMessage.getMessageType()));
                    }
                }
            }
        } finally {
            this.state.unlock();
        }
    }

    public Completable stop() {
        return stop(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: stopConnection, reason: merged with bridge method [inline-methods] */
    public void m1213lambda$start$6$commicrosoftsignalrHubConnection(String str) {
        RuntimeException runtimeException;
        this.state.lock();
        try {
            ConnectionState connectionStateUnsynchronized = this.state.getConnectionStateUnsynchronized(Boolean.TRUE);
            if (connectionStateUnsynchronized == null) {
                this.logger.ColorUtilsCompanion("'stopConnection' called with a null ConnectionState. This is not expected, please file a bug. https://github.com/dotnet/aspnetcore/issues/new?assignees=&labels=&template=bug_report.md");
                return;
            }
            if (connectionStateUnsynchronized.stopError != null) {
                str = connectionStateUnsynchronized.stopError;
            }
            if (str != null) {
                runtimeException = new RuntimeException(str);
                this.logger.IsEnabledMessageCompanion("HubConnection disconnected with an error {}.", str);
            } else {
                runtimeException = null;
            }
            this.state.setConnectionState(null);
            connectionStateUnsynchronized.cancelOutstandingInvocations(runtimeException);
            connectionStateUnsynchronized.close();
            this.logger.ColorUtils("HubConnection stopped.");
            this.state.changeState(HubConnectionState.DISCONNECTED);
            this.state.unlock();
            List<OnClosedCallback> list = this.onClosedCallbackList;
            if (list != null) {
                Iterator<OnClosedCallback> it = list.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().invoke(runtimeException);
                    } catch (Exception e) {
                        this.logger.IsEnabledMessageCompanion("Invoking 'onClosed' method failed:", (Throwable) e);
                    }
                }
            }
        } finally {
            this.state.unlock();
        }
    }

    public void send(String str, Object... objArr) {
        this.state.lock();
        try {
            if (this.state.getHubConnectionState() != HubConnectionState.CONNECTED) {
                throw new RuntimeException("The 'send' method cannot be called if the connection is not active.");
            }
            sendInvocationMessage(str, objArr);
        } finally {
            this.state.unlock();
        }
    }

    private void sendInvocationMessage(String str, Object[] objArr) {
        sendInvocationMessage(str, objArr, null, Boolean.FALSE);
    }

    private void sendInvocationMessage(String str, Object[] objArr, String str2, Boolean bool) {
        HubMessage invocationMessage;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Object[] objArrCheckUploadStream = checkUploadStream(objArr, arrayList, arrayList2);
        if (bool.booleanValue()) {
            invocationMessage = new StreamInvocationMessage(null, str2, str, objArrCheckUploadStream, arrayList);
        } else {
            invocationMessage = new InvocationMessage(null, str2, str, objArrCheckUploadStream, arrayList);
        }
        sendHubMessageWithLock(invocationMessage);
        launchStreams(arrayList, arrayList2);
    }

    void launchStreams(List<String> list, List<Observable> list2) {
        if (list2.isEmpty()) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            final String str = list.get(i);
            list2.get(i).subscribe(new Consumer() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda43
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) throws Exception {
                    this.f$0.m1205lambda$launchStreams$14$commicrosoftsignalrHubConnection(str, obj);
                }
            }, new Consumer() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda1
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) throws Exception {
                    this.f$0.m1206lambda$launchStreams$15$commicrosoftsignalrHubConnection(str, obj);
                }
            }, new io.reactivex.functions.Action() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda2
                @Override // io.reactivex.functions.Action
                public final void run() throws Exception {
                    this.f$0.m1207lambda$launchStreams$16$commicrosoftsignalrHubConnection(str);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$launchStreams$14$com-microsoft-signalr-HubConnection, reason: not valid java name */
    /* synthetic */ void m1205lambda$launchStreams$14$commicrosoftsignalrHubConnection(String str, Object obj) throws Exception {
        sendHubMessageWithLock(new StreamItem(null, str, obj));
    }

    /* JADX INFO: renamed from: lambda$launchStreams$15$com-microsoft-signalr-HubConnection, reason: not valid java name */
    /* synthetic */ void m1206lambda$launchStreams$15$commicrosoftsignalrHubConnection(String str, Object obj) throws Exception {
        sendHubMessageWithLock(new CompletionMessage(null, str, null, obj.toString()));
    }

    /* JADX INFO: renamed from: lambda$launchStreams$16$com-microsoft-signalr-HubConnection, reason: not valid java name */
    /* synthetic */ void m1207lambda$launchStreams$16$commicrosoftsignalrHubConnection(String str) throws Exception {
        sendHubMessageWithLock(new CompletionMessage(null, str, null, null));
    }

    Object[] checkUploadStream(Object[] objArr, List<String> list, List<Observable> list2) {
        if (objArr == null) {
            return new Object[]{null};
        }
        ConnectionState connectionState = this.state.getConnectionState();
        ArrayList arrayList = new ArrayList(Arrays.asList(objArr));
        for (Object obj : objArr) {
            if (obj instanceof Observable) {
                arrayList.remove(obj);
                list.add(connectionState.getNextInvocationId());
                list2.add((Observable) obj);
            }
        }
        return arrayList.toArray();
    }

    public Completable invoke(String str, Object... objArr) {
        this.state.lock();
        try {
            if (this.state.getHubConnectionState() != HubConnectionState.CONNECTED) {
                throw new RuntimeException("The 'invoke' method cannot be called if the connection is not active.");
            }
            ConnectionState connectionStateUnsynchronized = this.state.getConnectionStateUnsynchronized(Boolean.FALSE);
            String nextInvocationId = connectionStateUnsynchronized.getNextInvocationId();
            final CompletableSubject completableSubjectColorUtils = CompletableSubject.ColorUtils();
            InvocationRequest invocationRequest = new InvocationRequest(null, nextInvocationId);
            connectionStateUnsynchronized.addInvocation(invocationRequest);
            invocationRequest.getPendingCall().subscribe(new Consumer() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda4
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    completableSubjectColorUtils.onComplete();
                }
            }, new Consumer() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda5
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    completableSubjectColorUtils.onError((Throwable) obj);
                }
            }, new io.reactivex.functions.Action() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda6
                @Override // io.reactivex.functions.Action
                public final void run() {
                    completableSubjectColorUtils.onComplete();
                }
            });
            sendInvocationMessage(str, objArr, nextInvocationId, Boolean.FALSE);
            return completableSubjectColorUtils;
        } finally {
            this.state.unlock();
        }
    }

    public <T> Single<T> invoke(Class<T> cls, String str, Object... objArr) {
        return invoke(cls, cls, str, objArr);
    }

    public <T> Single<T> invoke(Type type, String str, Object... objArr) {
        return invoke(type, Utils.typeToClass(type), str, objArr);
    }

    private <T> Single<T> invoke(Type type, final Class<?> cls, String str, Object... objArr) {
        this.state.lock();
        try {
            if (this.state.getHubConnectionState() != HubConnectionState.CONNECTED) {
                throw new RuntimeException("The 'invoke' method cannot be called if the connection is not active.");
            }
            ConnectionState connectionStateUnsynchronized = this.state.getConnectionStateUnsynchronized(Boolean.FALSE);
            String nextInvocationId = connectionStateUnsynchronized.getNextInvocationId();
            InvocationRequest invocationRequest = new InvocationRequest(type, nextInvocationId);
            connectionStateUnsynchronized.addInvocation(invocationRequest);
            final SingleSubject singleSubjectIsEnabledMessageCompanion = SingleSubject.IsEnabledMessageCompanion();
            invocationRequest.getPendingCall().subscribe(new Consumer() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda30
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    singleSubjectIsEnabledMessageCompanion.onSuccess(Utils.cast((Class<?>) cls, obj));
                }
            }, new Consumer() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda31
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    singleSubjectIsEnabledMessageCompanion.onError((Throwable) obj);
                }
            });
            sendInvocationMessage(str, objArr, nextInvocationId, Boolean.FALSE);
            return singleSubjectIsEnabledMessageCompanion;
        } finally {
            this.state.unlock();
        }
    }

    public <T> Observable<T> stream(Class<T> cls, String str, Object... objArr) {
        return stream(cls, cls, str, objArr);
    }

    public <T> Observable<T> stream(Type type, String str, Object... objArr) {
        return stream(type, Utils.typeToClass(type), str, objArr);
    }

    private <T> Observable<T> stream(Type type, final Class<?> cls, String str, Object... objArr) {
        this.state.lock();
        try {
            if (this.state.getHubConnectionState() != HubConnectionState.CONNECTED) {
                throw new RuntimeException("The 'stream' method cannot be called if the connection is not active.");
            }
            final ConnectionState connectionStateUnsynchronized = this.state.getConnectionStateUnsynchronized(Boolean.FALSE);
            final String nextInvocationId = connectionStateUnsynchronized.getNextInvocationId();
            InvocationRequest invocationRequest = new InvocationRequest(type, nextInvocationId);
            connectionStateUnsynchronized.addInvocation(invocationRequest);
            final AtomicInteger atomicInteger = new AtomicInteger();
            final ReplaySubject replaySubjectIsEnabledMessage = ReplaySubject.IsEnabledMessage();
            invocationRequest.getPendingCall().subscribe(new Consumer() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda14
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    replaySubjectIsEnabledMessage.onNext(Utils.cast((Class<?>) cls, obj));
                }
            }, new Consumer() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda15
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    replaySubjectIsEnabledMessage.onError((Throwable) obj);
                }
            }, new io.reactivex.functions.Action() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda16
                @Override // io.reactivex.functions.Action
                public final void run() {
                    replaySubjectIsEnabledMessage.onComplete();
                }
            });
            Observable<T> observableDoOnSubscribe = replaySubjectIsEnabledMessage.doOnSubscribe(new Consumer() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda17
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    atomicInteger.incrementAndGet();
                }
            });
            sendInvocationMessage(str, objArr, nextInvocationId, Boolean.TRUE);
            return observableDoOnSubscribe.doOnDispose(new io.reactivex.functions.Action() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda18
                @Override // io.reactivex.functions.Action
                public final void run() throws Exception {
                    this.f$0.m1218lambda$stream$26$commicrosoftsignalrHubConnection(atomicInteger, nextInvocationId, connectionStateUnsynchronized, replaySubjectIsEnabledMessage);
                }
            });
        } finally {
            this.state.unlock();
        }
    }

    /* JADX INFO: renamed from: lambda$stream$26$com-microsoft-signalr-HubConnection, reason: not valid java name */
    /* synthetic */ void m1218lambda$stream$26$commicrosoftsignalrHubConnection(AtomicInteger atomicInteger, String str, ConnectionState connectionState, ReplaySubject replaySubject) throws Exception {
        if (atomicInteger.decrementAndGet() == 0) {
            sendHubMessageWithLock(new CancelInvocationMessage(null, str));
            connectionState.tryRemoveInvocation(str);
            replaySubject.onComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendHubMessageWithLock(HubMessage hubMessage) {
        this.state.lock();
        try {
            if (this.state.getHubConnectionState() != HubConnectionState.CONNECTED) {
                throw new RuntimeException("Trying to send and message while the connection is not active.");
            }
            ByteBuffer byteBufferWriteMessage = this.protocol.writeMessage(hubMessage);
            if (hubMessage.getMessageType() == HubMessageType.INVOCATION) {
                this.logger.IsEnabledMessageCompanion("Sending {} message '{}'.", hubMessage.getMessageType().name(), ((InvocationMessage) hubMessage).getInvocationId());
            } else if (hubMessage.getMessageType() == HubMessageType.STREAM_INVOCATION) {
                this.logger.IsEnabledMessageCompanion("Sending {} message '{}'.", hubMessage.getMessageType().name(), ((StreamInvocationMessage) hubMessage).getInvocationId());
            } else {
                this.logger.ColorUtils("Sending {} message.", hubMessage.getMessageType().name());
            }
            ConnectionState connectionStateUnsynchronized = this.state.getConnectionStateUnsynchronized(Boolean.FALSE);
            connectionStateUnsynchronized.transport.send(byteBufferWriteMessage).subscribeWith(CompletableSubject.ColorUtils());
            connectionStateUnsynchronized.resetKeepAlive();
        } finally {
            this.state.unlock();
        }
    }

    public void remove(String str) {
        this.handlers.remove(str);
        this.logger.FlutterError("Removing handlers for client method: {}.", str);
    }

    public void onClosed(OnClosedCallback onClosedCallback) {
        if (this.onClosedCallbackList == null) {
            this.onClosedCallbackList = new ArrayList();
        }
        this.onClosedCallbackList.add(onClosedCallback);
    }

    public Subscription on(String str, final Action action) {
        return registerHandler(str, new ActionBase() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda34
            @Override // com.microsoft.signalr.ActionBase
            public final void invoke(Object[] objArr) {
                action.invoke();
            }
        }, new Type[0]);
    }

    public <T1> Subscription on(String str, final Action1<T1> action1, final Class<T1> cls) {
        return registerHandler(str, new ActionBase() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda8
            @Override // com.microsoft.signalr.ActionBase
            public final void invoke(Object[] objArr) {
                action1.invoke(Utils.cast((Class<?>) cls, objArr[0]));
            }
        }, cls);
    }

    public <T1, T2> Subscription on(String str, final Action2<T1, T2> action2, final Class<T1> cls, final Class<T2> cls2) {
        return registerHandler(str, new ActionBase() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda13
            @Override // com.microsoft.signalr.ActionBase
            public final void invoke(Object[] objArr) {
                action2.invoke(Utils.cast((Class<?>) cls, objArr[0]), Utils.cast((Class<?>) cls2, objArr[1]));
            }
        }, cls, cls2);
    }

    public <T1, T2, T3> Subscription on(String str, final Action3<T1, T2, T3> action3, final Class<T1> cls, final Class<T2> cls2, final Class<T3> cls3) {
        return registerHandler(str, new ActionBase() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda32
            @Override // com.microsoft.signalr.ActionBase
            public final void invoke(Object[] objArr) {
                action3.invoke(Utils.cast((Class<?>) cls, objArr[0]), Utils.cast((Class<?>) cls2, objArr[1]), Utils.cast((Class<?>) cls3, objArr[2]));
            }
        }, cls, cls2, cls3);
    }

    public <T1, T2, T3, T4> Subscription on(String str, final Action4<T1, T2, T3, T4> action4, final Class<T1> cls, final Class<T2> cls2, final Class<T3> cls3, final Class<T4> cls4) {
        return registerHandler(str, new ActionBase() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda37
            @Override // com.microsoft.signalr.ActionBase
            public final void invoke(Object[] objArr) {
                action4.invoke(Utils.cast((Class<?>) cls, objArr[0]), Utils.cast((Class<?>) cls2, objArr[1]), Utils.cast((Class<?>) cls3, objArr[2]), Utils.cast((Class<?>) cls4, objArr[3]));
            }
        }, cls, cls2, cls3, cls4);
    }

    public <T1, T2, T3, T4, T5> Subscription on(String str, final Action5<T1, T2, T3, T4, T5> action5, final Class<T1> cls, final Class<T2> cls2, final Class<T3> cls3, final Class<T4> cls4, final Class<T5> cls5) {
        return registerHandler(str, new ActionBase() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda7
            @Override // com.microsoft.signalr.ActionBase
            public final void invoke(Object[] objArr) {
                action5.invoke(Utils.cast((Class<?>) cls, objArr[0]), Utils.cast((Class<?>) cls2, objArr[1]), Utils.cast((Class<?>) cls3, objArr[2]), Utils.cast((Class<?>) cls4, objArr[3]), Utils.cast((Class<?>) cls5, objArr[4]));
            }
        }, cls, cls2, cls3, cls4, cls5);
    }

    public <T1, T2, T3, T4, T5, T6> Subscription on(String str, final Action6<T1, T2, T3, T4, T5, T6> action6, final Class<T1> cls, final Class<T2> cls2, final Class<T3> cls3, final Class<T4> cls4, final Class<T5> cls5, final Class<T6> cls6) {
        return registerHandler(str, new ActionBase() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda20
            @Override // com.microsoft.signalr.ActionBase
            public final void invoke(Object[] objArr) {
                action6.invoke(Utils.cast((Class<?>) cls, objArr[0]), Utils.cast((Class<?>) cls2, objArr[1]), Utils.cast((Class<?>) cls3, objArr[2]), Utils.cast((Class<?>) cls4, objArr[3]), Utils.cast((Class<?>) cls5, objArr[4]), Utils.cast((Class<?>) cls6, objArr[5]));
            }
        }, cls, cls2, cls3, cls4, cls5, cls6);
    }

    public <T1, T2, T3, T4, T5, T6, T7> Subscription on(String str, final Action7<T1, T2, T3, T4, T5, T6, T7> action7, final Class<T1> cls, final Class<T2> cls2, final Class<T3> cls3, final Class<T4> cls4, final Class<T5> cls5, final Class<T6> cls6, final Class<T7> cls7) {
        return registerHandler(str, new ActionBase() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda35
            @Override // com.microsoft.signalr.ActionBase
            public final void invoke(Object[] objArr) {
                action7.invoke(Utils.cast((Class<?>) cls, objArr[0]), Utils.cast((Class<?>) cls2, objArr[1]), Utils.cast((Class<?>) cls3, objArr[2]), Utils.cast((Class<?>) cls4, objArr[3]), Utils.cast((Class<?>) cls5, objArr[4]), Utils.cast((Class<?>) cls6, objArr[5]), Utils.cast((Class<?>) cls7, objArr[6]));
            }
        }, cls, cls2, cls3, cls4, cls5, cls6, cls7);
    }

    public <T1, T2, T3, T4, T5, T6, T7, T8> Subscription on(String str, final Action8<T1, T2, T3, T4, T5, T6, T7, T8> action8, final Class<T1> cls, final Class<T2> cls2, final Class<T3> cls3, final Class<T4> cls4, final Class<T5> cls5, final Class<T6> cls6, final Class<T7> cls7, final Class<T8> cls8) {
        return registerHandler(str, new ActionBase() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda28
            @Override // com.microsoft.signalr.ActionBase
            public final void invoke(Object[] objArr) {
                action8.invoke(Utils.cast((Class<?>) cls, objArr[0]), Utils.cast((Class<?>) cls2, objArr[1]), Utils.cast((Class<?>) cls3, objArr[2]), Utils.cast((Class<?>) cls4, objArr[3]), Utils.cast((Class<?>) cls5, objArr[4]), Utils.cast((Class<?>) cls6, objArr[5]), Utils.cast((Class<?>) cls7, objArr[6]), Utils.cast((Class<?>) cls8, objArr[7]));
            }
        }, cls, cls2, cls3, cls4, cls5, cls6, cls7, cls8);
    }

    public <T1> Subscription on(String str, final Action1<T1> action1, final Type type) {
        return registerHandler(str, new ActionBase() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda0
            @Override // com.microsoft.signalr.ActionBase
            public final void invoke(Object[] objArr) {
                action1.invoke(Utils.cast(type, objArr[0]));
            }
        }, type);
    }

    public <T1, T2> Subscription on(String str, final Action2<T1, T2> action2, final Type type, final Type type2) {
        return registerHandler(str, new ActionBase() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda11
            @Override // com.microsoft.signalr.ActionBase
            public final void invoke(Object[] objArr) {
                action2.invoke(Utils.cast(type, objArr[0]), Utils.cast(type2, objArr[1]));
            }
        }, type, type2);
    }

    public <T1, T2, T3> Subscription on(String str, final Action3<T1, T2, T3> action3, final Type type, final Type type2, final Type type3) {
        return registerHandler(str, new ActionBase() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda19
            @Override // com.microsoft.signalr.ActionBase
            public final void invoke(Object[] objArr) {
                action3.invoke(Utils.cast(type, objArr[0]), Utils.cast(type2, objArr[1]), Utils.cast(type3, objArr[2]));
            }
        }, type, type2, type3);
    }

    public <T1, T2, T3, T4> Subscription on(String str, final Action4<T1, T2, T3, T4> action4, final Type type, final Type type2, final Type type3, final Type type4) {
        return registerHandler(str, new ActionBase() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda27
            @Override // com.microsoft.signalr.ActionBase
            public final void invoke(Object[] objArr) {
                action4.invoke(Utils.cast(type, objArr[0]), Utils.cast(type2, objArr[1]), Utils.cast(type3, objArr[2]), Utils.cast(type4, objArr[3]));
            }
        }, type, type2, type3, type4);
    }

    public <T1, T2, T3, T4, T5> Subscription on(String str, final Action5<T1, T2, T3, T4, T5> action5, final Type type, final Type type2, final Type type3, final Type type4, final Type type5) {
        return registerHandler(str, new ActionBase() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda12
            @Override // com.microsoft.signalr.ActionBase
            public final void invoke(Object[] objArr) {
                action5.invoke(Utils.cast(type, objArr[0]), Utils.cast(type2, objArr[1]), Utils.cast(type3, objArr[2]), Utils.cast(type4, objArr[3]), Utils.cast(type5, objArr[4]));
            }
        }, type, type2, type3, type4, type5);
    }

    public <T1, T2, T3, T4, T5, T6> Subscription on(String str, final Action6<T1, T2, T3, T4, T5, T6> action6, final Type type, final Type type2, final Type type3, final Type type4, final Type type5, final Type type6) {
        return registerHandler(str, new ActionBase() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda29
            @Override // com.microsoft.signalr.ActionBase
            public final void invoke(Object[] objArr) {
                action6.invoke(Utils.cast(type, objArr[0]), Utils.cast(type2, objArr[1]), Utils.cast(type3, objArr[2]), Utils.cast(type4, objArr[3]), Utils.cast(type5, objArr[4]), Utils.cast(type6, objArr[5]));
            }
        }, type, type2, type3, type4, type5, type6);
    }

    public <T1, T2, T3, T4, T5, T6, T7> Subscription on(String str, final Action7<T1, T2, T3, T4, T5, T6, T7> action7, final Type type, final Type type2, final Type type3, final Type type4, final Type type5, final Type type6, final Type type7) {
        return registerHandler(str, new ActionBase() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda23
            @Override // com.microsoft.signalr.ActionBase
            public final void invoke(Object[] objArr) {
                action7.invoke(Utils.cast(type, objArr[0]), Utils.cast(type2, objArr[1]), Utils.cast(type3, objArr[2]), Utils.cast(type4, objArr[3]), Utils.cast(type5, objArr[4]), Utils.cast(type6, objArr[5]), Utils.cast(type7, objArr[6]));
            }
        }, type, type2, type3, type4, type5, type6, type7);
    }

    public <T1, T2, T3, T4, T5, T6, T7, T8> Subscription on(String str, final Action8<T1, T2, T3, T4, T5, T6, T7, T8> action8, final Type type, final Type type2, final Type type3, final Type type4, final Type type5, final Type type6, final Type type7, final Type type8) {
        return registerHandler(str, new ActionBase() { // from class: com.microsoft.signalr.HubConnection$$ExternalSyntheticLambda24
            @Override // com.microsoft.signalr.ActionBase
            public final void invoke(Object[] objArr) {
                action8.invoke(Utils.cast(type, objArr[0]), Utils.cast(type2, objArr[1]), Utils.cast(type3, objArr[2]), Utils.cast(type4, objArr[3]), Utils.cast(type5, objArr[4]), Utils.cast(type6, objArr[5]), Utils.cast(type7, objArr[6]), Utils.cast(type8, objArr[7]));
            }
        }, type, type2, type3, type4, type5, type6, type7, type8);
    }

    private Subscription registerHandler(String str, ActionBase actionBase, Type... typeArr) {
        InvocationHandler invocationHandlerPut = this.handlers.put(str, actionBase, typeArr);
        this.logger.ColorUtils("Registering handler for client method: '{}'.", str);
        return new Subscription(this.handlers, invocationHandlerPut, str);
    }

    final class ConnectionState implements InvocationBinder {
        private final HubConnection connection;
        public String connectionId;
        public Completable startTask;
        public String stopError;
        public Transport transport;
        private final AtomicInteger nextId = new AtomicInteger(0);
        private final HashMap<String, InvocationRequest> pendingInvocations = new HashMap<>();
        private final AtomicLong nextServerTimeout = new AtomicLong();
        private final AtomicLong nextPingActivation = new AtomicLong();
        private Timer pingTimer = null;
        private Boolean handshakeReceived = Boolean.FALSE;
        private ScheduledExecutorService handshakeTimeout = null;
        public final Lock lock = new ReentrantLock();
        public final CompletableSubject handshakeResponseSubject = CompletableSubject.ColorUtils();

        public ConnectionState(HubConnection hubConnection) {
            this.connection = hubConnection;
        }

        public final String getNextInvocationId() {
            return Integer.toString(this.nextId.incrementAndGet());
        }

        public final void cancelOutstandingInvocations(Exception exc) {
            this.lock.lock();
            try {
                for (String str : this.pendingInvocations.keySet()) {
                    if (exc == null) {
                        this.pendingInvocations.get(str).cancel();
                    } else {
                        this.pendingInvocations.get(str).fail(exc);
                    }
                }
                this.pendingInvocations.clear();
            } finally {
                this.lock.unlock();
            }
        }

        public final void addInvocation(InvocationRequest invocationRequest) {
            this.lock.lock();
            try {
                if (this.pendingInvocations.containsKey(invocationRequest.getInvocationId())) {
                    throw new IllegalStateException("Invocation Id is already used");
                }
                this.pendingInvocations.put(invocationRequest.getInvocationId(), invocationRequest);
            } finally {
                this.lock.unlock();
            }
        }

        public final InvocationRequest getInvocation(String str) {
            this.lock.lock();
            try {
                return this.pendingInvocations.get(str);
            } finally {
                this.lock.unlock();
            }
        }

        public final InvocationRequest tryRemoveInvocation(String str) {
            this.lock.lock();
            try {
                return this.pendingInvocations.remove(str);
            } finally {
                this.lock.unlock();
            }
        }

        public final void resetServerTimeout() {
            this.nextServerTimeout.set(System.currentTimeMillis() + HubConnection.this.serverTimeout);
        }

        public final void resetKeepAlive() {
            this.nextPingActivation.set(System.currentTimeMillis() + HubConnection.this.keepAliveInterval);
        }

        public final void activatePingTimer() {
            Timer timer = new Timer();
            this.pingTimer = timer;
            timer.schedule(new TimerTask() { // from class: com.microsoft.signalr.HubConnection.ConnectionState.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    try {
                        if (System.currentTimeMillis() > ConnectionState.this.nextServerTimeout.get()) {
                            HubConnection.this.stop("Server timeout elapsed without receiving a message from the server.");
                        } else if (System.currentTimeMillis() > ConnectionState.this.nextPingActivation.get()) {
                            HubConnection.this.sendHubMessageWithLock(PingMessage.getInstance());
                        }
                    } catch (Exception e) {
                        HubConnection.this.logger.ColorUtilsCompanion("Error sending ping: {}.", e.getMessage());
                        ConnectionState.this.pingTimer.cancel();
                    }
                }
            }, new Date(0L), HubConnection.this.tickRate);
        }

        public final void handleHandshake(ByteBuffer byteBuffer) {
            if (this.handshakeReceived.booleanValue()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            byte b = byteBuffer.get();
            while (b != 30) {
                arrayList.add(Byte.valueOf(b));
                b = byteBuffer.get();
            }
            int size = arrayList.size();
            byte[] bArr = new byte[size];
            for (int i = 0; i < size; i++) {
                bArr[i] = ((Byte) arrayList.get(i)).byteValue();
            }
            try {
                HandshakeResponseMessage handshakeResponse = HandshakeProtocol.parseHandshakeResponse(new String(bArr, StandardCharsets.UTF_8));
                if (handshakeResponse.getHandshakeError() != null) {
                    StringBuilder sb = new StringBuilder("Error in handshake ");
                    sb.append(handshakeResponse.getHandshakeError());
                    String string = sb.toString();
                    HubConnection.this.logger.ColorUtilsCompanion(string);
                    RuntimeException runtimeException = new RuntimeException(string);
                    errorHandshake(runtimeException);
                    throw runtimeException;
                }
                this.handshakeReceived = Boolean.TRUE;
                this.handshakeResponseSubject.onComplete();
            } catch (RuntimeException e) {
                RuntimeException runtimeException2 = new RuntimeException("An invalid handshake response was received from the server.", e);
                errorHandshake(runtimeException2);
                throw runtimeException2;
            }
        }

        public final void timeoutHandshakeResponse(long j, TimeUnit timeUnit) {
            ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
            this.handshakeTimeout = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
            scheduledExecutorServiceNewSingleThreadScheduledExecutor.schedule(new Runnable() { // from class: com.microsoft.signalr.HubConnection$ConnectionState$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1219x2c6aa90();
                }
            }, j, timeUnit);
        }

        /* JADX INFO: renamed from: lambda$timeoutHandshakeResponse$0$com-microsoft-signalr-HubConnection$ConnectionState, reason: not valid java name */
        final /* synthetic */ void m1219x2c6aa90() {
            errorHandshake(new TimeoutException("Timed out waiting for the server to respond to the handshake message."));
        }

        public final void close() {
            this.handshakeResponseSubject.onComplete();
            Timer timer = this.pingTimer;
            if (timer != null) {
                timer.cancel();
            }
            ScheduledExecutorService scheduledExecutorService = this.handshakeTimeout;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        @Override // com.microsoft.signalr.InvocationBinder
        public final Type getReturnType(String str) {
            InvocationRequest invocation = getInvocation(str);
            if (invocation == null) {
                return null;
            }
            return invocation.getReturnType();
        }

        @Override // com.microsoft.signalr.InvocationBinder
        public final List<Type> getParameterTypes(String str) {
            List<InvocationHandler> list = this.connection.handlers.get(str);
            if (list == null) {
                HubConnection.this.logger.ColorUtilsCompanion("Failed to find handler for '{}' method.", str);
                return HubConnection.emptyArray;
            }
            if (list.isEmpty()) {
                throw new RuntimeException(String.format("There are no callbacks registered for the method '%s'.", str));
            }
            return list.get(0).getTypes();
        }

        private void errorHandshake(Exception exc) {
            this.lock.lock();
            try {
                CompletableSubject completableSubject = this.handshakeResponseSubject;
                if (completableSubject.ColorUtils.get() != CompletableSubject.ColorUtilsCompanion || completableSubject.IsEnabledMessageCompanion != null) {
                    CompletableSubject completableSubject2 = this.handshakeResponseSubject;
                    if (completableSubject2.ColorUtils.get() != CompletableSubject.ColorUtilsCompanion || completableSubject2.IsEnabledMessageCompanion == null) {
                        this.handshakeResponseSubject.onError(exc);
                    }
                }
            } finally {
                this.lock.unlock();
            }
        }
    }

    final class ReconnectingConnectionState {
        private final Logger logger;
        private ConnectionState state;
        private final Lock lock = new ReentrantLock();
        private HubConnectionState hubConnectionState = HubConnectionState.DISCONNECTED;

        public ReconnectingConnectionState(Logger logger) {
            this.logger = logger;
        }

        public final void setConnectionState(ConnectionState connectionState) {
            this.lock.lock();
            try {
                this.state = connectionState;
            } finally {
                this.lock.unlock();
            }
        }

        public final ConnectionState getConnectionStateUnsynchronized(Boolean bool) {
            if (bool.booleanValue() || this.state != null) {
                return this.state;
            }
            throw new RuntimeException("Connection is not active.");
        }

        public final ConnectionState getConnectionState() {
            this.lock.lock();
            try {
                ConnectionState connectionState = this.state;
                if (connectionState != null) {
                    return connectionState;
                }
                throw new RuntimeException("Connection is not active.");
            } finally {
                this.lock.unlock();
            }
        }

        public final void changeState(HubConnectionState hubConnectionState, HubConnectionState hubConnectionState2) {
            this.lock.lock();
            try {
                this.logger.IsEnabledMessageCompanion("The HubConnection is attempting to transition from the {} state to the {} state.", hubConnectionState, hubConnectionState2);
                HubConnectionState hubConnectionState3 = this.hubConnectionState;
                if (hubConnectionState3 == hubConnectionState) {
                    this.hubConnectionState = hubConnectionState2;
                } else {
                    this.logger.ColorUtilsCompanion("The HubConnection failed to transition from the {} state to the {} state because it was actually in the {} state.", hubConnectionState, hubConnectionState2, hubConnectionState3);
                    throw new RuntimeException(String.format("The HubConnection failed to transition from the '%s' state to the '%s' state because it was actually in the '%s' state.", hubConnectionState, hubConnectionState2, this.hubConnectionState));
                }
            } finally {
                this.lock.unlock();
            }
        }

        public final void changeState(HubConnectionState hubConnectionState) {
            this.lock.lock();
            try {
                this.logger.IsEnabledMessageCompanion("The HubConnection is transitioning from the {} state to the {} state.", this.hubConnectionState, hubConnectionState);
                this.hubConnectionState = hubConnectionState;
            } finally {
                this.lock.unlock();
            }
        }

        public final void lock() {
            this.lock.lock();
        }

        public final void unlock() {
            this.lock.unlock();
        }

        public final HubConnectionState getHubConnectionState() {
            return this.hubConnectionState;
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        try {
            stop().blockingAwait();
        } finally {
            HttpClient httpClient = this.httpClient;
            if (httpClient != null && (httpClient instanceof DefaultHttpClient)) {
                httpClient.close();
            }
        }
    }

    void setTickRate(long j) {
        this.tickRate = j;
    }

    public void setServerTimeout(long j) {
        this.serverTimeout = j;
    }

    public void setKeepAliveInterval(long j) {
        this.keepAliveInterval = j;
    }

    public long getServerTimeout() {
        return this.serverTimeout;
    }

    public long getKeepAliveInterval() {
        return this.keepAliveInterval;
    }

    String getBaseUrl() {
        return this.baseUrl;
    }
}
