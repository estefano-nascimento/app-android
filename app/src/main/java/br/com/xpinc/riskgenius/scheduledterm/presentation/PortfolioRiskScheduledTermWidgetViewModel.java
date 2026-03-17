package br.com.xpinc.riskgenius.scheduledterm.presentation;

import androidx.view.LiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.riskgenius.scheduledterm.domain.GetScheduledTermUseCase;
import br.com.xpinc.riskgenius.scheduledterm.domain.model.ScheduledTermResult;
import com.pichillilorenzo.flutter_inappwebview_android.types.UserContentController;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.rxkotlin.DisposableKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0011\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u00198\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c"}, d2 = {"Lbr/com/xpinc/riskgenius/scheduledterm/presentation/PortfolioRiskScheduledTermWidgetViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/riskgenius/scheduledterm/domain/GetScheduledTermUseCase;", "p0", "Lio/reactivex/Scheduler;", "p1", "p2", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p3", "<init>", "(Lbr/com/xpinc/riskgenius/scheduledterm/domain/GetScheduledTermUseCase;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "", "onCreate", "()V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/riskgenius/scheduledterm/domain/GetScheduledTermUseCase;", "ColorUtilsCompanion", "FlutterError", "Lio/reactivex/Scheduler;", "IsEnabledMessage", "ColorUtils", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/riskgenius/scheduledterm/domain/model/ScheduledTermResult;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Landroidx/lifecycle/LiveData;", "Messages_gKt", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "WakelockPlusApiCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PortfolioRiskScheduledTermWidgetViewModel extends BaseViewModel {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IReporter FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SingleLiveEvent<ScheduledTermResult> ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final GetScheduledTermUseCase ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final LiveData<ScheduledTermResult> WakelockPlusApiCompanion;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = (~(i7 | i3)) | (~(i | i3));
        int i9 = i | i4;
        int i10 = (~(i4 | (~i3))) | (~(i7 | (~i))) | (~i9);
        int i11 = i + i3 + i6 + (1350191703 * i2) + ((-44904237) * i5);
        int i12 = i11 * i11;
        int i13 = ((i * (-560584373)) - 948043776) + ((-560584373) * i3) + ((-826660534) * i8) + (i9 * 826660534) + (826660534 * i10) + (266076160 * i6) + ((-71041024) * i2) + ((-766246912) * i5) + (1339949056 * i12);
        int i14 = (i * 1657715387) + 2046152777 + (i3 * 1657715387) + (i8 * (-918)) + (i9 * 918) + (i10 * 918) + (i6 * 1657716305) + (i2 * 1507858311) + (i5 * 1845144771) + (i12 * 155058176);
        if (i13 + (i14 * i14 * 417464320) != 1) {
            return IsEnabledMessage(objArr);
        }
        PortfolioRiskScheduledTermWidgetViewModel portfolioRiskScheduledTermWidgetViewModel = (PortfolioRiskScheduledTermWidgetViewModel) objArr[0];
        int i15 = 2 % 2;
        int i16 = ToggleMessageCompanion + 95;
        int i17 = i16 % 128;
        ToggleMessage = i17;
        int i18 = i16 % 2;
        LiveData<ScheduledTermResult> liveData = portfolioRiskScheduledTermWidgetViewModel.WakelockPlusApiCompanion;
        int i19 = i17 + 3;
        ToggleMessageCompanion = i19 % 128;
        int i20 = i19 % 2;
        return liveData;
    }

    @Inject
    public PortfolioRiskScheduledTermWidgetViewModel(GetScheduledTermUseCase getScheduledTermUseCase, Scheduler scheduler, Scheduler scheduler2, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(getScheduledTermUseCase, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.ColorUtilsCompanion = getScheduledTermUseCase;
        this.IsEnabledMessageCompanion = scheduler;
        this.IsEnabledMessage = scheduler2;
        this.FlutterError = iReporter;
        SingleLiveEvent<ScheduledTermResult> singleLiveEvent = new SingleLiveEvent<>();
        this.ColorUtils = singleLiveEvent;
        this.WakelockPlusApiCompanion = singleLiveEvent;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ToggleMessageCompanion + 23;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 86 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(PortfolioRiskScheduledTermWidgetViewModel portfolioRiskScheduledTermWidgetViewModel, ScheduledTermResult scheduledTermResult) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(portfolioRiskScheduledTermWidgetViewModel, "");
        portfolioRiskScheduledTermWidgetViewModel.ColorUtils.setValue(scheduledTermResult);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 87;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 73;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 68 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        PortfolioRiskScheduledTermWidgetViewModel portfolioRiskScheduledTermWidgetViewModel = (PortfolioRiskScheduledTermWidgetViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(portfolioRiskScheduledTermWidgetViewModel, "");
            IReporter iReporter = portfolioRiskScheduledTermWidgetViewModel.FlutterError;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(portfolioRiskScheduledTermWidgetViewModel, "");
        IReporter iReporter2 = portfolioRiskScheduledTermWidgetViewModel.FlutterError;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessage + 91;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 14 / 0;
        }
        return unit2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        Single<ScheduledTermResult> singleObserveOn = this.ColorUtilsCompanion.FlutterError().subscribeOn(this.IsEnabledMessageCompanion).observeOn(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.riskgenius.scheduledterm.presentation.PortfolioRiskScheduledTermWidgetViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 55;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = PortfolioRiskScheduledTermWidgetViewModel.FlutterError(this.IsEnabledMessage, (ScheduledTermResult) obj);
                int i5 = FlutterError + 33;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super ScheduledTermResult> consumer = new Consumer() { // from class: br.com.xpinc.riskgenius.scheduledterm.presentation.PortfolioRiskScheduledTermWidgetViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 121;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    PortfolioRiskScheduledTermWidgetViewModel.FlutterError(function1, obj);
                    int i4 = 26 / 0;
                } else {
                    PortfolioRiskScheduledTermWidgetViewModel.FlutterError(function1, obj);
                }
                int i5 = ColorUtils + 43;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.riskgenius.scheduledterm.presentation.PortfolioRiskScheduledTermWidgetViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessageCompanion;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 19;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    unitIsEnabledMessageCompanion = PortfolioRiskScheduledTermWidgetViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Throwable) obj);
                    int i4 = 22 / 0;
                } else {
                    unitIsEnabledMessageCompanion = PortfolioRiskScheduledTermWidgetViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Throwable) obj);
                }
                int i5 = ColorUtils + 109;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Disposable disposableSubscribe = singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.riskgenius.scheduledterm.presentation.PortfolioRiskScheduledTermWidgetViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 51;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    PortfolioRiskScheduledTermWidgetViewModel.ColorUtilsCompanion(function12, obj);
                    throw null;
                }
                PortfolioRiskScheduledTermWidgetViewModel.ColorUtilsCompanion(function12, obj);
                int i4 = ColorUtils + 1;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 9 / 0;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, getCompositeDisposable());
        int i2 = ToggleMessage + 65;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public final LiveData<ScheduledTermResult> ColorUtils() {
        return (LiveData) FlutterError(1259386571, UserContentController.AnonymousClass2.ColorUtilsCompanion(), -1259386570, new Object[]{this}, UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion());
    }

    private static final Unit IsEnabledMessage(PortfolioRiskScheduledTermWidgetViewModel portfolioRiskScheduledTermWidgetViewModel, Throwable th) {
        return (Unit) FlutterError(-983777138, UserContentController.AnonymousClass2.ColorUtilsCompanion(), 983777138, new Object[]{portfolioRiskScheduledTermWidgetViewModel, th}, UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion());
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = ToggleMessage + 109;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 5 / 0;
        }
    }

    public static /* synthetic */ Unit FlutterError(PortfolioRiskScheduledTermWidgetViewModel portfolioRiskScheduledTermWidgetViewModel, ScheduledTermResult scheduledTermResult) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 119;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(portfolioRiskScheduledTermWidgetViewModel, scheduledTermResult);
        int i4 = ToggleMessageCompanion + 105;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(PortfolioRiskScheduledTermWidgetViewModel portfolioRiskScheduledTermWidgetViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 125;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(-983777138, UserContentController.AnonymousClass2.ColorUtilsCompanion(), 983777138, new Object[]{portfolioRiskScheduledTermWidgetViewModel, th}, UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion());
        int i4 = ToggleMessage + 61;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 61 / 0;
        }
        return unit;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 47;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        if (i3 == 0) {
            int i4 = 13 / 0;
        }
    }
}
