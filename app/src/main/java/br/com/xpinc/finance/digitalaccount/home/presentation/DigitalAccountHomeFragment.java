package br.com.xpinc.finance.digitalaccount.home.presentation;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwner;
import androidx.view.MutableLiveData;
import androidx.view.ViewModelProvider;
import br.com.xpinc.finance.digitalaccount.databinding.FragmentDigitalAccountHomeBinding;
import br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeAction;
import br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState;
import br.com.xpinc.finance.digitalaccount.home.presentation.model.ShowClipboardBannerVO;
import br.com.xpinc.finance.digitalaccount.home.presentation.pattern.clipboard.ClipboardData;
import br.com.xpinc.finance.digitalaccount.home.presentation.recycler.DigitalAccountHomeSectionsAdapter;
import br.com.xpinc.finance.digitalaccount.home.presentation.recycler.decoration.VerticalMarginItemDecoration;
import br.com.xpinc.finance.digitalaccount.home.presentation.recycler.decoration.VerticalMarginStrategy;
import br.com.xpinc.finance.extensions.FinanceViewExtKt;
import br.com.xpinc.finance.extensions.Slide;
import br.com.xpinc.finance.navigations.model.payment.PaymentFlowType;
import br.com.xpinc.finance.navigations.model.payment.ToPaymentNavDirection;
import br.com.xpinc.financecomponenents.DebounceClickListener;
import br.com.xpinc.financecomponenents.balanceWidget.FinanceXpBalanceCardView;
import br.com.xpinc.financecomponenents.cell.FinanceBalanceWidgetView;
import br.com.xpinc.financecomponenents.handler.IPixIntentHandler;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.mvp.R;
import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import br.com.xpinc.mobile.soma.bannerview.SomaXpBannerButtonView;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderItemDialogInfoUIModel;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.alerts.SomaAlert;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.shortcuts.sm.SomaShortcutSMVO;
import com.xpinc.soma.toggles.EyeToggleListener;
import com.xpinc.soma.toggles.SomaEyeToggle;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.LinkText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 f2\u00020\u0001:\u0001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u0017\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020!H\u0002¢\u0006\u0004\b\u001a\u0010\"J\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020#H\u0002¢\u0006\u0004\b\u001f\u0010$J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020%H\u0002¢\u0006\u0004\b\u001a\u0010&J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020'H\u0002¢\u0006\u0004\b\u0017\u0010(J\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020)H\u0002¢\u0006\u0004\b\u001f\u0010*J\u0017\u0010,\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020.H\u0002¢\u0006\u0004\b\u001f\u0010/J\u0017\u00101\u001a\u00020\r2\u0006\u0010\u0005\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0005\u001a\u000203H\u0002¢\u0006\u0004\b\u001a\u00104J\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u000205H\u0002¢\u0006\u0004\b\u001f\u00106J\u000f\u00107\u001a\u00020\rH\u0002¢\u0006\u0004\b7\u0010\u0003J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0005\u001a\u000208H\u0002¢\u0006\u0004\b\u001a\u00109J\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020:H\u0002¢\u0006\u0004\b\u001f\u0010;J\u000f\u0010<\u001a\u00020\rH\u0002¢\u0006\u0004\b<\u0010\u0003J\u0017\u00101\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020=H\u0002¢\u0006\u0004\b1\u0010>J\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020?H\u0002¢\u0006\u0004\b\u001f\u0010@J\u0017\u00101\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0019H\u0002¢\u0006\u0004\b1\u0010\u001bR\"\u0010B\u001a\u00020A8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020H8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010P\u001a\u00020O8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001b\u00101\u001a\u00020V8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bW\u0010YR\u0018\u0010\u0017\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010[R\u0014\u0010\u001a\u001a\u00020Z8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\\R\u001b\u0010\u001f\u001a\u00020]8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b,\u0010^\u001a\u0004\b\u0017\u0010_R\u001b\u0010,\u001a\u00020`8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010^\u001a\u0004\b\u001f\u0010aR\u001b\u0010\u0014\u001a\u00020b8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010^\u001a\u0004\b\u001a\u0010cR\u001b\u00107\u001a\u00020d8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010^\u001a\u0004\b,\u0010e"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "WakelockPlusApiCodec", "onDestroyView", "WakelockPlusApi", "WakelockPlusApiCompanion", "ToggleMessage", "Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMVO$Normal;", "IsEnabledMessage", "(Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMVO$Normal;)V", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)V", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowSections;", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowSections;)V", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ViewState;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ViewState;)V", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ViewState$ShowError;", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ViewState$ShowError;)V", "", "(Z)V", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ClipboardBanner;", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ClipboardBanner;)V", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowBalance;", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowBalance;)V", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy;", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy;)V", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowToast;", "ColorUtils", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowToast;)V", "Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "(Ljava/lang/String;Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;)V", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ToggleEye;", "FlutterError", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ToggleEye;)V", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowBalance$DigitalAccount;", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowBalance$DigitalAccount;)V", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowBalance$FutureEntries;", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowBalance$FutureEntries;)V", "Messages_gKt", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowBalance$InvestmentAccount;", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowBalance$InvestmentAccount;)V", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$Disclaimer;", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$Disclaimer;)V", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/model/ShowClipboardBannerVO;", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/model/ShowClipboardBannerVO;)V", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy$NavigatorWithMultipleDirections;", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy$NavigatorWithMultipleDirections;)V", "Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;", "pixHandler", "Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;", "getPixHandler", "()Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;", "setPixHandler", "(Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;)V", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "navigator", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "getNavigator", "()Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "setNavigator", "(Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;)V", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "flutterCrossingManager", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "getFlutterCrossingManager", "()Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "setFlutterCrossingManager", "(Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;)V", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeViewModel;", "ToggleMessageCompanion", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "()Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeViewModel;", "Lbr/com/xpinc/finance/digitalaccount/databinding/FragmentDigitalAccountHomeBinding;", "Lbr/com/xpinc/finance/digitalaccount/databinding/FragmentDigitalAccountHomeBinding;", "()Lbr/com/xpinc/finance/digitalaccount/databinding/FragmentDigitalAccountHomeBinding;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/recycler/DigitalAccountHomeSectionsAdapter;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/finance/digitalaccount/home/presentation/recycler/DigitalAccountHomeSectionsAdapter;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/recycler/decoration/VerticalMarginStrategy;", "()Lbr/com/xpinc/finance/digitalaccount/home/presentation/recycler/decoration/VerticalMarginStrategy;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeFragment$eyeToggleListener$2$1;", "()Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeFragment$eyeToggleListener$2$1;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeFragment$pullToRefreshViewListener$2$1;", "()Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeFragment$pullToRefreshViewListener$2$1;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountHomeFragment extends BaseMvvmFragment {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private FragmentDigitalAccountHomeBinding IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate FlutterError;

    @Inject
    public FlutterCrossingManager flutterCrossingManager;

    @Inject
    public Navigator navigator;

    @Inject
    public IPixIntentHandler pixHandler;
    static final /* synthetic */ KProperty<Object>[] FlutterError = {Reflection.property1(new PropertyReference1Impl(DigitalAccountHomeFragment.class, "vm", "getVm()Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment$$ExternalSyntheticLambda3
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 11;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            DigitalAccountHomeFragment digitalAccountHomeFragment = this.ColorUtils;
            if (i3 != 0) {
                return DigitalAccountHomeFragment.ToggleMessage(digitalAccountHomeFragment);
            }
            DigitalAccountHomeFragment.ToggleMessage(digitalAccountHomeFragment);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    });

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment$$ExternalSyntheticLambda4
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            VerticalMarginStrategy verticalMarginStrategyMessages_gKt;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 19;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                verticalMarginStrategyMessages_gKt = DigitalAccountHomeFragment.Messages_gKt(this.FlutterError);
                int i3 = 33 / 0;
            } else {
                verticalMarginStrategyMessages_gKt = DigitalAccountHomeFragment.Messages_gKt(this.FlutterError);
            }
            int i4 = IsEnabledMessage + 59;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return verticalMarginStrategyMessages_gKt;
        }
    });

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment$$ExternalSyntheticLambda5
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 93;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            DigitalAccountHomeFragment$eyeToggleListener$2$1 digitalAccountHomeFragment$eyeToggleListener$2$1ColorUtils = DigitalAccountHomeFragment.ColorUtils(this.ColorUtilsCompanion);
            int i4 = ColorUtils + 43;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return digitalAccountHomeFragment$eyeToggleListener$2$1ColorUtils;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy Messages_gKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment$$ExternalSyntheticLambda6
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 99;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            DigitalAccountHomeFragment$pullToRefreshViewListener$2$1 digitalAccountHomeFragment$pullToRefreshViewListener$2$1ToggleMessageCompanion = DigitalAccountHomeFragment.ToggleMessageCompanion(this.IsEnabledMessage);
            int i4 = ColorUtilsCompanion + 111;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return digitalAccountHomeFragment$pullToRefreshViewListener$2$1ToggleMessageCompanion;
        }
    });

    public static /* synthetic */ Object IsEnabledMessage(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i6 | i3;
        int i8 = ~i5;
        int i9 = ~i3;
        int i10 = ~(i8 | i9);
        int i11 = (~(i3 | i8)) | (~(i9 | i6));
        int i12 = i6 + i5 + i4 + (1389894630 * i) + ((-1243605516) * i2);
        int i13 = i12 * i12;
        int i14 = ((-345998475) * i6) + 1335230464 + (862422157 * i5) + ((-1543273332) * i7) + (i10 * 1543273332) + (1543273332 * i11) + ((-1889271808) * i4) + (1607991296 * i) + ((-548405248) * i2) + ((-1553596416) * i13);
        int i15 = ((i6 * (-88671125)) - 261777699) + (i5 * (-88671149)) + (i7 * (-12)) + (i10 * 12) + (i11 * 12) + (i4 * (-88671137)) + (i * (-349388198)) + (i2 * (-147040884)) + (i13 * 182059008);
        switch (i14 + (i15 * i15 * (-132513792))) {
            case 1:
                DigitalAccountHomeFragment digitalAccountHomeFragment = (DigitalAccountHomeFragment) objArr[0];
                int i16 = 2 % 2;
                RecyclerView recyclerView = digitalAccountHomeFragment.FlutterError().WakelockPlusApi;
                recyclerView.setAdapter(digitalAccountHomeFragment.IsEnabledMessage());
                recyclerView.addItemDecoration(new VerticalMarginItemDecoration(digitalAccountHomeFragment.ColorUtilsCompanion()));
                int i17 = ToggleMessage + 73;
                Messages_gKt = i17 % 128;
                int i18 = i17 % 2;
                return null;
            case 2:
                return ColorUtilsCompanion(objArr);
            case 3:
                return IsEnabledMessage(objArr);
            case 4:
                return ColorUtils(objArr);
            case 5:
                return IsEnabledMessageCompanion(objArr);
            case 6:
                return Messages_gKt(objArr);
            case 7:
                return WakelockPlusApiCompanion(objArr);
            case 8:
                return WakelockPlusApi(objArr);
            case 9:
                return ToggleMessageCompanion(objArr);
            case 10:
                return ToggleMessage(objArr);
            case 11:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 12:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            case 13:
                return WakelockPlusApiCodec(objArr);
            case 14:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            case 15:
                return ArtificialStackFrames(objArr);
            default:
                return FlutterError(objArr);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DigitalAccountHomeFragment() {
        final DigitalAccountHomeFragment digitalAccountHomeFragment = this;
        this.FlutterError = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(DigitalAccountHomeViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 29;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryFlutterError = FlutterError();
                int i4 = ColorUtilsCompanion + 65;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return factoryFlutterError;
            }

            private ViewModelProvider.Factory FlutterError() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 11;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = digitalAccountHomeFragment.requireBaseActivity().getVmFactory();
                int i4 = FlutterError + 97;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }
        });
    }

    public static final /* synthetic */ DigitalAccountHomeViewModel ArtificialStackFrames(DigitalAccountHomeFragment digitalAccountHomeFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountHomeViewModel digitalAccountHomeViewModelToggleMessageCompanion = digitalAccountHomeFragment.ToggleMessageCompanion();
        if (i3 == 0) {
            int i4 = 12 / 0;
        }
        return digitalAccountHomeViewModelToggleMessageCompanion;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        DigitalAccountHomeFragment digitalAccountHomeFragment = (DigitalAccountHomeFragment) objArr[0];
        DigitalAccountHomeState.ShowSections showSections = (DigitalAccountHomeState.ShowSections) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 17;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountHomeFragment.IsEnabledMessage(showSections);
        if (i3 != 0) {
            throw null;
        }
        int i4 = ToggleMessage + 71;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 89 / 0;
        }
        return null;
    }

    public static final /* synthetic */ void ColorUtils(DigitalAccountHomeFragment digitalAccountHomeFragment, DigitalAccountHomeState.ViewState viewState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(new Object[]{digitalAccountHomeFragment, viewState}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), -1164081603, 1164081606);
        int i4 = Messages_gKt + 121;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void ColorUtilsCompanion(DigitalAccountHomeFragment digitalAccountHomeFragment, DigitalAccountHomeState.Disclaimer disclaimer) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 73;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(new Object[]{digitalAccountHomeFragment, disclaimer}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), 110987277, -110987267);
        } else {
            IsEnabledMessage(new Object[]{digitalAccountHomeFragment, disclaimer}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), 110987277, -110987267);
            int i3 = 2 / 0;
        }
    }

    public static final /* synthetic */ void ColorUtilsCompanion(DigitalAccountHomeFragment digitalAccountHomeFragment, SomaShortcutSMVO.Normal normal) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountHomeFragment.IsEnabledMessage(normal);
        if (i3 == 0) {
            int i4 = 72 / 0;
        }
        int i5 = ToggleMessage + 19;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        DigitalAccountHomeFragment digitalAccountHomeFragment = (DigitalAccountHomeFragment) objArr[0];
        DigitalAccountHomeState.NavigateBy navigateBy = (DigitalAccountHomeState.NavigateBy) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountHomeFragment.ColorUtilsCompanion(navigateBy);
        if (i3 == 0) {
            return null;
        }
        throw null;
    }

    public static final /* synthetic */ void FlutterError(DigitalAccountHomeFragment digitalAccountHomeFragment, String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 37;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountHomeFragment.FlutterError(str);
        int i4 = ToggleMessage + 29;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(DigitalAccountHomeFragment digitalAccountHomeFragment, DigitalAccountHomeState.ShowBalance showBalance) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(new Object[]{digitalAccountHomeFragment, showBalance}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), 776385878, -776385876);
        } else {
            IsEnabledMessage(new Object[]{digitalAccountHomeFragment, showBalance}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), 776385878, -776385876);
            int i3 = 18 / 0;
        }
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        DigitalAccountHomeFragment digitalAccountHomeFragment = (DigitalAccountHomeFragment) objArr[0];
        DigitalAccountHomeState.ClipboardBanner clipboardBanner = (DigitalAccountHomeState.ClipboardBanner) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 71;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(new Object[]{digitalAccountHomeFragment, clipboardBanner}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), 357968303, -357968297);
        int i4 = Messages_gKt + 39;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        DigitalAccountHomeFragment digitalAccountHomeFragment = (DigitalAccountHomeFragment) objArr[0];
        DigitalAccountHomeState.ShowToast showToast = (DigitalAccountHomeState.ShowToast) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountHomeFragment.ColorUtils(showToast);
        if (i3 != 0) {
            throw null;
        }
        int i4 = ToggleMessage + 15;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        DigitalAccountHomeFragment digitalAccountHomeFragment = (DigitalAccountHomeFragment) objArr[0];
        DigitalAccountHomeState.ToggleEye toggleEye = (DigitalAccountHomeState.ToggleEye) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountHomeFragment.FlutterError(toggleEye);
        int i4 = ToggleMessage + 95;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 99 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        DigitalAccountHomeFragment digitalAccountHomeFragment = (DigitalAccountHomeFragment) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountHomeFragment.IsEnabledMessageCompanion(str);
        if (i3 != 0) {
            throw null;
        }
        int i4 = ToggleMessage + 39;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 99 / 0;
        }
        return null;
    }

    public final IPixIntentHandler getPixHandler() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 31;
        Messages_gKt = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        IPixIntentHandler iPixIntentHandler = this.pixHandler;
        if (iPixIntentHandler != null) {
            int i4 = i2 + 31;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                return iPixIntentHandler;
            }
            obj.hashCode();
            throw null;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i5 = Messages_gKt + 105;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 53 / 0;
        }
        return null;
    }

    public final Navigator getNavigator() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 119;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 53;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 91 / 0;
        }
        return navigator;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r2 = r2 + 17;
        br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment.ToggleMessage = r2 % 128;
        r2 = r2 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager getFlutterCrossingManager() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment.ToggleMessage
            int r1 = r1 + 109
            int r2 = r1 % 128
            br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L17
            br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager r1 = r4.flutterCrossingManager
            r3 = 91
            int r3 = r3 / 0
            if (r1 == 0) goto L23
            goto L1b
        L17:
            br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager r1 = r4.flutterCrossingManager
            if (r1 == 0) goto L23
        L1b:
            int r2 = r2 + 17
            int r3 = r2 % 128
            br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment.ToggleMessage = r3
            int r2 = r2 % r0
            return r1
        L23:
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment.getFlutterCrossingManager():br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager");
    }

    static {
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    private final DigitalAccountHomeViewModel ToggleMessageCompanion() {
        ActivityVMFragmentDelegate activityVMFragmentDelegate;
        DigitalAccountHomeFragment digitalAccountHomeFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = Messages_gKt + 65;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            activityVMFragmentDelegate = this.FlutterError;
            digitalAccountHomeFragment = this;
            kProperty = FlutterError[0];
        } else {
            activityVMFragmentDelegate = this.FlutterError;
            digitalAccountHomeFragment = this;
            kProperty = FlutterError[0];
        }
        DigitalAccountHomeViewModel digitalAccountHomeViewModel = (DigitalAccountHomeViewModel) activityVMFragmentDelegate.IsEnabledMessage(digitalAccountHomeFragment, kProperty);
        int i3 = ToggleMessage + 17;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return digitalAccountHomeViewModel;
    }

    private final FragmentDigitalAccountHomeBinding FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            FragmentDigitalAccountHomeBinding fragmentDigitalAccountHomeBinding = this.IsEnabledMessage;
            Intrinsics.checkNotNull(fragmentDigitalAccountHomeBinding);
            return fragmentDigitalAccountHomeBinding;
        }
        Intrinsics.checkNotNull(this.IsEnabledMessage);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final DigitalAccountHomeSectionsAdapter IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 111;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountHomeSectionsAdapter digitalAccountHomeSectionsAdapter = (DigitalAccountHomeSectionsAdapter) this.ColorUtilsCompanion.getValue();
        int i4 = Messages_gKt + 95;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountHomeSectionsAdapter;
    }

    private static final DigitalAccountHomeSectionsAdapter _BOUNDARY(DigitalAccountHomeFragment digitalAccountHomeFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeFragment, "");
        DigitalAccountHomeSectionsAdapter digitalAccountHomeSectionsAdapter = new DigitalAccountHomeSectionsAdapter(digitalAccountHomeFragment.ToggleMessageCompanion(), digitalAccountHomeFragment.ToggleMessageCompanion().IEngagementSignalsCallbackStubProxy());
        int i2 = ToggleMessage + 45;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return digitalAccountHomeSectionsAdapter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final VerticalMarginStrategy ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        VerticalMarginStrategy verticalMarginStrategy = (VerticalMarginStrategy) this.ColorUtils.getValue();
        int i3 = Messages_gKt + 119;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return verticalMarginStrategy;
        }
        throw null;
    }

    private static final VerticalMarginStrategy ICustomTabsServiceStub(DigitalAccountHomeFragment digitalAccountHomeFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeFragment, "");
        Resources resources = digitalAccountHomeFragment.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "");
        VerticalMarginStrategy verticalMarginStrategy = new VerticalMarginStrategy(resources);
        int i2 = ToggleMessage + 31;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return verticalMarginStrategy;
    }

    private final DigitalAccountHomeFragment$eyeToggleListener$2$1 IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return (DigitalAccountHomeFragment$eyeToggleListener$2$1) this.WakelockPlusApiCompanion.getValue();
        }
        throw null;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment$eyeToggleListener$2$1] */
    private static final DigitalAccountHomeFragment$eyeToggleListener$2$1 WakelockPlusApiCompanionExternalSyntheticLambda0(final DigitalAccountHomeFragment digitalAccountHomeFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeFragment, "");
        ?? r1 = new EyeToggleListener() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment$eyeToggleListener$2$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // com.xpinc.soma.toggles.EyeToggleListener
            public final void IsEnabledMessageCompanion(boolean p0) {
                int i2 = 2 % 2;
                DigitalAccountHomeFragment.ArtificialStackFrames(this.FlutterError).ColorUtilsCompanion(new DigitalAccountHomeAction.OnEyeToggleClicked(p0));
                int i3 = ColorUtils + 109;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
            }
        };
        int i2 = Messages_gKt + 51;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 27 / 0;
        }
        return r1;
    }

    private final DigitalAccountHomeFragment$pullToRefreshViewListener$2$1 ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountHomeFragment$pullToRefreshViewListener$2$1 digitalAccountHomeFragment$pullToRefreshViewListener$2$1 = (DigitalAccountHomeFragment$pullToRefreshViewListener$2$1) this.Messages_gKt.getValue();
        int i4 = Messages_gKt + 9;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return digitalAccountHomeFragment$pullToRefreshViewListener$2$1;
        }
        throw null;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment$pullToRefreshViewListener$2$1] */
    private static final DigitalAccountHomeFragment$pullToRefreshViewListener$2$1 ICustomTabsCallbackDefault(final DigitalAccountHomeFragment digitalAccountHomeFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeFragment, "");
        ?? r1 = new SomaXpPullToRefreshView.OnRefreshListener() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment$pullToRefreshViewListener$2$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView.OnRefreshListener
            public final void IsEnabledMessageCompanion() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 87;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountHomeFragment.ArtificialStackFrames(this.ColorUtilsCompanion).ColorUtilsCompanion(DigitalAccountHomeAction.OnPullToRefresh.INSTANCE);
                int i5 = ColorUtils + 41;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        int i2 = ToggleMessage + 41;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return r1;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
        }
        this.IsEnabledMessage = (FragmentDigitalAccountHomeBinding) DataBindingUtil.inflate(p0, br.com.xpinc.finance.digitalaccount.R.layout.ColorUtilsCompanion, p1, false);
        View root = FlutterError().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        int i3 = ToggleMessage + 47;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        FlutterError().setLifecycleOwner(getViewLifecycleOwner());
        FlutterError().ColorUtils(ToggleMessageCompanion());
        WakelockPlusApiCodec();
        ToggleMessage();
        WakelockPlusApiCompanion();
        IsEnabledMessage(new Object[]{this}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), -1531511273, 1531511274);
        int i4 = Messages_gKt + 29;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 93;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            super.onResume();
            ToggleMessageCompanion().INotificationSideChannel_Parcel();
            int i3 = Messages_gKt + 101;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        super.onResume();
        ToggleMessageCompanion().INotificationSideChannel_Parcel();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 27;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SomaToolbar somaToolbar = FlutterError()._CREATION;
        somaToolbar.setTitle(getString(br.com.xpinc.finance.digitalaccount.R.string.ITrustedWebActivityCallback));
        Drawable drawable = ContextCompat.getDrawable(requireContext(), br.com.xpinc.finance.digitalaccount.R.drawable.ArtificialStackFrames);
        int color = ContextCompat.getColor(requireContext(), br.com.xpinc.finance.digitalaccount.R.color.ColorUtilsCompanion);
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        }
        somaToolbar.setRightActionIcon(drawable, getString(br.com.xpinc.finance.digitalaccount.R.string.MediaBrowserCompatCustomActionCallback), new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment$$ExternalSyntheticLambda7
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = 2 % 2;
                int i5 = FlutterError + 67;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                Unit unitColorUtilsCompanion = DigitalAccountHomeFragment.ColorUtilsCompanion(this.IsEnabledMessage);
                int i7 = FlutterError + 125;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                return unitColorUtilsCompanion;
            }
        });
        int i4 = ToggleMessage + 101;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ICustomTabsCallbackStub(DigitalAccountHomeFragment digitalAccountHomeFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(digitalAccountHomeFragment, "");
            digitalAccountHomeFragment.ToggleMessageCompanion().ColorUtilsCompanion(DigitalAccountHomeAction.OnSettingsClicked.INSTANCE);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(digitalAccountHomeFragment, "");
        digitalAccountHomeFragment.ToggleMessageCompanion().ColorUtilsCompanion(DigitalAccountHomeAction.OnSettingsClicked.INSTANCE);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessage + 77;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage = null;
        super.onDestroyView();
        int i4 = ToggleMessage + 15;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ICustomTabsCallback_Parcel(DigitalAccountHomeFragment digitalAccountHomeFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 29;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(digitalAccountHomeFragment, "");
            digitalAccountHomeFragment.ToggleMessageCompanion().ColorUtilsCompanion(DigitalAccountHomeAction.OnInvestmentAccountWidgetClicked.INSTANCE);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(digitalAccountHomeFragment, "");
        digitalAccountHomeFragment.ToggleMessageCompanion().ColorUtilsCompanion(DigitalAccountHomeAction.OnInvestmentAccountWidgetClicked.INSTANCE);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessage + 33;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static final Unit ICustomTabsCallbackStubProxy(DigitalAccountHomeFragment digitalAccountHomeFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeFragment, "");
        digitalAccountHomeFragment.ToggleMessageCompanion().ColorUtilsCompanion(DigitalAccountHomeAction.OnDigitalAccountBalanceWidgetClicked.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 25;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 63 / 0;
        }
        return unit;
    }

    private static final Unit CoroutineDebuggingKt(DigitalAccountHomeFragment digitalAccountHomeFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountHomeFragment, "");
            digitalAccountHomeFragment.ToggleMessageCompanion().ColorUtilsCompanion(DigitalAccountHomeAction.OnDisclaimer.CloseClicked.INSTANCE);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(digitalAccountHomeFragment, "");
        digitalAccountHomeFragment.ToggleMessageCompanion().ColorUtilsCompanion(DigitalAccountHomeAction.OnDisclaimer.CloseClicked.INSTANCE);
        Unit unit2 = Unit.INSTANCE;
        int i3 = Messages_gKt + 33;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 8 / 0;
        }
        return unit2;
    }

    private static final Unit _CREATION(DigitalAccountHomeFragment digitalAccountHomeFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 101;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeFragment, "");
        digitalAccountHomeFragment.ToggleMessageCompanion().INotificationSideChannelDefault();
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 107;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ICustomTabsServiceDefault(DigitalAccountHomeFragment digitalAccountHomeFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(digitalAccountHomeFragment, "");
            digitalAccountHomeFragment.ToggleMessageCompanion().ITrustedWebActivityServiceStub();
            digitalAccountHomeFragment.FlutterError("/finance/overdraft_activation");
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(digitalAccountHomeFragment, "");
        digitalAccountHomeFragment.ToggleMessageCompanion().ITrustedWebActivityServiceStub();
        digitalAccountHomeFragment.FlutterError("/finance/overdraft_activation");
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ICustomTabsService(DigitalAccountHomeFragment digitalAccountHomeFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(digitalAccountHomeFragment, "");
            digitalAccountHomeFragment.ToggleMessageCompanion().read();
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(digitalAccountHomeFragment, "");
        digitalAccountHomeFragment.ToggleMessageCompanion().read();
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessage + 77;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        FragmentDigitalAccountHomeBinding fragmentDigitalAccountHomeBindingFlutterError = FlutterError();
        fragmentDigitalAccountHomeBindingFlutterError.ColorUtils.setOnEyeToggleChangeListener(IsEnabledMessageCompanion());
        SomaXpPullToRefreshView.FlutterError(-1308673843, 1308673843, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{fragmentDigitalAccountHomeBindingFlutterError.Messages_gKt, ColorUtils()}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
        DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
        FinanceBalanceWidgetView financeBalanceWidgetView = fragmentDigitalAccountHomeBindingFlutterError.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(financeBalanceWidgetView, "");
        DebounceClickListener.Companion.IsEnabledMessage(financeBalanceWidgetView, new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 23;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitWakelockPlusApiCodec = DigitalAccountHomeFragment.WakelockPlusApiCodec(this.ColorUtils);
                int i5 = IsEnabledMessage + 1;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 8 / 0;
                }
                return unitWakelockPlusApiCodec;
            }
        });
        DebounceClickListener.Companion companion2 = DebounceClickListener.INSTANCE;
        FinanceXpBalanceCardView financeXpBalanceCardView = fragmentDigitalAccountHomeBindingFlutterError.ArtificialStackFrames;
        Intrinsics.checkNotNullExpressionValue(financeXpBalanceCardView, "");
        DebounceClickListener.Companion.IsEnabledMessage(financeXpBalanceCardView, new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment$$ExternalSyntheticLambda11
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 21;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) DigitalAccountHomeFragment.IsEnabledMessage(new Object[]{this.FlutterError}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), 1264023921, -1264023916);
                int i5 = IsEnabledMessageCompanion + 97;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        fragmentDigitalAccountHomeBindingFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1.setActionListener(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment$$ExternalSyntheticLambda12
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 71;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitWakelockPlusApiCompanion = DigitalAccountHomeFragment.WakelockPlusApiCompanion(this.IsEnabledMessageCompanion);
                int i5 = ColorUtils + 65;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitWakelockPlusApiCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        DebounceClickListener.Companion companion3 = DebounceClickListener.INSTANCE;
        SomaButton somaButton = fragmentDigitalAccountHomeBindingFlutterError.ToggleMessage;
        Intrinsics.checkNotNullExpressionValue(somaButton, "");
        DebounceClickListener.Companion.IsEnabledMessage(somaButton, new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment$$ExternalSyntheticLambda13
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 89;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    DigitalAccountHomeFragment.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = DigitalAccountHomeFragment.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
                int i4 = FlutterError + 1;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 16 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        });
        DebounceClickListener.Companion companion4 = DebounceClickListener.INSTANCE;
        LinkText linkText = fragmentDigitalAccountHomeBindingFlutterError.WakelockPlusApiCodec;
        Intrinsics.checkNotNullExpressionValue(linkText, "");
        DebounceClickListener.Companion.IsEnabledMessage(linkText, new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment$$ExternalSyntheticLambda14
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                int i2 = 2 % 2;
                int i3 = FlutterError + 43;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    unit = (Unit) DigitalAccountHomeFragment.IsEnabledMessage(new Object[]{this.IsEnabledMessageCompanion}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), -815094539, 815094554);
                    int i4 = 49 / 0;
                } else {
                    unit = (Unit) DigitalAccountHomeFragment.IsEnabledMessage(new Object[]{this.IsEnabledMessageCompanion}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), -815094539, 815094554);
                }
                int i5 = ColorUtils + 63;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 27 / 0;
                }
                return unit;
            }
        });
        DebounceClickListener.Companion companion5 = DebounceClickListener.INSTANCE;
        ConstraintLayout constraintLayout = fragmentDigitalAccountHomeBindingFlutterError.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        DebounceClickListener.Companion.IsEnabledMessage(constraintLayout, new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment$$ExternalSyntheticLambda15
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 99;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountHomeFragment digitalAccountHomeFragment = this.ColorUtils;
                if (i4 != 0) {
                    return DigitalAccountHomeFragment.WakelockPlusApiCompanioncodec2(digitalAccountHomeFragment);
                }
                DigitalAccountHomeFragment.WakelockPlusApiCompanioncodec2(digitalAccountHomeFragment);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = ToggleMessage + 107;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        DigitalAccountHomeFragment digitalAccountHomeFragment = (DigitalAccountHomeFragment) objArr[0];
        Unit unit = (Unit) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeFragment, "");
        Intrinsics.checkNotNullParameter(unit, "");
        digitalAccountHomeFragment.WakelockPlusApiCompanionExternalSyntheticLambda1();
        Unit unit2 = Unit.INSTANCE;
        int i4 = ToggleMessage + 45;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unit2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(DigitalAccountHomeFragment digitalAccountHomeFragment, Unit unit) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 3;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(digitalAccountHomeFragment, "");
            Intrinsics.checkNotNullParameter(unit, "");
            Object[] objArr = {digitalAccountHomeFragment.IsEnabledMessage()};
            DigitalAccountHomeSectionsAdapter.IsEnabledMessageCompanion(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 287313557, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), objArr, -287313557, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
            Unit unit2 = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(digitalAccountHomeFragment, "");
        Intrinsics.checkNotNullParameter(unit, "");
        Object[] objArr2 = {digitalAccountHomeFragment.IsEnabledMessage()};
        DigitalAccountHomeSectionsAdapter.IsEnabledMessageCompanion(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 287313557, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), objArr2, -287313557, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
        Unit unit3 = Unit.INSTANCE;
        int i3 = Messages_gKt + 89;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return unit3;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        DigitalAccountHomeViewModel digitalAccountHomeViewModelToggleMessageCompanion = ToggleMessageCompanion();
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) DigitalAccountHomeViewModel.FlutterError(883357674, -883357642, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{digitalAccountHomeViewModelToggleMessageCompanion});
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "");
        singleLiveEvent.observe(viewLifecycleOwner, new DigitalAccountHomeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 15;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = DigitalAccountHomeFragment.IsEnabledMessageCompanion(this.ColorUtils, (Unit) obj);
                int i5 = IsEnabledMessageCompanion + 85;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }));
        ((MutableLiveData) DigitalAccountHomeViewModel.FlutterError(-1623159799, 1623159812, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{digitalAccountHomeViewModelToggleMessageCompanion})).observe(getViewLifecycleOwner(), new DigitalAccountHomeFragment$sam$androidx_lifecycle_Observer$0(new DigitalAccountHomeFragment$initStateListener$1$2(this)));
        digitalAccountHomeViewModelToggleMessageCompanion.ICustomTabsService_Parcel().observe(getViewLifecycleOwner(), new DigitalAccountHomeFragment$sam$androidx_lifecycle_Observer$0(new DigitalAccountHomeFragment$initStateListener$1$3(this)));
        digitalAccountHomeViewModelToggleMessageCompanion.IEngagementSignalsCallbackStub().observe(getViewLifecycleOwner(), new DigitalAccountHomeFragment$sam$androidx_lifecycle_Observer$0(new DigitalAccountHomeFragment$initStateListener$1$4(this)));
        digitalAccountHomeViewModelToggleMessageCompanion.ICustomTabsServiceStub().observe(getViewLifecycleOwner(), new DigitalAccountHomeFragment$sam$androidx_lifecycle_Observer$0(new DigitalAccountHomeFragment$initStateListener$1$5(this)));
        digitalAccountHomeViewModelToggleMessageCompanion.IPostMessageService().observe(getViewLifecycleOwner(), new DigitalAccountHomeFragment$sam$androidx_lifecycle_Observer$0(new DigitalAccountHomeFragment$initStateListener$1$6(this)));
        SingleLiveEvent<DigitalAccountHomeState.NavigateBy> singleLiveEventIPostMessageServiceStub = digitalAccountHomeViewModelToggleMessageCompanion.IPostMessageServiceStub();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "");
        singleLiveEventIPostMessageServiceStub.observe(viewLifecycleOwner2, new DigitalAccountHomeFragment$sam$androidx_lifecycle_Observer$0(new DigitalAccountHomeFragment$initStateListener$1$7(this)));
        digitalAccountHomeViewModelToggleMessageCompanion.ITrustedWebActivityCallback().observe(getViewLifecycleOwner(), new DigitalAccountHomeFragment$sam$androidx_lifecycle_Observer$0(new DigitalAccountHomeFragment$initStateListener$1$8(this)));
        digitalAccountHomeViewModelToggleMessageCompanion.INotificationSideChannel().observe(getViewLifecycleOwner(), new DigitalAccountHomeFragment$sam$androidx_lifecycle_Observer$0(new DigitalAccountHomeFragment$initStateListener$1$9(this)));
        SingleLiveEvent<DigitalAccountHomeState.ClipboardBanner> singleLiveEventIEngagementSignalsCallbackDefault = digitalAccountHomeViewModelToggleMessageCompanion.IEngagementSignalsCallbackDefault();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "");
        singleLiveEventIEngagementSignalsCallbackDefault.observe(viewLifecycleOwner3, new DigitalAccountHomeFragment$sam$androidx_lifecycle_Observer$0(new DigitalAccountHomeFragment$initStateListener$1$10(this)));
        SingleLiveEvent<DigitalAccountHomeState.ShowToast> singleLiveEventITrustedWebActivityCallback_Parcel = digitalAccountHomeViewModelToggleMessageCompanion.ITrustedWebActivityCallback_Parcel();
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "");
        singleLiveEventITrustedWebActivityCallback_Parcel.observe(viewLifecycleOwner4, new DigitalAccountHomeFragment$sam$androidx_lifecycle_Observer$0(new DigitalAccountHomeFragment$initStateListener$1$11(this)));
        SingleLiveEvent<Unit> singleLiveEventIEngagementSignalsCallback_Parcel = digitalAccountHomeViewModelToggleMessageCompanion.IEngagementSignalsCallback_Parcel();
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner5, "");
        singleLiveEventIEngagementSignalsCallback_Parcel.observe(viewLifecycleOwner5, new DigitalAccountHomeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 27;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    unitIsEnabledMessage = DigitalAccountHomeFragment.IsEnabledMessage(this.IsEnabledMessage, (Unit) obj);
                    int i4 = 57 / 0;
                } else {
                    unitIsEnabledMessage = DigitalAccountHomeFragment.IsEnabledMessage(this.IsEnabledMessage, (Unit) obj);
                }
                int i5 = IsEnabledMessageCompanion + 15;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessage;
                }
                throw null;
            }
        }));
        SingleLiveEvent<String> singleLiveEventIPostMessageServiceDefault = digitalAccountHomeViewModelToggleMessageCompanion.IPostMessageServiceDefault();
        LifecycleOwner viewLifecycleOwner6 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner6, "");
        singleLiveEventIPostMessageServiceDefault.observe(viewLifecycleOwner6, new DigitalAccountHomeFragment$sam$androidx_lifecycle_Observer$0(new DigitalAccountHomeFragment$initStateListener$1$13(this)));
        SingleLiveEvent<String> singleLiveEventIPostMessageServiceStubProxy = digitalAccountHomeViewModelToggleMessageCompanion.IPostMessageServiceStubProxy();
        LifecycleOwner viewLifecycleOwner7 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner7, "");
        singleLiveEventIPostMessageServiceStubProxy.observe(viewLifecycleOwner7, new DigitalAccountHomeFragment$sam$androidx_lifecycle_Observer$0(new DigitalAccountHomeFragment$initStateListener$1$14(this)));
        SingleLiveEvent<SomaShortcutSMVO.Normal> singleLiveEventITrustedWebActivityCallbackDefault = digitalAccountHomeViewModelToggleMessageCompanion.ITrustedWebActivityCallbackDefault();
        LifecycleOwner viewLifecycleOwner8 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner8, "");
        singleLiveEventITrustedWebActivityCallbackDefault.observe(viewLifecycleOwner8, new DigitalAccountHomeFragment$sam$androidx_lifecycle_Observer$0(new DigitalAccountHomeFragment$initStateListener$1$15(this)));
        int i2 = ToggleMessage + 19;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private final void IsEnabledMessage(SomaShortcutSMVO.Normal p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FlutterError().WakelockPlusApiCompanioncodec2.setShortcutSMVO(p0);
        int i4 = Messages_gKt + 81;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 17;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        LinkText linkText = FlutterError().WakelockPlusApiCodec;
        linkText.setText(p0);
        linkText.setIconDrawable(ContextCompat.getDrawable(requireContext(), br.com.xpinc.finance.digitalaccount.R.drawable.WakelockPlusApiCompanionExternalSyntheticLambda0));
        linkText.setIconColor(ContextCompat.getColor(requireContext(), br.com.xpinc.finance.digitalaccount.R.color.FlutterError));
        int i4 = Messages_gKt + 1;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessage(DigitalAccountHomeState.ShowSections p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage().IsEnabledMessage(p0.ColorUtilsCompanion());
            int i3 = 75 / 0;
        } else {
            IsEnabledMessage().IsEnabledMessage(p0.ColorUtilsCompanion());
        }
        int i4 = ToggleMessage + 29;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        DigitalAccountHomeFragment digitalAccountHomeFragment = (DigitalAccountHomeFragment) objArr[0];
        DigitalAccountHomeState.ViewState viewState = (DigitalAccountHomeState.ViewState) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 27;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        if (viewState instanceof DigitalAccountHomeState.ViewState.ShowError) {
            int i5 = i2 + 81;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            digitalAccountHomeFragment.IsEnabledMessageCompanion((DigitalAccountHomeState.ViewState.ShowError) viewState);
            return null;
        }
        if (!(viewState instanceof DigitalAccountHomeState.ViewState.ShowLoading)) {
            throw new NoWhenBranchMatchedException();
        }
        IsEnabledMessage(new Object[]{digitalAccountHomeFragment, Boolean.valueOf(((DigitalAccountHomeState.ViewState.ShowLoading) viewState).ColorUtils())}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), 208081480, -208081466);
        return null;
    }

    private final void IsEnabledMessageCompanion(final DigitalAccountHomeState.ViewState.ShowError p0) {
        int i = 2 % 2;
        FragmentDigitalAccountHomeBinding fragmentDigitalAccountHomeBindingFlutterError = FlutterError();
        fragmentDigitalAccountHomeBindingFlutterError.CoroutineDebuggingKt.setDisplayedChild(2);
        fragmentDigitalAccountHomeBindingFlutterError.FlutterError.setRetryClickListener(new SomaXpErrorView.RetryClickListener() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment$setupErrorView$1$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // br.com.xpinc.mobile.soma.error.SomaXpErrorView.RetryClickListener
            public final void IsEnabledMessageCompanion() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 73;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    DigitalAccountHomeFragment.ArtificialStackFrames(this.ColorUtils).ColorUtilsCompanion(p0.FlutterError());
                    return;
                }
                DigitalAccountHomeFragment.ArtificialStackFrames(this.ColorUtils).ColorUtilsCompanion(p0.FlutterError());
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = ToggleMessage + 63;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        int i = 0;
        DigitalAccountHomeFragment digitalAccountHomeFragment = (DigitalAccountHomeFragment) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 7;
        Messages_gKt = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            ViewFlipper viewFlipper = digitalAccountHomeFragment.FlutterError().CoroutineDebuggingKt;
            obj.hashCode();
            throw null;
        }
        FragmentDigitalAccountHomeBinding fragmentDigitalAccountHomeBindingFlutterError = digitalAccountHomeFragment.FlutterError();
        ViewFlipper viewFlipper2 = fragmentDigitalAccountHomeBindingFlutterError.CoroutineDebuggingKt;
        if (!zBooleanValue) {
            if (!(!fragmentDigitalAccountHomeBindingFlutterError.Messages_gKt.FlutterError())) {
                fragmentDigitalAccountHomeBindingFlutterError.Messages_gKt.IsEnabledMessage();
                int i4 = ToggleMessage + 29;
                Messages_gKt = i4 % 128;
                int i5 = i4 % 2;
            }
            i = 1;
        }
        viewFlipper2.setDisplayedChild(i);
        return null;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        DigitalAccountHomeFragment digitalAccountHomeFragment = (DigitalAccountHomeFragment) objArr[0];
        DigitalAccountHomeState.ClipboardBanner clipboardBanner = (DigitalAccountHomeState.ClipboardBanner) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 99;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            if (clipboardBanner instanceof DigitalAccountHomeState.ClipboardBanner.Show) {
                digitalAccountHomeFragment.ToggleMessageCompanion().ITrustedWebActivityService_Parcel();
                IsEnabledMessage(new Object[]{digitalAccountHomeFragment, ((DigitalAccountHomeState.ClipboardBanner.Show) clipboardBanner).ColorUtils()}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), -85218019, 85218032);
                return null;
            }
            if (!(clipboardBanner instanceof DigitalAccountHomeState.ClipboardBanner.Hide)) {
                throw new NoWhenBranchMatchedException();
            }
            SomaXpBannerButtonView somaXpBannerButtonView = digitalAccountHomeFragment.FlutterError().WakelockPlusApiCompanionExternalSyntheticLambda0;
            Intrinsics.checkNotNullExpressionValue(somaXpBannerButtonView, "");
            FinanceViewExtKt.IsEnabledMessage(somaXpBannerButtonView, Slide.Up.INSTANCE);
            int i3 = Messages_gKt + 51;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            return null;
        }
        boolean z = clipboardBanner instanceof DigitalAccountHomeState.ClipboardBanner.Show;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        DigitalAccountHomeFragment digitalAccountHomeFragment = (DigitalAccountHomeFragment) objArr[0];
        DigitalAccountHomeState.ShowBalance showBalance = (DigitalAccountHomeState.ShowBalance) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 105;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        if (showBalance instanceof DigitalAccountHomeState.ShowBalance.DigitalAccount) {
            digitalAccountHomeFragment.IsEnabledMessageCompanion((DigitalAccountHomeState.ShowBalance.DigitalAccount) showBalance);
            return null;
        }
        if (!(true ^ (showBalance instanceof DigitalAccountHomeState.ShowBalance.FutureEntries))) {
            int i5 = i2 + 43;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            digitalAccountHomeFragment.ColorUtilsCompanion((DigitalAccountHomeState.ShowBalance.FutureEntries) showBalance);
            return null;
        }
        if (showBalance instanceof DigitalAccountHomeState.ShowBalance.InvestmentAccount) {
            digitalAccountHomeFragment.IsEnabledMessageCompanion((DigitalAccountHomeState.ShowBalance.InvestmentAccount) showBalance);
            return null;
        }
        if (showBalance instanceof DigitalAccountHomeState.ShowBalance.Error) {
            int i7 = i2 + 49;
            ToggleMessage = i7 % 128;
            int i8 = i7 % 2;
            digitalAccountHomeFragment.Messages_gKt();
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
    
        if ((r11 instanceof br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState.NavigateBy.Intent.ToNeedHelp) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
    
        if ((r11 instanceof br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState.NavigateBy.Intent.ToNeedHelp) != true) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
    
        if ((r11 instanceof br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState.NavigateBy.Intent.ToComingSoon) == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006d, code lost:
    
        r2 = r2 + 3;
        br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment.Messages_gKt = r2 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0075, code lost:
    
        if ((r2 % 2) == 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0077, code lost:
    
        r2 = br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity.INSTANCE;
        r2 = requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, "");
        startActivity(br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity.Companion.ColorUtils(r2, ((br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState.NavigateBy.Intent.ToComingSoon) r11).ColorUtils(), null, 2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008e, code lost:
    
        r0 = br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity.INSTANCE;
        r0 = requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "");
        startActivity(br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity.Companion.ColorUtils(r0, ((br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState.NavigateBy.Intent.ToComingSoon) r11).ColorUtils(), null, 4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a5, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a8, code lost:
    
        if ((r11 instanceof br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState.NavigateBy.Flutter) == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00aa, code lost:
    
        r4 = getFlutterCrossingManager();
        r5 = requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, "");
        br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager.DefaultImpls.crossToFlutter$default(r4, r5, ((br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState.NavigateBy.Flutter) r11).ColorUtilsCompanion(), false, 4, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c1, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c7, code lost:
    
        throw new kotlin.NoWhenBranchMatchedException();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion(br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState.NavigateBy r11) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment.ColorUtilsCompanion(br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState$NavigateBy):void");
    }

    private final void ColorUtils(DigitalAccountHomeState.ShowToast p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(p0.IsEnabledMessageCompanion(), p0.FlutterError());
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(String p0, SomaAlert.Mode.Type p1) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 75;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SomaAlert.Companion companion = SomaAlert.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
        SomaAlert.Companion.IsEnabledMessage(fragmentActivityRequireActivity, null, p0, p1, SomaAlert.Gravity.Type.ColorUtils, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, false, 66).show();
        int i4 = Messages_gKt + 39;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void FlutterError(DigitalAccountHomeState.ToggleEye p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FragmentDigitalAccountHomeBinding fragmentDigitalAccountHomeBindingFlutterError = FlutterError();
        boolean z = p0 instanceof DigitalAccountHomeState.ToggleEye.Opened;
        fragmentDigitalAccountHomeBindingFlutterError.ColorUtils.setChecked(z);
        fragmentDigitalAccountHomeBindingFlutterError.ColorUtils.setContentDescription(getString(p0.ColorUtils()));
        fragmentDigitalAccountHomeBindingFlutterError.ArtificialStackFrames.FlutterError().setHide(z);
        fragmentDigitalAccountHomeBindingFlutterError.ArtificialStackFrames.IsEnabledMessageCompanion().setHide(z);
        fragmentDigitalAccountHomeBindingFlutterError.IsEnabledMessage.setHide(z);
        int i4 = ToggleMessage + 13;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtilsCompanion(DigitalAccountHomeState.ShowBalance.FutureEntries p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FinanceXpBalanceCardView financeXpBalanceCardView = FlutterError().ArtificialStackFrames;
        financeXpBalanceCardView.IsEnabledMessageCompanion().setPrefix(p0.ColorUtils());
        financeXpBalanceCardView.IsEnabledMessageCompanion().setCurrentText(p0.IsEnabledMessageCompanion());
        int i4 = ToggleMessage + 11;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda1(DigitalAccountHomeFragment digitalAccountHomeFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(digitalAccountHomeFragment, "");
            digitalAccountHomeFragment.ToggleMessageCompanion().ColorUtilsCompanion(DigitalAccountHomeAction.RefreshBalance.INSTANCE);
        } else {
            Intrinsics.checkNotNullParameter(digitalAccountHomeFragment, "");
            digitalAccountHomeFragment.ToggleMessageCompanion().ColorUtilsCompanion(DigitalAccountHomeAction.RefreshBalance.INSTANCE);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        SomaEyeToggle somaEyeToggle = FlutterError().ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaEyeToggle, "");
        somaEyeToggle.setVisibility(4);
        FinanceXpBalanceCardView financeXpBalanceCardView = FlutterError().ArtificialStackFrames;
        financeXpBalanceCardView.FlutterError().setVisibility(8);
        financeXpBalanceCardView.ToggleMessageCompanion().setVisibility(8);
        financeXpBalanceCardView.ColorUtils().setVisibility(4);
        financeXpBalanceCardView.IsEnabledMessage().setVisibility(8);
        financeXpBalanceCardView.IsEnabledMessageCompanion().setVisibility(8);
        financeXpBalanceCardView.ColorUtilsCompanion().setVisibility(0);
        financeXpBalanceCardView.Messages_gKt().setVisibility(0);
        financeXpBalanceCardView.ColorUtilsCompanion().setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 69;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountHomeFragment.IsEnabledMessage(this.ColorUtilsCompanion, view);
                if (i4 != 0) {
                    int i5 = 43 / 0;
                }
            }
        });
        financeXpBalanceCardView.Messages_gKt().setText(getString(br.com.xpinc.finance.digitalaccount.R.string.MediaBrowserCompat));
        int i2 = Messages_gKt + 29;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void IsEnabledMessageCompanion(DigitalAccountHomeState.ShowBalance.InvestmentAccount p0) {
        int i = 2 % 2;
        FinanceBalanceWidgetView financeBalanceWidgetView = FlutterError().IsEnabledMessage;
        financeBalanceWidgetView.setLabel(p0.ColorUtilsCompanion());
        String strFlutterError = p0.FlutterError();
        if (strFlutterError != null) {
            int i2 = ToggleMessage + 95;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            financeBalanceWidgetView.setValue(strFlutterError);
        }
        String strIsEnabledMessageCompanion = p0.IsEnabledMessageCompanion();
        if (strIsEnabledMessageCompanion != null) {
            int i4 = Messages_gKt + 65;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            financeBalanceWidgetView.setPrefix(strIsEnabledMessageCompanion);
        }
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        final DigitalAccountHomeFragment digitalAccountHomeFragment = (DigitalAccountHomeFragment) objArr[0];
        DigitalAccountHomeState.Disclaimer disclaimer = (DigitalAccountHomeState.Disclaimer) objArr[1];
        int i = 2 % 2;
        if (!(true ^ (disclaimer instanceof DigitalAccountHomeState.Disclaimer.Hide))) {
            int i2 = Messages_gKt + 61;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            digitalAccountHomeFragment.FlutterError().WakelockPlusApiCompanionExternalSyntheticLambda1.setVisibility(8);
            return null;
        }
        if (!(disclaimer instanceof DigitalAccountHomeState.Disclaimer.Show)) {
            throw new NoWhenBranchMatchedException();
        }
        SomaDialog somaDialog = digitalAccountHomeFragment.FlutterError().WakelockPlusApiCompanionExternalSyntheticLambda1;
        somaDialog.setActionListener(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 91;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                DigitalAccountHomeFragment digitalAccountHomeFragment2 = this.IsEnabledMessageCompanion;
                if (i6 == 0) {
                    return DigitalAccountHomeFragment.IsEnabledMessage(digitalAccountHomeFragment2);
                }
                DigitalAccountHomeFragment.IsEnabledMessage(digitalAccountHomeFragment2);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        somaDialog.setVisibility(0);
        int i4 = ToggleMessage + 49;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final Unit ICustomTabsCallback(DigitalAccountHomeFragment digitalAccountHomeFragment) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountHomeFragment, "");
            digitalAccountHomeFragment.ToggleMessageCompanion().ColorUtilsCompanion(DigitalAccountHomeAction.OnDisclaimer.CloseClicked.INSTANCE);
            unit = Unit.INSTANCE;
            int i3 = 11 / 0;
        } else {
            Intrinsics.checkNotNullParameter(digitalAccountHomeFragment, "");
            digitalAccountHomeFragment.ToggleMessageCompanion().ColorUtilsCompanion(DigitalAccountHomeAction.OnDisclaimer.CloseClicked.INSTANCE);
            unit = Unit.INSTANCE;
        }
        int i4 = Messages_gKt + 107;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SomaAlert.Companion companion = SomaAlert.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
        String string = getString(br.com.xpinc.finance.digitalaccount.R.string.IEngagementSignalsCallbackStub);
        Intrinsics.checkNotNullExpressionValue(string, "");
        FragmentActivity fragmentActivity = fragmentActivityRequireActivity;
        SomaAlert.Companion.IsEnabledMessage(fragmentActivity, null, string, SomaAlert.Mode.Type.IsEnabledMessage, SomaAlert.Gravity.Type.ColorUtils, 4000L, false, 66).show();
        int i4 = ToggleMessage + 15;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(ShowClipboardBannerVO showClipboardBannerVO, DigitalAccountHomeFragment digitalAccountHomeFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(showClipboardBannerVO, "");
            Intrinsics.checkNotNullParameter(digitalAccountHomeFragment, "");
            boolean z = showClipboardBannerVO.getClipboardData() instanceof ClipboardData.Billet;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(showClipboardBannerVO, "");
        Intrinsics.checkNotNullParameter(digitalAccountHomeFragment, "");
        if (showClipboardBannerVO.getClipboardData() instanceof ClipboardData.Billet) {
            digitalAccountHomeFragment.ToggleMessageCompanion().ITrustedWebActivityServiceStubProxy();
            Navigator navigator = digitalAccountHomeFragment.getNavigator();
            Context contextRequireContext = digitalAccountHomeFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
            digitalAccountHomeFragment.startActivity(navigator.IsEnabledMessageCompanion(contextRequireContext, new ToPaymentNavDirection.PayingBill(showClipboardBannerVO.getClipboardData().IsEnabledMessage(), PaymentFlowType.DIGITAL_ACCOUNT)));
            int i3 = Messages_gKt + 57;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
        }
        Unit unit = Unit.INSTANCE;
        int i5 = ToggleMessage + 63;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 46 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        final DigitalAccountHomeFragment digitalAccountHomeFragment = (DigitalAccountHomeFragment) objArr[0];
        final ShowClipboardBannerVO showClipboardBannerVO = (ShowClipboardBannerVO) objArr[1];
        int i = 2 % 2;
        digitalAccountHomeFragment.FlutterError().WakelockPlusApiCompanionExternalSyntheticLambda0.setBannerButtonOnClickListener(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 9;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = DigitalAccountHomeFragment.IsEnabledMessage(showClipboardBannerVO, digitalAccountHomeFragment);
                int i5 = IsEnabledMessageCompanion + 1;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        digitalAccountHomeFragment.FlutterError().WakelockPlusApiCompanionExternalSyntheticLambda0.setBannerIcon(ContextCompat.getDrawable(digitalAccountHomeFragment.requireContext(), showClipboardBannerVO.getBannerIcon()));
        digitalAccountHomeFragment.FlutterError().WakelockPlusApiCompanionExternalSyntheticLambda0.setTitle(digitalAccountHomeFragment.getString(showClipboardBannerVO.getBannerTitleText()));
        digitalAccountHomeFragment.FlutterError().WakelockPlusApiCompanionExternalSyntheticLambda0.setText(digitalAccountHomeFragment.getString(showClipboardBannerVO.getBannerText()));
        digitalAccountHomeFragment.FlutterError().WakelockPlusApiCompanionExternalSyntheticLambda0.setBannerText(digitalAccountHomeFragment.getString(showClipboardBannerVO.getBannerButtonLabel()));
        SomaXpBannerButtonView somaXpBannerButtonView = digitalAccountHomeFragment.FlutterError().WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNullExpressionValue(somaXpBannerButtonView, "");
        FinanceViewExtKt.IsEnabledMessage(somaXpBannerButtonView, Slide.Down.INSTANCE);
        int i2 = Messages_gKt + 7;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    private final void ColorUtilsCompanion(DigitalAccountHomeState.NavigateBy.NavigatorWithMultipleDirections p0) {
        int i = 2 % 2;
        List<NavDirection> listIsEnabledMessage = p0.IsEnabledMessage();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listIsEnabledMessage, 10));
        Iterator<T> it = listIsEnabledMessage.iterator();
        while (it.hasNext()) {
            int i2 = Messages_gKt + 7;
            ToggleMessage = i2 % 128;
            if (i2 % 2 == 0) {
                NavDirection navDirection = (NavDirection) it.next();
                Navigator navigator = getNavigator();
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
                arrayList.add(navigator.IsEnabledMessageCompanion(contextRequireContext, navDirection));
                throw null;
            }
            NavDirection navDirection2 = (NavDirection) it.next();
            Navigator navigator2 = getNavigator();
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "");
            arrayList.add(navigator2.IsEnabledMessageCompanion(contextRequireContext2, navDirection2));
            int i3 = Messages_gKt + 65;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
        }
        requireActivity().startActivities((Intent[]) arrayList.toArray(new Intent[0]));
    }

    private final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 59;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FlutterCrossingManager flutterCrossingManager = getFlutterCrossingManager();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        FlutterCrossingManager.DefaultImpls.crossToFlutter$default(flutterCrossingManager, contextRequireContext, p0, false, 4, null);
        int i4 = ToggleMessage + 99;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion(DigitalAccountHomeState.ShowBalance.DigitalAccount p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SomaEyeToggle somaEyeToggle = FlutterError().ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaEyeToggle, "");
        somaEyeToggle.setVisibility(0);
        FinanceXpBalanceCardView financeXpBalanceCardView = FlutterError().ArtificialStackFrames;
        financeXpBalanceCardView.FlutterError().setPrefix(p0.IsEnabledMessage());
        financeXpBalanceCardView.FlutterError().setCurrentText(p0.ColorUtils());
        financeXpBalanceCardView.FlutterError().setVisibility(0);
        financeXpBalanceCardView.ToggleMessageCompanion().setVisibility(0);
        financeXpBalanceCardView.ColorUtils().setVisibility(0);
        financeXpBalanceCardView.IsEnabledMessage().setVisibility(0);
        financeXpBalanceCardView.IsEnabledMessageCompanion().setVisibility(0);
        financeXpBalanceCardView.Messages_gKt().setVisibility(8);
        financeXpBalanceCardView.ColorUtilsCompanion().setVisibility(8);
        int i4 = ToggleMessage + 15;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        DigitalAccountHomeFragment digitalAccountHomeFragment = (DigitalAccountHomeFragment) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 121;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ICustomTabsServiceDefault(digitalAccountHomeFragment);
        }
        ICustomTabsServiceDefault(digitalAccountHomeFragment);
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        DigitalAccountHomeFragment digitalAccountHomeFragment = (DigitalAccountHomeFragment) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 107;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallbackStubProxy = ICustomTabsCallbackStubProxy(digitalAccountHomeFragment);
        int i4 = Messages_gKt + 1;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitICustomTabsCallbackStubProxy;
    }

    public final void setPixHandler(IPixIntentHandler iPixIntentHandler) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 79;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iPixIntentHandler, "");
        this.pixHandler = iPixIntentHandler;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setNavigator(Navigator navigator) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 67;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(navigator, "");
        this.navigator = navigator;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setFlutterCrossingManager(FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(flutterCrossingManager, "");
        this.flutterCrossingManager = flutterCrossingManager;
        int i4 = ToggleMessage + 93;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final void ColorUtilsCompanion(boolean p0) {
        IsEnabledMessage(new Object[]{this, Boolean.valueOf(p0)}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), 208081480, -208081466);
    }

    private final void WakelockPlusApi() {
        IsEnabledMessage(new Object[]{this}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), -1531511273, 1531511274);
    }

    private final void ColorUtilsCompanion(DigitalAccountHomeState.ViewState p0) {
        IsEnabledMessage(new Object[]{this, p0}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), -1164081603, 1164081606);
    }

    private final void FlutterError(ShowClipboardBannerVO p0) {
        IsEnabledMessage(new Object[]{this, p0}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), -85218019, 85218032);
    }

    private final void ColorUtilsCompanion(DigitalAccountHomeState.Disclaimer p0) {
        IsEnabledMessage(new Object[]{this, p0}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), 110987277, -110987267);
    }

    private final void IsEnabledMessageCompanion(DigitalAccountHomeState.ClipboardBanner p0) {
        IsEnabledMessage(new Object[]{this, p0}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), 357968303, -357968297);
    }

    private final void IsEnabledMessage(DigitalAccountHomeState.ShowBalance p0) {
        IsEnabledMessage(new Object[]{this, p0}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), 776385878, -776385876);
    }

    private static /* synthetic */ void ColorUtilsCompanion(DigitalAccountHomeFragment digitalAccountHomeFragment, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 65;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                WakelockPlusApiCompanionExternalSyntheticLambda1(digitalAccountHomeFragment);
            } else {
                WakelockPlusApiCompanionExternalSyntheticLambda1(digitalAccountHomeFragment);
                Callback.onClick_exit();
                throw null;
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    private static final Unit ColorUtils(DigitalAccountHomeFragment digitalAccountHomeFragment, Unit unit) {
        return (Unit) IsEnabledMessage(new Object[]{digitalAccountHomeFragment, unit}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), 599214591, -599214584);
    }

    public static /* synthetic */ Unit WakelockPlusApiCodec(DigitalAccountHomeFragment digitalAccountHomeFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallback_Parcel = ICustomTabsCallback_Parcel(digitalAccountHomeFragment);
        int i4 = ToggleMessage + 5;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitICustomTabsCallback_Parcel;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanioncodec2(DigitalAccountHomeFragment digitalAccountHomeFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            ICustomTabsService(digitalAccountHomeFragment);
            throw null;
        }
        Unit unitICustomTabsService = ICustomTabsService(digitalAccountHomeFragment);
        int i3 = Messages_gKt + 121;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return unitICustomTabsService;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(DigitalAccountHomeFragment digitalAccountHomeFragment, Unit unit) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit2 = (Unit) IsEnabledMessage(new Object[]{digitalAccountHomeFragment, unit}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), 599214591, -599214584);
        int i4 = ToggleMessage + 59;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit2;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(DigitalAccountHomeFragment digitalAccountHomeFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 37;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitCoroutineDebuggingKt = CoroutineDebuggingKt(digitalAccountHomeFragment);
        int i4 = Messages_gKt + 89;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitCoroutineDebuggingKt;
    }

    public static /* synthetic */ Unit WakelockPlusApi(DigitalAccountHomeFragment digitalAccountHomeFragment) {
        return (Unit) IsEnabledMessage(new Object[]{digitalAccountHomeFragment}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), -815094539, 815094554);
    }

    public static /* synthetic */ DigitalAccountHomeSectionsAdapter ToggleMessage(DigitalAccountHomeFragment digitalAccountHomeFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 87;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            _BOUNDARY(digitalAccountHomeFragment);
            throw null;
        }
        DigitalAccountHomeSectionsAdapter digitalAccountHomeSectionsAdapter_BOUNDARY = _BOUNDARY(digitalAccountHomeFragment);
        int i3 = Messages_gKt + 107;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return digitalAccountHomeSectionsAdapter_BOUNDARY;
    }

    public static /* synthetic */ DigitalAccountHomeFragment$pullToRefreshViewListener$2$1 ToggleMessageCompanion(DigitalAccountHomeFragment digitalAccountHomeFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountHomeFragment$pullToRefreshViewListener$2$1 digitalAccountHomeFragment$pullToRefreshViewListener$2$1ICustomTabsCallbackDefault = ICustomTabsCallbackDefault(digitalAccountHomeFragment);
        int i4 = Messages_gKt + 125;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountHomeFragment$pullToRefreshViewListener$2$1ICustomTabsCallbackDefault;
    }

    public static /* synthetic */ Unit IsEnabledMessage(DigitalAccountHomeFragment digitalAccountHomeFragment, Unit unit) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(digitalAccountHomeFragment, unit);
        int i4 = Messages_gKt + 121;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ VerticalMarginStrategy Messages_gKt(DigitalAccountHomeFragment digitalAccountHomeFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        VerticalMarginStrategy verticalMarginStrategyICustomTabsServiceStub = ICustomTabsServiceStub(digitalAccountHomeFragment);
        if (i3 == 0) {
            int i4 = 12 / 0;
        }
        int i5 = Messages_gKt + 57;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return verticalMarginStrategyICustomTabsServiceStub;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(DigitalAccountHomeFragment digitalAccountHomeFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit_CREATION = _CREATION(digitalAccountHomeFragment);
        int i4 = Messages_gKt + 91;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit_CREATION;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(DigitalAccountHomeFragment digitalAccountHomeFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 111;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallbackStub = ICustomTabsCallbackStub(digitalAccountHomeFragment);
        if (i3 == 0) {
            int i4 = 94 / 0;
        }
        return unitICustomTabsCallbackStub;
    }

    public static /* synthetic */ void IsEnabledMessage(DigitalAccountHomeFragment digitalAccountHomeFragment, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 83;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(digitalAccountHomeFragment, view);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessage + 51;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(ShowClipboardBannerVO showClipboardBannerVO, DigitalAccountHomeFragment digitalAccountHomeFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 121;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(showClipboardBannerVO, digitalAccountHomeFragment);
        int i4 = ToggleMessage + 37;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ DigitalAccountHomeFragment$eyeToggleListener$2$1 ColorUtils(DigitalAccountHomeFragment digitalAccountHomeFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 7;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApiCompanionExternalSyntheticLambda0(digitalAccountHomeFragment);
        }
        WakelockPlusApiCompanionExternalSyntheticLambda0(digitalAccountHomeFragment);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(DigitalAccountHomeFragment digitalAccountHomeFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 75;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallback = ICustomTabsCallback(digitalAccountHomeFragment);
        int i4 = Messages_gKt + 113;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitICustomTabsCallback;
    }

    public static /* synthetic */ Unit FlutterError(DigitalAccountHomeFragment digitalAccountHomeFragment) {
        return (Unit) IsEnabledMessage(new Object[]{digitalAccountHomeFragment}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), 1264023921, -1264023916);
    }
}
