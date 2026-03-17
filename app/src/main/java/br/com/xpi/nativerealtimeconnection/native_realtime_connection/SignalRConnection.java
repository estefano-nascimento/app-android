package br.com.xpi.nativerealtimeconnection.native_realtime_connection;

import androidx.view.DefaultLifecycleObserver;
import androidx.view.LifecycleOwner;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.models.ConnectionSettings;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.models.ConnectionStatus;
import com.microsoft.signalr.HubConnection;
import com.microsoft.signalr.HubConnectionState;
import com.microsoft.signalr.OnClosedCallback;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\tH$¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH$¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH$¢\u0006\u0004\b\u0012\u0010\u000eJ\u000f\u0010\u000b\u001a\u00020\nH$¢\u0006\u0004\b\u000b\u0010\u000eJ\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0014H$¢\u0006\u0004\b\u000b\u0010\u0016J\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0017H$¢\u0006\u0004\b\u0007\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH$¢\u0006\u0004\b\u001c\u0010\u000eJ\u000f\u0010\u001d\u001a\u00020\nH$¢\u0006\u0004\b\u001d\u0010\u000eJ\u000f\u0010\u001e\u001a\u00020\nH$¢\u0006\u0004\b\u001e\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0014H$¢\u0006\u0004\b\u0010\u0010\u0016J\u000f\u0010\u001f\u001a\u00020\nH$¢\u0006\u0004\b\u001f\u0010\u000eJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0019H\u0016¢\u0006\u0004\b \u0010\u001bJ\u0013\u0010\u0012\u001a\u00020\nH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010!J\u0013\u0010\u000b\u001a\u00020\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010!R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00170\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010#R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010$R\u0014\u0010\u0012\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010&R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010'R\u0014\u0010\u0010\u001a\u00020(8\u0004X\u0084\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00170*8\u0006¢\u0006\u0006\n\u0004\b\u001d\u0010+R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010.R\u0014\u0010\u001e\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010/R\u0014\u0010\u001f\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00101R\u0018\u0010\u001c\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u00103R\u0014\u00106\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\u0006\n\u0004\b4\u00105\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/SignalRConnection;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "ColorUtilsCompanion", "()Z", "Lcom/microsoft/signalr/HubConnection;", "", "ColorUtils", "(Lcom/microsoft/signalr/HubConnection;)V", "IsEnabledMessage", "()V", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/models/ConnectionSettings;", "IsEnabledMessageCompanion", "()Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/models/ConnectionSettings;", "FlutterError", "", "", "p1", "(Ljava/lang/Throwable;I)V", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/models/ConnectionStatus;", "(Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/models/ConnectionStatus;)V", "Landroidx/lifecycle/LifecycleOwner;", "onDestroy", "(Landroidx/lifecycle/LifecycleOwner;)V", "ToggleMessage", "WakelockPlusApiCompanion", "Messages_gKt", "ToggleMessageCompanion", "onResume", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/microsoft/signalr/HubConnection;", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/sync/Mutex;", "Z", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "WakelockPlusApi", "", "Ljava/util/List;", "I", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "WakelockPlusApiCodec", "Ljava/lang/String;", "WakelockPlusApiCompanioncodec2"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class SignalRConnection implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableStateFlow<ConnectionStatus> IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final CoroutineScope IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public HubConnection ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private volatile boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Mutex FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final List<Integer> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final AtomicInteger ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private Job ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final int Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final String WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final StateFlow<ConnectionStatus> WakelockPlusApi;

    protected abstract void ColorUtils();

    protected abstract void ColorUtils(HubConnection p0);

    protected abstract void ColorUtils(Throwable p0, int p1);

    protected abstract void ColorUtilsCompanion(ConnectionStatus p0);

    protected abstract void FlutterError();

    protected abstract ConnectionSettings IsEnabledMessageCompanion();

    protected abstract void IsEnabledMessageCompanion(Throwable p0, int p1);

    protected abstract void Messages_gKt();

    protected abstract void ToggleMessage();

    protected abstract void ToggleMessageCompanion();

    protected abstract void WakelockPlusApiCompanion();

    public SignalRConnection(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.WakelockPlusApiCompanioncodec2 = str;
        MutableStateFlow<ConnectionStatus> mutableStateFlowIsEnabledMessage = StateFlowKt.IsEnabledMessage(ConnectionStatus.DISCONNECTED);
        this.IsEnabledMessage = mutableStateFlowIsEnabledMessage;
        this.WakelockPlusApi = FlowKt.IsEnabledMessage((MutableStateFlow) mutableStateFlowIsEnabledMessage);
        this.ToggleMessageCompanion = new AtomicInteger(0);
        this.FlutterError = MutexKt.IsEnabledMessageCompanion();
        this.IsEnabledMessageCompanion = CoroutineScopeKt.IsEnabledMessage(Dispatchers.IsEnabledMessageCompanion());
        this.WakelockPlusApiCompanion = CollectionsKt.listOf((Object[]) new Integer[]{1, 1, 2, 3, 5, 8, 13, 21, 34, 55});
        this.Messages_gKt = 55;
    }

    public static final /* synthetic */ void ColorUtils(SignalRConnection signalRConnection) {
        Job job = signalRConnection.ToggleMessage;
        if (job != null) {
            job.cancel((CancellationException) null);
        }
        signalRConnection.ToggleMessage = null;
        signalRConnection.ToggleMessageCompanion.set(0);
    }

    public static final /* synthetic */ void FlutterError(SignalRConnection signalRConnection, ConnectionStatus connectionStatus) {
        if (signalRConnection.IsEnabledMessage.ColorUtilsCompanion() != connectionStatus) {
            signalRConnection.IsEnabledMessage.ColorUtilsCompanion(connectionStatus);
            signalRConnection.ColorUtilsCompanion(connectionStatus);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0064 -> B:17:0x0041). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x006e -> B:17:0x0041). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object IsEnabledMessageCompanion(br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection$startConnectionWithRetry$1
            if (r0 == 0) goto L14
            r0 = r6
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection$startConnectionWithRetry$1 r0 = (br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection$startConnectionWithRetry$1) r0
            int r1 = r0.IsEnabledMessageCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.IsEnabledMessageCompanion
            int r6 = r6 + r2
            r0.IsEnabledMessageCompanion = r6
            goto L19
        L14:
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection$startConnectionWithRetry$1 r0 = new br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection$startConnectionWithRetry$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.ColorUtils
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessageCompanion
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r5 = r0.FlutterError
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection r5 = (br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection) r5
            goto L3e
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            java.lang.Object r5 = r0.FlutterError
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection r5 = (br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L53
        L3e:
            kotlin.ResultKt.throwOnFailure(r6)
        L41:
            boolean r6 = r5.ColorUtilsCompanion
            if (r6 == 0) goto L71
            r5.ColorUtils()
            r0.FlutterError = r5
            r0.IsEnabledMessageCompanion = r4
            java.lang.Object r6 = r5.ColorUtils(r0)
            if (r6 != r1) goto L53
            return r1
        L53:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L62
            java.util.concurrent.atomic.AtomicInteger r5 = r5.ToggleMessageCompanion
            r6 = 0
            r5.set(r6)
            goto L71
        L62:
            boolean r6 = r5.ColorUtilsCompanion
            if (r6 == 0) goto L41
            r0.FlutterError = r5
            r0.IsEnabledMessageCompanion = r3
            java.lang.Object r6 = r5.FlutterError(r0)
            if (r6 != r1) goto L41
            return r1
        L71:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection.IsEnabledMessageCompanion(br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void IsEnabledMessage() {
        this.ColorUtilsCompanion = true;
        HubConnection hubConnection = this.ColorUtils;
        if ((hubConnection != null ? hubConnection.getConnectionState() : null) == HubConnectionState.CONNECTED) {
            ConnectionStatus connectionStatus = ConnectionStatus.CONNECTED;
            if (this.IsEnabledMessage.ColorUtilsCompanion() != connectionStatus) {
                this.IsEnabledMessage.ColorUtilsCompanion(connectionStatus);
                ColorUtilsCompanion(connectionStatus);
            }
            FlutterError();
            return;
        }
        Job job = this.ToggleMessage;
        if (job != null) {
            job.cancel((CancellationException) null);
        }
        this.ToggleMessage = null;
        this.ToggleMessageCompanion.set(0);
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.IsEnabledMessageCompanion, null, null, new SignalRConnection$connectHub$1(this, null), 3, null);
    }

    public final boolean ColorUtilsCompanion() {
        ConnectionSettings connectionSettingsIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        return connectionSettingsIsEnabledMessageCompanion != null && connectionSettingsIsEnabledMessageCompanion.getUrl().length() > 0 && connectionSettingsIsEnabledMessageCompanion.getToken().length() > 0;
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public void onResume(LifecycleOwner p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.ColorUtilsCompanion) {
            HubConnection hubConnection = this.ColorUtils;
            if ((hubConnection != null ? hubConnection.getConnectionState() : null) == HubConnectionState.DISCONNECTED && ColorUtilsCompanion()) {
                ToggleMessageCompanion();
                IsEnabledMessage();
            }
        }
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public void onDestroy(LifecycleOwner p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p0, "");
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.IsEnabledMessageCompanion, null, null, new SignalRConnection$forceDisconnectHub$1(this, null), 3, null);
        CoroutineScopeKt.IsEnabledMessage(this.IsEnabledMessageCompanion, (CancellationException) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtils(kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection$tryConnect$1
            if (r0 == 0) goto L14
            r0 = r8
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection$tryConnect$1 r0 = (br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection$tryConnect$1) r0
            int r1 = r0.ColorUtils
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.ColorUtils
            int r8 = r8 + r2
            r0.ColorUtils = r8
            goto L19
        L14:
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection$tryConnect$1 r0 = new br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection$tryConnect$1
            r0.<init>(r7, r8)
        L19:
            java.lang.Object r8 = r0.FlutterError
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtils
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 != r4) goto L2b
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> La9
            goto La3
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L33:
            kotlin.ResultKt.throwOnFailure(r8)
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.models.ConnectionSettings r8 = r7.IsEnabledMessageCompanion()
            if (r8 != 0) goto L41
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r8
        L41:
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.models.ConnectionStatus r2 = br.com.xpi.nativerealtimeconnection.native_realtime_connection.models.ConnectionStatus.CONNECTING     // Catch: java.lang.Exception -> La9
            kotlinx.coroutines.flow.MutableStateFlow<br.com.xpi.nativerealtimeconnection.native_realtime_connection.models.ConnectionStatus> r5 = r7.IsEnabledMessage     // Catch: java.lang.Exception -> La9
            java.lang.Object r5 = r5.ColorUtilsCompanion()     // Catch: java.lang.Exception -> La9
            if (r5 == r2) goto L53
            kotlinx.coroutines.flow.MutableStateFlow<br.com.xpi.nativerealtimeconnection.native_realtime_connection.models.ConnectionStatus> r5 = r7.IsEnabledMessage     // Catch: java.lang.Exception -> La9
            r5.ColorUtilsCompanion(r2)     // Catch: java.lang.Exception -> La9
            r7.ColorUtilsCompanion(r2)     // Catch: java.lang.Exception -> La9
        L53:
            kotlinx.coroutines.CompletableDeferred r2 = kotlinx.coroutines.CompletableDeferredKt.IsEnabledMessageCompanion()     // Catch: java.lang.Exception -> La9
            java.lang.String r5 = r8.getUrl()     // Catch: java.lang.Exception -> La9
            com.microsoft.signalr.HttpHubConnectionBuilder r5 = com.microsoft.signalr.HubConnectionBuilder.create(r5)     // Catch: java.lang.Exception -> La9
            java.lang.String r6 = r8.getToken()     // Catch: java.lang.Exception -> La9
            io.reactivex.Single r6 = io.reactivex.Single.just(r6)     // Catch: java.lang.Exception -> La9
            com.microsoft.signalr.HttpHubConnectionBuilder r5 = r5.withAccessTokenProvider(r6)     // Catch: java.lang.Exception -> La9
            java.util.Map r6 = r8.getHeaders()     // Catch: java.lang.Exception -> La9
            boolean r6 = r6.isEmpty()     // Catch: java.lang.Exception -> La9
            r6 = r6 ^ r4
            if (r6 == 0) goto L7d
            java.util.Map r8 = r8.getHeaders()     // Catch: java.lang.Exception -> La9
            r5.withHeaders(r8)     // Catch: java.lang.Exception -> La9
        L7d:
            com.microsoft.signalr.HubConnection r8 = r5.build()     // Catch: java.lang.Exception -> La9
            java.lang.String r5 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r5)     // Catch: java.lang.Exception -> La9
            r7.ColorUtils(r8)     // Catch: java.lang.Exception -> La9
            io.reactivex.Completable r5 = r8.start()     // Catch: java.lang.Exception -> La9
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection$$ExternalSyntheticLambda0 r6 = new br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection$$ExternalSyntheticLambda0     // Catch: java.lang.Exception -> La9
            r6.<init>()     // Catch: java.lang.Exception -> La9
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection$$ExternalSyntheticLambda1 r8 = new br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection$$ExternalSyntheticLambda1     // Catch: java.lang.Exception -> La9
            r8.<init>()     // Catch: java.lang.Exception -> La9
            r5.subscribe(r6, r8)     // Catch: java.lang.Exception -> La9
            r0.ColorUtils = r4     // Catch: java.lang.Exception -> La9
            java.lang.Object r8 = r2.IsEnabledMessageCompanion(r0)     // Catch: java.lang.Exception -> La9
            if (r8 != r1) goto La3
            return r1
        La3:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Exception -> La9
            boolean r3 = r8.booleanValue()     // Catch: java.lang.Exception -> La9
        La9:
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection.ColorUtils(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object FlutterError(kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection.FlutterError(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ void FlutterError(SignalRConnection signalRConnection) {
        Intrinsics.checkNotNullParameter(signalRConnection, "");
        ConnectionStatus connectionStatus = ConnectionStatus.DISCONNECTED;
        if (signalRConnection.IsEnabledMessage.ColorUtilsCompanion() != connectionStatus) {
            signalRConnection.IsEnabledMessage.ColorUtilsCompanion(connectionStatus);
            signalRConnection.ColorUtilsCompanion(connectionStatus);
        }
        signalRConnection.ToggleMessage();
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SignalRConnection signalRConnection, CompletableDeferred completableDeferred, Throwable th) {
        Intrinsics.checkNotNullParameter(signalRConnection, "");
        Intrinsics.checkNotNullParameter(completableDeferred, "");
        Intrinsics.checkNotNullExpressionValue(th, "");
        signalRConnection.ColorUtils(th, signalRConnection.ToggleMessageCompanion.get());
        completableDeferred.ColorUtilsCompanion(Boolean.FALSE);
    }

    public static /* synthetic */ void FlutterError(final SignalRConnection signalRConnection, HubConnection hubConnection, CompletableDeferred completableDeferred) {
        Intrinsics.checkNotNullParameter(signalRConnection, "");
        Intrinsics.checkNotNullParameter(completableDeferred, "");
        signalRConnection.ColorUtils = hubConnection;
        if (hubConnection != null) {
            hubConnection.onClosed(new OnClosedCallback() { // from class: br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection$$ExternalSyntheticLambda2
                @Override // com.microsoft.signalr.OnClosedCallback
                public final void invoke(Exception exc) {
                    SignalRConnection.FlutterError(this.IsEnabledMessageCompanion);
                }
            });
        }
        ConnectionStatus connectionStatus = ConnectionStatus.CONNECTED;
        if (signalRConnection.IsEnabledMessage.ColorUtilsCompanion() != connectionStatus) {
            signalRConnection.IsEnabledMessage.ColorUtilsCompanion(connectionStatus);
            signalRConnection.ColorUtilsCompanion(connectionStatus);
        }
        signalRConnection.FlutterError();
        completableDeferred.ColorUtilsCompanion(Boolean.TRUE);
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
    }
}
