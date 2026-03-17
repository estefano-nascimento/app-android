package br.com.xpinc.stock.trading.termtrading.presentation.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.commons.deeplink.DeeplinkKt;
import br.com.xpinc.stock.trading.termtrading.R;
import br.com.xpinc.stock.trading.termtrading.databinding.StockTradingTermTradeFragmentBinding;
import br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel;
import br.com.xpinc.stock.trading.termtrading.presentation.view.adapter.StockTradingTermTradeListAdapter;
import br.com.xpinc.stock.trading.termtrading.presentation.view.adapter.StockTradingTermTradeListListener;
import br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel;
import br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.TermTradeListState;
import br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.TermTradeState;
import br.com.xpinc.stock.widget.feedback.FeedbackActivity;
import br.com.xpinc.stock.widget.feedback.model.FeedbackInfo;
import br.com.xpinc.stock.widget.feedback.p001enum.FeedbackCallback;
import br.com.xpinc.stock.widget.feedbackmessage.FeedbackMessage;
import br.com.xpinc.stock.widget.feedbackview.FeedbackLayoutView;
import br.com.xpinc.stock.widget.overview.Overview;
import br.com.xpinc.stock.widget.overview.model.OverviewInfoView;
import com.google.android.gms.internal.location.zzct;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import io.grpc.SynchronizationContext;
import java.io.Serializable;
import java.util.ArrayList;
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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 22\u00020\u00012\u00020\u0002:\u00012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u0019\u0010\u0016\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u00182\b\u0010\r\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u001d\u0010\u0016\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u001cH\u0002¢\u0006\u0004\b\u0016\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u0004J\r\u0010\u001f\u001a\u00020\u0007¢\u0006\u0004\b\u001f\u0010\u0004J\u001d\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020 2\u0006\u0010\f\u001a\u00020 ¢\u0006\u0004\b\u0013\u0010!J%\u0010\u0016\u001a\u00020\u00072\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020#0\"j\b\u0012\u0004\u0012\u00020#`$¢\u0006\u0004\b\u0016\u0010%R\u001b\u0010(\u001a\u00020&8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010'\u001a\u0004\b(\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b(\u0010+R\u001b\u0010\u0014\u001a\u00020-8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010.\u001a\u0004\b,\u0010/R\u0016\u0010\u0016\u001a\u0002008\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0014\u00101"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/view/StockTradingTermTradeFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/view/adapter/StockTradingTermTradeListListener;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeItemUIModel;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeItemUIModel;)V", "", "Landroid/content/Intent;", "onActivityResult", "(IILandroid/content/Intent;)V", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)V", "ToggleMessageCompanion", "ToggleMessage", "", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljava/util/ArrayList;", "Lbr/com/xpinc/stock/widget/feedback/model/FeedbackInfo;", "Lkotlin/collections/ColorUtilsCompanion;", "(Ljava/util/ArrayList;)V", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/StockTradingTermTradeViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "FlutterError", "()Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/StockTradingTermTradeViewModel;", "Lbr/com/xpinc/stock/widget/overview/Overview;", "Lbr/com/xpinc/stock/widget/overview/Overview;", "ColorUtils", "Lbr/com/xpinc/stock/trading/termtrading/presentation/view/adapter/StockTradingTermTradeListAdapter;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/stock/trading/termtrading/presentation/view/adapter/StockTradingTermTradeListAdapter;", "Lbr/com/xpinc/stock/trading/termtrading/databinding/StockTradingTermTradeFragmentBinding;", "Lbr/com/xpinc/stock/trading/termtrading/databinding/StockTradingTermTradeFragmentBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingTermTradeFragment extends BaseMvvmFragment implements StockTradingTermTradeListListener {
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.property1(new PropertyReference1Impl(StockTradingTermTradeFragment.class, "vm", "getVm()Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/StockTradingTermTradeViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.view.StockTradingTermTradeFragment$$ExternalSyntheticLambda0
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 125;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                StockTradingTermTradeFragment.IsEnabledMessage(this.ColorUtils);
                throw null;
            }
            StockTradingTermTradeListAdapter stockTradingTermTradeListAdapterIsEnabledMessage = StockTradingTermTradeFragment.IsEnabledMessage(this.ColorUtils);
            int i3 = IsEnabledMessage + 93;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return stockTradingTermTradeListAdapterIsEnabledMessage;
        }
    });

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Overview ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FragmentViewModelDelegate FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private StockTradingTermTradeFragmentBinding IsEnabledMessage;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i5;
        int i9 = i3 | i7 | i8;
        int i10 = ~(i5 | i7);
        int i11 = (~(i7 | i8)) | (~i3);
        int i12 = i3 + i2 + i + ((-1537480081) * i6) + ((-1176924877) * i4);
        int i13 = i12 * i12;
        int i14 = (((-324914750) * i3) - 1179058176) + ((-1443770816) * i2) + (1588055615 * i9) + (i10 * (-1588055615)) + ((-1588055615) * i11) + (1263140864 * i) + (1226178560 * i6) + ((-1044512768) * i4) + (1201733632 * i13);
        int i15 = (i3 * 1018573086) + 1206756779 + (i2 * 1018572224) + (i9 * (-431)) + (i10 * 431) + (i11 * 431) + (i * 1018572655) + (i6 * (-758184159)) + (i4 * (-595421667)) + (i13 * (-1647378432));
        switch (i14 + (i15 * i15 * 1518272512)) {
            case 1:
                return ColorUtils(objArr);
            case 2:
                return IsEnabledMessage(objArr);
            case 3:
                return IsEnabledMessageCompanion(objArr);
            case 4:
                return FlutterError(objArr);
            case 5:
                return ToggleMessage(objArr);
            case 6:
                return Messages_gKt(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    public StockTradingTermTradeFragment() {
        final StockTradingTermTradeFragment stockTradingTermTradeFragment = this;
        this.FlutterError = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(StockTradingTermTradeViewModel.class), stockTradingTermTradeFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.view.StockTradingTermTradeFragment$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            private DaggerViewModelFactory ColorUtils() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 45;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    return stockTradingTermTradeFragment.getFactory();
                }
                stockTradingTermTradeFragment.getFactory();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 111;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtils = ColorUtils();
                int i4 = ColorUtils + 1;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 10 / 0;
                }
                return daggerViewModelFactoryColorUtils;
            }
        });
    }

    static {
        int i = ToggleMessageCompanion + 117;
        ToggleMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private final StockTradingTermTradeViewModel FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 93;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        StockTradingTermTradeViewModel stockTradingTermTradeViewModel = (StockTradingTermTradeViewModel) this.FlutterError.FlutterError(this, ColorUtils[0]);
        int i4 = Messages_gKt + 45;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingTermTradeViewModel;
    }

    private final StockTradingTermTradeListAdapter ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        StockTradingTermTradeListAdapter stockTradingTermTradeListAdapter = (StockTradingTermTradeListAdapter) this.IsEnabledMessageCompanion.getValue();
        int i4 = WakelockPlusApi + 59;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingTermTradeListAdapter;
    }

    private static final StockTradingTermTradeListAdapter WakelockPlusApi(StockTradingTermTradeFragment stockTradingTermTradeFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingTermTradeFragment, "");
        StockTradingTermTradeListAdapter stockTradingTermTradeListAdapter = new StockTradingTermTradeListAdapter(stockTradingTermTradeFragment);
        int i2 = Messages_gKt + 19;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingTermTradeListAdapter;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/view/StockTradingTermTradeFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeUIModel;", "p0", "Lbr/com/xpinc/stock/trading/termtrading/presentation/view/StockTradingTermTradeFragment;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeUIModel;)Lbr/com/xpinc/stock/trading/termtrading/presentation/view/StockTradingTermTradeFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        public static StockTradingTermTradeFragment ColorUtilsCompanion(StockTradingTermTradeUIModel p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            StockTradingTermTradeFragment stockTradingTermTradeFragment = new StockTradingTermTradeFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("stock_trading_term_trade_ui_model", p0);
            stockTradingTermTradeFragment.setArguments(bundle);
            int i2 = ColorUtilsCompanion + 5;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return stockTradingTermTradeFragment;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            super.onCreate(p0);
            getLifecycle().addObserver(FlutterError());
        } else {
            super.onCreate(p0);
            getLifecycle().addObserver(FlutterError());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockTradingTermTradeFragment stockTradingTermTradeFragment = (StockTradingTermTradeFragment) objArr[0];
        LayoutInflater layoutInflater = (LayoutInflater) objArr[1];
        ViewGroup viewGroup = (ViewGroup) objArr[2];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        Messages_gKt = i2 % 128;
        StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(layoutInflater, "");
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBindingColorUtilsCompanion = StockTradingTermTradeFragmentBinding.ColorUtilsCompanion(layoutInflater, viewGroup);
            stockTradingTermTradeFragmentBindingColorUtilsCompanion.FlutterError.setAdapter(stockTradingTermTradeFragment.ColorUtils());
            stockTradingTermTradeFragment.IsEnabledMessage = stockTradingTermTradeFragmentBindingColorUtilsCompanion;
            stockTradingTermTradeFragmentBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(layoutInflater, "");
        StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBindingColorUtilsCompanion2 = StockTradingTermTradeFragmentBinding.ColorUtilsCompanion(layoutInflater, viewGroup);
        stockTradingTermTradeFragmentBindingColorUtilsCompanion2.FlutterError.setAdapter(stockTradingTermTradeFragment.ColorUtils());
        stockTradingTermTradeFragment.IsEnabledMessage = stockTradingTermTradeFragmentBindingColorUtilsCompanion2;
        if (stockTradingTermTradeFragmentBindingColorUtilsCompanion2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingTermTradeFragmentBindingColorUtilsCompanion2 = null;
        }
        stockTradingTermTradeFragmentBindingColorUtilsCompanion2.setLifecycleOwner(stockTradingTermTradeFragment);
        stockTradingTermTradeFragment.getLifecycle().addObserver(stockTradingTermTradeFragment.FlutterError());
        StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding2 = stockTradingTermTradeFragment.IsEnabledMessage;
        if (stockTradingTermTradeFragmentBinding2 == null) {
            int i3 = WakelockPlusApi + 113;
            Messages_gKt = i3 % 128;
            if (i3 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i4 = 54 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
        } else {
            stockTradingTermTradeFragmentBinding = stockTradingTermTradeFragmentBinding2;
        }
        View root = stockTradingTermTradeFragmentBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        int i5 = Messages_gKt + 29;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        int iColorUtils = zzct.ColorUtils();
        IsEnabledMessage(zzct.ColorUtils(), 114438119, -114438118, zzct.ColorUtils(), new Object[]{this}, iColorUtils, zzct.ColorUtils());
        ColorUtilsCompanion();
        int i4 = Messages_gKt + 37;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(final StockTradingTermTradeFragment stockTradingTermTradeFragment, TermTradeListState termTradeListState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 49;
        Messages_gKt = i2 % 128;
        StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingTermTradeFragment, "");
            Intrinsics.areEqual(termTradeListState, TermTradeListState.Loading.INSTANCE);
            stockTradingTermTradeFragmentBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingTermTradeFragment, "");
        if (Intrinsics.areEqual(termTradeListState, TermTradeListState.Loading.INSTANCE)) {
            int i3 = WakelockPlusApi + 13;
            Messages_gKt = i3 % 128;
            if (i3 % 2 == 0) {
                StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding2 = stockTradingTermTradeFragment.IsEnabledMessage;
                throw null;
            }
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding3 = stockTradingTermTradeFragment.IsEnabledMessage;
            if (stockTradingTermTradeFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingTermTradeFragmentBinding3 = null;
            }
            FeedbackLayoutView feedbackLayoutView = stockTradingTermTradeFragmentBinding3.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(feedbackLayoutView, "");
            ExtentionsKt.FlutterError(feedbackLayoutView);
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding4 = stockTradingTermTradeFragment.IsEnabledMessage;
            if (stockTradingTermTradeFragmentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingTermTradeFragmentBinding4 = null;
            }
            RecyclerView recyclerView = stockTradingTermTradeFragmentBinding4.FlutterError;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "");
            ExtentionsKt.FlutterError(recyclerView);
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding5 = stockTradingTermTradeFragment.IsEnabledMessage;
            if (stockTradingTermTradeFragmentBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingTermTradeFragmentBinding = stockTradingTermTradeFragmentBinding5;
            }
            View root = stockTradingTermTradeFragmentBinding.IsEnabledMessageCompanion.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{root}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        } else if (Intrinsics.areEqual(termTradeListState, TermTradeListState.Empty.INSTANCE)) {
            int i4 = Messages_gKt + 5;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding6 = stockTradingTermTradeFragment.IsEnabledMessage;
            if (stockTradingTermTradeFragmentBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingTermTradeFragmentBinding6 = null;
            }
            View root2 = stockTradingTermTradeFragmentBinding6.IsEnabledMessageCompanion.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "");
            ExtentionsKt.FlutterError(root2);
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding7 = stockTradingTermTradeFragment.IsEnabledMessage;
            if (stockTradingTermTradeFragmentBinding7 == null) {
                int i6 = WakelockPlusApi + 61;
                Messages_gKt = i6 % 128;
                if (i6 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingTermTradeFragmentBinding7 = null;
            }
            RecyclerView recyclerView2 = stockTradingTermTradeFragmentBinding7.FlutterError;
            Intrinsics.checkNotNullExpressionValue(recyclerView2, "");
            ExtentionsKt.FlutterError(recyclerView2);
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding8 = stockTradingTermTradeFragment.IsEnabledMessage;
            if (stockTradingTermTradeFragmentBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingTermTradeFragmentBinding8 = null;
            }
            FeedbackLayoutView feedbackLayoutView2 = stockTradingTermTradeFragmentBinding8.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(feedbackLayoutView2, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{feedbackLayoutView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding9 = stockTradingTermTradeFragment.IsEnabledMessage;
            if (stockTradingTermTradeFragmentBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingTermTradeFragmentBinding9 = null;
            }
            stockTradingTermTradeFragmentBinding9.IsEnabledMessage.setFeedbackMessageState(FeedbackLayoutView.State.FlutterError);
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding10 = stockTradingTermTradeFragment.IsEnabledMessage;
            if (stockTradingTermTradeFragmentBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingTermTradeFragmentBinding10 = null;
            }
            stockTradingTermTradeFragmentBinding10.IsEnabledMessage.setFeedbackMessageTitle(stockTradingTermTradeFragment.getString(R.string.IEngagementSignalsCallbackDefault));
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding11 = stockTradingTermTradeFragment.IsEnabledMessage;
            if (stockTradingTermTradeFragmentBinding11 == null) {
                int i7 = Messages_gKt + 53;
                WakelockPlusApi = i7 % 128;
                int i8 = i7 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingTermTradeFragmentBinding = stockTradingTermTradeFragmentBinding11;
            }
            stockTradingTermTradeFragmentBinding.IsEnabledMessage.setFeedbackMessageSubtitle(stockTradingTermTradeFragment.getString(R.string.ICustomTabsServiceStubProxy));
        } else if (Intrinsics.areEqual(termTradeListState, TermTradeListState.Error.INSTANCE)) {
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding12 = stockTradingTermTradeFragment.IsEnabledMessage;
            if (stockTradingTermTradeFragmentBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingTermTradeFragmentBinding12 = null;
            }
            View root3 = stockTradingTermTradeFragmentBinding12.IsEnabledMessageCompanion.getRoot();
            Intrinsics.checkNotNullExpressionValue(root3, "");
            ExtentionsKt.FlutterError(root3);
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding13 = stockTradingTermTradeFragment.IsEnabledMessage;
            if (stockTradingTermTradeFragmentBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingTermTradeFragmentBinding13 = null;
            }
            RecyclerView recyclerView3 = stockTradingTermTradeFragmentBinding13.FlutterError;
            Intrinsics.checkNotNullExpressionValue(recyclerView3, "");
            ExtentionsKt.FlutterError(recyclerView3);
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding14 = stockTradingTermTradeFragment.IsEnabledMessage;
            if (stockTradingTermTradeFragmentBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingTermTradeFragmentBinding14 = null;
            }
            FeedbackLayoutView feedbackLayoutView3 = stockTradingTermTradeFragmentBinding14.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(feedbackLayoutView3, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{feedbackLayoutView3}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding15 = stockTradingTermTradeFragment.IsEnabledMessage;
            if (stockTradingTermTradeFragmentBinding15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingTermTradeFragmentBinding15 = null;
            }
            stockTradingTermTradeFragmentBinding15.IsEnabledMessage.setFeedbackMessageState(FeedbackLayoutView.State.IsEnabledMessageCompanion);
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding16 = stockTradingTermTradeFragment.IsEnabledMessage;
            if (stockTradingTermTradeFragmentBinding16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingTermTradeFragmentBinding16 = null;
            }
            stockTradingTermTradeFragmentBinding16.IsEnabledMessage.setFeedbackMessageTitle(stockTradingTermTradeFragment.getString(R.string.IEngagementSignalsCallbackStub));
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding17 = stockTradingTermTradeFragment.IsEnabledMessage;
            if (stockTradingTermTradeFragmentBinding17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingTermTradeFragmentBinding17 = null;
            }
            stockTradingTermTradeFragmentBinding17.IsEnabledMessage.setFeedbackMessageSubtitle(stockTradingTermTradeFragment.getString(R.string.ICustomTabsServiceStub));
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding18 = stockTradingTermTradeFragment.IsEnabledMessage;
            if (stockTradingTermTradeFragmentBinding18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingTermTradeFragmentBinding = stockTradingTermTradeFragmentBinding18;
            }
            stockTradingTermTradeFragmentBinding.IsEnabledMessage.setFeedbackMessageIconAction(new Function0() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.view.StockTradingTermTradeFragment$$ExternalSyntheticLambda2
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i9 = 2 % 2;
                    int i10 = ColorUtilsCompanion + 59;
                    IsEnabledMessageCompanion = i10 % 128;
                    int i11 = i10 % 2;
                    Unit unit = (Unit) StockTradingTermTradeFragment.IsEnabledMessage(zzct.ColorUtils(), -1482497866, 1482497872, zzct.ColorUtils(), new Object[]{this.ColorUtils}, zzct.ColorUtils(), zzct.ColorUtils());
                    int i12 = IsEnabledMessageCompanion + 91;
                    ColorUtilsCompanion = i12 % 128;
                    int i13 = i12 % 2;
                    return unit;
                }
            });
        } else if (termTradeListState instanceof TermTradeListState.Success) {
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding19 = stockTradingTermTradeFragment.IsEnabledMessage;
            if (stockTradingTermTradeFragmentBinding19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingTermTradeFragmentBinding19 = null;
            }
            View root4 = stockTradingTermTradeFragmentBinding19.IsEnabledMessageCompanion.getRoot();
            Intrinsics.checkNotNullExpressionValue(root4, "");
            ExtentionsKt.FlutterError(root4);
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding20 = stockTradingTermTradeFragment.IsEnabledMessage;
            if (stockTradingTermTradeFragmentBinding20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingTermTradeFragmentBinding20 = null;
            }
            FeedbackLayoutView feedbackLayoutView4 = stockTradingTermTradeFragmentBinding20.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(feedbackLayoutView4, "");
            ExtentionsKt.FlutterError(feedbackLayoutView4);
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding21 = stockTradingTermTradeFragment.IsEnabledMessage;
            if (stockTradingTermTradeFragmentBinding21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingTermTradeFragmentBinding = stockTradingTermTradeFragmentBinding21;
            }
            RecyclerView recyclerView4 = stockTradingTermTradeFragmentBinding.FlutterError;
            Intrinsics.checkNotNullExpressionValue(recyclerView4, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{recyclerView4}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            stockTradingTermTradeFragment.ColorUtils().FlutterError(((TermTradeListState.Success) termTradeListState).ColorUtils());
        } else {
            if (!(termTradeListState instanceof TermTradeListState.ClosedMarket)) {
                throw new NoWhenBranchMatchedException();
            }
            int i9 = WakelockPlusApi + 17;
            Messages_gKt = i9 % 128;
            int i10 = i9 % 2;
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding22 = stockTradingTermTradeFragment.IsEnabledMessage;
            if (stockTradingTermTradeFragmentBinding22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingTermTradeFragmentBinding22 = null;
            }
            View root5 = stockTradingTermTradeFragmentBinding22.IsEnabledMessageCompanion.getRoot();
            Intrinsics.checkNotNullExpressionValue(root5, "");
            ExtentionsKt.FlutterError(root5);
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding23 = stockTradingTermTradeFragment.IsEnabledMessage;
            if (stockTradingTermTradeFragmentBinding23 == null) {
                int i11 = Messages_gKt + 7;
                WakelockPlusApi = i11 % 128;
                int i12 = i11 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingTermTradeFragmentBinding23 = null;
            }
            RecyclerView recyclerView5 = stockTradingTermTradeFragmentBinding23.FlutterError;
            Intrinsics.checkNotNullExpressionValue(recyclerView5, "");
            ExtentionsKt.FlutterError(recyclerView5);
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding24 = stockTradingTermTradeFragment.IsEnabledMessage;
            if (stockTradingTermTradeFragmentBinding24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingTermTradeFragmentBinding24 = null;
            }
            FeedbackLayoutView feedbackLayoutView5 = stockTradingTermTradeFragmentBinding24.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(feedbackLayoutView5, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{feedbackLayoutView5}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding25 = stockTradingTermTradeFragment.IsEnabledMessage;
            if (stockTradingTermTradeFragmentBinding25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i13 = Messages_gKt + 75;
                WakelockPlusApi = i13 % 128;
                if (i13 % 2 != 0) {
                    int i14 = 4 / 3;
                }
                stockTradingTermTradeFragmentBinding25 = null;
            }
            stockTradingTermTradeFragmentBinding25.IsEnabledMessage.setFeedbackMessageState(FeedbackLayoutView.State.ToggleMessage);
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding26 = stockTradingTermTradeFragment.IsEnabledMessage;
            if (stockTradingTermTradeFragmentBinding26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingTermTradeFragmentBinding26 = null;
            }
            TermTradeListState.ClosedMarket closedMarket = (TermTradeListState.ClosedMarket) termTradeListState;
            stockTradingTermTradeFragmentBinding26.IsEnabledMessage.setFeedbackMessageTitle(closedMarket.IsEnabledMessageCompanion());
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding27 = stockTradingTermTradeFragment.IsEnabledMessage;
            if (stockTradingTermTradeFragmentBinding27 == null) {
                int i15 = WakelockPlusApi + 111;
                Messages_gKt = i15 % 128;
                int i16 = i15 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingTermTradeFragmentBinding = stockTradingTermTradeFragmentBinding27;
            }
            stockTradingTermTradeFragmentBinding.IsEnabledMessage.setFeedbackMessageSubtitle(closedMarket.ColorUtilsCompanion());
            int i17 = Messages_gKt + 3;
            WakelockPlusApi = i17 % 128;
            int i18 = i17 % 2;
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        Unit unit;
        StockTradingTermTradeFragment stockTradingTermTradeFragment = (StockTradingTermTradeFragment) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTradingTermTradeFragment, "");
            stockTradingTermTradeFragment.FlutterError().WakelockPlusApi();
            unit = Unit.INSTANCE;
            int i3 = 39 / 0;
        } else {
            Intrinsics.checkNotNullParameter(stockTradingTermTradeFragment, "");
            stockTradingTermTradeFragment.FlutterError().WakelockPlusApi();
            unit = Unit.INSTANCE;
        }
        int i4 = Messages_gKt + 31;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        FlutterError().FlutterError().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.view.StockTradingTermTradeFragment$$ExternalSyntheticLambda6
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 69;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    StockTradingTermTradeFragment.IsEnabledMessageCompanion(this.ColorUtils, (TermTradeListState) obj);
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = StockTradingTermTradeFragment.IsEnabledMessageCompanion(this.ColorUtils, (TermTradeListState) obj);
                int i4 = FlutterError + 57;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }));
        FlutterError().ColorUtils().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.view.StockTradingTermTradeFragment$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 93;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StockTradingTermTradeFragment.ColorUtils(this.IsEnabledMessageCompanion, (TermTradeState) obj);
                int i5 = ColorUtils + 1;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        }));
        int i2 = Messages_gKt + 103;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApiCompanion(StockTradingTermTradeFragment stockTradingTermTradeFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingTermTradeFragment, "");
        stockTradingTermTradeFragment.FlutterError().ArtificialStackFrames();
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 79;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessageCompanion(final StockTradingTermTradeFragment stockTradingTermTradeFragment, TermTradeState termTradeState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingTermTradeFragment, "");
        if (Intrinsics.areEqual(termTradeState, TermTradeState.SendOrder.INSTANCE)) {
            int i4 = WakelockPlusApi + 1;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                stockTradingTermTradeFragment.FlutterError().ArtificialStackFrames();
                throw null;
            }
            stockTradingTermTradeFragment.FlutterError().ArtificialStackFrames();
        } else if (!(!(termTradeState instanceof TermTradeState.ShowOverview))) {
            int i5 = Messages_gKt + 87;
            WakelockPlusApi = i5 % 128;
            if (i5 % 2 != 0) {
                ((StockTradingTermTradeUIModel) StockTradingTermTradeViewModel.IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), -1916416435, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1916416440, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingTermTradeFragment.FlutterError()})).getItemSelected();
                throw null;
            }
            if (((StockTradingTermTradeUIModel) StockTradingTermTradeViewModel.IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), -1916416435, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1916416440, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingTermTradeFragment.FlutterError()})).getItemSelected() == null) {
                stockTradingTermTradeFragment.IsEnabledMessage();
                stockTradingTermTradeFragment.FlutterError().WakelockPlusApiCompanionExternalSyntheticLambda1();
            } else {
                stockTradingTermTradeFragment.IsEnabledMessage(new Function0() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.view.StockTradingTermTradeFragment$$ExternalSyntheticLambda3
                    private static int ColorUtilsCompanion = 1;
                    private static int IsEnabledMessageCompanion;

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i6 = 2 % 2;
                        int i7 = ColorUtilsCompanion + 75;
                        IsEnabledMessageCompanion = i7 % 128;
                        int i8 = i7 % 2;
                        Unit unitIsEnabledMessageCompanion = StockTradingTermTradeFragment.IsEnabledMessageCompanion(this.FlutterError);
                        int i9 = IsEnabledMessageCompanion + 119;
                        ColorUtilsCompanion = i9 % 128;
                        if (i9 % 2 != 0) {
                            return unitIsEnabledMessageCompanion;
                        }
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                });
            }
        } else if (Intrinsics.areEqual(termTradeState, TermTradeState.Loading.INSTANCE)) {
            int i6 = WakelockPlusApi + 37;
            Messages_gKt = i6 % 128;
            int i7 = i6 % 2;
            Overview overview = stockTradingTermTradeFragment.ColorUtils;
            if (overview != null) {
                overview.IsEnabledMessageCompanion();
            }
        } else if (Intrinsics.areEqual(termTradeState, TermTradeState.Error.INSTANCE)) {
            Overview overview2 = stockTradingTermTradeFragment.ColorUtils;
            if (overview2 != null) {
                int i8 = WakelockPlusApi + 61;
                Messages_gKt = i8 % 128;
                int i9 = i8 % 2;
                overview2.ColorUtils();
            }
            stockTradingTermTradeFragment.ToggleMessageCompanion();
        } else if (Intrinsics.areEqual(termTradeState, TermTradeState.ErrorTimeout.INSTANCE)) {
            Overview overview3 = stockTradingTermTradeFragment.ColorUtils;
            if (overview3 != null) {
                int i10 = WakelockPlusApi + 17;
                Messages_gKt = i10 % 128;
                if (i10 % 2 == 0) {
                    overview3.ColorUtils();
                    throw null;
                }
                overview3.ColorUtils();
            }
            IsEnabledMessage(zzct.ColorUtils(), -311772969, 311772971, zzct.ColorUtils(), new Object[]{stockTradingTermTradeFragment}, zzct.ColorUtils(), zzct.ColorUtils());
        } else if (!(!(termTradeState instanceof TermTradeState.ErrorClosedMarket))) {
            Overview overview4 = stockTradingTermTradeFragment.ColorUtils;
            if (overview4 != null) {
                overview4.ColorUtils();
            }
            TermTradeState.ErrorClosedMarket errorClosedMarket = (TermTradeState.ErrorClosedMarket) termTradeState;
            stockTradingTermTradeFragment.ColorUtilsCompanion(errorClosedMarket.ColorUtilsCompanion(), errorClosedMarket.IsEnabledMessage());
        } else if (termTradeState instanceof TermTradeState.Success) {
            TermTradeState.Success success = (TermTradeState.Success) termTradeState;
            StockTradingTermTradeViewModel.IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), 499659837, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -499659836, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingTermTradeFragment.FlutterError(), success.ColorUtilsCompanion()});
            Overview overview5 = stockTradingTermTradeFragment.ColorUtils;
            if (overview5 != null) {
                overview5.ColorUtils();
            }
            stockTradingTermTradeFragment.IsEnabledMessage(success.IsEnabledMessageCompanion());
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockTradingTermTradeFragment stockTradingTermTradeFragment = (StockTradingTermTradeFragment) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        WakelockPlusApi = i2 % 128;
        StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTradingTermTradeFragment, "");
            StockTradingTermTradeViewModel.IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), 1655767888, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1655767884, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingTermTradeFragment.FlutterError(), Double.valueOf(dDoubleValue)});
            ((StockTradingTermTradeUIModel) StockTradingTermTradeViewModel.IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), -1916416435, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1916416440, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingTermTradeFragment.FlutterError()})).setItemSelected(null);
            stockTradingTermTradeFragment.FlutterError().WakelockPlusApi();
            StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding2 = stockTradingTermTradeFragment.IsEnabledMessage;
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingTermTradeFragment, "");
        StockTradingTermTradeViewModel.IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), 1655767888, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1655767884, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingTermTradeFragment.FlutterError(), Double.valueOf(dDoubleValue)});
        ((StockTradingTermTradeUIModel) StockTradingTermTradeViewModel.IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), -1916416435, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1916416440, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingTermTradeFragment.FlutterError()})).setItemSelected(null);
        stockTradingTermTradeFragment.FlutterError().WakelockPlusApi();
        StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding3 = stockTradingTermTradeFragment.IsEnabledMessage;
        if (stockTradingTermTradeFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            int i3 = Messages_gKt + 31;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            stockTradingTermTradeFragmentBinding = stockTradingTermTradeFragmentBinding3;
        }
        stockTradingTermTradeFragmentBinding.WakelockPlusApi.setText(stockTradingTermTradeFragment.getString(R.string.IPostMessageService));
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockTradingTermTradeFragment stockTradingTermTradeFragment = (StockTradingTermTradeFragment) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        int i = 2 % 2;
        int i2 = Messages_gKt + 79;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingTermTradeFragment, "");
        ((StockTradingTermTradeUIModel) StockTradingTermTradeViewModel.IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), -1916416435, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1916416440, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingTermTradeFragment.FlutterError()})).setPrice(dDoubleValue);
        StockTradingTermTradeUIModel stockTradingTermTradeUIModel = (StockTradingTermTradeUIModel) StockTradingTermTradeViewModel.IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), -1916416435, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1916416440, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingTermTradeFragment.FlutterError()});
        StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding = null;
        stockTradingTermTradeUIModel.setItemSelected(null);
        stockTradingTermTradeFragment.FlutterError().WakelockPlusApi();
        StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding2 = stockTradingTermTradeFragment.IsEnabledMessage;
        if (stockTradingTermTradeFragmentBinding2 == null) {
            int i4 = WakelockPlusApi + 119;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingTermTradeFragmentBinding.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            int i5 = WakelockPlusApi + 5;
            Messages_gKt = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 3 / 5;
            }
            stockTradingTermTradeFragmentBinding = stockTradingTermTradeFragmentBinding2;
        }
        stockTradingTermTradeFragmentBinding.WakelockPlusApi.setText(stockTradingTermTradeFragment.getString(R.string.IPostMessageService));
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final StockTradingTermTradeFragment stockTradingTermTradeFragment = (StockTradingTermTradeFragment) objArr[0];
        int i = 2 % 2;
        StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding = stockTradingTermTradeFragment.IsEnabledMessage;
        if (stockTradingTermTradeFragmentBinding == null) {
            int i2 = WakelockPlusApi + 85;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingTermTradeFragmentBinding = null;
        }
        stockTradingTermTradeFragmentBinding.ColorUtilsCompanion.setStepValue(((Double) StockTradingTermTradeViewModel.IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), -1227596035, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1227596043, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingTermTradeFragment.FlutterError()})).doubleValue());
        StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding2 = stockTradingTermTradeFragment.IsEnabledMessage;
        if (stockTradingTermTradeFragmentBinding2 == null) {
            int i4 = Messages_gKt + 69;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingTermTradeFragmentBinding2 = null;
        }
        stockTradingTermTradeFragmentBinding2.ColorUtilsCompanion.setMinimumValue(((Double) StockTradingTermTradeViewModel.IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), -1227596035, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1227596043, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingTermTradeFragment.FlutterError()})).doubleValue());
        StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding3 = stockTradingTermTradeFragment.IsEnabledMessage;
        if (stockTradingTermTradeFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingTermTradeFragmentBinding3 = null;
        }
        stockTradingTermTradeFragmentBinding3.ColorUtilsCompanion.setOnUpdateValue(new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.view.StockTradingTermTradeFragment$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 123;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                Unit unitIsEnabledMessageCompanion = StockTradingTermTradeFragment.IsEnabledMessageCompanion(this.FlutterError, ((Double) obj).doubleValue());
                int i9 = IsEnabledMessageCompanion + 55;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding4 = stockTradingTermTradeFragment.IsEnabledMessage;
        if (stockTradingTermTradeFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingTermTradeFragmentBinding4 = null;
        }
        stockTradingTermTradeFragmentBinding4.ColorUtils.setCurrentValue(((StockTradingTermTradeUIModel) StockTradingTermTradeViewModel.IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), -1916416435, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1916416440, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingTermTradeFragment.FlutterError()})).getPrice());
        StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding5 = stockTradingTermTradeFragment.IsEnabledMessage;
        if (stockTradingTermTradeFragmentBinding5 == null) {
            int i6 = Messages_gKt + 115;
            WakelockPlusApi = i6 % 128;
            if (i6 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingTermTradeFragmentBinding5 = null;
        }
        stockTradingTermTradeFragmentBinding5.ColorUtils.setOnUpdateValue(new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.view.StockTradingTermTradeFragment$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessage + 109;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                StockTradingTermTradeFragment stockTradingTermTradeFragment2 = this.FlutterError;
                Double d = (Double) obj;
                if (i9 != 0) {
                    return StockTradingTermTradeFragment.ColorUtils(stockTradingTermTradeFragment2, d.doubleValue());
                }
                StockTradingTermTradeFragment.ColorUtils(stockTradingTermTradeFragment2, d.doubleValue());
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        StockTradingTermTradeFragmentBinding stockTradingTermTradeFragmentBinding6 = stockTradingTermTradeFragment.IsEnabledMessage;
        if (stockTradingTermTradeFragmentBinding6 == null) {
            int i7 = WakelockPlusApi + 7;
            Messages_gKt = i7 % 128;
            int i8 = i7 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i8 == 0) {
                int i9 = 33 / 0;
            }
            stockTradingTermTradeFragmentBinding6 = null;
        }
        stockTradingTermTradeFragmentBinding6.ColorUtils.setPrefix("R$ ");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0052  */
    @Override // br.com.xpinc.stock.trading.termtrading.presentation.view.adapter.StockTradingTermTradeListListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeItemUIModel r11) {
        /*
            r10 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel r1 = r10.FlutterError()
            r2 = 1
            java.lang.Object[] r9 = new java.lang.Object[r2]
            r2 = 0
            r9[r2] = r1
            int r3 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
            int r5 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
            int r8 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
            int r6 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
            r4 = -1916416435(0xffffffff8dc5ce4d, float:-1.21907275E-30)
            r7 = 1916416440(0x723a31b8, float:3.6879564E30)
            java.lang.Object r1 = br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel.IsEnabledMessage(r3, r4, r5, r6, r7, r8, r9)
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r1 = (br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel) r1
            r1.setItemSelected(r11)
            br.com.xpinc.stock.trading.termtrading.databinding.StockTradingTermTradeFragmentBinding r1 = r10.IsEnabledMessage
            java.lang.String r2 = ""
            if (r1 != 0) goto L3f
            int r1 = br.com.xpinc.stock.trading.termtrading.presentation.view.StockTradingTermTradeFragment.WakelockPlusApi
            int r1 = r1 + 89
            int r3 = r1 % 128
            br.com.xpinc.stock.trading.termtrading.presentation.view.StockTradingTermTradeFragment.Messages_gKt = r3
            int r1 = r1 % r0
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r1 = 0
        L3f:
            com.xpinc.soma.typography.SomaTextView r1 = r1.WakelockPlusApi
            if (r11 == 0) goto L52
            int r3 = br.com.xpinc.stock.trading.termtrading.presentation.view.StockTradingTermTradeFragment.WakelockPlusApi
            int r3 = r3 + 77
            int r4 = r3 % 128
            br.com.xpinc.stock.trading.termtrading.presentation.view.StockTradingTermTradeFragment.Messages_gKt = r4
            int r3 = r3 % r0
            java.lang.String r11 = r11.getVolumeCurrency()
            if (r11 != 0) goto L5b
        L52:
            int r11 = br.com.xpinc.stock.trading.termtrading.R.string.IPostMessageService
            java.lang.String r11 = r10.getString(r11)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r2)
        L5b:
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            r1.setText(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.termtrading.presentation.view.StockTradingTermTradeFragment.IsEnabledMessage(br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeItemUIModel):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int p0, int p1, Intent p2) {
        String string;
        int i = 2 % 2;
        super.onActivityResult(p0, p1, p2);
        Object obj = null;
        Serializable serializableExtra = p2 != null ? p2.getSerializableExtra("callback") : null;
        String string2 = "";
        if (p0 == 1) {
            if (p1 == 0) {
                int i2 = Messages_gKt + 81;
                WakelockPlusApi = i2 % 128;
                int i3 = i2 % 2;
                Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion((String) DeeplinkKt.ColorUtilsCompanion(new Object[]{"appxpinvestimentos://"}, -1758213318, SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), 1758213318, SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError())));
                intentColorUtils.addFlags(67108864);
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
                DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, contextRequireContext);
                string2 = getString(R.string.ToggleMessageCompanion);
            } else if (serializableExtra == FeedbackCallback.IsEnabledMessage) {
                String string3 = getString(R.string.WakelockPlusApiCompanioncodec2);
                Intent intentColorUtils2 = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(DeeplinkKt.IsEnabledMessageCompanion("appxpinvestimentos://")));
                intentColorUtils2.addFlags(67108864);
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "");
                DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils2, contextRequireContext2);
                string2 = string3;
            } else if (serializableExtra == FeedbackCallback.FlutterError) {
                int i4 = WakelockPlusApi + 41;
                Messages_gKt = i4 % 128;
                int i5 = i4 % 2;
                string2 = getString(R.string.ArtificialStackFrames);
                FlutterError().ColorUtils().setValue(TermTradeState.ScrollToTop.INSTANCE);
            }
            FlutterError().ColorUtils(string2);
            return;
        }
        int i6 = WakelockPlusApi;
        int i7 = i6 + 119;
        int i8 = i7 % 128;
        Messages_gKt = i8;
        int i9 = i7 % 2;
        if (p0 == 2) {
            if (p1 == 0) {
                string2 = getString(R.string.ToggleMessageCompanion);
                int i10 = Messages_gKt + 33;
                WakelockPlusApi = i10 % 128;
                int i11 = i10 % 2;
            } else if (serializableExtra == FeedbackCallback.IsEnabledMessage) {
                string2 = getString(R.string.Messages_gKt);
            }
            FlutterError().IsEnabledMessageCompanion(string2);
            return;
        }
        if (p0 != 3) {
            if (p0 == 4) {
                if (p1 == 0) {
                    int i12 = i6 + 17;
                    Messages_gKt = i12 % 128;
                    if (i12 % 2 == 0) {
                        getString(R.string.ToggleMessageCompanion);
                        throw null;
                    }
                    string2 = getString(R.string.ToggleMessageCompanion);
                } else if (serializableExtra == FeedbackCallback.IsEnabledMessage) {
                    string2 = getString(R.string.Messages_gKt);
                }
                FlutterError().IsEnabledMessage(string2);
                return;
            }
            return;
        }
        if (p1 == 0) {
            int i13 = i8 + 11;
            WakelockPlusApi = i13 % 128;
            if (i13 % 2 != 0) {
                getString(R.string.ToggleMessageCompanion);
                obj.hashCode();
                throw null;
            }
            string2 = getString(R.string.ToggleMessageCompanion);
        } else if (serializableExtra == FeedbackCallback.IsEnabledMessage) {
            int i14 = WakelockPlusApi + 53;
            Messages_gKt = i14 % 128;
            if (i14 % 2 == 0) {
                Intent intentColorUtils3 = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(DeeplinkKt.IsEnabledMessageCompanion("appxpinvestimentos://")));
                intentColorUtils3.addFlags(67108864);
                Context contextRequireContext3 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "");
                DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils3, contextRequireContext3);
                string = getString(R.string.WakelockPlusApiCodec);
                int i15 = 88 / 0;
            } else {
                Intent intentColorUtils4 = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(DeeplinkKt.IsEnabledMessageCompanion("appxpinvestimentos://")));
                intentColorUtils4.addFlags(67108864);
                Context contextRequireContext4 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "");
                DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils4, contextRequireContext4);
                string = getString(R.string.WakelockPlusApiCodec);
            }
            string2 = string;
        }
        FlutterError().ColorUtilsCompanion(string2);
    }

    private static final Unit Messages_gKt(StockTradingTermTradeFragment stockTradingTermTradeFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingTermTradeFragment, "");
        StockTradingTermTradeViewModel.IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), -1272695872, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1272695879, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingTermTradeFragment.FlutterError()});
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 15;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        FeedbackMessage.Builder builder = new FeedbackMessage.Builder(contextRequireContext);
        String string = getString(R.string.ICustomTabsService);
        Intrinsics.checkNotNullExpressionValue(string, "");
        FeedbackMessage.Builder builderFlutterError = builder.FlutterError(string);
        String string2 = getString(R.string.ICustomTabsCallbackStub);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        builderFlutterError.IsEnabledMessageCompanion(string2).ColorUtilsCompanion(new Function0() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.view.StockTradingTermTradeFragment$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 101;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = StockTradingTermTradeFragment.FlutterError(this.ColorUtilsCompanion);
                int i5 = IsEnabledMessage + 49;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitFlutterError;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }).IsEnabledMessageCompanion().show();
        int i2 = WakelockPlusApi + 65;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtilsCompanion(Function0 function0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 53;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ToggleMessageCompanion(StockTradingTermTradeFragment stockTradingTermTradeFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingTermTradeFragment, "");
        StockTradingTermTradeViewModel.IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), -1272695872, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1272695879, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingTermTradeFragment.FlutterError()});
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 1;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private final void IsEnabledMessage(final Function0<Unit> p0) {
        int i = 2 % 2;
        OverviewInfoView overviewInfoViewColorUtilsCompanion = FlutterError().ColorUtilsCompanion();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        Overview.Builder builder = new Overview.Builder(contextRequireContext);
        String string = getResources().getString(R.string.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(string, "");
        Overview.Builder builderFlutterError = builder.FlutterError(string);
        String string2 = getResources().getString(R.string._CREATION);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        Overview overviewColorUtilsCompanion = builderFlutterError.IsEnabledMessage(string2).IsEnabledMessage().ColorUtils(overviewInfoViewColorUtilsCompanion).FlutterError(FlutterError().IsEnabledMessageCompanion()).IsEnabledMessage(new Function0() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.view.StockTradingTermTradeFragment$$ExternalSyntheticLambda8
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 5;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function0 function0 = p0;
                if (i4 == 0) {
                    return StockTradingTermTradeFragment.IsEnabledMessageCompanion(function0);
                }
                StockTradingTermTradeFragment.IsEnabledMessageCompanion(function0);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }).IsEnabledMessageCompanion(new Function0() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.view.StockTradingTermTradeFragment$$ExternalSyntheticLambda9
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 31;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StockTradingTermTradeFragment.ColorUtils(this.ColorUtils);
                if (i4 != 0) {
                    int i5 = 67 / 0;
                }
                return unitColorUtils;
            }
        }).ColorUtilsCompanion();
        FlutterError().WakelockPlusApiCompanionExternalSyntheticLambda0();
        overviewColorUtilsCompanion.show();
        FlutterError().ColorUtils(overviewInfoViewColorUtilsCompanion);
        this.ColorUtils = overviewColorUtilsCompanion;
        int i2 = WakelockPlusApi + 83;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 11;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FlutterError().WakelockPlusApiCompanion();
        FeedbackActivity.Companion companion = FeedbackActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        startActivityForResult(FeedbackActivity.Companion.ColorUtilsCompanion(contextRequireContext, getString(R.string.Messages_gKt), null, getString(R.string.WakelockPlusApi), getString(R.string.ToggleMessage), Integer.valueOf(R.drawable.IsEnabledMessageCompanion), null, 164), 2);
        int i4 = WakelockPlusApi + 25;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockTradingTermTradeFragment stockTradingTermTradeFragment = (StockTradingTermTradeFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 93;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        StockTradingTermTradeViewModel.IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), -1136972923, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1136972923, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingTermTradeFragment.FlutterError()});
        FeedbackActivity.Companion companion = FeedbackActivity.INSTANCE;
        Context contextRequireContext = stockTradingTermTradeFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        stockTradingTermTradeFragment.startActivityForResult(FeedbackActivity.Companion.ColorUtilsCompanion(contextRequireContext, stockTradingTermTradeFragment.getString(R.string.WakelockPlusApiCodec), null, stockTradingTermTradeFragment.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda0), stockTradingTermTradeFragment.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda1), Integer.valueOf(R.drawable.IsEnabledMessageCompanion), null, 164), 3);
        int i4 = Messages_gKt + 31;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private void ColorUtilsCompanion(String p0, String p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        FlutterError().Messages_gKt();
        FeedbackActivity.Companion companion = FeedbackActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        startActivityForResult(FeedbackActivity.Companion.ColorUtilsCompanion(contextRequireContext, getString(R.string.Messages_gKt), null, p0, p1, Integer.valueOf(R.drawable.IsEnabledMessage), null, 164), 4);
        int i4 = Messages_gKt + 11;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private void IsEnabledMessage(ArrayList<FeedbackInfo> p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FlutterError().WakelockPlusApiCompanioncodec2();
        FeedbackActivity.Companion companion = FeedbackActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        startActivityForResult(FeedbackActivity.Companion.ColorUtilsCompanion(contextRequireContext, getString(R.string.WakelockPlusApiCompanioncodec2), getString(R.string.ArtificialStackFrames), getResources().getString(R.string.FlutterError), null, Integer.valueOf(R.drawable.FlutterError), p0, 48), 1);
        int i4 = WakelockPlusApi + 125;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        StockTradingTermTradeFragment stockTradingTermTradeFragment = (StockTradingTermTradeFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = zzct.ColorUtils();
        Unit unit = (Unit) IsEnabledMessage(zzct.ColorUtils(), -1472581296, 1472581301, zzct.ColorUtils(), new Object[]{stockTradingTermTradeFragment}, iColorUtils, zzct.ColorUtils());
        int i4 = WakelockPlusApi + 15;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void ToggleMessage() {
        int iColorUtils = zzct.ColorUtils();
        IsEnabledMessage(zzct.ColorUtils(), -311772969, 311772971, zzct.ColorUtils(), new Object[]{this}, iColorUtils, zzct.ColorUtils());
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        return (View) IsEnabledMessage(zzct.ColorUtils(), -719293416, 719293419, zzct.ColorUtils(), new Object[]{this, p0, p1, p2}, zzct.ColorUtils(), zzct.ColorUtils());
    }

    private static final Unit ToggleMessage(StockTradingTermTradeFragment stockTradingTermTradeFragment) {
        return (Unit) IsEnabledMessage(zzct.ColorUtils(), -1472581296, 1472581301, zzct.ColorUtils(), new Object[]{stockTradingTermTradeFragment}, zzct.ColorUtils(), zzct.ColorUtils());
    }

    private static final Unit FlutterError(StockTradingTermTradeFragment stockTradingTermTradeFragment, double d) {
        return (Unit) IsEnabledMessage(zzct.ColorUtils(), -56033253, 56033253, zzct.ColorUtils(), new Object[]{stockTradingTermTradeFragment, Double.valueOf(d)}, zzct.ColorUtils(), zzct.ColorUtils());
    }

    private static final Unit IsEnabledMessage(StockTradingTermTradeFragment stockTradingTermTradeFragment, double d) {
        return (Unit) IsEnabledMessage(zzct.ColorUtils(), -1860729795, 1860729799, zzct.ColorUtils(), new Object[]{stockTradingTermTradeFragment, Double.valueOf(d)}, zzct.ColorUtils(), zzct.ColorUtils());
    }

    private final void IsEnabledMessageCompanion() {
        int iColorUtils = zzct.ColorUtils();
        IsEnabledMessage(zzct.ColorUtils(), 114438119, -114438118, zzct.ColorUtils(), new Object[]{this}, iColorUtils, zzct.ColorUtils());
    }

    public static /* synthetic */ StockTradingTermTradeListAdapter IsEnabledMessage(StockTradingTermTradeFragment stockTradingTermTradeFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            WakelockPlusApi(stockTradingTermTradeFragment);
            throw null;
        }
        StockTradingTermTradeListAdapter stockTradingTermTradeListAdapterWakelockPlusApi = WakelockPlusApi(stockTradingTermTradeFragment);
        int i3 = Messages_gKt + 19;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return stockTradingTermTradeListAdapterWakelockPlusApi;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTradingTermTradeFragment stockTradingTermTradeFragment) {
        return (Unit) IsEnabledMessage(zzct.ColorUtils(), -1482497866, 1482497872, zzct.ColorUtils(), new Object[]{stockTradingTermTradeFragment}, zzct.ColorUtils(), zzct.ColorUtils());
    }

    public static /* synthetic */ Unit FlutterError(StockTradingTermTradeFragment stockTradingTermTradeFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 41;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return Messages_gKt(stockTradingTermTradeFragment);
        }
        Messages_gKt(stockTradingTermTradeFragment);
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTradingTermTradeFragment stockTradingTermTradeFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 41;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(stockTradingTermTradeFragment);
        int i4 = WakelockPlusApi + 117;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApiCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTradingTermTradeFragment stockTradingTermTradeFragment, double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 91;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessage(zzct.ColorUtils(), -1860729795, 1860729799, zzct.ColorUtils(), new Object[]{stockTradingTermTradeFragment, Double.valueOf(d)}, zzct.ColorUtils(), zzct.ColorUtils());
        int i4 = Messages_gKt + 107;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingTermTradeFragment stockTradingTermTradeFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(stockTradingTermTradeFragment);
        int i4 = Messages_gKt + 51;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return unitToggleMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingTermTradeFragment stockTradingTermTradeFragment, double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Double dValueOf = Double.valueOf(d);
        Object[] objArr = new Object[2];
        if (i3 != 0) {
            objArr[0] = stockTradingTermTradeFragment;
            objArr[1] = dValueOf;
            int iColorUtils = zzct.ColorUtils();
            return (Unit) IsEnabledMessage(zzct.ColorUtils(), -56033253, 56033253, zzct.ColorUtils(), objArr, iColorUtils, zzct.ColorUtils());
        }
        objArr[0] = stockTradingTermTradeFragment;
        objArr[1] = dValueOf;
        int iColorUtils2 = zzct.ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(Function0 function0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 79;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(function0);
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(function0);
        int i3 = Messages_gKt + 5;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTradingTermTradeFragment stockTradingTermTradeFragment, TermTradeListState termTradeListState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils(stockTradingTermTradeFragment, termTradeListState);
            throw null;
        }
        Unit unitColorUtils = ColorUtils(stockTradingTermTradeFragment, termTradeListState);
        int i3 = WakelockPlusApi + 57;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return unitColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingTermTradeFragment stockTradingTermTradeFragment, TermTradeState termTradeState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockTradingTermTradeFragment, termTradeState);
        if (i3 != 0) {
            int i4 = 0 / 0;
        }
        int i5 = WakelockPlusApi + 95;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return unitIsEnabledMessageCompanion;
    }
}
