package br.com.xpinc.stock.trading.newturbotrade.terms.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.trading.newturbotrade.terms.data.StockTurboTradingTermRepository;
import br.com.xpinc.stock.trading.newturbotrade.terms.domain.StockTurboTradingTermAnalytics;
import br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermState;
import com.google.common.primitives.ImmutableDoubleArray;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B=\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\b8\u0006¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0012\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001cR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0007¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001a\u0010\""}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/terms/presentation/StockTurboTradingTermViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/data/StockTurboTradingTermRepository;", "p0", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/domain/StockTurboTradingTermAnalytics;", "p1", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p2", "", "p3", "Lio/reactivex/Scheduler;", "p4", "p5", "<init>", "(Lbr/com/xpinc/stock/trading/newturbotrade/terms/data/StockTurboTradingTermRepository;Lbr/com/xpinc/stock/trading/newturbotrade/terms/domain/StockTurboTradingTermAnalytics;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Ljava/lang/String;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "onCreate", "()V", "ColorUtils", "ToggleMessageCompanion", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/data/StockTurboTradingTermRepository;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/domain/StockTurboTradingTermAnalytics;", "FlutterError", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "IsEnabledMessage", "Ljava/lang/String;", "Lio/reactivex/Scheduler;", "WakelockPlusApiCompanion", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/presentation/StockTurboTradingTermState;", "ToggleMessage", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTurboTradingTermViewModel extends BaseViewModel {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CrashReporter ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final StockTurboTradingTermAnalytics FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Scheduler WakelockPlusApiCompanion;
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final MutableLiveData<StockTurboTradingTermState> ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final StockTurboTradingTermRepository IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i2;
        int i9 = ~(i7 | i8);
        int i10 = ~i3;
        int i11 = ~(i8 | i10);
        int i12 = i9 | i11;
        int i13 = (~(i3 | i8 | i5)) | (~(i7 | i2)) | (~(i10 | i7));
        int i14 = i5 + i2 + i4 + ((-1336646162) * i) + (1706069763 * i6);
        int i15 = i14 * i14;
        int i16 = ((i5 * (-1709230891)) - 203685888) + ((-1709230891) * i2) + ((-1137600936) * i12) + (568800468 * i11) + ((-568800468) * i13) + (2016935936 * i4) + ((-602931200) * i) + ((-1331167232) * i6) + ((-1604583424) * i15);
        int i17 = ((i5 * 112646815) - 831444653) + (i2 * 112646815) + (i12 * 520) + (i11 * (-260)) + (i13 * 260) + (i4 * 112647075) + (i * (-2078048118)) + (i6 * (-2015059991)) + (i15 * (-829161472));
        return i16 + ((i17 * i17) * (-1266417664)) != 1 ? ColorUtilsCompanion(objArr) : FlutterError(objArr);
    }

    @Inject
    public StockTurboTradingTermViewModel(StockTurboTradingTermRepository stockTurboTradingTermRepository, StockTurboTradingTermAnalytics stockTurboTradingTermAnalytics, CrashReporter crashReporter, String str, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(stockTurboTradingTermRepository, "");
        Intrinsics.checkNotNullParameter(stockTurboTradingTermAnalytics, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.IsEnabledMessageCompanion = stockTurboTradingTermRepository;
        this.FlutterError = stockTurboTradingTermAnalytics;
        this.ColorUtilsCompanion = crashReporter;
        this.IsEnabledMessage = str;
        this.ColorUtils = scheduler;
        this.WakelockPlusApiCompanion = scheduler2;
        this.ToggleMessageCompanion = new MutableLiveData<>();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        this.FlutterError.IsEnabledMessage();
        int i4 = Messages_gKt + 115;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<Boolean> singleSubscribeOn = this.IsEnabledMessageCompanion.IsEnabledMessage().observeOn(this.WakelockPlusApiCompanion).subscribeOn(this.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 71;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    unitIsEnabledMessage = StockTurboTradingTermViewModel.IsEnabledMessage(this.IsEnabledMessageCompanion, (Boolean) obj);
                    int i4 = 95 / 0;
                } else {
                    unitIsEnabledMessage = StockTurboTradingTermViewModel.IsEnabledMessage(this.IsEnabledMessageCompanion, (Boolean) obj);
                }
                int i5 = IsEnabledMessage + 25;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        };
        Consumer<? super Boolean> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 61;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StockTurboTradingTermViewModel.ColorUtilsCompanion(function1, obj);
                int i5 = IsEnabledMessageCompanion + 71;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 121;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unit = (Unit) StockTurboTradingTermViewModel.ColorUtils(ImmutableDoubleArray.Builder.IsEnabledMessage(), -2057442355, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), new Object[]{this.IsEnabledMessageCompanion, (Throwable) obj}, 2057442355, ImmutableDoubleArray.Builder.IsEnabledMessage());
                int i4 = FlutterError + 121;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleSubscribeOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 109;
                ColorUtilsCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    StockTurboTradingTermViewModel.ColorUtils(ImmutableDoubleArray.Builder.IsEnabledMessage(), -1380938100, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), new Object[]{function12, obj}, 1380938101, ImmutableDoubleArray.Builder.IsEnabledMessage());
                    obj2.hashCode();
                    throw null;
                }
                StockTurboTradingTermViewModel.ColorUtils(ImmutableDoubleArray.Builder.IsEnabledMessage(), -1380938100, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), new Object[]{function12, obj}, 1380938101, ImmutableDoubleArray.Builder.IsEnabledMessage());
                int i4 = ColorUtilsCompanion + 55;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }
        }));
        int i2 = Messages_gKt + 61;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 93;
        Messages_gKt = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = Messages_gKt + 61;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(StockTurboTradingTermViewModel stockTurboTradingTermViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 111;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingTermViewModel, "");
        if (!(!Intrinsics.areEqual(bool, Boolean.TRUE))) {
            int i4 = Messages_gKt + 41;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            stockTurboTradingTermViewModel.ToggleMessageCompanion.setValue(StockTurboTradingTermState.TermSaved.INSTANCE);
            stockTurboTradingTermViewModel.FlutterError.FlutterError(stockTurboTradingTermViewModel.IsEnabledMessage);
        } else {
            if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
                throw new NoWhenBranchMatchedException();
            }
            stockTurboTradingTermViewModel.ToggleMessageCompanion.setValue(StockTurboTradingTermState.TermError.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 1;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtilsCompanion(StockTurboTradingTermViewModel stockTurboTradingTermViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingTermViewModel, "");
            stockTurboTradingTermViewModel.ToggleMessageCompanion.setValue(StockTurboTradingTermState.TermError.INSTANCE);
            CrashReporter crashReporter = stockTurboTradingTermViewModel.ColorUtilsCompanion;
            Intrinsics.checkNotNull(th);
            crashReporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTurboTradingTermViewModel, "");
        stockTurboTradingTermViewModel.ToggleMessageCompanion.setValue(StockTurboTradingTermState.TermError.INSTANCE);
        CrashReporter crashReporter2 = stockTurboTradingTermViewModel.ColorUtilsCompanion;
        Intrinsics.checkNotNull(th);
        crashReporter2.FlutterError(th);
        int i3 = 59 / 0;
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        int i4 = Messages_gKt + 101;
        WakelockPlusApiCompanion = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockTurboTradingTermViewModel stockTurboTradingTermViewModel = (StockTurboTradingTermViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 45;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(stockTurboTradingTermViewModel, th);
        }
        ColorUtilsCompanion(stockTurboTradingTermViewModel, th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<StockTurboTradingTermState> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 3;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        MutableLiveData<StockTurboTradingTermState> mutableLiveData = this.ToggleMessageCompanion;
        int i4 = i2 + 53;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    public static /* synthetic */ Unit FlutterError(StockTurboTradingTermViewModel stockTurboTradingTermViewModel, Throwable th) {
        return (Unit) ColorUtils(ImmutableDoubleArray.Builder.IsEnabledMessage(), -2057442355, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), new Object[]{stockTurboTradingTermViewModel, th}, 2057442355, ImmutableDoubleArray.Builder.IsEnabledMessage());
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTurboTradingTermViewModel stockTurboTradingTermViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 113;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockTurboTradingTermViewModel, bool);
        int i4 = Messages_gKt + 109;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        if (i3 != 0) {
            int i4 = 43 / 0;
        }
    }
}
