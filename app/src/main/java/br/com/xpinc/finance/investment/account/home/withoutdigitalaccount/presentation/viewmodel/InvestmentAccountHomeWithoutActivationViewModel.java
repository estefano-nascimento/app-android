package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel;

import br.com.topaz.g0.f;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.analytics.IInvestmentAccountHomeWithoutActivationAnalytics;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.IInvestmentAccountHomeWithoutActivationInteractor;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeAction;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutItem;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutType;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.state.InvestmentAccountHomeWithoutActivationIntent;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.state.InvestmentAccountHomeWithoutActivationState;
import br.com.xpinc.finance.navigations.deeplinks.faq.NeedHelpFaqDeeplink;
import br.com.xpinc.finance.navigations.model.settings.ToInvestmentAccountSettingsNavDirection;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.mvp.R;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.Functions;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 32\u00020\u0001:\u00013B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u00020\u00122\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00102\u0006\u0010\u0003\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00180\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0019J\u0017\u0010\u0013\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u0013\u0010\u001cJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\"R\u0014\u0010\u001d\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010%R\u0014\u0010)\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R!\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00180\u00108GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001e\u0010\u0019R\u001e\u0010-\u001a\f\u0012\b\u0012\u0006*\u00020\u00110\u00110+8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010,R \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110.8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b&\u0010/R&\u0010#\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u0018008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b-\u00102"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/viewmodel/InvestmentAccountHomeWithoutActivationViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/interactor/IInvestmentAccountHomeWithoutActivationInteractor;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p1", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/analytics/IInvestmentAccountHomeWithoutActivationAnalytics;", "p2", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/viewmodel/IInvestmentAccountHomeWithoutActivationUIModel;", "p3", "", "p4", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "p5", "<init>", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/interactor/IInvestmentAccountHomeWithoutActivationInteractor;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/analytics/IInvestmentAccountHomeWithoutActivationAnalytics;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/viewmodel/IInvestmentAccountHomeWithoutActivationUIModel;Ljava/lang/String;Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;)V", "Lio/reactivex/Observable;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent;", "", "ColorUtils", "(Lio/reactivex/Observable;)V", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent;)Lio/reactivex/Observable;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationState;", "()Lio/reactivex/Observable;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutItem;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$NavigateAction;", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutItem;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$NavigateAction;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/interactor/IInvestmentAccountHomeWithoutActivationInteractor;", "WakelockPlusApi", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/analytics/IInvestmentAccountHomeWithoutActivationAnalytics;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/viewmodel/IInvestmentAccountHomeWithoutActivationUIModel;", "Ljava/lang/String;", "FlutterError", "Messages_gKt", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "ToggleMessage", "Lkotlin/Lazy;", "Lio/reactivex/subjects/PublishSubject;", "Lio/reactivex/subjects/PublishSubject;", "ToggleMessageCompanion", "Lio/reactivex/ObservableTransformer;", "Lio/reactivex/ObservableTransformer;", "Lio/reactivex/functions/BiFunction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult;", "Lio/reactivex/functions/BiFunction;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountHomeWithoutActivationViewModel extends BaseViewModel {
    private static int ArtificialStackFrames = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final PublishSubject<InvestmentAccountHomeWithoutActivationIntent> ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ObservableTransformer<InvestmentAccountHomeWithoutActivationIntent, InvestmentAccountHomeWithoutActivationIntent> WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IInvestmentAccountHomeWithoutActivationAnalytics ColorUtils;
    private final IInvestmentAccountHomeWithoutActivationInteractor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final IRunningAppStrategy ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Lazy Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final BiFunction<InvestmentAccountHomeWithoutActivationState, InvestmentHomeResult, InvestmentAccountHomeWithoutActivationState> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final SchedulerFacade IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final IInvestmentAccountHomeWithoutActivationUIModel ColorUtilsCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i2;
        int i9 = ~(i7 | i8);
        int i10 = i4 | i9;
        int i11 = (~(i7 | i4)) | i9 | (~(i8 | i4));
        int i12 = ~((~i4) | i3 | i2);
        int i13 = i3 + i2 + i5 + ((-2027816600) * i6) + ((-1234684791) * i);
        int i14 = i13 * i13;
        int i15 = (i3 * (-132237830)) + 1711013888 + ((-132237830) * i2) + (i10 * 228444679) + (228444679 * i11) + ((-228444679) * i12) + (96206848 * i5) + (811597824 * i6) + (1100742656 * i) + (1751056384 * i14);
        int i16 = ((i3 * 572746074) - 905264446) + (i2 * 572746074) + (i10 * (-489)) + (i11 * (-489)) + (i12 * 489) + (i5 * 572745585) + (i6 * 982511336) + (i * (-774025351)) + (i14 * 1257177088);
        switch (i15 + (i16 * i16 * 1874919424)) {
            case 1:
                return ColorUtils(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return IsEnabledMessageCompanion(objArr);
            case 4:
                return ColorUtilsCompanion(objArr);
            case 5:
                return WakelockPlusApi(objArr);
            case 6:
                return ToggleMessageCompanion(objArr);
            case 7:
                return ToggleMessage(objArr);
            default:
                return IsEnabledMessage(objArr);
        }
    }

    public static final /* synthetic */ Observable IsEnabledMessageCompanion(InvestmentAccountHomeWithoutActivationViewModel investmentAccountHomeWithoutActivationViewModel, InvestmentAccountHomeWithoutActivationIntent investmentAccountHomeWithoutActivationIntent) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 15;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return investmentAccountHomeWithoutActivationViewModel.IsEnabledMessage(investmentAccountHomeWithoutActivationIntent);
        }
        investmentAccountHomeWithoutActivationViewModel.IsEnabledMessage(investmentAccountHomeWithoutActivationIntent);
        throw null;
    }

    @Inject
    public InvestmentAccountHomeWithoutActivationViewModel(IInvestmentAccountHomeWithoutActivationInteractor iInvestmentAccountHomeWithoutActivationInteractor, SchedulerFacade schedulerFacade, IInvestmentAccountHomeWithoutActivationAnalytics iInvestmentAccountHomeWithoutActivationAnalytics, IInvestmentAccountHomeWithoutActivationUIModel iInvestmentAccountHomeWithoutActivationUIModel, String str, IRunningAppStrategy iRunningAppStrategy) {
        Intrinsics.checkNotNullParameter(iInvestmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(iInvestmentAccountHomeWithoutActivationAnalytics, "");
        Intrinsics.checkNotNullParameter(iInvestmentAccountHomeWithoutActivationUIModel, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(iRunningAppStrategy, "");
        this.IsEnabledMessageCompanion = iInvestmentAccountHomeWithoutActivationInteractor;
        this.IsEnabledMessage = schedulerFacade;
        this.ColorUtils = iInvestmentAccountHomeWithoutActivationAnalytics;
        this.ColorUtilsCompanion = iInvestmentAccountHomeWithoutActivationUIModel;
        this.FlutterError = str;
        this.ToggleMessage = iRunningAppStrategy;
        this.Messages_gKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.InvestmentAccountHomeWithoutActivationViewModel$$ExternalSyntheticLambda15
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 101;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                InvestmentAccountHomeWithoutActivationViewModel investmentAccountHomeWithoutActivationViewModel = this.IsEnabledMessage;
                if (i3 != 0) {
                    return InvestmentAccountHomeWithoutActivationViewModel.IsEnabledMessage(investmentAccountHomeWithoutActivationViewModel);
                }
                InvestmentAccountHomeWithoutActivationViewModel.IsEnabledMessage(investmentAccountHomeWithoutActivationViewModel);
                throw null;
            }
        });
        PublishSubject<InvestmentAccountHomeWithoutActivationIntent> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
        this.ToggleMessageCompanion = publishSubjectIsEnabledMessage;
        this.WakelockPlusApi = new ObservableTransformer() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.InvestmentAccountHomeWithoutActivationViewModel$$ExternalSyntheticLambda16
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.ObservableTransformer
            public final ObservableSource apply(Observable observable) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 105;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    return InvestmentAccountHomeWithoutActivationViewModel.ColorUtilsCompanion(observable);
                }
                InvestmentAccountHomeWithoutActivationViewModel.ColorUtilsCompanion(observable);
                throw null;
            }
        };
        this.WakelockPlusApiCompanion = new BiFunction() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.InvestmentAccountHomeWithoutActivationViewModel$$ExternalSyntheticLambda17
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 83;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationStateFlutterError = InvestmentAccountHomeWithoutActivationViewModel.FlutterError(this.FlutterError, (InvestmentAccountHomeWithoutActivationState) obj, (InvestmentHomeResult) obj2);
                int i4 = IsEnabledMessageCompanion + 17;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return investmentAccountHomeWithoutActivationStateFlutterError;
                }
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        };
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/viewmodel/InvestmentAccountHomeWithoutActivationViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final Observable ToggleMessage(InvestmentAccountHomeWithoutActivationViewModel investmentAccountHomeWithoutActivationViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 121;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationViewModel, "");
            return investmentAccountHomeWithoutActivationViewModel.ColorUtilsCompanion();
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationViewModel, "");
        int i3 = 9 / 0;
        return investmentAccountHomeWithoutActivationViewModel.ColorUtilsCompanion();
    }

    public final Observable<InvestmentAccountHomeWithoutActivationState> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 1;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        Observable<InvestmentAccountHomeWithoutActivationState> observable = (Observable) this.Messages_gKt.getValue();
        int i3 = WakelockPlusApiCompanioncodec2 + 119;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            return observable;
        }
        throw null;
    }

    private static final ObservableSource IsEnabledMessageCompanion(Observable observable) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(observable, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.InvestmentAccountHomeWithoutActivationViewModel$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 73;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                ObservableSource observableSource = (ObservableSource) InvestmentAccountHomeWithoutActivationViewModel.IsEnabledMessageCompanion(new Object[]{(Observable) obj}, f.ColorUtils(), 1231254461, -1231254457, f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
                int i5 = IsEnabledMessage + 79;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 57 / 0;
                }
                return observableSource;
            }
        };
        Observable observablePublish = observable.publish(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.InvestmentAccountHomeWithoutActivationViewModel$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 115;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    InvestmentAccountHomeWithoutActivationViewModel.FlutterError(function1, obj);
                    throw null;
                }
                ObservableSource observableSourceFlutterError = InvestmentAccountHomeWithoutActivationViewModel.FlutterError(function1, obj);
                int i4 = IsEnabledMessage + 21;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return observableSourceFlutterError;
            }
        });
        int i2 = ArtificialStackFrames + 77;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return observablePublish;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 123;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i4 = ArtificialStackFrames + 121;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return observableSource;
        }
        throw null;
    }

    private static final ObservableSource FlutterError(Observable observable) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(observable, "");
        Observable observableOfType = observable.ofType(InvestmentAccountHomeWithoutActivationIntent.Load.class);
        Intrinsics.checkExpressionValueIsNotNull(observableOfType, "");
        Observable observableTake = observableOfType.take(1L);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.InvestmentAccountHomeWithoutActivationViewModel$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 49;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolValueOf = Boolean.valueOf(InvestmentAccountHomeWithoutActivationViewModel.IsEnabledMessageCompanion((InvestmentAccountHomeWithoutActivationIntent) obj));
                int i5 = IsEnabledMessage + 13;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return boolValueOf;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Observable observableMerge = Observable.merge(observableTake, observable.filter(new Predicate() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.InvestmentAccountHomeWithoutActivationViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 3;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return ((Boolean) InvestmentAccountHomeWithoutActivationViewModel.IsEnabledMessageCompanion(new Object[]{function1, obj}, f.ColorUtils(), -1651601057, 1651601064, f.ColorUtils(), f.ColorUtils(), f.ColorUtils())).booleanValue();
                }
                ((Boolean) InvestmentAccountHomeWithoutActivationViewModel.IsEnabledMessageCompanion(new Object[]{function1, obj}, f.ColorUtils(), -1651601057, 1651601064, f.ColorUtils(), f.ColorUtils(), f.ColorUtils())).booleanValue();
                throw null;
            }
        }));
        int i2 = WakelockPlusApiCompanioncodec2 + 39;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return observableMerge;
        }
        throw null;
    }

    private static final boolean ColorUtilsCompanion(InvestmentAccountHomeWithoutActivationIntent investmentAccountHomeWithoutActivationIntent) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 29;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationIntent, "");
        boolean z = !(investmentAccountHomeWithoutActivationIntent instanceof InvestmentAccountHomeWithoutActivationIntent.Load);
        int i4 = WakelockPlusApiCompanioncodec2 + 117;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    private static final boolean Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 19;
        ArtificialStackFrames = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            ((Boolean) function1.invoke(obj)).booleanValue();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i3 = WakelockPlusApiCompanioncodec2 + 63;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            return zBooleanValue;
        }
        obj2.hashCode();
        throw null;
    }

    private static final InvestmentAccountHomeWithoutActivationState ColorUtilsCompanion(InvestmentAccountHomeWithoutActivationViewModel investmentAccountHomeWithoutActivationViewModel, InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState, InvestmentHomeResult investmentHomeResult) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationViewModel, "");
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationState, "");
        Intrinsics.checkNotNullParameter(investmentHomeResult, "");
        if (investmentHomeResult instanceof InvestmentHomeResult.InProgress) {
            return investmentAccountHomeWithoutActivationState.ICustomTabsServiceDefault();
        }
        if (investmentHomeResult instanceof InvestmentHomeResult.RefreshInProgress) {
            return investmentAccountHomeWithoutActivationState.ICustomTabsCallbackStub();
        }
        if (investmentHomeResult instanceof InvestmentHomeResult.InvestmentHomeData) {
            return (InvestmentAccountHomeWithoutActivationState) InvestmentAccountHomeWithoutActivationState.FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{investmentAccountHomeWithoutActivationState, ((InvestmentHomeResult.InvestmentHomeData) investmentHomeResult).getData(), investmentAccountHomeWithoutActivationViewModel.ColorUtilsCompanion}, R.id.ColorUtils(), -1929647087, 1929647092);
        }
        if (investmentHomeResult instanceof InvestmentHomeResult.NavigateToUserFeedback) {
            return (InvestmentAccountHomeWithoutActivationState) InvestmentAccountHomeWithoutActivationState.FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{investmentAccountHomeWithoutActivationState}, R.id.ColorUtils(), 1337384145, -1337384144);
        }
        if (investmentHomeResult instanceof InvestmentHomeResult.Clear) {
            return investmentAccountHomeWithoutActivationState.ColorUtils();
        }
        if (investmentHomeResult instanceof InvestmentHomeResult.NavigateToWithdrawList) {
            return investmentAccountHomeWithoutActivationState.ColorUtilsCompanion(((InvestmentHomeResult.NavigateToWithdrawList) investmentHomeResult).getWithdraw());
        }
        if (!(!(investmentHomeResult instanceof InvestmentHomeResult.ShowToast))) {
            return investmentAccountHomeWithoutActivationState.ColorUtilsCompanion(((InvestmentHomeResult.ShowToast) investmentHomeResult).getMessage());
        }
        if (investmentHomeResult instanceof InvestmentHomeResult.ShowActivationBottomSheet) {
            return (InvestmentAccountHomeWithoutActivationState) InvestmentAccountHomeWithoutActivationState.FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{investmentAccountHomeWithoutActivationState, Boolean.valueOf(((InvestmentHomeResult.ShowActivationBottomSheet) investmentHomeResult).isEligibleForDebitCard())}, R.id.ColorUtils(), 1858248027, -1858248021);
        }
        if (investmentHomeResult instanceof InvestmentHomeResult.WaitListFeedback) {
            return (InvestmentAccountHomeWithoutActivationState) InvestmentAccountHomeWithoutActivationState.FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{investmentAccountHomeWithoutActivationState, investmentAccountHomeWithoutActivationViewModel.ColorUtilsCompanion, ((InvestmentHomeResult.WaitListFeedback) investmentHomeResult).getData()}, R.id.ColorUtils(), -80342977, 80342977);
        }
        if (investmentHomeResult instanceof InvestmentHomeResult.WaitListFeedbackError) {
            return investmentAccountHomeWithoutActivationState.ColorUtilsCompanion(investmentAccountHomeWithoutActivationViewModel.ColorUtilsCompanion);
        }
        if (investmentHomeResult instanceof InvestmentHomeResult.NavigateToDigitalAccountAdvertisement) {
            int i2 = ArtificialStackFrames + 5;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            if (i2 % 2 == 0) {
                return investmentAccountHomeWithoutActivationState.IsEnabledMessage(((InvestmentHomeResult.NavigateToDigitalAccountAdvertisement) investmentHomeResult).isSignUpWaitList());
            }
            investmentAccountHomeWithoutActivationState.IsEnabledMessage(((InvestmentHomeResult.NavigateToDigitalAccountAdvertisement) investmentHomeResult).isSignUpWaitList());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(!(investmentHomeResult instanceof InvestmentHomeResult.Navigate))) {
            InvestmentHomeResult.Navigate navigate = (InvestmentHomeResult.Navigate) investmentHomeResult;
            return investmentAccountHomeWithoutActivationState.IsEnabledMessageCompanion(navigate.getReloadOnResume(), navigate.getDeeplink(), navigate.getNavDirection());
        }
        if (investmentHomeResult instanceof InvestmentHomeResult.ToggleBalanceDetails) {
            return investmentAccountHomeWithoutActivationState.IsEnabledMessageCompanion(((InvestmentHomeResult.ToggleBalanceDetails) investmentHomeResult).getShow());
        }
        if (investmentHomeResult instanceof InvestmentHomeResult.LoadDataError) {
            return investmentAccountHomeWithoutActivationState.ICustomTabsCallbackStubProxy();
        }
        if (!(!(investmentHomeResult instanceof InvestmentHomeResult.Failure))) {
            InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationStateFlutterError = investmentAccountHomeWithoutActivationState.FlutterError(br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.R.string.ColorUtilsCompanion);
            int i3 = WakelockPlusApiCompanioncodec2 + 121;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
            return investmentAccountHomeWithoutActivationStateFlutterError;
        }
        if (!(investmentHomeResult instanceof InvestmentHomeResult.Idle)) {
            if (investmentHomeResult instanceof InvestmentHomeResult.BalanceHide) {
                return investmentAccountHomeWithoutActivationState.FlutterError(((InvestmentHomeResult.BalanceHide) investmentHomeResult).getData());
            }
            if (!(investmentHomeResult instanceof InvestmentHomeResult.InvestmentAccountPortfolioData)) {
                throw new NoWhenBranchMatchedException();
            }
            InvestmentHomeResult.InvestmentAccountPortfolioData investmentAccountPortfolioData = (InvestmentHomeResult.InvestmentAccountPortfolioData) investmentHomeResult;
            return investmentAccountHomeWithoutActivationState.IsEnabledMessageCompanion(investmentAccountPortfolioData.getData(), investmentAccountPortfolioData.getHideBalance());
        }
        int i5 = ArtificialStackFrames + 35;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 == 0) {
            return investmentAccountHomeWithoutActivationState.CoroutineDebuggingKt();
        }
        InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationStateCoroutineDebuggingKt = investmentAccountHomeWithoutActivationState.CoroutineDebuggingKt();
        int i6 = 11 / 0;
        return investmentAccountHomeWithoutActivationStateCoroutineDebuggingKt;
    }

    public final void ColorUtils(Observable<InvestmentAccountHomeWithoutActivationIntent> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 15;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.subscribe(this.ToggleMessageCompanion);
        int i4 = WakelockPlusApiCompanioncodec2 + 27;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    private final Observable<InvestmentHomeAction> IsEnabledMessage(InvestmentAccountHomeWithoutActivationIntent p0) {
        int i = 2 % 2;
        if (p0 instanceof InvestmentAccountHomeWithoutActivationIntent.CopyBankAccount) {
            Observable<InvestmentHomeAction> observableJust = Observable.just(new InvestmentHomeAction.ToastAction(br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.R.string.WakelockPlusApiCompanion));
            Intrinsics.checkNotNullExpressionValue(observableJust, "");
            return observableJust;
        }
        if (p0 instanceof InvestmentAccountHomeWithoutActivationIntent.CopyBankBranch) {
            Observable<InvestmentHomeAction> observableJust2 = Observable.just(new InvestmentHomeAction.ToastAction(br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.R.string.WakelockPlusApiCodec));
            Intrinsics.checkNotNullExpressionValue(observableJust2, "");
            return observableJust2;
        }
        if (p0 instanceof InvestmentAccountHomeWithoutActivationIntent.FaqHelpClick) {
            Observable<InvestmentHomeAction> observableFromCallable = Observable.fromCallable(new Callable() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.InvestmentAccountHomeWithoutActivationViewModel$$ExternalSyntheticLambda0
                private static int FlutterError = 1;
                private static int IsEnabledMessageCompanion;

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 49;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    InvestmentHomeAction investmentHomeActionColorUtilsCompanion = InvestmentAccountHomeWithoutActivationViewModel.ColorUtilsCompanion(this.ColorUtils);
                    if (i4 != 0) {
                        int i5 = 43 / 0;
                    }
                    return investmentHomeActionColorUtilsCompanion;
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableFromCallable, "");
            return observableFromCallable;
        }
        if (p0 instanceof InvestmentAccountHomeWithoutActivationIntent.Load) {
            int i2 = ArtificialStackFrames + 39;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
            Observable<InvestmentHomeAction> observableJust3 = Observable.just(InvestmentHomeAction.LoadInitialDataAction.INSTANCE, InvestmentHomeAction.ListenPortfolioAction.INSTANCE, InvestmentHomeAction.ListenBalanceHideAction.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(observableJust3, "");
            return observableJust3;
        }
        if (p0 instanceof InvestmentAccountHomeWithoutActivationIntent.OnEyeToggle) {
            Observable<InvestmentHomeAction> observableJust4 = Observable.just(new InvestmentHomeAction.ChangeBalanceVisibilityAction(((InvestmentAccountHomeWithoutActivationIntent.OnEyeToggle) p0).IsEnabledMessageCompanion()));
            Intrinsics.checkNotNullExpressionValue(observableJust4, "");
            return observableJust4;
        }
        if (p0 instanceof InvestmentAccountHomeWithoutActivationIntent.OnWaitListBannerClick) {
            int i4 = WakelockPlusApiCompanioncodec2 + 51;
            ArtificialStackFrames = i4 % 128;
            if (i4 % 2 != 0) {
                Observable<InvestmentHomeAction> observableJust5 = Observable.just(InvestmentHomeAction.WaitListAction.INSTANCE);
                Intrinsics.checkNotNullExpressionValue(observableJust5, "");
                return observableJust5;
            }
            Intrinsics.checkNotNullExpressionValue(Observable.just(InvestmentHomeAction.WaitListAction.INSTANCE), "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (p0 instanceof InvestmentAccountHomeWithoutActivationIntent.PendingTransactionsClick) {
            Observable<InvestmentAccountHomeWithoutActivationState> observableColorUtils = ColorUtils();
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.InvestmentAccountHomeWithoutActivationViewModel$$ExternalSyntheticLambda9
                private static int FlutterError = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i5 = 2 % 2;
                    int i6 = FlutterError + 53;
                    IsEnabledMessage = i6 % 128;
                    InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState = (InvestmentAccountHomeWithoutActivationState) obj2;
                    if (i6 % 2 != 0) {
                        InvestmentAccountHomeWithoutActivationViewModel.ColorUtils(investmentAccountHomeWithoutActivationState);
                        Object obj3 = null;
                        obj3.hashCode();
                        throw null;
                    }
                    InvestmentHomeAction investmentHomeActionColorUtils = InvestmentAccountHomeWithoutActivationViewModel.ColorUtils(investmentAccountHomeWithoutActivationState);
                    int i7 = FlutterError + 93;
                    IsEnabledMessage = i7 % 128;
                    int i8 = i7 % 2;
                    return investmentHomeActionColorUtils;
                }
            };
            Observable map = observableColorUtils.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.InvestmentAccountHomeWithoutActivationViewModel$$ExternalSyntheticLambda10
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj2) {
                    InvestmentHomeAction investmentHomeActionIsEnabledMessageCompanion;
                    int i5 = 2 % 2;
                    int i6 = FlutterError + 81;
                    ColorUtils = i6 % 128;
                    if (i6 % 2 != 0) {
                        investmentHomeActionIsEnabledMessageCompanion = InvestmentAccountHomeWithoutActivationViewModel.IsEnabledMessageCompanion(function1, obj2);
                        int i7 = 46 / 0;
                    } else {
                        investmentHomeActionIsEnabledMessageCompanion = InvestmentAccountHomeWithoutActivationViewModel.IsEnabledMessageCompanion(function1, obj2);
                    }
                    int i8 = FlutterError + 57;
                    ColorUtils = i8 % 128;
                    if (i8 % 2 != 0) {
                        int i9 = 18 / 0;
                    }
                    return investmentHomeActionIsEnabledMessageCompanion;
                }
            });
            Intrinsics.checkNotNullExpressionValue(map, "");
            return map;
        }
        if (p0 instanceof InvestmentAccountHomeWithoutActivationIntent.Refresh) {
            Observable<InvestmentHomeAction> observableJust6 = Observable.just(InvestmentHomeAction.RefreshAction.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(observableJust6, "");
            return observableJust6;
        }
        if (p0 instanceof InvestmentAccountHomeWithoutActivationIntent.Retry) {
            Observable<InvestmentHomeAction> observableJust7 = Observable.just(InvestmentHomeAction.RetryAction.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(observableJust7, "");
            return observableJust7;
        }
        if (p0 instanceof InvestmentAccountHomeWithoutActivationIntent.OnSettingsClick) {
            Observable<InvestmentHomeAction> observableJust8 = Observable.just(new InvestmentHomeAction.NavigateAction(null, ToInvestmentAccountSettingsNavDirection.INSTANCE, false, new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.InvestmentAccountHomeWithoutActivationViewModel$$ExternalSyntheticLambda11
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessage + 111;
                    ColorUtilsCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    Unit unitColorUtils = InvestmentAccountHomeWithoutActivationViewModel.ColorUtils(this.ColorUtils);
                    int i8 = ColorUtilsCompanion + 33;
                    IsEnabledMessage = i8 % 128;
                    int i9 = i8 % 2;
                    return unitColorUtils;
                }
            }, 5, null));
            Intrinsics.checkNotNullExpressionValue(observableJust8, "");
            return observableJust8;
        }
        if (p0 instanceof InvestmentAccountHomeWithoutActivationIntent.ShorcutClick) {
            int i5 = ArtificialStackFrames + 47;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            int i6 = i5 % 2;
            Observable<InvestmentHomeAction> observableJust9 = Observable.just(ColorUtils(((InvestmentAccountHomeWithoutActivationIntent.ShorcutClick) p0).IsEnabledMessage()));
            Intrinsics.checkNotNullExpressionValue(observableJust9, "");
            return observableJust9;
        }
        if (p0 instanceof InvestmentAccountHomeWithoutActivationIntent.ToggleBalanceDetails) {
            Observable<InvestmentHomeAction> observableJust10 = Observable.just(new InvestmentHomeAction.ShowHideBalanceDetailsAction(((InvestmentAccountHomeWithoutActivationIntent.ToggleBalanceDetails) p0).ColorUtils()));
            Intrinsics.checkNotNullExpressionValue(observableJust10, "");
            return observableJust10;
        }
        if (p0 instanceof InvestmentAccountHomeWithoutActivationIntent.ViewResumed) {
            Observable<InvestmentAccountHomeWithoutActivationState> observableColorUtils2 = ColorUtils();
            final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.InvestmentAccountHomeWithoutActivationViewModel$$ExternalSyntheticLambda12
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i7 = 2 % 2;
                    int i8 = FlutterError + 23;
                    IsEnabledMessage = i8 % 128;
                    InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState = (InvestmentAccountHomeWithoutActivationState) obj2;
                    if (i8 % 2 == 0) {
                        InvestmentAccountHomeWithoutActivationViewModel.ColorUtilsCompanion(investmentAccountHomeWithoutActivationState);
                        Object obj3 = null;
                        obj3.hashCode();
                        throw null;
                    }
                    InvestmentHomeAction investmentHomeActionColorUtilsCompanion = InvestmentAccountHomeWithoutActivationViewModel.ColorUtilsCompanion(investmentAccountHomeWithoutActivationState);
                    int i9 = FlutterError + 109;
                    IsEnabledMessage = i9 % 128;
                    int i10 = i9 % 2;
                    return investmentHomeActionColorUtilsCompanion;
                }
            };
            Observable map2 = observableColorUtils2.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.InvestmentAccountHomeWithoutActivationViewModel$$ExternalSyntheticLambda13
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj2) {
                    int i7 = 2 % 2;
                    int i8 = FlutterError + 23;
                    ColorUtilsCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    InvestmentHomeAction investmentHomeActionToggleMessageCompanion = InvestmentAccountHomeWithoutActivationViewModel.ToggleMessageCompanion(function12, obj2);
                    int i10 = FlutterError + 21;
                    ColorUtilsCompanion = i10 % 128;
                    int i11 = i10 % 2;
                    return investmentHomeActionToggleMessageCompanion;
                }
            });
            Intrinsics.checkNotNullExpressionValue(map2, "");
            return map2;
        }
        if (p0 instanceof InvestmentAccountHomeWithoutActivationIntent.FeedbackClick) {
            int i7 = WakelockPlusApiCompanioncodec2 + 25;
            ArtificialStackFrames = i7 % 128;
            int i8 = i7 % 2;
            Observable<InvestmentHomeAction> observableJust11 = Observable.just(InvestmentHomeAction.NavigateToFeedbackByUserAction.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(observableJust11, "");
            return observableJust11;
        }
        if (!(p0 instanceof InvestmentAccountHomeWithoutActivationIntent.FutureStatementClick)) {
            if (!(p0 instanceof InvestmentAccountHomeWithoutActivationIntent.ActivationBannerClick)) {
                throw new NoWhenBranchMatchedException();
            }
            Observable<InvestmentHomeAction> observableJust12 = Observable.just(new InvestmentHomeAction.NavigateToDigitalAccountAdvertisementAction(false));
            Intrinsics.checkNotNullExpressionValue(observableJust12, "");
            return observableJust12;
        }
        String str = this.FlutterError;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("://investment-account-statement?tab=3");
        Observable<InvestmentHomeAction> observableJust13 = Observable.just(new InvestmentHomeAction.NavigateAction(sb.toString(), null, false, new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.InvestmentAccountHomeWithoutActivationViewModel$$ExternalSyntheticLambda14
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = 2 % 2;
                int i10 = FlutterError + 21;
                ColorUtilsCompanion = i10 % 128;
                int i11 = i10 % 2;
                Unit unit = (Unit) InvestmentAccountHomeWithoutActivationViewModel.IsEnabledMessageCompanion(new Object[]{this.IsEnabledMessageCompanion}, f.ColorUtils(), 1960911040, -1960911035, f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
                int i12 = FlutterError + 89;
                ColorUtilsCompanion = i12 % 128;
                int i13 = i12 % 2;
                return unit;
            }
        }, 6, null));
        Intrinsics.checkNotNullExpressionValue(observableJust13, "");
        return observableJust13;
    }

    private static final InvestmentHomeAction ToggleMessageCompanion(InvestmentAccountHomeWithoutActivationViewModel investmentAccountHomeWithoutActivationViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationViewModel, "");
        InvestmentHomeAction.NavigateToFaqAction navigateToFaqAction = new InvestmentHomeAction.NavigateToFaqAction(new NeedHelpFaqDeeplink(investmentAccountHomeWithoutActivationViewModel.FlutterError, investmentAccountHomeWithoutActivationViewModel.ToggleMessage.WakelockPlusApiCompanion()).ColorUtils());
        int i2 = WakelockPlusApiCompanioncodec2 + 33;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return navigateToFaqAction;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 33;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (InvestmentHomeAction) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final InvestmentHomeAction IsEnabledMessageCompanion(InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationState, "");
        InvestmentHomeAction.NavigateToWithdrawListAction navigateToWithdrawListAction = new InvestmentHomeAction.NavigateToWithdrawListAction(investmentAccountHomeWithoutActivationState.Messages_gKt());
        int i2 = ArtificialStackFrames + 79;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return navigateToWithdrawListAction;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(InvestmentAccountHomeWithoutActivationViewModel investmentAccountHomeWithoutActivationViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 47;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationViewModel, "");
        investmentAccountHomeWithoutActivationViewModel.ColorUtils.WakelockPlusApiCompanion();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanioncodec2 + 5;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 21 / 0;
        }
        return unit;
    }

    private static final InvestmentHomeAction FlutterError(InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationState, "");
        InvestmentHomeAction.ResumeAction resumeAction = new InvestmentHomeAction.ResumeAction(investmentAccountHomeWithoutActivationState.WakelockPlusApiCompanionExternalSyntheticLambda0());
        int i2 = WakelockPlusApiCompanioncodec2 + 41;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return resumeAction;
    }

    private static final InvestmentHomeAction WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 89;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (InvestmentHomeAction) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationViewModel investmentAccountHomeWithoutActivationViewModel = (InvestmentAccountHomeWithoutActivationViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 113;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationViewModel, "");
        investmentAccountHomeWithoutActivationViewModel.ColorUtils.IsEnabledMessageCompanion();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanioncodec2 + 45;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final Observable<InvestmentAccountHomeWithoutActivationState> ColorUtils() {
        int i = 2 % 2;
        Maybe<InvestmentAccountHomeWithoutActivationState> maybeFirstElement = IsEnabledMessageCompanion().firstElement();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.InvestmentAccountHomeWithoutActivationViewModel$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 11;
                ColorUtilsCompanion = i3 % 128;
                InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState = (InvestmentAccountHomeWithoutActivationState) obj;
                if (i3 % 2 != 0) {
                    return InvestmentAccountHomeWithoutActivationViewModel.IsEnabledMessage(investmentAccountHomeWithoutActivationState);
                }
                InvestmentAccountHomeWithoutActivationViewModel.IsEnabledMessage(investmentAccountHomeWithoutActivationState);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Observable observableFlatMapObservable = maybeFirstElement.flatMapObservable(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.InvestmentAccountHomeWithoutActivationViewModel$$ExternalSyntheticLambda8
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 69;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 == 0) {
                    return InvestmentAccountHomeWithoutActivationViewModel.ColorUtils(function12, obj);
                }
                InvestmentAccountHomeWithoutActivationViewModel.ColorUtils(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableFlatMapObservable, "");
        int i2 = ArtificialStackFrames + 9;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return observableFlatMapObservable;
        }
        throw null;
    }

    private static final ObservableSource Messages_gKt(InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 69;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationState, "");
        Observable observableJust = Observable.just(investmentAccountHomeWithoutActivationState);
        int i4 = ArtificialStackFrames + 51;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return observableJust;
    }

    private static final ObservableSource WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 63;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (ObservableSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i3 = 39 / 0;
        return observableSource;
    }

    private final InvestmentHomeAction.NavigateAction ColorUtils(final ShortcutItem p0) {
        boolean z;
        int i = 2 % 2;
        ShortcutType shortcutTypeColorUtilsCompanion = p0.ColorUtilsCompanion();
        if (Intrinsics.areEqual(shortcutTypeColorUtilsCompanion, ShortcutType.Statement.INSTANCE)) {
            int i2 = ArtificialStackFrames + 23;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
            z = false;
        } else {
            if (!Intrinsics.areEqual(shortcutTypeColorUtilsCompanion, ShortcutType.Transfer.INSTANCE)) {
                if (!Intrinsics.areEqual(shortcutTypeColorUtilsCompanion, ShortcutType.Activation.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                int i4 = ArtificialStackFrames + 9;
                WakelockPlusApiCompanioncodec2 = i4 % 128;
                int i5 = i4 % 2;
            }
            z = true;
        }
        return new InvestmentHomeAction.NavigateAction(p0.IsEnabledMessage(), p0.FlutterError(), z, new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.InvestmentAccountHomeWithoutActivationViewModel$$ExternalSyntheticLambda6
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 79;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                InvestmentAccountHomeWithoutActivationViewModel investmentAccountHomeWithoutActivationViewModel = this.ColorUtils;
                if (i8 == 0) {
                    return InvestmentAccountHomeWithoutActivationViewModel.IsEnabledMessage(investmentAccountHomeWithoutActivationViewModel, p0);
                }
                InvestmentAccountHomeWithoutActivationViewModel.IsEnabledMessage(investmentAccountHomeWithoutActivationViewModel, p0);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationViewModel investmentAccountHomeWithoutActivationViewModel = (InvestmentAccountHomeWithoutActivationViewModel) objArr[0];
        ShortcutItem shortcutItem = (ShortcutItem) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 109;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationViewModel, "");
            Intrinsics.checkNotNullParameter(shortcutItem, "");
            investmentAccountHomeWithoutActivationViewModel.ColorUtils.ColorUtilsCompanion(shortcutItem);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationViewModel, "");
        Intrinsics.checkNotNullParameter(shortcutItem, "");
        investmentAccountHomeWithoutActivationViewModel.ColorUtils.ColorUtilsCompanion(shortcutItem);
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanioncodec2 + 97;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final Observable<InvestmentAccountHomeWithoutActivationState> ColorUtilsCompanion() {
        int i = 2 % 2;
        Observable<R> observableCompose = this.ToggleMessageCompanion.compose(this.WakelockPlusApi);
        final InvestmentAccountHomeWithoutActivationViewModel$composeState$1 investmentAccountHomeWithoutActivationViewModel$composeState$1 = new InvestmentAccountHomeWithoutActivationViewModel$composeState$1(this);
        Observable observableCompose2 = observableCompose.flatMap(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.InvestmentAccountHomeWithoutActivationViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 117;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    return (ObservableSource) InvestmentAccountHomeWithoutActivationViewModel.IsEnabledMessageCompanion(new Object[]{investmentAccountHomeWithoutActivationViewModel$composeState$1, obj}, f.ColorUtils(), 1798981924, -1798981924, f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
                }
                throw null;
            }
        }).compose(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
        InvestmentAccountHomeWithoutActivationState.Companion companion = InvestmentAccountHomeWithoutActivationState.IsEnabledMessageCompanion;
        ConnectableObservable connectableObservableReplay = observableCompose2.scan(InvestmentAccountHomeWithoutActivationState.Companion.ColorUtilsCompanion(), this.WakelockPlusApiCompanion).replay(1);
        connectableObservableReplay.IsEnabledMessage(Functions.IsEnabledMessageCompanion());
        Observable<InvestmentAccountHomeWithoutActivationState> observableObserveOn = RxJavaPlugins.ColorUtils(connectableObservableReplay).distinctUntilChanged().observeOn(this.IsEnabledMessage.IsEnabledMessage());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "");
        int i2 = WakelockPlusApiCompanioncodec2 + 23;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 63 / 0;
        }
        return observableObserveOn;
    }

    private static final ObservableSource WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 35;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i4 = ArtificialStackFrames + 37;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return observableSource;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 119;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        boolean zMessages_gKt = Messages_gKt(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 23;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return Boolean.valueOf(zMessages_gKt);
        }
        int i5 = 49 / 0;
        return Boolean.valueOf(zMessages_gKt);
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationViewModel investmentAccountHomeWithoutActivationViewModel = (InvestmentAccountHomeWithoutActivationViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 105;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        Unit unit = (Unit) IsEnabledMessageCompanion(new Object[]{investmentAccountHomeWithoutActivationViewModel}, f.ColorUtils(), 589369842, -589369840, f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
        int i3 = ArtificialStackFrames + 93;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Observable observable = (Observable) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 63;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceFlutterError = FlutterError(observable);
        int i4 = WakelockPlusApiCompanioncodec2 + 1;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return observableSourceFlutterError;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 51;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceWakelockPlusApi = WakelockPlusApi(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 33;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 36 / 0;
        }
        return observableSourceWakelockPlusApi;
    }

    private static final InvestmentHomeAction ArtificialStackFrames(Function1 function1, Object obj) {
        return (InvestmentHomeAction) IsEnabledMessageCompanion(new Object[]{function1, obj}, f.ColorUtils(), -577838963, 577838964, f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
    }

    private static final Unit WakelockPlusApi(InvestmentAccountHomeWithoutActivationViewModel investmentAccountHomeWithoutActivationViewModel) {
        return (Unit) IsEnabledMessageCompanion(new Object[]{investmentAccountHomeWithoutActivationViewModel}, f.ColorUtils(), 589369842, -589369840, f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
    }

    private static final ObservableSource ToggleMessage(Function1 function1, Object obj) {
        return (ObservableSource) IsEnabledMessageCompanion(new Object[]{function1, obj}, f.ColorUtils(), 1442307964, -1442307958, f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
    }

    private static final Unit FlutterError(InvestmentAccountHomeWithoutActivationViewModel investmentAccountHomeWithoutActivationViewModel, ShortcutItem shortcutItem) {
        return (Unit) IsEnabledMessageCompanion(new Object[]{investmentAccountHomeWithoutActivationViewModel, shortcutItem}, f.ColorUtils(), 1652310581, -1652310578, f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
    }

    static {
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 71;
        WakelockPlusApiCodec = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(InvestmentAccountHomeWithoutActivationViewModel investmentAccountHomeWithoutActivationViewModel, ShortcutItem shortcutItem) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 51;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unit = (Unit) IsEnabledMessageCompanion(new Object[]{investmentAccountHomeWithoutActivationViewModel, shortcutItem}, f.ColorUtils(), 1652310581, -1652310578, f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
        int i3 = ArtificialStackFrames + 43;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 11 / 0;
        }
        return unit;
    }

    public static /* synthetic */ InvestmentHomeAction ColorUtilsCompanion(InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 35;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(investmentAccountHomeWithoutActivationState);
            throw null;
        }
        InvestmentHomeAction investmentHomeActionFlutterError = FlutterError(investmentAccountHomeWithoutActivationState);
        int i3 = WakelockPlusApiCompanioncodec2 + 101;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 57 / 0;
        }
        return investmentHomeActionFlutterError;
    }

    public static /* synthetic */ InvestmentAccountHomeWithoutActivationState FlutterError(InvestmentAccountHomeWithoutActivationViewModel investmentAccountHomeWithoutActivationViewModel, InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState, InvestmentHomeResult investmentHomeResult) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 63;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationStateColorUtilsCompanion = ColorUtilsCompanion(investmentAccountHomeWithoutActivationViewModel, investmentAccountHomeWithoutActivationState, investmentHomeResult);
        int i4 = WakelockPlusApiCompanioncodec2 + 31;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return investmentAccountHomeWithoutActivationStateColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ InvestmentHomeAction ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 1;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        InvestmentHomeAction investmentHomeActionWakelockPlusApiCompanion = WakelockPlusApiCompanion(function1, obj);
        if (i3 == 0) {
            int i4 = 72 / 0;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 117;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        return investmentHomeActionWakelockPlusApiCompanion;
    }

    public static /* synthetic */ ObservableSource IsEnabledMessage(Function1 function1, Object obj) {
        return (ObservableSource) IsEnabledMessageCompanion(new Object[]{function1, obj}, f.ColorUtils(), 1798981924, -1798981924, f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
    }

    public static /* synthetic */ ObservableSource ColorUtilsCompanion(Observable observable) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 91;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(observable);
        int i4 = ArtificialStackFrames + 99;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return observableSourceIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ InvestmentHomeAction ColorUtils(InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 29;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(investmentAccountHomeWithoutActivationState);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        InvestmentHomeAction investmentHomeActionIsEnabledMessageCompanion = IsEnabledMessageCompanion(investmentAccountHomeWithoutActivationState);
        int i3 = ArtificialStackFrames + 73;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return investmentHomeActionIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Observable IsEnabledMessage(InvestmentAccountHomeWithoutActivationViewModel investmentAccountHomeWithoutActivationViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 97;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return ToggleMessage(investmentAccountHomeWithoutActivationViewModel);
        }
        ToggleMessage(investmentAccountHomeWithoutActivationViewModel);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ObservableSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 123;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        int i4 = ArtificialStackFrames + 119;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 68 / 0;
        }
        return observableSourceWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static /* synthetic */ boolean IsEnabledMessageCompanion(InvestmentAccountHomeWithoutActivationIntent investmentAccountHomeWithoutActivationIntent) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 121;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtilsCompanion = ColorUtilsCompanion(investmentAccountHomeWithoutActivationIntent);
        int i4 = WakelockPlusApiCompanioncodec2 + 91;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return zColorUtilsCompanion;
    }

    public static /* synthetic */ ObservableSource IsEnabledMessage(InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 73;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceMessages_gKt = Messages_gKt(investmentAccountHomeWithoutActivationState);
        int i4 = ArtificialStackFrames + 45;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return observableSourceMessages_gKt;
    }

    public static /* synthetic */ Unit ColorUtils(InvestmentAccountHomeWithoutActivationViewModel investmentAccountHomeWithoutActivationViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 107;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(investmentAccountHomeWithoutActivationViewModel);
        int i4 = ArtificialStackFrames + 63;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 32 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ ObservableSource IsEnabledMessage(Observable observable) {
        return (ObservableSource) IsEnabledMessageCompanion(new Object[]{observable}, f.ColorUtils(), 1231254461, -1231254457, f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
    }

    public static /* synthetic */ ObservableSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 115;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSource = (ObservableSource) IsEnabledMessageCompanion(new Object[]{function1, obj}, f.ColorUtils(), 1442307964, -1442307958, f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
        int i4 = WakelockPlusApiCompanioncodec2 + 71;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 62 / 0;
        }
        return observableSource;
    }

    public static /* synthetic */ Unit FlutterError(InvestmentAccountHomeWithoutActivationViewModel investmentAccountHomeWithoutActivationViewModel) {
        return (Unit) IsEnabledMessageCompanion(new Object[]{investmentAccountHomeWithoutActivationViewModel}, f.ColorUtils(), 1960911040, -1960911035, f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
    }

    public static /* synthetic */ InvestmentHomeAction ColorUtilsCompanion(InvestmentAccountHomeWithoutActivationViewModel investmentAccountHomeWithoutActivationViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 67;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return ToggleMessageCompanion(investmentAccountHomeWithoutActivationViewModel);
        }
        ToggleMessageCompanion(investmentAccountHomeWithoutActivationViewModel);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ InvestmentHomeAction IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 125;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        InvestmentHomeAction investmentHomeAction = (InvestmentHomeAction) IsEnabledMessageCompanion(new Object[]{function1, obj}, f.ColorUtils(), -577838963, 577838964, f.ColorUtils(), f.ColorUtils(), f.ColorUtils());
        int i4 = ArtificialStackFrames + 71;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return investmentHomeAction;
    }
}
