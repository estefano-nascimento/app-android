package br.com.xpinc.riskgenius.simulate.presentation;

import androidx.view.MutableLiveData;
import br.com.topaz.g0.f;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.riskgenius.resource.exception.RiskGeniusNotAuthorizedRequestException;
import br.com.xpinc.riskgenius.simulate.domain.ISimulateAnalytics;
import br.com.xpinc.riskgenius.simulate.domain.ISimulateInteractor;
import br.com.xpinc.riskgenius.simulate.domain.model.CardRiskContent;
import br.com.xpinc.riskgenius.simulate.domain.model.GeniusState;
import br.com.xpinc.riskgenius.simulate.domain.model.RequestSimulate;
import br.com.xpinc.riskgenius.simulate.domain.model.SimulateRiskContent;
import br.com.xpinc.riskgenius.simulate.domain.model.SimulateTextContent;
import br.com.xpinc.riskgenius.simulate.presentation.SimulateBottomSheetState;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.rxkotlin.DisposableKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0015\u0010\u0019J\u0019\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u0018\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u0010J\r\u0010\u001e\u001a\u00020\u000e¢\u0006\u0004\b\u001e\u0010\u0010J\r\u0010\u001f\u001a\u00020\u000e¢\u0006\u0004\b\u001f\u0010\u0010R\u0014\u0010!\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010 R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010 R\u0014\u0010\u0018\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010$R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020)0(8\u0001X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010*\u001a\u0004\b!\u0010+R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020,0(8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u001f\u0010*\u001a\u0004\b\u001a\u0010+R \u0010.\u001a\b\u0012\u0004\u0012\u00020-0(8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u001e\u0010*\u001a\u0004\b\"\u0010+R \u0010&\u001a\b\u0012\u0004\u0012\u00020-0(8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b%\u0010*\u001a\u0004\b\u0018\u0010+R \u0010\"\u001a\b\u0012\u0004\u0012\u00020-0(8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0015\u0010*\u001a\u0004\b%\u0010+R \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0(8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0014\u0010*\u001a\u0004\b&\u0010+R\"\u00103\u001a\u00020/8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u001a\u00100\u001a\u0004\b\u0015\u00101\"\u0004\b%\u00102R\"\u00104\u001a\b\u0012\u0004\u0012\u00020/0(8\u0001@\u0000X\u0081\f¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b.\u0010+"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/presentation/PortfolioRiskViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lbr/com/xpinc/riskgenius/simulate/domain/ISimulateInteractor;", "p2", "Lbr/com/xpinc/riskgenius/simulate/domain/ISimulateAnalytics;", "p3", "Lio/reactivex/Observable;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/RequestSimulate;", "p4", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/riskgenius/simulate/domain/ISimulateInteractor;Lbr/com/xpinc/riskgenius/simulate/domain/ISimulateAnalytics;Lio/reactivex/Observable;)V", "", "onCreate", "()V", "onResume", "onCleared", "Messages_gKt", "ArtificialStackFrames", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/riskgenius/simulate/domain/model/RequestSimulate;)V", "Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateRiskContent;", "ColorUtils", "(Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateRiskContent;)V", "ColorUtilsCompanion", "", "(Ljava/lang/String;)V", "WakelockPlusApiCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lio/reactivex/Scheduler;", "FlutterError", "ToggleMessage", "Lbr/com/xpinc/riskgenius/simulate/domain/ISimulateInteractor;", "Lbr/com/xpinc/riskgenius/simulate/domain/ISimulateAnalytics;", "IsEnabledMessage", "WakelockPlusApi", "Lio/reactivex/Observable;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/riskgenius/simulate/presentation/SimulateBottomSheetState;", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/CardRiskContent;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateTextContent;", "ToggleMessageCompanion", "", "Z", "()Z", "(Z)V", "WakelockPlusApiCodec", "WakelockPlusApiCompanioncodec2"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PortfolioRiskViewModel extends BaseViewModel {
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final MutableLiveData<String> WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ISimulateAnalytics IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private boolean WakelockPlusApiCodec;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableLiveData<SimulateBottomSheetState> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableLiveData<SimulateTextContent> WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<SimulateTextContent> ToggleMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final ISimulateInteractor ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private MutableLiveData<Boolean> WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Observable<RequestSimulate> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final MutableLiveData<SimulateTextContent> ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final MutableLiveData<CardRiskContent> Messages_gKt;

    public PortfolioRiskViewModel(Scheduler scheduler, Scheduler scheduler2, ISimulateInteractor iSimulateInteractor, ISimulateAnalytics iSimulateAnalytics, Observable<RequestSimulate> observable) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(iSimulateInteractor, "");
        Intrinsics.checkNotNullParameter(iSimulateAnalytics, "");
        Intrinsics.checkNotNullParameter(observable, "");
        this.FlutterError = scheduler;
        this.ColorUtilsCompanion = scheduler2;
        this.ColorUtils = iSimulateInteractor;
        this.IsEnabledMessage = iSimulateAnalytics;
        this.IsEnabledMessageCompanion = observable;
        this.WakelockPlusApiCompanion = new MutableLiveData<>();
        this.Messages_gKt = new MutableLiveData<>();
        this.ToggleMessageCompanion = new MutableLiveData<>();
        this.WakelockPlusApi = new MutableLiveData<>();
        this.ToggleMessage = new MutableLiveData<>();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new MutableLiveData<>();
        this.WakelockPlusApiCompanioncodec2 = new MutableLiveData<>();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 93;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        ArtificialStackFrames();
        int i4 = WakelockPlusApiCodec + 119;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 123;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            super.onResume();
            this.IsEnabledMessage.ColorUtilsCompanion();
            int i3 = WakelockPlusApiCompanioncodec2 + 47;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        super.onResume();
        this.IsEnabledMessage.ColorUtilsCompanion();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel, androidx.view.ViewModel
    public final void onCleared() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 15;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            super.onCleared();
            this.ColorUtils.ColorUtilsCompanion();
            int i3 = WakelockPlusApiCompanioncodec2 + 41;
            WakelockPlusApiCodec = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 86 / 0;
                return;
            }
            return;
        }
        super.onCleared();
        this.ColorUtils.ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 97;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 5;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        PortfolioRiskViewModel portfolioRiskViewModel = (PortfolioRiskViewModel) objArr[0];
        SimulateRiskContent simulateRiskContent = (SimulateRiskContent) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 15;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(portfolioRiskViewModel, "");
        Intrinsics.checkNotNull(simulateRiskContent);
        portfolioRiskViewModel.ColorUtils(simulateRiskContent);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCodec + 49;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 125;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 61;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit ToggleMessage(PortfolioRiskViewModel portfolioRiskViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 61;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(portfolioRiskViewModel, "");
            ISimulateAnalytics iSimulateAnalytics = portfolioRiskViewModel.IsEnabledMessage;
            Intrinsics.checkNotNull(th);
            iSimulateAnalytics.IsEnabledMessageCompanion(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(portfolioRiskViewModel, "");
        ISimulateAnalytics iSimulateAnalytics2 = portfolioRiskViewModel.IsEnabledMessage;
        Intrinsics.checkNotNull(th);
        iSimulateAnalytics2.IsEnabledMessageCompanion(th);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void Messages_gKt() {
        int i = 2 % 2;
        Maybe<SimulateRiskContent> maybeObserveOn = this.ColorUtils.ColorUtils().subscribeOn(this.FlutterError).observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskViewModel$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 65;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    return (Unit) PortfolioRiskViewModel.ColorUtils(-2013306729, new Object[]{this.FlutterError, (SimulateRiskContent) obj}, 2013306734, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super SimulateRiskContent> consumer = new Consumer() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 19;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                PortfolioRiskViewModel.WakelockPlusApiCompanion(function1, obj);
                int i5 = IsEnabledMessage + 47;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 93;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                PortfolioRiskViewModel portfolioRiskViewModel = this.FlutterError;
                Throwable th = (Throwable) obj;
                if (i4 == 0) {
                    return PortfolioRiskViewModel.FlutterError(portfolioRiskViewModel, th);
                }
                Unit unitFlutterError = PortfolioRiskViewModel.FlutterError(portfolioRiskViewModel, th);
                int i5 = 66 / 0;
                return unitFlutterError;
            }
        };
        Disposable disposableSubscribe = maybeObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskViewModel$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 75;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    PortfolioRiskViewModel.IsEnabledMessage(function12, obj);
                    int i4 = 55 / 0;
                } else {
                    PortfolioRiskViewModel.IsEnabledMessage(function12, obj);
                }
                int i5 = IsEnabledMessage + 95;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, getCompositeDisposable());
        int i2 = WakelockPlusApiCodec + 115;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 25;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanioncodec2 + 9;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit IsEnabledMessage(PortfolioRiskViewModel portfolioRiskViewModel, RequestSimulate requestSimulate) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 87;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(portfolioRiskViewModel, "");
            Intrinsics.checkNotNull(requestSimulate);
            portfolioRiskViewModel.IsEnabledMessageCompanion(requestSimulate);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(portfolioRiskViewModel, "");
        Intrinsics.checkNotNull(requestSimulate);
        portfolioRiskViewModel.IsEnabledMessageCompanion(requestSimulate);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 63;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCodec + 39;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 8 / 0;
        }
        return null;
    }

    private static final Unit IsEnabledMessage(PortfolioRiskViewModel portfolioRiskViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 75;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(portfolioRiskViewModel, "");
            ISimulateAnalytics iSimulateAnalytics = portfolioRiskViewModel.IsEnabledMessage;
            Intrinsics.checkNotNull(th);
            iSimulateAnalytics.IsEnabledMessageCompanion(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(portfolioRiskViewModel, "");
        ISimulateAnalytics iSimulateAnalytics2 = portfolioRiskViewModel.IsEnabledMessage;
        Intrinsics.checkNotNull(th);
        iSimulateAnalytics2.IsEnabledMessageCompanion(th);
        int i3 = 63 / 0;
        return Unit.INSTANCE;
    }

    private final void ArtificialStackFrames() {
        int i = 2 % 2;
        Observable<RequestSimulate> observable = this.IsEnabledMessageCompanion;
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskViewModel$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 65;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = PortfolioRiskViewModel.ColorUtilsCompanion(this.FlutterError, (RequestSimulate) obj);
                int i5 = IsEnabledMessageCompanion + 87;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        };
        Consumer<? super RequestSimulate> consumer = new Consumer() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskViewModel$$ExternalSyntheticLambda6
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 93;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    PortfolioRiskViewModel.ColorUtils(-1532376864, new Object[]{function1, obj}, 1532376866, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
                    throw null;
                }
                PortfolioRiskViewModel.ColorUtils(-1532376864, new Object[]{function1, obj}, 1532376866, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
                int i4 = IsEnabledMessage + 51;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskViewModel$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 69;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = PortfolioRiskViewModel.ColorUtils(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i5 = ColorUtilsCompanion + 75;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        };
        Disposable disposableSubscribe = observable.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskViewModel$$ExternalSyntheticLambda8
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 49;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                PortfolioRiskViewModel.ColorUtilsCompanion(function12, obj);
                if (i4 == 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, getCompositeDisposable());
        int i2 = WakelockPlusApiCompanioncodec2 + 39;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 67;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = 47 / 0;
        return null;
    }

    private static final Unit ColorUtils(PortfolioRiskViewModel portfolioRiskViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 101;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(portfolioRiskViewModel, "");
            portfolioRiskViewModel.WakelockPlusApiCompanion.setValue(SimulateBottomSheetState.Collapsed.INSTANCE);
            portfolioRiskViewModel.WakelockPlusApiCompanion.setValue(SimulateBottomSheetState.Loading.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(portfolioRiskViewModel, "");
        portfolioRiskViewModel.WakelockPlusApiCompanion.setValue(SimulateBottomSheetState.Collapsed.INSTANCE);
        portfolioRiskViewModel.WakelockPlusApiCompanion.setValue(SimulateBottomSheetState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final void IsEnabledMessage(PortfolioRiskViewModel portfolioRiskViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 27;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(portfolioRiskViewModel, "");
            portfolioRiskViewModel.WakelockPlusApiCompanion.setValue(SimulateBottomSheetState.Default.INSTANCE);
        } else {
            Intrinsics.checkNotNullParameter(portfolioRiskViewModel, "");
            portfolioRiskViewModel.WakelockPlusApiCompanion.setValue(SimulateBottomSheetState.Default.INSTANCE);
            throw null;
        }
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 23;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCodec + 105;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit ColorUtilsCompanion(PortfolioRiskViewModel portfolioRiskViewModel, SimulateRiskContent simulateRiskContent) {
        boolean z;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 111;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(portfolioRiskViewModel, "");
        portfolioRiskViewModel.WakelockPlusApiCodec = false;
        MutableLiveData<Boolean> mutableLiveData = portfolioRiskViewModel.WakelockPlusApiCompanioncodec2;
        if (simulateRiskContent.getState() == GeniusState.OK) {
            int i4 = WakelockPlusApiCodec + 41;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            z = true;
        } else {
            z = false;
        }
        mutableLiveData.setValue(Boolean.valueOf(z));
        Intrinsics.checkNotNull(simulateRiskContent);
        portfolioRiskViewModel.ColorUtilsCompanion(simulateRiskContent);
        portfolioRiskViewModel.ColorUtils(simulateRiskContent);
        ColorUtils(1696266432, new Object[]{portfolioRiskViewModel, simulateRiskContent}, -1696266429, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
        Unit unit = Unit.INSTANCE;
        int i6 = WakelockPlusApiCompanioncodec2 + 71;
        WakelockPlusApiCodec = i6 % 128;
        int i7 = i6 % 2;
        return unit;
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 91;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanioncodec2 + 43;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(PortfolioRiskViewModel portfolioRiskViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 105;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(portfolioRiskViewModel, "");
            ISimulateAnalytics iSimulateAnalytics = portfolioRiskViewModel.IsEnabledMessage;
            Intrinsics.checkNotNull(th);
            iSimulateAnalytics.IsEnabledMessageCompanion(th);
            boolean z = th instanceof RiskGeniusNotAuthorizedRequestException;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(portfolioRiskViewModel, "");
        ISimulateAnalytics iSimulateAnalytics2 = portfolioRiskViewModel.IsEnabledMessage;
        Intrinsics.checkNotNull(th);
        iSimulateAnalytics2.IsEnabledMessageCompanion(th);
        if (!(!(th instanceof RiskGeniusNotAuthorizedRequestException))) {
            portfolioRiskViewModel.WakelockPlusApiCompanion.setValue(SimulateBottomSheetState.SessionExpired.INSTANCE);
            int i3 = WakelockPlusApiCodec + 103;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 4 / 2;
            }
        }
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessageCompanion(RequestSimulate p0) {
        int i = 2 % 2;
        Single<SimulateRiskContent> singleObserveOn = this.ColorUtils.ColorUtils(p0).subscribeOn(this.FlutterError).observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskViewModel$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 89;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                PortfolioRiskViewModel portfolioRiskViewModel = this.IsEnabledMessageCompanion;
                if (i4 != 0) {
                    return PortfolioRiskViewModel.ColorUtilsCompanion(portfolioRiskViewModel);
                }
                PortfolioRiskViewModel.ColorUtilsCompanion(portfolioRiskViewModel);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<SimulateRiskContent> singleDoAfterTerminate = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskViewModel$$ExternalSyntheticLambda10
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 111;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                PortfolioRiskViewModel.IsEnabledMessageCompanion(function1, obj);
                int i5 = FlutterError + 17;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        }).doAfterTerminate(new Action() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskViewModel$$ExternalSyntheticLambda11
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 1;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                PortfolioRiskViewModel.IsEnabledMessageCompanion(this.ColorUtils);
                int i5 = FlutterError + 89;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskViewModel$$ExternalSyntheticLambda12
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessageCompanion;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 61;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    unitIsEnabledMessageCompanion = PortfolioRiskViewModel.IsEnabledMessageCompanion(this.IsEnabledMessage, (SimulateRiskContent) obj);
                    int i4 = 80 / 0;
                } else {
                    unitIsEnabledMessageCompanion = PortfolioRiskViewModel.IsEnabledMessageCompanion(this.IsEnabledMessage, (SimulateRiskContent) obj);
                }
                int i5 = ColorUtils + 57;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        Consumer<? super SimulateRiskContent> consumer = new Consumer() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskViewModel$$ExternalSyntheticLambda13
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 69;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                PortfolioRiskViewModel.ColorUtils(-755943142, new Object[]{function12, obj}, 755943142, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
                int i5 = ColorUtils + 75;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskViewModel$$ExternalSyntheticLambda14
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 27;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = PortfolioRiskViewModel.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i5 = ColorUtils + 51;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        };
        Disposable disposableSubscribe = singleDoAfterTerminate.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 89;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    PortfolioRiskViewModel.Messages_gKt(function13, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                PortfolioRiskViewModel.Messages_gKt(function13, obj);
                int i4 = IsEnabledMessage + 39;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, getCompositeDisposable());
        int i2 = WakelockPlusApiCodec + 11;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ColorUtils(SimulateRiskContent p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 87;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        this.Messages_gKt.setValue(p0.getCardRiskContent());
        this.WakelockPlusApi.setValue(p0.getAlert());
        this.ToggleMessageCompanion.setValue(p0.getTerm());
        this.ToggleMessage.setValue(p0.getDisclaimer());
        ColorUtils(p0.getCheckboxText());
        int i4 = WakelockPlusApiCompanioncodec2 + 29;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtilsCompanion(SimulateRiskContent p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 93;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.ColorUtils(p0.getWalletRiskState());
        int i4 = WakelockPlusApiCompanioncodec2 + 101;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        PortfolioRiskViewModel portfolioRiskViewModel = (PortfolioRiskViewModel) objArr[0];
        int i = 2 % 2;
        if (!((SimulateRiskContent) objArr[1]).getShouldOpenBottomSheet()) {
            return null;
        }
        int i2 = WakelockPlusApiCompanioncodec2 + 109;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        portfolioRiskViewModel.WakelockPlusApiCompanion.setValue(SimulateBottomSheetState.Expanded.INSTANCE);
        int i4 = WakelockPlusApiCompanioncodec2 + 19;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        int i5 = 4 % 4;
        return null;
    }

    private final void ColorUtils(String p0) {
        int i = 2 % 2;
        Object obj = null;
        if (p0 != null) {
            int i2 = WakelockPlusApiCompanioncodec2 + 119;
            WakelockPlusApiCodec = i2 % 128;
            if (i2 % 2 == 0) {
                this.WakelockPlusApiCompanion.setValue(SimulateBottomSheetState.TermRequired.INSTANCE);
                throw null;
            }
            this.WakelockPlusApiCompanion.setValue(SimulateBottomSheetState.TermRequired.INSTANCE);
        } else {
            this.WakelockPlusApiCompanion.setValue(SimulateBottomSheetState.TermNotRequired.INSTANCE);
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.setValue(p0);
        int i3 = WakelockPlusApiCompanioncodec2 + 31;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 119;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.IsEnabledMessageCompanion();
        int i4 = WakelockPlusApiCompanioncodec2 + 125;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 109;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.ColorUtils();
        int i4 = WakelockPlusApiCompanioncodec2 + 87;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 1;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            this.WakelockPlusApiCompanion.setValue(SimulateBottomSheetState.Loading.INSTANCE);
            return;
        }
        this.WakelockPlusApiCompanion.setValue(SimulateBottomSheetState.Loading.INSTANCE);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~((~i2) | i);
        int i8 = ~i3;
        int i9 = i7 | (~(i8 | i));
        int i10 = ~i;
        int i11 = ~(i10 | i8);
        int i12 = ~(i10 | i2);
        int i13 = (~(i8 | i2)) | i11 | i12;
        int i14 = (~(i3 | i10)) | i12;
        int i15 = i2 + i + i5 + (1039959776 * i4) + ((-2046201414) * i6);
        int i16 = i15 * i15;
        int i17 = ((357140864 * i2) - 8388608) + ((-1785926397) * i) + ((-2146011519) * i9) + (i13 * 2146011519) + (2146011519 * i14) + ((-1788870656) * i5) + ((-201326592) * i4) + ((-406847488) * i6) + (529399808 * i16);
        int i18 = ((i2 * 868240256) - 1765242424) + (i * 868238279) + (i9 * (-659)) + (i13 * 659) + (i14 * 659) + (i5 * 868239597) + (i4 * 817356128) + (i6 * 406493490) + (i16 * 645267456);
        switch (i17 + (i18 * i18 * 681705472)) {
            case 1:
                return ColorUtils(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return IsEnabledMessageCompanion(objArr);
            case 6:
                return WakelockPlusApi(objArr);
            case 7:
                return ToggleMessage(objArr);
            case 8:
                return WakelockPlusApiCompanion(objArr);
            case 9:
                PortfolioRiskViewModel portfolioRiskViewModel = (PortfolioRiskViewModel) objArr[0];
                int i19 = 2 % 2;
                int i20 = WakelockPlusApiCodec;
                int i21 = i20 + 3;
                WakelockPlusApiCompanioncodec2 = i21 % 128;
                int i22 = i21 % 2;
                MutableLiveData<String> mutableLiveData = portfolioRiskViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
                int i23 = i20 + 115;
                WakelockPlusApiCompanioncodec2 = i23 % 128;
                int i24 = i23 % 2;
                return mutableLiveData;
            default:
                Function1 function1 = (Function1) objArr[0];
                Object obj = objArr[1];
                int i25 = 2 % 2;
                int i26 = WakelockPlusApiCompanioncodec2 + 33;
                WakelockPlusApiCodec = i26 % 128;
                int i27 = i26 % 2;
                ToggleMessageCompanion(function1, obj);
                int i28 = WakelockPlusApiCompanioncodec2 + 55;
                WakelockPlusApiCodec = i28 % 128;
                int i29 = i28 % 2;
                return null;
        }
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        PortfolioRiskViewModel portfolioRiskViewModel = (PortfolioRiskViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 123;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<CardRiskContent> mutableLiveData = portfolioRiskViewModel.Messages_gKt;
        if (i4 != 0) {
            int i5 = 5 / 0;
        }
        int i6 = i2 + 113;
        WakelockPlusApiCompanioncodec2 = i6 % 128;
        if (i6 % 2 == 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        PortfolioRiskViewModel portfolioRiskViewModel = (PortfolioRiskViewModel) objArr[0];
        SimulateRiskContent simulateRiskContent = (SimulateRiskContent) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 1;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unit = (Unit) ColorUtils(-1576518492, new Object[]{portfolioRiskViewModel, simulateRiskContent}, 1576518500, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
        int i3 = WakelockPlusApiCodec + 49;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 33 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        PortfolioRiskViewModel portfolioRiskViewModel = (PortfolioRiskViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 111;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<SimulateTextContent> mutableLiveData = portfolioRiskViewModel.WakelockPlusApi;
        if (i4 == 0) {
            int i5 = 29 / 0;
        }
        int i6 = i2 + 19;
        WakelockPlusApiCodec = i6 % 128;
        if (i6 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 59;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 11;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    public final void IsEnabledMessage(boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 119;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        int i4 = i2 % 2;
        this.WakelockPlusApiCodec = z;
        int i5 = i3 + 37;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final MutableLiveData<Boolean> ToggleMessageCompanion() {
        MutableLiveData<Boolean> mutableLiveData;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 41;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            mutableLiveData = this.WakelockPlusApiCompanioncodec2;
            int i4 = 97 / 0;
        } else {
            mutableLiveData = this.WakelockPlusApiCompanioncodec2;
        }
        int i5 = i2 + 97;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<String> WakelockPlusApi() {
        return (MutableLiveData) ColorUtils(1489809222, new Object[]{this}, -1489809213, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
    }

    public final MutableLiveData<SimulateTextContent> ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 51;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        int i4 = i2 % 2;
        MutableLiveData<SimulateTextContent> mutableLiveData = this.ToggleMessageCompanion;
        int i5 = i3 + 3;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 24 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<CardRiskContent> ColorUtilsCompanion() {
        return (MutableLiveData) ColorUtils(2067751595, new Object[]{this}, -2067751588, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
    }

    public final boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 77;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return this.WakelockPlusApiCodec;
        }
        throw null;
    }

    public final MutableLiveData<SimulateTextContent> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 53;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        int i4 = i2 % 2;
        MutableLiveData<SimulateTextContent> mutableLiveData = this.ToggleMessage;
        int i5 = i3 + 17;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<SimulateBottomSheetState> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 111;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        MutableLiveData<SimulateBottomSheetState> mutableLiveData = this.WakelockPlusApiCompanion;
        int i4 = i3 + 21;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveData;
        }
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<SimulateTextContent> ColorUtils() {
        return (MutableLiveData) ColorUtils(-1332070554, new Object[]{this}, 1332070558, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
    }

    private static final Unit IsEnabledMessage(PortfolioRiskViewModel portfolioRiskViewModel, SimulateRiskContent simulateRiskContent) {
        return (Unit) ColorUtils(-1576518492, new Object[]{portfolioRiskViewModel, simulateRiskContent}, 1576518500, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
    }

    private static final void ArtificialStackFrames(Function1 function1, Object obj) {
        ColorUtils(1442500381, new Object[]{function1, obj}, -1442500380, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
    }

    private final void IsEnabledMessageCompanion(SimulateRiskContent p0) {
        ColorUtils(1696266432, new Object[]{this, p0}, -1696266429, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        ColorUtils(-1958150926, new Object[]{function1, obj}, 1958150932, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(PortfolioRiskViewModel portfolioRiskViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 31;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(portfolioRiskViewModel);
        }
        ColorUtils(portfolioRiskViewModel);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(PortfolioRiskViewModel portfolioRiskViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 37;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(portfolioRiskViewModel, th);
        int i4 = WakelockPlusApiCompanioncodec2 + 97;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return unitToggleMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 77;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        int i4 = WakelockPlusApiCodec + 69;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(PortfolioRiskViewModel portfolioRiskViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 111;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(portfolioRiskViewModel, th);
        int i4 = WakelockPlusApiCodec + 45;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 73;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(function1, obj);
        if (i3 != 0) {
            int i4 = 22 / 0;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(PortfolioRiskViewModel portfolioRiskViewModel, RequestSimulate requestSimulate) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 103;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(portfolioRiskViewModel, requestSimulate);
        int i4 = WakelockPlusApiCodec + 43;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 19;
        WakelockPlusApiCodec = i2 % 128;
        Object[] objArr = new Object[2];
        if (i2 % 2 == 0) {
            objArr[0] = function1;
            objArr[1] = obj;
            ColorUtils(-1958150926, objArr, 1958150932, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
            int i3 = 42 / 0;
        } else {
            objArr[0] = function1;
            objArr[1] = obj;
            ColorUtils(-1958150926, objArr, 1958150932, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 21;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 68 / 0;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(PortfolioRiskViewModel portfolioRiskViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 55;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(portfolioRiskViewModel, th);
        }
        IsEnabledMessageCompanion(portfolioRiskViewModel, th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 69;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanioncodec2(function1, obj);
        int i4 = WakelockPlusApiCodec + 107;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 89;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(1442500381, new Object[]{function1, obj}, -1442500380, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
        int i4 = WakelockPlusApiCompanioncodec2 + 69;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(PortfolioRiskViewModel portfolioRiskViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 5;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(portfolioRiskViewModel);
        int i4 = WakelockPlusApiCompanioncodec2 + 27;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(PortfolioRiskViewModel portfolioRiskViewModel, SimulateRiskContent simulateRiskContent) {
        return (Unit) ColorUtils(-2013306729, new Object[]{portfolioRiskViewModel, simulateRiskContent}, 2013306734, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(PortfolioRiskViewModel portfolioRiskViewModel, SimulateRiskContent simulateRiskContent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 47;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(portfolioRiskViewModel, simulateRiskContent);
        int i4 = WakelockPlusApiCodec + 33;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }
}
