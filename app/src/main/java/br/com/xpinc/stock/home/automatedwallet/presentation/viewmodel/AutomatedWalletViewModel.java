package br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.home.automatedwallet.data.model.AutomatedWallet;
import br.com.xpinc.stock.home.automatedwallet.domain.AutomatedWalletAnalytics;
import br.com.xpinc.stock.home.automatedwallet.domain.AutomatedWalletInteractor;
import br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel.ScreenState;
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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B5\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u000fJ\r\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u000fJ\r\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0014\u0010\u0011\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R\u0014\u0010\u0013\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0014\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001aR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001dR\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001f8\u0007¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0016\u0010\""}, d2 = {"Lbr/com/xpinc/stock/home/automatedwallet/presentation/viewmodel/AutomatedWalletViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lbr/com/xpinc/stock/home/automatedwallet/domain/AutomatedWalletInteractor;", "p2", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p3", "Lbr/com/xpinc/stock/home/automatedwallet/domain/AutomatedWalletAnalytics;", "p4", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/stock/home/automatedwallet/domain/AutomatedWalletInteractor;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Lbr/com/xpinc/stock/home/automatedwallet/domain/AutomatedWalletAnalytics;)V", "", "IsEnabledMessage", "()V", "", "ColorUtils", "(Ljava/lang/String;)V", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Lio/reactivex/Scheduler;", "FlutterError", "Lbr/com/xpinc/stock/home/automatedwallet/domain/AutomatedWalletInteractor;", "ToggleMessageCompanion", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "Lbr/com/xpinc/stock/home/automatedwallet/domain/AutomatedWalletAnalytics;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/home/automatedwallet/presentation/viewmodel/ScreenState;", "Landroidx/lifecycle/MutableLiveData;", "Messages_gKt", "Landroidx/lifecycle/LiveData;", "WakelockPlusApi", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AutomatedWalletViewModel extends BaseViewModel {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableLiveData<ScreenState> Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AutomatedWalletInteractor ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AutomatedWalletAnalytics IsEnabledMessageCompanion;
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final CrashReporter ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final LiveData<ScreenState> ToggleMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~(i7 | i3);
        int i9 = ~(i | i3);
        int i10 = ~i;
        int i11 = ~i3;
        int i12 = i8 | i9 | (~(i10 | i11 | i2));
        int i13 = i8 | (~(i7 | i)) | i9;
        int i14 = (~(i3 | i2)) | (~(i10 | i3)) | (~(i7 | i11 | i));
        int i15 = i2 + i + i5 + (1880080305 * i4) + (458392769 * i6);
        int i16 = i15 * i15;
        int i17 = ((766573918 * i2) - Integer.MIN_VALUE) + (1582236324 * i) + (i12 * (-407831203)) + (815662406 * i13) + ((-407831203) * i14) + (1174405120 * i5) + (1711276032 * i4) + ((-973078528) * i6) + (68288512 * i16);
        int i18 = ((i2 * 319678698) - 2002258816) + (i * 319678284) + (i12 * 207) + (i13 * (-414)) + (i14 * 207) + (i5 * 319678491) + (i4 * (-161570901)) + (i6 * (-1160779685)) + (i16 * (-1109000192));
        int i19 = i17 + (i18 * i18 * (-1432485888));
        return i19 != 1 ? i19 != 2 ? IsEnabledMessage(objArr) : FlutterError(objArr) : ColorUtils(objArr);
    }

    @Inject
    public AutomatedWalletViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, AutomatedWalletInteractor automatedWalletInteractor, CrashReporter crashReporter, AutomatedWalletAnalytics automatedWalletAnalytics) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(automatedWalletInteractor, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(automatedWalletAnalytics, "");
        this.FlutterError = scheduler;
        this.IsEnabledMessage = scheduler2;
        this.ColorUtils = automatedWalletInteractor;
        this.ColorUtilsCompanion = crashReporter;
        this.IsEnabledMessageCompanion = automatedWalletAnalytics;
        MutableLiveData<ScreenState> mutableLiveData = new MutableLiveData<>(ScreenState.Loading.INSTANCE);
        this.Messages_gKt = mutableLiveData;
        this.ToggleMessageCompanion = mutableLiveData;
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<AutomatedWallet> singleObserveOn = this.ColorUtils.ColorUtilsCompanion().subscribeOn(this.IsEnabledMessage).observeOn(this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel.AutomatedWalletViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 13;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AutomatedWalletViewModel automatedWalletViewModel = this.ColorUtilsCompanion;
                if (i4 == 0) {
                    return AutomatedWalletViewModel.ColorUtilsCompanion(automatedWalletViewModel);
                }
                Unit unitColorUtilsCompanion = AutomatedWalletViewModel.ColorUtilsCompanion(automatedWalletViewModel);
                int i5 = 61 / 0;
                return unitColorUtilsCompanion;
            }
        };
        Single<AutomatedWallet> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel.AutomatedWalletViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 69;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AutomatedWalletViewModel.ColorUtils(function1, obj);
                if (i4 != 0) {
                    int i5 = 89 / 0;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel.AutomatedWalletViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 53;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                AutomatedWalletViewModel automatedWalletViewModel = this.ColorUtils;
                AutomatedWallet automatedWallet = (AutomatedWallet) obj;
                if (i4 == 0) {
                    return AutomatedWalletViewModel.IsEnabledMessageCompanion(automatedWalletViewModel, automatedWallet);
                }
                AutomatedWalletViewModel.IsEnabledMessageCompanion(automatedWalletViewModel, automatedWallet);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super AutomatedWallet> consumer = new Consumer() { // from class: br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel.AutomatedWalletViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 95;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    AutomatedWalletViewModel.IsEnabledMessage(function12, obj);
                    throw null;
                }
                AutomatedWalletViewModel.IsEnabledMessage(function12, obj);
                int i4 = IsEnabledMessageCompanion + 47;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 14 / 0;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel.AutomatedWalletViewModel$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 103;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = AutomatedWalletViewModel.FlutterError(this.ColorUtils, (Throwable) obj);
                int i5 = IsEnabledMessage + 45;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel.AutomatedWalletViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 109;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AutomatedWalletViewModel.ColorUtilsCompanion(function13, obj);
                int i5 = ColorUtilsCompanion + 97;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = WakelockPlusApiCompanion + 7;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        AutomatedWalletViewModel automatedWalletViewModel = (AutomatedWalletViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(automatedWalletViewModel, "");
        automatedWalletViewModel.Messages_gKt.setValue(ScreenState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 37;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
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

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = Messages_gKt + 53;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 2 / 0;
        }
    }

    private static final Unit IsEnabledMessage(AutomatedWalletViewModel automatedWalletViewModel, AutomatedWallet automatedWallet) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(automatedWalletViewModel, "");
        MutableLiveData<ScreenState> mutableLiveData = automatedWalletViewModel.Messages_gKt;
        Intrinsics.checkNotNull(automatedWallet);
        mutableLiveData.setValue(new ScreenState.Success(automatedWallet));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanion + 27;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanion + 99;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static final Unit IsEnabledMessageCompanion(AutomatedWalletViewModel automatedWalletViewModel, Throwable th) {
        Unit unit;
        int i = 2 % 2;
        int i2 = Messages_gKt + 65;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(automatedWalletViewModel, "");
            automatedWalletViewModel.Messages_gKt.setValue(ScreenState.Error.INSTANCE);
            CrashReporter crashReporter = automatedWalletViewModel.ColorUtilsCompanion;
            Intrinsics.checkNotNull(th);
            crashReporter.FlutterError(th);
            unit = Unit.INSTANCE;
            int i3 = 57 / 0;
        } else {
            Intrinsics.checkNotNullParameter(automatedWalletViewModel, "");
            automatedWalletViewModel.Messages_gKt.setValue(ScreenState.Error.INSTANCE);
            CrashReporter crashReporter2 = automatedWalletViewModel.ColorUtilsCompanion;
            Intrinsics.checkNotNull(th);
            crashReporter2.FlutterError(th);
            unit = Unit.INSTANCE;
        }
        int i4 = Messages_gKt + 59;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 94 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        AutomatedWalletViewModel automatedWalletViewModel = (AutomatedWalletViewModel) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (str == null) {
            return null;
        }
        automatedWalletViewModel.IsEnabledMessageCompanion.IsEnabledMessage(str);
        int i4 = WakelockPlusApiCompanion + 7;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.ColorUtils();
            throw null;
        }
        this.IsEnabledMessageCompanion.ColorUtils();
        int i3 = WakelockPlusApiCompanion + 119;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 89;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion();
            int i3 = 14 / 0;
        } else {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        }
        int i4 = Messages_gKt + 33;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 79;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion.IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.IsEnabledMessageCompanion.IsEnabledMessage();
        int i3 = Messages_gKt + 49;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void ColorUtils(String p0) {
        IsEnabledMessageCompanion(new Object[]{this, p0}, -1762411929, 1762411930, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError());
    }

    public final LiveData<ScreenState> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 107;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        LiveData<ScreenState> liveData = this.ToggleMessageCompanion;
        int i5 = i2 + 53;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return liveData;
        }
        throw null;
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        IsEnabledMessageCompanion(new Object[]{function1, obj}, 1004065419, -1004065419, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError());
    }

    private static final Unit ColorUtils(AutomatedWalletViewModel automatedWalletViewModel) {
        return (Unit) IsEnabledMessageCompanion(new Object[]{automatedWalletViewModel}, -1005085052, 1005085054, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(AutomatedWalletViewModel automatedWalletViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessageCompanion(new Object[]{automatedWalletViewModel}, -1005085052, 1005085054, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError());
        int i4 = Messages_gKt + 13;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(new Object[]{function1, obj}, 1004065419, -1004065419, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError());
            return;
        }
        IsEnabledMessageCompanion(new Object[]{function1, obj}, 1004065419, -1004065419, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError());
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 111;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = Messages_gKt + 87;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 13 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(AutomatedWalletViewModel automatedWalletViewModel, AutomatedWallet automatedWallet) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(automatedWalletViewModel, automatedWallet);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(automatedWalletViewModel, automatedWallet);
        int i3 = WakelockPlusApiCompanion + 123;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 51;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        int i4 = WakelockPlusApiCompanion + 3;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(AutomatedWalletViewModel automatedWalletViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 77;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(automatedWalletViewModel, th);
        int i4 = WakelockPlusApiCompanion + 25;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }
}
