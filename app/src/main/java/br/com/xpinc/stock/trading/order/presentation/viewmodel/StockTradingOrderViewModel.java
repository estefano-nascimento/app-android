package br.com.xpinc.stock.trading.order.presentation.viewmodel;

import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.trading.externalorder.domain.StockTradingExternalOrderAnalytics;
import br.com.xpinc.stock.trading.externalorder.domain.StockTradingExternalOrderInteractor;
import br.com.xpinc.stock.trading.externalorder.domain.model.StockTradingExternalOrder;
import br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalytics;
import br.com.xpinc.stock.trading.order.domain.StockTradingOrderInteractor;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingOrder;
import br.com.xpinc.stock.trading.order.presentation.model.OrderStateConnectionUIModel;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingAdicionalFieldsUIModel;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderItemUIModel;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderPushItemUIModel;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderUIModel;
import br.com.xpinc.stock.trading.order.presentation.model.mapper.StockTradingOrderUIModelMapperKt;
import br.com.xpinc.stock.trading.order.presentation.viewmodel.AcceptOrderPushState;
import br.com.xpinc.stock.trading.order.presentation.viewmodel.CountOrderTermState;
import br.com.xpinc.stock.trading.order.presentation.viewmodel.ExternalOrderBannerState;
import br.com.xpinc.stock.trading.order.presentation.viewmodel.OrderListState;
import br.com.xpinc.stock.trading.order.presentation.viewmodel.RejectOrderPushState;
import br.com.xpinc.stock.trading.order.presentation.viewmodel.SseConnectionState;
import com.google.android.gms.internal.measurement.zzbd;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b+\u0018\u0000 u2\u00020\u0001:\u0001uB]\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u0007J\u0010\u0010\u001c\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0018J\b\u0010\u001e\u001a\u0004\u0018\u00010\u0018J\u0006\u0010\u001f\u001a\u00020\u0007J\b\u0010@\u001a\u00020\u001aH\u0016J\b\u0010A\u001a\u00020\u001aH\u0002J\b\u0010B\u001a\u00020\u001aH\u0016J\b\u0010C\u001a\u00020\u001aH\u0016J\r\u0010D\u001a\u00020\u001aH\u0000¢\u0006\u0002\bEJ\u0010\u0010F\u001a\u00020\u001a2\u0006\u0010G\u001a\u00020HH\u0002J\u0010\u0010I\u001a\u00020\u001a2\u0006\u0010J\u001a\u00020KH\u0002J\r\u0010L\u001a\u00020\u001aH\u0000¢\u0006\u0002\bMJ\u0006\u0010N\u001a\u00020\u001aJ\u0006\u0010O\u001a\u00020\u001aJ\b\u0010P\u001a\u00020\u001aH\u0002J\r\u0010Q\u001a\u00020\u001aH\u0000¢\u0006\u0002\bRJ\r\u0010S\u001a\u00020\u001aH\u0000¢\u0006\u0002\bTJ\r\u0010U\u001a\u00020\u001aH\u0000¢\u0006\u0002\bVJ\u0016\u0010W\u001a\u00020\u001a2\u0006\u0010X\u001a\u00020!2\u0006\u0010Y\u001a\u00020KJ\u0016\u0010Z\u001a\u00020\u001a2\u0006\u0010X\u001a\u00020!2\u0006\u0010Y\u001a\u00020KJ\u0006\u0010[\u001a\u00020\u001aJ\u0006\u0010\\\u001a\u00020\u001aJ\u0006\u0010]\u001a\u00020\u001aJ\u0006\u0010^\u001a\u00020\u001aJ\u0006\u0010_\u001a\u00020\u001aJ\u000e\u0010`\u001a\u00020\u001a2\u0006\u0010a\u001a\u00020!J\u0006\u0010b\u001a\u00020\u001aJ\u0006\u0010c\u001a\u00020\u001aJ\u0016\u0010d\u001a\u00020\u001a2\u0006\u0010e\u001a\u00020!2\u0006\u0010f\u001a\u00020!J\u0006\u0010g\u001a\u00020\u001aJ\u0006\u0010h\u001a\u00020\u001aJ\u0006\u0010i\u001a\u00020\u001aJ\u0006\u0010j\u001a\u00020\u001aJ\u000e\u0010k\u001a\u00020\u001a2\u0006\u0010l\u001a\u00020\u0018J\u000e\u0010m\u001a\u00020\u001a2\u0006\u0010X\u001a\u00020!J\u000e\u0010n\u001a\u00020\u001a2\u0006\u0010l\u001a\u00020\u0018J\u0016\u0010o\u001a\u00020\u001a2\u0006\u0010p\u001a\u00020\u00072\u0006\u0010X\u001a\u00020!J\u000e\u0010q\u001a\u00020\u001a2\u0006\u0010X\u001a\u00020!J\u000e\u0010r\u001a\u00020\u001a2\u0006\u0010l\u001a\u00020\u0018J\u0016\u0010s\u001a\u00020\u001a2\u0006\u0010p\u001a\u00020\u00072\u0006\u0010X\u001a\u00020!J\u0006\u0010t\u001a\u00020\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020'X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0017\u00101\u001a\b\u0012\u0004\u0012\u0002020-¢\u0006\b\n\u0000\u001a\u0004\b3\u00100R\u0017\u00104\u001a\b\u0012\u0004\u0012\u0002050-¢\u0006\b\n\u0000\u001a\u0004\b6\u00100R\u0017\u00107\u001a\b\u0012\u0004\u0012\u0002080-¢\u0006\b\n\u0000\u001a\u0004\b9\u00100R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020;0-¢\u0006\b\n\u0000\u001a\u0004\b<\u00100R\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020>0-¢\u0006\b\n\u0000\u001a\u0004\b?\u00100¨\u0006v"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/StockTradingOrderViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "mainScheduler", "Lio/reactivex/Scheduler;", "ioScheduler", "publishViewPager", "Lio/reactivex/subjects/PublishSubject;", "", "interactor", "Lbr/com/xpinc/stock/trading/order/domain/StockTradingOrderInteractor;", "interactorExternalOrder", "Lbr/com/xpinc/stock/trading/externalorder/domain/StockTradingExternalOrderInteractor;", "analytics", "Lbr/com/xpinc/stock/trading/order/domain/StockTradingOrderAnalytics;", "externalOrdersAnalytics", "Lbr/com/xpinc/stock/trading/externalorder/domain/StockTradingExternalOrderAnalytics;", "remoteConfigRepository", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "report", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lio/reactivex/subjects/PublishSubject;Lbr/com/xpinc/stock/trading/order/domain/StockTradingOrderInteractor;Lbr/com/xpinc/stock/trading/externalorder/domain/StockTradingExternalOrderInteractor;Lbr/com/xpinc/stock/trading/order/domain/StockTradingOrderAnalytics;Lbr/com/xpinc/stock/trading/externalorder/domain/StockTradingExternalOrderAnalytics;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "_keepAliveSse", "_orderDetailId", "", "keepSseAlive", "", "boolean", "setOrderDetailId", "orderId", "getOrderDetailId", "shouldKeepSseConnection", "currentExternalOrderIndex", "", "getCurrentExternalOrderIndex", "()I", "setCurrentExternalOrderIndex", "(I)V", "stockTradingOrderUIModel", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderUIModel;", "getStockTradingOrderUIModel$order_release", "()Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderUIModel;", "setStockTradingOrderUIModel$order_release", "(Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderUIModel;)V", "stateExternalOrder", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/ExternalOrderBannerState;", "getStateExternalOrder", "()Landroidx/lifecycle/MutableLiveData;", "stateOrderList", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/OrderListState;", "getStateOrderList", "stateOrderPushReject", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/RejectOrderPushState;", "getStateOrderPushReject", "stateOrderPushAccept", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/AcceptOrderPushState;", "getStateOrderPushAccept", "stateCountOrderTerm", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/CountOrderTermState;", "getStateCountOrderTerm", "sseConnectionState", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/SseConnectionState;", "getSseConnectionState", "onCreate", "subscribeTabSelected", "onStop", "onResume", "connectSse", "connectSse$order_release", "addOrder", "order", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemUIModel;", "addPush", "push", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderPushItemUIModel;", "loadOrders", "loadOrders$order_release", "retry", "getOrderTermCount", "getExternalOrders", "showExternalOrders", "showExternalOrders$order_release", "setExternalOrderStateRunningWebview", "setExternalOrderStateRunningWebview$order_release", "openExternalOrderView", "openExternalOrderView$order_release", "rejectOrder", "position", "orderPushUIModel", "acceptOrder", "sendOpenWatchlistEventClick", "sendLoadingScreenView", "sendSuccessPNTScreenView", "sendErrorPNTScreenView", "sendOpenPNTEventClick", "sendSuccessTermScreenView", "count", "sendErrorTermScreenView", "sendOpenTermEventClick", "sendSuccessListOrdersScreenView", "countOrders", "countOrdersPush", "sendErrorListOrdersScreenView", "sendSseConnectionErrorScreenView", "sendUpdateOrderScreenView", "sendUpdatePushScreenView", "sendPushEventClick", "textButton", "sendAcceptPushScreenView", "sendAcceptPushEventClick", "sendAcceptPushFeedbackScreenView", "isSuccess", "sendRejectPushScreenView", "sendRejectPushEventClick", "sendRejectPushFeedbackScreenView", "sendOpenDetailsEventClick", "Companion", "order_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderViewModel extends BaseViewModel {
    private static int ICustomTabsCallbackStub = 1;
    private static int ICustomTabsCallbackStubProxy = 1;
    private static int ICustomTabsCallback_Parcel;
    private static int ICustomTabsService;
    public static final Companion IsEnabledMessage = new Companion(null);
    private final MutableLiveData<SseConnectionState> ArtificialStackFrames;
    private final StockTradingOrderAnalytics ColorUtils;
    private boolean ColorUtilsCompanion;
    private final MutableLiveData<RejectOrderPushState> CoroutineDebuggingKt;
    private String FlutterError;
    private StockTradingOrderUIModel ICustomTabsCallback;
    private final MutableLiveData<AcceptOrderPushState> ICustomTabsCallbackDefault;
    public int IsEnabledMessageCompanion;
    private final Scheduler Messages_gKt;
    private final StockTradingExternalOrderInteractor ToggleMessage;
    private final StockTradingOrderInteractor ToggleMessageCompanion;
    private final StockTradingExternalOrderAnalytics WakelockPlusApi;
    private final MutableLiveData<CountOrderTermState> WakelockPlusApiCodec;
    private final Scheduler WakelockPlusApiCompanion;
    private final IReporter WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final RemoteConfigRepository WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final PublishSubject<Boolean> WakelockPlusApiCompanioncodec2;
    private final MutableLiveData<OrderListState> _BOUNDARY;
    private final MutableLiveData<ExternalOrderBannerState> _CREATION;

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~((~i) | i5);
        int i8 = ~((~i2) | i5);
        int i9 = i7 | i8;
        int i10 = i8 | (~((~i5) | i)) | i7;
        int i11 = i5 + i + i6 + ((-1814252664) * i3) + (2073254503 * i4);
        int i12 = i11 * i11;
        int i13 = ((-223937157) * i5) + 1943797760 + (1745420935 * i) + (i9 * 1162804602) + (1162804602 * i7) + ((-1162804602) * i10) + ((-1386741760) * i6) + ((-1631584256) * i3) + ((-1368915968) * i4) + ((-1053032448) * i12);
        int i14 = (i5 * (-1919122223)) + 1408767311 + (i * (-1919121035)) + (i9 * (-594)) + (i7 * (-594)) + (i10 * 594) + (i6 * (-1919121629)) + (i3 * (-390511720)) + (i4 * 1804971285) + (i12 * 255066112);
        switch (i13 + (i14 * i14 * 379846656)) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return ColorUtils(objArr);
            case 3:
                StockTradingOrderViewModel stockTradingOrderViewModel = (StockTradingOrderViewModel) objArr[0];
                int iIntValue = ((Number) objArr[1]).intValue();
                int iIntValue2 = ((Number) objArr[2]).intValue();
                int i15 = 2 % 2;
                int i16 = ICustomTabsCallbackStubProxy + 75;
                ICustomTabsCallback_Parcel = i16 % 128;
                int i17 = i16 % 2;
                stockTradingOrderViewModel.ColorUtils.IsEnabledMessage(iIntValue, iIntValue2);
                int i18 = ICustomTabsCallback_Parcel + 13;
                ICustomTabsCallbackStubProxy = i18 % 128;
                int i19 = i18 % 2;
                return null;
            case 4:
                return FlutterError(objArr);
            case 5:
                StockTradingOrderViewModel stockTradingOrderViewModel2 = (StockTradingOrderViewModel) objArr[0];
                int iIntValue3 = ((Number) objArr[1]).intValue();
                Throwable th = (Throwable) objArr[2];
                int i20 = 2 % 2;
                Intrinsics.checkNotNullParameter(stockTradingOrderViewModel2, "");
                stockTradingOrderViewModel2.ICustomTabsCallbackDefault.setValue(new AcceptOrderPushState.Error(iIntValue3));
                IReporter iReporter = stockTradingOrderViewModel2.WakelockPlusApiCompanionExternalSyntheticLambda0;
                Intrinsics.checkNotNull(th);
                iReporter.FlutterError(th);
                Unit unit = Unit.INSTANCE;
                int i21 = ICustomTabsCallbackStubProxy + 11;
                ICustomTabsCallback_Parcel = i21 % 128;
                int i22 = i21 % 2;
                return unit;
            case 6:
                return ColorUtilsCompanion(objArr);
            case 7:
                return WakelockPlusApi(objArr);
            case 8:
                return ToggleMessageCompanion(objArr);
            case 9:
                return Messages_gKt(objArr);
            case 10:
                return ToggleMessage(objArr);
            case 11:
                return WakelockPlusApiCompanion(objArr);
            case 12:
                return WakelockPlusApiCodec(objArr);
            case 13:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 14:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            case 15:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            case 16:
                return ArtificialStackFrames(objArr);
            case 17:
                return ICustomTabsCallbackDefault(objArr);
            case 18:
                return CoroutineDebuggingKt(objArr);
            case 19:
                return _BOUNDARY(objArr);
            case 20:
                return _CREATION(objArr);
            case 21:
                return ICustomTabsCallback(objArr);
            default:
                return IsEnabledMessage(objArr);
        }
    }

    @Inject
    public StockTradingOrderViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, @Named(IsEnabledMessage = "publisherViewPagerOrder") PublishSubject<Boolean> publishSubject, StockTradingOrderInteractor stockTradingOrderInteractor, StockTradingExternalOrderInteractor stockTradingExternalOrderInteractor, StockTradingOrderAnalytics stockTradingOrderAnalytics, StockTradingExternalOrderAnalytics stockTradingExternalOrderAnalytics, RemoteConfigRepository remoteConfigRepository, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(publishSubject, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderInteractor, "");
        Intrinsics.checkNotNullParameter(stockTradingExternalOrderInteractor, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderAnalytics, "");
        Intrinsics.checkNotNullParameter(stockTradingExternalOrderAnalytics, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.Messages_gKt = scheduler;
        this.WakelockPlusApiCompanion = scheduler2;
        this.WakelockPlusApiCompanioncodec2 = publishSubject;
        this.ToggleMessageCompanion = stockTradingOrderInteractor;
        this.ToggleMessage = stockTradingExternalOrderInteractor;
        this.ColorUtils = stockTradingOrderAnalytics;
        this.WakelockPlusApi = stockTradingExternalOrderAnalytics;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = remoteConfigRepository;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = iReporter;
        this.ICustomTabsCallback = new StockTradingOrderUIModel(null, 0, null, null, null, 31, null);
        this._CREATION = new MutableLiveData<>();
        this._BOUNDARY = new MutableLiveData<>();
        this.CoroutineDebuggingKt = new MutableLiveData<>();
        this.ICustomTabsCallbackDefault = new MutableLiveData<>();
        this.WakelockPlusApiCodec = new MutableLiveData<>();
        this.ArtificialStackFrames = new MutableLiveData<>();
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(StockTradingOrderViewModel stockTradingOrderViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 7;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        stockTradingOrderViewModel.ColorUtils(true);
        int i4 = ICustomTabsCallback_Parcel + 17;
        ICustomTabsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 49;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        ICustomTabsCallbackStub();
        int i4 = ICustomTabsCallbackStubProxy + 125;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ICustomTabsCallbackStubProxy() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Observable<Boolean> observableObserveOn = this.WakelockPlusApiCompanioncodec2.subscribeOn(this.WakelockPlusApiCompanion).observeOn(this.Messages_gKt);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda23
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 59;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StockTradingOrderViewModel.ColorUtils(this.ColorUtilsCompanion, (Boolean) obj);
                if (i4 != 0) {
                    int i5 = 41 / 0;
                }
                return unitColorUtils;
            }
        };
        compositeDisposable.ColorUtilsCompanion(observableObserveOn.subscribe(new Consumer() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda24
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 121;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderViewModel.WakelockPlusApi(function1, obj);
                if (i4 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = ICustomTabsCallbackStubProxy + 25;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 41 / 0;
        }
    }

    private static final void ICustomTabsService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 101;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 38 / 0;
        }
    }

    private static final Unit IsEnabledMessageCompanion(StockTradingOrderViewModel stockTradingOrderViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 79;
        ICustomTabsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingOrderViewModel, "");
            bool.booleanValue();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingOrderViewModel, "");
        if (!bool.booleanValue()) {
            int i3 = ICustomTabsCallback_Parcel + 125;
            ICustomTabsCallbackStubProxy = i3 % 128;
            stockTradingOrderViewModel.ColorUtilsCompanion = i3 % 2 == 0;
            stockTradingOrderViewModel.onStop();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onStop() {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel.ICustomTabsCallbackStubProxy
            int r1 = r1 + 61
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel.ICustomTabsCallback_Parcel = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L17
            boolean r1 = r3.ColorUtilsCompanion
            r2 = 37
            int r2 = r2 / 0
            if (r1 != 0) goto L2a
            goto L1b
        L17:
            boolean r1 = r3.ColorUtilsCompanion
            if (r1 != 0) goto L2a
        L1b:
            br.com.xpinc.stock.trading.order.domain.StockTradingOrderInteractor r1 = r3.ToggleMessageCompanion
            r1.ColorUtils()
            io.reactivex.disposables.CompositeDisposable r1 = r3.getCompositeDisposable()
            r1.ColorUtilsCompanion()
            super.onStop()
        L2a:
            int r1 = br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel.ICustomTabsCallbackStubProxy
            int r1 = r1 + 1
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel.ICustomTabsCallback_Parcel = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L36
            return
        L36:
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel.onStop():void");
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 21;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (!this.ColorUtilsCompanion) {
            int i4 = ICustomTabsCallback_Parcel + 105;
            ICustomTabsCallbackStubProxy = i4 % 128;
            if (i4 % 2 == 0) {
                ICustomTabsServiceDefault();
                ICustomTabsCallbackStubProxy();
                int i5 = 57 / 0;
            } else {
                ICustomTabsServiceDefault();
                ICustomTabsCallbackStubProxy();
            }
        }
        ICustomTabsServiceStub();
        ICustomTabsServiceStubProxy();
    }

    private void ICustomTabsServiceDefault() {
        int i = 2 % 2;
        final Ref.IntRef intRef = new Ref.IntRef();
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Flowable<OrderStateConnectionUIModel> flowableObserveOn = this.ToggleMessageCompanion.IsEnabledMessage().subscribeOn(this.WakelockPlusApiCompanion).observeOn(this.Messages_gKt);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda9
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 63;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StockTradingOrderViewModel.ColorUtils(1379810753, new Object[]{intRef, this}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -1379810744, zzbd.IsEnabledMessageCompanion());
                int i5 = ColorUtils + 115;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Flowable<OrderStateConnectionUIModel> flowableDoOnSubscribe = flowableObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda10
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 119;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderViewModel.IsEnabledMessage(function1, obj);
                if (i4 == 0) {
                    throw null;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda12
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 89;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockTradingOrderViewModel.IsEnabledMessage(this.FlutterError, (OrderStateConnectionUIModel) obj);
                int i5 = ColorUtilsCompanion + 83;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        };
        Consumer<? super OrderStateConnectionUIModel> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda13
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 75;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderViewModel.ColorUtils(-1905350771, new Object[]{function12, obj}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 1905350787, zzbd.IsEnabledMessageCompanion());
                int i5 = ColorUtils + 113;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda14
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 87;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StockTradingOrderViewModel.ColorUtils(1081024156, new Object[]{this.ColorUtilsCompanion, (Throwable) obj}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -1081024154, zzbd.IsEnabledMessageCompanion());
                int i5 = IsEnabledMessageCompanion + 97;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 50 / 0;
                }
                return unit;
            }
        };
        compositeDisposable.ColorUtilsCompanion(flowableDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda15
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 23;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    StockTradingOrderViewModel.ColorUtilsCompanion(function13, obj);
                    int i4 = 8 / 0;
                } else {
                    StockTradingOrderViewModel.ColorUtilsCompanion(function13, obj);
                }
                int i5 = ColorUtils + 65;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = ICustomTabsCallbackStubProxy + 107;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 48 / 0;
        }
    }

    private static final void ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 59;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallback_Parcel + 83;
        ICustomTabsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit ColorUtilsCompanion(Ref.IntRef intRef, StockTradingOrderViewModel stockTradingOrderViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(intRef, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderViewModel, "");
        intRef.element++;
        stockTradingOrderViewModel._BOUNDARY.setValue(OrderListState.Loading.INSTANCE);
        stockTradingOrderViewModel.ArtificialStackFrames.setValue(new SseConnectionState.Loading(intRef.element));
        Unit unit = Unit.INSTANCE;
        int i2 = ICustomTabsCallbackStubProxy + 75;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object _BOUNDARY(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 119;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = 79 / 0;
        return null;
    }

    private static final Unit FlutterError(StockTradingOrderViewModel stockTradingOrderViewModel, OrderStateConnectionUIModel orderStateConnectionUIModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 85;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderViewModel, "");
        if (Intrinsics.areEqual(orderStateConnectionUIModel, OrderStateConnectionUIModel.Connected.INSTANCE)) {
            stockTradingOrderViewModel.ArtificialStackFrames.setValue(SseConnectionState.Success.INSTANCE);
            stockTradingOrderViewModel.IEngagementSignalsCallback();
        } else if (!(!(orderStateConnectionUIModel instanceof OrderStateConnectionUIModel.UpdateOrder))) {
            int i4 = ICustomTabsCallbackStubProxy + 87;
            ICustomTabsCallback_Parcel = i4 % 128;
            int i5 = i4 % 2;
            OrderStateConnectionUIModel.UpdateOrder updateOrder = (OrderStateConnectionUIModel.UpdateOrder) orderStateConnectionUIModel;
            StockTradingAdicionalFieldsUIModel adicionalInfo = updateOrder.getOrder().getAdicionalInfo();
            if (adicionalInfo != null) {
                int i6 = ICustomTabsCallback_Parcel + 85;
                ICustomTabsCallbackStubProxy = i6 % 128;
                int i7 = i6 % 2;
                if (adicionalInfo.isCustomerOrder()) {
                    stockTradingOrderViewModel.IsEnabledMessageCompanion(updateOrder.getOrder());
                }
            }
        } else if (orderStateConnectionUIModel instanceof OrderStateConnectionUIModel.UpdatePush) {
            OrderStateConnectionUIModel.UpdatePush updatePush = (OrderStateConnectionUIModel.UpdatePush) orderStateConnectionUIModel;
            if (updatePush.getPush().isCustomerPush()) {
                int i8 = ICustomTabsCallback_Parcel + 83;
                ICustomTabsCallbackStubProxy = i8 % 128;
                int i9 = i8 % 2;
                stockTradingOrderViewModel.IsEnabledMessageCompanion(updatePush.getPush());
            }
        } else if (orderStateConnectionUIModel instanceof OrderStateConnectionUIModel.Unauthorized) {
            int i10 = ICustomTabsCallback_Parcel + 27;
            ICustomTabsCallbackStubProxy = i10 % 128;
            if (i10 % 2 == 0) {
                stockTradingOrderViewModel._BOUNDARY.setValue(OrderListState.ExpiredSession.INSTANCE);
                int i11 = 60 / 0;
            } else {
                stockTradingOrderViewModel._BOUNDARY.setValue(OrderListState.ExpiredSession.INSTANCE);
            }
        } else if (Intrinsics.areEqual(orderStateConnectionUIModel, OrderStateConnectionUIModel.ResetConnection.INSTANCE)) {
            stockTradingOrderViewModel.ArtificialStackFrames.setValue(SseConnectionState.Disconnected.INSTANCE);
        } else {
            if (!(orderStateConnectionUIModel instanceof OrderStateConnectionUIModel.NoConnection)) {
                throw new NoWhenBranchMatchedException();
            }
            int i12 = ICustomTabsCallbackStubProxy + 95;
            ICustomTabsCallback_Parcel = i12 % 128;
            int i13 = i12 % 2;
            stockTradingOrderViewModel.ArtificialStackFrames.setValue(SseConnectionState.Error.INSTANCE);
            stockTradingOrderViewModel._BOUNDARY.setValue(OrderListState.Error.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    private static final void _CREATION(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 39;
        ICustomTabsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ICustomTabsCallbackStubProxy + 97;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        StockTradingOrderViewModel stockTradingOrderViewModel = (StockTradingOrderViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 25;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderViewModel, "");
        IReporter iReporter = stockTradingOrderViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        stockTradingOrderViewModel.ArtificialStackFrames.setValue(SseConnectionState.Error.INSTANCE);
        stockTradingOrderViewModel._BOUNDARY.setValue(OrderListState.Error.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsCallbackStubProxy + 81;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void IsEnabledMessageCompanion(StockTradingOrderItemUIModel stockTradingOrderItemUIModel) {
        int i = 2 % 2;
        Iterator<StockTradingOrderItemUIModel> it = this.ICustomTabsCallback.getOrders().iterator();
        int i2 = 0;
        while (true) {
            if (it.hasNext()) {
                int i3 = ICustomTabsCallback_Parcel + 111;
                ICustomTabsCallbackStubProxy = i3 % 128;
                int i4 = i3 % 2;
                if (Intrinsics.areEqual(it.next().getOrderId(), stockTradingOrderItemUIModel.getOrderId())) {
                    break;
                }
                int i5 = ICustomTabsCallback_Parcel + 11;
                ICustomTabsCallbackStubProxy = i5 % 128;
                i2 = i5 % 2 == 0 ? i2 + 28 : i2 + 1;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 >= 0) {
            this.ICustomTabsCallback.getOrders().remove(i2);
        }
        this.ICustomTabsCallback.getOrders().add(0, stockTradingOrderItemUIModel);
        this._BOUNDARY.setValue(OrderListState.UpdateOrder.INSTANCE);
    }

    private final void IsEnabledMessageCompanion(StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel) {
        int i = 2 % 2;
        Iterator<StockTradingOrderPushItemUIModel> it = this.ICustomTabsCallback.getPushNotifications().iterator();
        int i2 = ICustomTabsCallback_Parcel + 89;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        int i4 = 0;
        while (true) {
            if (!it.hasNext()) {
                i4 = -1;
                break;
            } else if (Intrinsics.areEqual(it.next().getConfirmationId(), stockTradingOrderPushItemUIModel.getConfirmationId())) {
                break;
            } else {
                i4++;
            }
        }
        if (i4 >= 0) {
            int i5 = ICustomTabsCallbackStubProxy + 23;
            ICustomTabsCallback_Parcel = i5 % 128;
            if (i5 % 2 != 0) {
                this.ICustomTabsCallback.getPushNotifications().remove(i4);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            this.ICustomTabsCallback.getPushNotifications().remove(i4);
        }
        this.ICustomTabsCallback.getPushNotifications().add(0, stockTradingOrderPushItemUIModel);
        this._BOUNDARY.setValue(OrderListState.UpdatePush.INSTANCE);
    }

    private void IEngagementSignalsCallback() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<StockTradingOrder> singleObserveOn = this.ToggleMessageCompanion.IsEnabledMessageCompanion().subscribeOn(this.WakelockPlusApiCompanion).observeOn(this.Messages_gKt);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 9;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unit = (Unit) StockTradingOrderViewModel.ColorUtils(-1327814755, new Object[]{this.IsEnabledMessage, (StockTradingOrder) obj}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 1327814756, zzbd.IsEnabledMessageCompanion());
                int i4 = ColorUtils + 119;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        };
        Consumer<? super StockTradingOrder> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 53;
                ColorUtilsCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    StockTradingOrderViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
                    obj2.hashCode();
                    throw null;
                }
                StockTradingOrderViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
                int i4 = IsEnabledMessageCompanion + 33;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    throw null;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda22
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 41;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StockTradingOrderViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = IsEnabledMessage + 95;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda25
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 59;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    StockTradingOrderViewModel.ColorUtils(-1252767057, new Object[]{function12, obj}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 1252767057, zzbd.IsEnabledMessageCompanion());
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                StockTradingOrderViewModel.ColorUtils(-1252767057, new Object[]{function12, obj}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 1252767057, zzbd.IsEnabledMessageCompanion());
                int i4 = ColorUtils + 51;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        }));
        int i2 = ICustomTabsCallback_Parcel + 121;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IEngagementSignalsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 51;
        ICustomTabsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 91 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ICustomTabsCallback(java.lang.Object[] r4) {
        /*
            r0 = 0
            r0 = r4[r0]
            br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel r0 = (br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel) r0
            r1 = 1
            r4 = r4[r1]
            br.com.xpinc.stock.trading.order.domain.model.StockTradingOrder r4 = (br.com.xpinc.stock.trading.order.domain.model.StockTradingOrder) r4
            r1 = 2
            int r2 = r1 % r1
            java.lang.String r2 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderUIModel r2 = r0.ICustomTabsCallback
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            br.com.xpinc.stock.trading.order.presentation.model.mapper.StockTradingOrderUIModelMapperKt.IsEnabledMessageCompanion(r2, r4)
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.order.presentation.viewmodel.OrderListState> r4 = r0._BOUNDARY
            br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderUIModel r2 = r0.ICustomTabsCallback
            java.util.List r2 = r2.getOrders()
            int r2 = r2.size()
            if (r2 != 0) goto L52
            int r2 = br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel.ICustomTabsCallback_Parcel
            int r2 = r2 + 121
            int r3 = r2 % 128
            br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel.ICustomTabsCallbackStubProxy = r3
            int r2 = r2 % r1
            if (r2 == 0) goto L44
            br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderUIModel r0 = r0.ICustomTabsCallback
            java.util.List r0 = r0.getPushNotifications()
            int r0 = r0.size()
            if (r0 != 0) goto L52
            br.com.xpinc.stock.trading.order.presentation.viewmodel.OrderListState$Empty r0 = br.com.xpinc.stock.trading.order.presentation.viewmodel.OrderListState.Empty.INSTANCE
            br.com.xpinc.stock.trading.order.presentation.viewmodel.OrderListState r0 = (br.com.xpinc.stock.trading.order.presentation.viewmodel.OrderListState) r0
            goto L5f
        L44:
            br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderUIModel r4 = r0.ICustomTabsCallback
            java.util.List r4 = r4.getPushNotifications()
            r4.size()
            r4 = 0
            r4.hashCode()
            throw r4
        L52:
            br.com.xpinc.stock.trading.order.presentation.viewmodel.OrderListState$Success r0 = br.com.xpinc.stock.trading.order.presentation.viewmodel.OrderListState.Success.INSTANCE
            br.com.xpinc.stock.trading.order.presentation.viewmodel.OrderListState r0 = (br.com.xpinc.stock.trading.order.presentation.viewmodel.OrderListState) r0
            int r2 = br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel.ICustomTabsCallbackStubProxy
            int r2 = r2 + 93
            int r3 = r2 % 128
            br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel.ICustomTabsCallback_Parcel = r3
            int r2 = r2 % r1
        L5f:
            r4.setValue(r0)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel.ICustomTabsCallback(java.lang.Object[]):java.lang.Object");
    }

    private static final void IEngagementSignalsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 95;
        ICustomTabsCallback_Parcel = i2 % 128;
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

    private static final Unit ToggleMessageCompanion(StockTradingOrderViewModel stockTradingOrderViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 9;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderViewModel, "");
        stockTradingOrderViewModel._BOUNDARY.setValue(OrderListState.Error.INSTANCE);
        IReporter iReporter = stockTradingOrderViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsCallbackStubProxy + 93;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 24 / 0;
        }
        return unit;
    }

    public final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 7;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsServiceDefault();
        int i4 = ICustomTabsCallback_Parcel + 97;
        ICustomTabsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private void ICustomTabsServiceStubProxy() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 71;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        if (!this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage("stocks_show_term_trading")) {
            int i4 = ICustomTabsCallbackStubProxy + 47;
            ICustomTabsCallback_Parcel = i4 % 128;
            if (i4 % 2 == 0) {
                this.WakelockPlusApiCodec.setValue(CountOrderTermState.Empty.INSTANCE);
                return;
            } else {
                this.WakelockPlusApiCodec.setValue(CountOrderTermState.Empty.INSTANCE);
                int i5 = 12 / 0;
                return;
            }
        }
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<Integer> singleObserveOn = this.ToggleMessageCompanion.FlutterError().subscribeOn(this.WakelockPlusApiCompanion).observeOn(this.Messages_gKt);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda16
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 65;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                Unit unit = (Unit) StockTradingOrderViewModel.ColorUtils(1292619441, new Object[]{this.IsEnabledMessageCompanion}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -1292619433, zzbd.IsEnabledMessageCompanion());
                int i9 = IsEnabledMessage + 37;
                FlutterError = i9 % 128;
                if (i9 % 2 != 0) {
                    int i10 = 46 / 0;
                }
                return unit;
            }
        };
        Single<Integer> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda17
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i6 = 2 % 2;
                int i7 = FlutterError + 39;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                StockTradingOrderViewModel.FlutterError(function1, obj);
                if (i8 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda18
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 59;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                Unit unitColorUtilsCompanion = StockTradingOrderViewModel.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (Integer) obj);
                int i9 = ColorUtils + 83;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                return unitColorUtilsCompanion;
            }
        };
        Consumer<? super Integer> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda19
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 41;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    StockTradingOrderViewModel.WakelockPlusApiCompanion(function12, obj);
                    int i8 = 85 / 0;
                } else {
                    StockTradingOrderViewModel.WakelockPlusApiCompanion(function12, obj);
                }
                int i9 = IsEnabledMessage + 63;
                ColorUtilsCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    int i10 = 86 / 0;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda20
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = FlutterError + 19;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                StockTradingOrderViewModel stockTradingOrderViewModel = this.IsEnabledMessage;
                Throwable th = (Throwable) obj;
                if (i8 == 0) {
                    return StockTradingOrderViewModel.ColorUtils(stockTradingOrderViewModel, th);
                }
                Unit unitColorUtils = StockTradingOrderViewModel.ColorUtils(stockTradingOrderViewModel, th);
                int i9 = 33 / 0;
                return unitColorUtils;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda21
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 19;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                StockTradingOrderViewModel.IsEnabledMessageCompanion(function13, obj);
                if (i8 == 0) {
                    int i9 = 89 / 0;
                }
            }
        }));
        int i6 = ICustomTabsCallbackStubProxy + 125;
        ICustomTabsCallback_Parcel = i6 % 128;
        int i7 = i6 % 2;
    }

    private static final void ICustomTabsServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 117;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit WakelockPlusApi(StockTradingOrderViewModel stockTradingOrderViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 11;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTradingOrderViewModel, "");
            stockTradingOrderViewModel.WakelockPlusApiCodec.setValue(CountOrderTermState.Loading.INSTANCE);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingOrderViewModel, "");
        stockTradingOrderViewModel.WakelockPlusApiCodec.setValue(CountOrderTermState.Loading.INSTANCE);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ICustomTabsCallbackStubProxy + 15;
        ICustomTabsCallback_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        throw null;
    }

    private static final void ICustomTabsCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 121;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallback_Parcel + 31;
        ICustomTabsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ICustomTabsService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 11;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallbackStubProxy + 33;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        StockTradingOrderViewModel stockTradingOrderViewModel = (StockTradingOrderViewModel) objArr[0];
        Integer num = (Integer) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 23;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderViewModel, "");
        stockTradingOrderViewModel.ICustomTabsCallback.setCountOrderTerm(num.intValue());
        stockTradingOrderViewModel.WakelockPlusApiCodec.setValue(num.intValue() > 0 ? CountOrderTermState.Success.INSTANCE : CountOrderTermState.Empty.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsCallback_Parcel + 77;
        ICustomTabsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApiCompanion(StockTradingOrderViewModel stockTradingOrderViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 61;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingOrderViewModel, "");
            stockTradingOrderViewModel.WakelockPlusApiCodec.setValue(CountOrderTermState.Error.INSTANCE);
            IReporter iReporter = stockTradingOrderViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTradingOrderViewModel, "");
        stockTradingOrderViewModel.WakelockPlusApiCodec.setValue(CountOrderTermState.Error.INSTANCE);
        IReporter iReporter2 = stockTradingOrderViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        int i3 = 50 / 0;
        return Unit.INSTANCE;
    }

    private final void ICustomTabsCallbackStub() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 13;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError()) {
            CompositeDisposable compositeDisposable = getCompositeDisposable();
            Single<List<StockTradingExternalOrder>> singleObserveOn = this.ToggleMessage.FlutterError().subscribeOn(this.WakelockPlusApiCompanion).observeOn(this.Messages_gKt);
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda31
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessageCompanion + 93;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    StockTradingOrderViewModel stockTradingOrderViewModel = this.ColorUtilsCompanion;
                    List list = (List) obj;
                    if (i6 == 0) {
                        return StockTradingOrderViewModel.IsEnabledMessage(stockTradingOrderViewModel, list);
                    }
                    StockTradingOrderViewModel.IsEnabledMessage(stockTradingOrderViewModel, list);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            };
            Consumer<? super List<StockTradingExternalOrder>> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda1
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 69;
                    ColorUtils = i5 % 128;
                    Object obj2 = null;
                    if (i5 % 2 != 0) {
                        StockTradingOrderViewModel.ArtificialStackFrames(function1, obj);
                        obj2.hashCode();
                        throw null;
                    }
                    StockTradingOrderViewModel.ArtificialStackFrames(function1, obj);
                    int i6 = FlutterError + 33;
                    ColorUtils = i6 % 128;
                    if (i6 % 2 == 0) {
                        return;
                    }
                    obj2.hashCode();
                    throw null;
                }
            };
            final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda2
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 95;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unitIsEnabledMessage = StockTradingOrderViewModel.IsEnabledMessage(this.ColorUtils, (Throwable) obj);
                    int i7 = ColorUtilsCompanion + 51;
                    FlutterError = i7 % 128;
                    int i8 = i7 % 2;
                    return unitIsEnabledMessage;
                }
            };
            compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda3
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 45;
                    ColorUtilsCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        StockTradingOrderViewModel.WakelockPlusApiCompanioncodec2(function12, obj);
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                    StockTradingOrderViewModel.WakelockPlusApiCompanioncodec2(function12, obj);
                    int i6 = ColorUtilsCompanion + 99;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                }
            }));
            return;
        }
        int i4 = ICustomTabsCallbackStubProxy + 73;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        this._CREATION.setValue(ExternalOrderBannerState.Hide.INSTANCE);
        int i6 = ICustomTabsCallbackStubProxy + 113;
        ICustomTabsCallback_Parcel = i6 % 128;
        int i7 = i6 % 2;
    }

    private static final void ICustomTabsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 45;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallback_Parcel + 87;
        ICustomTabsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit FlutterError(StockTradingOrderViewModel stockTradingOrderViewModel, List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderViewModel, "");
        StockTradingOrderUIModel stockTradingOrderUIModel = stockTradingOrderViewModel.ICustomTabsCallback;
        Intrinsics.checkNotNull(list);
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        int i2 = ICustomTabsCallbackStubProxy + 13;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            int i4 = ICustomTabsCallbackStubProxy + 3;
            ICustomTabsCallback_Parcel = i4 % 128;
            int i5 = i4 % 2;
            arrayList.add(StockTradingOrderUIModelMapperKt.IsEnabledMessage((StockTradingExternalOrder) it.next()));
        }
        stockTradingOrderUIModel.setExternalOrders(TypeIntrinsics.asMutableList(arrayList));
        if (stockTradingOrderViewModel.ICustomTabsCallback.hasExternalOrder()) {
            stockTradingOrderViewModel._CREATION.setValue(ExternalOrderBannerState.Show.INSTANCE);
            stockTradingOrderViewModel.WakelockPlusApi.ColorUtilsCompanion();
        } else {
            stockTradingOrderViewModel.ICustomTabsCallback.getExternalOrders().clear();
            stockTradingOrderViewModel._CREATION.setValue(ExternalOrderBannerState.Hide.INSTANCE);
            int i6 = ICustomTabsCallbackStubProxy + 9;
            ICustomTabsCallback_Parcel = i6 % 128;
            int i7 = i6 % 2;
        }
        return Unit.INSTANCE;
    }

    private static final void ICustomTabsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 33;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 0 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ICustomTabsCallback_Parcel + 31;
        ICustomTabsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit ToggleMessage(StockTradingOrderViewModel stockTradingOrderViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 83;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderViewModel, "");
        IReporter iReporter = stockTradingOrderViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        stockTradingOrderViewModel._CREATION.setValue(ExternalOrderBannerState.Error.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsCallbackStubProxy + 39;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0043, code lost:
    
        if (r4.IsEnabledMessageCompanion < r4.ICustomTabsCallback.getExternalOrders().size()) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0045, code lost:
    
        r0 = r4.ICustomTabsCallback.getExternalOrders();
        r1 = r4.IsEnabledMessageCompanion;
        r4.IsEnabledMessageCompanion = r1 + 1;
        r4._CREATION.setValue(new br.com.xpinc.stock.trading.order.presentation.viewmodel.ExternalOrderBannerState.Open(r0.get(r1)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0061, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0034, code lost:
    
        if (r4.IsEnabledMessageCompanion < r4.ICustomTabsCallback.getExternalOrders().size()) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ICustomTabsServiceStub() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel.ICustomTabsCallbackStubProxy
            int r1 = r1 + 89
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel.ICustomTabsCallback_Parcel = r2
            int r1 = r1 % r0
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.order.presentation.viewmodel.ExternalOrderBannerState> r1 = r4._CREATION
            java.lang.Object r1 = r1.getValue()
            boolean r1 = r1 instanceof br.com.xpinc.stock.trading.order.presentation.viewmodel.ExternalOrderBannerState.RunningWebview
            r1 = r1 ^ 1
            r2 = 0
            if (r1 == 0) goto L1a
            goto L62
        L1a:
            int r1 = br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel.ICustomTabsCallbackStubProxy
            int r1 = r1 + 41
            int r3 = r1 % 128
            br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel.ICustomTabsCallback_Parcel = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L37
            int r0 = r4.IsEnabledMessageCompanion
            br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderUIModel r1 = r4.ICustomTabsCallback
            java.util.List r1 = r1.getExternalOrders()
            int r1 = r1.size()
            r3 = 93
            int r3 = r3 / r2
            if (r0 >= r1) goto L62
            goto L45
        L37:
            int r0 = r4.IsEnabledMessageCompanion
            br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderUIModel r1 = r4.ICustomTabsCallback
            java.util.List r1 = r1.getExternalOrders()
            int r1 = r1.size()
            if (r0 >= r1) goto L62
        L45:
            br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderUIModel r0 = r4.ICustomTabsCallback
            java.util.List r0 = r0.getExternalOrders()
            int r1 = r4.IsEnabledMessageCompanion
            int r2 = r1 + 1
            r4.IsEnabledMessageCompanion = r2
            java.lang.Object r0 = r0.get(r1)
            br.com.xpinc.stock.trading.order.presentation.model.StockTradingExternalOrderBannerUIModel r0 = (br.com.xpinc.stock.trading.order.presentation.model.StockTradingExternalOrderBannerUIModel) r0
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.order.presentation.viewmodel.ExternalOrderBannerState> r1 = r4._CREATION
            br.com.xpinc.stock.trading.order.presentation.viewmodel.ExternalOrderBannerState$Open r2 = new br.com.xpinc.stock.trading.order.presentation.viewmodel.ExternalOrderBannerState$Open
            r2.<init>(r0)
            r1.setValue(r2)
            return
        L62:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.order.presentation.viewmodel.ExternalOrderBannerState> r0 = r4._CREATION
            br.com.xpinc.stock.trading.order.presentation.viewmodel.ExternalOrderBannerState$Hide r1 = br.com.xpinc.stock.trading.order.presentation.viewmodel.ExternalOrderBannerState.Hide.INSTANCE
            r0.setValue(r1)
            r4.IsEnabledMessageCompanion = r2
            r4.ICustomTabsCallbackStub()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel.ICustomTabsServiceStub():void");
    }

    public final void ICustomTabsService() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 61;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        this._CREATION.setValue(ExternalOrderBannerState.RunningWebview.INSTANCE);
        int i4 = ICustomTabsCallback_Parcel + 121;
        ICustomTabsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 1;
        ICustomTabsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            this.WakelockPlusApi.IsEnabledMessageCompanion();
            ICustomTabsService();
            ICustomTabsServiceStub();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.WakelockPlusApi.IsEnabledMessageCompanion();
        ICustomTabsService();
        ICustomTabsServiceStub();
        int i3 = ICustomTabsCallbackStubProxy + 65;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void IsEnabledMessageCompanion(final int i, StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderPushItemUIModel, "");
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Completable completableObserveOn = this.ToggleMessageCompanion.IsEnabledMessage(stockTradingOrderPushItemUIModel.getConfirmationId()).subscribeOn(this.WakelockPlusApiCompanion).observeOn(this.Messages_gKt);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda26
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 45;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                Unit unitColorUtils = StockTradingOrderViewModel.ColorUtils(this.IsEnabledMessageCompanion);
                int i6 = IsEnabledMessage + 65;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return unitColorUtils;
            }
        };
        Completable completableDoOnSubscribe = completableObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda27
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 55;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                StockTradingOrderViewModel.WakelockPlusApiCodec(function1, obj);
                if (i5 != 0) {
                    int i6 = 28 / 0;
                }
            }
        });
        Action action = new Action() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda28
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i3 = 2 % 2;
                int i4 = FlutterError + 87;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                StockTradingOrderViewModel.IsEnabledMessage(this.IsEnabledMessage, i);
                int i6 = ColorUtils + 1;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 37 / 0;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda29
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 107;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                StockTradingOrderViewModel stockTradingOrderViewModel = this.FlutterError;
                if (i5 == 0) {
                    return StockTradingOrderViewModel.IsEnabledMessageCompanion(stockTradingOrderViewModel, i, (Throwable) obj);
                }
                StockTradingOrderViewModel.IsEnabledMessageCompanion(stockTradingOrderViewModel, i, (Throwable) obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(completableDoOnSubscribe.subscribe(action, new Consumer() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda30
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 99;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                StockTradingOrderViewModel.Messages_gKt(function12, obj);
                int i6 = ColorUtils + 109;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
            }
        }));
        int i3 = ICustomTabsCallbackStubProxy + 53;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void ICustomTabsServiceStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 103;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallbackStubProxy + 29;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit WakelockPlusApiCompanion(StockTradingOrderViewModel stockTradingOrderViewModel) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 17;
        ICustomTabsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingOrderViewModel, "");
            stockTradingOrderViewModel.CoroutineDebuggingKt.setValue(RejectOrderPushState.Loading.INSTANCE);
            unit = Unit.INSTANCE;
            int i3 = 53 / 0;
        } else {
            Intrinsics.checkNotNullParameter(stockTradingOrderViewModel, "");
            stockTradingOrderViewModel.CoroutineDebuggingKt.setValue(RejectOrderPushState.Loading.INSTANCE);
            unit = Unit.INSTANCE;
        }
        int i4 = ICustomTabsCallbackStubProxy + 23;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void ColorUtils(StockTradingOrderViewModel stockTradingOrderViewModel, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderViewModel, "");
        stockTradingOrderViewModel.CoroutineDebuggingKt.setValue(new RejectOrderPushState.Success(i));
        int i3 = ICustomTabsCallbackStubProxy + 1;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void ICustomTabsServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 23;
        ICustomTabsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit IsEnabledMessage(StockTradingOrderViewModel stockTradingOrderViewModel, int i, Throwable th) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderViewModel, "");
        stockTradingOrderViewModel.CoroutineDebuggingKt.setValue(new RejectOrderPushState.Error(i));
        IReporter iReporter = stockTradingOrderViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i3 = ICustomTabsCallbackStubProxy + 83;
        ICustomTabsCallback_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        final StockTradingOrderViewModel stockTradingOrderViewModel = (StockTradingOrderViewModel) objArr[0];
        final int iIntValue = ((Number) objArr[1]).intValue();
        StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel = (StockTradingOrderPushItemUIModel) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderPushItemUIModel, "");
        CompositeDisposable compositeDisposable = stockTradingOrderViewModel.getCompositeDisposable();
        Completable completableObserveOn = stockTradingOrderViewModel.ToggleMessageCompanion.ColorUtils(stockTradingOrderPushItemUIModel.getConfirmationId()).subscribeOn(stockTradingOrderViewModel.WakelockPlusApiCompanion).observeOn(stockTradingOrderViewModel.Messages_gKt);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 1;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return (Unit) StockTradingOrderViewModel.ColorUtils(-398435531, new Object[]{this.ColorUtils}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 398435549, zzbd.IsEnabledMessageCompanion());
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Completable completableDoOnSubscribe = completableObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 47;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderViewModel.ToggleMessage(function1, obj);
                int i5 = IsEnabledMessageCompanion + 125;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 91 / 0;
                }
            }
        });
        Action action = new Action() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda6
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 53;
                FlutterError = i3 % 128;
                Object obj = null;
                if (i3 % 2 == 0) {
                    StockTradingOrderViewModel.ColorUtilsCompanion(this.ColorUtilsCompanion, iIntValue);
                    throw null;
                }
                StockTradingOrderViewModel.ColorUtilsCompanion(this.ColorUtilsCompanion, iIntValue);
                int i4 = FlutterError + 89;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda7
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 47;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unit = (Unit) StockTradingOrderViewModel.ColorUtils(-1139675548, new Object[]{this.IsEnabledMessageCompanion, Integer.valueOf(iIntValue), (Throwable) obj}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 1139675559, zzbd.IsEnabledMessageCompanion());
                int i4 = FlutterError + 63;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        };
        compositeDisposable.ColorUtilsCompanion(completableDoOnSubscribe.subscribe(action, new Consumer() { // from class: br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 85;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1(function12, obj);
                int i5 = ColorUtils + 115;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = ICustomTabsCallbackStubProxy + 71;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    private static final void _BOUNDARY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 3;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallbackStubProxy + 43;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(StockTradingOrderViewModel stockTradingOrderViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 29;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingOrderViewModel, "");
            stockTradingOrderViewModel.ICustomTabsCallbackDefault.setValue(AcceptOrderPushState.Loading.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTradingOrderViewModel, "");
        stockTradingOrderViewModel.ICustomTabsCallbackDefault.setValue(AcceptOrderPushState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessageCompanion(StockTradingOrderViewModel stockTradingOrderViewModel, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderViewModel, "");
        stockTradingOrderViewModel.ICustomTabsCallbackDefault.setValue(new AcceptOrderPushState.Success(i));
        int i3 = ICustomTabsCallbackStubProxy + 55;
        ICustomTabsCallback_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void CoroutineDebuggingKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 39;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallbackStubProxy + 35;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 13 / 0;
        }
    }

    public final void CoroutineDebuggingKt() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 9;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.ToggleMessageCompanion();
        int i4 = ICustomTabsCallbackStubProxy + 103;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 53;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.IsEnabledMessage();
        int i4 = ICustomTabsCallback_Parcel + 77;
        ICustomTabsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void ICustomTabsCallback() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 71;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.IsEnabledMessageCompanion(this.ICustomTabsCallback.getExternalOrders().size());
            int i3 = 76 / 0;
        } else {
            this.ColorUtils.IsEnabledMessageCompanion(this.ICustomTabsCallback.getExternalOrders().size());
        }
        int i4 = ICustomTabsCallback_Parcel + 11;
        ICustomTabsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 57 / 0;
        }
    }

    public final void WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 41;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.IsEnabledMessageCompanion();
        int i4 = ICustomTabsCallback_Parcel + 107;
        ICustomTabsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 96 / 0;
        }
    }

    public final void ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 77;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.Messages_gKt();
        int i4 = ICustomTabsCallback_Parcel + 21;
        ICustomTabsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        StockTradingOrderViewModel stockTradingOrderViewModel = (StockTradingOrderViewModel) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 39;
        ICustomTabsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            stockTradingOrderViewModel.ColorUtils.ColorUtilsCompanion(iIntValue);
            return null;
        }
        stockTradingOrderViewModel.ColorUtils.ColorUtilsCompanion(iIntValue);
        int i3 = 67 / 0;
        return null;
    }

    private static /* synthetic */ Object ICustomTabsCallbackDefault(Object[] objArr) {
        StockTradingOrderViewModel stockTradingOrderViewModel = (StockTradingOrderViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 67;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            stockTradingOrderViewModel.ColorUtils.ColorUtils();
            return null;
        }
        stockTradingOrderViewModel.ColorUtils.ColorUtils();
        int i3 = 61 / 0;
        return null;
    }

    public final void _BOUNDARY() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 117;
        ICustomTabsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.WakelockPlusApiCompanion();
            int i3 = 59 / 0;
        } else {
            this.ColorUtils.WakelockPlusApiCompanion();
        }
        int i4 = ICustomTabsCallbackStubProxy + 19;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 73;
        ICustomTabsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.FlutterError();
            return;
        }
        this.ColorUtils.FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockTradingOrderViewModel stockTradingOrderViewModel = (StockTradingOrderViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 95;
        ICustomTabsCallbackStubProxy = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            stockTradingOrderViewModel.ColorUtils.WakelockPlusApi();
            obj.hashCode();
            throw null;
        }
        stockTradingOrderViewModel.ColorUtils.WakelockPlusApi();
        int i3 = ICustomTabsCallbackStubProxy + 67;
        ICustomTabsCallback_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            return null;
        }
        throw null;
    }

    public final void IsEnabledMessage(String str) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 121;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtils.ColorUtilsCompanion(str);
        int i4 = ICustomTabsCallback_Parcel + 63;
        ICustomTabsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void IsEnabledMessageCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallbackStubProxy + 21;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel = this.ICustomTabsCallback.getPushNotifications().get(i);
        this.ColorUtils.ColorUtilsCompanion(stockTradingOrderPushItemUIModel.getConfirmationId(), stockTradingOrderPushItemUIModel.getSymbol(), stockTradingOrderPushItemUIModel.getSideText(), stockTradingOrderPushItemUIModel.getOrderType(), stockTradingOrderPushItemUIModel.getStatusDescription());
        int i5 = ICustomTabsCallback_Parcel + 67;
        ICustomTabsCallbackStubProxy = i5 % 128;
        int i6 = i5 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        StockTradingOrderViewModel stockTradingOrderViewModel = (StockTradingOrderViewModel) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 9;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            stockTradingOrderViewModel.ColorUtils.IsEnabledMessage(str);
            int i3 = 80 / 0;
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            stockTradingOrderViewModel.ColorUtils.IsEnabledMessage(str);
        }
        int i4 = ICustomTabsCallbackStubProxy + 89;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    public final void FlutterError(boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallbackStubProxy + 99;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel = this.ICustomTabsCallback.getPushNotifications().get(i);
        this.ColorUtils.ColorUtilsCompanion(z, stockTradingOrderPushItemUIModel.getConfirmationId(), stockTradingOrderPushItemUIModel.getSymbol(), stockTradingOrderPushItemUIModel.getSideText(), stockTradingOrderPushItemUIModel.getOrderType(), stockTradingOrderPushItemUIModel.getStatusDescription());
        int i5 = ICustomTabsCallback_Parcel + 5;
        ICustomTabsCallbackStubProxy = i5 % 128;
        int i6 = i5 % 2;
    }

    private static /* synthetic */ Object _CREATION(Object[] objArr) {
        StockTradingOrderViewModel stockTradingOrderViewModel = (StockTradingOrderViewModel) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 97;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel = stockTradingOrderViewModel.ICustomTabsCallback.getPushNotifications().get(iIntValue);
        stockTradingOrderViewModel.ColorUtils.ColorUtils(stockTradingOrderPushItemUIModel.getConfirmationId(), stockTradingOrderPushItemUIModel.getSymbol(), stockTradingOrderPushItemUIModel.getSideText(), stockTradingOrderPushItemUIModel.getOrderType(), stockTradingOrderPushItemUIModel.getStatusDescription());
        int i4 = ICustomTabsCallback_Parcel + 119;
        ICustomTabsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final void ColorUtils(String str) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 69;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtils.IsEnabledMessageCompanion(str);
        int i4 = ICustomTabsCallback_Parcel + 117;
        ICustomTabsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtils(boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallbackStubProxy + 57;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel = this.ICustomTabsCallback.getPushNotifications().get(i);
        this.ColorUtils.FlutterError(z, stockTradingOrderPushItemUIModel.getConfirmationId(), stockTradingOrderPushItemUIModel.getSymbol(), stockTradingOrderPushItemUIModel.getSideText(), stockTradingOrderPushItemUIModel.getOrderType(), stockTradingOrderPushItemUIModel.getStatusDescription());
        int i5 = ICustomTabsCallbackStubProxy + 91;
        ICustomTabsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 33;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.ColorUtilsCompanion();
        int i4 = ICustomTabsCallbackStubProxy + 73;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/StockTradingOrderViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object CoroutineDebuggingKt(Object[] objArr) {
        StockTradingOrderViewModel stockTradingOrderViewModel = (StockTradingOrderViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 107;
        ICustomTabsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(stockTradingOrderViewModel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockTradingOrderViewModel);
        int i3 = ICustomTabsCallbackStubProxy + 25;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtilsCompanion;
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 93;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(-2028566545, new Object[]{function1, obj}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 2028566564, zzbd.IsEnabledMessageCompanion());
        int i4 = ICustomTabsCallback_Parcel + 43;
        ICustomTabsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 87 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        StockTradingOrderViewModel stockTradingOrderViewModel = (StockTradingOrderViewModel) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        Throwable th = (Throwable) objArr[2];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 47;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtils(-408991329, new Object[]{stockTradingOrderViewModel, Integer.valueOf(iIntValue), th}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 408991334, zzbd.IsEnabledMessageCompanion());
        int i4 = ICustomTabsCallback_Parcel + 57;
        ICustomTabsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        StockTradingOrderViewModel stockTradingOrderViewModel = (StockTradingOrderViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 23;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<SseConnectionState> mutableLiveData = stockTradingOrderViewModel.ArtificialStackFrames;
        if (i3 != 0) {
            int i4 = 50 / 0;
        }
        return mutableLiveData;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        Ref.IntRef intRef = (Ref.IntRef) objArr[0];
        StockTradingOrderViewModel stockTradingOrderViewModel = (StockTradingOrderViewModel) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 119;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(intRef, stockTradingOrderViewModel);
        int i4 = ICustomTabsCallbackStubProxy + 107;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 48 / 0;
        }
        return unitColorUtilsCompanion;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        StockTradingOrderViewModel stockTradingOrderViewModel = (StockTradingOrderViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 59;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(stockTradingOrderViewModel);
        if (i3 != 0) {
            int i4 = 25 / 0;
        }
        int i5 = ICustomTabsCallbackStubProxy + 123;
        ICustomTabsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return unitWakelockPlusApi;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockTradingOrderViewModel stockTradingOrderViewModel = (StockTradingOrderViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 83;
        int i3 = i2 % 128;
        ICustomTabsCallbackStubProxy = i3;
        int i4 = i2 % 2;
        MutableLiveData<AcceptOrderPushState> mutableLiveData = stockTradingOrderViewModel.ICustomTabsCallbackDefault;
        int i5 = i3 + 107;
        ICustomTabsCallback_Parcel = i5 % 128;
        if (i5 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockTradingOrderViewModel stockTradingOrderViewModel = (StockTradingOrderViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 119;
        ICustomTabsCallback_Parcel = i2 % 128;
        Object obj = null;
        Object[] objArr2 = new Object[2];
        if (i2 % 2 != 0) {
            objArr2[0] = stockTradingOrderViewModel;
            objArr2[1] = th;
            throw null;
        }
        objArr2[0] = stockTradingOrderViewModel;
        objArr2[1] = th;
        Unit unit = (Unit) ColorUtils(1702267759, objArr2, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -1702267752, zzbd.IsEnabledMessageCompanion());
        int i3 = ICustomTabsCallbackStubProxy + 81;
        ICustomTabsCallback_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockTradingOrderViewModel stockTradingOrderViewModel = (StockTradingOrderViewModel) objArr[0];
        StockTradingOrder stockTradingOrder = (StockTradingOrder) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 121;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtils(-1622706209, new Object[]{stockTradingOrderViewModel, stockTradingOrder}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 1622706230, zzbd.IsEnabledMessageCompanion());
        int i4 = ICustomTabsCallback_Parcel + 89;
        ICustomTabsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 89 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 85;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallback(function1, obj);
        int i4 = ICustomTabsCallback_Parcel + 21;
        ICustomTabsCallbackStubProxy = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    public final boolean ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 25;
        int i3 = i2 % 128;
        ICustomTabsCallbackStubProxy = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        boolean z = this.ColorUtilsCompanion;
        int i4 = i3 + 25;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final void ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 57;
        int i3 = i2 % 128;
        ICustomTabsCallbackStubProxy = i3;
        int i4 = i2 % 2;
        this.FlutterError = str;
        int i5 = i3 + 107;
        ICustomTabsCallback_Parcel = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 64 / 0;
        }
    }

    public final void IsEnabledMessage(int i) {
        ColorUtils(-395939783, new Object[]{this, Integer.valueOf(i)}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 395939798, zzbd.IsEnabledMessageCompanion());
    }

    public final void ColorUtilsCompanion(int i, int i2) {
        ColorUtils(-1884111050, new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 1884111053, zzbd.IsEnabledMessageCompanion());
    }

    public final void _CREATION() {
        ColorUtils(-38342059, new Object[]{this}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 38342065, zzbd.IsEnabledMessageCompanion());
    }

    public final void ColorUtils(int i) {
        ColorUtils(1899288374, new Object[]{this, Integer.valueOf(i)}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -1899288354, zzbd.IsEnabledMessageCompanion());
    }

    public final void WakelockPlusApiCodec() {
        ColorUtils(-1447832468, new Object[]{this}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 1447832485, zzbd.IsEnabledMessageCompanion());
    }

    public final void FlutterError(String str) {
        ColorUtils(2090753376, new Object[]{this, str}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -2090753362, zzbd.IsEnabledMessageCompanion());
    }

    private void ColorUtils(boolean z) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 63;
        ICustomTabsCallbackStubProxy = i2 % 128;
        this.ColorUtilsCompanion = i2 % 2 != 0;
    }

    public final StockTradingOrderUIModel WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 113;
        ICustomTabsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ICustomTabsCallback;
        }
        throw null;
    }

    public final MutableLiveData<RejectOrderPushState> ToggleMessageCompanion() {
        MutableLiveData<RejectOrderPushState> mutableLiveData;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy;
        int i3 = i2 + 43;
        ICustomTabsCallback_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            mutableLiveData = this.CoroutineDebuggingKt;
            int i4 = 39 / 0;
        } else {
            mutableLiveData = this.CoroutineDebuggingKt;
        }
        int i5 = i2 + 13;
        ICustomTabsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<AcceptOrderPushState> ToggleMessage() {
        return (MutableLiveData) ColorUtils(99319716, new Object[]{this}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -99319712, zzbd.IsEnabledMessageCompanion());
    }

    public final MutableLiveData<OrderListState> ColorUtils() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 25;
        ICustomTabsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return this._BOUNDARY;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<ExternalOrderBannerState> IsEnabledMessageCompanion() {
        MutableLiveData<ExternalOrderBannerState> mutableLiveData;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy;
        int i3 = i2 + 1;
        ICustomTabsCallback_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            mutableLiveData = this._CREATION;
            int i4 = 86 / 0;
        } else {
            mutableLiveData = this._CREATION;
        }
        int i5 = i2 + 13;
        ICustomTabsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<CountOrderTermState> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 41;
        ICustomTabsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return this.WakelockPlusApiCodec;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<SseConnectionState> ColorUtilsCompanion() {
        return (MutableLiveData) ColorUtils(1441537938, new Object[]{this}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -1441537928, zzbd.IsEnabledMessageCompanion());
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 61;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtils(int i, StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel) {
        ColorUtils(-2083944513, new Object[]{this, Integer.valueOf(i), stockTradingOrderPushItemUIModel}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 2083944525, zzbd.IsEnabledMessageCompanion());
    }

    private static final Unit ColorUtils(StockTradingOrderViewModel stockTradingOrderViewModel, StockTradingOrder stockTradingOrder) {
        return (Unit) ColorUtils(-1622706209, new Object[]{stockTradingOrderViewModel, stockTradingOrder}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 1622706230, zzbd.IsEnabledMessageCompanion());
    }

    private static final Unit IsEnabledMessageCompanion(StockTradingOrderViewModel stockTradingOrderViewModel, Integer num) {
        return (Unit) ColorUtils(821104628, new Object[]{stockTradingOrderViewModel, num}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -821104615, zzbd.IsEnabledMessageCompanion());
    }

    private static final Unit FlutterError(StockTradingOrderViewModel stockTradingOrderViewModel, Throwable th) {
        return (Unit) ColorUtils(1702267759, new Object[]{stockTradingOrderViewModel, th}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -1702267752, zzbd.IsEnabledMessageCompanion());
    }

    private static final void ICustomTabsCallback(Function1 function1, Object obj) {
        ColorUtils(-2028566545, new Object[]{function1, obj}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 2028566564, zzbd.IsEnabledMessageCompanion());
    }

    private static final Unit ColorUtilsCompanion(StockTradingOrderViewModel stockTradingOrderViewModel, int i, Throwable th) {
        return (Unit) ColorUtils(-408991329, new Object[]{stockTradingOrderViewModel, Integer.valueOf(i), th}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 408991334, zzbd.IsEnabledMessageCompanion());
    }

    static {
        int i = ICustomTabsService + 15;
        ICustomTabsCallbackStub = i % 128;
        if (i % 2 == 0) {
            int i2 = 0 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(StockTradingOrderViewModel stockTradingOrderViewModel, int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback_Parcel + 55;
        ICustomTabsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils(stockTradingOrderViewModel, i);
        int i5 = ICustomTabsCallbackStubProxy + 19;
        ICustomTabsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ Unit FlutterError(StockTradingOrderViewModel stockTradingOrderViewModel, int i, Throwable th) {
        return (Unit) ColorUtils(-1139675548, new Object[]{stockTradingOrderViewModel, Integer.valueOf(i), th}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 1139675559, zzbd.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingOrderViewModel stockTradingOrderViewModel, OrderStateConnectionUIModel orderStateConnectionUIModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 9;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stockTradingOrderViewModel, orderStateConnectionUIModel);
        int i4 = ICustomTabsCallback_Parcel + 33;
        ICustomTabsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 113;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        CoroutineDebuggingKt(function1, obj);
        int i4 = ICustomTabsCallback_Parcel + 71;
        ICustomTabsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 71;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsServiceStubProxy(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = ICustomTabsCallback_Parcel + 61;
        ICustomTabsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 113;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallbackStub(function1, obj);
        if (i3 != 0) {
            int i4 = 74 / 0;
        }
        int i5 = ICustomTabsCallbackStubProxy + 117;
        ICustomTabsCallback_Parcel = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTradingOrderViewModel stockTradingOrderViewModel, Throwable th) {
        return (Unit) ColorUtils(1081024156, new Object[]{stockTradingOrderViewModel, th}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -1081024154, zzbd.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ void WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 35;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallback_Parcel(function1, obj);
        int i4 = ICustomTabsCallback_Parcel + 123;
        ICustomTabsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingOrderViewModel stockTradingOrderViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 115;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(stockTradingOrderViewModel, bool);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockTradingOrderViewModel, bool);
        int i3 = ICustomTabsCallback_Parcel + 25;
        ICustomTabsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 93;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallbackDefault(function1, obj);
        if (i3 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingOrderViewModel stockTradingOrderViewModel, StockTradingOrder stockTradingOrder) {
        return (Unit) ColorUtils(-1327814755, new Object[]{stockTradingOrderViewModel, stockTradingOrder}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 1327814756, zzbd.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 35;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsService_Parcel(function1, obj);
        int i4 = ICustomTabsCallbackStubProxy + 25;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 29;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsServiceStub(function1, obj);
        int i4 = ICustomTabsCallbackStubProxy + 61;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(Ref.IntRef intRef, StockTradingOrderViewModel stockTradingOrderViewModel) {
        return (Unit) ColorUtils(1379810753, new Object[]{intRef, stockTradingOrderViewModel}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -1379810744, zzbd.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingOrderViewModel stockTradingOrderViewModel, List list) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 5;
        ICustomTabsCallbackStubProxy = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            FlutterError(stockTradingOrderViewModel, list);
            obj.hashCode();
            throw null;
        }
        Unit unitFlutterError = FlutterError(stockTradingOrderViewModel, list);
        int i3 = ICustomTabsCallbackStubProxy + 119;
        ICustomTabsCallback_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            return unitFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingOrderViewModel stockTradingOrderViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 101;
        ICustomTabsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            ToggleMessage(stockTradingOrderViewModel, th);
            throw null;
        }
        Unit unitToggleMessage = ToggleMessage(stockTradingOrderViewModel, th);
        int i3 = ICustomTabsCallback_Parcel + 125;
        ICustomTabsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        return unitToggleMessage;
    }

    public static /* synthetic */ void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 39;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallbackStubProxy(function1, obj);
        if (i3 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = ICustomTabsCallbackStubProxy + 83;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 42 / 0;
        }
    }

    public static /* synthetic */ void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 3;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        _BOUNDARY(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(StockTradingOrderViewModel stockTradingOrderViewModel) {
        return (Unit) ColorUtils(1292619441, new Object[]{stockTradingOrderViewModel}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -1292619433, zzbd.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ void ColorUtilsCompanion(StockTradingOrderViewModel stockTradingOrderViewModel, int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallbackStubProxy + 107;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion(stockTradingOrderViewModel, i);
        if (i4 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 101;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsServiceDefault(function1, obj);
        int i4 = ICustomTabsCallback_Parcel + 55;
        ICustomTabsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingOrderViewModel stockTradingOrderViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 79;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(stockTradingOrderViewModel, th);
        int i4 = ICustomTabsCallback_Parcel + 31;
        ICustomTabsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApiCompanion;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 51;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        _CREATION(function1, obj);
        int i4 = ICustomTabsCallbackStubProxy + 41;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 66 / 0;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTradingOrderViewModel stockTradingOrderViewModel, Integer num) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 7;
        ICustomTabsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) ColorUtils(821104628, new Object[]{stockTradingOrderViewModel, num}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -821104615, zzbd.IsEnabledMessageCompanion());
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingOrderViewModel stockTradingOrderViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 37;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(stockTradingOrderViewModel);
        int i4 = ICustomTabsCallbackStubProxy + 43;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return unitWakelockPlusApiCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTradingOrderViewModel stockTradingOrderViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 53;
        ICustomTabsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            ToggleMessageCompanion(stockTradingOrderViewModel, th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(stockTradingOrderViewModel, th);
        int i3 = ICustomTabsCallback_Parcel + 7;
        ICustomTabsCallbackStubProxy = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 67 / 0;
        }
        return unitToggleMessageCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTradingOrderViewModel stockTradingOrderViewModel, int i, Throwable th) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback_Parcel + 121;
        ICustomTabsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(stockTradingOrderViewModel, i, th);
        if (i4 == 0) {
            int i5 = 93 / 0;
        }
        int i6 = ICustomTabsCallbackStubProxy + 97;
        ICustomTabsCallback_Parcel = i6 % 128;
        int i7 = i6 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingOrderViewModel stockTradingOrderViewModel) {
        return (Unit) ColorUtils(-398435531, new Object[]{stockTradingOrderViewModel}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 398435549, zzbd.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 77;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsService(function1, obj);
        if (i3 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = ICustomTabsCallback_Parcel + 85;
        ICustomTabsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 19 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 11;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallbackDefault(function1, obj);
        int i4 = ICustomTabsCallback_Parcel + 113;
        ICustomTabsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }
}
