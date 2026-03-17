package br.com.xpinc.stock.trading.simpletrading.presentation.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.commonsui.calendar.dialog.CalendarDialogListener;
import br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog;
import br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce;
import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda41;
import br.com.xpinc.stock.trading.simpletrading.R;
import br.com.xpinc.stock.trading.simpletrading.databinding.StockTradingSimpleTradeFragmentBinding;
import br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel;
import br.com.xpinc.stock.trading.simpletrading.presentation.viewmodel.StockTradingSimpleTradeViewModel;
import br.com.xpinc.stock.widget.input.options.model.BottomSheetOption;
import br.com.xpinc.stock.widget.input.price.InputPriceView;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.typography.SomaTextView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001#B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0013\u0010\u001cR\u001b\u0010\u001a\u001a\u00020\u001d8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u0016\u001a\u00020!8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u001f\u0010\""}, d2 = {"Lbr/com/xpinc/stock/trading/simpletrading/presentation/view/StockTradingSimpleTradeFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "Lbr/com/xpinc/stock/commonsui/calendar/dialog/CalendarDialogListener;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "ColorUtils", "", "Lbr/com/xpinc/stock/widget/input/options/model/BottomSheetOption;", "FlutterError", "()Ljava/util/List;", "Ljava/util/Date;", "", "ColorUtilsCompanion", "(Ljava/util/Date;)Ljava/lang/String;", "(Ljava/util/Date;)V", "Lbr/com/xpinc/stock/trading/simpletrading/presentation/viewmodel/StockTradingSimpleTradeViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/trading/simpletrading/presentation/viewmodel/StockTradingSimpleTradeViewModel;", "Lbr/com/xpinc/stock/trading/simpletrading/databinding/StockTradingSimpleTradeFragmentBinding;", "Lbr/com/xpinc/stock/trading/simpletrading/databinding/StockTradingSimpleTradeFragmentBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingSimpleTradeFragment extends BaseMvvmFragment implements CalendarDialogListener {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FragmentViewModelDelegate ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private StockTradingSimpleTradeFragmentBinding FlutterError;
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.property1(new PropertyReference1Impl(StockTradingSimpleTradeFragment.class, "vm", "getVm()Lbr/com/xpinc/stock/trading/simpletrading/presentation/viewmodel/StockTradingSimpleTradeViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i3;
        int i9 = (~(i7 | i8 | (~i2))) | (~(i4 | i3 | i2));
        int i10 = (~(i8 | i2)) | (~(i8 | i4));
        int i11 = (~(i2 | i3)) | i4;
        int i12 = i4 + i3 + i + (1661237432 * i6) + (961048624 * i5);
        int i13 = i12 * i12;
        int i14 = ((119520104 * i4) - 281083904) + ((-1329838950) * i3) + (i9 * 724679527) + (724679527 * i10) + ((-724679527) * i11) + ((-605159424) * i) + ((-1559232512) * i6) + (1553989632 * i5) + (2020540416 * i13);
        int i15 = (i4 * (-2040814728)) + 92927091 + (i3 * (-2040813538)) + (i9 * (-595)) + (i10 * (-595)) + (i11 * 595) + (i * (-2040814133)) + (i6 * (-1614655000)) + (i5 * 500164112) + (i13 * 184877056);
        int i16 = i14 + (i15 * i15 * 1800994816);
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? ColorUtils(objArr) : FlutterError(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr);
    }

    public StockTradingSimpleTradeFragment() {
        final StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment = this;
        this.ColorUtilsCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(StockTradingSimpleTradeViewModel.class), stockTradingSimpleTradeFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.trading.simpletrading.presentation.view.StockTradingSimpleTradeFragment$special$$inlined$appViewModel$1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 31;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return stockTradingSimpleTradeFragment.getFactory();
                }
                int i3 = 67 / 0;
                return stockTradingSimpleTradeFragment.getFactory();
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 23;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessage = IsEnabledMessage();
                int i4 = IsEnabledMessageCompanion + 19;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryIsEnabledMessage;
            }
        });
    }

    static {
        int i = WakelockPlusApiCompanion + 83;
        ToggleMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private final StockTradingSimpleTradeViewModel IsEnabledMessage() {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            fragmentViewModelDelegate = this.ColorUtilsCompanion;
            stockTradingSimpleTradeFragment = this;
            kProperty = ColorUtils[0];
        } else {
            fragmentViewModelDelegate = this.ColorUtilsCompanion;
            stockTradingSimpleTradeFragment = this;
            kProperty = ColorUtils[0];
        }
        StockTradingSimpleTradeViewModel stockTradingSimpleTradeViewModel = (StockTradingSimpleTradeViewModel) fragmentViewModelDelegate.FlutterError(stockTradingSimpleTradeFragment, kProperty);
        int i3 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 56 / 0;
        }
        return stockTradingSimpleTradeViewModel;
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/trading/simpletrading/presentation/view/StockTradingSimpleTradeFragment$Companion;", "", "<init>", "()V", "", "p0", "p1", "p2", "", "p3", "p4", "Lbr/com/xpinc/stock/trading/simpletrading/presentation/view/StockTradingSimpleTradeFragment;", "ColorUtilsCompanion", "(DDDLjava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/simpletrading/presentation/view/StockTradingSimpleTradeFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static StockTradingSimpleTradeFragment ColorUtilsCompanion(double p0, double p1, double p2, String p3, String p4) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p3, "");
            Intrinsics.checkNotNullParameter(p4, "");
            StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment = new StockTradingSimpleTradeFragment();
            Bundle bundle = new Bundle();
            bundle.putDouble(FirebaseAnalytics.Param.QUANTITY, p0);
            bundle.putDouble(FirebaseAnalytics.Param.PRICE, p1);
            bundle.putDouble("multiplier", p2);
            bundle.putString("stock_type", p4);
            bundle.putString("SECURITY_TYPE_STRING", p3);
            stockTradingSimpleTradeFragment.setArguments(bundle);
            int i2 = ColorUtils + 81;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return stockTradingSimpleTradeFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        getLifecycle().addObserver(IsEnabledMessage());
        int i4 = ColorUtilsCompanion + 81;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBindingIsEnabledMessageCompanion = StockTradingSimpleTradeFragmentBinding.IsEnabledMessageCompanion(p0, p1);
        this.FlutterError = stockTradingSimpleTradeFragmentBindingIsEnabledMessageCompanion;
        StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBinding = null;
        if (stockTradingSimpleTradeFragmentBindingIsEnabledMessageCompanion == null) {
            int i4 = IsEnabledMessageCompanion + 119;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingSimpleTradeFragmentBindingIsEnabledMessageCompanion = null;
        }
        stockTradingSimpleTradeFragmentBindingIsEnabledMessageCompanion.setLifecycleOwner(this);
        getLifecycle().addObserver(IsEnabledMessage());
        StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBinding2 = this.FlutterError;
        if (stockTradingSimpleTradeFragmentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            stockTradingSimpleTradeFragmentBinding = stockTradingSimpleTradeFragmentBinding2;
        }
        View root = stockTradingSimpleTradeFragmentBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        ColorUtils();
        int i4 = ColorUtilsCompanion + 121;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment, double d) {
        String strIsEnabledMessageCompanion;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingSimpleTradeFragment, "");
        stockTradingSimpleTradeFragment.IsEnabledMessage().ColorUtils(d);
        stockTradingSimpleTradeFragment.IsEnabledMessage().Messages_gKt();
        if (!Intrinsics.areEqual(stockTradingSimpleTradeFragment.IsEnabledMessage().WakelockPlusApi(), "FUTURE")) {
            int i2 = IsEnabledMessageCompanion + 79;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBinding = stockTradingSimpleTradeFragment.FlutterError;
            if (stockTradingSimpleTradeFragmentBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i4 = ColorUtilsCompanion + 17;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                stockTradingSimpleTradeFragmentBinding = null;
            }
            SomaTextView somaTextView = stockTradingSimpleTradeFragmentBinding.IsEnabledMessage;
            StockTradingSimpleTradeUIModel value = stockTradingSimpleTradeFragment.IsEnabledMessage().ColorUtilsCompanion().getValue();
            if (value == null || (strIsEnabledMessageCompanion = value.estimatedPrice()) == null) {
                strIsEnabledMessageCompanion = KotlinExtensionsKt.IsEnabledMessageCompanion(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
            }
            somaTextView.setText(strIsEnabledMessageCompanion);
        }
        return Unit.INSTANCE;
    }

    private static final Unit IsEnabledMessage(StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment, double d) {
        String strIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingSimpleTradeFragment, "");
        StockTradingSimpleTradeViewModel.FlutterError(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1825622937, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{stockTradingSimpleTradeFragment.IsEnabledMessage(), Double.valueOf(d)}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 1825622938);
        stockTradingSimpleTradeFragment.IsEnabledMessage().Messages_gKt();
        StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBinding = stockTradingSimpleTradeFragment.FlutterError;
        if (stockTradingSimpleTradeFragmentBinding == null) {
            int i4 = IsEnabledMessageCompanion + 33;
            ColorUtilsCompanion = i4 % 128;
            Object obj = null;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingSimpleTradeFragmentBinding = null;
        }
        SomaTextView somaTextView = stockTradingSimpleTradeFragmentBinding.IsEnabledMessage;
        StockTradingSimpleTradeUIModel value = stockTradingSimpleTradeFragment.IsEnabledMessage().ColorUtilsCompanion().getValue();
        if (value == null || (strIsEnabledMessageCompanion = value.estimatedPrice()) == null) {
            strIsEnabledMessageCompanion = KotlinExtensionsKt.IsEnabledMessageCompanion(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
        }
        somaTextView.setText(strIsEnabledMessageCompanion);
        return Unit.INSTANCE;
    }

    private static final Unit ColorUtils(StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment, Side side) {
        int i;
        String string;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(stockTradingSimpleTradeFragment, "");
        StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBinding = stockTradingSimpleTradeFragment.FlutterError;
        if (stockTradingSimpleTradeFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingSimpleTradeFragmentBinding = null;
        }
        InputPriceView inputPriceView = stockTradingSimpleTradeFragmentBinding.ColorUtilsCompanion;
        if (side == null) {
            int i5 = IsEnabledMessageCompanion;
            int i6 = i5 + 89;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            int i8 = i5 + 103;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$0[side.ordinal()];
        }
        if (i == 1) {
            string = stockTradingSimpleTradeFragment.getString(R.string.FlutterError);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            string = stockTradingSimpleTradeFragment.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
        inputPriceView.setHint(string);
        return Unit.INSTANCE;
    }

    private static final Unit IsEnabledMessageCompanion(StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingSimpleTradeFragment, "");
        stockTradingSimpleTradeFragment.IsEnabledMessage().ToggleMessageCompanion();
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit FlutterError(br.com.xpinc.stock.trading.simpletrading.presentation.view.StockTradingSimpleTradeFragment r13, br.com.xpinc.stock.widget.input.options.model.BottomSheetOption r14) {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.simpletrading.presentation.view.StockTradingSimpleTradeFragment.FlutterError(br.com.xpinc.stock.trading.simpletrading.presentation.view.StockTradingSimpleTradeFragment, br.com.xpinc.stock.widget.input.options.model.BottomSheetOption):kotlin.Unit");
    }

    private static final void IsEnabledMessage(StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTradingSimpleTradeFragment, "");
            XPCalendarDialog xPCalendarDialogIsEnabledMessage = stockTradingSimpleTradeFragment.IsEnabledMessage().IsEnabledMessage();
            FragmentManager childFragmentManager = stockTradingSimpleTradeFragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "");
            xPCalendarDialogIsEnabledMessage.IsEnabledMessageCompanion(childFragmentManager);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingSimpleTradeFragment, "");
        XPCalendarDialog xPCalendarDialogIsEnabledMessage2 = stockTradingSimpleTradeFragment.IsEnabledMessage().IsEnabledMessage();
        FragmentManager childFragmentManager2 = stockTradingSimpleTradeFragment.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager2, "");
        xPCalendarDialogIsEnabledMessage2.IsEnabledMessageCompanion(childFragmentManager2);
        int i3 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 80 / 0;
        }
    }

    private final void ColorUtils() {
        String strIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBinding = this.FlutterError;
        StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBinding2 = null;
        if (stockTradingSimpleTradeFragmentBinding == null) {
            int i5 = i3 + 65;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingSimpleTradeFragmentBinding = null;
        }
        stockTradingSimpleTradeFragmentBinding.WakelockPlusApiCompanion.setStepValue(IsEnabledMessage().IsEnabledMessageCompanion());
        StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBinding3 = this.FlutterError;
        if (stockTradingSimpleTradeFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingSimpleTradeFragmentBinding3 = null;
        }
        stockTradingSimpleTradeFragmentBinding3.WakelockPlusApiCompanion.setMinimumValue(IsEnabledMessage().IsEnabledMessageCompanion());
        StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBinding4 = this.FlutterError;
        if (stockTradingSimpleTradeFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingSimpleTradeFragmentBinding4 = null;
        }
        stockTradingSimpleTradeFragmentBinding4.WakelockPlusApiCompanion.setOnUpdateValue(new Function1() { // from class: br.com.xpinc.stock.trading.simpletrading.presentation.view.StockTradingSimpleTradeFragment$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = FlutterError + 119;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 != 0) {
                    Object[] objArr = {this.ColorUtilsCompanion, Double.valueOf(((Double) obj).doubleValue())};
                    return (Unit) StockTradingSimpleTradeFragment.IsEnabledMessage(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), objArr, -1035436551, 1035436553, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion());
                }
                Object[] objArr2 = {this.ColorUtilsCompanion, Double.valueOf(((Double) obj).doubleValue())};
                int i8 = 81 / 0;
                return (Unit) StockTradingSimpleTradeFragment.IsEnabledMessage(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), objArr2, -1035436551, 1035436553, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion());
            }
        });
        StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBinding5 = this.FlutterError;
        if (stockTradingSimpleTradeFragmentBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingSimpleTradeFragmentBinding5 = null;
        }
        stockTradingSimpleTradeFragmentBinding5.ColorUtilsCompanion.setCurrentValue(((Double) StockTradingSimpleTradeViewModel.FlutterError(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1507082664, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{IsEnabledMessage()}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 1507082664)).doubleValue());
        StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBinding6 = this.FlutterError;
        if (stockTradingSimpleTradeFragmentBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingSimpleTradeFragmentBinding6 = null;
        }
        stockTradingSimpleTradeFragmentBinding6.ColorUtilsCompanion.setOnUpdateValue(new Function1() { // from class: br.com.xpinc.stock.trading.simpletrading.presentation.view.StockTradingSimpleTradeFragment$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 43;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                Unit unitColorUtils = StockTradingSimpleTradeFragment.ColorUtils(this.IsEnabledMessageCompanion, ((Double) obj).doubleValue());
                int i9 = ColorUtilsCompanion + 83;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
                return unitColorUtils;
            }
        });
        IsEnabledMessage().ColorUtils().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.trading.simpletrading.presentation.view.StockTradingSimpleTradeFragment$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = FlutterError + 81;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                Unit unitFlutterError = StockTradingSimpleTradeFragment.FlutterError(this.IsEnabledMessage, (Side) obj);
                int i9 = FlutterError + 75;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
                return unitFlutterError;
            }
        }));
        if (Intrinsics.areEqual(IsEnabledMessage().WakelockPlusApi(), "FUTURE")) {
            StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBinding7 = this.FlutterError;
            if (stockTradingSimpleTradeFragmentBinding7 == null) {
                int i6 = ColorUtilsCompanion + 83;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingSimpleTradeFragmentBinding7 = null;
            }
            stockTradingSimpleTradeFragmentBinding7.ColorUtilsCompanion.setPrefix("");
            StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBinding8 = this.FlutterError;
            if (stockTradingSimpleTradeFragmentBinding8 == null) {
                int i8 = ColorUtilsCompanion + 55;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingSimpleTradeFragmentBinding8 = null;
            }
            SomaTextView somaTextView = stockTradingSimpleTradeFragmentBinding8.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBinding9 = this.FlutterError;
            if (stockTradingSimpleTradeFragmentBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingSimpleTradeFragmentBinding9 = null;
            }
            SomaTextView somaTextView2 = stockTradingSimpleTradeFragmentBinding9.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
            ExtentionsKt.FlutterError(somaTextView2);
        } else {
            StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBinding10 = this.FlutterError;
            if (stockTradingSimpleTradeFragmentBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingSimpleTradeFragmentBinding10 = null;
            }
            stockTradingSimpleTradeFragmentBinding10.ColorUtilsCompanion.setPrefix("R$ ");
            StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBinding11 = this.FlutterError;
            if (stockTradingSimpleTradeFragmentBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingSimpleTradeFragmentBinding11 = null;
            }
            SomaTextView somaTextView3 = stockTradingSimpleTradeFragmentBinding11.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(somaTextView3, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView3}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBinding12 = this.FlutterError;
            if (stockTradingSimpleTradeFragmentBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i9 = ColorUtilsCompanion + 57;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                stockTradingSimpleTradeFragmentBinding12 = null;
            }
            SomaTextView somaTextView4 = stockTradingSimpleTradeFragmentBinding12.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView4, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView4}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBinding13 = this.FlutterError;
            if (stockTradingSimpleTradeFragmentBinding13 == null) {
                int i11 = ColorUtilsCompanion + 29;
                IsEnabledMessageCompanion = i11 % 128;
                if (i11 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    stockTradingSimpleTradeFragmentBinding2.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingSimpleTradeFragmentBinding13 = null;
            }
            SomaTextView somaTextView5 = stockTradingSimpleTradeFragmentBinding13.IsEnabledMessage;
            StockTradingSimpleTradeUIModel value = IsEnabledMessage().ColorUtilsCompanion().getValue();
            if (value == null || (strIsEnabledMessageCompanion = value.estimatedPrice()) == null) {
                strIsEnabledMessageCompanion = KotlinExtensionsKt.IsEnabledMessageCompanion(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
            }
            somaTextView5.setText(strIsEnabledMessageCompanion);
        }
        StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBinding14 = this.FlutterError;
        if (stockTradingSimpleTradeFragmentBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingSimpleTradeFragmentBinding14 = null;
        }
        stockTradingSimpleTradeFragmentBinding14.Messages_gKt.setOptions(FlutterError());
        StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBinding15 = this.FlutterError;
        if (stockTradingSimpleTradeFragmentBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingSimpleTradeFragmentBinding15 = null;
        }
        stockTradingSimpleTradeFragmentBinding15.Messages_gKt.setOnShowDialog(new Function0() { // from class: br.com.xpinc.stock.trading.simpletrading.presentation.view.StockTradingSimpleTradeFragment$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i12 = 2 % 2;
                int i13 = IsEnabledMessage + 59;
                FlutterError = i13 % 128;
                int i14 = i13 % 2;
                Object[] objArr = {this.ColorUtilsCompanion};
                Unit unit = (Unit) StockTradingSimpleTradeFragment.IsEnabledMessage(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), objArr, 981682565, -981682564, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion());
                int i15 = IsEnabledMessage + 69;
                FlutterError = i15 % 128;
                if (i15 % 2 != 0) {
                    return unit;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBinding16 = this.FlutterError;
        if (stockTradingSimpleTradeFragmentBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingSimpleTradeFragmentBinding16 = null;
        }
        stockTradingSimpleTradeFragmentBinding16.Messages_gKt.setOnOptionSelected(new Function1() { // from class: br.com.xpinc.stock.trading.simpletrading.presentation.view.StockTradingSimpleTradeFragment$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i12 = 2 % 2;
                int i13 = ColorUtils + 23;
                FlutterError = i13 % 128;
                int i14 = i13 % 2;
                Object[] objArr = {this.ColorUtilsCompanion, (BottomSheetOption) obj};
                Unit unit = (Unit) StockTradingSimpleTradeFragment.IsEnabledMessage(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), objArr, 1614243981, -1614243981, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion());
                int i15 = ColorUtils + 113;
                FlutterError = i15 % 128;
                int i16 = i15 % 2;
                return unit;
            }
        });
        StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBinding17 = this.FlutterError;
        if (stockTradingSimpleTradeFragmentBinding17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            stockTradingSimpleTradeFragmentBinding2 = stockTradingSimpleTradeFragmentBinding17;
        }
        stockTradingSimpleTradeFragmentBinding2.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.trading.simpletrading.presentation.view.StockTradingSimpleTradeFragment$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i12 = 2 % 2;
                int i13 = IsEnabledMessageCompanion + 87;
                IsEnabledMessage = i13 % 128;
                int i14 = i13 % 2;
                StockTradingSimpleTradeFragment.IsEnabledMessage(this.ColorUtils, view);
                int i15 = IsEnabledMessageCompanion + 9;
                IsEnabledMessage = i15 % 128;
                if (i15 % 2 == 0) {
                    int i16 = 69 / 0;
                }
            }
        });
        IsEnabledMessage().IsEnabledMessage().IsEnabledMessageCompanion(this);
    }

    private final List<BottomSheetOption> FlutterError() {
        int i = 2 % 2;
        String string = OrderTimeInForce.DAY.toString();
        String string2 = getResources().getString(R.string.WakelockPlusApi);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String string3 = getResources().getString(R.string.ArtificialStackFrames);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        BottomSheetOption bottomSheetOption = new BottomSheetOption(string2, string3, string, null, true, null, null, 104, null);
        String string4 = OrderTimeInForce.GOOD_TILL_DATE.toString();
        String string5 = getResources().getString(R.string.ToggleMessage);
        Intrinsics.checkNotNullExpressionValue(string5, "");
        String string6 = getResources().getString(R.string.WakelockPlusApiCompanion);
        Intrinsics.checkNotNullExpressionValue(string6, "");
        BottomSheetOption bottomSheetOption2 = new BottomSheetOption(string5, string6, string4, null, false, null, null, 120, null);
        String string7 = OrderTimeInForce.FILL_OR_KILL.toString();
        String string8 = getResources().getString(R.string.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(string8, "");
        String string9 = getResources().getString(R.string.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string9, "");
        BottomSheetOption bottomSheetOption3 = new BottomSheetOption(string8, string9, string7, null, false, null, null, 120, null);
        String string10 = OrderTimeInForce.IMEDIATE_OR_CANCEL.toString();
        String string11 = getResources().getString(R.string.ToggleMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string11, "");
        String string12 = getResources().getString(R.string.Messages_gKt);
        Intrinsics.checkNotNullExpressionValue(string12, "");
        BottomSheetOption bottomSheetOption4 = new BottomSheetOption(string11, string12, string10, null, false, null, null, 120, null);
        String string13 = OrderTimeInForce.GOOD_TILL_CANCEL.toString();
        String string14 = getResources().getString(R.string.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(string14, "");
        String string15 = getResources().getString(R.string.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(string15, "");
        List<BottomSheetOption> listListOf = CollectionsKt.listOf((Object[]) new BottomSheetOption[]{bottomSheetOption, bottomSheetOption2, bottomSheetOption3, bottomSheetOption4, new BottomSheetOption(string14, string15, string13, null, false, null, null, 120, null)});
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return listListOf;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Date date = (Date) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(date, "");
        String str = new SimpleDateFormat("dd/MM/yyyy", new Locale(DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT, "BR")).format(date);
        Intrinsics.checkNotNullExpressionValue(str, "");
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.commonsui.calendar.dialog.CalendarDialogListener
    public final void ColorUtils(Date p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBinding = this.FlutterError;
        if (stockTradingSimpleTradeFragmentBinding == null) {
            int i4 = IsEnabledMessageCompanion + 117;
            ColorUtilsCompanion = i4 % 128;
            Object obj = null;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingSimpleTradeFragmentBinding = null;
        }
        stockTradingSimpleTradeFragmentBinding.ColorUtils.setText((String) IsEnabledMessage(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new Object[]{p0}, -1631927609, 1631927612, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion()));
        IsEnabledMessage().IsEnabledMessage(p0);
        IsEnabledMessage().Messages_gKt();
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment = (StockTradingSimpleTradeFragment) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stockTradingSimpleTradeFragment, dDoubleValue);
        int i4 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitFlutterError;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment = (StockTradingSimpleTradeFragment) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(stockTradingSimpleTradeFragment);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockTradingSimpleTradeFragment);
        int i3 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 87 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment = (StockTradingSimpleTradeFragment) objArr[0];
        BottomSheetOption bottomSheetOption = (BottomSheetOption) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stockTradingSimpleTradeFragment, bottomSheetOption);
        int i4 = ColorUtilsCompanion + 125;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String ColorUtilsCompanion(Date p0) {
        Object[] objArr = {p0};
        return (String) IsEnabledMessage(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), objArr, -1631927609, 1631927612, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion());
    }

    private static /* synthetic */ void ColorUtilsCompanion(StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessage(stockTradingSimpleTradeFragment);
                Callback.onClick_exit();
                int i4 = 25 / 0;
            } else {
                IsEnabledMessage(stockTradingSimpleTradeFragment);
                Callback.onClick_exit();
            }
            int i5 = ColorUtilsCompanion + 35;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment, BottomSheetOption bottomSheetOption) {
        Object[] objArr = {stockTradingSimpleTradeFragment, bottomSheetOption};
        return (Unit) IsEnabledMessage(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), objArr, 1614243981, -1614243981, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ void IsEnabledMessage(StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(stockTradingSimpleTradeFragment, view);
        int i4 = ColorUtilsCompanion + 39;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 73 / 0;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment) {
        Object[] objArr = {stockTradingSimpleTradeFragment};
        return (Unit) IsEnabledMessage(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), objArr, 981682565, -981682564, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment, double d) {
        Object[] objArr = {stockTradingSimpleTradeFragment, Double.valueOf(d)};
        return (Unit) IsEnabledMessage(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), objArr, -1035436551, 1035436553, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion());
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[Side.values().length];
            try {
                iArr[Side.BUY.ordinal()] = 1;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Side.SELL.ordinal()] = 2;
                int i = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[OrderTimeInForce.values().length];
            try {
                iArr2[OrderTimeInForce.DAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[OrderTimeInForce.GOOD_TILL_CANCEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[OrderTimeInForce.IMEDIATE_OR_CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[OrderTimeInForce.FILL_OR_KILL.ordinal()] = 4;
                int i2 = ColorUtilsCompanion + 15;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 2 % 2;
                }
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[OrderTimeInForce.GOOD_TILL_DATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int i4 = IsEnabledMessageCompanion + 45;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public static /* synthetic */ Unit FlutterError(StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment, Side side) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(stockTradingSimpleTradeFragment, side);
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment, double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(stockTradingSimpleTradeFragment, d);
        int i4 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }
}
