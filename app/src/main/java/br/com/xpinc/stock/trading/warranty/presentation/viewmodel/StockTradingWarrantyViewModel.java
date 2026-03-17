package br.com.xpinc.stock.trading.warranty.presentation.viewmodel;

import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.trading.warranty.domain.StockTradingWarrantyInteractor;
import br.com.xpinc.stock.trading.warranty.domain.model.Warranty;
import br.com.xpinc.stock.trading.warranty.presentation.model.StockTradingWarrantyState;
import com.google.android.gms.internal.location.zzct;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.BehaviorSubject;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u0014\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\t8\u0007¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\u0019\u0010\"R!\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0#8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u0016\u0010&"}, d2 = {"Lbr/com/xpinc/stock/trading/warranty/presentation/viewmodel/StockTradingWarrantyViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/stock/trading/warranty/domain/StockTradingWarrantyInteractor;", "p0", "Lio/reactivex/Scheduler;", "p1", "p2", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p3", "Landroidx/lifecycle/MutableLiveData;", "", "p4", "Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "p5", "<init>", "(Lbr/com/xpinc/stock/trading/warranty/domain/StockTradingWarrantyInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Landroidx/lifecycle/MutableLiveData;Lio/reactivex/subjects/BehaviorSubject;)V", "", "onStart", "()V", "FlutterError", "Lbr/com/xpinc/stock/trading/warranty/domain/StockTradingWarrantyInteractor;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Lio/reactivex/Scheduler;", "IsEnabledMessage", "ToggleMessageCompanion", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Landroidx/lifecycle/MutableLiveData;", "ColorUtils", "Lio/reactivex/subjects/BehaviorSubject;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/stock/trading/warranty/presentation/model/StockTradingWarrantyState;", "WakelockPlusApi", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/commons/shared/viewmodel/SafeObserver;", "ToggleMessage", "Lkotlin/Lazy;", "()Lbr/com/xpinc/commons/shared/viewmodel/SafeObserver;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingWarrantyViewModel extends BaseViewModel {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final BehaviorSubject<Quote> WakelockPlusApiCompanion;
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final StockTradingWarrantyInteractor IsEnabledMessageCompanion;
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<Double> ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final IReporter FlutterError;
    private final MutableLiveData<StockTradingWarrantyState> WakelockPlusApi;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = (~(i7 | i2)) | (~(i7 | i5));
        int i9 = (~i2) | i;
        int i10 = ~(i9 | i5);
        int i11 = (~(i2 | (~i5))) | (~i9);
        int i12 = i + i5 + i3 + (243328196 * i6) + (549715570 * i4);
        int i13 = i12 * i12;
        int i14 = ((-90835549) * i) + 1264254976 + ((-1099560353) * i5) + (i8 * 1643121246) + (1643121246 * i10) + ((-1643121246) * i11) + (1552285696 * i3) + (781713408 * i6) + (665583616 * i4) + (1005256704 * i13);
        int i15 = (i * 1467389705) + 421362043 + (i5 * 1467387837) + (i8 * (-934)) + (i10 * (-934)) + (i11 * 934) + (i3 * 1467388771) + (i6 * (-1383267380)) + (i4 * 1030937622) + (i13 * 484507648);
        int i16 = i14 + (i15 * i15 * 1164771328);
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr) : FlutterError(objArr) : IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr);
    }

    @Inject
    public StockTradingWarrantyViewModel(StockTradingWarrantyInteractor stockTradingWarrantyInteractor, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, IReporter iReporter, MutableLiveData<Double> mutableLiveData, BehaviorSubject<Quote> behaviorSubject) {
        Intrinsics.checkNotNullParameter(stockTradingWarrantyInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        Intrinsics.checkNotNullParameter(behaviorSubject, "");
        this.IsEnabledMessageCompanion = stockTradingWarrantyInteractor;
        this.ColorUtilsCompanion = scheduler;
        this.IsEnabledMessage = scheduler2;
        this.FlutterError = iReporter;
        this.ColorUtils = mutableLiveData;
        this.WakelockPlusApiCompanion = behaviorSubject;
        this.WakelockPlusApi = new MutableLiveData<>();
        this.ToggleMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.trading.warranty.presentation.viewmodel.StockTradingWarrantyViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 9;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                SafeObserver safeObserverColorUtils = StockTradingWarrantyViewModel.ColorUtils(this.ColorUtils);
                int i4 = ColorUtilsCompanion + 47;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return safeObserverColorUtils;
            }
        });
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = Messages_gKt + 3;
        WakelockPlusApiCompanion = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(StockTradingWarrantyViewModel stockTradingWarrantyViewModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingWarrantyViewModel, "");
            stockTradingWarrantyViewModel.WakelockPlusApi.postValue(StockTradingWarrantyState.Loading.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTradingWarrantyViewModel, "");
        stockTradingWarrantyViewModel.WakelockPlusApi.postValue(StockTradingWarrantyState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 53;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 4 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = Messages_gKt + 119;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit IsEnabledMessage(StockTradingWarrantyViewModel stockTradingWarrantyViewModel, Warranty warranty) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingWarrantyViewModel, "");
        MutableLiveData<StockTradingWarrantyState> mutableLiveData = stockTradingWarrantyViewModel.WakelockPlusApi;
        Intrinsics.checkNotNull(warranty);
        mutableLiveData.setValue(new StockTradingWarrantyState.Success(warranty));
        Unit unit = Unit.INSTANCE;
        int i2 = Messages_gKt + 55;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 77;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 12 / 0;
        }
    }

    private static final Unit ColorUtils(StockTradingWarrantyViewModel stockTradingWarrantyViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 81;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingWarrantyViewModel, "");
        IReporter iReporter = stockTradingWarrantyViewModel.FlutterError;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        stockTradingWarrantyViewModel.WakelockPlusApi.postValue(StockTradingWarrantyState.Error.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 113;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 87;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit ColorUtils(StockTradingWarrantyViewModel stockTradingWarrantyViewModel, Quote quote) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingWarrantyViewModel, "");
        MutableLiveData<StockTradingWarrantyState> mutableLiveData = stockTradingWarrantyViewModel.WakelockPlusApi;
        StockTradingWarrantyInteractor stockTradingWarrantyInteractor = stockTradingWarrantyViewModel.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(quote);
        mutableLiveData.setValue(new StockTradingWarrantyState.Success(stockTradingWarrantyInteractor.ColorUtils(quote)));
        Unit unit = Unit.INSTANCE;
        int i2 = Messages_gKt + 53;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = Messages_gKt + 115;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockTradingWarrantyViewModel stockTradingWarrantyViewModel = (StockTradingWarrantyViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingWarrantyViewModel, "");
        IReporter iReporter = stockTradingWarrantyViewModel.FlutterError;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 73;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 83 / 0;
        }
        return unit;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 101;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        Double value = this.ColorUtils.getValue();
        if (value != null) {
            double dDoubleValue = value.doubleValue();
            CompositeDisposable compositeDisposable = getCompositeDisposable();
            Single<Warranty> singleObserveOn = this.IsEnabledMessageCompanion.ColorUtilsCompanion(dDoubleValue).subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtilsCompanion);
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.warranty.presentation.viewmodel.StockTradingWarrantyViewModel$$ExternalSyntheticLambda3
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 13;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    StockTradingWarrantyViewModel stockTradingWarrantyViewModel = this.ColorUtilsCompanion;
                    if (i6 != 0) {
                        return StockTradingWarrantyViewModel.IsEnabledMessageCompanion(stockTradingWarrantyViewModel);
                    }
                    StockTradingWarrantyViewModel.IsEnabledMessageCompanion(stockTradingWarrantyViewModel);
                    throw null;
                }
            };
            Single<Warranty> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.trading.warranty.presentation.viewmodel.StockTradingWarrantyViewModel$$ExternalSyntheticLambda4
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 51;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    StockTradingWarrantyViewModel.ColorUtils(function1, obj);
                    int i7 = ColorUtils + 85;
                    IsEnabledMessage = i7 % 128;
                    if (i7 % 2 != 0) {
                        return;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            });
            final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.warranty.presentation.viewmodel.StockTradingWarrantyViewModel$$ExternalSyntheticLambda5
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 81;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unitColorUtils = StockTradingWarrantyViewModel.ColorUtils(this.ColorUtilsCompanion, (Warranty) obj);
                    int i7 = IsEnabledMessage + 17;
                    FlutterError = i7 % 128;
                    int i8 = i7 % 2;
                    return unitColorUtils;
                }
            };
            Consumer<? super Warranty> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.warranty.presentation.viewmodel.StockTradingWarrantyViewModel$$ExternalSyntheticLambda6
                private static int FlutterError = 1;
                private static int IsEnabledMessageCompanion;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessageCompanion + 39;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    StockTradingWarrantyViewModel.IsEnabledMessageCompanion(function12, obj);
                    int i7 = FlutterError + 117;
                    IsEnabledMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                }
            };
            final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.trading.warranty.presentation.viewmodel.StockTradingWarrantyViewModel$$ExternalSyntheticLambda7
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 109;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unitIsEnabledMessage = StockTradingWarrantyViewModel.IsEnabledMessage(this.ColorUtils, (Throwable) obj);
                    int i7 = IsEnabledMessage + 73;
                    FlutterError = i7 % 128;
                    int i8 = i7 % 2;
                    return unitIsEnabledMessage;
                }
            };
            compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.warranty.presentation.viewmodel.StockTradingWarrantyViewModel$$ExternalSyntheticLambda8
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 91;
                    IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        StockTradingWarrantyViewModel.IsEnabledMessage(function13, obj);
                        throw null;
                    }
                    StockTradingWarrantyViewModel.IsEnabledMessage(function13, obj);
                    int i6 = IsEnabledMessage + 55;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                }
            }));
            int i4 = Messages_gKt + 121;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            this.WakelockPlusApi.postValue(StockTradingWarrantyState.Error.INSTANCE);
        }
        CompositeDisposable compositeDisposable2 = getCompositeDisposable();
        Observable<Quote> observableObserveOn = this.WakelockPlusApiCompanion.subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtilsCompanion);
        final Function1 function14 = new Function1() { // from class: br.com.xpinc.stock.trading.warranty.presentation.viewmodel.StockTradingWarrantyViewModel$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 17;
                ColorUtils = i7 % 128;
                if (i7 % 2 == 0) {
                    unit = (Unit) StockTradingWarrantyViewModel.ColorUtilsCompanion(-1666477297, zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{this.ColorUtilsCompanion, (Quote) obj}, zzct.ColorUtils(), 1666477298, zzct.ColorUtils());
                    int i8 = 28 / 0;
                } else {
                    unit = (Unit) StockTradingWarrantyViewModel.ColorUtilsCompanion(-1666477297, zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{this.ColorUtilsCompanion, (Quote) obj}, zzct.ColorUtils(), 1666477298, zzct.ColorUtils());
                }
                int i9 = ColorUtils + 13;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 != 0) {
                    int i10 = 78 / 0;
                }
                return unit;
            }
        };
        Consumer<? super Quote> consumer2 = new Consumer() { // from class: br.com.xpinc.stock.trading.warranty.presentation.viewmodel.StockTradingWarrantyViewModel$$ExternalSyntheticLambda10
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 1;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                StockTradingWarrantyViewModel.ColorUtilsCompanion(function14, obj);
                int i9 = ColorUtils + 3;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
            }
        };
        final Function1 function15 = new Function1() { // from class: br.com.xpinc.stock.trading.warranty.presentation.viewmodel.StockTradingWarrantyViewModel$$ExternalSyntheticLambda11
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 55;
                ColorUtils = i7 % 128;
                if (i7 % 2 != 0) {
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unit = (Unit) StockTradingWarrantyViewModel.ColorUtilsCompanion(994584512, zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{this.ColorUtilsCompanion, (Throwable) obj}, zzct.ColorUtils(), -994584509, zzct.ColorUtils());
                int i8 = ColorUtils + 55;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                return unit;
            }
        };
        compositeDisposable2.ColorUtilsCompanion(observableObserveOn.subscribe(consumer2, new Consumer() { // from class: br.com.xpinc.stock.trading.warranty.presentation.viewmodel.StockTradingWarrantyViewModel$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 19;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                StockTradingWarrantyViewModel.FlutterError(function15, obj);
                int i9 = ColorUtilsCompanion + 51;
                FlutterError = i9 % 128;
                if (i9 % 2 == 0) {
                    int i10 = 94 / 0;
                }
            }
        }));
        this.ColorUtils.observeForever(IsEnabledMessageCompanion());
    }

    private final SafeObserver<Double> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 49;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return (SafeObserver) this.ToggleMessageCompanion.getValue();
        }
        throw null;
    }

    private static final SafeObserver IsEnabledMessage(final StockTradingWarrantyViewModel stockTradingWarrantyViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingWarrantyViewModel, "");
        SafeObserver safeObserver = new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.trading.warranty.presentation.viewmodel.StockTradingWarrantyViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 29;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StockTradingWarrantyViewModel.ColorUtilsCompanion(1589955831, zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{this.IsEnabledMessageCompanion, Double.valueOf(((Double) obj).doubleValue())}, zzct.ColorUtils(), -1589955831, zzct.ColorUtils());
                int i5 = ColorUtils + 51;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        });
        int i2 = Messages_gKt + 125;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return safeObserver;
    }

    private static final Unit ColorUtils(StockTradingWarrantyViewModel stockTradingWarrantyViewModel, double d) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingWarrantyViewModel, "");
        stockTradingWarrantyViewModel.WakelockPlusApi.setValue(new StockTradingWarrantyState.Success(stockTradingWarrantyViewModel.IsEnabledMessageCompanion.IsEnabledMessageCompanion(d)));
        Unit unit = Unit.INSTANCE;
        int i2 = Messages_gKt + 87;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockTradingWarrantyViewModel stockTradingWarrantyViewModel = (StockTradingWarrantyViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) ColorUtilsCompanion(-375539395, zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{stockTradingWarrantyViewModel, th}, zzct.ColorUtils(), 375539399, zzct.ColorUtils());
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockTradingWarrantyViewModel stockTradingWarrantyViewModel = (StockTradingWarrantyViewModel) objArr[0];
        Quote quote = (Quote) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(stockTradingWarrantyViewModel, quote);
        }
        ColorUtils(stockTradingWarrantyViewModel, quote);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockTradingWarrantyViewModel stockTradingWarrantyViewModel = (StockTradingWarrantyViewModel) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 107;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(stockTradingWarrantyViewModel, dDoubleValue);
            throw null;
        }
        Unit unitColorUtils = ColorUtils(stockTradingWarrantyViewModel, dDoubleValue);
        int i3 = Messages_gKt + 95;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 2 / 0;
        }
        return unitColorUtils;
    }

    public final MutableLiveData<StockTradingWarrantyState> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 13;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        MutableLiveData<StockTradingWarrantyState> mutableLiveData = this.WakelockPlusApi;
        int i5 = i3 + 7;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        ColorUtilsCompanion(-937754200, zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{function1, obj}, zzct.ColorUtils(), 937754202, zzct.ColorUtils());
    }

    private static final Unit ColorUtilsCompanion(StockTradingWarrantyViewModel stockTradingWarrantyViewModel, Throwable th) {
        return (Unit) ColorUtilsCompanion(-375539395, zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{stockTradingWarrantyViewModel, th}, zzct.ColorUtils(), 375539399, zzct.ColorUtils());
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(function1, obj);
        int i4 = WakelockPlusApiCompanion + 41;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 22 / 0;
        }
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 39;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit FlutterError(StockTradingWarrantyViewModel stockTradingWarrantyViewModel, Throwable th) {
        return (Unit) ColorUtilsCompanion(994584512, zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{stockTradingWarrantyViewModel, th}, zzct.ColorUtils(), -994584509, zzct.ColorUtils());
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 29;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(function1, obj);
        int i4 = WakelockPlusApiCompanion + 45;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(-937754200, zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{function1, obj}, zzct.ColorUtils(), 937754202, zzct.ColorUtils());
        int i4 = WakelockPlusApiCompanion + 49;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingWarrantyViewModel stockTradingWarrantyViewModel, Quote quote) {
        return (Unit) ColorUtilsCompanion(-1666477297, zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{stockTradingWarrantyViewModel, quote}, zzct.ColorUtils(), 1666477298, zzct.ColorUtils());
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTradingWarrantyViewModel stockTradingWarrantyViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockTradingWarrantyViewModel);
        if (i3 == 0) {
            int i4 = 87 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 3;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 47 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 91;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        int i4 = WakelockPlusApiCompanion + 107;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingWarrantyViewModel stockTradingWarrantyViewModel, Warranty warranty) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 77;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(stockTradingWarrantyViewModel, warranty);
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(stockTradingWarrantyViewModel, warranty);
        int i3 = Messages_gKt + 99;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 18 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingWarrantyViewModel stockTradingWarrantyViewModel, double d) {
        return (Unit) ColorUtilsCompanion(1589955831, zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{stockTradingWarrantyViewModel, Double.valueOf(d)}, zzct.ColorUtils(), -1589955831, zzct.ColorUtils());
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingWarrantyViewModel stockTradingWarrantyViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(stockTradingWarrantyViewModel, th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtils = ColorUtils(stockTradingWarrantyViewModel, th);
        int i3 = WakelockPlusApiCompanion + 81;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 34 / 0;
        }
        return unitColorUtils;
    }

    public static /* synthetic */ SafeObserver ColorUtils(StockTradingWarrantyViewModel stockTradingWarrantyViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SafeObserver safeObserverIsEnabledMessage = IsEnabledMessage(stockTradingWarrantyViewModel);
        if (i3 == 0) {
            int i4 = 31 / 0;
        }
        return safeObserverIsEnabledMessage;
    }
}
