package br.com.xpinc.trading.orderdetail.presentation;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.R;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalytics;
import br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor;
import br.com.xpinc.trading.orderdetail.presentation.StockTradingDetailViewModelState;
import br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.BehaviorSubject;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001BK\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0014J\u000f\u0010\u0019\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0014J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0012¢\u0006\u0004\b\u001f\u0010\u0014J\r\u0010 \u001a\u00020\u0012¢\u0006\u0004\b \u0010\u0014J\u0017\u0010\"\u001a\u00020\u00122\b\u0010\u0003\u001a\u0004\u0018\u00010!¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0012¢\u0006\u0004\b$\u0010\u0014R\u0014\u0010\"\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010%R\u0014\u0010\u001d\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010'R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\u0006\n\u0004\b\u001f\u0010(R\u0014\u0010\u001a\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010)R\u0014\u0010\u0019\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010*R\u0014\u0010\u001f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010+R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010.R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020-0/8G¢\u0006\u0006\u001a\u0004\b\u001a\u00100R\u001e\u0010$\u001a\f\u0012\b\u0012\u0006*\u00020\b0\b0,8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010.R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\b0/8G¢\u0006\u0006\u001a\u0004\b\"\u00100R\u0016\u00104\u001a\u0002028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\"\u00103"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingOrderDetailViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p2", "Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "p3", "Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailAnalytics;", "p4", "Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailInteractor;", "p5", "", "p6", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lio/reactivex/subjects/BehaviorSubject;Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailAnalytics;Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailInteractor;Ljava/lang/String;)V", "", "onCreate", "()V", "ArtificialStackFrames", "onCleared", "WakelockPlusApi", "ToggleMessage", "ToggleMessageCompanion", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;)V", "", "ColorUtils", "()D", "WakelockPlusApiCompanion", "FlutterError", "Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailUIModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailUIModel;)V", "Messages_gKt", "Lio/reactivex/Scheduler;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailAnalytics;", "Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailInteractor;", "Ljava/lang/String;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingDetailViewModelState;", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "WakelockPlusApiCompanioncodec2"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderDetailViewModel extends BaseViewModel {
    private static int ArtificialStackFrames = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableLiveData<StockTradingDetailViewModelState> WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private CompositeDisposable WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final StockTradingOrderDetailInteractor ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final StockTradingOrderDetailAnalytics IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<Quote> Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final String WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final IReporter ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final BehaviorSubject<Quote> FlutterError;

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = i4 | i3 | i7;
        int i9 = ~i4;
        int i10 = (~i3) | i7;
        int i11 = (~i10) | i9;
        int i12 = (~(i3 | i7 | i9)) | (~(i10 | i4));
        int i13 = i2 + i4 + i + (2053704882 * i5) + ((-167119771) * i6);
        int i14 = i13 * i13;
        int i15 = (((-385660469) * i2) - 1543503872) + (1501345335 * i4) + (1203980746 * i8) + (i11 * (-1203980746)) + ((-1203980746) * i12) + ((-1589641216) * i) + (511705088 * i5) + ((-1639972864) * i6) + (1278279680 * i14);
        int i16 = ((i2 * (-1228230693)) - 288632672) + (i4 * (-1228230521)) + (i8 * (-86)) + (i11 * 86) + (i12 * 86) + (i * (-1228230607)) + (i5 * 927583762) + (i6 * (-1784727723)) + (i14 * 1163984896);
        switch (i15 + (i16 * i16 * 992935936)) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return ColorUtilsCompanion(objArr);
            case 3:
                return IsEnabledMessageCompanion(objArr);
            case 4:
                return ColorUtils(objArr);
            case 5:
                return WakelockPlusApi(objArr);
            case 6:
                return WakelockPlusApiCompanion(objArr);
            case 7:
                return Messages_gKt(objArr);
            case 8:
                return ToggleMessageCompanion(objArr);
            case 9:
                return ToggleMessage(objArr);
            case 10:
                return ArtificialStackFrames(objArr);
            default:
                return FlutterError(objArr);
        }
    }

    @Inject
    public StockTradingOrderDetailViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, IReporter iReporter, BehaviorSubject<Quote> behaviorSubject, StockTradingOrderDetailAnalytics stockTradingOrderDetailAnalytics, StockTradingOrderDetailInteractor stockTradingOrderDetailInteractor, String str) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(behaviorSubject, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailAnalytics, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailInteractor, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtilsCompanion = scheduler;
        this.IsEnabledMessage = scheduler2;
        this.ColorUtils = iReporter;
        this.FlutterError = behaviorSubject;
        this.IsEnabledMessageCompanion = stockTradingOrderDetailAnalytics;
        this.ToggleMessageCompanion = stockTradingOrderDetailInteractor;
        this.WakelockPlusApiCompanion = str;
        this.WakelockPlusApi = new MutableLiveData<>();
        this.Messages_gKt = new MutableLiveData<>(new Quote(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, null, null, null, null, null, -1, 524287, null));
        this.WakelockPlusApiCompanioncodec2 = new CompositeDisposable();
    }

    public final LiveData<StockTradingDetailViewModelState> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 25;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return this.WakelockPlusApi;
        }
        MutableLiveData<StockTradingDetailViewModelState> mutableLiveData = this.WakelockPlusApi;
        throw null;
    }

    public final LiveData<Quote> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<Quote> mutableLiveData = this.Messages_gKt;
        int i5 = i2 + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel = (StockTradingOrderDetailViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            super.onCreate();
            stockTradingOrderDetailViewModel.ArtificialStackFrames();
            return null;
        }
        super.onCreate();
        stockTradingOrderDetailViewModel.ArtificialStackFrames();
        throw null;
    }

    private void ArtificialStackFrames() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<Quote> singleObserveOn = this.ToggleMessageCompanion.ColorUtilsCompanion(this.WakelockPlusApiCompanion).subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 67;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    return (Unit) StockTradingOrderDetailViewModel.ColorUtils(R.drawable.ColorUtils(), new Object[]{this.IsEnabledMessageCompanion, (Quote) obj}, -236915044, R.drawable.ColorUtils(), 236915053, R.drawable.ColorUtils(), R.drawable.ColorUtils());
                }
                throw null;
            }
        };
        Consumer<? super Quote> consumer = new Consumer() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 101;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    StockTradingOrderDetailViewModel.ColorUtilsCompanion(function1, obj);
                    int i4 = 76 / 0;
                } else {
                    StockTradingOrderDetailViewModel.ColorUtilsCompanion(function1, obj);
                }
                int i5 = ColorUtilsCompanion + 31;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 7;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unit = (Unit) StockTradingOrderDetailViewModel.ColorUtils(R.drawable.ColorUtils(), new Object[]{this.IsEnabledMessageCompanion, (Throwable) obj}, 1421438350, R.drawable.ColorUtils(), -1421438348, R.drawable.ColorUtils(), R.drawable.ColorUtils());
                int i4 = ColorUtils + 13;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 113;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderDetailViewModel.ColorUtils(function12, obj);
                int i5 = IsEnabledMessageCompanion + 123;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 31 / 0;
                }
            }
        }));
        int i2 = ArtificialStackFrames + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ArtificialStackFrames + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final Unit WakelockPlusApiCompanion(StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel, Quote quote) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 13;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTradingOrderDetailViewModel, "");
            stockTradingOrderDetailViewModel.Messages_gKt.setValue(quote);
            stockTradingOrderDetailViewModel.WakelockPlusApi.setValue(StockTradingDetailViewModelState.Success.INSTANCE);
            Intrinsics.checkNotNull(quote);
            stockTradingOrderDetailViewModel.IsEnabledMessageCompanion(quote);
            stockTradingOrderDetailViewModel.WakelockPlusApi();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailViewModel, "");
        stockTradingOrderDetailViewModel.Messages_gKt.setValue(quote);
        stockTradingOrderDetailViewModel.WakelockPlusApi.setValue(StockTradingDetailViewModelState.Success.INSTANCE);
        Intrinsics.checkNotNull(quote);
        stockTradingOrderDetailViewModel.IsEnabledMessageCompanion(quote);
        stockTradingOrderDetailViewModel.WakelockPlusApi();
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final void _BOUNDARY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 111;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ArtificialStackFrames + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit Messages_gKt(StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingOrderDetailViewModel, "");
            IReporter iReporter = stockTradingOrderDetailViewModel.ColorUtils;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            stockTradingOrderDetailViewModel.WakelockPlusApi();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailViewModel, "");
        IReporter iReporter2 = stockTradingOrderDetailViewModel.ColorUtils;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        stockTradingOrderDetailViewModel.WakelockPlusApi();
        int i3 = 47 / 0;
        return Unit.INSTANCE;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel, androidx.view.ViewModel
    public final void onCleared() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        super.onCleared();
        this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion();
        int i4 = ArtificialStackFrames + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 26 / 0;
        }
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            this.ToggleMessageCompanion.ColorUtils();
            throw null;
        }
        if (!this.ToggleMessageCompanion.ColorUtils()) {
            ToggleMessageCompanion();
            return;
        }
        ToggleMessage();
        int i3 = ArtificialStackFrames + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 73 / 0;
        }
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 105;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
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

    private static final Unit FlutterError(StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel, Quote quote) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailViewModel, "");
        Intrinsics.checkNotNull(quote);
        stockTradingOrderDetailViewModel.IsEnabledMessageCompanion(quote);
        stockTradingOrderDetailViewModel.Messages_gKt.setValue(quote);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 103;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 53;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 103;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ToggleMessage(StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 123;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTradingOrderDetailViewModel, "");
            IReporter iReporter = stockTradingOrderDetailViewModel.ColorUtils;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailViewModel, "");
        IReporter iReporter2 = stockTradingOrderDetailViewModel.ColorUtils;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion();
        CompositeDisposable compositeDisposable = this.WakelockPlusApiCompanioncodec2;
        Flowable<Quote> flowableObserveOn = this.ToggleMessageCompanion.ToggleMessageCompanion().subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 107;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return (Unit) StockTradingOrderDetailViewModel.ColorUtils(R.drawable.ColorUtils(), new Object[]{this.ColorUtilsCompanion, (Quote) obj}, -1895012714, R.drawable.ColorUtils(), 1895012721, R.drawable.ColorUtils(), R.drawable.ColorUtils());
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super Quote> consumer = new Consumer() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel$$ExternalSyntheticLambda15
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 73;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderDetailViewModel.IsEnabledMessage(function1, obj);
                int i5 = ColorUtilsCompanion + 17;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 79 / 0;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel$$ExternalSyntheticLambda16
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 19;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockTradingOrderDetailViewModel.IsEnabledMessage(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = ColorUtils + 69;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        };
        compositeDisposable.ColorUtilsCompanion(flowableObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel$$ExternalSyntheticLambda17
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 61;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderDetailViewModel.ToggleMessage(function12, obj);
                int i5 = IsEnabledMessage + 57;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        CompositeDisposable compositeDisposable2 = getCompositeDisposable();
        Maybe<Quote> maybeIsEnabledMessage = this.ToggleMessageCompanion.IsEnabledMessage();
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel$$ExternalSyntheticLambda18
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 41;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    unitIsEnabledMessage = StockTradingOrderDetailViewModel.IsEnabledMessage(this.FlutterError);
                    int i4 = 39 / 0;
                } else {
                    unitIsEnabledMessage = StockTradingOrderDetailViewModel.IsEnabledMessage(this.FlutterError);
                }
                int i5 = IsEnabledMessage + 111;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        };
        Maybe<Quote> maybeDoFinally = maybeIsEnabledMessage.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel$$ExternalSyntheticLambda19
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 35;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderDetailViewModel.WakelockPlusApi(function13, obj);
                int i5 = FlutterError + 11;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }).subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtilsCompanion).doFinally(new Action() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel$$ExternalSyntheticLambda20
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 61;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderDetailViewModel.FlutterError(this.FlutterError);
                int i5 = ColorUtilsCompanion + 45;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function14 = new Function1() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel$$ExternalSyntheticLambda21
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 113;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockTradingOrderDetailViewModel.IsEnabledMessage(this.IsEnabledMessage, (Quote) obj);
                int i5 = FlutterError + 31;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        };
        Consumer<? super Quote> consumer2 = new Consumer() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel$$ExternalSyntheticLambda22
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 87;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderDetailViewModel.FlutterError(function14, obj);
                if (i4 != 0) {
                    throw null;
                }
            }
        };
        final Function1 function15 = new Function1() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 27;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel = this.IsEnabledMessageCompanion;
                Throwable th = (Throwable) obj;
                if (i4 == 0) {
                    return StockTradingOrderDetailViewModel.IsEnabledMessageCompanion(stockTradingOrderDetailViewModel, th);
                }
                Unit unitIsEnabledMessageCompanion = StockTradingOrderDetailViewModel.IsEnabledMessageCompanion(stockTradingOrderDetailViewModel, th);
                int i5 = 58 / 0;
                return unitIsEnabledMessageCompanion;
            }
        };
        compositeDisposable2.ColorUtilsCompanion(maybeDoFinally.subscribe(consumer2, new Consumer() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel$$ExternalSyntheticLambda11
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 125;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderDetailViewModel.Messages_gKt(function15, obj);
                int i5 = ColorUtils + 63;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 21;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 95;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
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

    private static final Unit Messages_gKt(StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 3;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingOrderDetailViewModel, "");
            stockTradingOrderDetailViewModel.ToggleMessageCompanion.FlutterError();
            unit = Unit.INSTANCE;
            int i3 = 21 / 0;
        } else {
            Intrinsics.checkNotNullParameter(stockTradingOrderDetailViewModel, "");
            stockTradingOrderDetailViewModel.ToggleMessageCompanion.FlutterError();
            unit = Unit.INSTANCE;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void IsEnabledMessageCompanion(StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailViewModel, "");
        stockTradingOrderDetailViewModel.ToggleMessageCompanion.WakelockPlusApiCompanion();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 125;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 41;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 14 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 97;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 23 / 0;
        }
        return null;
    }

    private static final void ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 79;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ArtificialStackFrames + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 74 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel, Quote quote) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailViewModel, "");
        Intrinsics.checkNotNull(quote);
        stockTradingOrderDetailViewModel.IsEnabledMessageCompanion(quote);
        stockTradingOrderDetailViewModel.Messages_gKt.setValue(quote);
        stockTradingOrderDetailViewModel.WakelockPlusApi.setValue(StockTradingDetailViewModelState.Success.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = ArtificialStackFrames + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ToggleMessageCompanion(StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 101;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailViewModel, "");
        stockTradingOrderDetailViewModel.WakelockPlusApi.setValue(StockTradingDetailViewModelState.Error.INSTANCE);
        IReporter iReporter = stockTradingOrderDetailViewModel.ColorUtils;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 113;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<ConnectionResult> singleObserveOn = this.ToggleMessageCompanion.ColorUtilsCompanion().subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel$$ExternalSyntheticLambda10
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 65;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    StockTradingOrderDetailViewModel.ColorUtils(this.FlutterError);
                    throw null;
                }
                Unit unitColorUtils = StockTradingOrderDetailViewModel.ColorUtils(this.FlutterError);
                int i4 = ColorUtils + 111;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtils;
            }
        };
        Consumer<? super ConnectionResult> consumer = new Consumer() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel$$ExternalSyntheticLambda12
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 39;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    StockTradingOrderDetailViewModel.IsEnabledMessageCompanion(function1, obj);
                    throw null;
                }
                StockTradingOrderDetailViewModel.IsEnabledMessageCompanion(function1, obj);
                int i4 = IsEnabledMessageCompanion + 71;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return;
                }
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel$$ExternalSyntheticLambda13
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 73;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel = this.IsEnabledMessageCompanion;
                Throwable th = (Throwable) obj;
                if (i4 == 0) {
                    return StockTradingOrderDetailViewModel.ColorUtils(stockTradingOrderDetailViewModel, th);
                }
                StockTradingOrderDetailViewModel.ColorUtils(stockTradingOrderDetailViewModel, th);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel$$ExternalSyntheticLambda14
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 71;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderDetailViewModel.ToggleMessageCompanion(function12, obj);
                if (i4 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 69;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void CoroutineDebuggingKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ArtificialStackFrames + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ToggleMessageCompanion(StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailViewModel, "");
        stockTradingOrderDetailViewModel.ToggleMessage();
        Unit unit = Unit.INSTANCE;
        int i4 = ArtificialStackFrames + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel = (StockTradingOrderDetailViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailViewModel, "");
        stockTradingOrderDetailViewModel.WakelockPlusApi.setValue(StockTradingDetailViewModelState.Error.INSTANCE);
        IReporter iReporter = stockTradingOrderDetailViewModel.ColorUtils;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = ArtificialStackFrames + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private final void IsEnabledMessageCompanion(Quote p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 41;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            this.FlutterError.onNext(p0);
            return;
        }
        this.FlutterError.onNext(p0);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        double minOrderQuantity;
        StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel = (StockTradingOrderDetailViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 75;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Quote value = stockTradingOrderDetailViewModel.ColorUtilsCompanion().getValue();
        if (value != null) {
            minOrderQuantity = value.getMinOrderQuantity();
            int i4 = ArtificialStackFrames + 63;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
        } else {
            minOrderQuantity = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        int i6 = ArtificialStackFrames + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
        int i7 = i6 % 2;
        return Double.valueOf(minOrderQuantity);
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel = (StockTradingOrderDetailViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            stockTradingOrderDetailViewModel.WakelockPlusApi.setValue(StockTradingDetailViewModelState.EditOrder.INSTANCE);
            obj.hashCode();
            throw null;
        }
        stockTradingOrderDetailViewModel.WakelockPlusApi.setValue(StockTradingDetailViewModelState.EditOrder.INSTANCE);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 49;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        throw null;
    }

    public final void FlutterError() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = this.WakelockPlusApiCompanioncodec2;
        Completable completableDoFinally = this.ToggleMessageCompanion.IsEnabledMessageCompanion().subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtilsCompanion).doFinally(new Action() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 29;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    StockTradingOrderDetailViewModel.ColorUtils(R.drawable.ColorUtils(), new Object[]{this.ColorUtilsCompanion}, 2077022831, R.drawable.ColorUtils(), -2077022830, R.drawable.ColorUtils(), R.drawable.ColorUtils());
                    int i4 = 77 / 0;
                } else {
                    StockTradingOrderDetailViewModel.ColorUtils(R.drawable.ColorUtils(), new Object[]{this.ColorUtilsCompanion}, 2077022831, R.drawable.ColorUtils(), -2077022830, R.drawable.ColorUtils(), R.drawable.ColorUtils());
                }
                int i5 = ColorUtils + 5;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Action action = new Action() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel$$ExternalSyntheticLambda7
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 59;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderDetailViewModel.IsEnabledMessage();
                if (i4 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        };
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 57;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return (Unit) StockTradingOrderDetailViewModel.ColorUtils(R.drawable.ColorUtils(), new Object[]{this.ColorUtils, (Throwable) obj}, -1132860445, R.drawable.ColorUtils(), 1132860455, R.drawable.ColorUtils(), R.drawable.ColorUtils());
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(completableDoFinally.subscribe(action, new Consumer() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel$$ExternalSyntheticLambda9
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 53;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderDetailViewModel.WakelockPlusApiCompanion(function1, obj);
                if (i4 != 0) {
                    throw null;
                }
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 101;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 86 / 0;
        }
    }

    private static final void WakelockPlusApiCompanion(StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailViewModel, "");
        stockTradingOrderDetailViewModel.WakelockPlusApi.setValue(StockTradingDetailViewModelState.Close.INSTANCE);
        int i4 = ArtificialStackFrames + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ArtificialStackFrames + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 74 / 0;
        }
    }

    private static final Unit WakelockPlusApi(StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 69;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailViewModel, "");
        IReporter iReporter = stockTradingOrderDetailViewModel.ColorUtils;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = ArtificialStackFrames + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void ColorUtilsCompanion(StockTradingOrderDetailUIModel p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        if (p0 != null) {
            this.WakelockPlusApi.setValue(new StockTradingDetailViewModelState.UpdateOrder(p0));
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 121;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        } else {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion();
            int i3 = 43 / 0;
        }
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel = (StockTradingOrderDetailViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 117;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(stockTradingOrderDetailViewModel, th);
        int i4 = ArtificialStackFrames + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApi;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel = (StockTradingOrderDetailViewModel) objArr[0];
        Quote quote = (Quote) objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCompanion(stockTradingOrderDetailViewModel, quote);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(stockTradingOrderDetailViewModel, quote);
        int i3 = ArtificialStackFrames + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return unitWakelockPlusApiCompanion;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel = (StockTradingOrderDetailViewModel) objArr[0];
        Quote quote = (Quote) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 29;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(stockTradingOrderDetailViewModel, quote);
        }
        FlutterError(stockTradingOrderDetailViewModel, quote);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel = (StockTradingOrderDetailViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            return Messages_gKt(stockTradingOrderDetailViewModel, th);
        }
        Messages_gKt(stockTradingOrderDetailViewModel, th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel = (StockTradingOrderDetailViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        WakelockPlusApiCompanion(stockTradingOrderDetailViewModel);
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ArtificialStackFrames + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final void WakelockPlusApiCompanion() {
        ColorUtils(R.drawable.ColorUtils(), new Object[]{this}, -161413797, R.drawable.ColorUtils(), 161413800, R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        ColorUtils(R.drawable.ColorUtils(), new Object[]{this}, 1331444534, R.drawable.ColorUtils(), -1331444529, R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }

    public final double ColorUtils() {
        return ((Double) ColorUtils(R.drawable.ColorUtils(), new Object[]{this}, -1666317812, R.drawable.ColorUtils(), 1666317812, R.drawable.ColorUtils(), R.drawable.ColorUtils())).doubleValue();
    }

    private static final void _CREATION(Function1 function1, Object obj) {
        ColorUtils(R.drawable.ColorUtils(), new Object[]{function1, obj}, -1895277879, R.drawable.ColorUtils(), 1895277887, R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }

    private static final Unit WakelockPlusApiCompanion(StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel, Throwable th) {
        return (Unit) ColorUtils(R.drawable.ColorUtils(), new Object[]{stockTradingOrderDetailViewModel, th}, 530763870, R.drawable.ColorUtils(), -530763866, R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }

    private static final void WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        ColorUtils(R.drawable.ColorUtils(), new Object[]{function1, obj}, -167116801, R.drawable.ColorUtils(), 167116807, R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }

    public static /* synthetic */ void FlutterError(StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 63;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(stockTradingOrderDetailViewModel);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 57;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel, Quote quote) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 105;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockTradingOrderDetailViewModel, quote);
        int i4 = ArtificialStackFrames + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 107;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCodec(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 67;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel, Quote quote) {
        return (Unit) ColorUtils(R.drawable.ColorUtils(), new Object[]{stockTradingOrderDetailViewModel, quote}, -1895012714, R.drawable.ColorUtils(), 1895012721, R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }

    public static /* synthetic */ void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ArtificialStackFrames(function1, obj);
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            ToggleMessageCompanion(stockTradingOrderDetailViewModel, th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(stockTradingOrderDetailViewModel, th);
        int i3 = ArtificialStackFrames + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 87 / 0;
        }
        return unitToggleMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 != 0) {
            objArr[0] = stockTradingOrderDetailViewModel;
            objArr[1] = th;
            obj.hashCode();
            throw null;
        }
        objArr[0] = stockTradingOrderDetailViewModel;
        objArr[1] = th;
        Unit unit = (Unit) ColorUtils(R.drawable.ColorUtils(), objArr, 530763870, R.drawable.ColorUtils(), -530763866, R.drawable.ColorUtils(), R.drawable.ColorUtils());
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 105;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        CoroutineDebuggingKt(function1, obj);
        int i4 = ArtificialStackFrames + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel, Quote quote) {
        return (Unit) ColorUtils(R.drawable.ColorUtils(), new Object[]{stockTradingOrderDetailViewModel, quote}, -236915044, R.drawable.ColorUtils(), 236915053, R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }

    public static /* synthetic */ void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 103;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
        int i4 = ArtificialStackFrames + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel, Throwable th) {
        return (Unit) ColorUtils(R.drawable.ColorUtils(), new Object[]{stockTradingOrderDetailViewModel, th}, 1421438350, R.drawable.ColorUtils(), -1421438348, R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }

    public static /* synthetic */ void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallbackDefault(function1, obj);
        int i4 = ArtificialStackFrames + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 30 / 0;
        }
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        _BOUNDARY(function1, obj);
        int i4 = ArtificialStackFrames + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(R.drawable.ColorUtils(), new Object[]{function1, obj}, -1895277879, R.drawable.ColorUtils(), 1895277887, R.drawable.ColorUtils(), R.drawable.ColorUtils());
            int i3 = 95 / 0;
        } else {
            ColorUtils(R.drawable.ColorUtils(), new Object[]{function1, obj}, -1895277879, R.drawable.ColorUtils(), 1895277887, R.drawable.ColorUtils(), R.drawable.ColorUtils());
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 97;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(R.drawable.ColorUtils(), new Object[]{function1, obj}, -167116801, R.drawable.ColorUtils(), 167116807, R.drawable.ColorUtils(), R.drawable.ColorUtils());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 17;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 58 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 39;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 55 / 0;
        }
    }

    public static /* synthetic */ Unit FlutterError(StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel, Throwable th) {
        return (Unit) ColorUtils(R.drawable.ColorUtils(), new Object[]{stockTradingOrderDetailViewModel, th}, -1132860445, R.drawable.ColorUtils(), 1132860455, R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(stockTradingOrderDetailViewModel, th);
        int i4 = ArtificialStackFrames + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return unitToggleMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallback(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 63;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 92 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(stockTradingOrderDetailViewModel);
        if (i3 == 0) {
            int i4 = 30 / 0;
        }
        return unitMessages_gKt;
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 21;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(stockTradingOrderDetailViewModel);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 79 / 0;
        }
        return unitToggleMessageCompanion;
    }
}
