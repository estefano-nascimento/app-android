package br.com.xpinc.stock.home.presentation.viewmodel;

import android.content.res.Resources;
import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda6;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.commonsui.onboarding.presentation.model.StockOnboardingItems;
import br.com.xpinc.stock.commonsui.onboarding.presentation.model.StockOnboardingUIModel;
import br.com.xpinc.stock.home.R;
import br.com.xpinc.stock.home.data.model.DefaultHomeResponseKt;
import br.com.xpinc.stock.home.data.model.Home;
import br.com.xpinc.stock.home.domain.HomeInteractor;
import br.com.xpinc.stock.home.domain.model.SimpleBanner;
import br.com.xpinc.stock.home.presentation.viewmodel.ScreenState;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B5\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0014\u0010\u0012\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u0014\u0010\u0014\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001dR\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001f8\u0007¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0016\u0010\""}, d2 = {"Lbr/com/xpinc/stock/home/presentation/viewmodel/HomeViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lbr/com/xpinc/stock/home/domain/HomeInteractor;", "p2", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p3", "Landroid/content/res/Resources;", "p4", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/stock/home/domain/HomeInteractor;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Landroid/content/res/Resources;)V", "", "ColorUtilsCompanion", "()V", "ColorUtils", "Lbr/com/xpinc/stock/commonsui/onboarding/presentation/model/StockOnboardingItems;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/commonsui/onboarding/presentation/model/StockOnboardingItems;", "IsEnabledMessage", "Lio/reactivex/Scheduler;", "FlutterError", "Lbr/com/xpinc/stock/home/domain/HomeInteractor;", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "ToggleMessageCompanion", "Landroid/content/res/Resources;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/home/presentation/viewmodel/ScreenState;", "Landroidx/lifecycle/MutableLiveData;", "ToggleMessage", "Landroidx/lifecycle/LiveData;", "WakelockPlusApi", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HomeViewModel extends BaseViewModel {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final HomeInteractor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableLiveData<ScreenState> ToggleMessage;
    private final CrashReporter IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Resources ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final LiveData<ScreenState> ToggleMessageCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i2;
        int i9 = ~(i7 | i8);
        int i10 = i5 | i9;
        int i11 = (~(i7 | i5)) | i9 | (~(i8 | i5));
        int i12 = ~((~i5) | i | i2);
        int i13 = i + i2 + i3 + ((-2027816600) * i6) + ((-1234684791) * i4);
        int i14 = i13 * i13;
        int i15 = (i * (-132237830)) + 1711013888 + ((-132237830) * i2) + (i10 * 228444679) + (228444679 * i11) + ((-228444679) * i12) + (96206848 * i3) + (811597824 * i6) + (1100742656 * i4) + (1751056384 * i14);
        int i16 = ((i * 572746074) - 905264446) + (i2 * 572746074) + (i10 * (-489)) + (i11 * (-489)) + (i12 * 489) + (i3 * 572745585) + (i6 * 982511336) + (i4 * (-774025351)) + (i14 * 1257177088);
        int i17 = i15 + (i16 * i16 * 1874919424);
        if (i17 != 1) {
            return i17 != 2 ? i17 != 3 ? i17 != 4 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr) : FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
        }
        HomeViewModel homeViewModel = (HomeViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i18 = 2 % 2;
        Intrinsics.checkNotNullParameter(homeViewModel, "");
        CrashReporter crashReporter = homeViewModel.IsEnabledMessage;
        Intrinsics.checkNotNull(th);
        crashReporter.FlutterError(th);
        homeViewModel.ToggleMessage.setValue(new ScreenState.Success(DefaultHomeResponseKt.getDEFAULT_HOME()));
        Unit unit = Unit.INSTANCE;
        int i19 = WakelockPlusApiCompanion + 63;
        Messages_gKt = i19 % 128;
        int i20 = i19 % 2;
        return unit;
    }

    @Inject
    public HomeViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, HomeInteractor homeInteractor, CrashReporter crashReporter, Resources resources) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(homeInteractor, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(resources, "");
        this.ColorUtils = scheduler;
        this.FlutterError = scheduler2;
        this.IsEnabledMessageCompanion = homeInteractor;
        this.IsEnabledMessage = crashReporter;
        this.ColorUtilsCompanion = resources;
        MutableLiveData<ScreenState> mutableLiveData = new MutableLiveData<>();
        this.ToggleMessage = mutableLiveData;
        this.ToggleMessageCompanion = mutableLiveData;
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<Home> singleObserveOn = this.IsEnabledMessageCompanion.IsEnabledMessage().subscribeOn(this.FlutterError).observeOn(this.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.home.presentation.viewmodel.HomeViewModel$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 49;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    HomeViewModel.FlutterError(this.IsEnabledMessage);
                    throw null;
                }
                Unit unitFlutterError = HomeViewModel.FlutterError(this.IsEnabledMessage);
                int i4 = FlutterError + 75;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitFlutterError;
            }
        };
        Single<Home> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.home.presentation.viewmodel.HomeViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 43;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                HomeViewModel.IsEnabledMessageCompanion(function1, obj);
                int i5 = ColorUtilsCompanion + 1;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 68 / 0;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.home.presentation.viewmodel.HomeViewModel$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 121;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = HomeViewModel.ColorUtilsCompanion(this.ColorUtils, (Home) obj);
                int i5 = IsEnabledMessage + 71;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        };
        Consumer<? super Home> consumer = new Consumer() { // from class: br.com.xpinc.stock.home.presentation.viewmodel.HomeViewModel$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 121;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                HomeViewModel.IsEnabledMessage(function12, obj);
                int i5 = IsEnabledMessageCompanion + 61;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.home.presentation.viewmodel.HomeViewModel$$ExternalSyntheticLambda8
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 121;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) HomeViewModel.ColorUtilsCompanion(173734917, new Object[]{this.IsEnabledMessage, (Throwable) obj}, -173734913, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError());
                int i5 = FlutterError + 27;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.home.presentation.viewmodel.HomeViewModel$$ExternalSyntheticLambda9
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 75;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    HomeViewModel.ColorUtilsCompanion(-912165604, new Object[]{function13, obj}, 912165607, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError());
                } else {
                    HomeViewModel.ColorUtilsCompanion(-912165604, new Object[]{function13, obj}, 912165607, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError());
                    int i4 = 26 / 0;
                }
            }
        }));
        int i2 = WakelockPlusApiCompanion + 37;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(HomeViewModel homeViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 19;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(homeViewModel, "");
        homeViewModel.ToggleMessage.setValue(ScreenState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 59;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 81;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 105;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessage(HomeViewModel homeViewModel, Home home) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(homeViewModel, "");
        MutableLiveData<ScreenState> mutableLiveData = homeViewModel.ToggleMessage;
        Intrinsics.checkNotNull(home);
        mutableLiveData.setValue(new ScreenState.Success(home));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanion + 103;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = 93 / 0;
        return null;
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<SimpleBanner> singleObserveOn = this.IsEnabledMessageCompanion.FlutterError().subscribeOn(this.FlutterError).observeOn(this.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.home.presentation.viewmodel.HomeViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 39;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                HomeViewModel homeViewModel = this.ColorUtils;
                SimpleBanner simpleBanner = (SimpleBanner) obj;
                if (i4 == 0) {
                    return HomeViewModel.IsEnabledMessage(homeViewModel, simpleBanner);
                }
                HomeViewModel.IsEnabledMessage(homeViewModel, simpleBanner);
                throw null;
            }
        };
        Consumer<? super SimpleBanner> consumer = new Consumer() { // from class: br.com.xpinc.stock.home.presentation.viewmodel.HomeViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 11;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                HomeViewModel.ColorUtils(function1, obj);
                int i5 = IsEnabledMessageCompanion + 47;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.home.presentation.viewmodel.HomeViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 5;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = HomeViewModel.IsEnabledMessageCompanion(this.IsEnabledMessage, (Throwable) obj);
                int i5 = IsEnabledMessageCompanion + 7;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 32 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.home.presentation.viewmodel.HomeViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 121;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                HomeViewModel.ColorUtilsCompanion(-1461741863, new Object[]{function12, obj}, 1461741865, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError());
                int i5 = ColorUtilsCompanion + 77;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 55 / 0;
                }
            }
        }));
        int i2 = Messages_gKt + 117;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 94 / 0;
        }
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 57;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtilsCompanion(HomeViewModel homeViewModel, SimpleBanner simpleBanner) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(homeViewModel, "");
        MutableLiveData<ScreenState> mutableLiveData = homeViewModel.ToggleMessage;
        Intrinsics.checkNotNull(simpleBanner);
        mutableLiveData.setValue(new ScreenState.SuccessSimpleBanner(simpleBanner));
        Unit unit = Unit.INSTANCE;
        int i2 = Messages_gKt + 15;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanion + 41;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit IsEnabledMessage(HomeViewModel homeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(homeViewModel, "");
            CrashReporter crashReporter = homeViewModel.IsEnabledMessage;
            Intrinsics.checkNotNull(th);
            crashReporter.FlutterError(th);
            homeViewModel.ToggleMessage.setValue(ScreenState.ErrorSimpleBanner.INSTANCE);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(homeViewModel, "");
        CrashReporter crashReporter2 = homeViewModel.IsEnabledMessage;
        Intrinsics.checkNotNull(th);
        crashReporter2.FlutterError(th);
        homeViewModel.ToggleMessage.setValue(ScreenState.ErrorSimpleBanner.INSTANCE);
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanion + 123;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 70 / 0;
        }
        return unit2;
    }

    public final StockOnboardingItems IsEnabledMessageCompanion() {
        int i = 2 % 2;
        String string = this.ColorUtilsCompanion.getString(R.string.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.ColorUtilsCompanion.getString(R.string.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        StockOnboardingUIModel stockOnboardingUIModel = new StockOnboardingUIModel(string, string2, R.drawable.ColorUtilsCompanion, null, 8, null);
        String string3 = this.ColorUtilsCompanion.getString(R.string.Messages_gKt);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        String string4 = this.ColorUtilsCompanion.getString(R.string.WakelockPlusApiCompanion);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        StockOnboardingUIModel stockOnboardingUIModel2 = new StockOnboardingUIModel(string3, string4, R.drawable.IsEnabledMessage, null, 8, null);
        String string5 = this.ColorUtilsCompanion.getString(R.string.ToggleMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string5, "");
        String string6 = this.ColorUtilsCompanion.getString(R.string.WakelockPlusApi);
        Intrinsics.checkNotNullExpressionValue(string6, "");
        StockOnboardingUIModel stockOnboardingUIModel3 = new StockOnboardingUIModel(string5, string6, R.drawable.IsEnabledMessageCompanion, null, 8, null);
        String string7 = this.ColorUtilsCompanion.getString(R.string.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string7, "");
        String string8 = this.ColorUtilsCompanion.getString(R.string.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(string8, "");
        StockOnboardingItems stockOnboardingItems = new StockOnboardingItems(CollectionsKt.listOf((Object[]) new StockOnboardingUIModel[]{stockOnboardingUIModel, stockOnboardingUIModel2, stockOnboardingUIModel3, new StockOnboardingUIModel(string7, string8, R.drawable.FlutterError, this.ColorUtilsCompanion.getString(R.string.FlutterError))}));
        int i2 = Messages_gKt + 35;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return stockOnboardingItems;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        this.ToggleMessage.setValue(new ScreenState.ShowTutorial(this.IsEnabledMessageCompanion.ColorUtilsCompanion()));
        int i2 = Messages_gKt + 55;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        HomeViewModel homeViewModel = (HomeViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 71;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unit = (Unit) ColorUtilsCompanion(-870162088, new Object[]{homeViewModel, th}, 870162089, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError());
        int i3 = Messages_gKt + 101;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(538513284, new Object[]{function1, obj}, -538513284, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError());
            return null;
        }
        ColorUtilsCompanion(538513284, new Object[]{function1, obj}, -538513284, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError());
        int i3 = 76 / 0;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        Messages_gKt(function1, obj);
        if (i3 == 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    public final LiveData<ScreenState> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 11;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        LiveData<ScreenState> liveData = this.ToggleMessageCompanion;
        int i4 = i2 + 51;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return liveData;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        ColorUtilsCompanion(538513284, new Object[]{function1, obj}, -538513284, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError());
    }

    private static final Unit FlutterError(HomeViewModel homeViewModel, Throwable th) {
        return (Unit) ColorUtilsCompanion(-870162088, new Object[]{homeViewModel, th}, 870162089, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError());
    }

    public static /* synthetic */ Unit IsEnabledMessage(HomeViewModel homeViewModel, SimpleBanner simpleBanner) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(homeViewModel, simpleBanner);
        if (i3 != 0) {
            int i4 = 24 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(function1, obj);
        int i4 = Messages_gKt + 27;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 97 / 0;
        }
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(function1, obj);
        if (i3 != 0) {
            int i4 = 66 / 0;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(HomeViewModel homeViewModel, Throwable th) {
        return (Unit) ColorUtilsCompanion(173734917, new Object[]{homeViewModel, th}, -173734913, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError());
    }

    public static /* synthetic */ Unit FlutterError(HomeViewModel homeViewModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(homeViewModel);
        int i4 = WakelockPlusApiCompanion + 121;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(HomeViewModel homeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 51;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(homeViewModel, th);
        int i4 = Messages_gKt + 93;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(HomeViewModel homeViewModel, Home home) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(homeViewModel, home);
        int i4 = WakelockPlusApiCompanion + 119;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 71 / 0;
        }
        return unitIsEnabledMessage;
    }
}
