package br.com.xpinc.stock.exchange.data.signalr;

import br.com.xpinc.commons.shared.util.exceptions.StockSignalRConnectionException;
import br.com.xpinc.mobile.commons.environment.EnvironmentType;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.stock.exchange.data.model.SignalRConnectionState;
import br.com.xpinc.stock.exchange.data.model.TokenRequest;
import br.com.xpinc.stock.exchange.data.model.TokenResponse;
import br.com.xpinc.stock.exchange.data.service.AuthSignalRService;
import com.microsoft.signalr.HubConnection;
import com.microsoft.signalr.HubConnectionBuilder;
import com.microsoft.signalr.HubConnectionState;
import com.microsoft.signalr.TransportEnum;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import io.reactivex.observers.DisposableCompletableObserver;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.koin.androidx.viewmodel.R;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 12\u00020\u0001:\u00011B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010 R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010!R\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010!R\u0014\u0010\"\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010%R\u0016\u0010\u001e\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001b\u0010#\u001a\u00020\u00108CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010(\u001a\u0004\b&\u0010)R\u001c\u0010+\u001a\u00020*8\u0017@\u0016X\u0097\f¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\"\u0010-R$\u0010\u0011\u001a\f\u0012\b\u0012\u0006*\u00020\u001a0\u001a0.8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010/\u001a\u0004\b+\u00100"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/signalr/SignalRConnectManagerImpl;", "Lbr/com/xpinc/stock/exchange/data/signalr/SignalRConnectManager;", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "p0", "Lbr/com/xpinc/stock/exchange/data/service/AuthSignalRService;", "p1", "Lio/reactivex/Scheduler;", "p2", "p3", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "p4", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p5", "<init>", "(Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;Lbr/com/xpinc/stock/exchange/data/service/AuthSignalRService;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "Lio/reactivex/Single;", "", "ToggleMessageCompanion", "()Lio/reactivex/Single;", "", "IsEnabledMessageCompanion", "()Z", "Lio/reactivex/Completable;", "FlutterError", "()Lio/reactivex/Completable;", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/SignalRConnectionState;", "IsEnabledMessage", "()Lio/reactivex/Observable;", "ColorUtilsCompanion", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "Lbr/com/xpinc/stock/exchange/data/service/AuthSignalRService;", "Lio/reactivex/Scheduler;", "ColorUtils", "ToggleMessage", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "WakelockPlusApi", "Ljava/lang/String;", "Lkotlin/Lazy;", "()Ljava/lang/String;", "Lcom/microsoft/signalr/HubConnection;", "Messages_gKt", "Lcom/microsoft/signalr/HubConnection;", "()Lcom/microsoft/signalr/HubConnection;", "Lio/reactivex/subjects/PublishSubject;", "Lio/reactivex/subjects/PublishSubject;", "()Lio/reactivex/subjects/PublishSubject;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SignalRConnectManagerImpl implements SignalRConnectManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IReporter WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;
    private final AuthSignalRService IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final PublishSubject<SignalRConnectionState> ToggleMessageCompanion;
    private HubConnection Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final SelectedEnvironment ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Lazy ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private String WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final BearerProviderSession ColorUtilsCompanion;

    /* JADX WARN: Removed duplicated region for block: B:10:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object FlutterError(int r7, int r8, int r9, int r10, int r11, java.lang.Object[] r12, int r13) {
        /*
            r0 = -132237830(0xfffffffff81e35fa, float:-1.2835589E34)
            int r1 = r11 * r0
            r2 = 1711013888(0x65fc0000, float:1.4875454E23)
            int r1 = r1 + r2
            int r0 = r0 * r7
            int r1 = r1 + r0
            int r0 = ~r11
            int r2 = ~r7
            r3 = r0 | r2
            int r3 = ~r3
            r4 = r10 | r3
            r5 = 228444679(0xd9dca07, float:9.724508E-31)
            int r6 = r4 * r5
            int r1 = r1 + r6
            r0 = r0 | r10
            int r0 = ~r0
            r0 = r0 | r3
            r2 = r2 | r10
            int r2 = ~r2
            r0 = r0 | r2
            int r5 = r5 * r0
            int r1 = r1 + r5
            int r10 = ~r10
            r10 = r10 | r11
            r10 = r10 | r7
            int r10 = ~r10
            r2 = -228444679(0xfffffffff26235f9, float:-4.480567E30)
            int r2 = r2 * r10
            int r1 = r1 + r2
            r2 = 96206848(0x5bc0000, float:1.7679435E-35)
            int r2 = r2 * r13
            int r1 = r1 + r2
            r2 = 811597824(0x30600000, float:8.1490725E-10)
            int r2 = r2 * r9
            int r1 = r1 + r2
            r2 = 1100742656(0x419c0000, float:19.5)
            int r2 = r2 * r8
            int r1 = r1 + r2
            int r2 = r11 + r7
            int r2 = r2 + r13
            r3 = -2027816600(0xffffffff8721f968, float:-1.2185588E-34)
            int r3 = r3 * r9
            int r2 = r2 + r3
            r3 = -1234684791(0xffffffffb6683489, float:-3.4601273E-6)
            int r3 = r3 * r8
            int r2 = r2 + r3
            int r2 = r2 * r2
            r3 = 1751056384(0x685f0000, float:4.212351E24)
            int r3 = r3 * r2
            int r1 = r1 + r3
            r3 = 572746074(0x2223695a, float:2.2146392E-18)
            int r11 = r11 * r3
            r5 = -905264446(0xffffffffca0ac2c2, float:-2273456.5)
            int r11 = r11 + r5
            int r7 = r7 * r3
            int r11 = r11 + r7
            int r4 = r4 * (-489)
            int r11 = r11 + r4
            int r0 = r0 * (-489)
            int r11 = r11 + r0
            int r10 = r10 * 489
            int r11 = r11 + r10
            r7 = 572745585(0x22236771, float:2.214538E-18)
            int r13 = r13 * r7
            int r11 = r11 + r13
            r7 = 982511336(0x3a8feee8, float:0.0010981234)
            int r9 = r9 * r7
            int r11 = r11 + r9
            r7 = -774025351(0xffffffffd1dd4f79, float:-1.1881514E11)
            int r8 = r8 * r7
            int r11 = r11 + r8
            r7 = 1257177088(0x4aef0000, float:7831552.0)
            int r2 = r2 * r7
            int r11 = r11 + r2
            int r11 = r11 * r11
            r7 = 1874919424(0x6fc10000, float:1.1946121E29)
            int r11 = r11 * r7
            int r1 = r1 + r11
            r7 = 1
            if (r1 == r7) goto La9
            r8 = 2
            if (r1 == r8) goto La4
            r9 = 0
            r10 = r12[r9]
            br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManagerImpl r10 = (br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManagerImpl) r10
            int r11 = r8 % r8
            int r11 = br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManagerImpl.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r11 = r11 + 71
            int r12 = r11 % 128
            br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManagerImpl.WakelockPlusApiCompanionExternalSyntheticLambda0 = r12
            int r11 = r11 % r8
            com.microsoft.signalr.HubConnection r10 = r10.ColorUtils()
            com.microsoft.signalr.HubConnectionState r10 = r10.getConnectionState()
            com.microsoft.signalr.HubConnectionState r11 = com.microsoft.signalr.HubConnectionState.CONNECTED
            if (r10 != r11) goto L9e
            int r10 = br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManagerImpl.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r10 = r10 + 57
            int r11 = r10 % 128
            br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManagerImpl.WakelockPlusApiCompanionExternalSyntheticLambda1 = r11
            int r10 = r10 % r8
            if (r10 != 0) goto L9f
        L9e:
            r7 = r9
        L9f:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            goto Lad
        La4:
            java.lang.Object r7 = FlutterError(r12)
            goto Lad
        La9:
            java.lang.Object r7 = ColorUtils(r12)
        Lad:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManagerImpl.FlutterError(int, int, int, int, int, java.lang.Object[], int):java.lang.Object");
    }

    @Inject
    public SignalRConnectManagerImpl(BearerProviderSession bearerProviderSession, AuthSignalRService authSignalRService, Scheduler scheduler, Scheduler scheduler2, SelectedEnvironment selectedEnvironment, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(bearerProviderSession, "");
        Intrinsics.checkNotNullParameter(authSignalRService, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(selectedEnvironment, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.ColorUtilsCompanion = bearerProviderSession;
        this.IsEnabledMessage = authSignalRService;
        this.IsEnabledMessageCompanion = scheduler;
        this.FlutterError = scheduler2;
        this.ColorUtils = selectedEnvironment;
        this.WakelockPlusApi = iReporter;
        this.WakelockPlusApiCompanion = "";
        this.ToggleMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManagerImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 31;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                String strIsEnabledMessage = SignalRConnectManagerImpl.IsEnabledMessage(this.IsEnabledMessage);
                int i4 = IsEnabledMessageCompanion + 77;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return strIsEnabledMessage;
            }
        });
        HubConnection hubConnectionBuild = HubConnectionBuilder.create(WakelockPlusApi()).withAccessTokenProvider(Single.defer(new Callable() { // from class: br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManagerImpl$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i = 2 % 2;
                int i2 = FlutterError + 21;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                SingleSource singleSourceColorUtilsCompanion = SignalRConnectManagerImpl.ColorUtilsCompanion(this.ColorUtils);
                int i4 = ColorUtilsCompanion + 113;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return singleSourceColorUtilsCompanion;
            }
        })).withTransport(TransportEnum.WEBSOCKETS).shouldSkipNegotiate(true).build();
        Intrinsics.checkNotNullExpressionValue(hubConnectionBuild, "");
        this.Messages_gKt = hubConnectionBuild;
        PublishSubject<SignalRConnectionState> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
        this.ToggleMessageCompanion = publishSubjectIsEnabledMessage;
    }

    public static final /* synthetic */ IReporter ColorUtils(SignalRConnectManagerImpl signalRConnectManagerImpl) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        IReporter iReporter = signalRConnectManagerImpl.WakelockPlusApi;
        int i5 = i2 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 30 / 0;
        }
        return iReporter;
    }

    private final String WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = (String) this.ToggleMessage.getValue();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return str;
    }

    private static final String FlutterError(SignalRConnectManagerImpl signalRConnectManagerImpl) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(signalRConnectManagerImpl, "");
            signalRConnectManagerImpl.ColorUtils.IsEnabledMessageCompanion().ToggleMessage();
            EnvironmentType environmentType = EnvironmentType.ColorUtils;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(signalRConnectManagerImpl, "");
        if (signalRConnectManagerImpl.ColorUtils.IsEnabledMessageCompanion().ToggleMessage() == EnvironmentType.ColorUtils) {
            return "https://market-data-rv.xpi.com.br/market-data";
        }
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 5 % 4;
        }
        return "https://market-data-rv-hml.xpi.com.br/market-data";
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Single<String> singleJust;
        SignalRConnectManagerImpl signalRConnectManagerImpl = (SignalRConnectManagerImpl) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(signalRConnectManagerImpl, "");
        if (signalRConnectManagerImpl.WakelockPlusApiCompanion.length() == 0) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 15;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
            singleJust = signalRConnectManagerImpl.ToggleMessageCompanion();
            int i6 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 69;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
            int i7 = i6 % 2;
        } else {
            singleJust = Single.just(signalRConnectManagerImpl.WakelockPlusApiCompanion);
            Intrinsics.checkNotNull(singleJust);
        }
        return singleJust;
    }

    private static final String ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        String str = (String) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    private Single<String> ToggleMessageCompanion() {
        int i = 2 % 2;
        Single<Response<TokenResponse>> singleColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(new TokenRequest(null, this.ColorUtilsCompanion.FlutterError(), null, 5, null));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManagerImpl$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 83;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                String strIsEnabledMessageCompanion = SignalRConnectManagerImpl.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Response) obj);
                int i5 = ColorUtilsCompanion + 59;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return strIsEnabledMessageCompanion;
            }
        };
        Single map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManagerImpl$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 21;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                String strFlutterError = SignalRConnectManagerImpl.FlutterError(function1, obj);
                if (i4 != 0) {
                    int i5 = 86 / 0;
                }
                return strFlutterError;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 46 / 0;
        }
        return map;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003e, code lost:
    
        if (r5 == null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0040, code lost:
    
        r5 = r5.getToken();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0044, code lost:
    
        if (r5 != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0046, code lost:
    
        r5 = new java.lang.String();
        r0 = br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManagerImpl.WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManagerImpl.WakelockPlusApiCompanionExternalSyntheticLambda1 = r0 % 128;
        r0 = r0 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0054, code lost:
    
        r1.WakelockPlusApiCompanion = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0056, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005f, code lost:
    
        if (r5.rawResponse.code() != 401) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
    
        throw new br.com.xpinc.stock.commons.exceptions.UnauthorizedException(br.com.xpinc.stock.commons.extensions.ResponseBodyExtensionsKt.FlutterError(r5.errorBody), null, 2, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0073, code lost:
    
        throw new java.util.concurrent.TimeoutException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0029, code lost:
    
        if (r5.rawResponse.isSuccessful() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0038, code lost:
    
        if (r5.rawResponse.isSuccessful() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003a, code lost:
    
        r5 = (br.com.xpinc.stock.exchange.data.model.TokenResponse) r5.body;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object FlutterError(java.lang.Object[] r5) throws java.util.concurrent.TimeoutException, br.com.xpinc.stock.commons.exceptions.UnauthorizedException {
        /*
            r0 = 0
            r1 = r5[r0]
            br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManagerImpl r1 = (br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManagerImpl) r1
            r2 = 1
            r5 = r5[r2]
            retrofit2.Response r5 = (retrofit2.Response) r5
            r2 = 2
            int r3 = r2 % r2
            int r3 = br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManagerImpl.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r3 = r3 + 5
            int r4 = r3 % 128
            br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManagerImpl.WakelockPlusApiCompanionExternalSyntheticLambda1 = r4
            int r3 = r3 % r2
            java.lang.String r4 = ""
            if (r3 != 0) goto L2c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r4)
            okhttp3.Response r3 = r5.rawResponse
            boolean r3 = r3.isSuccessful()
            r4 = 70
            int r4 = r4 / r0
            if (r3 == 0) goto L57
            goto L3a
        L2c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r4)
            okhttp3.Response r0 = r5.rawResponse
            boolean r0 = r0.isSuccessful()
            if (r0 == 0) goto L57
        L3a:
            T r5 = r5.body
            br.com.xpinc.stock.exchange.data.model.TokenResponse r5 = (br.com.xpinc.stock.exchange.data.model.TokenResponse) r5
            if (r5 == 0) goto L46
            java.lang.String r5 = r5.getToken()
            if (r5 != 0) goto L54
        L46:
            java.lang.String r5 = new java.lang.String
            r5.<init>()
            int r0 = br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManagerImpl.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r0 = r0 + 85
            int r3 = r0 % 128
            br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManagerImpl.WakelockPlusApiCompanionExternalSyntheticLambda1 = r3
            int r0 = r0 % r2
        L54:
            r1.WakelockPlusApiCompanion = r5
            return r5
        L57:
            okhttp3.Response r0 = r5.rawResponse
            int r0 = r0.code()
            r1 = 401(0x191, float:5.62E-43)
            if (r0 != r1) goto L6e
            br.com.xpinc.stock.commons.exceptions.UnauthorizedException r0 = new br.com.xpinc.stock.commons.exceptions.UnauthorizedException
            okhttp3.ResponseBody r5 = r5.errorBody
            br.com.xpinc.stock.commons.data.model.StockErrorResponse r5 = br.com.xpinc.stock.commons.extensions.ResponseBodyExtensionsKt.FlutterError(r5)
            r1 = 0
            r0.<init>(r5, r1, r2, r1)
            throw r0
        L6e:
            java.util.concurrent.TimeoutException r5 = new java.util.concurrent.TimeoutException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManagerImpl.FlutterError(java.lang.Object[]):java.lang.Object");
    }

    @Override // br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManager
    public final Completable FlutterError() {
        int i = 2 % 2;
        Completable completableCreate = Completable.create(new CompletableOnSubscribe() { // from class: br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManagerImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.CompletableOnSubscribe
            public final void subscribe(CompletableEmitter completableEmitter) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 45;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SignalRConnectManagerImpl.FlutterError(this.IsEnabledMessageCompanion, completableEmitter);
                if (i4 != 0) {
                    int i5 = 13 / 0;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableCreate, "");
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return completableCreate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtils(final SignalRConnectManagerImpl signalRConnectManagerImpl, final CompletableEmitter completableEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(signalRConnectManagerImpl, "");
        Intrinsics.checkNotNullParameter(completableEmitter, "");
        if (signalRConnectManagerImpl.ColorUtils().getConnectionState() == HubConnectionState.CONNECTED || signalRConnectManagerImpl.ColorUtils().getConnectionState() == HubConnectionState.CONNECTING) {
            completableEmitter.onComplete();
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 35;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            return;
        }
        signalRConnectManagerImpl.ColorUtils().start().subscribeOn(signalRConnectManagerImpl.FlutterError).observeOn(signalRConnectManagerImpl.IsEnabledMessageCompanion).subscribe(new DisposableCompletableObserver() { // from class: br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManagerImpl$connect$1$1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.observers.DisposableCompletableObserver
            public final void ColorUtilsCompanion() {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 23;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                this.IsEnabledMessage.Messages_gKt().onNext(SignalRConnectionState.CONNECTING);
                int i6 = ColorUtilsCompanion + 3;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            }

            @Override // io.reactivex.CompletableObserver
            public final void onComplete() {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 117;
                ColorUtilsCompanion = i4 % 128;
                Object obj = null;
                if (i4 % 2 == 0) {
                    this.IsEnabledMessage.Messages_gKt().onNext(SignalRConnectionState.CONNECTED);
                    completableEmitter.onComplete();
                    obj.hashCode();
                    throw null;
                }
                this.IsEnabledMessage.Messages_gKt().onNext(SignalRConnectionState.CONNECTED);
                completableEmitter.onComplete();
                int i5 = ColorUtils + 91;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }

            @Override // io.reactivex.CompletableObserver
            public final void onError(Throwable p0) {
                int i3 = 2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                IReporter iReporterColorUtils = SignalRConnectManagerImpl.ColorUtils(this.IsEnabledMessage);
                String message = p0.getMessage();
                StringBuilder sb = new StringBuilder("SignalR Connection Failed: ");
                sb.append(message);
                iReporterColorUtils.FlutterError(new StockSignalRConnectionException(sb.toString(), p0));
                this.IsEnabledMessage.Messages_gKt().onNext(SignalRConnectionState.DISCONNECTED);
                completableEmitter.onComplete();
                int i4 = ColorUtils + 83;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 75 / 0;
        }
    }

    @Override // br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManager
    public final Observable<SignalRConnectionState> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ToggleMessageCompanion;
        }
        int i3 = 45 / 0;
        return this.ToggleMessageCompanion;
    }

    @Override // br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManager
    public final Completable ColorUtilsCompanion() {
        Completable completableStop;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        HubConnection hubConnectionColorUtils = ColorUtils();
        if (hubConnectionColorUtils != null && (completableStop = hubConnectionColorUtils.stop()) != null) {
            return completableStop;
        }
        Completable completableComplete = Completable.complete();
        Intrinsics.checkNotNullExpressionValue(completableComplete, "");
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return completableComplete;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/signalr/SignalRConnectManagerImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManager
    public final boolean IsEnabledMessageCompanion() {
        Object[] objArr = {this};
        return ((Boolean) FlutterError(-1557641282, R.FlutterError(), R.FlutterError(), R.FlutterError(), 1557641282, objArr, R.FlutterError())).booleanValue();
    }

    @Override // br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManager
    public final HubConnection ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return this.Messages_gKt;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PublishSubject<SignalRConnectionState> Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        PublishSubject<SignalRConnectionState> publishSubject = this.ToggleMessageCompanion;
        int i4 = i2 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return publishSubject;
    }

    private static final SingleSource IsEnabledMessageCompanion(SignalRConnectManagerImpl signalRConnectManagerImpl) {
        Object[] objArr = {signalRConnectManagerImpl};
        return (SingleSource) FlutterError(1702529717, R.FlutterError(), R.FlutterError(), R.FlutterError(), -1702529716, objArr, R.FlutterError());
    }

    private static final String FlutterError(SignalRConnectManagerImpl signalRConnectManagerImpl, Response response) {
        Object[] objArr = {signalRConnectManagerImpl, response};
        return (String) FlutterError(-1487419430, R.FlutterError(), R.FlutterError(), R.FlutterError(), 1487419432, objArr, R.FlutterError());
    }

    static {
        int i = WakelockPlusApiCodec + 11;
        WakelockPlusApiCompanioncodec2 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void FlutterError(SignalRConnectManagerImpl signalRConnectManagerImpl, CompletableEmitter completableEmitter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(signalRConnectManagerImpl, completableEmitter);
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(SignalRConnectManagerImpl signalRConnectManagerImpl) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Object[] objArr = {signalRConnectManagerImpl};
            return (SingleSource) FlutterError(1702529717, R.FlutterError(), R.FlutterError(), R.FlutterError(), -1702529716, objArr, R.FlutterError());
        }
        int iFlutterError = R.FlutterError();
        int iFlutterError2 = R.FlutterError();
        throw null;
    }

    public static /* synthetic */ String IsEnabledMessageCompanion(SignalRConnectManagerImpl signalRConnectManagerImpl, Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        int iFlutterError = R.FlutterError();
        int iFlutterError2 = R.FlutterError();
        String str = (String) FlutterError(-1487419430, R.FlutterError(), R.FlutterError(), iFlutterError, 1487419432, new Object[]{signalRConnectManagerImpl, response}, iFlutterError2);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 22 / 0;
        }
        return str;
    }

    public static /* synthetic */ String FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(function1, obj);
            throw null;
        }
        String strColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return strColorUtilsCompanion;
    }

    public static /* synthetic */ String IsEnabledMessage(SignalRConnectManagerImpl signalRConnectManagerImpl) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError(signalRConnectManagerImpl);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return strFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
