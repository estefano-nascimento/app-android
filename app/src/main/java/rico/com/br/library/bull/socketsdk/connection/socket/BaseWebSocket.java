package rico.com.br.library.bull.socketsdk.connection.socket;

import com.dynatrace.android.agent.Global;
import io.reactivex.disposables.Disposable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;
import rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket;
import rico.com.br.library.bull.socketsdk.connection.socket.config.SocketConfig;
import rico.com.br.library.bull.socketsdk.data.model.EventResult;
import rico.com.br.library.bull.socketsdk.data.model.SocketEnvironment;
import rico.com.br.library.bull.socketsdk.data.model.WebSocketEnvironment;
import rico.com.br.library.bull.socketsdk.extentions.ByteStringExtentionKt;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;
import rico.com.br.library.bull.socketsdk.utils.SocketLogKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000b\u001a\u00020\n2\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u000b\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/BaseWebSocket;", "Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket;", "Lokhttp3/OkHttpClient;", "p0", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;", "p1", "<init>", "(Lokhttp3/OkHttpClient;Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;)V", "Lkotlin/Function1;", "Lrico/com/br/library/bull/socketsdk/data/model/EventResult;", "", "FlutterError", "(Lkotlin/jvm/functions/Function1;)V", "IsEnabledMessageCompanion", "()V", "Lokio/ByteString;", "ColorUtilsCompanion", "(Lokio/ByteString;)V", "", "IsEnabledMessage", "()Ljava/lang/String;", "Messages_gKt", "Lokhttp3/OkHttpClient;", "ToggleMessageCompanion", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;", "Lokhttp3/WebSocket;", "WakelockPlusApiCompanion", "Lokhttp3/WebSocket;", "Lrico/com/br/library/bull/socketsdk/connection/socket/BaseWebSocket$webSocketListener$1;", "WakelockPlusApi", "Lrico/com/br/library/bull/socketsdk/connection/socket/BaseWebSocket$webSocketListener$1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BaseWebSocket extends BaseSocket {

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final OkHttpClient IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final SocketConfig ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final BaseWebSocket$webSocketListener$1 FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private WebSocket IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v1, types: [rico.com.br.library.bull.socketsdk.connection.socket.BaseWebSocket$webSocketListener$1] */
    public BaseWebSocket(OkHttpClient okHttpClient, SocketConfig socketConfig) {
        super(socketConfig);
        Intrinsics.checkNotNullParameter(okHttpClient, "");
        Intrinsics.checkNotNullParameter(socketConfig, "");
        this.IsEnabledMessageCompanion = okHttpClient;
        this.ColorUtilsCompanion = socketConfig;
        this.FlutterError = new WebSocketListener() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseWebSocket$webSocketListener$1
            @Override // okhttp3.WebSocketListener
            public final void onOpen(WebSocket p0, Response p1) {
                if (p0 != null && p1 != null) {
                    super.onOpen(p0, p1);
                }
                SocketLogKt.ColorUtilsCompanion(BaseSocket.SocketState.IsEnabledMessageCompanion, this.IsEnabledMessage.IsEnabledMessage(), "connection started");
                this.IsEnabledMessage.ToggleMessage.set(BaseSocket.SocketState.IsEnabledMessageCompanion);
                Disposable disposable = this.IsEnabledMessage.ColorUtilsCompanion;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.IsEnabledMessage.FlutterError(BaseSocket.SocketEvent.IsEnabledMessageCompanion, new EventResult(true, "", BaseSocket.SocketState.IsEnabledMessageCompanion, null, null, 24, null));
            }

            @Override // okhttp3.WebSocketListener
            public final void onMessage(WebSocket p0, ByteString p1) {
                if (p0 != null && p1 != null) {
                    super.onMessage(p0, p1);
                }
                if (p1 != null) {
                    BaseWebSocket baseWebSocket = this.IsEnabledMessage;
                    MessageType messageTypeIsEnabledMessage = ByteStringExtentionKt.IsEnabledMessage(p1);
                    if (messageTypeIsEnabledMessage == MessageType.MediaBrowserCompatMediaItem || messageTypeIsEnabledMessage == MessageType.ITrustedWebActivityServiceStubProxy || p1.ColorUtilsCompanion() < 2) {
                        return;
                    }
                    byte[] bArrWakelockPlusApiCompanion = p1.IsEnabledMessage(2, p1.ColorUtilsCompanion()).WakelockPlusApiCompanion();
                    Intrinsics.checkNotNullExpressionValue(bArrWakelockPlusApiCompanion, "");
                    baseWebSocket.ColorUtils(messageTypeIsEnabledMessage, bArrWakelockPlusApiCompanion);
                }
            }

            @Override // okhttp3.WebSocketListener
            public final void onClosing(WebSocket p0, int p1, String p2) {
                if (p0 != null && p2 != null) {
                    super.onClosing(p0, p1, p2);
                }
                SocketLogKt.ColorUtilsCompanion(BaseSocket.SocketState.Messages_gKt, this.IsEnabledMessage.IsEnabledMessage(), "on closing connection");
                this.IsEnabledMessage.ToggleMessage.set(BaseSocket.SocketState.Messages_gKt);
                BaseWebSocket baseWebSocket = this.IsEnabledMessage;
                BaseSocket.SocketEvent socketEvent = BaseSocket.SocketEvent.FlutterError;
                if (p2 == null) {
                    p2 = "";
                }
                baseWebSocket.FlutterError(socketEvent, new EventResult(true, p2, BaseSocket.SocketState.Messages_gKt, null, null, 24, null));
            }

            @Override // okhttp3.WebSocketListener
            public final void onClosed(WebSocket p0, int p1, String p2) {
                if (p0 != null && p2 != null) {
                    super.onClosed(p0, p1, p2);
                }
                SocketLogKt.ColorUtilsCompanion(BaseSocket.SocketState.FlutterError, this.IsEnabledMessage.IsEnabledMessage(), "on closed connection");
                this.IsEnabledMessage.ToggleMessage.set(BaseSocket.SocketState.FlutterError);
                if (p1 != 1000) {
                    this.IsEnabledMessage.ColorUtils(BaseSocket.SocketEvent.FlutterError, p2);
                } else {
                    this.IsEnabledMessage.ColorUtilsCompanion(BaseSocket.SocketEvent.FlutterError, p2);
                }
            }

            @Override // okhttp3.WebSocketListener
            public final void onFailure(WebSocket p0, Throwable p1, Response p2) {
                if (p0 != null && p1 != null) {
                    super.onFailure(p0, p1, p2);
                }
                BaseSocket.SocketState socketState = BaseSocket.SocketState.FlutterError;
                String strIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage();
                String message = p1 != null ? p1.getMessage() : null;
                StringBuilder sb = new StringBuilder("on failure connection: ");
                sb.append(message);
                SocketLogKt.ColorUtilsCompanion(socketState, strIsEnabledMessage, sb.toString());
                this.IsEnabledMessage.ToggleMessage.set(BaseSocket.SocketState.FlutterError);
                this.IsEnabledMessage.ColorUtils(BaseSocket.SocketEvent.ColorUtilsCompanion, p1 != null ? p1.getMessage() : null);
            }
        };
    }

    @Override // rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket
    public final void FlutterError(Function1<? super EventResult, Unit> p0) {
        SocketLogKt.ColorUtilsCompanion(BaseSocket.SocketState.IsEnabledMessage, IsEnabledMessage(), "start connection");
        this.ToggleMessage.set(BaseSocket.SocketState.IsEnabledMessage);
        FlutterError(BaseSocket.SocketEvent.ColorUtils, new EventResult(true, "", BaseSocket.SocketState.IsEnabledMessage, null, null, 24, null));
        this.IsEnabledMessage = this.IsEnabledMessageCompanion.newWebSocket(new Request.Builder().url(IsEnabledMessage()).build(), this.FlutterError);
    }

    @Override // rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket
    public final void IsEnabledMessageCompanion() {
        WebSocket webSocket = this.IsEnabledMessage;
        if (webSocket != null) {
            webSocket.close(1000, "");
        }
        Disposable disposable = this.ColorUtilsCompanion;
        if (disposable != null) {
            disposable.dispose();
        }
        ColorUtilsCompanion(BaseSocket.SocketEvent.FlutterError, "");
        super.IsEnabledMessageCompanion();
    }

    @Override // rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket
    public final void ColorUtilsCompanion(ByteString p0) {
        if (p0 != null) {
            WebSocket webSocket = this.IsEnabledMessage;
            if ((webSocket != null ? Boolean.valueOf(webSocket.send(p0)) : null) != null) {
                return;
            }
        }
        throw new UnsupportedOperationException("data param should not be null");
    }

    @Override // rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket
    public final String IsEnabledMessage() {
        String uRL$socketsdk_release = this.ColorUtilsCompanion.IsEnabledMessage.getURL$socketsdk_release();
        int port = this.ColorUtilsCompanion.IsEnabledMessage.getPort();
        String endpoint = "";
        if (this.ColorUtilsCompanion.IsEnabledMessage.isWebSocket$socketsdk_release()) {
            SocketEnvironment socketEnvironment = this.ColorUtilsCompanion.IsEnabledMessage;
            Intrinsics.checkNotNull(socketEnvironment, "");
            endpoint = ((WebSocketEnvironment) socketEnvironment).getEndpoint();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(uRL$socketsdk_release);
        sb.append(Global.COLON);
        sb.append(port);
        sb.append("/");
        sb.append(endpoint);
        return sb.toString();
    }
}
