package br.com.xpinc.stock.trading.stoptrading.presentation.view;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog;
import br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce;
import br.com.xpinc.stock.trading.stoptrading.R;
import br.com.xpinc.stock.trading.stoptrading.databinding.StockTradingStopTradeFragmentBinding;
import br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel;
import br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StockTradingStopTradeViewModel;
import br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StopTradeState;
import br.com.xpinc.stock.widget.bottomsheet.OutdatedProfileBottomSheetView;
import br.com.xpinc.stock.widget.feedback.FeedbackActivity;
import br.com.xpinc.stock.widget.feedback.model.FeedbackInfo;
import br.com.xpinc.stock.widget.feedbackmessage.FeedbackMessage;
import br.com.xpinc.stock.widget.input.options.model.BottomSheetOption;
import br.com.xpinc.stock.widget.input.price.InputPriceView;
import br.com.xpinc.stock.widget.overview.Overview;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.internal.NavigationMenuPresenter;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import com.tencent.could.component.common.ai.log.AiLogConfig;
import com.xpinc.soma.bottomnavigation.SomaBottomSheetDialog;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.toggles.SomaSwitch;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 >2\u00020\u0001:\u0001>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u0018\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u001dH\u0002¢\u0006\u0004\b\u0018\u0010\u001eJ\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\u001b\u0010 J\u0017\u0010\u001b\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\"J'\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020!2\u0006\u0010\u000b\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010#J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020!H\u0002¢\u0006\u0004\b\u0017\u0010$J\u000f\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u0003J\r\u0010&\u001a\u00020\u0006¢\u0006\u0004\b&\u0010\u0003J\r\u0010'\u001a\u00020\u0006¢\u0006\u0004\b'\u0010\u0003J%\u0010%\u001a\u00020\u00062\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020)0(j\b\u0012\u0004\u0012\u00020)`*¢\u0006\u0004\b%\u0010+J/\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020,2\u0006\u0010\f\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b\u0017\u0010/J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020-H\u0002¢\u0006\u0004\b\u0016\u00100R\u001b\u0010%\u001a\u0002018CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b\u001b\u00104R\u0016\u0010\u0017\u001a\u0002058\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0018\u00106R\u0018\u0010\u0018\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b%\u00108R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020:098\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010;R\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020:0<8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0017\u0010="}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/presentation/view/StockTradingStopTradeFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "Landroid/content/Intent;", "onActivityResult", "(IILandroid/content/Intent;)V", "IsEnabledMessageCompanion", "FlutterError", "ColorUtils", "Ljava/util/Date;", "", "ColorUtilsCompanion", "(Ljava/util/Date;)Ljava/lang/String;", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)V", "", "(D)V", "Landroid/text/SpannableStringBuilder;", "(Ljava/lang/String;)Landroid/text/SpannableStringBuilder;", "(Landroid/text/SpannableStringBuilder;II)V", "(Ljava/lang/String;Landroid/text/SpannableStringBuilder;)V", "IsEnabledMessage", "WakelockPlusApi", "ToggleMessageCompanion", "Ljava/util/ArrayList;", "Lbr/com/xpinc/stock/widget/feedback/model/FeedbackInfo;", "Lkotlin/collections/ColorUtilsCompanion;", "(Ljava/util/ArrayList;)V", "", "", "p3", "(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Z)V", "(Ljava/lang/String;Z)V", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StockTradingStopTradeViewModel;", "ToggleMessage", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StockTradingStopTradeViewModel;", "Lbr/com/xpinc/stock/trading/stoptrading/databinding/StockTradingStopTradeFragmentBinding;", "Lbr/com/xpinc/stock/trading/stoptrading/databinding/StockTradingStopTradeFragmentBinding;", "Lbr/com/xpinc/stock/widget/overview/Overview;", "Lbr/com/xpinc/stock/widget/overview/Overview;", "Lcom/xpinc/soma/bottomnavigation/SomaBottomSheetDialog$Builder;", "Lbr/com/xpinc/stock/widget/bottomsheet/OutdatedProfileBottomSheetView;", "Lcom/xpinc/soma/bottomnavigation/SomaBottomSheetDialog$Builder;", "Lcom/xpinc/soma/bottomnavigation/SomaBottomSheetDialog;", "Lcom/xpinc/soma/bottomnavigation/SomaBottomSheetDialog;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingStopTradeFragment extends BaseMvvmFragment {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.property1(new PropertyReference1Impl(StockTradingStopTradeFragment.class, "vm", "getVm()Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StockTradingStopTradeViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private StockTradingStopTradeFragmentBinding FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private SomaBottomSheetDialog<OutdatedProfileBottomSheetView> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Overview ColorUtils;
    private final SomaBottomSheetDialog.Builder<OutdatedProfileBottomSheetView> IsEnabledMessageCompanion = new SomaBottomSheetDialog.Builder<>();

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final FragmentViewModelDelegate IsEnabledMessage;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i2;
        int i9 = ~(i7 | i8);
        int i10 = ~i5;
        int i11 = i9 | (~(i8 | i10));
        int i12 = ~(i5 | i4 | i2);
        int i13 = i11 | i12;
        int i14 = i10 | i4;
        int i15 = i4 + i2 + i3 + (112060874 * i) + ((-1891258303) * i6);
        int i16 = i15 * i15;
        int i17 = (i4 * 1286644997) + 1783103488 + (1286644997 * i2) + (i13 * (-1821943044)) + ((-651081208) * i12) + ((-1821943044) * i14) + ((-535298048) * i3) + ((-1427111936) * i) + (1712848896 * i6) + (159514624 * i16);
        int i18 = ((i4 * (-1669307009)) - 1771304782) + (i2 * (-1669307009)) + (i13 * 564) + (i12 * (-1128)) + (i14 * 564) + (i3 * (-1669306445)) + (i * (-1582645698)) + (i6 * (-198941581)) + (i16 * (-203030528));
        switch (i17 + (i18 * i18 * (-2008154112))) {
            case 1:
                return ColorUtilsCompanion(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return ToggleMessageCompanion(objArr);
            case 6:
                return WakelockPlusApi(objArr);
            case 7:
                return Messages_gKt(objArr);
            case 8:
                StockTradingStopTradeFragment stockTradingStopTradeFragment = (StockTradingStopTradeFragment) objArr[0];
                boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
                int i19 = 2 % 2;
                int i20 = ToggleMessageCompanion + 55;
                WakelockPlusApi = i20 % 128;
                int i21 = i20 % 2;
                IsEnabledMessageCompanion(stockTradingStopTradeFragment, zBooleanValue);
                int i22 = ToggleMessageCompanion + 5;
                WakelockPlusApi = i22 % 128;
                int i23 = i22 % 2;
                return null;
            case 9:
                return ToggleMessage(objArr);
            case 10:
                return WakelockPlusApiCompanion(objArr);
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    public StockTradingStopTradeFragment() {
        final StockTradingStopTradeFragment stockTradingStopTradeFragment = this;
        this.IsEnabledMessage = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(StockTradingStopTradeViewModel.class), stockTradingStopTradeFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.trading.stoptrading.presentation.view.StockTradingStopTradeFragment$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory ColorUtils() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 51;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = stockTradingStopTradeFragment.getFactory();
                int i4 = IsEnabledMessageCompanion + 95;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 37;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return ColorUtils();
                }
                ColorUtils();
                throw null;
            }
        });
    }

    public static final /* synthetic */ StockTradingStopTradeFragmentBinding IsEnabledMessage(StockTradingStopTradeFragment stockTradingStopTradeFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 11;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding = stockTradingStopTradeFragment.FlutterError;
        int i5 = i2 + 67;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingStopTradeFragmentBinding;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        Date date = (Date) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = ColorUtilsCompanion(date);
        if (i3 == 0) {
            int i4 = 58 / 0;
        }
        int i5 = WakelockPlusApi + 97;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return strColorUtilsCompanion;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        StockTradingStopTradeFragment stockTradingStopTradeFragment = (StockTradingStopTradeFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingStopTradeViewModel stockTradingStopTradeViewModelColorUtilsCompanion = stockTradingStopTradeFragment.ColorUtilsCompanion();
        int i4 = WakelockPlusApi + 79;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingStopTradeViewModelColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = Messages_gKt + 17;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    private final StockTradingStopTradeViewModel ColorUtilsCompanion() {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        StockTradingStopTradeFragment stockTradingStopTradeFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            fragmentViewModelDelegate = this.IsEnabledMessage;
            stockTradingStopTradeFragment = this;
            kProperty = ColorUtilsCompanion[1];
        } else {
            fragmentViewModelDelegate = this.IsEnabledMessage;
            stockTradingStopTradeFragment = this;
            kProperty = ColorUtilsCompanion[0];
        }
        StockTradingStopTradeViewModel stockTradingStopTradeViewModel = (StockTradingStopTradeViewModel) fragmentViewModelDelegate.FlutterError(stockTradingStopTradeFragment, kProperty);
        int i3 = ToggleMessageCompanion + 7;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return stockTradingStopTradeViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/presentation/view/StockTradingStopTradeFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/model/StockTradingStopTradeUIModel;", "p0", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/view/StockTradingStopTradeFragment;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/trading/stoptrading/presentation/model/StockTradingStopTradeUIModel;)Lbr/com/xpinc/stock/trading/stoptrading/presentation/view/StockTradingStopTradeFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static StockTradingStopTradeFragment IsEnabledMessageCompanion(StockTradingStopTradeUIModel p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            StockTradingStopTradeFragment stockTradingStopTradeFragment = new StockTradingStopTradeFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("stock_trading_stop_trade_ui_model", p0);
            stockTradingStopTradeFragment.setArguments(bundle);
            int i2 = IsEnabledMessage + 13;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return stockTradingStopTradeFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        getLifecycle().addObserver(ColorUtilsCompanion());
        StockTradingStopTradeViewModel.IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{ColorUtilsCompanion()}, 399986903, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -399986900);
        int i4 = ToggleMessageCompanion + 63;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBindingColorUtilsCompanion = StockTradingStopTradeFragmentBinding.ColorUtilsCompanion(p0, p1);
        this.FlutterError = stockTradingStopTradeFragmentBindingColorUtilsCompanion;
        StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding = null;
        if (stockTradingStopTradeFragmentBindingColorUtilsCompanion == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingStopTradeFragmentBindingColorUtilsCompanion = null;
        }
        stockTradingStopTradeFragmentBindingColorUtilsCompanion.setLifecycleOwner(this);
        getLifecycle().addObserver(ColorUtilsCompanion());
        StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding2 = this.FlutterError;
        if (stockTradingStopTradeFragmentBinding2 == null) {
            int i2 = WakelockPlusApi + 71;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 == 0) {
                stockTradingStopTradeFragmentBinding.hashCode();
                throw null;
            }
        } else {
            stockTradingStopTradeFragmentBinding = stockTradingStopTradeFragmentBinding2;
        }
        View root = stockTradingStopTradeFragmentBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        int i4 = WakelockPlusApi + 75;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 123;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            ColorUtils();
            FlutterError();
            IsEnabledMessageCompanion();
            int i3 = 28 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            ColorUtils();
            FlutterError();
            IsEnabledMessageCompanion();
        }
        int i4 = ToggleMessageCompanion + 115;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onActivityResult(int r17, int r18, android.content.Intent r19) {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.stoptrading.presentation.view.StockTradingStopTradeFragment.onActivityResult(int, int, android.content.Intent):void");
    }

    private static final void WakelockPlusApiCompanion(StockTradingStopTradeFragment stockTradingStopTradeFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingStopTradeFragment, "");
        StockTradingStopTradeViewModel.ColorUtilsCompanion(stockTradingStopTradeFragment.ColorUtilsCompanion());
        String string = stockTradingStopTradeFragment.getString(R.string.ICustomTabsServiceStub);
        Intrinsics.checkNotNullExpressionValue(string, "");
        CharSequence text = stockTradingStopTradeFragment.getText(R.string.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(text, "");
        stockTradingStopTradeFragment.FlutterError(string, text, "https://conteudos.xpi.com.br/aprenda-a-investir/relatorios/stop-loss/", false);
        int i4 = WakelockPlusApi + 13;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockTradingStopTradeFragment stockTradingStopTradeFragment = (StockTradingStopTradeFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingStopTradeFragment, "");
        StockTradingStopTradeViewModel.IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingStopTradeFragment.ColorUtilsCompanion(), true}, 1068584161, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1068584156);
        String string = stockTradingStopTradeFragment.getString(R.string.ICustomTabsServiceStubProxy);
        Intrinsics.checkNotNullExpressionValue(string, "");
        CharSequence text = stockTradingStopTradeFragment.getText(R.string.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(text, "");
        stockTradingStopTradeFragment.FlutterError(string, text, "https://conteudos.xpi.com.br/aprenda-a-investir/relatorios/stop-gain/", true);
        int i4 = WakelockPlusApi + 63;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding = this.FlutterError;
        StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding2 = null;
        if (stockTradingStopTradeFragmentBinding == null) {
            int i2 = WakelockPlusApi + 65;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingStopTradeFragmentBinding = null;
        }
        SomaSwitch somaSwitch = stockTradingStopTradeFragmentBinding._CREATION;
        Intrinsics.checkNotNullExpressionValue(somaSwitch, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaSwitch}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding3 = this.FlutterError;
        if (stockTradingStopTradeFragmentBinding3 == null) {
            int i4 = ToggleMessageCompanion + 5;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingStopTradeFragmentBinding3 = null;
        }
        stockTradingStopTradeFragmentBinding3.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.trading.stoptrading.presentation.view.StockTradingStopTradeFragment$$ExternalSyntheticLambda7
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 53;
                FlutterError = i7 % 128;
                Object obj = null;
                if (i7 % 2 != 0) {
                    StockTradingStopTradeFragment.IsEnabledMessageCompanion(this.IsEnabledMessage, view);
                    throw null;
                }
                StockTradingStopTradeFragment.IsEnabledMessageCompanion(this.IsEnabledMessage, view);
                int i8 = FlutterError + 7;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 != 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
        });
        StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding4 = this.FlutterError;
        if (stockTradingStopTradeFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingStopTradeFragmentBinding4 = null;
        }
        stockTradingStopTradeFragmentBinding4.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.trading.stoptrading.presentation.view.StockTradingStopTradeFragment$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 81;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    StockTradingStopTradeFragment.IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), -136171397, AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{this.ColorUtils, view}, 136171400, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError());
                    throw null;
                }
                StockTradingStopTradeFragment.IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), -136171397, AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{this.ColorUtils, view}, 136171400, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError());
                int i8 = ColorUtilsCompanion + 91;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
            }
        });
        StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding5 = this.FlutterError;
        if (stockTradingStopTradeFragmentBinding5 == null) {
            int i6 = WakelockPlusApi + 17;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i7 == 0) {
                throw null;
            }
        } else {
            stockTradingStopTradeFragmentBinding2 = stockTradingStopTradeFragmentBinding5;
        }
        stockTradingStopTradeFragmentBinding2._CREATION.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.stock.trading.stoptrading.presentation.view.StockTradingStopTradeFragment$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i8 = 2 % 2;
                int i9 = ColorUtils + 63;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 != 0) {
                    StockTradingStopTradeFragment.IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), -898816512, AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{this.FlutterError, Boolean.valueOf(z)}, 898816520, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError());
                    throw null;
                }
                StockTradingStopTradeFragment.IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), -898816512, AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{this.FlutterError, Boolean.valueOf(z)}, 898816520, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError());
                int i10 = ColorUtils + 11;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
            }
        });
    }

    private static final void IsEnabledMessageCompanion(StockTradingStopTradeFragment stockTradingStopTradeFragment, boolean z) {
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingStopTradeFragment, "");
        StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding = stockTradingStopTradeFragment.FlutterError;
        StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding2 = null;
        if (stockTradingStopTradeFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingStopTradeFragmentBinding = null;
        }
        InputPriceView inputPriceView = stockTradingStopTradeFragmentBinding.ToggleMessageCompanion;
        int i3 = 8;
        if (z) {
            int i4 = ToggleMessageCompanion + 121;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            StockTradingStopTradeViewModel.IsEnabledMessage(stockTradingStopTradeFragment.ColorUtilsCompanion());
            StockTradingStopTradeViewModel.IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingStopTradeFragment.ColorUtilsCompanion()}, 2073923033, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -2073923031);
            StockTradingStopTradeViewModel.IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingStopTradeFragment.ColorUtilsCompanion()}, 456108797, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -456108789);
            StockTradingStopTradeViewModel.IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingStopTradeFragment.ColorUtilsCompanion()}, 399986903, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -399986900);
            StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding3 = stockTradingStopTradeFragment.FlutterError;
            if (stockTradingStopTradeFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingStopTradeFragmentBinding3 = null;
            }
            stockTradingStopTradeFragmentBinding3.ToggleMessageCompanion.setCurrentValue(stockTradingStopTradeFragment.ColorUtilsCompanion().ToggleMessage().getDefaultPrice());
            i = 0;
        } else {
            stockTradingStopTradeFragment.ColorUtilsCompanion().IsEnabledMessageCompanion(false);
            stockTradingStopTradeFragment.ColorUtilsCompanion().IsEnabledMessageCompanion((Double) null);
            StockTradingStopTradeViewModel.IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingStopTradeFragment.ColorUtilsCompanion()}, 456108797, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -456108789);
            StockTradingStopTradeViewModel.IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingStopTradeFragment.ColorUtilsCompanion()}, 399986903, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -399986900);
            StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding4 = stockTradingStopTradeFragment.FlutterError;
            if (stockTradingStopTradeFragmentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i6 = ToggleMessageCompanion + 39;
                WakelockPlusApi = i6 % 128;
                int i7 = i6 % 2;
                stockTradingStopTradeFragmentBinding4 = null;
            }
            InputPriceView.IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{stockTradingStopTradeFragmentBinding4.ToggleMessageCompanion}, -1753307479, 1753307480, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
            i = 8;
        }
        inputPriceView.setVisibility(i);
        StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding5 = stockTradingStopTradeFragment.FlutterError;
        if (stockTradingStopTradeFragmentBinding5 == null) {
            int i8 = ToggleMessageCompanion + 65;
            WakelockPlusApi = i8 % 128;
            int i9 = i8 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i9 != 0) {
                int i10 = 20 / 0;
            }
            stockTradingStopTradeFragmentBinding5 = null;
        }
        InputPriceView inputPriceView2 = stockTradingStopTradeFragmentBinding5.ToggleMessage;
        if (z) {
            int i11 = WakelockPlusApi + 33;
            ToggleMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
            StockTradingStopTradeViewModel.FlutterError(stockTradingStopTradeFragment.ColorUtilsCompanion());
            StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding6 = stockTradingStopTradeFragment.FlutterError;
            if (stockTradingStopTradeFragmentBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingStopTradeFragmentBinding2 = stockTradingStopTradeFragmentBinding6;
            }
            stockTradingStopTradeFragmentBinding2.ToggleMessage.setCurrentValue(stockTradingStopTradeFragment.ColorUtilsCompanion().ToggleMessage().getDefaultPrice());
            i3 = 0;
        } else {
            stockTradingStopTradeFragment.ColorUtilsCompanion().ColorUtils((Double) null);
        }
        inputPriceView2.setVisibility(i3);
    }

    private final void FlutterError() {
        int i = 2 % 2;
        ColorUtilsCompanion().FlutterError().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.trading.stoptrading.presentation.view.StockTradingStopTradeFragment$$ExternalSyntheticLambda11
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 47;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    return (Unit) StockTradingStopTradeFragment.IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), -1616494022, AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{this.FlutterError, (StopTradeState) obj}, 1616494032, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError());
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = ToggleMessageCompanion + 67;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        StockTradingStopTradeFragment stockTradingStopTradeFragment = (StockTradingStopTradeFragment) objArr[0];
        StopTradeState stopTradeState = (StopTradeState) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingStopTradeFragment, "");
        if (Intrinsics.areEqual(stopTradeState, StopTradeState.SendStopOrder.INSTANCE)) {
            int i2 = WakelockPlusApi + 79;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            stockTradingStopTradeFragment.ColorUtilsCompanion()._CREATION();
        } else if (stopTradeState instanceof StopTradeState.UpdateSide) {
            stockTradingStopTradeFragment.ColorUtilsCompanion().ColorUtils(((StopTradeState.UpdateSide) stopTradeState).IsEnabledMessageCompanion());
        } else if (stopTradeState instanceof StopTradeState.ShowOverview) {
            int i4 = WakelockPlusApi + 119;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                stockTradingStopTradeFragment.ColorUtilsCompanion(((StopTradeState.ShowOverview) stopTradeState).FlutterError());
                int i5 = 0 / 0;
            } else {
                stockTradingStopTradeFragment.ColorUtilsCompanion(((StopTradeState.ShowOverview) stopTradeState).FlutterError());
            }
        } else {
            Object obj = null;
            if (Intrinsics.areEqual(stopTradeState, StopTradeState.Loading.INSTANCE)) {
                Overview overview = stockTradingStopTradeFragment.ColorUtils;
                if (overview != null) {
                    int i6 = WakelockPlusApi + 111;
                    ToggleMessageCompanion = i6 % 128;
                    if (i6 % 2 == 0) {
                        overview.IsEnabledMessageCompanion();
                        obj.hashCode();
                        throw null;
                    }
                    overview.IsEnabledMessageCompanion();
                }
            } else if (Intrinsics.areEqual(stopTradeState, StopTradeState.Error.INSTANCE)) {
                int i7 = ToggleMessageCompanion + 43;
                WakelockPlusApi = i7 % 128;
                if (i7 % 2 != 0) {
                    Overview overview2 = stockTradingStopTradeFragment.ColorUtils;
                    throw null;
                }
                Overview overview3 = stockTradingStopTradeFragment.ColorUtils;
                if (overview3 != null) {
                    overview3.ColorUtils();
                }
                stockTradingStopTradeFragment.WakelockPlusApi();
            } else if (Intrinsics.areEqual(stopTradeState, StopTradeState.ErrorTimeout.INSTANCE)) {
                Overview overview4 = stockTradingStopTradeFragment.ColorUtils;
                if (overview4 != null) {
                    int i8 = WakelockPlusApi + 71;
                    ToggleMessageCompanion = i8 % 128;
                    if (i8 % 2 == 0) {
                        overview4.ColorUtils();
                        obj.hashCode();
                        throw null;
                    }
                    overview4.ColorUtils();
                }
                stockTradingStopTradeFragment.ToggleMessageCompanion();
            } else if (Intrinsics.areEqual(stopTradeState, StopTradeState.ErrorProfile.INSTANCE)) {
                int i9 = WakelockPlusApi + 47;
                ToggleMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                stockTradingStopTradeFragment.IsEnabledMessage();
            } else if (stopTradeState instanceof StopTradeState.Success) {
                StopTradeState.Success success = (StopTradeState.Success) stopTradeState;
                stockTradingStopTradeFragment.ColorUtilsCompanion().FlutterError(success.IsEnabledMessage());
                Overview overview5 = stockTradingStopTradeFragment.ColorUtils;
                if (overview5 != null) {
                    overview5.ColorUtils();
                }
                IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), -1359958374, AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{stockTradingStopTradeFragment, success.IsEnabledMessageCompanion()}, 1359958374, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError());
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit ToggleMessageCompanion(StockTradingStopTradeFragment stockTradingStopTradeFragment, double d) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingStopTradeFragment, "");
        stockTradingStopTradeFragment.ColorUtilsCompanion().ColorUtilsCompanion(d);
        if (!stockTradingStopTradeFragment.ColorUtilsCompanion().ToggleMessage().isFuture()) {
            int i2 = WakelockPlusApi;
            int i3 = i2 + 73;
            ToggleMessageCompanion = i3 % 128;
            StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding = null;
            if (i3 % 2 == 0) {
                StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding2 = stockTradingStopTradeFragment.FlutterError;
                throw null;
            }
            StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding3 = stockTradingStopTradeFragment.FlutterError;
            if (stockTradingStopTradeFragmentBinding3 == null) {
                int i4 = i2 + 29;
                ToggleMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    stockTradingStopTradeFragmentBinding.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingStopTradeFragmentBinding = stockTradingStopTradeFragmentBinding3;
            }
            stockTradingStopTradeFragmentBinding.FlutterError.setText(stockTradingStopTradeFragment.ColorUtilsCompanion().ToggleMessage().estimatedPrice());
        }
        return Unit.INSTANCE;
    }

    private static final Unit ToggleMessage(StockTradingStopTradeFragment stockTradingStopTradeFragment, double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 21;
        ToggleMessageCompanion = i2 % 128;
        StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingStopTradeFragment, "");
            stockTradingStopTradeFragment.ColorUtilsCompanion().ColorUtils(d);
            StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding2 = stockTradingStopTradeFragment.FlutterError;
            stockTradingStopTradeFragmentBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingStopTradeFragment, "");
        stockTradingStopTradeFragment.ColorUtilsCompanion().ColorUtils(d);
        StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding3 = stockTradingStopTradeFragment.FlutterError;
        if (stockTradingStopTradeFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = WakelockPlusApi + 113;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            stockTradingStopTradeFragmentBinding = stockTradingStopTradeFragmentBinding3;
        }
        stockTradingStopTradeFragmentBinding.FlutterError.setText(stockTradingStopTradeFragment.ColorUtilsCompanion().ToggleMessage().estimatedPrice());
        return Unit.INSTANCE;
    }

    private static final Unit WakelockPlusApi(StockTradingStopTradeFragment stockTradingStopTradeFragment, double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 91;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTradingStopTradeFragment, "");
            stockTradingStopTradeFragment.ColorUtilsCompanion().IsEnabledMessageCompanion(d);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTradingStopTradeFragment, "");
        stockTradingStopTradeFragment.ColorUtilsCompanion().IsEnabledMessageCompanion(d);
        int i3 = 73 / 0;
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        StockTradingStopTradeFragment stockTradingStopTradeFragment = (StockTradingStopTradeFragment) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingStopTradeFragment, "");
        stockTradingStopTradeFragment.ColorUtilsCompanion().FlutterError(dDoubleValue);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 39;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit Messages_gKt(StockTradingStopTradeFragment stockTradingStopTradeFragment, double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingStopTradeFragment, "");
            stockTradingStopTradeFragment.ColorUtilsCompanion().IsEnabledMessage(d);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingStopTradeFragment, "");
        stockTradingStopTradeFragment.ColorUtilsCompanion().IsEnabledMessage(d);
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApi + 59;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 72 / 0;
        }
        return unit2;
    }

    private static final Unit IsEnabledMessage(StockTradingStopTradeFragment stockTradingStopTradeFragment, BottomSheetOption bottomSheetOption) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingStopTradeFragment, "");
        Intrinsics.checkNotNullParameter(bottomSheetOption, "");
        int i2 = WhenMappings.$EnumSwitchMapping$0[OrderTimeInForce.valueOf(bottomSheetOption.getPrimaryTag()).ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding = stockTradingStopTradeFragment.FlutterError;
            StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding2 = null;
            if (stockTradingStopTradeFragmentBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingStopTradeFragmentBinding = null;
            }
            SomaInputLayout somaInputLayout = stockTradingStopTradeFragmentBinding.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(somaInputLayout, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaInputLayout}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding3 = stockTradingStopTradeFragment.FlutterError;
            if (stockTradingStopTradeFragmentBinding3 == null) {
                int i3 = ToggleMessageCompanion + 77;
                WakelockPlusApi = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingStopTradeFragmentBinding2 = stockTradingStopTradeFragmentBinding3;
            }
            stockTradingStopTradeFragmentBinding2.ColorUtilsCompanion.setText(ColorUtilsCompanion(new Date()));
            stockTradingStopTradeFragment.ColorUtilsCompanion().FlutterError(OrderTimeInForce.valueOf(bottomSheetOption.getPrimaryTag()));
            stockTradingStopTradeFragment.ColorUtilsCompanion().FlutterError(new Date());
        } else {
            Reflection.getOrCreateKotlinClass(stockTradingStopTradeFragment.getClass()).getSimpleName();
            int i5 = ToggleMessageCompanion + 9;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
        }
        return Unit.INSTANCE;
    }

    private static final void Messages_gKt(StockTradingStopTradeFragment stockTradingStopTradeFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTradingStopTradeFragment, "");
            XPCalendarDialog xPCalendarDialog = (XPCalendarDialog) StockTradingStopTradeViewModel.IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingStopTradeFragment.ColorUtilsCompanion()}, -228830553, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 228830560);
            FragmentManager childFragmentManager = stockTradingStopTradeFragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "");
            xPCalendarDialog.IsEnabledMessageCompanion(childFragmentManager);
            return;
        }
        Intrinsics.checkNotNullParameter(stockTradingStopTradeFragment, "");
        XPCalendarDialog xPCalendarDialog2 = (XPCalendarDialog) StockTradingStopTradeViewModel.IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingStopTradeFragment.ColorUtilsCompanion()}, -228830553, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 228830560);
        FragmentManager childFragmentManager2 = stockTradingStopTradeFragment.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager2, "");
        xPCalendarDialog2.IsEnabledMessageCompanion(childFragmentManager2);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtils() {
        /*
            Method dump skipped, instruction units count: 780
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.stoptrading.presentation.view.StockTradingStopTradeFragment.ColorUtils():void");
    }

    private static String ColorUtilsCompanion(Date p0) {
        int i = 2 % 2;
        String str = new SimpleDateFormat("dd/MM/yyyy", new Locale(DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT, "BR")).format(p0);
        Intrinsics.checkNotNullExpressionValue(str, "");
        int i2 = WakelockPlusApi + 63;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return str;
    }

    private static final Unit ColorUtilsCompanion(Function0 function0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 21;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void ColorUtils(final Function0<Unit> p0) {
        int i = 2 % 2;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
        Overview.Builder builderFlutterError = new Overview.Builder(fragmentActivityRequireActivity).FlutterError((String) StockTradingStopTradeViewModel.IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{ColorUtilsCompanion()}, -256386983, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 256386987));
        String string = getResources().getString(R.string.IEngagementSignalsCallback_Parcel);
        Intrinsics.checkNotNullExpressionValue(string, "");
        Overview overviewColorUtilsCompanion = builderFlutterError.IsEnabledMessage(string).IsEnabledMessage().ColorUtils(ColorUtilsCompanion().ColorUtilsCompanion()).FlutterError(ColorUtilsCompanion().ColorUtils()).IsEnabledMessage(new Function0() { // from class: br.com.xpinc.stock.trading.stoptrading.presentation.view.StockTradingStopTradeFragment$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 103;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockTradingStopTradeFragment.IsEnabledMessage(p0);
                int i5 = ColorUtilsCompanion + 39;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        }).ColorUtilsCompanion();
        ColorUtilsCompanion().WakelockPlusApiCodec();
        overviewColorUtilsCompanion.show();
        ColorUtilsCompanion().WakelockPlusApiCompanionExternalSyntheticLambda0();
        this.ColorUtils = overviewColorUtilsCompanion;
        int i2 = WakelockPlusApi + 63;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit FlutterError(StockTradingStopTradeFragment stockTradingStopTradeFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 63;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingStopTradeFragment, "");
        stockTradingStopTradeFragment.ColorUtilsCompanion()._CREATION();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 35;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0176  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion(double r24) {
        /*
            Method dump skipped, instruction units count: 472
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.stoptrading.presentation.view.StockTradingStopTradeFragment.ColorUtilsCompanion(double):void");
    }

    private final SpannableStringBuilder ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        List<String> listSplitStringList = ColorUtilsCompanion().ToggleMessage().splitStringList(p0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size = listSplitStringList.size();
        int i2 = 0;
        while (i2 < size) {
            spannableStringBuilder.append((CharSequence) ColorUtilsCompanion().ToggleMessage().formatBulletSpan(listSplitStringList.get(i2)));
            i2++;
            if (i2 < listSplitStringList.size()) {
                int i3 = ToggleMessageCompanion + 15;
                WakelockPlusApi = i3 % 128;
                int i4 = i3 % 2;
                spannableStringBuilder.append((CharSequence) "\n\n");
                int i5 = ToggleMessageCompanion + 47;
                WakelockPlusApi = i5 % 128;
                int i6 = i5 % 2;
            }
        }
        return spannableStringBuilder;
    }

    private final void FlutterError(SpannableStringBuilder p0, int p1, int p2) {
        int i = 2 % 2;
        StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding = null;
        if (p1 > 0) {
            int i2 = WakelockPlusApi;
            int i3 = i2 + 65;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (p2 > 0) {
                int i5 = i2 + 69;
                int i6 = i5 % 128;
                ToggleMessageCompanion = i6;
                int i7 = i5 % 2;
                StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding2 = this.FlutterError;
                if (stockTradingStopTradeFragmentBinding2 == null) {
                    int i8 = i6 + 7;
                    WakelockPlusApi = i8 % 128;
                    int i9 = i8 % 2;
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i10 = WakelockPlusApi + 109;
                    ToggleMessageCompanion = i10 % 128;
                    int i11 = i10 % 2;
                    stockTradingStopTradeFragmentBinding2 = null;
                }
                stockTradingStopTradeFragmentBinding2.Messages_gKt.setError("");
                StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding3 = this.FlutterError;
                if (stockTradingStopTradeFragmentBinding3 == null) {
                    int i12 = ToggleMessageCompanion + 117;
                    WakelockPlusApi = i12 % 128;
                    if (i12 % 2 != 0) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        throw null;
                    }
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    stockTradingStopTradeFragmentBinding = stockTradingStopTradeFragmentBinding3;
                }
                stockTradingStopTradeFragmentBinding.ToggleMessageCompanion.setError("");
                String string = getString(R.string.ITrustedWebActivityServiceStubProxy);
                Intrinsics.checkNotNullExpressionValue(string, "");
                FlutterError(string, p0);
                return;
            }
        }
        if (p1 > 0) {
            int i13 = WakelockPlusApi + 9;
            ToggleMessageCompanion = i13 % 128;
            if (i13 % 2 == 0) {
                stockTradingStopTradeFragmentBinding.hashCode();
                throw null;
            }
            StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding4 = this.FlutterError;
            if (stockTradingStopTradeFragmentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingStopTradeFragmentBinding4 = null;
            }
            stockTradingStopTradeFragmentBinding4.Messages_gKt.setError("");
            StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding5 = this.FlutterError;
            if (stockTradingStopTradeFragmentBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingStopTradeFragmentBinding = stockTradingStopTradeFragmentBinding5;
            }
            InputPriceView.IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{stockTradingStopTradeFragmentBinding.ToggleMessageCompanion}, -1753307479, 1753307480, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
            String string2 = ColorUtilsCompanion().ToggleMessage().isBuySide() ? getString(R.string.INotificationSideChannelStub) : getString(R.string.INotificationSideChannel_Parcel);
            Intrinsics.checkNotNull(string2);
            FlutterError(string2, p0);
            return;
        }
        if (p2 > 0) {
            StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding6 = this.FlutterError;
            if (stockTradingStopTradeFragmentBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingStopTradeFragmentBinding6 = null;
            }
            stockTradingStopTradeFragmentBinding6.ToggleMessageCompanion.setError("");
            StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding7 = this.FlutterError;
            if (stockTradingStopTradeFragmentBinding7 == null) {
                int i14 = ToggleMessageCompanion + 25;
                WakelockPlusApi = i14 % 128;
                int i15 = i14 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingStopTradeFragmentBinding = stockTradingStopTradeFragmentBinding7;
            }
            InputPriceView.IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{stockTradingStopTradeFragmentBinding.Messages_gKt}, -1753307479, 1753307480, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
            String string3 = ColorUtilsCompanion().ToggleMessage().isBuySide() ? getString(R.string.INotificationSideChannelStubProxy) : getString(R.string.RemoteActionCompatParcelizer);
            Intrinsics.checkNotNull(string3);
            FlutterError(string3, p0);
        }
    }

    private final void FlutterError(String p0, SpannableStringBuilder p1) {
        int i = 2 % 2;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        new FeedbackMessage.Builder(contextRequireContext).FlutterError(p0).IsEnabledMessageCompanion(p1).IsEnabledMessageCompanion().show();
        int i2 = WakelockPlusApi + 119;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit ToggleMessage(StockTradingStopTradeFragment stockTradingStopTradeFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingStopTradeFragment, "");
        StockTradingStopTradeViewModel.IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingStopTradeFragment.ColorUtilsCompanion()}, 1648380887, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1648380886);
        stockTradingStopTradeFragment.ColorUtilsCompanion().ArtificialStackFrames();
        SomaBottomSheetDialog<OutdatedProfileBottomSheetView> somaBottomSheetDialog = stockTradingStopTradeFragment.ColorUtilsCompanion;
        if (somaBottomSheetDialog == null) {
            int i2 = ToggleMessageCompanion + 73;
            WakelockPlusApi = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaBottomSheetDialog = null;
        }
        somaBottomSheetDialog.dismiss();
        Unit unit = Unit.INSTANCE;
        int i3 = ToggleMessageCompanion + 7;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        SomaBottomSheetDialog.Builder<OutdatedProfileBottomSheetView> builder = this.IsEnabledMessageCompanion;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
        OutdatedProfileBottomSheetView outdatedProfileBottomSheetView = new OutdatedProfileBottomSheetView(fragmentActivityRequireActivity, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(outdatedProfileBottomSheetView, "");
        builder.FlutterError = outdatedProfileBottomSheetView;
        OutdatedProfileBottomSheetView outdatedProfileBottomSheetView2 = (OutdatedProfileBottomSheetView) builder.FlutterError;
        if (outdatedProfileBottomSheetView2 != null) {
            String string = getString(R.string.ICustomTabsCallbackStubProxy);
            Intrinsics.checkNotNullExpressionValue(string, "");
            String string2 = getString(R.string.ICustomTabsCallback_Parcel);
            Intrinsics.checkNotNullExpressionValue(string2, "");
            String string3 = getString(R.string.ICustomTabsServiceDefault);
            Intrinsics.checkNotNullExpressionValue(string3, "");
            String string4 = getString(R.string.ICustomTabsService);
            Intrinsics.checkNotNullExpressionValue(string4, "");
            outdatedProfileBottomSheetView2.setValues(string, string2, string3, string4, new Function0() { // from class: br.com.xpinc.stock.trading.stoptrading.presentation.view.StockTradingStopTradeFragment$$ExternalSyntheticLambda6
                private static int FlutterError = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 105;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unit = (Unit) StockTradingStopTradeFragment.IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), -321163823, AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{this.ColorUtils}, 321163825, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError());
                    int i5 = FlutterError + 81;
                    IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        return unit;
                    }
                    throw null;
                }
            });
            int i2 = WakelockPlusApi + 85;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "");
        SomaBottomSheetDialog somaBottomSheetDialogColorUtils = builder.ColorUtils(fragmentActivityRequireActivity2);
        ColorUtilsCompanion().WakelockPlusApiCompanioncodec2();
        somaBottomSheetDialogColorUtils.show();
        this.ColorUtilsCompanion = somaBottomSheetDialogColorUtils;
        int i4 = ToggleMessageCompanion + 109;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 93;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion().ToggleMessageCompanion();
        FeedbackActivity.Companion companion = FeedbackActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        startActivityForResult(FeedbackActivity.Companion.ColorUtilsCompanion(contextRequireContext, getString(R.string.ArtificialStackFrames), null, getString(R.string.WakelockPlusApiCodec), getString(R.string.WakelockPlusApiCompanioncodec2), Integer.valueOf(R.drawable.FlutterError), null, 164), 2);
        int i4 = ToggleMessageCompanion + 79;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 17;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion().WakelockPlusApiCompanionExternalSyntheticLambda1();
        FeedbackActivity.Companion companion = FeedbackActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        startActivityForResult(FeedbackActivity.Companion.ColorUtilsCompanion(contextRequireContext, getString(R.string._CREATION), null, getString(R.string._BOUNDARY), getString(R.string.CoroutineDebuggingKt), Integer.valueOf(R.drawable.FlutterError), null, 164), 3);
        int i4 = WakelockPlusApi + 25;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockTradingStopTradeFragment stockTradingStopTradeFragment = (StockTradingStopTradeFragment) objArr[0];
        ArrayList arrayList = (ArrayList) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(arrayList, "");
        StockTradingStopTradeViewModel.IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingStopTradeFragment.ColorUtilsCompanion()}, -1112161677, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1112161686);
        FeedbackActivity.Companion companion = FeedbackActivity.INSTANCE;
        Context contextRequireContext = stockTradingStopTradeFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        stockTradingStopTradeFragment.startActivityForResult(FeedbackActivity.Companion.ColorUtilsCompanion(contextRequireContext, stockTradingStopTradeFragment.getString(R.string.ICustomTabsCallbackDefault), stockTradingStopTradeFragment.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda0), stockTradingStopTradeFragment.ColorUtilsCompanion().WakelockPlusApi(), null, Integer.valueOf(R.drawable.ColorUtils), arrayList, 48), 1);
        int i4 = ToggleMessageCompanion + 23;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final Unit IsEnabledMessage(StockTradingStopTradeFragment stockTradingStopTradeFragment, String str, boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingStopTradeFragment, "");
        Intrinsics.checkNotNullParameter(str, "");
        stockTradingStopTradeFragment.IsEnabledMessageCompanion(str, z);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 89;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private final void FlutterError(String p0, CharSequence p1, final String p2, final boolean p3) {
        int i = 2 % 2;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        FeedbackMessage.Builder builderIsEnabledMessageCompanion = new FeedbackMessage.Builder(contextRequireContext).FlutterError(p0).IsEnabledMessageCompanion(p1);
        CharSequence text = getText(R.string.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(text, "");
        builderIsEnabledMessageCompanion.FlutterError(text).ColorUtils(new Function0() { // from class: br.com.xpinc.stock.trading.stoptrading.presentation.view.StockTradingStopTradeFragment$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 61;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
                Unit unit = (Unit) StockTradingStopTradeFragment.IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), 934999449, AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{this.FlutterError, p2, Boolean.valueOf(p3)}, -934999445, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError());
                int i4 = IsEnabledMessage + 111;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        }).IsEnabledMessageCompanion().show();
        int i2 = ToggleMessageCompanion + 45;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private final void IsEnabledMessageCompanion(String p0, boolean p1) {
        int i = 2 % 2;
        ColorUtilsCompanion().ColorUtils(p1);
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse(p0)));
        int i2 = ToggleMessageCompanion + 59;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        StockTradingStopTradeFragment stockTradingStopTradeFragment = (StockTradingStopTradeFragment) objArr[0];
        StopTradeState stopTradeState = (StopTradeState) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), -954862068, AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{stockTradingStopTradeFragment, stopTradeState}, 954862077, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError());
        }
        Object[] objArr2 = {stockTradingStopTradeFragment, stopTradeState};
        int i3 = 53 / 0;
        return (Unit) IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), -954862068, AiLogConfig.AiLogConfigBuilder.FlutterError(), objArr2, 954862077, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError());
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockTradingStopTradeFragment stockTradingStopTradeFragment = (StockTradingStopTradeFragment) objArr[0];
        String str = (String) objArr[1];
        boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(stockTradingStopTradeFragment, str, zBooleanValue);
        int i4 = ToggleMessageCompanion + 41;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockTradingStopTradeFragment stockTradingStopTradeFragment = (StockTradingStopTradeFragment) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(stockTradingStopTradeFragment, view);
        int i4 = ToggleMessageCompanion + 81;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockTradingStopTradeFragment stockTradingStopTradeFragment = (StockTradingStopTradeFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(stockTradingStopTradeFragment);
        int i4 = WakelockPlusApi + 117;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitToggleMessage;
    }

    private void IsEnabledMessage(ArrayList<FeedbackInfo> p0) {
        int iFlutterError = AiLogConfig.AiLogConfigBuilder.FlutterError();
        IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), -1359958374, AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{this, p0}, 1359958374, iFlutterError, AiLogConfig.AiLogConfigBuilder.FlutterError());
    }

    private static final Unit FlutterError(StockTradingStopTradeFragment stockTradingStopTradeFragment, StopTradeState stopTradeState) {
        return (Unit) IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), -954862068, AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{stockTradingStopTradeFragment, stopTradeState}, 954862077, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError());
    }

    private static final void WakelockPlusApi(StockTradingStopTradeFragment stockTradingStopTradeFragment) {
        int iFlutterError = AiLogConfig.AiLogConfigBuilder.FlutterError();
        IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), -846760416, AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{stockTradingStopTradeFragment}, 846760417, iFlutterError, AiLogConfig.AiLogConfigBuilder.FlutterError());
    }

    private static final Unit WakelockPlusApiCompanion(StockTradingStopTradeFragment stockTradingStopTradeFragment, double d) {
        return (Unit) IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), 322727021, AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{stockTradingStopTradeFragment, Double.valueOf(d)}, -322727014, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError());
    }

    private static /* synthetic */ void WakelockPlusApiCompanion(StockTradingStopTradeFragment stockTradingStopTradeFragment, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 43;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            Messages_gKt(stockTradingStopTradeFragment);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 123;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 60 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtils(StockTradingStopTradeFragment stockTradingStopTradeFragment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            int iFlutterError = AiLogConfig.AiLogConfigBuilder.FlutterError();
            IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), -846760416, AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{stockTradingStopTradeFragment}, 846760417, iFlutterError, AiLogConfig.AiLogConfigBuilder.FlutterError());
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 67;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(StockTradingStopTradeFragment stockTradingStopTradeFragment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            WakelockPlusApiCompanion(stockTradingStopTradeFragment);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 13;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static final /* synthetic */ StockTradingStopTradeViewModel ColorUtils(StockTradingStopTradeFragment stockTradingStopTradeFragment) {
        return (StockTradingStopTradeViewModel) IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), 650406013, AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{stockTradingStopTradeFragment}, -650406007, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError());
    }

    public static final /* synthetic */ String ColorUtils(Date date) {
        return (String) IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), 1327739112, AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{date}, -1327739107, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError());
    }

    public static /* synthetic */ void IsEnabledMessage(StockTradingStopTradeFragment stockTradingStopTradeFragment, View view) {
        int iFlutterError = AiLogConfig.AiLogConfigBuilder.FlutterError();
        IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), -136171397, AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{stockTradingStopTradeFragment, view}, 136171400, iFlutterError, AiLogConfig.AiLogConfigBuilder.FlutterError());
    }

    public static /* synthetic */ Unit IsEnabledMessage(Function0 function0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(function0);
        }
        ColorUtilsCompanion(function0);
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTradingStopTradeFragment stockTradingStopTradeFragment) {
        return (Unit) IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), -321163823, AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{stockTradingStopTradeFragment}, 321163825, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError());
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(StockTradingStopTradeFragment stockTradingStopTradeFragment, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 25;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(stockTradingStopTradeFragment, view);
        int i4 = ToggleMessageCompanion + 87;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 87 / 0;
        }
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingStopTradeFragment stockTradingStopTradeFragment, double d) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            ToggleMessageCompanion(stockTradingStopTradeFragment, d);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(stockTradingStopTradeFragment, d);
        int i3 = WakelockPlusApi + 13;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitToggleMessageCompanion;
    }

    public static /* synthetic */ Unit FlutterError(StockTradingStopTradeFragment stockTradingStopTradeFragment, String str, boolean z) {
        return (Unit) IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), 934999449, AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{stockTradingStopTradeFragment, str, Boolean.valueOf(z)}, -934999445, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError());
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTradingStopTradeFragment stockTradingStopTradeFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stockTradingStopTradeFragment);
        int i4 = WakelockPlusApi + 39;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ void FlutterError(StockTradingStopTradeFragment stockTradingStopTradeFragment, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 45;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(stockTradingStopTradeFragment, view);
        if (i3 != 0) {
            int i4 = 77 / 0;
        }
        int i5 = ToggleMessageCompanion + 27;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 40 / 0;
        }
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingStopTradeFragment stockTradingStopTradeFragment, StopTradeState stopTradeState) {
        return (Unit) IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), -1616494022, AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{stockTradingStopTradeFragment, stopTradeState}, 1616494032, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError());
    }

    public static /* synthetic */ Unit FlutterError(StockTradingStopTradeFragment stockTradingStopTradeFragment, double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 81;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), 322727021, AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{stockTradingStopTradeFragment, Double.valueOf(d)}, -322727014, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError());
        int i4 = ToggleMessageCompanion + 81;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTradingStopTradeFragment stockTradingStopTradeFragment, double d) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(stockTradingStopTradeFragment, d);
        if (i3 != 0) {
            int i4 = 79 / 0;
        }
        int i5 = ToggleMessageCompanion + 71;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 35 / 0;
        }
        return unitToggleMessage;
    }

    public static /* synthetic */ Unit FlutterError(StockTradingStopTradeFragment stockTradingStopTradeFragment, BottomSheetOption bottomSheetOption) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(stockTradingStopTradeFragment, bottomSheetOption);
        int i4 = WakelockPlusApi + 73;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[OrderTimeInForce.values().length];
            try {
                iArr[OrderTimeInForce.DAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrderTimeInForce.GOOD_TILL_CANCEL.ordinal()] = 2;
                int i = ColorUtilsCompanion + 105;
                IsEnabledMessageCompanion = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrderTimeInForce.GOOD_TILL_DATE.ordinal()] = 3;
                int i3 = ColorUtilsCompanion + 35;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                int i5 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTradingStopTradeFragment stockTradingStopTradeFragment, double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApi(stockTradingStopTradeFragment, d);
            throw null;
        }
        Unit unitWakelockPlusApi = WakelockPlusApi(stockTradingStopTradeFragment, d);
        int i3 = WakelockPlusApi + 117;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitWakelockPlusApi;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingStopTradeFragment stockTradingStopTradeFragment, double d) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 57;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Messages_gKt(stockTradingStopTradeFragment, d);
            throw null;
        }
        Unit unitMessages_gKt = Messages_gKt(stockTradingStopTradeFragment, d);
        int i3 = WakelockPlusApi + 79;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 41 / 0;
        }
        return unitMessages_gKt;
    }
}
