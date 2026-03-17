package br.com.xpinc.riskgenius.summary.presentation;

import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.riskgenius.simulate.domain.model.CardRiskContent;
import br.com.xpinc.riskgenius.summary.domain.GetSummaryUseCase;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import com.xpinc.soma.view.StateComponent;
import io.reactivex.Maybe;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.rxkotlin.DisposableKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$1;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\f\u0010\u0015R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00128\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015"}, d2 = {"Lbr/com/xpinc/riskgenius/summary/presentation/PortfolioRiskSummaryWidgetViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/riskgenius/summary/domain/GetSummaryUseCase;", "p0", "Lio/reactivex/Scheduler;", "p1", "p2", "<init>", "(Lbr/com/xpinc/riskgenius/summary/domain/GetSummaryUseCase;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "onCreate", "()V", "ColorUtilsCompanion", "Lbr/com/xpinc/riskgenius/summary/domain/GetSummaryUseCase;", "IsEnabledMessageCompanion", "IsEnabledMessage", "Lio/reactivex/Scheduler;", "FlutterError", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/CardRiskContent;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lcom/xpinc/soma/view/StateComponent$State;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PortfolioRiskSummaryWidgetViewModel extends BaseViewModel {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    private final SingleLiveEvent<StateComponent.State> ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final GetSummaryUseCase IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SingleLiveEvent<CardRiskContent> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~(i | i3);
        int i8 = (~i5) | (~i3);
        int i9 = (~i8) | i;
        int i10 = (~(i3 | i5)) | (~((~i) | i5)) | (~(i8 | i));
        int i11 = i5 + i + i4 + ((-101282902) * i2) + ((-829309908) * i6);
        int i12 = i11 * i11;
        int i13 = ((i5 * 42798203) - 224002048) + (42798203 * i) + ((-1233194106) * i7) + (1828579084 * i9) + (1233194106 * i10) + ((-1190395904) * i4) + (1710751744 * i2) + ((-1643118592) * i6) + ((-1134166016) * i12);
        int i14 = (i5 * 1745018779) + 1790267665 + (i * 1745018779) + (i7 * (-58)) + (i9 * PaymentManager.ERROR_SPAY_RESET) + (i10 * 58) + (i4 * 1745018721) + (i2 * (-1587019414)) + (i6 * (-1871011668)) + (i12 * 1017511936);
        return i13 + ((i14 * i14) * (-1139146752)) != 1 ? IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr);
    }

    @Inject
    public PortfolioRiskSummaryWidgetViewModel(GetSummaryUseCase getSummaryUseCase, Scheduler scheduler, Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(getSummaryUseCase, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.IsEnabledMessageCompanion = getSummaryUseCase;
        this.FlutterError = scheduler;
        this.IsEnabledMessage = scheduler2;
        this.ColorUtilsCompanion = new SingleLiveEvent<>();
        this.ColorUtils = new SingleLiveEvent<>();
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 11;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtilsCompanion(PortfolioRiskSummaryWidgetViewModel portfolioRiskSummaryWidgetViewModel, CardRiskContent cardRiskContent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 61;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(portfolioRiskSummaryWidgetViewModel, "");
            portfolioRiskSummaryWidgetViewModel.ColorUtilsCompanion.setValue(cardRiskContent);
            portfolioRiskSummaryWidgetViewModel.ColorUtils.setValue(StateComponent.State.ColorUtilsCompanion);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(portfolioRiskSummaryWidgetViewModel, "");
        portfolioRiskSummaryWidgetViewModel.ColorUtilsCompanion.setValue(cardRiskContent);
        portfolioRiskSummaryWidgetViewModel.ColorUtils.setValue(StateComponent.State.ColorUtilsCompanion);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 76 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ToggleMessage + 93;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtilsCompanion(PortfolioRiskSummaryWidgetViewModel portfolioRiskSummaryWidgetViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(portfolioRiskSummaryWidgetViewModel, "");
            portfolioRiskSummaryWidgetViewModel.ColorUtils.setValue(StateComponent.State.IsEnabledMessageCompanion);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(portfolioRiskSummaryWidgetViewModel, "");
        portfolioRiskSummaryWidgetViewModel.ColorUtils.setValue(StateComponent.State.IsEnabledMessageCompanion);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void FlutterError(PortfolioRiskSummaryWidgetViewModel portfolioRiskSummaryWidgetViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 101;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(portfolioRiskSummaryWidgetViewModel, "");
        portfolioRiskSummaryWidgetViewModel.ColorUtils.setValue(StateComponent.State.IsEnabledMessageCompanion);
        int i4 = WakelockPlusApi + 73;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        Maybe<CardRiskContent> maybeObserveOn = this.IsEnabledMessageCompanion.IsEnabledMessage().subscribeOn(this.FlutterError).observeOn(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.riskgenius.summary.presentation.PortfolioRiskSummaryWidgetViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 5;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                PortfolioRiskSummaryWidgetViewModel portfolioRiskSummaryWidgetViewModel = this.IsEnabledMessageCompanion;
                CardRiskContent cardRiskContent = (CardRiskContent) obj;
                if (i4 != 0) {
                    return PortfolioRiskSummaryWidgetViewModel.FlutterError(portfolioRiskSummaryWidgetViewModel, cardRiskContent);
                }
                PortfolioRiskSummaryWidgetViewModel.FlutterError(portfolioRiskSummaryWidgetViewModel, cardRiskContent);
                throw null;
            }
        };
        Consumer<? super CardRiskContent> consumer = new Consumer() { // from class: br.com.xpinc.riskgenius.summary.presentation.PortfolioRiskSummaryWidgetViewModel$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 77;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                PortfolioRiskSummaryWidgetViewModel.IsEnabledMessageCompanion(816920593, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), -816920592, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), new Object[]{function1, obj});
                int i5 = ColorUtilsCompanion + 55;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.riskgenius.summary.presentation.PortfolioRiskSummaryWidgetViewModel$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 13;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = PortfolioRiskSummaryWidgetViewModel.IsEnabledMessage(this.ColorUtils);
                int i5 = FlutterError + 13;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessage;
                }
                throw null;
            }
        };
        Disposable disposableSubscribe = maybeObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.riskgenius.summary.presentation.PortfolioRiskSummaryWidgetViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 47;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                PortfolioRiskSummaryWidgetViewModel.IsEnabledMessageCompanion(-1263131075, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), 1263131075, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), new Object[]{function12, obj});
                int i5 = ColorUtils + 99;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }, new Action() { // from class: br.com.xpinc.riskgenius.summary.presentation.PortfolioRiskSummaryWidgetViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 91;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    PortfolioRiskSummaryWidgetViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
                    int i4 = 18 / 0;
                } else {
                    PortfolioRiskSummaryWidgetViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
                }
                int i5 = IsEnabledMessage + 109;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, getCompositeDisposable());
        int i2 = WakelockPlusApi + 89;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        int i4 = WakelockPlusApi + 75;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 13 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = ToggleMessage + 115;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final SingleLiveEvent<StateComponent.State> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 111;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        SingleLiveEvent<StateComponent.State> singleLiveEvent = this.ColorUtils;
        int i5 = i2 + 23;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<CardRiskContent> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 21;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        SingleLiveEvent<CardRiskContent> singleLiveEvent = this.ColorUtilsCompanion;
        int i5 = i2 + 53;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return singleLiveEvent;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(PortfolioRiskSummaryWidgetViewModel portfolioRiskSummaryWidgetViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 81;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(portfolioRiskSummaryWidgetViewModel);
        int i4 = ToggleMessage + 3;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(PortfolioRiskSummaryWidgetViewModel portfolioRiskSummaryWidgetViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(portfolioRiskSummaryWidgetViewModel);
        }
        ColorUtilsCompanion(portfolioRiskSummaryWidgetViewModel);
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(PortfolioRiskSummaryWidgetViewModel portfolioRiskSummaryWidgetViewModel, CardRiskContent cardRiskContent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 11;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(portfolioRiskSummaryWidgetViewModel, cardRiskContent);
        if (i3 == 0) {
            int i4 = 20 / 0;
        }
        return unitColorUtilsCompanion;
    }
}
