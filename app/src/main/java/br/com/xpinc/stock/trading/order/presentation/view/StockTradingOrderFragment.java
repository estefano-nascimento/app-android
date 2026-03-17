package br.com.xpinc.stock.trading.order.presentation.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.MutableLiveData;
import br.com.topaz.heartbeat.sensors.a;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.commons.deeplink.DeeplinkKt;
import br.com.xpinc.stock.trading.externalorder.presentation.model.StockTradingExternalOrderUIModel;
import br.com.xpinc.stock.trading.externalorder.presentation.view.StockTradingExternalOrderActivity;
import br.com.xpinc.stock.trading.order.R;
import br.com.xpinc.stock.trading.order.databinding.StockTradingOrderFragmentBinding;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderItemUIModel;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderPushItemUIModel;
import br.com.xpinc.stock.trading.order.presentation.model.mapper.StockTradingOrderUIModelMapperKt;
import br.com.xpinc.stock.trading.order.presentation.view.adapter.StockTradingOrderListAdapter;
import br.com.xpinc.stock.trading.order.presentation.view.adapter.StockTradingOrderListListener;
import br.com.xpinc.stock.trading.order.presentation.view.adapter.StockTradingOrderPushListAdapter;
import br.com.xpinc.stock.trading.order.presentation.view.adapter.StockTradingOrderPushListListener;
import br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderFeedbackView;
import br.com.xpinc.stock.trading.order.presentation.viewmodel.AcceptOrderPushState;
import br.com.xpinc.stock.trading.order.presentation.viewmodel.CountOrderTermState;
import br.com.xpinc.stock.trading.order.presentation.viewmodel.ExternalOrderBannerState;
import br.com.xpinc.stock.trading.order.presentation.viewmodel.OrderListState;
import br.com.xpinc.stock.trading.order.presentation.viewmodel.RejectOrderPushState;
import br.com.xpinc.stock.trading.order.presentation.viewmodel.SseConnectionState;
import br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel;
import br.com.xpinc.stock.widget.bottomsheet.BottomSheetAlertDialog;
import br.com.xpinc.stock.widget.card.TradingCountCardView;
import br.com.xpinc.stock.widget.xpviewcomponents.banner.ServiceDialog;
import br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity;
import br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.internal.measurement.zzbd;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.alerts.SomaAlert;
import com.xpinc.soma.typography.SomaTextView;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 [2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001[B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J$\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u001a\u0010+\u001a\u00020\"2\u0006\u0010,\u001a\u00020&2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\b\u0010-\u001a\u00020\"H\u0016J\b\u0010.\u001a\u00020\"H\u0002J\u000e\u00102\u001a\u00020\"2\u0006\u00103\u001a\u000204J\b\u00105\u001a\u00020\"H\u0002J\u0018\u00106\u001a\u00020\"2\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0016J\u0018\u0010;\u001a\u00020\"2\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0016J\u0010\u0010<\u001a\u00020\"2\u0006\u00107\u001a\u000208H\u0017J\u0010\u0010=\u001a\u00020\"2\u0006\u0010>\u001a\u00020?H\u0016J\"\u0010@\u001a\u00020\"2\u0006\u0010A\u001a\u00020:2\u0006\u0010B\u001a\u00020:2\b\u0010C\u001a\u0004\u0018\u00010DH\u0016J\u0018\u0010E\u001a\u00020\"2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020IH\u0002J\u0010\u0010J\u001a\u00020\"2\u0006\u0010K\u001a\u00020:H\u0007J\u0010\u0010L\u001a\u00020\"2\u0006\u0010K\u001a\u00020:H\u0007J\b\u0010M\u001a\u00020\"H\u0002J\b\u0010N\u001a\u00020\"H\u0002J\u0006\u0010O\u001a\u00020\"JR\u0010P\u001a\u00020\"2\u0006\u0010Q\u001a\u00020G2\u0006\u0010R\u001a\u00020G2\n\b\u0002\u0010S\u001a\u0004\u0018\u00010T2\u0010\b\u0002\u0010U\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010V2\n\b\u0002\u0010W\u001a\u0004\u0018\u00010G2\u0010\b\u0002\u0010X\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010VJ\u001a\u0010Y\u001a\u00020\"2\b\u0010Z\u001a\u0004\u0018\u00010D2\u0006\u0010A\u001a\u00020:H\u0016R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020100X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\\"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/view/StockTradingOrderFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "Lbr/com/xpinc/stock/trading/order/presentation/view/adapter/StockTradingOrderListListener;", "Lbr/com/xpinc/stock/trading/order/presentation/view/adapter/StockTradingOrderPushListListener;", "<init>", "()V", "flutterCrossingManager", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "getFlutterCrossingManager", "()Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "setFlutterCrossingManager", "(Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;)V", "vm", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/StockTradingOrderViewModel;", "getVm", "()Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/StockTradingOrderViewModel;", "vm$delegate", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "dialog", "Lbr/com/xpinc/stock/widget/bottomsheet/BottomSheetAlertDialog;", "adapterOrders", "Lbr/com/xpinc/stock/trading/order/presentation/view/adapter/StockTradingOrderListAdapter;", "getAdapterOrders", "()Lbr/com/xpinc/stock/trading/order/presentation/view/adapter/StockTradingOrderListAdapter;", "adapterOrders$delegate", "Lkotlin/Lazy;", "adapterOrdersPush", "Lbr/com/xpinc/stock/trading/order/presentation/view/adapter/StockTradingOrderPushListAdapter;", "getAdapterOrdersPush", "()Lbr/com/xpinc/stock/trading/order/presentation/view/adapter/StockTradingOrderPushListAdapter;", "adapterOrdersPush$delegate", "binding", "Lbr/com/xpinc/stock/trading/order/databinding/StockTradingOrderFragmentBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "onViewCreated", Promotion.ACTION_VIEW, "onDestroy", "setupObservers", "stateOrderListObserver", "Lbr/com/xpinc/commons/shared/viewmodel/SafeObserver;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/OrderListState;", "updateOrderDetail", "orderDetail", "Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailUIModel;", "setupExternalOrderBanner", "acceptOrderPush", "orderPushUIModel", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderPushItemUIModel;", "position", "", "rejectOrderPush", "editOrderPush", "detailOrder", "orderUIModel", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemUIModel;", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "showAlert", "message", "", "alertTpe", "Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "showOrderList", "count", "showPushList", "showRetryFeedback", "showEmptyFeedback", "showErrorFeedback", "showFeedback", "title", "description", "illustration", "Landroid/graphics/drawable/Drawable;", "illustrationAction", "Lkotlin/Function0;", "secondaryActionText", "secondaryAction", "startActivityForResult", "intent", "Companion", "order_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderFragment extends BaseMvvmFragment implements StockTradingOrderListListener, StockTradingOrderPushListListener {
    static final /* synthetic */ KProperty<Object>[] FlutterError = {Reflection.property1(new PropertyReference1Impl(StockTradingOrderFragment.class, "vm", "getVm()Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/StockTradingOrderViewModel;", 0))};
    public static final Companion IsEnabledMessage = new Companion(null);
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private StockTradingOrderFragmentBinding ColorUtilsCompanion;
    private final FragmentViewModelDelegate ToggleMessageCompanion;
    private BottomSheetAlertDialog WakelockPlusApiCompanion;

    @Inject
    public FlutterCrossingManager flutterCrossingManager;
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment$$ExternalSyntheticLambda7
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 111;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            StockTradingOrderListAdapter stockTradingOrderListAdapter = (StockTradingOrderListAdapter) StockTradingOrderFragment.IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{this.IsEnabledMessage}, -468496601, 468496603, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
            int i4 = ColorUtils + 1;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return stockTradingOrderListAdapter;
            }
            throw null;
        }
    });
    private final Lazy IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment$$ExternalSyntheticLambda8
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 35;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            StockTradingOrderPushListAdapter stockTradingOrderPushListAdapterColorUtilsCompanion = StockTradingOrderFragment.ColorUtilsCompanion(this.ColorUtils);
            int i4 = FlutterError + 53;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return stockTradingOrderPushListAdapterColorUtilsCompanion;
            }
            throw null;
        }
    });
    private final SafeObserver<OrderListState> WakelockPlusApi = new SafeObserver<>(new Function1() { // from class: br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment$$ExternalSyntheticLambda9
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 117;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            StockTradingOrderFragment stockTradingOrderFragment = this.FlutterError;
            OrderListState orderListState = (OrderListState) obj;
            if (i3 != 0) {
                return StockTradingOrderFragment.FlutterError(stockTradingOrderFragment, orderListState);
            }
            StockTradingOrderFragment.FlutterError(stockTradingOrderFragment, orderListState);
            throw null;
        }
    });

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~((~i4) | i3 | i6);
        int i8 = ~((~i3) | i4);
        int i9 = ~i6;
        int i10 = i8 | (~(i9 | i4));
        int i11 = ~(i9 | i3);
        int i12 = i4 + i3 + i + ((-1568348280) * i2) + (1617068012 * i5);
        int i13 = i12 * i12;
        int i14 = (((-430874860) * i4) - 739508224) + (1544986862 * i3) + (i7 * 987930861) + ((-987930861) * i10) + (987930861 * i11) + (557056000 * i) + ((-1885339648) * i2) + (1743781888 * i5) + (858456064 * i13);
        int i15 = (i4 * (-973781596)) + 539565670 + (i3 * (-973779706)) + (i7 * 945) + (i10 * (-945)) + (i11 * 945) + (i * (-973780651)) + (i2 * 424585256) + (i5 * 537576796) + (i13 * 1078394880);
        switch (i14 + (i15 * i15 * 192741376)) {
            case 1:
                return ColorUtils(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return ToggleMessageCompanion(objArr);
            case 6:
                return ToggleMessage(objArr);
            case 7:
                return WakelockPlusApi(objArr);
            case 8:
                return Messages_gKt(objArr);
            case 9:
                return WakelockPlusApiCompanion(objArr);
            case 10:
                return WakelockPlusApiCodec(objArr);
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    public StockTradingOrderFragment() {
        final StockTradingOrderFragment stockTradingOrderFragment = this;
        this.ToggleMessageCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(StockTradingOrderViewModel.class), stockTradingOrderFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            private DaggerViewModelFactory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 43;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = stockTradingOrderFragment.getFactory();
                int i4 = IsEnabledMessage + 57;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 83;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessage = IsEnabledMessage();
                int i4 = IsEnabledMessage + 75;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryIsEnabledMessage;
            }
        });
    }

    public final FlutterCrossingManager getFlutterCrossingManager() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 13;
        ToggleMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        FlutterCrossingManager flutterCrossingManager = this.flutterCrossingManager;
        if (flutterCrossingManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i2 + 31;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 50 / 0;
        }
        return flutterCrossingManager;
    }

    static {
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 95;
        WakelockPlusApiCodec = i % 128;
        int i2 = i % 2;
    }

    private final StockTradingOrderViewModel IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderViewModel stockTradingOrderViewModel = (StockTradingOrderViewModel) this.ToggleMessageCompanion.FlutterError(this, FlutterError[0]);
        int i4 = ToggleMessage + 119;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingOrderViewModel;
        }
        throw null;
    }

    private final StockTradingOrderListAdapter IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderListAdapter stockTradingOrderListAdapter = (StockTradingOrderListAdapter) this.ColorUtils.getValue();
        int i4 = Messages_gKt + 51;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 3 / 0;
        }
        return stockTradingOrderListAdapter;
    }

    private static final StockTradingOrderListAdapter ToggleMessageCompanion(StockTradingOrderFragment stockTradingOrderFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderFragment, "");
        StockTradingOrderListAdapter stockTradingOrderListAdapter = new StockTradingOrderListAdapter(stockTradingOrderFragment);
        int i2 = Messages_gKt + 41;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingOrderListAdapter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        StockTradingOrderFragment stockTradingOrderFragment = (StockTradingOrderFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderPushListAdapter stockTradingOrderPushListAdapter = (StockTradingOrderPushListAdapter) stockTradingOrderFragment.IsEnabledMessageCompanion.getValue();
        int i4 = Messages_gKt + 73;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingOrderPushListAdapter;
    }

    private static final StockTradingOrderPushListAdapter Messages_gKt(StockTradingOrderFragment stockTradingOrderFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderFragment, "");
        StockTradingOrderPushListAdapter stockTradingOrderPushListAdapter = new StockTradingOrderPushListAdapter(stockTradingOrderFragment);
        int i2 = Messages_gKt + 61;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingOrderPushListAdapter;
        }
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle savedInstanceState) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            super.onCreate(savedInstanceState);
            getLifecycle().addObserver(IsEnabledMessage());
            int i3 = ToggleMessage + 1;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        super.onCreate(savedInstanceState);
        getLifecycle().addObserver(IsEnabledMessage());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(inflater, "");
        StockTradingOrderFragmentBinding stockTradingOrderFragmentBindingColorUtilsCompanion = StockTradingOrderFragmentBinding.ColorUtilsCompanion(inflater, container);
        this.ColorUtilsCompanion = stockTradingOrderFragmentBindingColorUtilsCompanion;
        Object obj = null;
        if (stockTradingOrderFragmentBindingColorUtilsCompanion == null) {
            int i2 = ToggleMessage + 5;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingOrderFragmentBindingColorUtilsCompanion = null;
        }
        stockTradingOrderFragmentBindingColorUtilsCompanion.setLifecycleOwner(this);
        getLifecycle().addObserver(IsEnabledMessage());
        StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding = this.ColorUtilsCompanion;
        if (stockTradingOrderFragmentBinding == null) {
            int i4 = Messages_gKt + 47;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingOrderFragmentBinding = null;
        }
        View root = stockTradingOrderFragmentBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        int i6 = Messages_gKt + 65;
        ToggleMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return root;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle savedInstanceState) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(view, "");
            super.onViewCreated(view, savedInstanceState);
            IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{this}, -1230927930, 1230927935, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
            ColorUtils();
            return;
        }
        Intrinsics.checkNotNullParameter(view, "");
        super.onViewCreated(view, savedInstanceState);
        IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{this}, -1230927930, 1230927935, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
        ColorUtils();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 37;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            super.onDestroy();
            if (IsEnabledMessage().ICustomTabsCallback_Parcel()) {
                return;
            }
            int i3 = Messages_gKt + 105;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            IsEnabledMessage().ColorUtils().removeObserver(this.WakelockPlusApi);
            return;
        }
        super.onDestroy();
        IsEnabledMessage().ICustomTabsCallback_Parcel();
        throw null;
    }

    private static final Unit FlutterError(StockTradingOrderFragment stockTradingOrderFragment, ExternalOrderBannerState externalOrderBannerState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderFragment, "");
        StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding = null;
        if (Intrinsics.areEqual(externalOrderBannerState, ExternalOrderBannerState.Show.INSTANCE)) {
            int i4 = Messages_gKt + 67;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding2 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i6 = ToggleMessage + 57;
                Messages_gKt = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 4 % 2;
                }
                stockTradingOrderFragmentBinding2 = null;
            }
            ServiceDialog serviceDialog = stockTradingOrderFragmentBinding2.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(serviceDialog, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{serviceDialog}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding3 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingOrderFragmentBinding3 = null;
            }
            stockTradingOrderFragmentBinding3.IsEnabledMessageCompanion.setDismissAction(null);
            stockTradingOrderFragment.IsEnabledMessage().ICustomTabsCallback();
        } else if (Intrinsics.areEqual(externalOrderBannerState, ExternalOrderBannerState.Hide.INSTANCE)) {
            int i8 = ToggleMessage + 73;
            Messages_gKt = i8 % 128;
            if (i8 % 2 != 0) {
                StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding4 = stockTradingOrderFragment.ColorUtilsCompanion;
                throw null;
            }
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding5 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingOrderFragmentBinding = stockTradingOrderFragmentBinding5;
            }
            ServiceDialog serviceDialog2 = stockTradingOrderFragmentBinding.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(serviceDialog2, "");
            ExtentionsKt.FlutterError(serviceDialog2);
        } else if (Intrinsics.areEqual(externalOrderBannerState, ExternalOrderBannerState.Error.INSTANCE)) {
            int i9 = ToggleMessage + 3;
            Messages_gKt = i9 % 128;
            if (i9 % 2 != 0) {
                StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding6 = stockTradingOrderFragment.ColorUtilsCompanion;
                throw null;
            }
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding7 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingOrderFragmentBinding = stockTradingOrderFragmentBinding7;
            }
            ServiceDialog serviceDialog3 = stockTradingOrderFragmentBinding.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(serviceDialog3, "");
            ExtentionsKt.FlutterError(serviceDialog3);
            stockTradingOrderFragment.IsEnabledMessage().WakelockPlusApiCompanioncodec2();
        } else if (externalOrderBannerState instanceof ExternalOrderBannerState.Open) {
            StockTradingExternalOrderActivity.Companion companion_ = StockTradingExternalOrderActivity.INSTANCE;
            Context contextRequireContext = stockTradingOrderFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
            ExternalOrderBannerState.Open open = (ExternalOrderBannerState.Open) externalOrderBannerState;
            stockTradingOrderFragment.startActivityForResult(StockTradingExternalOrderActivity.Companion.ColorUtilsCompanion(contextRequireContext, new StockTradingExternalOrderUIModel(open.ColorUtilsCompanion().getId(), open.ColorUtilsCompanion().getUrl(), open.ColorUtilsCompanion().getJavaScript())), 2);
            stockTradingOrderFragment.IsEnabledMessage().ICustomTabsService();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0070 A[PHI: r14
      0x0070: PHI (r14v15 br.com.xpinc.stock.widget.bottomsheet.BottomSheetAlertDialog) = 
      (r14v14 br.com.xpinc.stock.widget.bottomsheet.BottomSheetAlertDialog)
      (r14v20 br.com.xpinc.stock.widget.bottomsheet.BottomSheetAlertDialog)
     binds: [B:15:0x006e, B:12:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessageCompanion(br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment r13, br.com.xpinc.stock.trading.order.presentation.viewmodel.AcceptOrderPushState r14) {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment.IsEnabledMessageCompanion(br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment, br.com.xpinc.stock.trading.order.presentation.viewmodel.AcceptOrderPushState):kotlin.Unit");
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockTradingOrderFragment stockTradingOrderFragment = (StockTradingOrderFragment) objArr[0];
        RejectOrderPushState rejectOrderPushState = (RejectOrderPushState) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTradingOrderFragment, "");
            Intrinsics.areEqual(rejectOrderPushState, RejectOrderPushState.Loading.INSTANCE);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingOrderFragment, "");
        if (Intrinsics.areEqual(rejectOrderPushState, RejectOrderPushState.Loading.INSTANCE)) {
            BottomSheetAlertDialog bottomSheetAlertDialog = stockTradingOrderFragment.WakelockPlusApiCompanion;
            if (bottomSheetAlertDialog != null) {
                int iIsEnabledMessageCompanion = zzbd.IsEnabledMessageCompanion();
                BottomSheetAlertDialog.IsEnabledMessageCompanion(zzbd.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, 94853241, -94853240, zzbd.IsEnabledMessageCompanion(), new Object[]{bottomSheetAlertDialog}, zzbd.IsEnabledMessageCompanion());
            }
        } else if (rejectOrderPushState instanceof RejectOrderPushState.Error) {
            stockTradingOrderFragment.IsEnabledMessage().ColorUtils(false, ((RejectOrderPushState.Error) rejectOrderPushState).IsEnabledMessageCompanion());
            BottomSheetAlertDialog bottomSheetAlertDialog2 = stockTradingOrderFragment.WakelockPlusApiCompanion;
            if (bottomSheetAlertDialog2 != null) {
                bottomSheetAlertDialog2.dismiss();
            }
            String string = stockTradingOrderFragment.getString(R.string.ColorUtils);
            Intrinsics.checkNotNullExpressionValue(string, "");
            stockTradingOrderFragment.ColorUtils(string, SomaAlert.Mode.Type.ColorUtilsCompanion);
        } else {
            if (!(rejectOrderPushState instanceof RejectOrderPushState.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            int i3 = Messages_gKt + 95;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            RejectOrderPushState.Success success = (RejectOrderPushState.Success) rejectOrderPushState;
            stockTradingOrderFragment.IsEnabledMessage().ColorUtils(true, success.IsEnabledMessage());
            stockTradingOrderFragment.IsEnabledMessage().WakelockPlusApiCompanion().getPushNotifications().remove(success.IsEnabledMessage());
            ((StockTradingOrderPushListAdapter) IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{stockTradingOrderFragment}, 23786503, -23786497, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion())).ColorUtilsCompanion(success.IsEnabledMessage());
            stockTradingOrderFragment.IsEnabledMessageCompanion(stockTradingOrderFragment.IsEnabledMessage().WakelockPlusApiCompanion().countOrderPush());
            BottomSheetAlertDialog bottomSheetAlertDialog3 = stockTradingOrderFragment.WakelockPlusApiCompanion;
            if (bottomSheetAlertDialog3 != null) {
                int i5 = Messages_gKt + 49;
                ToggleMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    bottomSheetAlertDialog3.dismiss();
                    int i6 = 76 / 0;
                } else {
                    bottomSheetAlertDialog3.dismiss();
                }
            }
            String string2 = stockTradingOrderFragment.getString(R.string.IsEnabledMessageCompanion);
            Intrinsics.checkNotNullExpressionValue(string2, "");
            stockTradingOrderFragment.ColorUtils(string2, SomaAlert.Mode.Type.IsEnabledMessageCompanion);
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final StockTradingOrderFragment stockTradingOrderFragment = (StockTradingOrderFragment) objArr[0];
        CountOrderTermState countOrderTermState = (CountOrderTermState) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderFragment, "");
        StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding = null;
        if (Intrinsics.areEqual(countOrderTermState, CountOrderTermState.Empty.INSTANCE)) {
            int i2 = Messages_gKt;
            int i3 = i2 + 109;
            ToggleMessage = i3 % 128;
            if (i3 % 2 == 0) {
                StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding2 = stockTradingOrderFragment.ColorUtilsCompanion;
                stockTradingOrderFragmentBinding.hashCode();
                throw null;
            }
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding3 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding3 == null) {
                int i4 = i2 + 95;
                ToggleMessage = i4 % 128;
                int i5 = i4 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingOrderFragmentBinding3 = null;
            }
            LinearLayoutCompat linearLayoutCompat = stockTradingOrderFragmentBinding3.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(linearLayoutCompat, "");
            ExtentionsKt.FlutterError(linearLayoutCompat);
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding4 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingOrderFragmentBinding = stockTradingOrderFragmentBinding4;
            }
            TradingCountCardView tradingCountCardView = stockTradingOrderFragmentBinding.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNullExpressionValue(tradingCountCardView, "");
            ExtentionsKt.FlutterError(tradingCountCardView);
        } else if (Intrinsics.areEqual(countOrderTermState, CountOrderTermState.Error.INSTANCE)) {
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding5 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingOrderFragmentBinding5 = null;
            }
            LinearLayoutCompat linearLayoutCompat2 = stockTradingOrderFragmentBinding5.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(linearLayoutCompat2, "");
            ExtentionsKt.FlutterError(linearLayoutCompat2);
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding6 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingOrderFragmentBinding = stockTradingOrderFragmentBinding6;
            }
            TradingCountCardView tradingCountCardView2 = stockTradingOrderFragmentBinding.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNullExpressionValue(tradingCountCardView2, "");
            ExtentionsKt.FlutterError(tradingCountCardView2);
            StockTradingOrderViewModel.ColorUtils(-1447832468, new Object[]{stockTradingOrderFragment.IsEnabledMessage()}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 1447832485, zzbd.IsEnabledMessageCompanion());
        } else if (Intrinsics.areEqual(countOrderTermState, CountOrderTermState.Loading.INSTANCE)) {
            int i6 = Messages_gKt + 59;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding7 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingOrderFragmentBinding7 = null;
            }
            LinearLayoutCompat linearLayoutCompat3 = stockTradingOrderFragmentBinding7.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(linearLayoutCompat3, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{linearLayoutCompat3}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding8 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingOrderFragmentBinding = stockTradingOrderFragmentBinding8;
            }
            TradingCountCardView tradingCountCardView3 = stockTradingOrderFragmentBinding.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNullExpressionValue(tradingCountCardView3, "");
            ExtentionsKt.FlutterError(tradingCountCardView3);
        } else {
            if (!(countOrderTermState instanceof CountOrderTermState.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding9 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding9 == null) {
                int i8 = Messages_gKt + 117;
                ToggleMessage = i8 % 128;
                int i9 = i8 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingOrderFragmentBinding9 = null;
            }
            LinearLayoutCompat linearLayoutCompat4 = stockTradingOrderFragmentBinding9.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(linearLayoutCompat4, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{linearLayoutCompat4}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding10 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingOrderFragmentBinding = stockTradingOrderFragmentBinding10;
            }
            TradingCountCardView tradingCountCardView4 = stockTradingOrderFragmentBinding.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNull(tradingCountCardView4);
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{tradingCountCardView4}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            tradingCountCardView4.setCount(Integer.valueOf(stockTradingOrderFragment.IsEnabledMessage().WakelockPlusApiCompanion().getCountOrderTerm()));
            tradingCountCardView4.setTitle(stockTradingOrderFragment.getString(R.string.WakelockPlusApiCompanioncodec2));
            tradingCountCardView4.setHasDetail(Boolean.TRUE);
            tradingCountCardView4.setClickAction(new Function0() { // from class: br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment$$ExternalSyntheticLambda10
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i10 = 2 % 2;
                    int i11 = ColorUtilsCompanion + 63;
                    FlutterError = i11 % 128;
                    int i12 = i11 % 2;
                    StockTradingOrderFragment stockTradingOrderFragment2 = this.IsEnabledMessageCompanion;
                    if (i12 == 0) {
                        return StockTradingOrderFragment.WakelockPlusApiCompanion(stockTradingOrderFragment2);
                    }
                    StockTradingOrderFragment.WakelockPlusApiCompanion(stockTradingOrderFragment2);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
            StockTradingOrderViewModel.ColorUtils(-395939783, new Object[]{stockTradingOrderFragment.IsEnabledMessage(), Integer.valueOf(stockTradingOrderFragment.IsEnabledMessage().WakelockPlusApiCompanion().getCountOrderTerm())}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 395939798, zzbd.IsEnabledMessageCompanion());
        }
        return Unit.INSTANCE;
    }

    private static final Unit WakelockPlusApiCodec(StockTradingOrderFragment stockTradingOrderFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderFragment, "");
        FlutterCrossingManager flutterCrossingManager = stockTradingOrderFragment.getFlutterCrossingManager();
        Context contextRequireContext = stockTradingOrderFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        FlutterCrossingManager.DefaultImpls.crossToFlutter$default(flutterCrossingManager, contextRequireContext, "/term_orders/list", false, 4, null);
        stockTradingOrderFragment.IsEnabledMessage()._BOUNDARY();
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 45;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 52 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        final StockTradingOrderFragment stockTradingOrderFragment = (StockTradingOrderFragment) objArr[0];
        int i = 2 % 2;
        stockTradingOrderFragment.IsEnabledMessage().IsEnabledMessageCompanion().observe(stockTradingOrderFragment.getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 125;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StockTradingOrderFragment.ColorUtils(this.ColorUtils, (ExternalOrderBannerState) obj);
                int i5 = ColorUtilsCompanion + 95;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        stockTradingOrderFragment.IsEnabledMessage().ColorUtils().observeForever(stockTradingOrderFragment.WakelockPlusApi);
        ((MutableLiveData) StockTradingOrderViewModel.ColorUtils(99319716, new Object[]{stockTradingOrderFragment.IsEnabledMessage()}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -99319712, zzbd.IsEnabledMessageCompanion())).observe(stockTradingOrderFragment.getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 43;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockTradingOrderFragment.IsEnabledMessage(this.IsEnabledMessageCompanion, (AcceptOrderPushState) obj);
                int i5 = FlutterError + 33;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        }));
        stockTradingOrderFragment.IsEnabledMessage().ToggleMessageCompanion().observe(stockTradingOrderFragment.getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 63;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = StockTradingOrderFragment.FlutterError(this.ColorUtils, (RejectOrderPushState) obj);
                int i5 = IsEnabledMessage + 113;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        }));
        stockTradingOrderFragment.IsEnabledMessage().IsEnabledMessage().observe(stockTradingOrderFragment.getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 89;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StockTradingOrderFragment.IsEnabledMessageCompanion(this.IsEnabledMessage, (CountOrderTermState) obj);
                if (i4 != 0) {
                    int i5 = 58 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        }));
        ((MutableLiveData) StockTradingOrderViewModel.ColorUtils(1441537938, new Object[]{stockTradingOrderFragment.IsEnabledMessage()}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -1441537928, zzbd.IsEnabledMessageCompanion())).observe(stockTradingOrderFragment.getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 79;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StockTradingOrderFragment.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (SseConnectionState) obj);
                int i5 = FlutterError + 31;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        }));
        int i2 = Messages_gKt + 57;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        StockTradingOrderFragment stockTradingOrderFragment = (StockTradingOrderFragment) objArr[0];
        SseConnectionState sseConnectionState = (SseConnectionState) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderFragment, "");
        StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding = null;
        if (Intrinsics.areEqual(sseConnectionState, SseConnectionState.Error.INSTANCE)) {
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding2 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding2 == null) {
                int i2 = Messages_gKt + 117;
                ToggleMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    stockTradingOrderFragmentBinding.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingOrderFragmentBinding2 = null;
            }
            FrameLayout frameLayout = stockTradingOrderFragmentBinding2.ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            ExtentionsKt.FlutterError(frameLayout);
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding3 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingOrderFragmentBinding3 = null;
            }
            SomaTextView somaTextView = stockTradingOrderFragmentBinding3.WakelockPlusApiCodec;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding4 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingOrderFragmentBinding4 = null;
            }
            RecyclerView recyclerView = stockTradingOrderFragmentBinding4.Messages_gKt;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "");
            ExtentionsKt.FlutterError(recyclerView);
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding5 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingOrderFragmentBinding5 = null;
            }
            LinearLayoutCompat linearLayoutCompat = stockTradingOrderFragmentBinding5.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(linearLayoutCompat, "");
            ExtentionsKt.FlutterError(linearLayoutCompat);
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding6 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingOrderFragmentBinding = stockTradingOrderFragmentBinding6;
            }
            RecyclerView recyclerView2 = stockTradingOrderFragmentBinding.WakelockPlusApiCompanionExternalSyntheticLambda0;
            Intrinsics.checkNotNullExpressionValue(recyclerView2, "");
            ExtentionsKt.FlutterError(recyclerView2);
            IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{stockTradingOrderFragment}, 281853233, -281853223, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
            stockTradingOrderFragment.IsEnabledMessage().WakelockPlusApiCompanionExternalSyntheticLambda1();
        } else if (Intrinsics.areEqual(sseConnectionState, SseConnectionState.Disconnected.INSTANCE)) {
            int i3 = Messages_gKt + 11;
            ToggleMessage = i3 % 128;
            if (i3 % 2 == 0) {
                StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding7 = stockTradingOrderFragment.ColorUtilsCompanion;
                stockTradingOrderFragmentBinding.hashCode();
                throw null;
            }
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding8 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingOrderFragmentBinding8 = null;
            }
            FrameLayout frameLayout2 = stockTradingOrderFragmentBinding8.ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(frameLayout2, "");
            ExtentionsKt.FlutterError(frameLayout2);
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding9 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding9 == null) {
                int i4 = ToggleMessage + 9;
                Messages_gKt = i4 % 128;
                int i5 = i4 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingOrderFragmentBinding9 = null;
            }
            SomaTextView somaTextView2 = stockTradingOrderFragmentBinding9.WakelockPlusApiCodec;
            Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding10 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding10 == null) {
                int i6 = Messages_gKt + 25;
                ToggleMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingOrderFragmentBinding10 = null;
            }
            RecyclerView recyclerView3 = stockTradingOrderFragmentBinding10.Messages_gKt;
            Intrinsics.checkNotNullExpressionValue(recyclerView3, "");
            ExtentionsKt.FlutterError(recyclerView3);
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding11 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingOrderFragmentBinding11 = null;
            }
            LinearLayoutCompat linearLayoutCompat2 = stockTradingOrderFragmentBinding11.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(linearLayoutCompat2, "");
            ExtentionsKt.FlutterError(linearLayoutCompat2);
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding12 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding12 == null) {
                int i7 = Messages_gKt + 65;
                ToggleMessage = i7 % 128;
                int i8 = i7 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingOrderFragmentBinding = stockTradingOrderFragmentBinding12;
            }
            RecyclerView recyclerView4 = stockTradingOrderFragmentBinding.WakelockPlusApiCompanionExternalSyntheticLambda0;
            Intrinsics.checkNotNullExpressionValue(recyclerView4, "");
            ExtentionsKt.FlutterError(recyclerView4);
            stockTradingOrderFragment.ToggleMessage();
            StockTradingOrderViewModel.ColorUtils(-38342059, new Object[]{stockTradingOrderFragment.IsEnabledMessage()}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 38342065, zzbd.IsEnabledMessageCompanion());
            int i9 = Messages_gKt + 53;
            ToggleMessage = i9 % 128;
            int i10 = i9 % 2;
        } else if (!(sseConnectionState instanceof SseConnectionState.Loading) && !Intrinsics.areEqual(sseConnectionState, SseConnectionState.Success.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    private static final Unit ColorUtils(StockTradingOrderFragment stockTradingOrderFragment, OrderListState orderListState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderFragment, "");
        Intrinsics.checkNotNullParameter(orderListState, "");
        StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding = null;
        if (Intrinsics.areEqual(orderListState, OrderListState.Loading.INSTANCE)) {
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding2 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding2 == null) {
                int i2 = ToggleMessage + 51;
                Messages_gKt = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingOrderFragmentBinding2 = null;
            }
            FrameLayout frameLayout = stockTradingOrderFragmentBinding2.ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{frameLayout}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding3 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingOrderFragmentBinding3 = null;
            }
            SomaTextView somaTextView = stockTradingOrderFragmentBinding3.WakelockPlusApiCodec;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding4 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingOrderFragmentBinding4 = null;
            }
            RecyclerView recyclerView = stockTradingOrderFragmentBinding4.Messages_gKt;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "");
            ExtentionsKt.FlutterError(recyclerView);
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding5 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingOrderFragmentBinding5 = null;
            }
            LinearLayoutCompat linearLayoutCompat = stockTradingOrderFragmentBinding5.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(linearLayoutCompat, "");
            ExtentionsKt.FlutterError(linearLayoutCompat);
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding6 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingOrderFragmentBinding6 = null;
            }
            RecyclerView recyclerView2 = stockTradingOrderFragmentBinding6.WakelockPlusApiCompanionExternalSyntheticLambda0;
            Intrinsics.checkNotNullExpressionValue(recyclerView2, "");
            ExtentionsKt.FlutterError(recyclerView2);
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding7 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingOrderFragmentBinding = stockTradingOrderFragmentBinding7;
            }
            StockTradingOrderFeedbackView stockTradingOrderFeedbackView = stockTradingOrderFragmentBinding.FlutterError;
            Intrinsics.checkNotNullExpressionValue(stockTradingOrderFeedbackView, "");
            ExtentionsKt.FlutterError(stockTradingOrderFeedbackView);
            stockTradingOrderFragment.IsEnabledMessage().WakelockPlusApiCompanionExternalSyntheticLambda0();
        } else if (Intrinsics.areEqual(orderListState, OrderListState.Empty.INSTANCE)) {
            int i4 = Messages_gKt + 75;
            ToggleMessage = i4 % 128;
            if (i4 % 2 == 0) {
                StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding8 = stockTradingOrderFragment.ColorUtilsCompanion;
                throw null;
            }
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding9 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingOrderFragmentBinding = stockTradingOrderFragmentBinding9;
            }
            FrameLayout frameLayout2 = stockTradingOrderFragmentBinding.ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(frameLayout2, "");
            ExtentionsKt.FlutterError(frameLayout2);
            stockTradingOrderFragment.IsEnabledMessageCompanion(stockTradingOrderFragment.IsEnabledMessage().WakelockPlusApiCompanion().getExternalOrders().size());
            stockTradingOrderFragment.ColorUtilsCompanion(0);
            StockTradingOrderViewModel.ColorUtils(-1884111050, new Object[]{stockTradingOrderFragment.IsEnabledMessage(), 0, 0}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 1884111053, zzbd.IsEnabledMessageCompanion());
        } else if (Intrinsics.areEqual(orderListState, OrderListState.Error.INSTANCE)) {
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding10 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding10 == null) {
                int i5 = ToggleMessage + 33;
                Messages_gKt = i5 % 128;
                int i6 = i5 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingOrderFragmentBinding10 = null;
            }
            FrameLayout frameLayout3 = stockTradingOrderFragmentBinding10.ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(frameLayout3, "");
            ExtentionsKt.FlutterError(frameLayout3);
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding11 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i7 = ToggleMessage + 111;
                Messages_gKt = i7 % 128;
                int i8 = i7 % 2;
                stockTradingOrderFragmentBinding11 = null;
            }
            SomaTextView somaTextView2 = stockTradingOrderFragmentBinding11.WakelockPlusApiCodec;
            Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding12 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingOrderFragmentBinding12 = null;
            }
            RecyclerView recyclerView3 = stockTradingOrderFragmentBinding12.Messages_gKt;
            Intrinsics.checkNotNullExpressionValue(recyclerView3, "");
            ExtentionsKt.FlutterError(recyclerView3);
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding13 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingOrderFragmentBinding13 = null;
            }
            LinearLayoutCompat linearLayoutCompat2 = stockTradingOrderFragmentBinding13.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(linearLayoutCompat2, "");
            ExtentionsKt.FlutterError(linearLayoutCompat2);
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding14 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingOrderFragmentBinding = stockTradingOrderFragmentBinding14;
            }
            RecyclerView recyclerView4 = stockTradingOrderFragmentBinding.WakelockPlusApiCompanionExternalSyntheticLambda0;
            Intrinsics.checkNotNullExpressionValue(recyclerView4, "");
            ExtentionsKt.FlutterError(recyclerView4);
            IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{stockTradingOrderFragment}, 281853233, -281853223, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
            stockTradingOrderFragment.IsEnabledMessage().WakelockPlusApiCompanionExternalSyntheticLambda1();
        } else if (Intrinsics.areEqual(orderListState, OrderListState.Success.INSTANCE)) {
            int i9 = Messages_gKt + 19;
            ToggleMessage = i9 % 128;
            int i10 = i9 % 2;
            int size = stockTradingOrderFragment.IsEnabledMessage().WakelockPlusApiCompanion().getOrders().size();
            int iCountOrderPush = stockTradingOrderFragment.IsEnabledMessage().WakelockPlusApiCompanion().countOrderPush();
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding15 = stockTradingOrderFragment.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingOrderFragmentBinding = stockTradingOrderFragmentBinding15;
            }
            FrameLayout frameLayout4 = stockTradingOrderFragmentBinding.ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(frameLayout4, "");
            ExtentionsKt.FlutterError(frameLayout4);
            stockTradingOrderFragment.ColorUtilsCompanion(size);
            stockTradingOrderFragment.IsEnabledMessageCompanion(iCountOrderPush);
            StockTradingOrderViewModel.ColorUtils(-1884111050, new Object[]{stockTradingOrderFragment.IsEnabledMessage(), Integer.valueOf(size), Integer.valueOf(iCountOrderPush)}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 1884111053, zzbd.IsEnabledMessageCompanion());
        } else if (orderListState instanceof OrderListState.UpdateOrder) {
            stockTradingOrderFragment.FlutterError(StockTradingOrderUIModelMapperKt.ColorUtils(stockTradingOrderFragment.IsEnabledMessage().WakelockPlusApiCompanion().getOrders().get(0)));
            stockTradingOrderFragment.ColorUtilsCompanion(stockTradingOrderFragment.IsEnabledMessage().WakelockPlusApiCompanion().getOrders().size());
        } else if (Intrinsics.areEqual(orderListState, OrderListState.UpdatePush.INSTANCE)) {
            stockTradingOrderFragment.IsEnabledMessageCompanion(stockTradingOrderFragment.IsEnabledMessage().WakelockPlusApiCompanion().countOrderPush());
        } else {
            if (!Intrinsics.areEqual(orderListState, OrderListState.ExpiredSession.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            Context contextRequireContext = stockTradingOrderFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
            DeeplinkKt.FlutterError(contextRequireContext);
        }
        return Unit.INSTANCE;
    }

    private void FlutterError(StockTradingOrderDetailUIModel stockTradingOrderDetailUIModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingOrderDetailUIModel, "");
            Intrinsics.areEqual(stockTradingOrderDetailUIModel.getOrderId(), IsEnabledMessage().FlutterError());
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailUIModel, "");
        if (Intrinsics.areEqual(stockTradingOrderDetailUIModel.getOrderId(), IsEnabledMessage().FlutterError())) {
            LocalBroadcastManager localBroadcastManagerColorUtilsCompanion = LocalBroadcastManager.ColorUtilsCompanion(requireContext());
            Intent intent = new Intent("ORDER_DETAIL_UPDATE_FILTER");
            intent.putExtra("ORDER_DETAIL_MODEL", stockTradingOrderDetailUIModel);
            localBroadcastManagerColorUtilsCompanion.ColorUtils(intent);
            int i3 = Messages_gKt + 53;
            ToggleMessage = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 2 % 4;
            }
        }
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        StockTradingOrderFragment stockTradingOrderFragment = (StockTradingOrderFragment) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderFragment, "");
        stockTradingOrderFragment.IsEnabledMessage().Messages_gKt();
        stockTradingOrderFragment.IsEnabledMessage().ICustomTabsCallbackDefault();
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 7;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding = this.ColorUtilsCompanion;
        StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding2 = null;
        if (stockTradingOrderFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingOrderFragmentBinding = null;
        }
        stockTradingOrderFragmentBinding.IsEnabledMessageCompanion.setLinkAction(new Function0() { // from class: br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment$$ExternalSyntheticLambda15
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 87;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                Unit unitColorUtils = StockTradingOrderFragment.ColorUtils(this.IsEnabledMessage);
                int i7 = IsEnabledMessageCompanion + 19;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                return unitColorUtils;
            }
        });
        StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding3 = this.ColorUtilsCompanion;
        if (stockTradingOrderFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = Messages_gKt + 47;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        } else {
            stockTradingOrderFragmentBinding2 = stockTradingOrderFragmentBinding3;
        }
        stockTradingOrderFragmentBinding2.IsEnabledMessageCompanion.setDismissAction(new Function0() { // from class: br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 27;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                Unit unitIsEnabledMessageCompanion = StockTradingOrderFragment.IsEnabledMessageCompanion(this.FlutterError);
                int i9 = IsEnabledMessage + 99;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object Messages_gKt(java.lang.Object[] r4) {
        /*
            r0 = 0
            r4 = r4[r0]
            br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment r4 = (br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment) r4
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment.Messages_gKt
            int r2 = r2 + 61
            int r3 = r2 % 128
            br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment.ToggleMessage = r3
            int r2 = r2 % r1
            java.lang.String r3 = ""
            if (r2 != 0) goto L20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            br.com.xpinc.stock.trading.order.databinding.StockTradingOrderFragmentBinding r4 = r4.ColorUtilsCompanion
            r2 = 46
            int r2 = r2 / r0
            if (r4 != 0) goto L38
            goto L27
        L20:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            br.com.xpinc.stock.trading.order.databinding.StockTradingOrderFragmentBinding r4 = r4.ColorUtilsCompanion
            if (r4 != 0) goto L38
        L27:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            int r4 = br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment.Messages_gKt
            int r4 = r4 + 101
            int r0 = r4 % 128
            br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment.ToggleMessage = r0
            int r4 = r4 % r1
            if (r4 != 0) goto L37
            r4 = 3
            int r4 = r4 % r1
        L37:
            r4 = 0
        L38:
            br.com.xpinc.stock.widget.xpviewcomponents.banner.ServiceDialog r4 = r4.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r3)
            android.view.View r4 = (android.view.View) r4
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r4)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment.Messages_gKt(java.lang.Object[]):java.lang.Object");
    }

    private static final Unit FlutterError(StockTradingOrderFragment stockTradingOrderFragment, int i, StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 93;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderFragment, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderPushItemUIModel, "");
        StockTradingOrderViewModel.ColorUtils(-2083944513, new Object[]{stockTradingOrderFragment.IsEnabledMessage(), Integer.valueOf(i), stockTradingOrderPushItemUIModel}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 2083944525, zzbd.IsEnabledMessageCompanion());
        StockTradingOrderViewModel.ColorUtils(2090753376, new Object[]{stockTradingOrderFragment.IsEnabledMessage(), stockTradingOrderPushItemUIModel.getAcceptDialog().getPositiveButton()}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -2090753362, zzbd.IsEnabledMessageCompanion());
        Unit unit = Unit.INSTANCE;
        int i5 = ToggleMessage + 13;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return unit;
    }

    private static final Unit FlutterError(StockTradingOrderFragment stockTradingOrderFragment, StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 13;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderFragment, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderPushItemUIModel, "");
        StockTradingOrderViewModel.ColorUtils(2090753376, new Object[]{stockTradingOrderFragment.IsEnabledMessage(), stockTradingOrderPushItemUIModel.getAcceptDialog().getNegativeButton()}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -2090753362, zzbd.IsEnabledMessageCompanion());
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 47;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.order.presentation.view.adapter.StockTradingOrderPushListListener
    public final void ColorUtils(final StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel, final int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderPushItemUIModel, "");
        StockTradingOrderViewModel stockTradingOrderViewModelIsEnabledMessage = IsEnabledMessage();
        String string = getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda0);
        Intrinsics.checkNotNullExpressionValue(string, "");
        stockTradingOrderViewModelIsEnabledMessage.IsEnabledMessage(string);
        BottomSheetAlertDialog bottomSheetAlertDialogColorUtils = new BottomSheetAlertDialog.Builder().ColorUtilsCompanion(stockTradingOrderPushItemUIModel.getAcceptDialog().getTitle()).ColorUtils(stockTradingOrderPushItemUIModel.getAcceptDialog().getDescription()).IsEnabledMessageCompanion(false).IsEnabledMessageCompanion(stockTradingOrderPushItemUIModel.getAcceptDialog().getPositiveButton(), false, new Function0() { // from class: br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment$$ExternalSyntheticLambda11
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 111;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                Unit unitColorUtils = StockTradingOrderFragment.ColorUtils(this.ColorUtilsCompanion, i, stockTradingOrderPushItemUIModel);
                int i6 = IsEnabledMessage + 57;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return unitColorUtils;
            }
        }).IsEnabledMessage(stockTradingOrderPushItemUIModel.getAcceptDialog().getNegativeButton(), new Function0() { // from class: br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment$$ExternalSyntheticLambda12
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 77;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                StockTradingOrderFragment stockTradingOrderFragment = this.ColorUtils;
                if (i5 == 0) {
                    return StockTradingOrderFragment.ColorUtilsCompanion(stockTradingOrderFragment, stockTradingOrderPushItemUIModel);
                }
                int i6 = 83 / 0;
                return StockTradingOrderFragment.ColorUtilsCompanion(stockTradingOrderFragment, stockTradingOrderPushItemUIModel);
            }
        }).ColorUtilsCompanion().ColorUtils();
        this.WakelockPlusApiCompanion = bottomSheetAlertDialogColorUtils;
        if (bottomSheetAlertDialogColorUtils != null) {
            int i3 = ToggleMessage + 11;
            Messages_gKt = i3 % 128;
            if (i3 % 2 != 0) {
                bottomSheetAlertDialogColorUtils.show(getChildFragmentManager(), Reflection.getOrCreateKotlinClass(BottomSheetAlertDialog.class).getSimpleName());
                throw null;
            }
            bottomSheetAlertDialogColorUtils.show(getChildFragmentManager(), Reflection.getOrCreateKotlinClass(BottomSheetAlertDialog.class).getSimpleName());
            int i4 = ToggleMessage + 71;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        }
        IsEnabledMessage().IsEnabledMessageCompanion(i);
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockTradingOrderFragment stockTradingOrderFragment = (StockTradingOrderFragment) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel = (StockTradingOrderPushItemUIModel) objArr[2];
        int i = 2 % 2;
        int i2 = Messages_gKt + 113;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderFragment, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderPushItemUIModel, "");
        stockTradingOrderFragment.IsEnabledMessage().IsEnabledMessageCompanion(iIntValue, stockTradingOrderPushItemUIModel);
        stockTradingOrderFragment.IsEnabledMessage().ColorUtils(stockTradingOrderPushItemUIModel.getRejectDialog().getPositiveButton());
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 41;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(StockTradingOrderFragment stockTradingOrderFragment, StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingOrderFragment, "");
            Intrinsics.checkNotNullParameter(stockTradingOrderPushItemUIModel, "");
            stockTradingOrderFragment.IsEnabledMessage().ColorUtils(stockTradingOrderPushItemUIModel.getRejectDialog().getNegativeButton());
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTradingOrderFragment, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderPushItemUIModel, "");
        stockTradingOrderFragment.IsEnabledMessage().ColorUtils(stockTradingOrderPushItemUIModel.getRejectDialog().getNegativeButton());
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final StockTradingOrderFragment stockTradingOrderFragment = (StockTradingOrderFragment) objArr[0];
        final StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel = (StockTradingOrderPushItemUIModel) objArr[1];
        final int iIntValue = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderPushItemUIModel, "");
        StockTradingOrderViewModel stockTradingOrderViewModelIsEnabledMessage = stockTradingOrderFragment.IsEnabledMessage();
        String string = stockTradingOrderFragment.getString(R.string.WakelockPlusApiCodec);
        Intrinsics.checkNotNullExpressionValue(string, "");
        stockTradingOrderViewModelIsEnabledMessage.IsEnabledMessage(string);
        BottomSheetAlertDialog bottomSheetAlertDialogColorUtils = new BottomSheetAlertDialog.Builder().ColorUtilsCompanion(stockTradingOrderPushItemUIModel.getRejectDialog().getTitle()).ColorUtils(stockTradingOrderPushItemUIModel.getRejectDialog().getDescription()).IsEnabledMessageCompanion(false).IsEnabledMessageCompanion(stockTradingOrderPushItemUIModel.getRejectDialog().getPositiveButton(), false, new Function0() { // from class: br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment$$ExternalSyntheticLambda13
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 117;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderFragment stockTradingOrderFragment2 = this.IsEnabledMessage;
                if (i4 != 0) {
                    return StockTradingOrderFragment.ColorUtilsCompanion(stockTradingOrderFragment2, iIntValue, stockTradingOrderPushItemUIModel);
                }
                StockTradingOrderFragment.ColorUtilsCompanion(stockTradingOrderFragment2, iIntValue, stockTradingOrderPushItemUIModel);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }).IsEnabledMessage(stockTradingOrderPushItemUIModel.getRejectDialog().getNegativeButton(), new Function0() { // from class: br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment$$ExternalSyntheticLambda14
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 53;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockTradingOrderFragment.IsEnabledMessage(this.ColorUtils, stockTradingOrderPushItemUIModel);
                int i5 = ColorUtilsCompanion + 23;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        }).ColorUtilsCompanion().ColorUtils();
        stockTradingOrderFragment.WakelockPlusApiCompanion = bottomSheetAlertDialogColorUtils;
        if (bottomSheetAlertDialogColorUtils != null) {
            int i2 = Messages_gKt + 5;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            bottomSheetAlertDialogColorUtils.show(stockTradingOrderFragment.getChildFragmentManager(), Reflection.getOrCreateKotlinClass(BottomSheetAlertDialog.class).getSimpleName());
            int i4 = Messages_gKt + 33;
            ToggleMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 3 % 2;
            }
        }
        StockTradingOrderViewModel.ColorUtils(1899288374, new Object[]{stockTradingOrderFragment.IsEnabledMessage(), Integer.valueOf(iIntValue)}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -1899288354, zzbd.IsEnabledMessageCompanion());
        return null;
    }

    @Override // br.com.xpinc.stock.trading.order.presentation.view.adapter.StockTradingOrderListListener
    public final void ColorUtils(StockTradingOrderItemUIModel stockTradingOrderItemUIModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 1;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderItemUIModel, "");
        if (stockTradingOrderItemUIModel.getAction().getShowDetails() == 8) {
            int i4 = ToggleMessage + 5;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 76 / 0;
                return;
            }
            return;
        }
        StockTradingOrderDetailActivity.Companion companion = StockTradingOrderDetailActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        Intent intentColorUtilsCompanion = StockTradingOrderDetailActivity.Companion.ColorUtilsCompanion(contextRequireContext, stockTradingOrderItemUIModel.getAssetSymbol(), StockTradingOrderUIModelMapperKt.ColorUtils(stockTradingOrderItemUIModel));
        StockTradingOrderViewModel.IsEnabledMessageCompanion(IsEnabledMessage());
        IsEnabledMessage().ColorUtilsCompanion(stockTradingOrderItemUIModel.getOrderId());
        IsEnabledMessage().ArtificialStackFrames();
        startActivityForResult(intentColorUtilsCompanion, 321);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int requestCode, int resultCode, Intent data) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 321) {
            int i4 = ToggleMessage + 101;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            IsEnabledMessage().ColorUtilsCompanion((String) null);
            int i6 = Messages_gKt + 121;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    private final void ColorUtils(String str, SomaAlert.Mode.Type type) {
        SomaAlert.Gravity.Type type2;
        FragmentActivity fragmentActivity;
        FrameLayout frameLayout;
        long j;
        boolean z;
        int i;
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 77;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            SomaAlert.Companion companion = SomaAlert.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
            type2 = SomaAlert.Gravity.Type.ColorUtils;
            fragmentActivity = fragmentActivityRequireActivity;
            frameLayout = null;
            j = 4000;
            z = false;
            i = 12;
        } else {
            SomaAlert.Companion companion2 = SomaAlert.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "");
            type2 = SomaAlert.Gravity.Type.ColorUtils;
            fragmentActivity = fragmentActivityRequireActivity2;
            frameLayout = null;
            j = 4000;
            z = false;
            i = 66;
        }
        SomaAlert.Companion.IsEnabledMessage(fragmentActivity, frameLayout, str, type, type2, j, z, i).show();
        int i4 = Messages_gKt + 113;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ColorUtilsCompanion(int i) {
        int i2 = 2 % 2;
        StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding = null;
        if (i <= 0) {
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding2 = this.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingOrderFragmentBinding2 = null;
            }
            SomaTextView somaTextView = stockTradingOrderFragmentBinding2.WakelockPlusApiCodec;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding3 = this.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding3 == null) {
                int i3 = Messages_gKt + 85;
                ToggleMessage = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingOrderFragmentBinding = stockTradingOrderFragmentBinding3;
            }
            RecyclerView recyclerView = stockTradingOrderFragmentBinding.Messages_gKt;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "");
            ExtentionsKt.FlutterError(recyclerView);
            ToggleMessageCompanion();
            return;
        }
        int i5 = Messages_gKt + 11;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            stockTradingOrderFragmentBinding.hashCode();
            throw null;
        }
        StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding4 = this.ColorUtilsCompanion;
        if (stockTradingOrderFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingOrderFragmentBinding4 = null;
        }
        SomaTextView somaTextView2 = stockTradingOrderFragmentBinding4.WakelockPlusApiCodec;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding5 = this.ColorUtilsCompanion;
        if (stockTradingOrderFragmentBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = Messages_gKt + 15;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
            stockTradingOrderFragmentBinding5 = null;
        }
        StockTradingOrderFeedbackView stockTradingOrderFeedbackView = stockTradingOrderFragmentBinding5.FlutterError;
        Intrinsics.checkNotNullExpressionValue(stockTradingOrderFeedbackView, "");
        ExtentionsKt.FlutterError(stockTradingOrderFeedbackView);
        StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding6 = this.ColorUtilsCompanion;
        if (stockTradingOrderFragmentBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingOrderFragmentBinding6 = null;
        }
        RecyclerView recyclerView2 = stockTradingOrderFragmentBinding6.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(recyclerView2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{recyclerView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding7 = this.ColorUtilsCompanion;
        if (stockTradingOrderFragmentBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i8 = ToggleMessage + 11;
            Messages_gKt = i8 % 128;
            int i9 = i8 % 2;
        } else {
            stockTradingOrderFragmentBinding = stockTradingOrderFragmentBinding7;
        }
        stockTradingOrderFragmentBinding.Messages_gKt.setAdapter(IsEnabledMessageCompanion());
        IsEnabledMessageCompanion().ColorUtils(IsEnabledMessage().WakelockPlusApiCompanion().getOrders());
        IsEnabledMessageCompanion().notifyDataSetChanged();
    }

    private void IsEnabledMessageCompanion(int i) {
        int i2 = 2 % 2;
        StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding = null;
        if (i <= 0) {
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding2 = this.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingOrderFragmentBinding2 = null;
            }
            LinearLayoutCompat linearLayoutCompat = stockTradingOrderFragmentBinding2.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(linearLayoutCompat, "");
            ExtentionsKt.FlutterError(linearLayoutCompat);
            StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding3 = this.ColorUtilsCompanion;
            if (stockTradingOrderFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingOrderFragmentBinding = stockTradingOrderFragmentBinding3;
            }
            RecyclerView recyclerView = stockTradingOrderFragmentBinding.WakelockPlusApiCompanionExternalSyntheticLambda0;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "");
            ExtentionsKt.FlutterError(recyclerView);
            return;
        }
        int i3 = Messages_gKt + 65;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding4 = this.ColorUtilsCompanion;
        if (stockTradingOrderFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingOrderFragmentBinding4 = null;
        }
        LinearLayoutCompat linearLayoutCompat2 = stockTradingOrderFragmentBinding4.WakelockPlusApi;
        Intrinsics.checkNotNullExpressionValue(linearLayoutCompat2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{linearLayoutCompat2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        int iCountOrderPush = IsEnabledMessage().WakelockPlusApiCompanion().countOrderPush();
        StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding5 = this.ColorUtilsCompanion;
        if (stockTradingOrderFragmentBinding5 == null) {
            int i4 = ToggleMessage + 73;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i5 = 66 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            stockTradingOrderFragmentBinding5 = null;
        }
        stockTradingOrderFragmentBinding5.ColorUtilsCompanion.setText(String.valueOf(iCountOrderPush));
        StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding6 = this.ColorUtilsCompanion;
        if (stockTradingOrderFragmentBinding6 == null) {
            int i6 = Messages_gKt + 119;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingOrderFragmentBinding6 = null;
        }
        RecyclerView recyclerView2 = stockTradingOrderFragmentBinding6.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNullExpressionValue(recyclerView2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{recyclerView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding7 = this.ColorUtilsCompanion;
        if (stockTradingOrderFragmentBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            stockTradingOrderFragmentBinding = stockTradingOrderFragmentBinding7;
        }
        stockTradingOrderFragmentBinding.WakelockPlusApiCompanionExternalSyntheticLambda0.setAdapter((StockTradingOrderPushListAdapter) IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{this}, 23786503, -23786497, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion()));
        ((StockTradingOrderPushListAdapter) IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{this}, 23786503, -23786497, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion())).IsEnabledMessageCompanion(IsEnabledMessage().WakelockPlusApiCompanion().getPushNotifications());
        IsEnabledMessageCompanion().notifyDataSetChanged();
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 1;
        Messages_gKt = i3 % 128;
        StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding = null;
        if (i3 % 2 != 0) {
            stockTradingOrderFragmentBinding.hashCode();
            throw null;
        }
        StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding2 = this.ColorUtilsCompanion;
        if (stockTradingOrderFragmentBinding2 == null) {
            int i4 = i2 + 33;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            stockTradingOrderFragmentBinding = stockTradingOrderFragmentBinding2;
        }
        StockTradingOrderFeedbackView stockTradingOrderFeedbackView = stockTradingOrderFragmentBinding.FlutterError;
        Intrinsics.checkNotNull(stockTradingOrderFeedbackView);
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{stockTradingOrderFeedbackView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        stockTradingOrderFeedbackView.setFeedbackMessageIconAction(new StockTradingOrderFragment$showRetryFeedback$1$1(IsEnabledMessage()));
        stockTradingOrderFeedbackView.setFeedbackMessageTitle(getString(R.string.ColorUtilsCompanion));
        stockTradingOrderFeedbackView.setFeedbackMessageDescription(getString(R.string.FlutterError));
        int i6 = Messages_gKt + 43;
        ToggleMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 78 / 0;
        }
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        Drawable drawable = ContextCompat.getDrawable(requireContext(), br.com.xpinc.mobile.soma.base.R.drawable.ToggleMessage);
        String string = getString(R.string.Messages_gKt);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = getString(R.string.WakelockPlusApi);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        ColorUtils(this, string, string2, drawable, getString(R.string.ToggleMessageCompanion), new Function0() { // from class: br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 61;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    StockTradingOrderFragment.FlutterError(this.IsEnabledMessage);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Unit unitFlutterError = StockTradingOrderFragment.FlutterError(this.IsEnabledMessage);
                int i4 = ColorUtilsCompanion + 113;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 69 / 0;
                }
                return unitFlutterError;
            }
        }, 8);
        int i2 = Messages_gKt + 37;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 94 / 0;
        }
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(StockTradingOrderFragment stockTradingOrderFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingOrderFragment, "");
            Context contextRequireContext = stockTradingOrderFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
            DeeplinkKt.IsEnabledMessage(contextRequireContext);
            stockTradingOrderFragment.IsEnabledMessage().CoroutineDebuggingKt();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTradingOrderFragment, "");
        Context contextRequireContext2 = stockTradingOrderFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "");
        DeeplinkKt.IsEnabledMessage(contextRequireContext2);
        stockTradingOrderFragment.IsEnabledMessage().CoroutineDebuggingKt();
        int i3 = 38 / 0;
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        StockTradingOrderFragment stockTradingOrderFragment = (StockTradingOrderFragment) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Drawable drawable = ContextCompat.getDrawable(stockTradingOrderFragment.requireContext(), br.com.xpinc.mobile.soma.base.R.drawable.Messages_gKt);
        String string = stockTradingOrderFragment.getString(R.string.ToggleMessage);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = stockTradingOrderFragment.getString(R.string.WakelockPlusApiCompanion);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        ColorUtils(stockTradingOrderFragment, string, string2, drawable, null, null, 56);
        int i4 = ToggleMessage + 93;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static /* synthetic */ void ColorUtils(StockTradingOrderFragment stockTradingOrderFragment, String str, String str2, Drawable drawable, String str3, Function0 function0, int i) {
        Drawable drawable2;
        String str4;
        Function0 function02;
        int i2 = 2 % 2;
        if ((i & 4) != 0) {
            int i3 = ToggleMessage + 121;
            Messages_gKt = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            drawable2 = null;
        } else {
            drawable2 = drawable;
        }
        if ((i & 16) != 0) {
            int i4 = ToggleMessage + 37;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            str4 = null;
        } else {
            str4 = str3;
        }
        if ((i & 32) != 0) {
            int i6 = ToggleMessage + 121;
            Messages_gKt = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 71 / 0;
            }
            function02 = null;
        } else {
            function02 = function0;
        }
        stockTradingOrderFragment.ColorUtils(str, str2, drawable2, null, str4, function02);
    }

    private void ColorUtils(String str, String str2, Drawable drawable, Function0<Unit> function0, String str3, Function0<Unit> function02) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding = this.ColorUtilsCompanion;
        Object obj = null;
        if (stockTradingOrderFragmentBinding == null) {
            int i4 = ToggleMessage + 35;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingOrderFragmentBinding = null;
        }
        StockTradingOrderFeedbackView stockTradingOrderFeedbackView = stockTradingOrderFragmentBinding.FlutterError;
        Intrinsics.checkNotNullExpressionValue(stockTradingOrderFeedbackView, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{stockTradingOrderFeedbackView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        StockTradingOrderFragmentBinding stockTradingOrderFragmentBinding2 = this.ColorUtilsCompanion;
        if (stockTradingOrderFragmentBinding2 == null) {
            int i5 = Messages_gKt + 39;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingOrderFragmentBinding2 = null;
        }
        StockTradingOrderFeedbackView stockTradingOrderFeedbackView2 = stockTradingOrderFragmentBinding2.FlutterError;
        stockTradingOrderFeedbackView2.setFeedbackIllustration(drawable);
        stockTradingOrderFeedbackView2.setFeedbackMessageIconAction(null);
        stockTradingOrderFeedbackView2.setFeedbackMessageTitle(str);
        stockTradingOrderFeedbackView2.setFeedbackMessageDescription(str2);
        stockTradingOrderFeedbackView2.setFeedbackMessageSecondaryActionText(str3);
        stockTradingOrderFeedbackView2.setFeedbackMessageSecondaryAction(function02);
    }

    @Override // androidx.fragment.app.Fragment
    public final void startActivityForResult(Intent intent, int requestCode) {
        int i = 2 % 2;
        super.startActivityForResult(intent, requestCode);
        FragmentActivity activity = getActivity();
        Object obj = null;
        if (activity != null) {
            int i2 = ToggleMessage + 5;
            Messages_gKt = i2 % 128;
            if (i2 % 2 != 0) {
                activity.overridePendingTransition(br.com.xpinc.stock.shared.R.anim.ColorUtilsCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion);
                throw null;
            }
            activity.overridePendingTransition(br.com.xpinc.stock.shared.R.anim.ColorUtilsCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion);
        }
        int i3 = ToggleMessage + 71;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/view/StockTradingOrderFragment$Companion;", "", "<init>", "()V", "ORDER_DETAIL_ACTIVITY_CODE", "", "TAB_INDEX", "", "TERM_ORDERS_LIST", "RESULT_CODE", "newInstance", "Lbr/com/xpinc/stock/trading/order/presentation/view/StockTradingOrderFragment;", FirebaseAnalytics.Param.INDEX, "order_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static /* synthetic */ StockTradingOrderFragment IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 117;
            ColorUtils = i2 % 128;
            return IsEnabledMessage(i2 % 2 == 0 ? 1 : 0);
        }

        private static StockTradingOrderFragment IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            StockTradingOrderFragment stockTradingOrderFragment = new StockTradingOrderFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("tab_index", 0);
            stockTradingOrderFragment.setArguments(bundle);
            int i3 = ColorUtils + 123;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return stockTradingOrderFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockTradingOrderFragment stockTradingOrderFragment = (StockTradingOrderFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 11;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return ToggleMessageCompanion(stockTradingOrderFragment);
        }
        ToggleMessageCompanion(stockTradingOrderFragment);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void Messages_gKt() {
        IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{this}, 281853233, -281853223, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
    }

    public final void setFlutterCrossingManager(FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(flutterCrossingManager, "");
        this.flutterCrossingManager = flutterCrossingManager;
        int i4 = ToggleMessage + 53;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.stock.trading.order.presentation.view.adapter.StockTradingOrderPushListListener
    public final void FlutterError(StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel, int i) {
        IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{this, stockTradingOrderPushItemUIModel, Integer.valueOf(i)}, 1608518248, -1608518244, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.stock.trading.order.presentation.view.adapter.StockTradingOrderPushListListener
    @Deprecated(message = "By product definition, you cannot edit a push order")
    public final void FlutterError(StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 109;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderPushItemUIModel, "");
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(StockTradingOrderFragment stockTradingOrderFragment, SseConnectionState sseConnectionState) {
        return (Unit) IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{stockTradingOrderFragment, sseConnectionState}, -920518468, 920518477, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
    }

    private static final Unit ColorUtils(StockTradingOrderFragment stockTradingOrderFragment, CountOrderTermState countOrderTermState) {
        return (Unit) IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{stockTradingOrderFragment, countOrderTermState}, -3112573, 3112576, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
    }

    private static final Unit IsEnabledMessage(StockTradingOrderFragment stockTradingOrderFragment, RejectOrderPushState rejectOrderPushState) {
        return (Unit) IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{stockTradingOrderFragment, rejectOrderPushState}, 1489933090, -1489933089, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
    }

    private final void FlutterError() {
        IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{this}, -1230927930, 1230927935, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
    }

    private static final Unit WakelockPlusApi(StockTradingOrderFragment stockTradingOrderFragment) {
        return (Unit) IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{stockTradingOrderFragment}, 1967084341, -1967084333, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
    }

    private static final Unit ToggleMessage(StockTradingOrderFragment stockTradingOrderFragment) {
        return (Unit) IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{stockTradingOrderFragment}, 1179304805, -1179304798, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
    }

    private static final Unit IsEnabledMessage(StockTradingOrderFragment stockTradingOrderFragment, int i, StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel) {
        return (Unit) IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{stockTradingOrderFragment, Integer.valueOf(i), stockTradingOrderPushItemUIModel}, -1363966888, 1363966888, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
    }

    private final StockTradingOrderPushListAdapter ColorUtilsCompanion() {
        return (StockTradingOrderPushListAdapter) IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{this}, 23786503, -23786497, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit FlutterError(StockTradingOrderFragment stockTradingOrderFragment, RejectOrderPushState rejectOrderPushState) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 111;
        Messages_gKt = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 != 0) {
            objArr[0] = stockTradingOrderFragment;
            objArr[1] = rejectOrderPushState;
            obj.hashCode();
            throw null;
        }
        objArr[0] = stockTradingOrderFragment;
        objArr[1] = rejectOrderPushState;
        Unit unit = (Unit) IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), objArr, 1489933090, -1489933089, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
        int i3 = Messages_gKt + 115;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTradingOrderFragment stockTradingOrderFragment, CountOrderTermState countOrderTermState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{stockTradingOrderFragment, countOrderTermState}, -3112573, 3112576, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(StockTradingOrderFragment stockTradingOrderFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCodec = WakelockPlusApiCodec(stockTradingOrderFragment);
        int i4 = ToggleMessage + 27;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unitWakelockPlusApiCodec;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ StockTradingOrderListAdapter IsEnabledMessage(StockTradingOrderFragment stockTradingOrderFragment) {
        return (StockTradingOrderListAdapter) IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{stockTradingOrderFragment}, -468496601, 468496603, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingOrderFragment stockTradingOrderFragment, ExternalOrderBannerState externalOrderBannerState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stockTradingOrderFragment, externalOrderBannerState);
        int i4 = ToggleMessage + 67;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unitFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTradingOrderFragment stockTradingOrderFragment, int i, StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 61;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        Unit unit = (Unit) IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{stockTradingOrderFragment, Integer.valueOf(i), stockTradingOrderPushItemUIModel}, -1363966888, 1363966888, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
        int i5 = ToggleMessage + 15;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return unit;
    }

    public static /* synthetic */ StockTradingOrderPushListAdapter ColorUtilsCompanion(StockTradingOrderFragment stockTradingOrderFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 117;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Messages_gKt(stockTradingOrderFragment);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        StockTradingOrderPushListAdapter stockTradingOrderPushListAdapterMessages_gKt = Messages_gKt(stockTradingOrderFragment);
        int i3 = ToggleMessage + 63;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return stockTradingOrderPushListAdapterMessages_gKt;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTradingOrderFragment stockTradingOrderFragment, StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stockTradingOrderFragment, stockTradingOrderPushItemUIModel);
        int i4 = Messages_gKt + 109;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit FlutterError(StockTradingOrderFragment stockTradingOrderFragment, OrderListState orderListState) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(stockTradingOrderFragment, orderListState);
        int i4 = Messages_gKt + 105;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingOrderFragment stockTradingOrderFragment, StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(stockTradingOrderFragment, stockTradingOrderPushItemUIModel);
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockTradingOrderFragment, stockTradingOrderPushItemUIModel);
        int i3 = Messages_gKt + 119;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingOrderFragment stockTradingOrderFragment, AcceptOrderPushState acceptOrderPushState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockTradingOrderFragment, acceptOrderPushState);
        int i4 = ToggleMessage + 83;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTradingOrderFragment stockTradingOrderFragment) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            unit = (Unit) IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{stockTradingOrderFragment}, 1967084341, -1967084333, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
            int i3 = 35 / 0;
        } else {
            unit = (Unit) IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{stockTradingOrderFragment}, 1967084341, -1967084333, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
        }
        int i4 = ToggleMessage + 99;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit FlutterError(StockTradingOrderFragment stockTradingOrderFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(stockTradingOrderFragment);
        if (i3 == 0) {
            int i4 = 55 / 0;
        }
        return unitWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingOrderFragment stockTradingOrderFragment, int i, StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 81;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        Unit unitFlutterError = FlutterError(stockTradingOrderFragment, i, stockTradingOrderPushItemUIModel);
        int i5 = ToggleMessage + 41;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return unitFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingOrderFragment stockTradingOrderFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 81;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{stockTradingOrderFragment}, 1179304805, -1179304798, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
        int i4 = ToggleMessage + 107;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTradingOrderFragment stockTradingOrderFragment, SseConnectionState sseConnectionState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{stockTradingOrderFragment, sseConnectionState}, -920518468, 920518477, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
        int i4 = ToggleMessage + 99;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }
}
