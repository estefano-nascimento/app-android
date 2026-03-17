package br.com.xpinc.stock.home.quickaccess.presentation.viewmodel;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.home.quickaccess.data.model.QuickAccess;
import br.com.xpinc.stock.home.quickaccess.domain.QuickAccessAnalytics;
import br.com.xpinc.stock.home.quickaccess.domain.QuickAccessInteractor;
import br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.ScreenState;
import com.jakewharton.rxbinding2.widget.RxToolbar$$ExternalSyntheticLambda1;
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
import okhttp3.internal.http.StatusLine;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B5\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u000fJ\r\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u000fJ\r\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017R\u0014\u0010\u0011\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0013\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001aR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001dR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001f8\u0007¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b\u0016\u0010!"}, d2 = {"Lbr/com/xpinc/stock/home/quickaccess/presentation/viewmodel/QuickAccessViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lbr/com/xpinc/stock/home/quickaccess/domain/QuickAccessInteractor;", "p2", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p3", "Lbr/com/xpinc/stock/home/quickaccess/domain/QuickAccessAnalytics;", "p4", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/stock/home/quickaccess/domain/QuickAccessInteractor;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Lbr/com/xpinc/stock/home/quickaccess/domain/QuickAccessAnalytics;)V", "", "IsEnabledMessage", "()V", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "FlutterError", "ColorUtils", "Lio/reactivex/Scheduler;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/home/quickaccess/domain/QuickAccessInteractor;", "Messages_gKt", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "Lbr/com/xpinc/stock/home/quickaccess/domain/QuickAccessAnalytics;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/home/quickaccess/presentation/viewmodel/ScreenState;", "Landroidx/lifecycle/MutableLiveData;", "WakelockPlusApiCompanion", "Landroidx/lifecycle/LiveData;", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "ToggleMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuickAccessViewModel extends BaseViewModel {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableLiveData<ScreenState> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Scheduler ColorUtils;
    private final QuickAccessAnalytics FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final QuickAccessInteractor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final CrashReporter ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final LiveData<ScreenState> ToggleMessage;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = (~i5) | i7;
        int i9 = ~i8;
        int i10 = (~(i7 | i6)) | i9;
        int i11 = (~(i7 | (~i6) | i5)) | (~(i8 | i6)) | (~(i2 | i6 | i5));
        int i12 = (~(i5 | i2)) | i6 | i9;
        int i13 = i2 + i6 + i3 + (5090439 * i4) + ((-1076018391) * i);
        int i14 = i13 * i13;
        int i15 = ((1425068070 * i2) - 1475346432) + (1088368604 * i6) + (i10 * (-168349733)) + ((-168349733) * i11) + (168349733 * i12) + (1256718336 * i3) + (1616379904 * i4) + ((-1222115328) * i) + (1028194304 * i14);
        int i16 = (i2 * (-1092730454)) + 799718796 + (i6 * (-1092731068)) + (i10 * (-307)) + (i11 * (-307)) + (i12 * StatusLine.HTTP_TEMP_REDIRECT) + (i3 * (-1092730761)) + (i4 * 1582232257) + (i * 741505039) + (i14 * (-1125187584));
        int i17 = i15 + (i16 * i16 * (-410583040));
        return i17 != 1 ? i17 != 2 ? ColorUtilsCompanion(objArr) : FlutterError(objArr) : IsEnabledMessage(objArr);
    }

    @Inject
    public QuickAccessViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, QuickAccessInteractor quickAccessInteractor, CrashReporter crashReporter, QuickAccessAnalytics quickAccessAnalytics) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(quickAccessInteractor, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(quickAccessAnalytics, "");
        this.ColorUtils = scheduler;
        this.IsEnabledMessage = scheduler2;
        this.IsEnabledMessageCompanion = quickAccessInteractor;
        this.ColorUtilsCompanion = crashReporter;
        this.FlutterError = quickAccessAnalytics;
        MutableLiveData<ScreenState> mutableLiveData = new MutableLiveData<>(ScreenState.Loading.INSTANCE);
        this.WakelockPlusApiCompanion = mutableLiveData;
        this.ToggleMessage = mutableLiveData;
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<QuickAccess> singleObserveOn = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion().subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.QuickAccessViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 13;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    QuickAccessViewModel.ColorUtils(this.FlutterError);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtils = QuickAccessViewModel.ColorUtils(this.FlutterError);
                int i4 = ColorUtils + 63;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtils;
            }
        };
        Single<QuickAccess> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.QuickAccessViewModel$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 85;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                QuickAccessViewModel.ColorUtilsCompanion(function1, obj);
                if (i4 != 0) {
                    throw null;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.QuickAccessViewModel$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitColorUtils;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 31;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    unitColorUtils = QuickAccessViewModel.ColorUtils(this.ColorUtils, (QuickAccess) obj);
                    int i4 = 34 / 0;
                } else {
                    unitColorUtils = QuickAccessViewModel.ColorUtils(this.ColorUtils, (QuickAccess) obj);
                }
                int i5 = IsEnabledMessage + 119;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        };
        Consumer<? super QuickAccess> consumer = new Consumer() { // from class: br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.QuickAccessViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 83;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                QuickAccessViewModel.FlutterError(function12, obj);
                if (i4 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.QuickAccessViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 15;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                QuickAccessViewModel quickAccessViewModel = this.IsEnabledMessage;
                Throwable th = (Throwable) obj;
                if (i4 != 0) {
                    return QuickAccessViewModel.ColorUtils(quickAccessViewModel, th);
                }
                QuickAccessViewModel.ColorUtils(quickAccessViewModel, th);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.QuickAccessViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 85;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                QuickAccessViewModel.ColorUtils(function13, obj);
                if (i4 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = WakelockPlusApi + 113;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(QuickAccessViewModel quickAccessViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 79;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(quickAccessViewModel, "");
        quickAccessViewModel.WakelockPlusApiCompanion.setValue(ScreenState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 47;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 91;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 115;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 79;
        ToggleMessageCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ToggleMessageCompanion + 101;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static final Unit IsEnabledMessage(QuickAccessViewModel quickAccessViewModel, QuickAccess quickAccess) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(quickAccessViewModel, "");
        MutableLiveData<ScreenState> mutableLiveData = quickAccessViewModel.WakelockPlusApiCompanion;
        Intrinsics.checkNotNull(quickAccess);
        mutableLiveData.setValue(new ScreenState.Success(quickAccess));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApi + 83;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 25 / 0;
        }
        return unit;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 51 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ToggleMessageCompanion + 111;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        QuickAccessViewModel quickAccessViewModel = (QuickAccessViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 43;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(quickAccessViewModel, "");
            quickAccessViewModel.WakelockPlusApiCompanion.setValue(ScreenState.Error.INSTANCE);
            CrashReporter crashReporter = quickAccessViewModel.ColorUtilsCompanion;
            Intrinsics.checkNotNull(th);
            crashReporter.FlutterError(th);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(quickAccessViewModel, "");
        quickAccessViewModel.WakelockPlusApiCompanion.setValue(ScreenState.Error.INSTANCE);
        CrashReporter crashReporter2 = quickAccessViewModel.ColorUtilsCompanion;
        Intrinsics.checkNotNull(th);
        crashReporter2.FlutterError(th);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessageCompanion + 115;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    public final void ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 17;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError.IsEnabledMessageCompanion(p0);
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.IsEnabledMessageCompanion(p0);
        int i3 = WakelockPlusApi + 89;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 35;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            this.FlutterError.FlutterError();
        } else {
            this.FlutterError.FlutterError();
            throw null;
        }
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 41;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            this.FlutterError.ColorUtilsCompanion();
        } else {
            this.FlutterError.ColorUtilsCompanion();
            int i3 = 47 / 0;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        QuickAccessViewModel quickAccessViewModel = (QuickAccessViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 71;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        quickAccessViewModel.FlutterError.ColorUtils();
        int i4 = WakelockPlusApi + 99;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final void ColorUtilsCompanion() {
        int iColorUtilsCompanion = RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion();
        ColorUtils(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), 387632887, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), new Object[]{this}, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), iColorUtilsCompanion, -387632885);
    }

    public final LiveData<ScreenState> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LiveData<ScreenState> liveData = this.ToggleMessage;
        if (i3 == 0) {
            int i4 = 3 / 0;
        }
        return liveData;
    }

    private static final Unit IsEnabledMessage(QuickAccessViewModel quickAccessViewModel, Throwable th) {
        return (Unit) ColorUtils(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), -697644599, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), new Object[]{quickAccessViewModel, th}, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), 697644600);
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int iColorUtilsCompanion = RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion();
        ColorUtils(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), -360110329, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), new Object[]{function1, obj}, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), iColorUtilsCompanion, 360110329);
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 53;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion();
        ColorUtils(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), -360110329, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), new Object[]{function1, obj}, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), iColorUtilsCompanion, 360110329);
        int i4 = ToggleMessageCompanion + 79;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        int i4 = WakelockPlusApi + 87;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(QuickAccessViewModel quickAccessViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 61;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(quickAccessViewModel);
        if (i3 != 0) {
            int i4 = 26 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit ColorUtils(QuickAccessViewModel quickAccessViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion();
        Unit unit = (Unit) ColorUtils(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), -697644599, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), new Object[]{quickAccessViewModel, th}, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), iColorUtilsCompanion, 697644600);
        int i4 = WakelockPlusApi + 33;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 37 / 0;
        }
        return unit;
    }

    public static /* synthetic */ Unit ColorUtils(QuickAccessViewModel quickAccessViewModel, QuickAccess quickAccess) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(quickAccessViewModel, quickAccess);
        if (i3 == 0) {
            int i4 = 69 / 0;
        }
        int i5 = ToggleMessageCompanion + 99;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
