package com.tencent.cloud.ai.network.okhttp3.internal.ws;

import com.google.common.net.HttpHeaders;
import com.tencent.cloud.ai.network.helper.AiOkHttpHelper;
import com.tencent.cloud.ai.network.helper.NetworkLogger;
import com.tencent.cloud.ai.network.okhttp3.Call;
import com.tencent.cloud.ai.network.okhttp3.Callback;
import com.tencent.cloud.ai.network.okhttp3.Request;
import com.tencent.cloud.ai.network.okhttp3.Response;
import com.tencent.cloud.ai.network.okhttp3.WebSocket;
import com.tencent.cloud.ai.network.okhttp3.WebSocketListener;
import com.tencent.cloud.ai.network.okhttp3.internal.c;
import com.tencent.cloud.ai.network.okhttp3.internal.connection.b;
import com.tencent.cloud.ai.network.okhttp3.internal.ws.WebSocketReader;
import com.tencent.cloud.ai.network.okhttp3.internal.ws.WebSocketWriter;
import com.tencent.cloud.ai.network.okhttp3.q;
import com.tencent.cloud.ai.network.okio.ByteString;
import com.tencent.cloud.ai.network.okio.e;
import com.tencent.cloud.ai.network.okio.f;
import com.tencent.cloud.ai.network.okio.g;
import com.tencent.cloud.ai.network.okio.n;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
public final class RealWebSocket implements WebSocket, WebSocketReader.FrameCallback {
    public static final /* synthetic */ boolean ColorUtilsCompanion = true;
    public static final List<q> IsEnabledMessageCompanion = Collections.singletonList(q.HTTP_1_1);
    public ScheduledExecutorService ArtificialStackFrames;
    public final WebSocketListener ColorUtils;
    public boolean CoroutineDebuggingKt;
    public final long FlutterError;
    public ScheduledFuture<?> ICustomTabsCallback;
    public String ICustomTabsCallbackDefault;
    public int ICustomTabsCallbackStubProxy;
    public int ICustomTabsCallback_Parcel;
    public boolean ICustomTabsService;
    public int ICustomTabsServiceDefault;
    public final Random IsEnabledMessage;
    public Call Messages_gKt;
    public WebSocketWriter ToggleMessage;
    public final String ToggleMessageCompanion;
    public WebSocketReader WakelockPlusApi;
    public long WakelockPlusApiCodec;
    public final Runnable WakelockPlusApiCompanion;
    public final ArrayDeque<Object> WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final ArrayDeque<ByteString> WakelockPlusApiCompanionExternalSyntheticLambda1;
    public Streams WakelockPlusApiCompanioncodec2;
    public int _BOUNDARY;
    public boolean _CREATION;

    /* JADX INFO: renamed from: com.tencent.cloud.ai.network.okhttp3.internal.ws.RealWebSocket$1, reason: invalid class name */
    public class AnonymousClass1 implements Callback {
        public final /* synthetic */ Request FlutterError;
        public final /* synthetic */ RealWebSocket IsEnabledMessage;

        @Override // com.tencent.cloud.ai.network.okhttp3.Callback
        public final void IsEnabledMessage(IOException iOException) {
            this.IsEnabledMessage.FlutterError();
        }

        @Override // com.tencent.cloud.ai.network.okhttp3.Callback
        public final void IsEnabledMessageCompanion(Response response) {
            b bVar = response.WakelockPlusApiCompanioncodec2;
            try {
                RealWebSocket realWebSocket = this.IsEnabledMessage;
                if (response.ColorUtilsCompanion != 101) {
                    StringBuilder sb = new StringBuilder("Expected HTTP 101 response but was '");
                    sb.append(response.ColorUtilsCompanion);
                    sb.append(" ");
                    sb.append(response.IsEnabledMessage);
                    sb.append("'");
                    throw new ProtocolException(sb.toString());
                }
                String strColorUtils = response.Messages_gKt.ColorUtils(HttpHeaders.CONNECTION);
                if (strColorUtils == null) {
                    strColorUtils = null;
                }
                if (!HttpHeaders.UPGRADE.equalsIgnoreCase(strColorUtils)) {
                    StringBuilder sb2 = new StringBuilder("Expected 'Connection' header value 'Upgrade' but was '");
                    sb2.append(strColorUtils);
                    sb2.append("'");
                    throw new ProtocolException(sb2.toString());
                }
                String strColorUtils2 = response.Messages_gKt.ColorUtils(HttpHeaders.UPGRADE);
                if (strColorUtils2 == null) {
                    strColorUtils2 = null;
                }
                if (!"websocket".equalsIgnoreCase(strColorUtils2)) {
                    StringBuilder sb3 = new StringBuilder("Expected 'Upgrade' header value 'websocket' but was '");
                    sb3.append(strColorUtils2);
                    sb3.append("'");
                    throw new ProtocolException(sb3.toString());
                }
                String strColorUtils3 = response.Messages_gKt.ColorUtils(HttpHeaders.SEC_WEBSOCKET_ACCEPT);
                if (strColorUtils3 == null) {
                    strColorUtils3 = null;
                }
                StringBuilder sb4 = new StringBuilder();
                sb4.append(realWebSocket.ToggleMessageCompanion);
                sb4.append("258EAFA5-E914-47DA-95CA-C5AB0DC85B11");
                String strIsEnabledMessage = ByteString.IsEnabledMessageCompanion(sb4.toString()).IsEnabledMessageCompanion().IsEnabledMessage();
                if (!strIsEnabledMessage.equals(strColorUtils3)) {
                    StringBuilder sb5 = new StringBuilder("Expected 'Sec-WebSocket-Accept' header value '");
                    sb5.append(strIsEnabledMessage);
                    sb5.append("' but was '");
                    sb5.append(strColorUtils3);
                    sb5.append("'");
                    throw new ProtocolException(sb5.toString());
                }
                if (bVar == null) {
                    throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
                }
                Streams streamsFlutterError = bVar.FlutterError();
                try {
                    StringBuilder sb6 = new StringBuilder("OkHttp WebSocket ");
                    sb6.append(this.FlutterError.ColorUtils.ToggleMessage());
                    this.IsEnabledMessage.FlutterError(sb6.toString(), streamsFlutterError);
                    WebSocketListener webSocketListener = this.IsEnabledMessage.ColorUtils;
                    RealWebSocket realWebSocket2 = this.IsEnabledMessage;
                    while (realWebSocket2._BOUNDARY == -1) {
                        WebSocketReader webSocketReader = realWebSocket2.WakelockPlusApi;
                        webSocketReader.IsEnabledMessageCompanion();
                        if (!webSocketReader.ToggleMessage) {
                            int i = webSocketReader.IsEnabledMessageCompanion;
                            if (i != 1 && i != 2) {
                                StringBuilder sb7 = new StringBuilder("Unknown opcode: ");
                                sb7.append(Integer.toHexString(i));
                                throw new ProtocolException(sb7.toString());
                            }
                            while (!webSocketReader.ColorUtils) {
                                long j = webSocketReader.ToggleMessageCompanion;
                                if (j > 0) {
                                    webSocketReader.IsEnabledMessage.ColorUtils(webSocketReader.Messages_gKt, j);
                                    if (!webSocketReader.ColorUtilsCompanion) {
                                        e eVar = webSocketReader.Messages_gKt;
                                        e.b bVar2 = webSocketReader.WakelockPlusApiCompanionExternalSyntheticLambda0;
                                        if (bVar2.FlutterError != null) {
                                            throw new IllegalStateException("already attached to a buffer");
                                        }
                                        bVar2.FlutterError = eVar;
                                        bVar2.ColorUtilsCompanion = true;
                                        webSocketReader.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils(webSocketReader.Messages_gKt.IsEnabledMessage - webSocketReader.ToggleMessageCompanion);
                                        WebSocketProtocol.ColorUtils(webSocketReader.WakelockPlusApiCompanionExternalSyntheticLambda0, webSocketReader.WakelockPlusApiCompanionExternalSyntheticLambda1);
                                        webSocketReader.WakelockPlusApiCompanionExternalSyntheticLambda0.close();
                                    }
                                }
                                if (!webSocketReader.WakelockPlusApi) {
                                    while (!webSocketReader.ColorUtils) {
                                        webSocketReader.IsEnabledMessageCompanion();
                                        if (!webSocketReader.ToggleMessage) {
                                            break;
                                        } else {
                                            webSocketReader.ColorUtils();
                                        }
                                    }
                                    if (webSocketReader.IsEnabledMessageCompanion != 0) {
                                        StringBuilder sb8 = new StringBuilder("Expected continuation opcode. Got: ");
                                        sb8.append(Integer.toHexString(webSocketReader.IsEnabledMessageCompanion));
                                        throw new ProtocolException(sb8.toString());
                                    }
                                } else if (i == 1) {
                                    webSocketReader.FlutterError.IsEnabledMessage(webSocketReader.Messages_gKt.WakelockPlusApiCodec());
                                } else {
                                    webSocketReader.FlutterError.FlutterError(new ByteString(webSocketReader.Messages_gKt.ToggleMessage()));
                                }
                            }
                            throw new IOException("closed");
                        }
                        webSocketReader.ColorUtils();
                    }
                } catch (Exception unused) {
                    this.IsEnabledMessage.FlutterError();
                }
            } catch (IOException unused2) {
                if (bVar != null) {
                    bVar.IsEnabledMessageCompanion(true, true, null);
                }
                this.IsEnabledMessage.FlutterError();
                c.ColorUtils(response);
            }
        }
    }

    public final class CancelRunnable implements Runnable {
        public CancelRunnable() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            RealWebSocket.this.Messages_gKt.IsEnabledMessageCompanion();
        }
    }

    public static final class Close {
        public final ByteString ColorUtils;
        public final long FlutterError;
        public final int IsEnabledMessage;
    }

    public static final class Message {
        public final ByteString ColorUtils;
        public final int IsEnabledMessage;
    }

    public final class PingRunnable implements Runnable {
        public PingRunnable() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            RealWebSocket realWebSocket = RealWebSocket.this;
            synchronized (realWebSocket) {
                if (realWebSocket._CREATION) {
                    return;
                }
                WebSocketWriter webSocketWriter = realWebSocket.ToggleMessage;
                int i = realWebSocket.ICustomTabsService ? realWebSocket.ICustomTabsCallback_Parcel : -1;
                realWebSocket.ICustomTabsCallback_Parcel++;
                realWebSocket.ICustomTabsService = true;
                if (i == -1) {
                    try {
                        webSocketWriter.IsEnabledMessage(9, ByteString.FlutterError);
                        return;
                    } catch (IOException unused) {
                        realWebSocket.FlutterError();
                        return;
                    }
                }
                StringBuilder sb = new StringBuilder("sent ping but didn't receive pong within ");
                sb.append(realWebSocket.FlutterError);
                sb.append("ms (after ");
                sb.append(i - 1);
                sb.append(" successful ping/pongs)");
                new SocketTimeoutException(sb.toString());
                realWebSocket.FlutterError();
            }
        }
    }

    public static abstract class Streams implements Closeable {
        public final g ColorUtilsCompanion;
        public final f FlutterError;
        public final boolean IsEnabledMessage = true;

        public Streams(boolean z, g gVar, f fVar) {
            this.ColorUtilsCompanion = gVar;
            this.FlutterError = fVar;
        }
    }

    private void ColorUtils() {
        if (!ColorUtilsCompanion && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        ScheduledExecutorService scheduledExecutorService = this.ArtificialStackFrames;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.execute(this.WakelockPlusApiCompanion);
        }
    }

    private boolean IsEnabledMessage() {
        Streams streams;
        String strIsEnabledMessageCompanion;
        synchronized (this) {
            if (this._CREATION) {
                return false;
            }
            WebSocketWriter webSocketWriter = this.ToggleMessage;
            ByteString byteStringPoll = this.WakelockPlusApiCompanionExternalSyntheticLambda1.poll();
            Object obj = null;
            if (byteStringPoll == null) {
                Object objPoll = this.WakelockPlusApiCompanionExternalSyntheticLambda0.poll();
                if (objPoll instanceof Close) {
                    if (this._BOUNDARY != -1) {
                        streams = this.WakelockPlusApiCompanioncodec2;
                        this.WakelockPlusApiCompanioncodec2 = null;
                        this.ArtificialStackFrames.shutdown();
                        obj = objPoll;
                    } else {
                        this.ICustomTabsCallback = this.ArtificialStackFrames.schedule(new CancelRunnable(), ((Close) objPoll).FlutterError, TimeUnit.MILLISECONDS);
                    }
                } else if (objPoll == null) {
                    return false;
                }
                streams = null;
                obj = objPoll;
            } else {
                streams = null;
            }
            try {
                if (byteStringPoll != null) {
                    webSocketWriter.IsEnabledMessage(10, byteStringPoll);
                } else if (obj instanceof Message) {
                    ByteString byteString = ((Message) obj).ColorUtils;
                    if (byteString != null) {
                        AiOkHttpHelper aiOkHttpHelperIsEnabledMessageCompanion = AiOkHttpHelper.IsEnabledMessageCompanion();
                        StringBuilder sb = new StringBuilder("write message size: ");
                        sb.append(byteString.FlutterError());
                        NetworkLogger.ColorUtils("AiOkHttpHelper", sb.toString(), aiOkHttpHelperIsEnabledMessageCompanion.ColorUtilsCompanion);
                    }
                    int i = ((Message) obj).IsEnabledMessage;
                    long jFlutterError = byteString.FlutterError();
                    if (webSocketWriter.ToggleMessageCompanion) {
                        throw new IllegalStateException("Another message writer is active. Did you call close()?");
                    }
                    webSocketWriter.ToggleMessageCompanion = true;
                    WebSocketWriter.FrameSink frameSink = webSocketWriter.ToggleMessage;
                    frameSink.ColorUtils = i;
                    frameSink.IsEnabledMessage = jFlutterError;
                    frameSink.FlutterError = true;
                    frameSink.IsEnabledMessageCompanion = false;
                    f fVarColorUtils = n.ColorUtils(frameSink);
                    com.tencent.cloud.ai.network.okio.q qVar = (com.tencent.cloud.ai.network.okio.q) fVarColorUtils;
                    if (qVar.FlutterError) {
                        throw new IllegalStateException("closed");
                    }
                    e eVar = qVar.ColorUtilsCompanion;
                    if (byteString == null) {
                        throw new IllegalArgumentException("byteString == null");
                    }
                    byteString.ColorUtils(eVar);
                    qVar.ToggleMessageCompanion();
                    ((com.tencent.cloud.ai.network.okio.q) fVarColorUtils).close();
                    synchronized (this) {
                        this.WakelockPlusApiCodec -= (long) byteString.FlutterError();
                    }
                } else {
                    if (!(obj instanceof Close)) {
                        throw new AssertionError();
                    }
                    Close close = (Close) obj;
                    int i2 = close.IsEnabledMessage;
                    ByteString byteString2 = close.ColorUtils;
                    ByteString byteString3 = ByteString.FlutterError;
                    if (i2 != 0 || byteString2 != null) {
                        if (i2 != 0 && (strIsEnabledMessageCompanion = WebSocketProtocol.IsEnabledMessageCompanion(i2)) != null) {
                            throw new IllegalArgumentException(strIsEnabledMessageCompanion);
                        }
                        e eVar2 = new e();
                        eVar2.ColorUtilsCompanion(i2);
                        if (byteString2 != null) {
                            if (byteString2 == null) {
                                throw new IllegalArgumentException("byteString == null");
                            }
                            byteString2.ColorUtils(eVar2);
                        }
                        byteString3 = new ByteString(eVar2.ToggleMessage());
                    }
                    try {
                        webSocketWriter.IsEnabledMessage(8, byteString3);
                    } finally {
                        webSocketWriter.IsEnabledMessage = true;
                    }
                }
                return true;
            } finally {
                c.ColorUtils(streams);
            }
        }
    }

    public final void FlutterError() {
        synchronized (this) {
            if (this._CREATION) {
                return;
            }
            this._CREATION = true;
            Streams streams = this.WakelockPlusApiCompanioncodec2;
            this.WakelockPlusApiCompanioncodec2 = null;
            ScheduledFuture<?> scheduledFuture = this.ICustomTabsCallback;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            ScheduledExecutorService scheduledExecutorService = this.ArtificialStackFrames;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdown();
            }
            c.ColorUtils(streams);
        }
    }

    public final void FlutterError(String str, Streams streams) {
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 = streams;
            this.ToggleMessage = new WebSocketWriter(streams.IsEnabledMessage, streams.FlutterError, this.IsEnabledMessage);
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, c.IsEnabledMessage(str, false));
            this.ArtificialStackFrames = scheduledThreadPoolExecutor;
            if (this.FlutterError != 0) {
                PingRunnable pingRunnable = new PingRunnable();
                long j = this.FlutterError;
                scheduledThreadPoolExecutor.scheduleAtFixedRate(pingRunnable, j, j, TimeUnit.MILLISECONDS);
            }
            if (!this.WakelockPlusApiCompanionExternalSyntheticLambda0.isEmpty()) {
                ColorUtils();
            }
        }
        this.WakelockPlusApi = new WebSocketReader(streams.IsEnabledMessage, streams.ColorUtilsCompanion, this);
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.ws.WebSocketReader.FrameCallback
    public final void IsEnabledMessage(ByteString byteString) {
        synchronized (this) {
            if (!this._CREATION && (!this.CoroutineDebuggingKt || !this.WakelockPlusApiCompanionExternalSyntheticLambda0.isEmpty())) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.add(byteString);
                ColorUtils();
                this.ICustomTabsCallbackStubProxy++;
            }
        }
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.ws.WebSocketReader.FrameCallback
    public final void IsEnabledMessage(String str) {
        AiOkHttpHelper aiOkHttpHelperIsEnabledMessageCompanion = AiOkHttpHelper.IsEnabledMessageCompanion();
        StringBuilder sb = new StringBuilder("real web socket receive message: ");
        sb.append(str.getBytes().length);
        NetworkLogger.ColorUtils("AiOkHttpHelper", sb.toString(), aiOkHttpHelperIsEnabledMessageCompanion.ColorUtilsCompanion);
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.ws.WebSocketReader.FrameCallback
    public final void IsEnabledMessageCompanion(int i, String str) {
        Streams streams;
        if (i == -1) {
            throw new IllegalArgumentException();
        }
        synchronized (this) {
            if (this._BOUNDARY != -1) {
                throw new IllegalStateException("already closed");
            }
            this._BOUNDARY = i;
            this.ICustomTabsCallbackDefault = str;
            streams = null;
            if (this.CoroutineDebuggingKt && this.WakelockPlusApiCompanionExternalSyntheticLambda0.isEmpty()) {
                Streams streams2 = this.WakelockPlusApiCompanioncodec2;
                this.WakelockPlusApiCompanioncodec2 = null;
                ScheduledFuture<?> scheduledFuture = this.ICustomTabsCallback;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.ArtificialStackFrames.shutdown();
                streams = streams2;
            }
        }
        c.ColorUtils(streams);
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.ws.WebSocketReader.FrameCallback
    public final void ColorUtilsCompanion() {
        synchronized (this) {
            this.ICustomTabsServiceDefault++;
            this.ICustomTabsService = false;
        }
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.ws.WebSocketReader.FrameCallback
    public final void FlutterError(ByteString byteString) {
        AiOkHttpHelper aiOkHttpHelperIsEnabledMessageCompanion = AiOkHttpHelper.IsEnabledMessageCompanion();
        StringBuilder sb = new StringBuilder("real web socket bytes receive message: ");
        sb.append(byteString.FlutterError());
        NetworkLogger.ColorUtils("AiOkHttpHelper", sb.toString(), aiOkHttpHelperIsEnabledMessageCompanion.ColorUtilsCompanion);
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(RealWebSocket realWebSocket) {
        do {
            try {
            } catch (IOException unused) {
                realWebSocket.FlutterError();
                return;
            }
        } while (realWebSocket.IsEnabledMessage());
    }
}
