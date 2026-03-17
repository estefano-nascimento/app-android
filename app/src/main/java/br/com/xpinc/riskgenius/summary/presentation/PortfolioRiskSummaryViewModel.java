package br.com.xpinc.riskgenius.summary.presentation;

import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.riskgenius.simulate.domain.model.CardRiskContent;
import br.com.xpinc.riskgenius.summary.domain.GetSummaryUseCase;
import com.appsamurai.storyly.storylypresenter.cart.sheet.d;
import com.xpinc.soma.view.StateComponent;
import io.reactivex.Maybe;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.rxkotlin.DisposableKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\u000e\u0010\u0015R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00160\u00128\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\u0010\u0010\u0015"}, d2 = {"Lbr/com/xpinc/riskgenius/summary/presentation/PortfolioRiskSummaryViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/riskgenius/summary/domain/GetSummaryUseCase;", "p0", "Lio/reactivex/Scheduler;", "p1", "p2", "<init>", "(Lbr/com/xpinc/riskgenius/summary/domain/GetSummaryUseCase;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "IsEnabledMessage", "()V", "ColorUtilsCompanion", "Lbr/com/xpinc/riskgenius/summary/domain/GetSummaryUseCase;", "FlutterError", "Lio/reactivex/Scheduler;", "ColorUtils", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/CardRiskContent;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lcom/xpinc/soma/view/StateComponent$State;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PortfolioRiskSummaryViewModel extends BaseViewModel {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final GetSummaryUseCase FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SingleLiveEvent<StateComponent.State> ColorUtils;
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SingleLiveEvent<CardRiskContent> ColorUtilsCompanion;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i2;
        int i9 = ~((~i5) | i8);
        int i10 = i5 | i8;
        int i11 = i2 + i4 + i6 + ((-189913888) * i3) + ((-1809372279) * i);
        int i12 = i11 * i11;
        int i13 = (((-554582804) * i2) - 1671495680) + (10634006 * i4) + (i7 * 282608405) + (282608405 * i9) + ((-282608405) * i10) + ((-271974400) * i6) + (952107008 * i3) + (1092222976 * i) + ((-70844416) * i12);
        int i14 = (i2 * 986545540) + 223666697 + (i4 * 986543778) + (i7 * (-881)) + (i9 * (-881)) + (i10 * 881) + (i6 * 986544659) + (i3 * 1843362976) + (i * (-1872984789)) + (i12 * (-2050686976));
        return i13 + ((i14 * i14) * 1179713536) != 1 ? ColorUtilsCompanion(objArr) : ColorUtils(objArr);
    }

    public PortfolioRiskSummaryViewModel(GetSummaryUseCase getSummaryUseCase, Scheduler scheduler, Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(getSummaryUseCase, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.FlutterError = getSummaryUseCase;
        this.IsEnabledMessage = scheduler;
        this.IsEnabledMessageCompanion = scheduler2;
        this.ColorUtilsCompanion = new SingleLiveEvent<>();
        this.ColorUtils = new SingleLiveEvent<>();
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 99;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 9 / 0;
        }
    }

    private static final Unit IsEnabledMessageCompanion(PortfolioRiskSummaryViewModel portfolioRiskSummaryViewModel, CardRiskContent cardRiskContent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 61;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(portfolioRiskSummaryViewModel, "");
            portfolioRiskSummaryViewModel.ColorUtilsCompanion.setValue(cardRiskContent);
            portfolioRiskSummaryViewModel.ColorUtils.setValue(StateComponent.State.ColorUtilsCompanion);
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(portfolioRiskSummaryViewModel, "");
        portfolioRiskSummaryViewModel.ColorUtilsCompanion.setValue(cardRiskContent);
        portfolioRiskSummaryViewModel.ColorUtils.setValue(StateComponent.State.ColorUtilsCompanion);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessageCompanion + 57;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = 40 / 0;
        return null;
    }

    private static final Unit FlutterError(PortfolioRiskSummaryViewModel portfolioRiskSummaryViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 63;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(portfolioRiskSummaryViewModel, "");
            portfolioRiskSummaryViewModel.ColorUtils.setValue(StateComponent.State.IsEnabledMessageCompanion);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(portfolioRiskSummaryViewModel, "");
        portfolioRiskSummaryViewModel.ColorUtils.setValue(StateComponent.State.IsEnabledMessageCompanion);
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApi + 39;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 20 / 0;
        }
        return unit2;
    }

    private static final void ColorUtilsCompanion(PortfolioRiskSummaryViewModel portfolioRiskSummaryViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 35;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(portfolioRiskSummaryViewModel, "");
        portfolioRiskSummaryViewModel.ColorUtils.setValue(StateComponent.State.IsEnabledMessageCompanion);
        int i4 = ToggleMessageCompanion + 57;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        Maybe<CardRiskContent> maybeObserveOn = this.FlutterError.IsEnabledMessage().subscribeOn(this.IsEnabledMessage).observeOn(this.IsEnabledMessageCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.riskgenius.summary.presentation.PortfolioRiskSummaryViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 89;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = PortfolioRiskSummaryViewModel.FlutterError(this.ColorUtils, (CardRiskContent) obj);
                int i5 = ColorUtilsCompanion + 25;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        };
        Consumer<? super CardRiskContent> consumer = new Consumer() { // from class: br.com.xpinc.riskgenius.summary.presentation.PortfolioRiskSummaryViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 67;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    PortfolioRiskSummaryViewModel.FlutterError(d.g.ColorUtils(), 2135525995, d.g.ColorUtils(), new Object[]{function1, obj}, -2135525994, d.g.ColorUtils(), d.g.ColorUtils());
                    return;
                }
                PortfolioRiskSummaryViewModel.FlutterError(d.g.ColorUtils(), 2135525995, d.g.ColorUtils(), new Object[]{function1, obj}, -2135525994, d.g.ColorUtils(), d.g.ColorUtils());
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.riskgenius.summary.presentation.PortfolioRiskSummaryViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 125;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = PortfolioRiskSummaryViewModel.IsEnabledMessageCompanion(this.ColorUtils);
                int i5 = IsEnabledMessageCompanion + 125;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        Disposable disposableSubscribe = maybeObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.riskgenius.summary.presentation.PortfolioRiskSummaryViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 95;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    PortfolioRiskSummaryViewModel.ColorUtils(function12, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                PortfolioRiskSummaryViewModel.ColorUtils(function12, obj);
                int i4 = IsEnabledMessageCompanion + 29;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        }, new Action() { // from class: br.com.xpinc.riskgenius.summary.presentation.PortfolioRiskSummaryViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 87;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                PortfolioRiskSummaryViewModel.ColorUtils(this.IsEnabledMessage);
                int i5 = ColorUtilsCompanion + 29;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, getCompositeDisposable());
        int i2 = WakelockPlusApi + 95;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 45;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 != 0) {
            return null;
        }
        int i4 = 13 / 0;
        return null;
    }

    public final SingleLiveEvent<StateComponent.State> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 77;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<StateComponent.State> singleLiveEvent = this.ColorUtils;
        if (i3 != 0) {
            int i4 = 15 / 0;
        }
        return singleLiveEvent;
    }

    public final SingleLiveEvent<CardRiskContent> FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        SingleLiveEvent<CardRiskContent> singleLiveEvent = this.ColorUtilsCompanion;
        int i5 = i3 + 13;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int iColorUtils = d.g.ColorUtils();
        int iColorUtils2 = d.g.ColorUtils();
        FlutterError(d.g.ColorUtils(), -1486684091, d.g.ColorUtils(), new Object[]{function1, obj}, 1486684091, iColorUtils, iColorUtils2);
    }

    public static /* synthetic */ Unit FlutterError(PortfolioRiskSummaryViewModel portfolioRiskSummaryViewModel, CardRiskContent cardRiskContent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(portfolioRiskSummaryViewModel, cardRiskContent);
        int i4 = ToggleMessageCompanion + 85;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 66 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void ColorUtils(PortfolioRiskSummaryViewModel portfolioRiskSummaryViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(portfolioRiskSummaryViewModel);
        int i4 = WakelockPlusApi + 21;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(PortfolioRiskSummaryViewModel portfolioRiskSummaryViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(portfolioRiskSummaryViewModel);
        }
        FlutterError(portfolioRiskSummaryViewModel);
        throw null;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            int iColorUtils = d.g.ColorUtils();
            int iColorUtils2 = d.g.ColorUtils();
            FlutterError(d.g.ColorUtils(), -1486684091, d.g.ColorUtils(), new Object[]{function1, obj}, 1486684091, iColorUtils, iColorUtils2);
            return;
        }
        int iColorUtils3 = d.g.ColorUtils();
        int iColorUtils4 = d.g.ColorUtils();
        FlutterError(d.g.ColorUtils(), -1486684091, d.g.ColorUtils(), new Object[]{function1, obj}, 1486684091, iColorUtils3, iColorUtils4);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int iColorUtils = d.g.ColorUtils();
        int iColorUtils2 = d.g.ColorUtils();
        FlutterError(d.g.ColorUtils(), 2135525995, d.g.ColorUtils(), new Object[]{function1, obj}, -2135525994, iColorUtils, iColorUtils2);
    }
}
