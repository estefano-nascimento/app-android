package br.com.xpinc.stock.home.investment.presentation.viewmodel;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.commons.shared.repositories.auth.AuthRepository;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.home.investment.domain.InvestmentAnalytics;
import br.com.xpinc.stock.home.investment.domain.InvestmentInteractor;
import br.com.xpinc.stock.home.investment.domain.model.InvestmentLists;
import br.com.xpinc.stock.home.investment.presentation.viewmodel.InvestmentBlockState;
import com.google.android.play.core.integrity.f;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B=\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010!\u001a\u00020\"J\u001c\u0010#\u001a\u00020\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010%\u001a\u00020\u0017J\u001e\u0010&\u001a\u00020\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010%\u001a\u00020\u0017H\u0002J\b\u0010'\u001a\u00020\u001cH\u0002J\u0010\u0010(\u001a\u00020\"2\b\u0010)\u001a\u0004\u0018\u00010\u001cJ\u0006\u0010*\u001a\u00020\u0017J\u0006\u0010+\u001a\u00020\"J\u0006\u0010,\u001a\u00020\"J\u0006\u0010-\u001a\u00020\"J\u0006\u0010.\u001a\u00020\"J\u000e\u0010/\u001a\u00020\"2\u0006\u00100\u001a\u00020\u001cJ\u0006\u00101\u001a\u00020\"J\u000e\u00102\u001a\u00020\"2\u0006\u00100\u001a\u00020\u001cJ\u0006\u00103\u001a\u00020\"R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u00064"}, d2 = {"Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "mainScheduler", "Lio/reactivex/Scheduler;", "ioScheduler", "crashReporter", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "interactor", "Lbr/com/xpinc/stock/home/investment/domain/InvestmentInteractor;", "authRepository", "Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepository;", "analytics", "Lbr/com/xpinc/stock/home/investment/domain/InvestmentAnalytics;", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Lbr/com/xpinc/stock/home/investment/domain/InvestmentInteractor;Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepository;Lbr/com/xpinc/stock/home/investment/domain/InvestmentAnalytics;)V", "_state", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentBlockState;", "state", "Landroidx/lifecycle/LiveData;", "getState", "()Landroidx/lifecycle/LiveData;", "isShowingWatchlist", "", "()Z", "setShowingWatchlist", "(Z)V", "lastListId", "", "getLastListId", "()Ljava/lang/String;", "setLastListId", "(Ljava/lang/String;)V", "getInitialInvestmentLists", "", "getInvestmentLists", "assetListId", "isWatchlist", "getInvestmentList", "getLastWatchlistViewed", "saveLastWatchlistViewed", "watchlistId", "checkSearchAssetFlutter", "sendLoadingScreenView", "sendErrorScreenView", "sendSuccessScreenView", "sendSearchAssetClick", "sendShowAllClick", "id", "sendReloadClick", "sendTagFilterClick", "sendEmptyScreenView", "investment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentViewModel extends BaseViewModel {
    private static int ArtificialStackFrames = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final CrashReporter ColorUtils;
    private final InvestmentAnalytics ColorUtilsCompanion;
    private final AuthRepository FlutterError;
    private final InvestmentInteractor IsEnabledMessage;
    private final MutableLiveData<InvestmentBlockState> IsEnabledMessageCompanion;
    private final LiveData<InvestmentBlockState> Messages_gKt;
    private boolean ToggleMessage;
    private final Scheduler ToggleMessageCompanion;
    private String WakelockPlusApi;
    private final Scheduler WakelockPlusApiCompanion;

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = (~(i4 | i2)) | i5;
        int i8 = (~((~i2) | i4)) | i5;
        int i9 = (~i5) | i4;
        int i10 = i5 + i4 + i + (440753341 * i6) + ((-634449194) * i3);
        int i11 = i10 * i10;
        int i12 = ((-907101825) * i5) + 1075183616 + ((-1421434046) * i4) + (i7 * (-1603099839)) + ((-1603099839) * i8) + (1603099839 * i9) + (181665792 * i) + (780402688 * i6) + ((-180879360) * i3) + (353763328 * i11);
        int i13 = (i5 * 892202253) + 1676176333 + (i4 * 892200102) + (i7 * (-717)) + (i8 * (-717)) + (i9 * 717) + (i * 892200819) + (i6 * (-770690073)) + (i3 * 448958498) + (i11 * 1390542848);
        switch (i12 + (i13 * i13 * (-1042677760))) {
            case 1:
                return ColorUtilsCompanion(objArr);
            case 2:
                return ColorUtils(objArr);
            case 3:
                return FlutterError(objArr);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return WakelockPlusApiCompanion(objArr);
            case 6:
                return WakelockPlusApi(objArr);
            case 7:
                return ToggleMessage(objArr);
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    @Inject
    public InvestmentViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, CrashReporter crashReporter, InvestmentInteractor investmentInteractor, AuthRepository authRepository, InvestmentAnalytics investmentAnalytics) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(investmentInteractor, "");
        Intrinsics.checkNotNullParameter(authRepository, "");
        Intrinsics.checkNotNullParameter(investmentAnalytics, "");
        this.WakelockPlusApiCompanion = scheduler;
        this.ToggleMessageCompanion = scheduler2;
        this.ColorUtils = crashReporter;
        this.IsEnabledMessage = investmentInteractor;
        this.FlutterError = authRepository;
        this.ColorUtilsCompanion = investmentAnalytics;
        MutableLiveData<InvestmentBlockState> mutableLiveData = new MutableLiveData<>();
        this.IsEnabledMessageCompanion = mutableLiveData;
        this.Messages_gKt = mutableLiveData;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final InvestmentViewModel investmentViewModel = (InvestmentViewModel) objArr[0];
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = investmentViewModel.getCompositeDisposable();
        int iFlutterError = f.FlutterError();
        Single<InvestmentLists> singleObserveOn = investmentViewModel.IsEnabledMessage.FlutterError((String) ColorUtils(f.FlutterError(), new Object[]{investmentViewModel}, iFlutterError, f.FlutterError(), 785038637, -785038636, f.FlutterError())).subscribeOn(investmentViewModel.ToggleMessageCompanion).observeOn(investmentViewModel.WakelockPlusApiCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.home.investment.presentation.viewmodel.InvestmentViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 43;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    return (Unit) InvestmentViewModel.ColorUtils(f.FlutterError(), new Object[]{this.FlutterError}, f.FlutterError(), f.FlutterError(), -804801633, 804801639, f.FlutterError());
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<InvestmentLists> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.home.investment.presentation.viewmodel.InvestmentViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 51;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                InvestmentViewModel.WakelockPlusApi(function1, obj);
                if (i4 != 0) {
                    throw null;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.home.investment.presentation.viewmodel.InvestmentViewModel$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 15;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = InvestmentViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (InvestmentLists) obj);
                int i5 = FlutterError + 85;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 71 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        };
        Consumer<? super InvestmentLists> consumer = new Consumer() { // from class: br.com.xpinc.stock.home.investment.presentation.viewmodel.InvestmentViewModel$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 23;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                InvestmentViewModel.ColorUtils(function12, obj);
                int i5 = FlutterError + 31;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.home.investment.presentation.viewmodel.InvestmentViewModel$$ExternalSyntheticLambda6
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 95;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
                Unit unit = (Unit) InvestmentViewModel.ColorUtils(f.FlutterError(), new Object[]{this.ColorUtils, (Throwable) obj}, f.FlutterError(), f.FlutterError(), 1298228403, -1298228401, f.FlutterError());
                int i4 = IsEnabledMessage + 111;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.home.investment.presentation.viewmodel.InvestmentViewModel$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 37;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    InvestmentViewModel.ColorUtilsCompanion(function13, obj);
                    throw null;
                }
                InvestmentViewModel.ColorUtilsCompanion(function13, obj);
                int i4 = ColorUtilsCompanion + 115;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 43;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 88 / 0;
        }
        return null;
    }

    private static final Unit IsEnabledMessage(InvestmentViewModel investmentViewModel) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(investmentViewModel, "");
            investmentViewModel.IsEnabledMessageCompanion.setValue(InvestmentBlockState.Loading.INSTANCE);
            unit = Unit.INSTANCE;
            int i3 = 76 / 0;
        } else {
            Intrinsics.checkNotNullParameter(investmentViewModel, "");
            investmentViewModel.IsEnabledMessageCompanion.setValue(InvestmentBlockState.Loading.INSTANCE);
            unit = Unit.INSTANCE;
        }
        int i4 = ArtificialStackFrames + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 17 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 21;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 92 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ArtificialStackFrames + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtils(InvestmentViewModel investmentViewModel, InvestmentLists investmentLists) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentViewModel, "");
        if (investmentLists.isSuccess()) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            if (!investmentLists.getAssets().isEmpty()) {
                MutableLiveData<InvestmentBlockState> mutableLiveData = investmentViewModel.IsEnabledMessageCompanion;
                Intrinsics.checkNotNull(investmentLists);
                mutableLiveData.setValue(new InvestmentBlockState.Success(investmentLists, (String) ColorUtils(f.FlutterError(), new Object[]{investmentViewModel}, f.FlutterError(), f.FlutterError(), 785038637, -785038636, f.FlutterError())));
            } else {
                MutableLiveData<InvestmentBlockState> mutableLiveData2 = investmentViewModel.IsEnabledMessageCompanion;
                Intrinsics.checkNotNull(investmentLists);
                mutableLiveData2.setValue(new InvestmentBlockState.EmptyWatchlist(investmentLists, (String) ColorUtils(f.FlutterError(), new Object[]{investmentViewModel}, f.FlutterError(), f.FlutterError(), 785038637, -785038636, f.FlutterError())));
                int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
                ArtificialStackFrames = i4 % 128;
                int i5 = i4 % 2;
            }
        } else {
            investmentViewModel.IsEnabledMessageCompanion.setValue(InvestmentBlockState.Error.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit FlutterError(InvestmentViewModel investmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 25;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(investmentViewModel, "");
            investmentViewModel.IsEnabledMessageCompanion.setValue(InvestmentBlockState.Error.INSTANCE);
            CrashReporter crashReporter = investmentViewModel.ColorUtils;
            Intrinsics.checkNotNull(th);
            crashReporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(investmentViewModel, "");
        investmentViewModel.IsEnabledMessageCompanion.setValue(InvestmentBlockState.Error.INSTANCE);
        CrashReporter crashReporter2 = investmentViewModel.ColorUtils;
        Intrinsics.checkNotNull(th);
        crashReporter2.FlutterError(th);
        int i3 = 22 / 0;
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        InvestmentViewModel investmentViewModel = (InvestmentViewModel) objArr[0];
        String str = (String) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        if ((iIntValue & 1) != 0) {
            int i5 = i2 + 31;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            int i6 = i5 % 2;
            str = null;
        }
        investmentViewModel.IsEnabledMessage(str, false);
        int i7 = ArtificialStackFrames + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        int i8 = i7 % 2;
        return null;
    }

    public final void IsEnabledMessage(String str, boolean z) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        this.ToggleMessage = z;
        if (str == null) {
            str = this.WakelockPlusApi;
        }
        this.WakelockPlusApi = str;
        ColorUtilsCompanion(str, z);
        int i4 = ArtificialStackFrames + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtilsCompanion(final String str, final boolean z) {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<InvestmentLists> singleObserveOn = this.IsEnabledMessage.FlutterError(str).subscribeOn(this.ToggleMessageCompanion).observeOn(this.WakelockPlusApiCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.home.investment.presentation.viewmodel.InvestmentViewModel$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 11;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                InvestmentViewModel investmentViewModel = this.ColorUtils;
                if (i4 != 0) {
                    return InvestmentViewModel.IsEnabledMessageCompanion(investmentViewModel);
                }
                InvestmentViewModel.IsEnabledMessageCompanion(investmentViewModel);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<InvestmentLists> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.home.investment.presentation.viewmodel.InvestmentViewModel$$ExternalSyntheticLambda9
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 13;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                InvestmentViewModel.FlutterError(function1, obj);
                if (i4 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.home.investment.presentation.viewmodel.InvestmentViewModel$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 31;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                boolean z2 = z;
                if (i4 != 0) {
                    return InvestmentViewModel.FlutterError(z2, this, str, (InvestmentLists) obj);
                }
                InvestmentViewModel.FlutterError(z2, this, str, (InvestmentLists) obj);
                throw null;
            }
        };
        Consumer<? super InvestmentLists> consumer = new Consumer() { // from class: br.com.xpinc.stock.home.investment.presentation.viewmodel.InvestmentViewModel$$ExternalSyntheticLambda11
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 83;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    InvestmentViewModel.IsEnabledMessageCompanion(function12, obj);
                    obj2.hashCode();
                    throw null;
                }
                InvestmentViewModel.IsEnabledMessageCompanion(function12, obj);
                int i4 = IsEnabledMessageCompanion + 47;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return;
                }
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.home.investment.presentation.viewmodel.InvestmentViewModel$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 31;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                InvestmentViewModel investmentViewModel = this.ColorUtils;
                Throwable th = (Throwable) obj;
                if (i4 == 0) {
                    return InvestmentViewModel.ColorUtilsCompanion(investmentViewModel, th);
                }
                Unit unitColorUtilsCompanion = InvestmentViewModel.ColorUtilsCompanion(investmentViewModel, th);
                int i5 = 80 / 0;
                return unitColorUtilsCompanion;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.home.investment.presentation.viewmodel.InvestmentViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 15;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    InvestmentViewModel.IsEnabledMessage(function13, obj);
                    int i4 = 7 / 0;
                } else {
                    InvestmentViewModel.IsEnabledMessage(function13, obj);
                }
                int i5 = IsEnabledMessage + 53;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit FlutterError(InvestmentViewModel investmentViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(investmentViewModel, "");
            investmentViewModel.IsEnabledMessageCompanion.setValue(InvestmentBlockState.AssetsLoading.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(investmentViewModel, "");
        investmentViewModel.IsEnabledMessageCompanion.setValue(InvestmentBlockState.AssetsLoading.INSTANCE);
        int i3 = 36 / 0;
        return Unit.INSTANCE;
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ArtificialStackFrames + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final Unit IsEnabledMessage(boolean z, InvestmentViewModel investmentViewModel, String str, InvestmentLists investmentLists) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentViewModel, "");
        if (z) {
            investmentViewModel.ColorUtils(str);
        }
        if (!investmentLists.isSuccess()) {
            investmentViewModel.IsEnabledMessageCompanion.setValue(InvestmentBlockState.AssetsError.INSTANCE);
        } else {
            int i4 = ArtificialStackFrames + 3;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
            if (!investmentLists.getAssets().isEmpty()) {
                MutableLiveData<InvestmentBlockState> mutableLiveData = investmentViewModel.IsEnabledMessageCompanion;
                Intrinsics.checkNotNull(investmentLists);
                mutableLiveData.setValue(new InvestmentBlockState.Success(investmentLists, (String) ColorUtils(f.FlutterError(), new Object[]{investmentViewModel}, f.FlutterError(), f.FlutterError(), 785038637, -785038636, f.FlutterError())));
            } else if (z) {
                MutableLiveData<InvestmentBlockState> mutableLiveData2 = investmentViewModel.IsEnabledMessageCompanion;
                Intrinsics.checkNotNull(investmentLists);
                mutableLiveData2.setValue(new InvestmentBlockState.EmptyWatchlist(investmentLists, (String) ColorUtils(f.FlutterError(), new Object[]{investmentViewModel}, f.FlutterError(), f.FlutterError(), 785038637, -785038636, f.FlutterError())));
            } else {
                investmentViewModel.IsEnabledMessageCompanion.setValue(InvestmentBlockState.Empty.INSTANCE);
            }
        }
        return Unit.INSTANCE;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ArtificialStackFrames + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtils(InvestmentViewModel investmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(investmentViewModel, "");
            investmentViewModel.IsEnabledMessageCompanion.setValue(InvestmentBlockState.AssetsError.INSTANCE);
            CrashReporter crashReporter = investmentViewModel.ColorUtils;
            Intrinsics.checkNotNull(th);
            crashReporter.FlutterError(th);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(investmentViewModel, "");
        investmentViewModel.IsEnabledMessageCompanion.setValue(InvestmentBlockState.AssetsError.INSTANCE);
        CrashReporter crashReporter2 = investmentViewModel.ColorUtils;
        Intrinsics.checkNotNull(th);
        crashReporter2.FlutterError(th);
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        InvestmentViewModel investmentViewModel = (InvestmentViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 21;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            investmentViewModel.FlutterError.IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String strIsEnabledMessageCompanion = investmentViewModel.FlutterError.IsEnabledMessageCompanion();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 27 / 0;
        }
        return strIsEnabledMessageCompanion;
    }

    private void ColorUtils(String str) {
        Integer intOrNull;
        int i = 2 % 2;
        if (str != null) {
            intOrNull = StringsKt.toIntOrNull(str);
        } else {
            int i2 = ArtificialStackFrames + 95;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            int i3 = i2 % 2;
            intOrNull = null;
        }
        if (intOrNull != null) {
            this.FlutterError.IsEnabledMessage(Integer.parseInt(str));
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
            ArtificialStackFrames = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        ArtificialStackFrames = i6 % 128;
        int i7 = i6 % 2;
    }

    public final boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 93 / 0;
        }
        return zIsEnabledMessage;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        InvestmentViewModel investmentViewModel = (InvestmentViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            investmentViewModel.ColorUtilsCompanion.IsEnabledMessageCompanion();
            throw null;
        }
        investmentViewModel.ColorUtilsCompanion.IsEnabledMessageCompanion();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    public final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 5;
        ArtificialStackFrames = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.ColorUtilsCompanion.IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        this.ColorUtilsCompanion.IsEnabledMessage();
        int i3 = ArtificialStackFrames + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    public final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.ColorUtilsCompanion();
            int i3 = 93 / 0;
        } else {
            this.ColorUtilsCompanion.ColorUtilsCompanion();
        }
        int i4 = ArtificialStackFrames + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.ColorUtils();
        int i4 = ArtificialStackFrames + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtilsCompanion.ColorUtils(str);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 103;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtilsCompanion.FlutterError();
            throw null;
        }
        this.ColorUtilsCompanion.FlutterError();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void FlutterError(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtilsCompanion.ColorUtilsCompanion(str);
        int i4 = ArtificialStackFrames + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        InvestmentViewModel investmentViewModel = (InvestmentViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(investmentViewModel);
        if (i3 == 0) {
            int i4 = 40 / 0;
        }
        return unitIsEnabledMessage;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        InvestmentViewModel investmentViewModel = (InvestmentViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(investmentViewModel, th);
        if (i3 != 0) {
            int i4 = 29 / 0;
        }
        return unitFlutterError;
    }

    public final void WakelockPlusApiCompanion() {
        int iFlutterError = f.FlutterError();
        ColorUtils(f.FlutterError(), new Object[]{this}, iFlutterError, f.FlutterError(), 1417166406, -1417166399, f.FlutterError());
    }

    public final boolean FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 81;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.ToggleMessage;
        int i5 = i2 + 37;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 34 / 0;
        }
        return z;
    }

    public final LiveData<InvestmentBlockState> ColorUtils() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 99;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        LiveData<InvestmentBlockState> liveData = this.Messages_gKt;
        int i5 = i3 + 109;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 6 / 0;
        }
        return liveData;
    }

    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        String str = this.WakelockPlusApi;
        int i5 = i2 + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final void IsEnabledMessageCompanion() {
        int iFlutterError = f.FlutterError();
        ColorUtils(f.FlutterError(), new Object[]{this}, iFlutterError, f.FlutterError(), -611935591, 611935594, f.FlutterError());
    }

    private final String WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return (String) ColorUtils(f.FlutterError(), new Object[]{this}, f.FlutterError(), f.FlutterError(), 785038637, -785038636, f.FlutterError());
    }

    private static final void WakelockPlusApiCodec(Function1 function1, Object obj) {
        int iFlutterError = f.FlutterError();
        ColorUtils(f.FlutterError(), new Object[]{function1, obj}, iFlutterError, f.FlutterError(), -672888180, 672888184, f.FlutterError());
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int iFlutterError = f.FlutterError();
        ColorUtils(f.FlutterError(), new Object[]{function1, obj}, iFlutterError, f.FlutterError(), -1756600708, 1756600713, f.FlutterError());
    }

    public static /* synthetic */ Unit IsEnabledMessage(InvestmentViewModel investmentViewModel, Throwable th) {
        return (Unit) ColorUtils(f.FlutterError(), new Object[]{investmentViewModel, th}, f.FlutterError(), f.FlutterError(), 1298228403, -1298228401, f.FlutterError());
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(InvestmentViewModel investmentViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(investmentViewModel);
        int i4 = ArtificialStackFrames + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return unitFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        int iFlutterError = f.FlutterError();
        ColorUtils(f.FlutterError(), new Object[]{function1, obj}, iFlutterError, f.FlutterError(), -1756600708, 1756600713, f.FlutterError());
        int i4 = ArtificialStackFrames + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(InvestmentViewModel investmentViewModel, InvestmentLists investmentLists) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 5;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(investmentViewModel, investmentLists);
        int i4 = ArtificialStackFrames + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit FlutterError(boolean z, InvestmentViewModel investmentViewModel, String str, InvestmentLists investmentLists) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(z, investmentViewModel, str, investmentLists);
        if (i3 == 0) {
            int i4 = 57 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(InvestmentViewModel investmentViewModel) {
        return (Unit) ColorUtils(f.FlutterError(), new Object[]{investmentViewModel}, f.FlutterError(), f.FlutterError(), -804801633, 804801639, f.FlutterError());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(InvestmentViewModel investmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 121;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(investmentViewModel, th);
            throw null;
        }
        Unit unitColorUtils = ColorUtils(investmentViewModel, th);
        int i3 = ArtificialStackFrames + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 5 / 0;
        }
        return unitColorUtils;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            int iFlutterError = f.FlutterError();
            ColorUtils(f.FlutterError(), new Object[]{function1, obj}, iFlutterError, f.FlutterError(), -672888180, 672888184, f.FlutterError());
            throw null;
        }
        int iFlutterError2 = f.FlutterError();
        ColorUtils(f.FlutterError(), new Object[]{function1, obj}, iFlutterError2, f.FlutterError(), -672888180, 672888184, f.FlutterError());
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 25;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        int i4 = ArtificialStackFrames + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        if (i3 != 0) {
            int i4 = 71 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 41;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        if (i3 != 0) {
            int i4 = 73 / 0;
        }
    }
}
