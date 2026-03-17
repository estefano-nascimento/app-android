package br.com.xpinc.finance.transference.lobby.presentation;

import br.com.xpinc.finance.transference.commons.model.NavigateUsing;
import br.com.xpinc.finance.transference.commons.model.TransferType;
import br.com.xpinc.finance.transference.lobby.domain.analytics.IBankTransferLobbyAnalytics;
import br.com.xpinc.finance.transference.lobby.domain.interactor.IBankTransferLobbyInteractor;
import br.com.xpinc.finance.transference.lobby.domain.model.BetweenMyAccountsText;
import br.com.xpinc.financecomponenents.patterns.RXExtKt;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.google.android.material.transition.FadeModeEvaluators;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SubscribersKt;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0010J\r\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0010J\r\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010 R!\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\"8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020(0\"8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b!\u0010%\u001a\u0004\b)\u0010'R!\u0010$\u001a\b\u0012\u0004\u0012\u00020*0\"8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010%\u001a\u0004\b$\u0010'R!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020(0\"8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b\u001d\u0010'R!\u0010)\u001a\b\u0012\u0004\u0012\u00020+0\"8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b,\u0010'R!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020+0\"8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010%\u001a\u0004\b-\u0010'"}, d2 = {"Lbr/com/xpinc/finance/transference/lobby/presentation/BankTransferLobbyViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/finance/transference/lobby/domain/interactor/IBankTransferLobbyInteractor;", "p0", "Lbr/com/xpinc/finance/transference/lobby/domain/analytics/IBankTransferLobbyAnalytics;", "p1", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p2", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p3", "Lbr/com/xpinc/finance/transference/lobby/presentation/IBankTransferLobbyUIModel;", "p4", "<init>", "(Lbr/com/xpinc/finance/transference/lobby/domain/interactor/IBankTransferLobbyInteractor;Lbr/com/xpinc/finance/transference/lobby/domain/analytics/IBankTransferLobbyAnalytics;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/finance/transference/lobby/presentation/IBankTransferLobbyUIModel;)V", "", "onCreate", "()V", "_BOUNDARY", "ICustomTabsCallback", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ArtificialStackFrames", "IsEnabledMessage", "Lbr/com/xpinc/finance/transference/lobby/domain/interactor/IBankTransferLobbyInteractor;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/transference/lobby/domain/analytics/IBankTransferLobbyAnalytics;", "ToggleMessage", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "WakelockPlusApi", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "FlutterError", "Lbr/com/xpinc/finance/transference/lobby/presentation/IBankTransferLobbyUIModel;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/finance/transference/commons/model/NavigateUsing;", "Messages_gKt", "Lkotlin/Lazy;", "WakelockPlusApiCompanion", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "", "ToggleMessageCompanion", "Lbr/com/xpinc/finance/transference/lobby/domain/model/BetweenMyAccountsText;", "", "WakelockPlusApiCodec", "WakelockPlusApiCompanioncodec2"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankTransferLobbyViewModel extends BaseViewModel {
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final IBankTransferLobbyUIModel ColorUtils;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IBankTransferLobbyAnalytics IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IBankTransferLobbyInteractor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final SchedulerFacade ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Lazy ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final IReporter FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion;

    @Inject
    public BankTransferLobbyViewModel(IBankTransferLobbyInteractor iBankTransferLobbyInteractor, IBankTransferLobbyAnalytics iBankTransferLobbyAnalytics, SchedulerFacade schedulerFacade, IReporter iReporter, IBankTransferLobbyUIModel iBankTransferLobbyUIModel) {
        Intrinsics.checkNotNullParameter(iBankTransferLobbyInteractor, "");
        Intrinsics.checkNotNullParameter(iBankTransferLobbyAnalytics, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(iBankTransferLobbyUIModel, "");
        this.IsEnabledMessageCompanion = iBankTransferLobbyInteractor;
        this.IsEnabledMessage = iBankTransferLobbyAnalytics;
        this.ColorUtilsCompanion = schedulerFacade;
        this.FlutterError = iReporter;
        this.ColorUtils = iBankTransferLobbyUIModel;
        this.WakelockPlusApiCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 121;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventColorUtils = BankTransferLobbyViewModel.ColorUtils();
                int i4 = FlutterError + 51;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventColorUtils;
            }
        });
        this.WakelockPlusApi = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 87;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return BankTransferLobbyViewModel.ToggleMessage();
                }
                BankTransferLobbyViewModel.ToggleMessage();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.Messages_gKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 113;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return BankTransferLobbyViewModel.ColorUtilsCompanion();
                }
                BankTransferLobbyViewModel.ColorUtilsCompanion();
                throw null;
            }
        });
        this.ToggleMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel$$ExternalSyntheticLambda9
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 61;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventIsEnabledMessageCompanion = BankTransferLobbyViewModel.IsEnabledMessageCompanion();
                int i4 = IsEnabledMessage + 9;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return singleLiveEventIsEnabledMessageCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.ToggleMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel$$ExternalSyntheticLambda10
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 81;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventFlutterError = BankTransferLobbyViewModel.FlutterError();
                int i4 = ColorUtils + 29;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return singleLiveEventFlutterError;
                }
                throw null;
            }
        });
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel$$ExternalSyntheticLambda11
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 47;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                int iIsEnabledMessageCompanion = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
                int iIsEnabledMessageCompanion2 = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
                int iIsEnabledMessageCompanion3 = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
                SingleLiveEvent singleLiveEvent = (SingleLiveEvent) BankTransferLobbyViewModel.IsEnabledMessage(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion2, iIsEnabledMessageCompanion, new Object[0], -1074222674, 1074222679, iIsEnabledMessageCompanion3);
                int i4 = IsEnabledMessageCompanion + 97;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEvent;
            }
        });
    }

    private static final SingleLiveEvent ICustomTabsServiceDefault() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCodec + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    public final SingleLiveEvent<NavigateUsing> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 7;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            return (SingleLiveEvent) this.WakelockPlusApiCompanion.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCodec + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<String> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 121;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<String> singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApi.getValue();
        int i4 = WakelockPlusApiCodec + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleLiveEvent ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCodec + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SingleLiveEvent<BetweenMyAccountsText> Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<BetweenMyAccountsText> singleLiveEvent = (SingleLiveEvent) this.Messages_gKt.getValue();
        int i4 = WakelockPlusApiCodec + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static final SingleLiveEvent ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCodec + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<String> WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<String> singleLiveEvent = (SingleLiveEvent) this.ToggleMessage.getValue();
        int i4 = WakelockPlusApiCodec + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SingleLiveEvent<Integer> WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<Integer> singleLiveEvent = (SingleLiveEvent) this.ToggleMessageCompanion.getValue();
        int i4 = WakelockPlusApiCodec + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCodec + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<Integer> WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<Integer> singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCompanionExternalSyntheticLambda0.getValue();
        int i4 = WakelockPlusApiCodec + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 7;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        this.IsEnabledMessage.ColorUtilsCompanion();
        ToggleMessageCompanion().setValue(this.ColorUtils.FlutterError());
        Messages_gKt().setValue(this.ColorUtils.IsEnabledMessage());
        WakelockPlusApi().setValue(this.ColorUtils.ColorUtilsCompanion());
        WakelockPlusApiCodec().setValue(Integer.valueOf(this.ColorUtils.ColorUtils()));
        _BOUNDARY();
        int i4 = WakelockPlusApiCodec + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtils(br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel r3, boolean r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 113
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel.WakelockPlusApiCodec = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            r1 = 9
            int r1 = r1 / 0
            if (r4 == 0) goto L20
            goto L2e
        L1a:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            r1 = 1
            if (r4 == r1) goto L2e
        L20:
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r3 = r3.WakelockPlusApiCompanioncodec2()
            r4 = 8
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.setValue(r4)
            goto L31
        L2e:
            r3.ICustomTabsCallback()
        L31:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            int r4 = br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel.WakelockPlusApiCodec
            int r4 = r4 + 83
            int r1 = r4 % 128
            br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r1
            int r4 = r4 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel.ColorUtils(br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel, boolean):kotlin.Unit");
    }

    private static final Unit ColorUtils(BankTransferLobbyViewModel bankTransferLobbyViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bankTransferLobbyViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        bankTransferLobbyViewModel.WakelockPlusApiCompanioncodec2().setValue(8);
        bankTransferLobbyViewModel.FlutterError.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void _BOUNDARY() {
        int i = 2 % 2;
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.FlutterError(this.IsEnabledMessageCompanion.ColorUtils(), this.ColorUtilsCompanion), (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 43;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    Object[] objArr = {this.IsEnabledMessageCompanion, (Throwable) obj};
                    unit = (Unit) BankTransferLobbyViewModel.IsEnabledMessage(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), objArr, 681283025, -681283019, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
                    int i4 = 4 / 0;
                } else {
                    Object[] objArr2 = {this.IsEnabledMessageCompanion, (Throwable) obj};
                    unit = (Unit) BankTransferLobbyViewModel.IsEnabledMessage(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), objArr2, 681283025, -681283019, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
                }
                int i5 = ColorUtils + 97;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }, new Function1() { // from class: br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 77;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    Object[] objArr = {this.FlutterError, Boolean.valueOf(((Boolean) obj).booleanValue())};
                    return (Unit) BankTransferLobbyViewModel.IsEnabledMessage(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), objArr, 1082515525, -1082515522, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
                }
                Object[] objArr2 = {this.FlutterError, Boolean.valueOf(((Boolean) obj).booleanValue())};
                int i4 = 23 / 0;
                return (Unit) BankTransferLobbyViewModel.IsEnabledMessage(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), objArr2, 1082515525, -1082515522, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
            }
        }), getCompositeDisposable());
        int i2 = WakelockPlusApiCodec + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0032 A[PHI: r4
      0x0032: PHI (r4v2 br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<java.lang.Integer>) = 
      (r4v1 br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<java.lang.Integer>)
      (r4v5 br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<java.lang.Integer>)
     binds: [B:8:0x0030, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessage(br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel r4, boolean r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel.WakelockPlusApiCodec
            int r1 = r1 + 31
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r4 = r4.WakelockPlusApiCompanioncodec2()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            r2 = r1
            java.lang.Number r2 = (java.lang.Number) r2
            if (r5 != 0) goto L3c
            goto L32
        L22:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r4 = r4.WakelockPlusApiCompanioncodec2()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            r2 = r1
            java.lang.Number r2 = (java.lang.Number) r2
            if (r5 != 0) goto L3c
        L32:
            int r5 = br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel.WakelockPlusApiCodec
            int r5 = r5 + 9
            int r1 = r5 % 128
            br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r1
            int r5 = r5 % r0
            r1 = 0
        L3c:
            if (r1 == 0) goto L43
            int r5 = r1.intValue()
            goto L45
        L43:
            r5 = 8
        L45:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.setValue(r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel.IsEnabledMessage(br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel, boolean):kotlin.Unit");
    }

    private static final Unit FlutterError(BankTransferLobbyViewModel bankTransferLobbyViewModel, Throwable th) {
        SingleLiveEvent<Integer> singleLiveEventWakelockPlusApiCompanioncodec2;
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCodec + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bankTransferLobbyViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            singleLiveEventWakelockPlusApiCompanioncodec2 = bankTransferLobbyViewModel.WakelockPlusApiCompanioncodec2();
            i = 25;
        } else {
            Intrinsics.checkNotNullParameter(bankTransferLobbyViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            singleLiveEventWakelockPlusApiCompanioncodec2 = bankTransferLobbyViewModel.WakelockPlusApiCompanioncodec2();
            i = 8;
        }
        singleLiveEventWakelockPlusApiCompanioncodec2.setValue(Integer.valueOf(i));
        bankTransferLobbyViewModel.FlutterError.FlutterError(th);
        return Unit.INSTANCE;
    }

    private final void ICustomTabsCallback() {
        int i = 2 % 2;
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.FlutterError(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(), this.ColorUtilsCompanion), (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel$$ExternalSyntheticLambda14
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 41;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = BankTransferLobbyViewModel.IsEnabledMessage(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = FlutterError + 111;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                throw null;
            }
        }, new Function1() { // from class: br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel$$ExternalSyntheticLambda15
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 13;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                BankTransferLobbyViewModel bankTransferLobbyViewModel = this.IsEnabledMessageCompanion;
                Boolean bool = (Boolean) obj;
                if (i4 == 0) {
                    return BankTransferLobbyViewModel.ColorUtilsCompanion(bankTransferLobbyViewModel, bool.booleanValue());
                }
                BankTransferLobbyViewModel.ColorUtilsCompanion(bankTransferLobbyViewModel, bool.booleanValue());
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }), getCompositeDisposable());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 46 / 0;
        }
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 75 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit ToggleMessageCompanion(BankTransferLobbyViewModel bankTransferLobbyViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bankTransferLobbyViewModel, "");
        bankTransferLobbyViewModel.IsEnabledMessage.ColorUtilsCompanion(TransferType.MY_SELF);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCodec + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 44 / 0;
        }
        return unit;
    }

    public final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        Single<NavigateUsing> singleColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel$$ExternalSyntheticLambda12
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 1;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = BankTransferLobbyViewModel.ColorUtilsCompanion(this.ColorUtils);
                int i5 = ColorUtilsCompanion + 51;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        };
        Single<NavigateUsing> singleDoOnSubscribe = singleColorUtilsCompanion.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel$$ExternalSyntheticLambda13
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 113;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                BankTransferLobbyViewModel.IsEnabledMessage(function1, obj);
                if (i4 != 0) {
                    int i5 = 41 / 0;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnSubscribe, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.FlutterError(singleDoOnSubscribe, this.ColorUtilsCompanion), new BankTransferLobbyViewModel$goToSameOwnershipFlow$3(this.FlutterError), new BankTransferLobbyViewModel$goToSameOwnershipFlow$2(WakelockPlusApiCompanion())), getCompositeDisposable());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 39;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 66 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = WakelockPlusApiCodec + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final Unit IsEnabledMessage(BankTransferLobbyViewModel bankTransferLobbyViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 59;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bankTransferLobbyViewModel, "");
            bankTransferLobbyViewModel.IsEnabledMessage.ColorUtilsCompanion(TransferType.THIRD_PERSON);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(bankTransferLobbyViewModel, "");
        bankTransferLobbyViewModel.IsEnabledMessage.ColorUtilsCompanion(TransferType.THIRD_PERSON);
        int i3 = 41 / 0;
        return Unit.INSTANCE;
    }

    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        Single<NavigateUsing> singleFlutterError = this.IsEnabledMessageCompanion.FlutterError();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 13;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = BankTransferLobbyViewModel.IsEnabledMessageCompanion(this.ColorUtils);
                int i5 = ColorUtilsCompanion + 57;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        Single<NavigateUsing> singleDoOnSubscribe = singleFlutterError.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 87;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                BankTransferLobbyViewModel.IsEnabledMessageCompanion(function1, obj);
                int i5 = ColorUtils + 45;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnSubscribe, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.FlutterError(singleDoOnSubscribe, this.ColorUtilsCompanion), new BankTransferLobbyViewModel$goToOtherOwnershipFlow$3(this.FlutterError), new BankTransferLobbyViewModel$goToOtherOwnershipFlow$2(WakelockPlusApiCompanion())), getCompositeDisposable());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(BankTransferLobbyViewModel bankTransferLobbyViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bankTransferLobbyViewModel, "");
        bankTransferLobbyViewModel.IsEnabledMessage.ColorUtilsCompanion(TransferType.BETWEEN_MY_ACCOUNTS);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCodec + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ArtificialStackFrames() {
        int i = 2 % 2;
        Single<NavigateUsing> singleIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 69;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.ColorUtils};
                Unit unit = (Unit) BankTransferLobbyViewModel.IsEnabledMessage(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), objArr, 516641838, -516641837, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
                int i5 = FlutterError + 51;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<NavigateUsing> singleDoOnSubscribe = singleIsEnabledMessage.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 65;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                BankTransferLobbyViewModel.ColorUtils(function1, obj);
                if (i4 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnSubscribe, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.FlutterError(singleDoOnSubscribe, this.ColorUtilsCompanion), new BankTransferLobbyViewModel$goToBetweenMyXpAccountsFlow$3(this.FlutterError), new BankTransferLobbyViewModel$goToBetweenMyXpAccountsFlow$2(WakelockPlusApiCompanion())), getCompositeDisposable());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
    }

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~(i7 | i5 | i3);
        int i9 = (~((~i3) | i5)) | (~(i5 | i4));
        int i10 = i5 + i4 + i2 + (32217706 * i6) + (238734613 * i);
        int i11 = i10 * i10;
        int i12 = (((-3446596) * i5) - 528416768) + (677943110 * i4) + (i8 * 1806788795) + ((-1806788795) * i7) + (1806788795 * i9) + ((-1810235392) * i2) + ((-154927104) * i6) + ((-131989504) * i) + ((-1876361216) * i11);
        int i13 = ((i5 * 1127137324) - 440746823) + (i4 * 1127135646) + (i8 * 839) + (i7 * (-839)) + (i9 * 839) + (i2 * 1127136485) + (i6 * 976419026) + (i * 1106960329) + (i11 * 279773184);
        switch (i12 + (i13 * i13 * (-1943076864))) {
            case 1:
                return ColorUtils(objArr);
            case 2:
                return ColorUtilsCompanion(objArr);
            case 3:
                return IsEnabledMessageCompanion(objArr);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return FlutterError(objArr);
            case 6:
                return Messages_gKt(objArr);
            case 7:
                return ToggleMessage(objArr);
            default:
                int i14 = 2 % 2;
                SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
                int i15 = WakelockPlusApiCodec + 103;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i15 % 128;
                int i16 = i15 % 2;
                return singleLiveEvent;
        }
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        BankTransferLobbyViewModel bankTransferLobbyViewModel = (BankTransferLobbyViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(bankTransferLobbyViewModel, th);
        int i4 = WakelockPlusApiCodec + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 43;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion3 = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) IsEnabledMessage(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion2, iIsEnabledMessageCompanion, new Object[0], 102437508, -102437506, iIsEnabledMessageCompanion3);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        BankTransferLobbyViewModel bankTransferLobbyViewModel = (BankTransferLobbyViewModel) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 83;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(bankTransferLobbyViewModel, zBooleanValue);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtils;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        BankTransferLobbyViewModel bankTransferLobbyViewModel = (BankTransferLobbyViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(bankTransferLobbyViewModel);
        }
        ColorUtils(bankTransferLobbyViewModel);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleLiveEvent ICustomTabsCallbackStubProxy() {
        int iIsEnabledMessageCompanion = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion3 = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
        return (SingleLiveEvent) IsEnabledMessage(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion2, iIsEnabledMessageCompanion, new Object[0], 49975872, -49975872, iIsEnabledMessageCompanion3);
    }

    private static final SingleLiveEvent CoroutineDebuggingKt() {
        int iIsEnabledMessageCompanion = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion3 = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
        return (SingleLiveEvent) IsEnabledMessage(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion2, iIsEnabledMessageCompanion, new Object[0], 102437508, -102437506, iIsEnabledMessageCompanion3);
    }

    private static final SingleLiveEvent _CREATION() {
        int iIsEnabledMessageCompanion = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion3 = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
        return (SingleLiveEvent) IsEnabledMessage(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion2, iIsEnabledMessageCompanion, new Object[0], 387224806, -387224802, iIsEnabledMessageCompanion3);
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int iIsEnabledMessageCompanion = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
        IsEnabledMessage(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, new Object[]{function1, obj}, -1458492578, 1458492585, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCodec + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 63 / 0;
        }
    }

    public static /* synthetic */ SingleLiveEvent ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Object[] objArr = new Object[0];
        int iIsEnabledMessageCompanion = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion3 = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion4 = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) IsEnabledMessage(iIsEnabledMessageCompanion4, iIsEnabledMessageCompanion2, iIsEnabledMessageCompanion, objArr, 387224806, -387224802, iIsEnabledMessageCompanion3);
        int i4 = WakelockPlusApiCodec + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(function1, obj);
        if (i3 == 0) {
            int i4 = 16 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 111;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ Unit FlutterError(BankTransferLobbyViewModel bankTransferLobbyViewModel, boolean z) {
        Object[] objArr = {bankTransferLobbyViewModel, Boolean.valueOf(z)};
        return (Unit) IsEnabledMessage(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), objArr, 1082515525, -1082515522, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(BankTransferLobbyViewModel bankTransferLobbyViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            return ToggleMessageCompanion(bankTransferLobbyViewModel);
        }
        ToggleMessageCompanion(bankTransferLobbyViewModel);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(BankTransferLobbyViewModel bankTransferLobbyViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(bankTransferLobbyViewModel);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 49 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ SingleLiveEvent ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventICustomTabsCallbackDefault = ICustomTabsCallbackDefault();
        int i4 = WakelockPlusApiCodec + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEventICustomTabsCallbackDefault;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
        IsEnabledMessage(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, new Object[]{function1, obj}, -1458492578, 1458492585, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
        int i4 = WakelockPlusApiCodec + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ SingleLiveEvent ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventICustomTabsServiceDefault = ICustomTabsServiceDefault();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventICustomTabsServiceDefault;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(BankTransferLobbyViewModel bankTransferLobbyViewModel, boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(bankTransferLobbyViewModel, z);
        int i4 = WakelockPlusApiCodec + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(BankTransferLobbyViewModel bankTransferLobbyViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(bankTransferLobbyViewModel, th);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return unitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessage() {
        int iIsEnabledMessageCompanion = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion3 = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
        return (SingleLiveEvent) IsEnabledMessage(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion2, iIsEnabledMessageCompanion, new Object[0], -1074222674, 1074222679, iIsEnabledMessageCompanion3);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(BankTransferLobbyViewModel bankTransferLobbyViewModel, Throwable th) {
        Object[] objArr = {bankTransferLobbyViewModel, th};
        return (Unit) IsEnabledMessage(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), objArr, 681283025, -681283019, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            ICustomTabsCallback_Parcel();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleLiveEvent singleLiveEventICustomTabsCallback_Parcel = ICustomTabsCallback_Parcel();
        int i3 = WakelockPlusApiCodec + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return singleLiveEventICustomTabsCallback_Parcel;
    }

    public static /* synthetic */ SingleLiveEvent FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            int iIsEnabledMessageCompanion = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
            int iIsEnabledMessageCompanion2 = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
            int iIsEnabledMessageCompanion3 = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
            return (SingleLiveEvent) IsEnabledMessage(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion2, iIsEnabledMessageCompanion, new Object[0], 49975872, -49975872, iIsEnabledMessageCompanion3);
        }
        int iIsEnabledMessageCompanion4 = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion5 = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion6 = FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion();
        int i3 = 68 / 0;
        return (SingleLiveEvent) IsEnabledMessage(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion5, iIsEnabledMessageCompanion4, new Object[0], 49975872, -49975872, iIsEnabledMessageCompanion6);
    }

    public static /* synthetic */ Unit FlutterError(BankTransferLobbyViewModel bankTransferLobbyViewModel) {
        Object[] objArr = {bankTransferLobbyViewModel};
        return (Unit) IsEnabledMessage(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), objArr, 516641838, -516641837, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
    }
}
