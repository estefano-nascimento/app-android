package br.com.xpinc.trading.orderdetail.presentation.viewmodel;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda41;
import br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalytics;
import br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor;
import br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailAdicionalFieldsUIModel;
import br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel;
import br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingEditOrderState;
import br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingOrderDetailState;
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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B=\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u0011J\r\u0010\u0018\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0011J\u0015\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u001a¢\u0006\u0004\b\u0016\u0010\u001bR\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\u0012\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0017\u0010\u0018\u001a\u00020\u00078\u0007¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b\u0016\u0010#R\u0014\u0010\u0016\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010$R\u0014\u0010\u0019\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010\u001c\u001a\u00020\u00138\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010'R\u0016\u0010%\u001a\u00020(8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010)R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010,R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020-0*8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010,R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020-0.8G¢\u0006\u0006\u001a\u0004\b\u001f\u0010/"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingEditOrderViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p2", "Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailUIModel;", "p3", "Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailAnalytics;", "p4", "Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailInteractor;", "p5", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailUIModel;Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailAnalytics;Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailInteractor;)V", "", "onDestroy", "()V", "ColorUtilsCompanion", "", "ColorUtils", "()D", "IsEnabledMessageCompanion", "(D)V", "FlutterError", "WakelockPlusApiCompanion", "", "(Z)V", "ToggleMessageCompanion", "Lio/reactivex/Scheduler;", "Messages_gKt", "IsEnabledMessage", "WakelockPlusApi", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailUIModel;", "()Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailUIModel;", "Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailAnalytics;", "ToggleMessage", "Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailInteractor;", "D", "", "I", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailState;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingEditOrderState;", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "ArtificialStackFrames"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingEditOrderViewModel extends BaseViewModel {
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableLiveData<StockTradingEditOrderState> WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private double ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final StockTradingOrderDetailAnalytics IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableLiveData<StockTradingOrderDetailState> Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int ToggleMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final StockTradingOrderDetailInteractor WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final IReporter ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final StockTradingOrderDetailUIModel FlutterError;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i3;
        int i8 = ~(i7 | i6);
        int i9 = ~i6;
        int i10 = i8 | (~(i9 | i2));
        int i11 = ~(i9 | i3);
        int i12 = i10 | i11;
        int i13 = ~i2;
        int i14 = i11 | (~(i13 | i3));
        int i15 = (~(i6 | i7 | i13)) | (~(i13 | i9 | i3));
        int i16 = i2 + i3 + i + ((-1369571145) * i4) + ((-720088171) * i5);
        int i17 = i16 * i16;
        int i18 = (((-954023988) * i2) - 252706816) + ((-260227018) * i3) + ((-346898485) * i12) + (i14 * 346898485) + (346898485 * i15) + ((-607125504) * i) + (565182464 * i4) + (1611661312 * i5) + ((-409206784) * i17);
        int i19 = ((i2 * (-1931095572)) - 2087550970) + (i3 * (-1931094842)) + (i12 * (-365)) + (i14 * 365) + (i15 * 365) + (i * (-1931095207)) + (i4 * (-789048161)) + (i5 * 356376013) + (i17 * 423362560);
        int i20 = i18 + (i19 * i19 * (-1901854720));
        if (i20 == 1) {
            return ColorUtilsCompanion(objArr);
        }
        if (i20 == 2) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i20 == 3) {
            return IsEnabledMessage(objArr);
        }
        StockTradingEditOrderViewModel stockTradingEditOrderViewModel = (StockTradingEditOrderViewModel) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i21 = 2 % 2;
        int i22 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        WakelockPlusApiCodec = i22 % 128;
        int i23 = i22 % 2;
        stockTradingEditOrderViewModel.IsEnabledMessageCompanion.ColorUtilsCompanion(zBooleanValue);
        int i24 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
        WakelockPlusApiCodec = i24 % 128;
        int i25 = i24 % 2;
        return null;
    }

    @Inject
    public StockTradingEditOrderViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, IReporter iReporter, StockTradingOrderDetailUIModel stockTradingOrderDetailUIModel, StockTradingOrderDetailAnalytics stockTradingOrderDetailAnalytics, StockTradingOrderDetailInteractor stockTradingOrderDetailInteractor) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailUIModel, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailAnalytics, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailInteractor, "");
        this.ColorUtils = scheduler;
        this.IsEnabledMessage = scheduler2;
        this.ColorUtilsCompanion = iReporter;
        this.FlutterError = stockTradingOrderDetailUIModel;
        this.IsEnabledMessageCompanion = stockTradingOrderDetailAnalytics;
        this.WakelockPlusApiCompanion = stockTradingOrderDetailInteractor;
        this.ToggleMessageCompanion = stockTradingOrderDetailUIModel.getSentPrice();
        this.ToggleMessage = stockTradingOrderDetailUIModel.getSentQuantity();
        this.Messages_gKt = new MutableLiveData<>(StockTradingOrderDetailState.Loading.INSTANCE);
        this.WakelockPlusApi = new MutableLiveData<>();
    }

    public final LiveData<StockTradingEditOrderState> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 87;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        int i4 = i2 % 2;
        MutableLiveData<StockTradingEditOrderState> mutableLiveData = this.WakelockPlusApi;
        int i5 = i3 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockTradingEditOrderViewModel stockTradingEditOrderViewModel = (StockTradingEditOrderViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroy();
        stockTradingEditOrderViewModel.getCompositeDisposable().ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final void ColorUtilsCompanion() {
        String origClOrderId;
        int timeInForce;
        String expireDate;
        int i = 2 % 2;
        StockTradingOrderDetailAdicionalFieldsUIModel adicionalFields = this.FlutterError.getAdicionalFields();
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        StockTradingOrderDetailInteractor stockTradingOrderDetailInteractor = this.WakelockPlusApiCompanion;
        String orderId = this.FlutterError.getOrderId();
        if (adicionalFields == null || (origClOrderId = adicionalFields.getOrigClOrderId()) == null) {
            origClOrderId = "";
        }
        int i2 = this.ToggleMessage;
        if (adicionalFields != null) {
            int i3 = WakelockPlusApiCodec + 29;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
            timeInForce = adicionalFields.getTimeInForce();
        } else {
            timeInForce = 0;
        }
        if (adicionalFields != null) {
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
            WakelockPlusApiCodec = i5 % 128;
            if (i5 % 2 != 0) {
                expireDate = adicionalFields.getExpireDate();
                int i6 = 35 / 0;
            } else {
                expireDate = adicionalFields.getExpireDate();
            }
        } else {
            expireDate = null;
        }
        Single<Boolean> singleObserveOn = stockTradingOrderDetailInteractor.ColorUtilsCompanion(orderId, origClOrderId, i2, timeInForce, expireDate, this.ToggleMessageCompanion, this.FlutterError.getSideId(), this.FlutterError.getAssetSymbol(), adicionalFields != null ? adicionalFields.getUniqueId() : null).subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingEditOrderViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = ColorUtilsCompanion + 81;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    StockTradingEditOrderViewModel.FlutterError(this.IsEnabledMessage);
                    throw null;
                }
                Unit unitFlutterError = StockTradingEditOrderViewModel.FlutterError(this.IsEnabledMessage);
                int i9 = ColorUtilsCompanion + 75;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                return unitFlutterError;
            }
        };
        Single<Boolean> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingEditOrderViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessageCompanion + 49;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                StockTradingEditOrderViewModel.IsEnabledMessage(function1, obj);
                int i10 = IsEnabledMessageCompanion + 93;
                FlutterError = i10 % 128;
                int i11 = i10 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingEditOrderViewModel$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = FlutterError + 87;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                Unit unitFlutterError = StockTradingEditOrderViewModel.FlutterError(this.IsEnabledMessageCompanion, (Boolean) obj);
                int i10 = FlutterError + 125;
                IsEnabledMessage = i10 % 128;
                int i11 = i10 % 2;
                return unitFlutterError;
            }
        };
        Consumer<? super Boolean> consumer = new Consumer() { // from class: br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingEditOrderViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i7 = 2 % 2;
                int i8 = ColorUtilsCompanion + 73;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                StockTradingEditOrderViewModel.ColorUtils(function12, obj);
                int i10 = IsEnabledMessageCompanion + 53;
                ColorUtilsCompanion = i10 % 128;
                int i11 = i10 % 2;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingEditOrderViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessageCompanion;
                int i7 = 2 % 2;
                int i8 = FlutterError + 35;
                ColorUtils = i8 % 128;
                if (i8 % 2 == 0) {
                    unitIsEnabledMessageCompanion = StockTradingEditOrderViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Throwable) obj);
                    int i9 = 43 / 0;
                } else {
                    unitIsEnabledMessageCompanion = StockTradingEditOrderViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Throwable) obj);
                }
                int i10 = FlutterError + 75;
                ColorUtils = i10 % 128;
                int i11 = i10 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingEditOrderViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i7 = 2 % 2;
                int i8 = ColorUtils + 83;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                StockTradingEditOrderViewModel.ColorUtilsCompanion(function13, obj);
                if (i9 != 0) {
                    throw null;
                }
            }
        }));
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCodec + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 74 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(StockTradingEditOrderViewModel stockTradingEditOrderViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 11;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingEditOrderViewModel, "");
            stockTradingEditOrderViewModel.WakelockPlusApi.setValue(StockTradingEditOrderState.Loading.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTradingEditOrderViewModel, "");
        stockTradingEditOrderViewModel.WakelockPlusApi.setValue(StockTradingEditOrderState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 50 / 0;
        }
    }

    private static final Unit ColorUtils(StockTradingEditOrderViewModel stockTradingEditOrderViewModel, Boolean bool) {
        StockTradingEditOrderState.Error error;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingEditOrderViewModel, "");
        MutableLiveData<StockTradingEditOrderState> mutableLiveData = stockTradingEditOrderViewModel.WakelockPlusApi;
        if (bool.booleanValue()) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
            error = StockTradingEditOrderState.Success.INSTANCE;
        } else {
            error = StockTradingEditOrderState.Error.INSTANCE;
        }
        mutableLiveData.setValue(error);
        Unit unit = Unit.INSTANCE;
        int i6 = WakelockPlusApiCodec + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 28 / 0;
        }
        return unit;
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCodec + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockTradingEditOrderViewModel stockTradingEditOrderViewModel = (StockTradingEditOrderViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 59;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingEditOrderViewModel, "");
            stockTradingEditOrderViewModel.WakelockPlusApi.setValue(StockTradingEditOrderState.Error.INSTANCE);
            IReporter iReporter = stockTradingEditOrderViewModel.ColorUtilsCompanion;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTradingEditOrderViewModel, "");
        stockTradingEditOrderViewModel.WakelockPlusApi.setValue(StockTradingEditOrderState.Error.INSTANCE);
        IReporter iReporter2 = stockTradingEditOrderViewModel.ColorUtilsCompanion;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    public final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.ColorUtils(this.FlutterError.getSentQuantity(), String.valueOf(this.FlutterError.getSentPrice()));
        int i4 = WakelockPlusApiCodec + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 103;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(this.ToggleMessage, String.valueOf(this.ToggleMessageCompanion));
        } else {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(this.ToggleMessage, String.valueOf(this.ToggleMessageCompanion));
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockTradingEditOrderViewModel stockTradingEditOrderViewModel = (StockTradingEditOrderViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 19;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        double d = ((double) stockTradingEditOrderViewModel.ToggleMessage) * stockTradingEditOrderViewModel.ToggleMessageCompanion;
        int i5 = i3 + 61;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 == 0) {
            return Double.valueOf(d);
        }
        throw null;
    }

    public final void IsEnabledMessageCompanion(double p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 39;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        this.ToggleMessage = (int) p0;
        int i5 = i3 + 117;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void FlutterError(double p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        this.ToggleMessageCompanion = p0;
        int i5 = i2 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessageCompanion(boolean p0) {
        IsEnabledMessageCompanion(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), 1705337588, -1705337588, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new Object[]{this, Boolean.valueOf(p0)});
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onDestroy() {
        IsEnabledMessageCompanion(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), -271164302, 271164304, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new Object[]{this});
    }

    public final double ColorUtils() {
        return ((Double) IsEnabledMessageCompanion(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), -909493765, 909493768, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new Object[]{this})).doubleValue();
    }

    public final StockTradingOrderDetailUIModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 49;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        StockTradingOrderDetailUIModel stockTradingOrderDetailUIModel = this.FlutterError;
        int i5 = i3 + 31;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 == 0) {
            return stockTradingOrderDetailUIModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(StockTradingEditOrderViewModel stockTradingEditOrderViewModel, Throwable th) {
        return (Unit) IsEnabledMessageCompanion(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), -776324225, 776324226, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new Object[]{stockTradingEditOrderViewModel, th});
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 29;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTradingEditOrderViewModel stockTradingEditOrderViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessageCompanion(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), -776324225, 776324226, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new Object[]{stockTradingEditOrderViewModel, th});
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        if (i3 == 0) {
            int i4 = 28 / 0;
        }
    }

    public static /* synthetic */ Unit FlutterError(StockTradingEditOrderViewModel stockTradingEditOrderViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(stockTradingEditOrderViewModel);
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockTradingEditOrderViewModel);
        int i3 = WakelockPlusApiCodec + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(StockTradingEditOrderViewModel stockTradingEditOrderViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(stockTradingEditOrderViewModel, bool);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 75 / 0;
        }
        return unitColorUtils;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(function1, obj);
        if (i3 == 0) {
            throw null;
        }
    }
}
