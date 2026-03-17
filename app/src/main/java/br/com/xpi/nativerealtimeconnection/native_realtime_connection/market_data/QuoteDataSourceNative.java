package br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data;

import androidx.view.DefaultLifecycleObserver;
import androidx.view.LifecycleOwner;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.models.QuoteResponse;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.models.QuoteSession;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.models.ConnectionStatus;
import com.google.gson.Gson;
import com.microsoft.signalr.HubConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 62\u00020\u00012\u00020\u0002:\u00016B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u00020\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u000b\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u000b\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u000fJ\u0013\u0010\u000b\u001a\u00020\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\u0007J#\u0010\u0018\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u0013\u001a\u00020\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0007J#\u0010\u0013\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0019J+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0010¢\u0006\u0004\b\u0006\u0010\u001cR \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00110\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001eR\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001a0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\b\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010$R\u0014\u0010\u0006\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R \u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020-0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010\u001eR\u0014\u0010\u001f\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010,R\u0014\u0010\"\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00101R\u0016\u00104\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R \u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020-0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u001e\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/QuoteDataSourceNative;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/QuoteConnectionListener;", "<init>", "()V", "", "ColorUtils", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FlutterError", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/models/ConnectionStatus;", "p0", "IsEnabledMessage", "(Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/models/ConnectionStatus;)V", "Landroidx/lifecycle/LifecycleOwner;", "onDestroy", "(Landroidx/lifecycle/LifecycleOwner;)V", "", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/models/QuoteResponse;", "(Ljava/util/List;)V", "IsEnabledMessageCompanion", "(Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/models/QuoteResponse;)V", "onResume", "", "p1", "ColorUtilsCompanion", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "p2", "(IILjava/util/List;)V", "", "Ljava/util/Map;", "ToggleMessage", "Ljava/util/List;", "", "WakelockPlusApiCompanion", "Ljava/util/Set;", "I", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/google/gson/Gson;", "Messages_gKt", "Lcom/google/gson/Gson;", "Lkotlinx/coroutines/sync/Mutex;", "ToggleMessageCompanion", "Lkotlinx/coroutines/sync/Mutex;", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/models/QuoteSession;", "WakelockPlusApi", "WakelockPlusApiCompanioncodec2", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/QuoteSignalRConnection;", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/QuoteSignalRConnection;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/models/ConnectionStatus;", "WakelockPlusApiCodec", "ArtificialStackFrames", "Companion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class QuoteDataSourceNative implements DefaultLifecycleObserver, QuoteConnectionListener {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Map<Integer, QuoteSession> WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Map<String, QuoteResponse> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final CoroutineScope ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final QuoteSignalRConnection WakelockPlusApiCompanion;
    private final Gson Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private volatile List<String> ColorUtilsCompanion;
    private final Mutex ToggleMessageCompanion;
    private final Map<Integer, QuoteSession> WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Set<String> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private volatile ConnectionStatus WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Mutex ToggleMessage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final QuoteDataSourceNative ColorUtilsCompanion = new QuoteDataSourceNative();

    private QuoteDataSourceNative() {
        QuoteSignalRConnection quoteSignalRConnection = new QuoteSignalRConnection();
        QuoteDataSourceNative quoteDataSourceNative = this;
        Intrinsics.checkNotNullParameter(quoteDataSourceNative, "");
        quoteSignalRConnection.ColorUtils = quoteDataSourceNative;
        this.WakelockPlusApiCompanion = quoteSignalRConnection;
        this.ToggleMessageCompanion = MutexKt.IsEnabledMessageCompanion();
        this.ToggleMessage = MutexKt.IsEnabledMessageCompanion();
        this.IsEnabledMessage = new LinkedHashMap();
        this.WakelockPlusApi = new LinkedHashMap();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new LinkedHashMap();
        this.IsEnabledMessageCompanion = new LinkedHashSet();
        this.WakelockPlusApiCodec = ConnectionStatus.DISCONNECTED;
        this.ColorUtilsCompanion = CollectionsKt.emptyList();
        this.ColorUtils = CoroutineScopeKt.IsEnabledMessage(SupervisorKt.IsEnabledMessage().plus(Dispatchers.IsEnabledMessageCompanion()));
        this.Messages_gKt = new Gson();
        Intrinsics.checkNotNullParameter(quoteDataSourceNative, "");
        quoteSignalRConnection.ColorUtils = quoteDataSourceNative;
    }

    public static final /* synthetic */ void ToggleMessageCompanion(QuoteDataSourceNative quoteDataSourceNative) {
        HubConnection hubConnection;
        HubConnection hubConnection2;
        if (quoteDataSourceNative.WakelockPlusApiCodec == ConnectionStatus.CONNECTED) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Collection<QuoteSession> collectionValues = quoteDataSourceNative.WakelockPlusApi.values();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                CollectionsKt.addAll(arrayList, ((QuoteSession) it.next()).getSessions().values());
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll((List) it2.next());
            }
            Set setMinus = SetsKt.minus((Set) quoteDataSourceNative.IsEnabledMessageCompanion, (Iterable) linkedHashSet);
            Set setMinus2 = SetsKt.minus((Set) linkedHashSet, (Iterable) quoteDataSourceNative.IsEnabledMessageCompanion);
            if ((!setMinus.isEmpty()) && (hubConnection2 = quoteDataSourceNative.WakelockPlusApiCompanion.ColorUtils) != null) {
                hubConnection2.invoke("UnsubscribeConflationQuotes", CollectionsKt.toList(setMinus));
            }
            if ((!setMinus2.isEmpty()) && (hubConnection = quoteDataSourceNative.WakelockPlusApiCompanion.ColorUtils) != null) {
                hubConnection.send("SubscribeConflationQuotes", CollectionsKt.toList(setMinus2));
            }
            quoteDataSourceNative.IsEnabledMessageCompanion.clear();
            quoteDataSourceNative.IsEnabledMessageCompanion.addAll(linkedHashSet);
        }
    }

    public static final /* synthetic */ void WakelockPlusApi(QuoteDataSourceNative quoteDataSourceNative) {
        Collection<QuoteResponse> collectionValues = quoteDataSourceNative.IsEnabledMessage.values();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collectionValues, 10));
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(quoteDataSourceNative.Messages_gKt.toJson((QuoteResponse) it.next()));
        }
        quoteDataSourceNative.ColorUtilsCompanion = arrayList;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/QuoteDataSourceNative$Companion;", "", "<init>", "()V", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/QuoteDataSourceNative;", "ColorUtilsCompanion", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/QuoteDataSourceNative;", "IsEnabledMessage", "()Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/QuoteDataSourceNative;", "ColorUtils"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static QuoteDataSourceNative IsEnabledMessage() {
            return QuoteDataSourceNative.ColorUtilsCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void ColorUtils(int p0, int p1, List<String> p2) {
        Intrinsics.checkNotNullParameter(p2, "");
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.ColorUtils, null, null, new QuoteDataSourceNative$updateQuoteChannel$1(this, p0, p1, p2, null), 3, null);
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteConnectionListener
    public final void IsEnabledMessage(List<QuoteResponse> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.ColorUtils, null, null, new QuoteDataSourceNative$onQuoteSnapshot$1(this, p0, null), 3, null);
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteConnectionListener
    public final void IsEnabledMessageCompanion(QuoteResponse p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.ColorUtils, null, null, new QuoteDataSourceNative$onQuoteUpdate$1(this, p0, null), 3, null);
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteConnectionListener
    public final void IsEnabledMessage(ConnectionStatus p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.WakelockPlusApiCodec != p0) {
            this.WakelockPlusApiCodec = p0;
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.ColorUtils, null, null, new QuoteDataSourceNative$updateConnectionStatus$1(this, null), 3, null);
        }
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteConnectionListener
    public final void FlutterError() {
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.ColorUtils, null, null, new QuoteDataSourceNative$onConnected$1(this, null), 3, null);
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p0, "");
        this.WakelockPlusApiCompanion.onResume(p0);
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p0, "");
        this.WakelockPlusApiCompanion.onDestroy(p0);
        CoroutineScopeKt.IsEnabledMessage(this.ColorUtils, (CancellationException) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessage(kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative.IsEnabledMessage(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtilsCompanion(int r12, int r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instruction units count: 403
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative.ColorUtilsCompanion(int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessageCompanion(kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative.IsEnabledMessageCompanion(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessageCompanion(int r8, int r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative$streamStatusToSession$1
            if (r0 == 0) goto L14
            r0 = r10
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative$streamStatusToSession$1 r0 = (br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative$streamStatusToSession$1) r0
            int r1 = r0.IsEnabledMessageCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.IsEnabledMessageCompanion
            int r10 = r10 + r2
            r0.IsEnabledMessageCompanion = r10
            goto L19
        L14:
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative$streamStatusToSession$1 r0 = new br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative$streamStatusToSession$1
            r0.<init>(r7, r10)
        L19:
            java.lang.Object r10 = r0.WakelockPlusApiCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessageCompanion
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L47
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lb4
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            int r9 = r0.FlutterError
            int r8 = r0.ColorUtils
            java.lang.Object r2 = r0.IsEnabledMessage
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            java.lang.Object r4 = r0.ColorUtilsCompanion
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative r4 = (br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative) r4
            kotlin.ResultKt.throwOnFailure(r10)
            goto L5e
        L47:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlinx.coroutines.sync.Mutex r2 = r7.ToggleMessage
            r0.ColorUtilsCompanion = r7
            r0.IsEnabledMessage = r2
            r0.ColorUtils = r8
            r0.FlutterError = r9
            r0.IsEnabledMessageCompanion = r4
            java.lang.Object r10 = r2.ColorUtils(r5, r0)
            if (r10 != r1) goto L5d
            return r1
        L5d:
            r4 = r7
        L5e:
            java.util.Map<java.lang.Integer, br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.models.QuoteSession> r10 = r4.WakelockPlusApiCompanionExternalSyntheticLambda0     // Catch: java.lang.Throwable -> Lb7
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object r10 = r10.get(r6)     // Catch: java.lang.Throwable -> Lb7
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.models.QuoteSession r10 = (br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.models.QuoteSession) r10     // Catch: java.lang.Throwable -> Lb7
            if (r10 != 0) goto L79
            java.util.Map<java.lang.Integer, br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.models.QuoteSession> r10 = r4.WakelockPlusApi     // Catch: java.lang.Throwable -> Lb7
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object r8 = r10.get(r8)     // Catch: java.lang.Throwable -> Lb7
            r10 = r8
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.models.QuoteSession r10 = (br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.models.QuoteSession) r10     // Catch: java.lang.Throwable -> Lb7
        L79:
            r2.ColorUtils(r5)
            if (r10 != 0) goto L81
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L81:
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            java.lang.String r2 = "sessionId"
            java.lang.Integer r9 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r9)
            r8.put(r2, r9)
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.models.ConnectionStatus r9 = r4.WakelockPlusApiCodec
            java.lang.String r9 = r9.getValue()
            java.lang.String r2 = "status"
            r8.put(r2, r9)
            kotlinx.coroutines.MainCoroutineDispatcher r9 = kotlinx.coroutines.Dispatchers.FlutterError()
            kotlin.coroutines.CoroutineContext r9 = (kotlin.coroutines.CoroutineContext) r9
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative$streamStatusToSession$2 r2 = new br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative$streamStatusToSession$2
            r2.<init>(r10, r8, r5)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r0.ColorUtilsCompanion = r5
            r0.IsEnabledMessage = r5
            r0.IsEnabledMessageCompanion = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.IsEnabledMessageCompanion(r9, r2, r0)
            if (r8 != r1) goto Lb4
            return r1
        Lb4:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        Lb7:
            r8 = move-exception
            r2.ColorUtils(r5)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative.IsEnabledMessageCompanion(int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtils(kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative$checkAndDisconnectIfNeeded$1
            if (r0 == 0) goto L14
            r0 = r11
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative$checkAndDisconnectIfNeeded$1 r0 = (br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative$checkAndDisconnectIfNeeded$1) r0
            int r1 = r0.ColorUtilsCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r11 = r0.ColorUtilsCompanion
            int r11 = r11 + r2
            r0.ColorUtilsCompanion = r11
            goto L19
        L14:
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative$checkAndDisconnectIfNeeded$1 r0 = new br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative$checkAndDisconnectIfNeeded$1
            r0.<init>(r10, r11)
        L19:
            java.lang.Object r11 = r0.IsEnabledMessage
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtilsCompanion
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3b
            if (r2 != r4) goto L33
            java.lang.Object r1 = r0.IsEnabledMessageCompanion
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            java.lang.Object r0 = r0.ColorUtils
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative r0 = (br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative) r0
            kotlin.ResultKt.throwOnFailure(r11)
            goto L4f
        L33:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L3b:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlinx.coroutines.sync.Mutex r11 = r10.ToggleMessage
            r0.ColorUtils = r10
            r0.IsEnabledMessageCompanion = r11
            r0.ColorUtilsCompanion = r4
            java.lang.Object r0 = r11.ColorUtils(r3, r0)
            if (r0 != r1) goto L4d
            return r1
        L4d:
            r0 = r10
            r1 = r11
        L4f:
            java.util.Map<java.lang.Integer, br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.models.QuoteSession> r11 = r0.WakelockPlusApi     // Catch: java.lang.Throwable -> La2
            java.util.Collection r11 = r11.values()     // Catch: java.lang.Throwable -> La2
            java.lang.Iterable r11 = (java.lang.Iterable) r11     // Catch: java.lang.Throwable -> La2
            boolean r2 = r11 instanceof java.util.Collection     // Catch: java.lang.Throwable -> La2
            if (r2 == 0) goto L65
            r2 = r11
            java.util.Collection r2 = (java.util.Collection) r2     // Catch: java.lang.Throwable -> La2
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> La2
            if (r2 == 0) goto L65
            goto L81
        L65:
            java.util.Iterator r11 = r11.iterator()     // Catch: java.lang.Throwable -> La2
        L69:
            boolean r2 = r11.hasNext()     // Catch: java.lang.Throwable -> La2
            if (r2 == 0) goto L81
            java.lang.Object r2 = r11.next()     // Catch: java.lang.Throwable -> La2
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.models.QuoteSession r2 = (br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.models.QuoteSession) r2     // Catch: java.lang.Throwable -> La2
            java.util.Map r2 = r2.getSessions()     // Catch: java.lang.Throwable -> La2
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> La2
            r2 = r2 ^ r4
            if (r2 == 0) goto L69
            goto L82
        L81:
            r4 = 0
        L82:
            r1.ColorUtils(r3)
            if (r4 != 0) goto L9f
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteSignalRConnection r11 = r0.WakelockPlusApiCompanion
            kotlinx.coroutines.CoroutineScope r4 = r11.IsEnabledMessageCompanion
            r5 = 0
            r6 = 0
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection$performDisconnectIfNeeded$1 r1 = new br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection$performDisconnectIfNeeded$1
            r1.<init>(r11, r3)
            r7 = r1
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r8 = 3
            r9 = 0
            kotlinx.coroutines.BuildersKt.ColorUtilsCompanion$default(r4, r5, r6, r7, r8, r9)
            java.util.Set<java.lang.String> r11 = r0.IsEnabledMessageCompanion
            r11.clear()
        L9f:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        La2:
            r11 = move-exception
            r1.ColorUtils(r3)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative.ColorUtils(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(QuoteDataSourceNative quoteDataSourceNative, QuoteResponse quoteResponse) {
        QuoteResponse quoteResponseMerge;
        String symbol = quoteResponse.getSymbol();
        if (symbol != null) {
            QuoteResponse quoteResponse2 = quoteDataSourceNative.IsEnabledMessage.get(symbol);
            Map<String, QuoteResponse> map = quoteDataSourceNative.IsEnabledMessage;
            if (quoteResponse2 != null && (quoteResponseMerge = quoteResponse2.merge(quoteResponse)) != null) {
                quoteResponse = quoteResponseMerge;
            }
            map.put(symbol, quoteResponse);
        }
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
    }
}
