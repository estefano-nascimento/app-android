package br.com.xpinc.trading.orderdetail.presentation.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.view.ViewModelProvider;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.stock.R;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda41;
import br.com.xpinc.stock.widget.input.price.InputPriceView;
import br.com.xpinc.stock.widget.input.stepper.InputStepperView;
import br.com.xpinc.stock.widget.statuschip.StatusChipView;
import br.com.xpinc.trading.orderdetail.R;
import br.com.xpinc.trading.orderdetail.databinding.StockTradingOrderEditFragmentBinding;
import br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel;
import br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingEditOrderState;
import br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingEditOrderViewModel;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.alerts.SomaAlert;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KProperty;
import x.u;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J!\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0003J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0003J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001c\u001a\u00020\u00198GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010\u001a\u001a\u00020\u001e8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u001f\u001a\u0004\b\u0017\u0010 R\u0018\u0010\u0017\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\"R\u0014\u0010\u0014\u001a\u00020!8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010#"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/view/StockTradingEditOrderFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onDestroyView", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "ToggleMessageCompanion", "IsEnabledMessage", "", "FlutterError", "()Ljava/lang/String;", "Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "ColorUtils", "(Ljava/lang/String;Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;)V", "Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingOrderDetailViewModel;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "ColorUtilsCompanion", "()Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingOrderDetailViewModel;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingEditOrderViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingEditOrderViewModel;", "Lbr/com/xpinc/trading/orderdetail/databinding/StockTradingOrderEditFragmentBinding;", "Lbr/com/xpinc/trading/orderdetail/databinding/StockTradingOrderEditFragmentBinding;", "()Lbr/com/xpinc/trading/orderdetail/databinding/StockTradingOrderEditFragmentBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingEditOrderFragment extends BaseMvvmFragment {
    private static int ColorUtils = 0;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private StockTradingOrderEditFragmentBinding ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FragmentViewModelDelegate IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate ColorUtilsCompanion;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage = {Reflection.property1(new PropertyReference1Impl(StockTradingEditOrderFragment.class, "baseViewModel", "getBaseViewModel()Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingOrderDetailViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(StockTradingEditOrderFragment.class, "viewModel", "getViewModel()Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingEditOrderViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static /* synthetic */ Object FlutterError(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~(i7 | i2);
        int i9 = ~i5;
        int i10 = ~i2;
        int i11 = i8 | (~(i9 | i10 | i4));
        int i12 = (~(i2 | i9 | i4)) | (~(i10 | i7));
        int i13 = ~(i7 | i9);
        int i14 = i5 + i4 + i + (563899752 * i6) + (667302295 * i3);
        int i15 = i14 * i14;
        int i16 = ((i5 * 1426164010) - 416808960) + (1426164010 * i4) + (i11 * 480671447) + (i12 * 480671447) + (480671447 * i13) + (1906835456 * i) + ((-1270874112) * i6) + (1914175488 * i3) + ((-1995833344) * i15);
        int i17 = (i5 * (-901935710)) + 144807674 + (i4 * (-901935710)) + (i11 * 171) + (i12 * 171) + (i13 * 171) + (i * (-901935539)) + (i6 * 42244168) + (i3 * (-913566613)) + (i15 * (-1006501888));
        int i18 = i16 + (i17 * i17 * (-1006239744));
        if (i18 == 1) {
            return FlutterError(objArr);
        }
        if (i18 == 2) {
            return ColorUtils(objArr);
        }
        if (i18 == 3) {
            return ColorUtilsCompanion(objArr);
        }
        StockTradingEditOrderFragment stockTradingEditOrderFragment = (StockTradingEditOrderFragment) objArr[0];
        int i19 = 2 % 2;
        int i20 = ToggleMessage + 49;
        ColorUtils = i20 % 128;
        int i21 = i20 % 2;
        StockTradingOrderEditFragmentBinding stockTradingOrderEditFragmentBinding = stockTradingEditOrderFragment.ColorUtils;
        Intrinsics.checkNotNull(stockTradingOrderEditFragmentBinding);
        int i22 = ToggleMessage + 81;
        ColorUtils = i22 % 128;
        int i23 = i22 % 2;
        return stockTradingOrderEditFragmentBinding;
    }

    public StockTradingEditOrderFragment() {
        final StockTradingEditOrderFragment stockTradingEditOrderFragment = this;
        this.ColorUtilsCompanion = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(StockTradingOrderDetailViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.trading.orderdetail.presentation.view.StockTradingEditOrderFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 83;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryIsEnabledMessage = IsEnabledMessage();
                int i4 = ColorUtils + 43;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return factoryIsEnabledMessage;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private ViewModelProvider.Factory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 59;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    stockTradingEditOrderFragment.requireBaseActivity().getVmFactory();
                    throw null;
                }
                DaggerViewModelFactory vmFactory = stockTradingEditOrderFragment.requireBaseActivity().getVmFactory();
                int i3 = ColorUtilsCompanion + 91;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return vmFactory;
            }
        });
        this.IsEnabledMessageCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(StockTradingEditOrderViewModel.class), stockTradingEditOrderFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.trading.orderdetail.presentation.view.StockTradingEditOrderFragment$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                DaggerViewModelFactory factory;
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 7;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    factory = stockTradingEditOrderFragment.getFactory();
                    int i3 = 82 / 0;
                } else {
                    factory = stockTradingEditOrderFragment.getFactory();
                }
                int i4 = ColorUtils + 37;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 43;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    return IsEnabledMessageCompanion();
                }
                IsEnabledMessageCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    static {
        int i = Messages_gKt + 115;
        ToggleMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 24 / 0;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockTradingEditOrderFragment stockTradingEditOrderFragment = (StockTradingEditOrderFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel = (StockTradingOrderDetailViewModel) stockTradingEditOrderFragment.ColorUtilsCompanion.IsEnabledMessage(stockTradingEditOrderFragment, IsEnabledMessage[0]);
        int i4 = ColorUtils + 73;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingOrderDetailViewModel;
    }

    private StockTradingEditOrderViewModel ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTradingEditOrderViewModel stockTradingEditOrderViewModel = (StockTradingEditOrderViewModel) this.IsEnabledMessageCompanion.FlutterError(this, IsEnabledMessage[1]);
        int i4 = ToggleMessage + 53;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingEditOrderViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onCreateView(p0, p1, p2);
        StockTradingOrderEditFragmentBinding stockTradingOrderEditFragmentBindingIsEnabledMessage = StockTradingOrderEditFragmentBinding.IsEnabledMessage(p0, p1);
        this.ColorUtils = stockTradingOrderEditFragmentBindingIsEnabledMessage;
        NestedScrollView nestedScrollViewColorUtils = stockTradingOrderEditFragmentBindingIsEnabledMessage != null ? stockTradingOrderEditFragmentBindingIsEnabledMessage.ColorUtils() : null;
        int i4 = ToggleMessage + 115;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 6 / 0;
        }
        return nestedScrollViewColorUtils;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.ColorUtils = null;
        if (i3 != 0) {
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        ToggleMessageCompanion();
        IsEnabledMessage();
        ColorUtils().WakelockPlusApiCompanion();
        int i4 = ColorUtils + 55;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 72 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockTradingEditOrderFragment stockTradingEditOrderFragment = (StockTradingEditOrderFragment) objArr[0];
        StockTradingOrderEditFragmentBinding stockTradingOrderEditFragmentBinding = (StockTradingOrderEditFragmentBinding) objArr[1];
        double dDoubleValue = ((Number) objArr[2]).doubleValue();
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTradingEditOrderFragment, "");
            Intrinsics.checkNotNullParameter(stockTradingOrderEditFragmentBinding, "");
            stockTradingEditOrderFragment.ColorUtils().FlutterError(dDoubleValue);
            stockTradingOrderEditFragmentBinding.FlutterError.setText(stockTradingEditOrderFragment.FlutterError());
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTradingEditOrderFragment, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderEditFragmentBinding, "");
        stockTradingEditOrderFragment.ColorUtils().FlutterError(dDoubleValue);
        stockTradingOrderEditFragmentBinding.FlutterError.setText(stockTradingEditOrderFragment.FlutterError());
        int i3 = 88 / 0;
        return Unit.INSTANCE;
    }

    private static final Unit ColorUtils(StockTradingEditOrderFragment stockTradingEditOrderFragment, StockTradingOrderEditFragmentBinding stockTradingOrderEditFragmentBinding, double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingEditOrderFragment, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderEditFragmentBinding, "");
        stockTradingEditOrderFragment.ColorUtils().IsEnabledMessageCompanion(d);
        stockTradingOrderEditFragmentBinding.FlutterError.setText(stockTradingEditOrderFragment.FlutterError());
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 35;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessageCompanion(StockTradingEditOrderFragment stockTradingEditOrderFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingEditOrderFragment, "");
        stockTradingEditOrderFragment.ColorUtils().ColorUtilsCompanion();
        stockTradingEditOrderFragment.ColorUtils().FlutterError();
        int i4 = ColorUtils + 11;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 71 / 0;
        }
    }

    private void ToggleMessageCompanion() {
        int i = 2 % 2;
        final StockTradingOrderEditFragmentBinding stockTradingOrderEditFragmentBinding = (StockTradingOrderEditFragmentBinding) FlutterError(new Object[]{this}, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -1754160821, 1754160821, u.IsEnabledMessageCompanion());
        StatusChipView statusChipView = stockTradingOrderEditFragmentBinding.WakelockPlusApiCompanion;
        statusChipView.setStatusColor(Integer.valueOf(ColorUtils().IsEnabledMessageCompanion().getStatusColor()));
        statusChipView.setStatusText(ColorUtils().IsEnabledMessageCompanion().getStatusDescription());
        InputPriceView inputPriceView = stockTradingOrderEditFragmentBinding.ColorUtils;
        inputPriceView.setCurrentValue(ColorUtils().IsEnabledMessageCompanion().getSentPrice());
        inputPriceView.setOnUpdateValue(new Function1() { // from class: br.com.xpinc.trading.orderdetail.presentation.view.StockTradingEditOrderFragment$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 3;
                ColorUtilsCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    StockTradingEditOrderFragment.ColorUtilsCompanion(this.ColorUtils, stockTradingOrderEditFragmentBinding, ((Double) obj).doubleValue());
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtilsCompanion = StockTradingEditOrderFragment.ColorUtilsCompanion(this.ColorUtils, stockTradingOrderEditFragmentBinding, ((Double) obj).doubleValue());
                int i4 = ColorUtilsCompanion + 81;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        });
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getString(R.string.WakelockPlusApiCompanioncodec2);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String lowerCase = ColorUtils().IsEnabledMessageCompanion().getSideText().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        String str = String.format(string, Arrays.copyOf(new Object[]{lowerCase}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        inputPriceView.setHint(str);
        InputStepperView inputStepperView = stockTradingOrderEditFragmentBinding.IsEnabledMessage;
        inputStepperView.setStepValue(((Double) StockTradingOrderDetailViewModel.ColorUtils(R.drawable.ColorUtils(), new Object[]{(StockTradingOrderDetailViewModel) FlutterError(new Object[]{this}, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), 1690177272, -1690177271, u.IsEnabledMessageCompanion())}, -1666317812, R.drawable.ColorUtils(), 1666317812, R.drawable.ColorUtils(), R.drawable.ColorUtils())).doubleValue());
        inputStepperView.setMinimumValue(((Double) StockTradingOrderDetailViewModel.ColorUtils(R.drawable.ColorUtils(), new Object[]{(StockTradingOrderDetailViewModel) FlutterError(new Object[]{this}, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), 1690177272, -1690177271, u.IsEnabledMessageCompanion())}, -1666317812, R.drawable.ColorUtils(), 1666317812, R.drawable.ColorUtils(), R.drawable.ColorUtils())).doubleValue());
        inputStepperView.setCurrentValue(ColorUtils().IsEnabledMessageCompanion().getSentQuantity());
        inputStepperView.setOnUpdateValue(new Function1() { // from class: br.com.xpinc.trading.orderdetail.presentation.view.StockTradingEditOrderFragment$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 69;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StockTradingEditOrderFragment.IsEnabledMessageCompanion(this.ColorUtils, stockTradingOrderEditFragmentBinding, ((Double) obj).doubleValue());
                int i5 = IsEnabledMessage + 15;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        });
        stockTradingOrderEditFragmentBinding.ToggleMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.trading.orderdetail.presentation.view.StockTradingEditOrderFragment$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 87;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    StockTradingEditOrderFragment.IsEnabledMessage(this.ColorUtils, view);
                    int i4 = 6 / 0;
                } else {
                    StockTradingEditOrderFragment.IsEnabledMessage(this.ColorUtils, view);
                }
                int i5 = IsEnabledMessageCompanion + 69;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 83 / 0;
                }
            }
        });
        stockTradingOrderEditFragmentBinding.Messages_gKt.setText(ColorUtils().IsEnabledMessageCompanion().getSideText());
        stockTradingOrderEditFragmentBinding.FlutterError.setText(FlutterError());
        Quote value = ((StockTradingOrderDetailViewModel) FlutterError(new Object[]{this}, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), 1690177272, -1690177271, u.IsEnabledMessageCompanion())).ColorUtilsCompanion().getValue();
        if (value != null) {
            int i2 = ColorUtils + 71;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0 ? value.isFuture() : !value.isFuture()) {
                stockTradingOrderEditFragmentBinding.ColorUtils.setPrefix("");
                return;
            }
        }
        stockTradingOrderEditFragmentBinding.ColorUtils.setPrefix("R$ ");
        int i3 = ToggleMessage + 33;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void IsEnabledMessage() {
        int i = 2 % 2;
        ColorUtils().IsEnabledMessage().observe(getViewLifecycleOwner(), new StockTradingEditOrderFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.trading.orderdetail.presentation.view.StockTradingEditOrderFragment$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 27;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockTradingEditOrderFragment.IsEnabledMessage(this.ColorUtils, (StockTradingEditOrderState) obj);
                int i5 = IsEnabledMessageCompanion + 95;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        }));
        int i2 = ColorUtils + 85;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 54 / 0;
        }
    }

    private static final Unit IsEnabledMessageCompanion(final StockTradingEditOrderFragment stockTradingEditOrderFragment, StockTradingEditOrderState stockTradingEditOrderState) {
        Object objFlutterError;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingEditOrderFragment, "");
        if (Intrinsics.areEqual(stockTradingEditOrderState, StockTradingEditOrderState.Success.INSTANCE)) {
            ((StockTradingOrderEditFragmentBinding) FlutterError(new Object[]{stockTradingEditOrderFragment}, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -1754160821, 1754160821, u.IsEnabledMessageCompanion())).ToggleMessageCompanion.setLoading(false);
            ((StockTradingOrderEditFragmentBinding) FlutterError(new Object[]{stockTradingEditOrderFragment}, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -1754160821, 1754160821, u.IsEnabledMessageCompanion())).ToggleMessageCompanion.setEnabled(false);
            String string = stockTradingEditOrderFragment.getString(br.com.xpinc.trading.orderdetail.R.string.IsEnabledMessageCompanion);
            Intrinsics.checkNotNullExpressionValue(string, "");
            stockTradingEditOrderFragment.ColorUtils(string, SomaAlert.Mode.Type.IsEnabledMessageCompanion);
            StockTradingEditOrderViewModel.IsEnabledMessageCompanion(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), 1705337588, -1705337588, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new Object[]{stockTradingEditOrderFragment.ColorUtils(), true});
            KotlinExtensionsKt.FlutterError(stockTradingEditOrderFragment, 4000L, new Function0() { // from class: br.com.xpinc.trading.orderdetail.presentation.view.StockTradingEditOrderFragment$$ExternalSyntheticLambda3
                private static int FlutterError = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 19;
                    IsEnabledMessageCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        StockTradingEditOrderFragment.IsEnabledMessage(this.ColorUtils);
                        throw null;
                    }
                    Unit unitIsEnabledMessage = StockTradingEditOrderFragment.IsEnabledMessage(this.ColorUtils);
                    int i4 = IsEnabledMessageCompanion + 47;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    return unitIsEnabledMessage;
                }
            });
        } else if (!(!Intrinsics.areEqual(stockTradingEditOrderState, StockTradingEditOrderState.Error.INSTANCE))) {
            int i2 = ToggleMessage + 103;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            ((StockTradingOrderEditFragmentBinding) FlutterError(new Object[]{stockTradingEditOrderFragment}, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -1754160821, 1754160821, u.IsEnabledMessageCompanion())).ToggleMessageCompanion.setLoading(false);
            String string2 = stockTradingEditOrderFragment.getString(br.com.xpinc.trading.orderdetail.R.string.FlutterError);
            Intrinsics.checkNotNullExpressionValue(string2, "");
            stockTradingEditOrderFragment.ColorUtils(string2, SomaAlert.Mode.Type.ColorUtilsCompanion);
            StockTradingEditOrderViewModel.IsEnabledMessageCompanion(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), 1705337588, -1705337588, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new Object[]{stockTradingEditOrderFragment.ColorUtils(), false});
        } else {
            if (!Intrinsics.areEqual(stockTradingEditOrderState, StockTradingEditOrderState.Loading.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            int i4 = ColorUtils + 97;
            ToggleMessage = i4 % 128;
            if (i4 % 2 == 0) {
                objFlutterError = FlutterError(new Object[]{stockTradingEditOrderFragment}, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -1754160821, 1754160821, u.IsEnabledMessageCompanion());
            } else {
                objFlutterError = FlutterError(new Object[]{stockTradingEditOrderFragment}, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -1754160821, 1754160821, u.IsEnabledMessageCompanion());
            }
            ((StockTradingOrderEditFragmentBinding) objFlutterError).ToggleMessageCompanion.setLoading(true);
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockTradingEditOrderFragment stockTradingEditOrderFragment = (StockTradingEditOrderFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingEditOrderFragment, "");
            ((StockTradingOrderDetailViewModel) FlutterError(new Object[]{stockTradingEditOrderFragment}, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), 1690177272, -1690177271, u.IsEnabledMessageCompanion())).FlutterError();
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingEditOrderFragment, "");
        ((StockTradingOrderDetailViewModel) FlutterError(new Object[]{stockTradingEditOrderFragment}, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), 1690177272, -1690177271, u.IsEnabledMessageCompanion())).FlutterError();
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessage + 73;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private String FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ((StockTradingOrderDetailViewModel) FlutterError(new Object[]{this}, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), 1690177272, -1690177271, u.IsEnabledMessageCompanion())).ColorUtilsCompanion().getValue();
            throw null;
        }
        Quote value = ((StockTradingOrderDetailViewModel) FlutterError(new Object[]{this}, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), 1690177272, -1690177271, u.IsEnabledMessageCompanion())).ColorUtilsCompanion().getValue();
        if (value != null) {
            int i3 = ToggleMessage + 109;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0 ? value.isFuture() : value.isFuture()) {
                Object[] objArr = {Double.valueOf(((Double) StockTradingEditOrderViewModel.IsEnabledMessageCompanion(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), -909493765, 909493768, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new Object[]{ColorUtils()})).doubleValue())};
                String str = (String) KotlinExtensionsKt.ColorUtils(-318092115, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 318092121, objArr, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
                int i4 = ToggleMessage + 85;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return str;
            }
        }
        return KotlinExtensionsKt.IsEnabledMessageCompanion(Double.valueOf(((Double) StockTradingEditOrderViewModel.IsEnabledMessageCompanion(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), -909493765, 909493768, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new Object[]{ColorUtils()})).doubleValue()));
    }

    private final void ColorUtils(String p0, SomaAlert.Mode.Type p1) {
        SomaAlert.Gravity.Type type;
        FragmentActivity fragmentActivity;
        FrameLayout frameLayout;
        long j;
        boolean z;
        int i;
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 91;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            SomaAlert.Companion companion = SomaAlert.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
            type = SomaAlert.Gravity.Type.ColorUtils;
            fragmentActivity = fragmentActivityRequireActivity;
            frameLayout = null;
            j = 4000;
            z = true;
            i = 74;
        } else {
            SomaAlert.Companion companion2 = SomaAlert.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "");
            type = SomaAlert.Gravity.Type.ColorUtils;
            fragmentActivity = fragmentActivityRequireActivity2;
            frameLayout = null;
            j = 4000;
            z = false;
            i = 66;
        }
        SomaAlert.Companion.IsEnabledMessage(fragmentActivity, frameLayout, p0, p1, type, j, z, i).show();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/view/StockTradingEditOrderFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private StockTradingOrderDetailViewModel ColorUtilsCompanion() {
        return (StockTradingOrderDetailViewModel) FlutterError(new Object[]{this}, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), 1690177272, -1690177271, u.IsEnabledMessageCompanion());
    }

    private static final Unit FlutterError(StockTradingEditOrderFragment stockTradingEditOrderFragment, StockTradingOrderEditFragmentBinding stockTradingOrderEditFragmentBinding, double d) {
        return (Unit) FlutterError(new Object[]{stockTradingEditOrderFragment, stockTradingOrderEditFragmentBinding, Double.valueOf(d)}, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -2129804323, 2129804325, u.IsEnabledMessageCompanion());
    }

    private static final Unit ColorUtils(StockTradingEditOrderFragment stockTradingEditOrderFragment) {
        return (Unit) FlutterError(new Object[]{stockTradingEditOrderFragment}, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -229958830, 229958833, u.IsEnabledMessageCompanion());
    }

    private static /* synthetic */ void FlutterError(StockTradingEditOrderFragment stockTradingEditOrderFragment, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessageCompanion(stockTradingEditOrderFragment);
                Callback.onClick_exit();
                int i4 = 98 / 0;
            } else {
                IsEnabledMessageCompanion(stockTradingEditOrderFragment);
                Callback.onClick_exit();
            }
            int i5 = ToggleMessage + 3;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final StockTradingOrderEditFragmentBinding IsEnabledMessageCompanion() {
        return (StockTradingOrderEditFragmentBinding) FlutterError(new Object[]{this}, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -1754160821, 1754160821, u.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTradingEditOrderFragment stockTradingEditOrderFragment, StockTradingOrderEditFragmentBinding stockTradingOrderEditFragmentBinding, double d) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(stockTradingEditOrderFragment, stockTradingOrderEditFragmentBinding, d);
        if (i3 != 0) {
            int i4 = 14 / 0;
        }
        int i5 = ColorUtils + 49;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return unitColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(StockTradingEditOrderFragment stockTradingEditOrderFragment, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(stockTradingEditOrderFragment, view);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTradingEditOrderFragment stockTradingEditOrderFragment, StockTradingOrderEditFragmentBinding stockTradingOrderEditFragmentBinding, double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(new Object[]{stockTradingEditOrderFragment, stockTradingOrderEditFragmentBinding, Double.valueOf(d)}, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -2129804323, 2129804325, u.IsEnabledMessageCompanion());
        int i4 = ToggleMessage + 7;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingEditOrderFragment stockTradingEditOrderFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(new Object[]{stockTradingEditOrderFragment}, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -229958830, 229958833, u.IsEnabledMessageCompanion());
        int i4 = ColorUtils + 47;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingEditOrderFragment stockTradingEditOrderFragment, StockTradingEditOrderState stockTradingEditOrderState) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockTradingEditOrderFragment, stockTradingEditOrderState);
        int i4 = ToggleMessage + 113;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
