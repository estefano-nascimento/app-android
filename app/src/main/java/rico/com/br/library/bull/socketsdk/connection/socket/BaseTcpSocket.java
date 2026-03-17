package rico.com.br.library.bull.socketsdk.connection.socket;

import com.dynatrace.android.agent.Global;
import com.tencent.could.component.common.ai.clipphoto.ClipPhotoHolder;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.FlowablesKt;
import io.reactivex.rxkotlin.SubscribersKt;
import io.reactivex.schedulers.Schedulers;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket;
import rico.com.br.library.bull.socketsdk.connection.socket.WatchDog;
import rico.com.br.library.bull.socketsdk.connection.socket.config.SocketConfig;
import rico.com.br.library.bull.socketsdk.data.mapper.WatchDogMapper;
import rico.com.br.library.bull.socketsdk.data.model.EventResult;
import rico.com.br.library.bull.socketsdk.data.model.SocketRequest;
import rico.com.br.library.bull.socketsdk.data.model.TypeChannel;
import rico.com.br.library.bull.socketsdk.extentions.ProtoBufExtentionKt;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;
import rico.com.br.library.bull.socketsdk.utils.SocketLogKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 12\u00020\u0001:\u00011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000b\u001a\u00020\n2\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u000f\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\r\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010\u0017\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010$\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010,R\u0016\u0010 \u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/BaseTcpSocket;", "Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket;", "Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;", "p0", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;", "p1", "<init>", "(Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;)V", "Lkotlin/Function1;", "Lrico/com/br/library/bull/socketsdk/data/model/EventResult;", "", "FlutterError", "(Lkotlin/jvm/functions/Function1;)V", "IsEnabledMessageCompanion", "()V", "ColorUtilsCompanion", "Lokio/ByteString;", "(Lokio/ByteString;)V", "", "IsEnabledMessage", "()Ljava/lang/String;", "WakelockPlusApiCodec", "Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;", "ToggleMessageCompanion", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;", "Ljava/net/Socket;", "ArtificialStackFrames", "Ljava/net/Socket;", "", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Z", "Ljava/io/DataOutputStream;", "Messages_gKt", "Ljava/io/DataOutputStream;", "ColorUtils", "Ljava/io/DataInputStream;", "WakelockPlusApi", "Ljava/io/DataInputStream;", "WakelockPlusApiCompanion", "", "WakelockPlusApiCompanionExternalSyntheticLambda0", "[B", "WakelockPlusApiCompanioncodec2", "Lio/reactivex/disposables/Disposable;", "Lio/reactivex/disposables/Disposable;", "ToggleMessage", "Lrico/com/br/library/bull/socketsdk/connection/socket/WatchDog;", "_CREATION", "Lrico/com/br/library/bull/socketsdk/connection/socket/WatchDog;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BaseTcpSocket extends BaseSocket {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private Socket ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private DataOutputStream ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final SocketConfig IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private DataInputStream WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final TypeChannel FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private Disposable ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private byte[] ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private byte[] WakelockPlusApi;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private WatchDog Messages_gKt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTcpSocket(TypeChannel typeChannel, SocketConfig socketConfig) {
        super(socketConfig);
        Intrinsics.checkNotNullParameter(typeChannel, "");
        Intrinsics.checkNotNullParameter(socketConfig, "");
        this.FlutterError = typeChannel;
        this.IsEnabledMessage = socketConfig;
        this.ToggleMessageCompanion = new byte[4];
        this.WakelockPlusApi = new byte[2];
        this.Messages_gKt = new WatchDog(this, socketConfig);
    }

    @Override // rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket
    public final void FlutterError(Function1<? super EventResult, Unit> p0) throws IOException {
        ColorUtilsCompanion();
        Socket socket = this.ColorUtilsCompanion;
        if (socket == null || (socket != null && socket.isClosed())) {
            FlutterError(BaseSocket.SocketEvent.ColorUtils, new EventResult(true, "", BaseSocket.SocketState.IsEnabledMessage, null, null, 24, null));
            Disposable disposable = this.ToggleMessage;
            if (disposable != null) {
                disposable.dispose();
            }
            Completable completableFromCallable = Completable.fromCallable(new Callable() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseTcpSocket$$ExternalSyntheticLambda0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return BaseTcpSocket.IsEnabledMessage(this.ColorUtilsCompanion);
                }
            });
            Intrinsics.checkNotNullExpressionValue(completableFromCallable, "");
            Completable completableSubscribeOn = completableFromCallable.takeUntil(FlutterError().ignoreElements()).subscribeOn(Schedulers.ColorUtilsCompanion());
            Intrinsics.checkNotNullExpressionValue(completableSubscribeOn, "");
            this.ToggleMessage = SubscribersKt.subscribeBy(completableSubscribeOn, (Function1<? super Throwable, Unit>) new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseTcpSocket$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BaseTcpSocket.ColorUtils(this.ColorUtilsCompanion, (Throwable) obj);
                }
            }, (Function0<Unit>) new Function0() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseTcpSocket$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket
    public final void IsEnabledMessageCompanion() throws IOException {
        this.IsEnabledMessageCompanion = false;
        ColorUtilsCompanion();
        this.ToggleMessage.set(BaseSocket.SocketState.FlutterError);
        ColorUtilsCompanion(BaseSocket.SocketEvent.FlutterError, "");
        super.IsEnabledMessageCompanion();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006a A[PHI: r0
      0x006a: PHI (r0v5 java.net.Socket) = (r0v4 java.net.Socket), (r0v8 java.net.Socket) binds: [B:23:0x0067, B:13:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion() throws java.io.IOException {
        /*
            r6 = this;
            java.lang.String r0 = "Closing socket: "
            r1 = 0
            r2 = 2
            rico.com.br.library.bull.socketsdk.connection.socket.WatchDog r3 = r6.Messages_gKt     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            io.reactivex.disposables.CompositeDisposable r3 = r3.FlutterError     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            r3.ColorUtilsCompanion()     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            java.io.DataOutputStream r3 = r6.ColorUtils     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            if (r3 == 0) goto L12
            r3.flush()     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
        L12:
            java.io.DataOutputStream r3 = r6.ColorUtils     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            if (r3 == 0) goto L19
            r3.close()     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
        L19:
            java.io.DataInputStream r3 = r6.WakelockPlusApiCompanion     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            if (r3 == 0) goto L20
            r3.close()     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
        L20:
            java.lang.String r3 = r6.IsEnabledMessage()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r0)
            r4.append(r3)
            java.lang.String r0 = r4.toString()
            rico.com.br.library.bull.socketsdk.connection.socket.config.SocketConfig r3 = r6.IsEnabledMessage
            int r3 = r3.Messages_gKt
            rico.com.br.library.bull.socketsdk.utils.SocketLogKt.IsEnabledMessage(r0, r1, r3, r2)
            java.net.Socket r0 = r6.ColorUtilsCompanion
            if (r0 == 0) goto L6d
            goto L6a
        L3c:
            r3 = move-exception
            goto L75
        L3e:
            r3 = move-exception
            java.lang.String r3 = r3.getMessage()     // Catch: java.lang.Throwable -> L3c
            if (r3 != 0) goto L47
            java.lang.String r3 = ""
        L47:
            rico.com.br.library.bull.socketsdk.connection.socket.config.SocketConfig r4 = r6.IsEnabledMessage     // Catch: java.lang.Throwable -> L3c
            int r4 = r4.Messages_gKt     // Catch: java.lang.Throwable -> L3c
            rico.com.br.library.bull.socketsdk.utils.SocketLogKt.FlutterError(r3, r2, r4)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r3 = r6.IsEnabledMessage()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r0)
            r4.append(r3)
            java.lang.String r0 = r4.toString()
            rico.com.br.library.bull.socketsdk.connection.socket.config.SocketConfig r3 = r6.IsEnabledMessage
            int r3 = r3.Messages_gKt
            rico.com.br.library.bull.socketsdk.utils.SocketLogKt.IsEnabledMessage(r0, r1, r3, r2)
            java.net.Socket r0 = r6.ColorUtilsCompanion
            if (r0 != 0) goto L6a
            goto L6d
        L6a:
            r0.close()
        L6d:
            r0 = 0
            r6.WakelockPlusApiCompanion = r0
            r6.ColorUtils = r0
            r6.ColorUtilsCompanion = r0
            return
        L75:
            java.lang.String r4 = r6.IsEnabledMessage()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r0)
            r5.append(r4)
            java.lang.String r0 = r5.toString()
            rico.com.br.library.bull.socketsdk.connection.socket.config.SocketConfig r4 = r6.IsEnabledMessage
            int r4 = r4.Messages_gKt
            rico.com.br.library.bull.socketsdk.utils.SocketLogKt.IsEnabledMessage(r0, r1, r4, r2)
            java.net.Socket r0 = r6.ColorUtilsCompanion
            if (r0 == 0) goto L93
            r0.close()
        L93:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: rico.com.br.library.bull.socketsdk.connection.socket.BaseTcpSocket.ColorUtilsCompanion():void");
    }

    @Override // rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket
    public final void ColorUtilsCompanion(ByteString p0) throws Exception {
        Unit unit;
        if (p0 != null) {
            try {
                DataOutputStream dataOutputStream = this.ColorUtils;
                if (dataOutputStream != null) {
                    dataOutputStream.write(p0.WakelockPlusApiCompanion());
                }
                DataOutputStream dataOutputStream2 = this.ColorUtils;
                if (dataOutputStream2 != null) {
                    dataOutputStream2.flush();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit != null) {
                    return;
                }
            } catch (SocketException e) {
                String message = e.getMessage();
                StackTraceElement[] stackTrace = e.getStackTrace();
                StringBuilder sb = new StringBuilder("SEND DATA --- MESSAGE: ");
                sb.append(message);
                sb.append(" --- STACK:");
                sb.append(stackTrace);
                SocketLogKt.FlutterError(sb.toString(), 2, this.IsEnabledMessage.Messages_gKt);
                String message2 = e.getMessage();
                if (message2 == null) {
                    message2 = "";
                }
                IsEnabledMessage(message2);
                throw e;
            } catch (Exception e2) {
                String message3 = e2.getMessage();
                StackTraceElement[] stackTrace2 = e2.getStackTrace();
                StringBuilder sb2 = new StringBuilder("SEND DATA --- MESSAGE: ");
                sb2.append(message3);
                sb2.append(" --- STACK:");
                sb2.append(stackTrace2);
                SocketLogKt.FlutterError(sb2.toString(), 2, this.IsEnabledMessage.Messages_gKt);
                IsEnabledMessageCompanion();
                throw e2;
            }
        }
        throw new UnsupportedOperationException("data param should not be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object IsEnabledMessage(BaseTcpSocket baseTcpSocket) {
        Intrinsics.checkNotNullParameter(baseTcpSocket, "");
        try {
            InetSocketAddress inetSocketAddress = new InetSocketAddress(baseTcpSocket.IsEnabledMessage.IsEnabledMessage.getURL$socketsdk_release(), baseTcpSocket.IsEnabledMessage.IsEnabledMessage.getPort());
            Socket socket = baseTcpSocket.ColorUtilsCompanion;
            Integer numValueOf = socket != null ? Integer.valueOf(socket.hashCode()) : null;
            StringBuilder sb = new StringBuilder("[NEW_SOCKET:");
            sb.append(numValueOf);
            sb.append("]: check if need to create neew socket");
            SocketLogKt.IsEnabledMessage(sb.toString(), 0, baseTcpSocket.IsEnabledMessage.Messages_gKt, 2);
            Socket socket2 = baseTcpSocket.ColorUtilsCompanion;
            if (socket2 == null || (socket2 != null && socket2.isClosed())) {
                Socket socket3 = baseTcpSocket.ColorUtilsCompanion;
                Integer numValueOf2 = socket3 != null ? Integer.valueOf(socket3.hashCode()) : null;
                Socket socket4 = baseTcpSocket.ColorUtilsCompanion;
                Boolean boolValueOf = socket4 != null ? Boolean.valueOf(socket4.isClosed()) : null;
                StringBuilder sb2 = new StringBuilder("[NEW_SOCKET:");
                sb2.append(numValueOf2);
                sb2.append("]: need to create new socket | socket: ");
                sb2.append(socket4);
                sb2.append(" - socket?.isClosed ");
                sb2.append(boolValueOf);
                SocketLogKt.IsEnabledMessage(sb2.toString(), 0, baseTcpSocket.IsEnabledMessage.Messages_gKt, 2);
                baseTcpSocket.ColorUtilsCompanion = new Socket();
            } else {
                Socket socket5 = baseTcpSocket.ColorUtilsCompanion;
                Integer numValueOf3 = socket5 != null ? Integer.valueOf(socket5.hashCode()) : null;
                StringBuilder sb3 = new StringBuilder("[NEW_SOCKET:");
                sb3.append(numValueOf3);
                sb3.append("]: dont need to create neew socket");
                SocketLogKt.IsEnabledMessage(sb3.toString(), 0, baseTcpSocket.IsEnabledMessage.Messages_gKt, 2);
            }
            baseTcpSocket.IsEnabledMessageCompanion = true;
            Socket socket6 = baseTcpSocket.ColorUtilsCompanion;
            Integer numValueOf4 = socket6 != null ? Integer.valueOf(socket6.hashCode()) : null;
            BaseSocket.SocketState socketState = baseTcpSocket.ToggleMessage.get();
            StringBuilder sb4 = new StringBuilder("[NEW_SOCKET:");
            sb4.append(numValueOf4);
            sb4.append("]: socketState: ");
            sb4.append(socketState);
            SocketLogKt.IsEnabledMessage(sb4.toString(), 0, baseTcpSocket.IsEnabledMessage.Messages_gKt, 2);
            SocketLogKt.ColorUtilsCompanion(BaseSocket.SocketState.IsEnabledMessage, baseTcpSocket.IsEnabledMessage(), "start connection");
            baseTcpSocket.ToggleMessage.set(BaseSocket.SocketState.IsEnabledMessage);
            Socket socket7 = baseTcpSocket.ColorUtilsCompanion;
            if (socket7 != null) {
                socket7.connect(inetSocketAddress, ClipPhotoHolder.REQUEST_CODE_CLIP_PHOTO);
            }
            Socket socket8 = baseTcpSocket.ColorUtilsCompanion;
            baseTcpSocket.ColorUtils = new DataOutputStream(socket8 != null ? socket8.getOutputStream() : null);
            Socket socket9 = baseTcpSocket.ColorUtilsCompanion;
            baseTcpSocket.WakelockPlusApiCompanion = new DataInputStream(socket9 != null ? socket9.getInputStream() : null);
            DataOutputStream dataOutputStream = baseTcpSocket.ColorUtils;
            if (dataOutputStream != null) {
                dataOutputStream.write(baseTcpSocket.FlutterError.getCode());
            }
            DataOutputStream dataOutputStream2 = baseTcpSocket.ColorUtils;
            if (dataOutputStream2 != null) {
                dataOutputStream2.flush();
            }
            while (baseTcpSocket.IsEnabledMessageCompanion) {
                DataInputStream dataInputStream = baseTcpSocket.WakelockPlusApiCompanion;
                int iAvailable = dataInputStream != null ? dataInputStream.available() : 0;
                if (iAvailable > 0) {
                    baseTcpSocket.Messages_gKt.IsEnabledMessage.onNext(Long.valueOf(System.currentTimeMillis()));
                    if (iAvailable > 1) {
                        DataInputStream dataInputStream2 = baseTcpSocket.WakelockPlusApiCompanion;
                        int iAvailable2 = dataInputStream2 != null ? dataInputStream2.available() : 0;
                        while (iAvailable2 > 0) {
                            DataInputStream dataInputStream3 = baseTcpSocket.WakelockPlusApiCompanion;
                            if (dataInputStream3 != null) {
                                dataInputStream3.readFully(baseTcpSocket.ToggleMessageCompanion);
                            }
                            DataInputStream dataInputStream4 = baseTcpSocket.WakelockPlusApiCompanion;
                            if (dataInputStream4 != null) {
                                dataInputStream4.readFully(baseTcpSocket.WakelockPlusApi);
                            }
                            int iIsEnabledMessage = ProtoBufExtentionKt.IsEnabledMessage(baseTcpSocket.ToggleMessageCompanion);
                            MessageType.Companion companion = MessageType.INSTANCE;
                            MessageType messageTypeIsEnabledMessageCompanion = MessageType.Companion.IsEnabledMessageCompanion(ProtoBufExtentionKt.IsEnabledMessageCompanion(baseTcpSocket.WakelockPlusApi));
                            if (messageTypeIsEnabledMessageCompanion != MessageType.ITrustedWebActivityServiceStubProxy && messageTypeIsEnabledMessageCompanion != MessageType.MediaBrowserCompatMediaItem && iIsEnabledMessage > 0 && iIsEnabledMessage < 1048577) {
                                byte[] bArr = new byte[iIsEnabledMessage];
                                DataInputStream dataInputStream5 = baseTcpSocket.WakelockPlusApiCompanion;
                                if (dataInputStream5 != null) {
                                    dataInputStream5.readFully(bArr);
                                }
                                baseTcpSocket.ColorUtils(messageTypeIsEnabledMessageCompanion, bArr);
                            } else {
                                SocketLogKt.FlutterError("**Unknown message**", 2, baseTcpSocket.IsEnabledMessage.Messages_gKt);
                            }
                            iAvailable2 = (iAvailable2 - 6) - iIsEnabledMessage;
                        }
                    } else {
                        DataInputStream dataInputStream6 = baseTcpSocket.WakelockPlusApiCompanion;
                        if ((dataInputStream6 != null ? dataInputStream6.readByte() : (byte) -1) == ((byte) baseTcpSocket.FlutterError.getCode()) && baseTcpSocket.ToggleMessage.get() != BaseSocket.SocketState.IsEnabledMessageCompanion) {
                            baseTcpSocket.ToggleMessage.set(BaseSocket.SocketState.IsEnabledMessageCompanion);
                            baseTcpSocket.FlutterError(BaseSocket.SocketEvent.IsEnabledMessageCompanion, new EventResult(true, "", BaseSocket.SocketState.IsEnabledMessageCompanion, null, null, 24, null));
                            final WatchDog watchDog = baseTcpSocket.Messages_gKt;
                            watchDog.FlutterError.ColorUtilsCompanion();
                            final SocketRequest socketRequest = new SocketRequest(MessageType.MediaBrowserCompatSearchResultReceiver, WatchDogMapper.INSTANCE.request(watchDog.IsEnabledMessageCompanion.IsEnabledMessage.isTCP$socketsdk_release()));
                            Flowable<Long> flowableInterval = Flowable.interval(2L, TimeUnit.SECONDS);
                            Intrinsics.checkNotNullExpressionValue(flowableInterval, "");
                            Flowable<Long> flowableOnBackpressureLatest = watchDog.IsEnabledMessage.onBackpressureLatest();
                            Intrinsics.checkNotNullExpressionValue(flowableOnBackpressureLatest, "");
                            Flowable flowableWithLatestFrom = FlowablesKt.withLatestFrom(flowableInterval, flowableOnBackpressureLatest);
                            final Function1 function1 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.WatchDog$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return WatchDog.IsEnabledMessage((Pair) obj);
                                }
                            };
                            Flowable map = flowableWithLatestFrom.map(new Function() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.WatchDog$$ExternalSyntheticLambda4
                                @Override // io.reactivex.functions.Function
                                public final Object apply(Object obj) {
                                    return WatchDog.FlutterError(function1, obj);
                                }
                            });
                            final Function1 function12 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.WatchDog$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return WatchDog.ColorUtilsCompanion(watchDog, socketRequest, (Long) obj);
                                }
                            };
                            Flowable flowableTimeout = map.flatMapMaybe(new Function() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.WatchDog$$ExternalSyntheticLambda6
                                @Override // io.reactivex.functions.Function
                                public final Object apply(Object obj) {
                                    return WatchDog.IsEnabledMessage(function12, obj);
                                }
                            }).timeout(watchDog.IsEnabledMessageCompanion.ColorUtils, TimeUnit.MILLISECONDS, Schedulers.ColorUtilsCompanion());
                            final Function1 function13 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.WatchDog$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return WatchDog.ColorUtilsCompanion((Throwable) obj);
                                }
                            };
                            Flowable flowableTakeUntil = flowableTimeout.onErrorReturn(new Function() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.WatchDog$$ExternalSyntheticLambda8
                                @Override // io.reactivex.functions.Function
                                public final Object apply(Object obj) {
                                    return WatchDog.IsEnabledMessageCompanion(function13, obj);
                                }
                            }).takeUntil(watchDog.ColorUtils.FlutterError().toFlowable(BackpressureStrategy.LATEST));
                            Intrinsics.checkNotNullExpressionValue(flowableTakeUntil, "");
                            DisposableKt.addTo(SubscribersKt.subscribeBy$default(flowableTakeUntil, new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.WatchDog$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return WatchDog.FlutterError(watchDog, (Throwable) obj);
                                }
                            }, (Function0) null, new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.WatchDog$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return WatchDog.ColorUtils(watchDog, (WatchDog.WatchDogState) obj);
                                }
                            }, 2, (Object) null), watchDog.FlutterError);
                            watchDog.IsEnabledMessage.onNext(Long.valueOf(System.currentTimeMillis()));
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            th.printStackTrace();
            String message = th.getMessage();
            StringBuilder sb5 = new StringBuilder("[CONNECT AND LISTEN] --- MESSAGE: ");
            sb5.append(message);
            sb5.append(" --- STACK:");
            sb5.append(th);
            SocketLogKt.FlutterError(sb5.toString(), 2, baseTcpSocket.IsEnabledMessage.Messages_gKt);
            if (baseTcpSocket.IsEnabledMessageCompanion) {
                String message2 = th.getMessage();
                baseTcpSocket.IsEnabledMessage(message2 != null ? message2 : "");
            }
            return Unit.INSTANCE;
        }
    }

    @Override // rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket
    public final String IsEnabledMessage() {
        InetAddress inetAddress;
        InetAddress inetAddress2;
        Socket socket = this.ColorUtilsCompanion;
        String hostName = (socket == null || (inetAddress2 = socket.getInetAddress()) == null) ? null : inetAddress2.getHostName();
        Socket socket2 = this.ColorUtilsCompanion;
        String hostAddress = (socket2 == null || (inetAddress = socket2.getInetAddress()) == null) ? null : inetAddress.getHostAddress();
        Socket socket3 = this.ColorUtilsCompanion;
        Integer numValueOf = socket3 != null ? Integer.valueOf(socket3.getPort()) : null;
        Socket socket4 = this.ColorUtilsCompanion;
        Integer numValueOf2 = socket4 != null ? Integer.valueOf(socket4.hashCode()) : null;
        StringBuilder sb = new StringBuilder();
        sb.append(hostName);
        sb.append("/");
        sb.append(hostAddress);
        sb.append(Global.COLON);
        sb.append(numValueOf);
        sb.append(" --- HASH:");
        sb.append(numValueOf2);
        return sb.toString();
    }

    public static /* synthetic */ Unit ColorUtils(BaseTcpSocket baseTcpSocket, Throwable th) {
        Intrinsics.checkNotNullParameter(baseTcpSocket, "");
        Intrinsics.checkNotNullParameter(th, "");
        baseTcpSocket.IsEnabledMessageCompanion();
        return Unit.INSTANCE;
    }
}
