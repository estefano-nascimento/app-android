package br.com.xpinc.trading.orderdetail.presentation.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.view.ViewModelProvider;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.R;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.widget.bottomsheet.BottomSheetAlertDialog;
import br.com.xpinc.stock.widget.bottomsheet.OutdatedProfileBottomSheetView;
import br.com.xpinc.trading.orderdetail.databinding.StockTradingOrderDetailFragmentBinding;
import br.com.xpinc.trading.orderdetail.presentation.StockTradingDetailViewModelState;
import br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel;
import br.com.xpinc.trading.orderdetail.presentation.adapter.StockTradingOrderDetailItemAdapter;
import br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailCancelDialog;
import br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailDialogInfoUIModel;
import br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel;
import br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingCancelState;
import br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel;
import br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingOrderDetailButtonsState;
import br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingResendState;
import br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.internal.gtm.zzqq;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.alerts.SomaAlert;
import com.xpinc.soma.bottomnavigation.SomaBottomSheetDialog;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.utils.ContextExtensionKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J!\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0017J\u001f\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u0015\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010\u0003R\u001b\u0010\u0011\u001a\u00020 8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010\u0016\u001a\u00020$8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010%\u001a\u0004\b&\u0010'R\u0018\u0010\u0014\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010)R\u0014\u0010\u001d\u001a\u00020(8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010*R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020,0+8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010-R\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020,0.8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0015\u0010/"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/view/StockTradingDetailFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onDestroyView", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "FlutterError", "WakelockPlusApi", "Messages_gKt", "ColorUtilsCompanion", "ColorUtils", "IsEnabledMessage", "(Landroid/view/View;)V", "", "Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "(Ljava/lang/String;Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;)V", "Landroid/view/ViewGroup$MarginLayoutParams;", "Landroid/view/ViewGroup$LayoutParams;", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup$MarginLayoutParams;)Landroid/view/ViewGroup$LayoutParams;", "ToggleMessageCompanion", "Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingOrderDetailViewModel;", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "ToggleMessage", "()Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingOrderDetailViewModel;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingDetailViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "WakelockPlusApiCompanion", "()Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingDetailViewModel;", "Lbr/com/xpinc/trading/orderdetail/databinding/StockTradingOrderDetailFragmentBinding;", "Lbr/com/xpinc/trading/orderdetail/databinding/StockTradingOrderDetailFragmentBinding;", "()Lbr/com/xpinc/trading/orderdetail/databinding/StockTradingOrderDetailFragmentBinding;", "Lcom/xpinc/soma/bottomnavigation/SomaBottomSheetDialog$Builder;", "Lbr/com/xpinc/stock/widget/bottomsheet/OutdatedProfileBottomSheetView;", "Lcom/xpinc/soma/bottomnavigation/SomaBottomSheetDialog$Builder;", "Lcom/xpinc/soma/bottomnavigation/SomaBottomSheetDialog;", "Lcom/xpinc/soma/bottomnavigation/SomaBottomSheetDialog;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingDetailFragment extends BaseMvvmFragment {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.property1(new PropertyReference1Impl(StockTradingDetailFragment.class, "baseViewModel", "getBaseViewModel()Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingOrderDetailViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(StockTradingDetailFragment.class, "viewModel", "getViewModel()Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingDetailViewModel;", 0))};
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private SomaBottomSheetDialog<OutdatedProfileBottomSheetView> ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private StockTradingOrderDetailFragmentBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SomaBottomSheetDialog.Builder<OutdatedProfileBottomSheetView> ColorUtils = new SomaBottomSheetDialog.Builder<>();

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final FragmentViewModelDelegate IsEnabledMessage;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i;
        int i8 = ~(i7 | i3);
        int i9 = ~i3;
        int i10 = ~(i9 | i);
        int i11 = ~((~i4) | i3);
        int i12 = i10 | i11;
        int i13 = i11 | (~(i7 | i9));
        int i14 = i3 + i + i2 + ((-1232316077) * i5) + ((-263306238) * i6);
        int i15 = i14 * i14;
        int i16 = (((-69115011) * i3) - 1785593856) + (933837065 * i) + (763021048 * i8) + (1765973124 * i12) + ((-1765973124) * i13) + (1696858112 * i2) + (1319895040 * i5) + (1514668032 * i6) + (1334968320 * i15);
        int i17 = ((i3 * (-2046307327)) - 1888090795) + (i * (-2046308995)) + (i8 * 1112) + (i12 * (-556)) + (i13 * 556) + (i2 * (-2046307883)) + (i5 * 1526207759) + (i6 * (-1095616598)) + (i15 * 1719271424);
        switch (i16 + (i17 * i17 * 2111700992)) {
            case 1:
                StockTradingDetailFragment stockTradingDetailFragment = (StockTradingDetailFragment) objArr[0];
                int i18 = 2 % 2;
                int i19 = ToggleMessageCompanion + 115;
                WakelockPlusApi = i19 % 128;
                int i20 = i19 % 2;
                Intrinsics.checkNotNullParameter(stockTradingDetailFragment, "");
                StockTradingOrderDetailViewModel.ColorUtils(R.drawable.ColorUtils(), new Object[]{stockTradingDetailFragment.ToggleMessage()}, -161413797, R.drawable.ColorUtils(), 161413800, R.drawable.ColorUtils(), R.drawable.ColorUtils());
                StockTradingDetailViewModel stockTradingDetailViewModelWakelockPlusApiCompanion = stockTradingDetailFragment.WakelockPlusApiCompanion();
                String string = stockTradingDetailFragment.getString(br.com.xpinc.trading.orderdetail.R.string.WakelockPlusApiCompanionExternalSyntheticLambda1);
                Intrinsics.checkNotNullExpressionValue(string, "");
                StockTradingDetailViewModel.ColorUtilsCompanion(zzqq.ColorUtilsCompanion(), -326060853, 326060855, new Object[]{stockTradingDetailViewModelWakelockPlusApiCompanion, string}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
                int i21 = WakelockPlusApi + 45;
                ToggleMessageCompanion = i21 % 128;
                int i22 = i21 % 2;
                return null;
            case 2:
                StockTradingDetailFragment stockTradingDetailFragment2 = (StockTradingDetailFragment) objArr[0];
                View view = (View) objArr[1];
                int i23 = 2 % 2;
                int i24 = WakelockPlusApi + 61;
                ToggleMessageCompanion = i24 % 128;
                int i25 = i24 % 2;
                ToggleMessage(stockTradingDetailFragment2, view);
                int i26 = WakelockPlusApi + 87;
                ToggleMessageCompanion = i26 % 128;
                int i27 = i26 % 2;
                return null;
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                StockTradingDetailFragment stockTradingDetailFragment3 = (StockTradingDetailFragment) objArr[0];
                int i28 = 2 % 2;
                int i29 = WakelockPlusApi + 69;
                ToggleMessageCompanion = i29 % 128;
                int i30 = i29 % 2;
                stockTradingDetailFragment3.ColorUtils();
                FlutterError(473905962, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -473905962, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{stockTradingDetailFragment3});
                stockTradingDetailFragment3.WakelockPlusApiCompanion().WakelockPlusApiCompanionExternalSyntheticLambda0();
                int i31 = WakelockPlusApi + 85;
                ToggleMessageCompanion = i31 % 128;
                int i32 = i31 % 2;
                return null;
            case 5:
                return FlutterError(objArr);
            case 6:
                return IsEnabledMessage(objArr);
            case 7:
                StockTradingDetailFragment stockTradingDetailFragment4 = (StockTradingDetailFragment) objArr[0];
                int i33 = 2 % 2;
                int i34 = WakelockPlusApi + 21;
                ToggleMessageCompanion = i34 % 128;
                int i35 = i34 % 2;
                Intrinsics.checkNotNullParameter(stockTradingDetailFragment4, "");
                stockTradingDetailFragment4.Messages_gKt();
                int i36 = WakelockPlusApi + 19;
                ToggleMessageCompanion = i36 % 128;
                int i37 = i36 % 2;
                return null;
            case 8:
                return IsEnabledMessageCompanion(objArr);
            default:
                StockTradingDetailFragment stockTradingDetailFragment5 = (StockTradingDetailFragment) objArr[0];
                int i38 = 2 % 2;
                StockTradingOrderDetailFragmentBinding stockTradingOrderDetailFragmentBindingIsEnabledMessageCompanion = stockTradingDetailFragment5.IsEnabledMessageCompanion();
                stockTradingOrderDetailFragmentBindingIsEnabledMessageCompanion.WakelockPlusApiCompanion.setStatusColor(Integer.valueOf(stockTradingDetailFragment5.WakelockPlusApiCompanion().IsEnabledMessageCompanion().getStatusColor()));
                stockTradingOrderDetailFragmentBindingIsEnabledMessageCompanion.WakelockPlusApiCompanion.setStatusText(stockTradingDetailFragment5.WakelockPlusApiCompanion().IsEnabledMessageCompanion().getStatusDescription());
                stockTradingOrderDetailFragmentBindingIsEnabledMessageCompanion.FlutterError.addItemDecoration(new DividerItemDecoration(stockTradingDetailFragment5.requireContext(), 1));
                stockTradingDetailFragment5.IsEnabledMessage();
                int i39 = WakelockPlusApi + 1;
                ToggleMessageCompanion = i39 % 128;
                int i40 = i39 % 2;
                return null;
        }
    }

    public StockTradingDetailFragment() {
        final StockTradingDetailFragment stockTradingDetailFragment = this;
        this.FlutterError = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(StockTradingOrderDetailViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 47;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    FlutterError();
                    throw null;
                }
                ViewModelProvider.Factory factoryFlutterError = FlutterError();
                int i3 = IsEnabledMessageCompanion + 119;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return factoryFlutterError;
                }
                throw null;
            }

            private ViewModelProvider.Factory FlutterError() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 59;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = stockTradingDetailFragment.requireBaseActivity().getVmFactory();
                int i4 = IsEnabledMessageCompanion + 1;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }
        });
        this.IsEnabledMessage = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(StockTradingDetailViewModel.class), stockTradingDetailFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment$special$$inlined$appViewModel$1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory ColorUtils() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 49;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = stockTradingDetailFragment.getFactory();
                int i4 = IsEnabledMessageCompanion + 57;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return factory;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 1;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    return ColorUtils();
                }
                ColorUtils();
                throw null;
            }
        });
    }

    static {
        int i = WakelockPlusApiCompanion + 95;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    private StockTradingOrderDetailViewModel ToggleMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 115;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel = (StockTradingOrderDetailViewModel) this.FlutterError.IsEnabledMessage(this, ColorUtilsCompanion[0]);
        int i4 = WakelockPlusApi + 99;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingOrderDetailViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockTradingDetailViewModel WakelockPlusApiCompanion() {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        StockTradingDetailFragment stockTradingDetailFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 101;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            fragmentViewModelDelegate = this.IsEnabledMessage;
            stockTradingDetailFragment = this;
            kProperty = ColorUtilsCompanion[0];
        } else {
            fragmentViewModelDelegate = this.IsEnabledMessage;
            stockTradingDetailFragment = this;
            kProperty = ColorUtilsCompanion[1];
        }
        StockTradingDetailViewModel stockTradingDetailViewModel = (StockTradingDetailViewModel) fragmentViewModelDelegate.FlutterError(stockTradingDetailFragment, kProperty);
        int i3 = WakelockPlusApi + 17;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return stockTradingDetailViewModel;
        }
        throw null;
    }

    private final StockTradingOrderDetailFragmentBinding IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderDetailFragmentBinding stockTradingOrderDetailFragmentBinding = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(stockTradingOrderDetailFragmentBinding);
        int i4 = ToggleMessageCompanion + 95;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingOrderDetailFragmentBinding;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion = StockTradingOrderDetailFragmentBinding.ColorUtilsCompanion(p0, p1);
            ConstraintLayout constraintLayoutFlutterError = IsEnabledMessageCompanion().FlutterError();
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFlutterError, "");
            constraintLayout = constraintLayoutFlutterError;
            int i3 = 79 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion = StockTradingOrderDetailFragmentBinding.ColorUtilsCompanion(p0, p1);
            ConstraintLayout constraintLayoutFlutterError2 = IsEnabledMessageCompanion().FlutterError();
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFlutterError2, "");
            constraintLayout = constraintLayoutFlutterError2;
        }
        int i4 = WakelockPlusApi + 123;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayout;
        }
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 105;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onDestroyView();
        this.ColorUtilsCompanion = null;
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 51;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0071  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onViewCreated(android.view.View r10, android.os.Bundle r11) {
        /*
            r9 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment.WakelockPlusApi
            int r1 = r1 + 113
            int r2 = r1 % 128
            br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)
            super.onViewCreated(r10, r11)
            r9.WakelockPlusApi()
            r10 = 1
            java.lang.Object[] r8 = new java.lang.Object[r10]
            r10 = 0
            r8[r10] = r9
            int r5 = br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion()
            int r3 = br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion()
            int r6 = br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion()
            int r7 = br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion()
            r4 = -590621028(0xffffffffdccbd69c, float:-4.590031E17)
            r2 = 590621032(0x23342968, float:9.766588E-18)
            FlutterError(r2, r3, r4, r5, r6, r7, r8)
            br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel r10 = r9.WakelockPlusApiCompanion()
            br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel r11 = r9.WakelockPlusApiCompanion()
            androidx.lifecycle.LiveData r11 = r11.FlutterError()
            java.lang.Object r11 = r11.getValue()
            br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingOrderDetailButtonsState r11 = (br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingOrderDetailButtonsState) r11
            r2 = 0
            if (r11 == 0) goto L71
            int r3 = br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment.WakelockPlusApi
            int r3 = r3 + 11
            int r4 = r3 % 128
            br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment.ToggleMessageCompanion = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L66
            android.content.res.Resources r3 = r9.getResources()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            java.lang.String r11 = br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailAnalyticsMapperKt.FlutterError(r11, r3)
            if (r11 != 0) goto L64
            goto L71
        L64:
            r1 = r11
            goto L7a
        L66:
            android.content.res.Resources r10 = r9.getResources()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r1)
            br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailAnalyticsMapperKt.FlutterError(r11, r10)
            throw r2
        L71:
            int r11 = br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment.WakelockPlusApi
            int r11 = r11 + 9
            int r3 = r11 % 128
            br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment.ToggleMessageCompanion = r3
            int r11 = r11 % r0
        L7a:
            r10.IsEnabledMessage(r1)
            int r10 = br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment.WakelockPlusApi
            int r10 = r10 + 17
            int r11 = r10 % 128
            br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment.ToggleMessageCompanion = r11
            int r10 = r10 % r0
            if (r10 != 0) goto L89
            return
        L89:
            r2.hashCode()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        String string;
        StockTradingDetailFragment stockTradingDetailFragment = (StockTradingDetailFragment) objArr[0];
        StockTradingDetailViewModelState stockTradingDetailViewModelState = (StockTradingDetailViewModelState) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 47;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingDetailFragment, "");
            boolean z = stockTradingDetailViewModelState instanceof StockTradingDetailViewModelState.UpdateOrder;
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingDetailFragment, "");
        if (stockTradingDetailViewModelState instanceof StockTradingDetailViewModelState.UpdateOrder) {
            StockTradingOrderDetailUIModel stockTradingOrderDetailUIModelColorUtils = ((StockTradingDetailViewModelState.UpdateOrder) stockTradingDetailViewModelState).ColorUtils();
            if (Intrinsics.areEqual(stockTradingOrderDetailUIModelColorUtils.getStatusDescription(), stockTradingDetailFragment.WakelockPlusApiCompanion().IsEnabledMessageCompanion().getStatusDescription())) {
                string = stockTradingDetailFragment.getResources().getString(br.com.xpinc.trading.orderdetail.R.string.ICustomTabsCallbackStubProxy);
                Intrinsics.checkNotNull(string);
            } else {
                int i3 = WakelockPlusApi + 89;
                ToggleMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string2 = stockTradingDetailFragment.getResources().getString(br.com.xpinc.trading.orderdetail.R.string.ICustomTabsCallback_Parcel);
                Intrinsics.checkNotNullExpressionValue(string2, "");
                string = String.format(string2, Arrays.copyOf(new Object[]{stockTradingOrderDetailUIModelColorUtils.getStatusDescription()}, 1));
                Intrinsics.checkNotNullExpressionValue(string, "");
            }
            FlutterError(1717891872, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -1717891864, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{stockTradingDetailFragment, string, SomaAlert.Mode.Type.IsEnabledMessage});
            stockTradingDetailFragment.WakelockPlusApiCompanion().ColorUtilsCompanion(stockTradingOrderDetailUIModelColorUtils);
            FlutterError(590621032, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -590621028, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{stockTradingDetailFragment});
        } else {
            Reflection.getOrCreateKotlinClass(stockTradingDetailFragment.getClass()).getSimpleName();
        }
        return Unit.INSTANCE;
    }

    private static final Unit FlutterError(final StockTradingDetailFragment stockTradingDetailFragment, StockTradingOrderDetailButtonsState stockTradingOrderDetailButtonsState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 91;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingDetailFragment, "");
        if (Intrinsics.areEqual(stockTradingOrderDetailButtonsState, StockTradingOrderDetailButtonsState.CancelChangeButtons.INSTANCE)) {
            LinearLayoutCompat linearLayoutCompat = stockTradingDetailFragment.IsEnabledMessageCompanion().IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(linearLayoutCompat, "");
            stockTradingDetailFragment.FlutterError(linearLayoutCompat);
            SomaLoadingButton somaLoadingButton = stockTradingDetailFragment.IsEnabledMessageCompanion().ColorUtils;
            Intrinsics.checkNotNull(somaLoadingButton);
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaLoadingButton}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            ViewGroup.LayoutParams layoutParams = somaLoadingButton.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "");
            somaLoadingButton.setLayoutParams(stockTradingDetailFragment.IsEnabledMessageCompanion((ViewGroup.MarginLayoutParams) layoutParams));
            somaLoadingButton.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment$$ExternalSyntheticLambda6
                private static int FlutterError = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessageCompanion + 1;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    StockTradingDetailFragment.IsEnabledMessage(this.IsEnabledMessage, view);
                    int i7 = FlutterError + 27;
                    IsEnabledMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                }
            });
            SomaLoadingButton somaLoadingButton2 = stockTradingDetailFragment.IsEnabledMessageCompanion().IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(somaLoadingButton2);
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaLoadingButton2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            somaLoadingButton2.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment$$ExternalSyntheticLambda7
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 55;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    StockTradingDetailFragment.ColorUtilsCompanion(this.IsEnabledMessage, view);
                    int i7 = FlutterError + 21;
                    ColorUtils = i7 % 128;
                    if (i7 % 2 == 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
        } else if (Intrinsics.areEqual(stockTradingOrderDetailButtonsState, StockTradingOrderDetailButtonsState.ResendButton.INSTANCE)) {
            SomaLoadingButton somaLoadingButton3 = stockTradingDetailFragment.IsEnabledMessageCompanion().IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(somaLoadingButton3);
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaLoadingButton3}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            somaLoadingButton3.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment$$ExternalSyntheticLambda8
                private static int ColorUtils = 0;
                private static int ColorUtilsCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 89;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    StockTradingDetailFragment.FlutterError(this.IsEnabledMessage, view);
                    int i7 = ColorUtils + 81;
                    ColorUtilsCompanion = i7 % 128;
                    int i8 = i7 % 2;
                }
            });
            SomaLoadingButton somaLoadingButton4 = stockTradingDetailFragment.IsEnabledMessageCompanion().ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaLoadingButton4, "");
            ExtentionsKt.FlutterError(somaLoadingButton4);
        } else if (Intrinsics.areEqual(stockTradingOrderDetailButtonsState, StockTradingOrderDetailButtonsState.ChangeButton.INSTANCE)) {
            SomaLoadingButton somaLoadingButton5 = stockTradingDetailFragment.IsEnabledMessageCompanion().IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(somaLoadingButton5);
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaLoadingButton5}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            somaLoadingButton5.setText(somaLoadingButton5.getResources().getString(br.com.xpinc.trading.orderdetail.R.string.WakelockPlusApiCompanionExternalSyntheticLambda1));
            somaLoadingButton5.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment$$ExternalSyntheticLambda9
                private static int ColorUtils = 1;
                private static int FlutterError;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 35;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    StockTradingDetailFragment.FlutterError(1801610321, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -1801610319, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{this.IsEnabledMessage, view});
                    int i7 = FlutterError + 1;
                    ColorUtils = i7 % 128;
                    if (i7 % 2 == 0) {
                        int i8 = 60 / 0;
                    }
                }
            });
            SomaLoadingButton somaLoadingButton6 = stockTradingDetailFragment.IsEnabledMessageCompanion().ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaLoadingButton6, "");
            ExtentionsKt.FlutterError(somaLoadingButton6);
        } else if (Intrinsics.areEqual(stockTradingOrderDetailButtonsState, StockTradingOrderDetailButtonsState.CancelButton.INSTANCE)) {
            LinearLayoutCompat linearLayoutCompat2 = stockTradingDetailFragment.IsEnabledMessageCompanion().IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(linearLayoutCompat2, "");
            stockTradingDetailFragment.FlutterError(linearLayoutCompat2);
            SomaLoadingButton somaLoadingButton7 = stockTradingDetailFragment.IsEnabledMessageCompanion().IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaLoadingButton7, "");
            ExtentionsKt.FlutterError(somaLoadingButton7);
            SomaLoadingButton somaLoadingButton8 = stockTradingDetailFragment.IsEnabledMessageCompanion().ColorUtils;
            Intrinsics.checkNotNull(somaLoadingButton8);
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaLoadingButton8}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            somaLoadingButton8.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment$$ExternalSyntheticLambda10
                private static int FlutterError = 1;
                private static int IsEnabledMessage;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 85;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    StockTradingDetailFragment.ColorUtils(this.IsEnabledMessageCompanion, view);
                    if (i6 != 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
        } else {
            if (!Intrinsics.areEqual(stockTradingOrderDetailButtonsState, StockTradingOrderDetailButtonsState.NoButtons.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            int i4 = ToggleMessageCompanion + 67;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 == 0) {
                SomaLoadingButton somaLoadingButton9 = stockTradingDetailFragment.IsEnabledMessageCompanion().IsEnabledMessageCompanion;
                Intrinsics.checkNotNullExpressionValue(somaLoadingButton9, "");
                ExtentionsKt.FlutterError(somaLoadingButton9);
                SomaLoadingButton somaLoadingButton10 = stockTradingDetailFragment.IsEnabledMessageCompanion().ColorUtils;
                Intrinsics.checkNotNullExpressionValue(somaLoadingButton10, "");
                ExtentionsKt.FlutterError(somaLoadingButton10);
                throw null;
            }
            SomaLoadingButton somaLoadingButton11 = stockTradingDetailFragment.IsEnabledMessageCompanion().IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaLoadingButton11, "");
            ExtentionsKt.FlutterError(somaLoadingButton11);
            SomaLoadingButton somaLoadingButton12 = stockTradingDetailFragment.IsEnabledMessageCompanion().ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaLoadingButton12, "");
            ExtentionsKt.FlutterError(somaLoadingButton12);
        }
        return Unit.INSTANCE;
    }

    private static final void IsEnabledMessage(StockTradingDetailFragment stockTradingDetailFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingDetailFragment, "");
            stockTradingDetailFragment.Messages_gKt();
        } else {
            Intrinsics.checkNotNullParameter(stockTradingDetailFragment, "");
            stockTradingDetailFragment.Messages_gKt();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static final void WakelockPlusApiCompanion(StockTradingDetailFragment stockTradingDetailFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 89;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingDetailFragment, "");
        StockTradingOrderDetailViewModel.ColorUtils(R.drawable.ColorUtils(), new Object[]{stockTradingDetailFragment.ToggleMessage()}, -161413797, R.drawable.ColorUtils(), 161413800, R.drawable.ColorUtils(), R.drawable.ColorUtils());
        StockTradingDetailViewModel stockTradingDetailViewModelWakelockPlusApiCompanion = stockTradingDetailFragment.WakelockPlusApiCompanion();
        String string = stockTradingDetailFragment.getString(br.com.xpinc.trading.orderdetail.R.string.WakelockPlusApiCompanionExternalSyntheticLambda1);
        Intrinsics.checkNotNullExpressionValue(string, "");
        StockTradingDetailViewModel.ColorUtilsCompanion(zzqq.ColorUtilsCompanion(), -326060853, 326060855, new Object[]{stockTradingDetailViewModelWakelockPlusApiCompanion, string}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
        int i4 = ToggleMessageCompanion + 103;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void WakelockPlusApi(StockTradingDetailFragment stockTradingDetailFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 105;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingDetailFragment, "");
        FlutterError(-1940596837, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 1940596843, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{stockTradingDetailFragment});
        int i4 = WakelockPlusApi + 105;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit ToggleMessageCompanion(StockTradingDetailFragment stockTradingDetailFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingDetailFragment, "");
        stockTradingDetailFragment.ToggleMessage().FlutterError();
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 27;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ColorUtils(final StockTradingDetailFragment stockTradingDetailFragment, StockTradingCancelState stockTradingCancelState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 37;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingDetailFragment, "");
        if (Intrinsics.areEqual(stockTradingCancelState, StockTradingCancelState.Success.INSTANCE)) {
            stockTradingDetailFragment.IsEnabledMessageCompanion().ColorUtils.setLoading(false);
            stockTradingDetailFragment.IsEnabledMessageCompanion().IsEnabledMessageCompanion.setEnabled(true);
            String string = stockTradingDetailFragment.getResources().getString(br.com.xpinc.trading.orderdetail.R.string.ToggleMessage);
            Intrinsics.checkNotNullExpressionValue(string, "");
            FlutterError(1717891872, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -1717891864, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{stockTradingDetailFragment, string, SomaAlert.Mode.Type.IsEnabledMessageCompanion});
            KotlinExtensionsKt.FlutterError(stockTradingDetailFragment, 4000L, new Function0() { // from class: br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment$$ExternalSyntheticLambda5
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 123;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unitIsEnabledMessageCompanion = StockTradingDetailFragment.IsEnabledMessageCompanion(this.ColorUtils);
                    int i7 = ColorUtilsCompanion + 41;
                    FlutterError = i7 % 128;
                    if (i7 % 2 == 0) {
                        return unitIsEnabledMessageCompanion;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
            stockTradingDetailFragment.WakelockPlusApiCompanion().FlutterError(true);
        } else if (Intrinsics.areEqual(stockTradingCancelState, StockTradingCancelState.Error.INSTANCE)) {
            stockTradingDetailFragment.IsEnabledMessageCompanion().ColorUtils.setLoading(false);
            stockTradingDetailFragment.IsEnabledMessageCompanion().IsEnabledMessageCompanion.setEnabled(true);
            String string2 = stockTradingDetailFragment.getResources().getString(br.com.xpinc.trading.orderdetail.R.string.Messages_gKt);
            Intrinsics.checkNotNullExpressionValue(string2, "");
            FlutterError(1717891872, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -1717891864, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{stockTradingDetailFragment, string2, SomaAlert.Mode.Type.ColorUtilsCompanion});
            stockTradingDetailFragment.WakelockPlusApiCompanion().FlutterError(false);
            int i4 = ToggleMessageCompanion + 125;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } else if (Intrinsics.areEqual(stockTradingCancelState, StockTradingCancelState.Loading.INSTANCE)) {
            int i6 = ToggleMessageCompanion + 83;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            stockTradingDetailFragment.IsEnabledMessageCompanion().ColorUtils.setLoading(true);
            stockTradingDetailFragment.IsEnabledMessageCompanion().IsEnabledMessageCompanion.setEnabled(false);
            int i8 = WakelockPlusApi + 35;
            ToggleMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
        } else {
            Reflection.getOrCreateKotlinClass(stockTradingDetailFragment.getClass()).getSimpleName();
        }
        return Unit.INSTANCE;
    }

    private void WakelockPlusApi() {
        int i = 2 % 2;
        ToggleMessage().IsEnabledMessageCompanion().observe(getViewLifecycleOwner(), new StockTradingDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment$$ExternalSyntheticLambda11
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 59;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = StockTradingDetailFragment.FlutterError(this.IsEnabledMessageCompanion, (StockTradingDetailViewModelState) obj);
                int i5 = FlutterError + 71;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 81 / 0;
                }
                return unitFlutterError;
            }
        }));
        WakelockPlusApiCompanion().FlutterError().observe(getViewLifecycleOwner(), new StockTradingDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment$$ExternalSyntheticLambda12
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 37;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockTradingDetailFragment.IsEnabledMessage(this.ColorUtils, (StockTradingOrderDetailButtonsState) obj);
                int i5 = IsEnabledMessage + 1;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        WakelockPlusApiCompanion().WakelockPlusApiCompanion().observe(getViewLifecycleOwner(), new StockTradingDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment$$ExternalSyntheticLambda13
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 113;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StockTradingDetailFragment stockTradingDetailFragment = this.IsEnabledMessageCompanion;
                StockTradingCancelState stockTradingCancelState = (StockTradingCancelState) obj;
                if (i4 != 0) {
                    return StockTradingDetailFragment.ColorUtilsCompanion(stockTradingDetailFragment, stockTradingCancelState);
                }
                StockTradingDetailFragment.ColorUtilsCompanion(stockTradingDetailFragment, stockTradingCancelState);
                throw null;
            }
        }));
        WakelockPlusApiCompanion().ToggleMessage().observe(getViewLifecycleOwner(), new StockTradingDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 125;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = StockTradingDetailFragment.FlutterError(this.FlutterError, (StockTradingResendState) obj);
                int i5 = IsEnabledMessage + 1;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        }));
        int i2 = ToggleMessageCompanion + 19;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit Messages_gKt(StockTradingDetailFragment stockTradingDetailFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 17;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingDetailFragment, "");
            stockTradingDetailFragment.ToggleMessage().FlutterError();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTradingDetailFragment, "");
        stockTradingDetailFragment.ToggleMessage().FlutterError();
        int i3 = 68 / 0;
        return Unit.INSTANCE;
    }

    private static final Unit ColorUtils(final StockTradingDetailFragment stockTradingDetailFragment, StockTradingResendState stockTradingResendState) {
        StockTradingOrderDetailFragmentBinding stockTradingOrderDetailFragmentBindingIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 115;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingDetailFragment, "");
            Intrinsics.areEqual(stockTradingResendState, StockTradingResendState.Success.INSTANCE);
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingDetailFragment, "");
        if (Intrinsics.areEqual(stockTradingResendState, StockTradingResendState.Success.INSTANCE)) {
            stockTradingDetailFragment.IsEnabledMessageCompanion().IsEnabledMessageCompanion.setLoading(false);
            stockTradingDetailFragment.IsEnabledMessageCompanion().ColorUtils.setEnabled(true);
            String string = stockTradingDetailFragment.getResources().getString(br.com.xpinc.trading.orderdetail.R.string.ICustomTabsCallbackStub);
            Intrinsics.checkNotNullExpressionValue(string, "");
            FlutterError(1717891872, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -1717891864, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{stockTradingDetailFragment, string, SomaAlert.Mode.Type.IsEnabledMessageCompanion});
            KotlinExtensionsKt.FlutterError(stockTradingDetailFragment, 4000L, new Function0() { // from class: br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int ColorUtilsCompanion;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i3 = 2 % 2;
                    int i4 = ColorUtilsCompanion + 69;
                    ColorUtils = i4 % 128;
                    if (i4 % 2 == 0) {
                        StockTradingDetailFragment.FlutterError(this.IsEnabledMessage);
                        throw null;
                    }
                    Unit unitFlutterError = StockTradingDetailFragment.FlutterError(this.IsEnabledMessage);
                    int i5 = ColorUtilsCompanion + 41;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    return unitFlutterError;
                }
            });
            stockTradingDetailFragment.WakelockPlusApiCompanion().ColorUtilsCompanion(true);
        } else if (Intrinsics.areEqual(stockTradingResendState, StockTradingResendState.Error.INSTANCE)) {
            stockTradingDetailFragment.IsEnabledMessageCompanion().IsEnabledMessageCompanion.setLoading(false);
            stockTradingDetailFragment.IsEnabledMessageCompanion().ColorUtils.setEnabled(true);
            String string2 = stockTradingDetailFragment.getResources().getString(br.com.xpinc.trading.orderdetail.R.string.ICustomTabsCallbackDefault);
            Intrinsics.checkNotNullExpressionValue(string2, "");
            FlutterError(1717891872, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -1717891864, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{stockTradingDetailFragment, string2, SomaAlert.Mode.Type.ColorUtilsCompanion});
            stockTradingDetailFragment.WakelockPlusApiCompanion().ColorUtilsCompanion(false);
        } else if (Intrinsics.areEqual(stockTradingResendState, StockTradingResendState.Loading.INSTANCE)) {
            int i3 = ToggleMessageCompanion + 39;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 == 0) {
                stockTradingDetailFragment.IsEnabledMessageCompanion().IsEnabledMessageCompanion.setLoading(true);
                stockTradingOrderDetailFragmentBindingIsEnabledMessageCompanion = stockTradingDetailFragment.IsEnabledMessageCompanion();
            } else {
                stockTradingDetailFragment.IsEnabledMessageCompanion().IsEnabledMessageCompanion.setLoading(true);
                stockTradingOrderDetailFragmentBindingIsEnabledMessageCompanion = stockTradingDetailFragment.IsEnabledMessageCompanion();
            }
            stockTradingOrderDetailFragmentBindingIsEnabledMessageCompanion.ColorUtils.setEnabled(false);
            int i4 = ToggleMessageCompanion + 23;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 4 % 4;
            }
        } else {
            Reflection.getOrCreateKotlinClass(stockTradingDetailFragment.getClass()).getSimpleName();
            int i6 = ToggleMessageCompanion + 41;
            WakelockPlusApi = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 3 / 4;
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit ColorUtilsCompanion(StockTradingDetailFragment stockTradingDetailFragment, StockTradingOrderDetailCancelDialog stockTradingOrderDetailCancelDialog) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingDetailFragment, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailCancelDialog, "");
        stockTradingDetailFragment.WakelockPlusApiCompanion().ColorUtils();
        stockTradingDetailFragment.WakelockPlusApiCompanion().ColorUtils(stockTradingOrderDetailCancelDialog.getButtonTextPositive());
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 61;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(StockTradingDetailFragment stockTradingDetailFragment, StockTradingOrderDetailCancelDialog stockTradingOrderDetailCancelDialog) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 91;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingDetailFragment, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailCancelDialog, "");
        stockTradingDetailFragment.WakelockPlusApiCompanion().ColorUtils(stockTradingOrderDetailCancelDialog.getButtonTextNegative());
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 123;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        StockTradingDetailViewModel stockTradingDetailViewModelWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        String string = getString(br.com.xpinc.trading.orderdetail.R.string.ArtificialStackFrames);
        Intrinsics.checkNotNullExpressionValue(string, "");
        StockTradingDetailViewModel.ColorUtilsCompanion(zzqq.ColorUtilsCompanion(), -326060853, 326060855, new Object[]{stockTradingDetailViewModelWakelockPlusApiCompanion, string}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
        final StockTradingOrderDetailCancelDialog stockTradingOrderDetailCancelDialog = (StockTradingOrderDetailCancelDialog) StockTradingDetailViewModel.ColorUtilsCompanion(zzqq.ColorUtilsCompanion(), -1615028038, 1615028041, new Object[]{WakelockPlusApiCompanion()}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
        new BottomSheetAlertDialog.Builder().ColorUtilsCompanion(stockTradingOrderDetailCancelDialog.getTitle()).ColorUtils(stockTradingOrderDetailCancelDialog.getDescription()).IsEnabledMessageCompanion(false).IsEnabledMessageCompanion(stockTradingOrderDetailCancelDialog.getButtonTextPositive(), true, new Function0() { // from class: br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 49;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockTradingDetailFragment stockTradingDetailFragment = this.FlutterError;
                if (i4 == 0) {
                    return StockTradingDetailFragment.ColorUtils(stockTradingDetailFragment, stockTradingOrderDetailCancelDialog);
                }
                StockTradingDetailFragment.ColorUtils(stockTradingDetailFragment, stockTradingOrderDetailCancelDialog);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }).IsEnabledMessage(stockTradingOrderDetailCancelDialog.getButtonTextNegative(), new Function0() { // from class: br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unitIsEnabledMessageCompanion;
                int i2 = 2 % 2;
                int i3 = FlutterError + 103;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    unitIsEnabledMessageCompanion = StockTradingDetailFragment.IsEnabledMessageCompanion(this.ColorUtils, stockTradingOrderDetailCancelDialog);
                    int i4 = 17 / 0;
                } else {
                    unitIsEnabledMessageCompanion = StockTradingDetailFragment.IsEnabledMessageCompanion(this.ColorUtils, stockTradingOrderDetailCancelDialog);
                }
                int i5 = FlutterError + 33;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }).ColorUtilsCompanion().ColorUtils().show(getChildFragmentManager(), Reflection.getOrCreateKotlinClass(BottomSheetAlertDialog.class).getSimpleName());
        WakelockPlusApiCompanion().Messages_gKt();
        int i2 = WakelockPlusApi + 67;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        IsEnabledMessageCompanion().FlutterError.setAdapter(new StockTradingOrderDetailItemAdapter(WakelockPlusApiCompanion().IsEnabledMessageCompanion().getDetail()));
        int i2 = WakelockPlusApi + 111;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        StockTradingOrderDetailDialogInfoUIModel stockTradingOrderDetailDialogInfoUIModel = (StockTradingOrderDetailDialogInfoUIModel) StockTradingDetailViewModel.ColorUtilsCompanion(zzqq.ColorUtilsCompanion(), 2066865973, -2066865968, new Object[]{WakelockPlusApiCompanion()}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
        if (stockTradingOrderDetailDialogInfoUIModel != null) {
            int i2 = ToggleMessageCompanion + 63;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            SomaDialog somaDialog = IsEnabledMessageCompanion().ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(somaDialog, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaDialog}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            IsEnabledMessageCompanion().ColorUtilsCompanion.setTitle(stockTradingOrderDetailDialogInfoUIModel.getTitle());
            IsEnabledMessageCompanion().ColorUtilsCompanion.setMessage(stockTradingOrderDetailDialogInfoUIModel.getDescription());
            return;
        }
        SomaDialog somaDialog2 = IsEnabledMessageCompanion().ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(somaDialog2, "");
        ExtentionsKt.FlutterError(somaDialog2);
        int i4 = ToggleMessageCompanion + 111;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void FlutterError(View p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        int iColorUtils = (int) ContextExtensionKt.ColorUtils(contextRequireContext, br.com.xpinc.trading.orderdetail.R.attr.IsEnabledMessageCompanion);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "");
        int iColorUtils2 = (int) ContextExtensionKt.ColorUtils(contextRequireContext2, br.com.xpinc.trading.orderdetail.R.attr.IsEnabledMessageCompanion);
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "");
        int iColorUtils3 = (int) ContextExtensionKt.ColorUtils(contextRequireContext3, br.com.xpinc.trading.orderdetail.R.attr.IsEnabledMessageCompanion);
        Context contextRequireContext4 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "");
        p0.setPadding(iColorUtils, iColorUtils2, iColorUtils3, (int) ContextExtensionKt.ColorUtils(contextRequireContext4, br.com.xpinc.trading.orderdetail.R.attr.IsEnabledMessageCompanion));
        int i4 = ToggleMessageCompanion + 31;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 37 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockTradingDetailFragment stockTradingDetailFragment = (StockTradingDetailFragment) objArr[0];
        String str = (String) objArr[1];
        SomaAlert.Mode.Type type = (SomaAlert.Mode.Type) objArr[2];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaAlert.Companion companion = SomaAlert.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = stockTradingDetailFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
        SomaAlert.Companion.IsEnabledMessage(fragmentActivityRequireActivity, null, str, type, SomaAlert.Gravity.Type.ColorUtils, 4000L, false, 66).show();
        int i4 = WakelockPlusApi + 45;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private final ViewGroup.LayoutParams IsEnabledMessageCompanion(ViewGroup.MarginLayoutParams p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
            p0.setMarginEnd((int) ContextExtensionKt.ColorUtils(contextRequireContext, br.com.xpinc.trading.orderdetail.R.attr.IsEnabledMessageCompanion));
            int i3 = 60 / 0;
            return p0;
        }
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "");
        p0.setMarginEnd((int) ContextExtensionKt.ColorUtils(contextRequireContext2, br.com.xpinc.trading.orderdetail.R.attr.IsEnabledMessageCompanion));
        return p0;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(StockTradingDetailFragment stockTradingDetailFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        WakelockPlusApi = i2 % 128;
        SomaBottomSheetDialog<OutdatedProfileBottomSheetView> somaBottomSheetDialog = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingDetailFragment, "");
            stockTradingDetailFragment.WakelockPlusApiCompanion().ToggleMessageCompanion();
            stockTradingDetailFragment.WakelockPlusApiCompanion().WakelockPlusApi();
            SomaBottomSheetDialog<OutdatedProfileBottomSheetView> somaBottomSheetDialog2 = stockTradingDetailFragment.ToggleMessage;
            somaBottomSheetDialog.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingDetailFragment, "");
        stockTradingDetailFragment.WakelockPlusApiCompanion().ToggleMessageCompanion();
        stockTradingDetailFragment.WakelockPlusApiCompanion().WakelockPlusApi();
        SomaBottomSheetDialog<OutdatedProfileBottomSheetView> somaBottomSheetDialog3 = stockTradingDetailFragment.ToggleMessage;
        if (somaBottomSheetDialog3 == null) {
            int i3 = ToggleMessageCompanion + 35;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i5 = ToggleMessageCompanion + 87;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
        } else {
            somaBottomSheetDialog = somaBottomSheetDialog3;
        }
        somaBottomSheetDialog.dismiss();
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final StockTradingDetailFragment stockTradingDetailFragment = (StockTradingDetailFragment) objArr[0];
        int i = 2 % 2;
        StockTradingDetailViewModel stockTradingDetailViewModelWakelockPlusApiCompanion = stockTradingDetailFragment.WakelockPlusApiCompanion();
        String string = stockTradingDetailFragment.getString(br.com.xpinc.trading.orderdetail.R.string.WakelockPlusApiCompanionExternalSyntheticLambda0);
        Intrinsics.checkNotNullExpressionValue(string, "");
        StockTradingDetailViewModel.ColorUtilsCompanion(zzqq.ColorUtilsCompanion(), -326060853, 326060855, new Object[]{stockTradingDetailViewModelWakelockPlusApiCompanion, string}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
        SomaBottomSheetDialog.Builder<OutdatedProfileBottomSheetView> builder = stockTradingDetailFragment.ColorUtils;
        FragmentActivity fragmentActivityRequireActivity = stockTradingDetailFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
        OutdatedProfileBottomSheetView outdatedProfileBottomSheetView = new OutdatedProfileBottomSheetView(fragmentActivityRequireActivity, null, 2, null);
        Intrinsics.checkNotNullParameter(outdatedProfileBottomSheetView, "");
        builder.FlutterError = outdatedProfileBottomSheetView;
        OutdatedProfileBottomSheetView outdatedProfileBottomSheetView2 = (OutdatedProfileBottomSheetView) builder.FlutterError;
        if (outdatedProfileBottomSheetView2 != null) {
            String string2 = stockTradingDetailFragment.getString(br.com.xpinc.trading.orderdetail.R.string.ICustomTabsCallback);
            Intrinsics.checkNotNullExpressionValue(string2, "");
            String string3 = stockTradingDetailFragment.getString(br.com.xpinc.trading.orderdetail.R.string._CREATION);
            Intrinsics.checkNotNullExpressionValue(string3, "");
            String string4 = stockTradingDetailFragment.getString(br.com.xpinc.trading.orderdetail.R.string.CoroutineDebuggingKt);
            Intrinsics.checkNotNullExpressionValue(string4, "");
            String string5 = stockTradingDetailFragment.getString(br.com.xpinc.trading.orderdetail.R.string._BOUNDARY);
            Intrinsics.checkNotNullExpressionValue(string5, "");
            outdatedProfileBottomSheetView2.setValues(string2, string3, string4, string5, new Function0() { // from class: br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment$$ExternalSyntheticLambda2
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 93;
                    IsEnabledMessage = i3 % 128;
                    if (i3 % 2 == 0) {
                        StockTradingDetailFragment.ColorUtilsCompanion(this.FlutterError);
                        throw null;
                    }
                    Unit unitColorUtilsCompanion = StockTradingDetailFragment.ColorUtilsCompanion(this.FlutterError);
                    int i4 = IsEnabledMessage + 29;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    return unitColorUtilsCompanion;
                }
            });
            int i2 = ToggleMessageCompanion + 33;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
        }
        FragmentActivity fragmentActivityRequireActivity2 = stockTradingDetailFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "");
        SomaBottomSheetDialog somaBottomSheetDialogColorUtils = builder.ColorUtils(fragmentActivityRequireActivity2);
        somaBottomSheetDialogColorUtils.show();
        stockTradingDetailFragment.ToggleMessage = somaBottomSheetDialogColorUtils;
        stockTradingDetailFragment.WakelockPlusApiCompanion().WakelockPlusApiCodec();
        return null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockTradingDetailFragment stockTradingDetailFragment = (StockTradingDetailFragment) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 37;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                WakelockPlusApi(stockTradingDetailFragment);
                Callback.onClick_exit();
                return null;
            }
            WakelockPlusApi(stockTradingDetailFragment);
            Callback.onClick_exit();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final void ToggleMessageCompanion() {
        FlutterError(-1940596837, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 1940596843, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{this});
    }

    private final void ColorUtils(String p0, SomaAlert.Mode.Type p1) {
        FlutterError(1717891872, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -1717891864, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{this, p0, p1});
    }

    private final void ColorUtilsCompanion() {
        FlutterError(473905962, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -473905962, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{this});
    }

    private final void FlutterError() {
        FlutterError(590621032, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -590621028, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{this});
    }

    private static final void ToggleMessage(StockTradingDetailFragment stockTradingDetailFragment) {
        FlutterError(155627929, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -155627928, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{stockTradingDetailFragment});
    }

    private static final void ColorUtils(StockTradingDetailFragment stockTradingDetailFragment) {
        FlutterError(1009223911, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -1009223904, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{stockTradingDetailFragment});
    }

    private static final Unit ColorUtils(StockTradingDetailFragment stockTradingDetailFragment, StockTradingDetailViewModelState stockTradingDetailViewModelState) {
        return (Unit) FlutterError(-564514023, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 564514028, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{stockTradingDetailFragment, stockTradingDetailViewModelState});
    }

    private static /* synthetic */ void Messages_gKt(StockTradingDetailFragment stockTradingDetailFragment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                FlutterError(1009223911, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -1009223904, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{stockTradingDetailFragment});
                Callback.onClick_exit();
                int i4 = 29 / 0;
            } else {
                FlutterError(1009223911, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -1009223904, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{stockTradingDetailFragment});
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ToggleMessage(StockTradingDetailFragment stockTradingDetailFragment, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(155627929, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -155627928, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{stockTradingDetailFragment});
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 107;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ToggleMessageCompanion(StockTradingDetailFragment stockTradingDetailFragment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            WakelockPlusApiCompanion(stockTradingDetailFragment);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 33;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void WakelockPlusApiCompanion(StockTradingDetailFragment stockTradingDetailFragment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 99;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessage(stockTradingDetailFragment);
                Callback.onClick_exit();
                int i4 = 58 / 0;
            } else {
                IsEnabledMessage(stockTradingDetailFragment);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingDetailFragment stockTradingDetailFragment, StockTradingOrderDetailButtonsState stockTradingOrderDetailButtonsState) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stockTradingDetailFragment, stockTradingOrderDetailButtonsState);
        int i4 = ToggleMessageCompanion + 93;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 83 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingDetailFragment stockTradingDetailFragment, StockTradingOrderDetailCancelDialog stockTradingOrderDetailCancelDialog) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockTradingDetailFragment, stockTradingOrderDetailCancelDialog);
        int i4 = WakelockPlusApi + 59;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTradingDetailFragment stockTradingDetailFragment, StockTradingCancelState stockTradingCancelState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(stockTradingDetailFragment, stockTradingCancelState);
        int i4 = WakelockPlusApi + 95;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 37 / 0;
        }
        return unitColorUtils;
    }

    public static /* synthetic */ Unit FlutterError(StockTradingDetailFragment stockTradingDetailFragment, StockTradingDetailViewModelState stockTradingDetailViewModelState) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(-564514023, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 564514028, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{stockTradingDetailFragment, stockTradingDetailViewModelState});
        int i4 = ToggleMessageCompanion + 63;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(StockTradingDetailFragment stockTradingDetailFragment, StockTradingResendState stockTradingResendState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(stockTradingDetailFragment, stockTradingResendState);
        int i4 = ToggleMessageCompanion + 55;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ void FlutterError(StockTradingDetailFragment stockTradingDetailFragment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(1979313128, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -1979313125, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{stockTradingDetailFragment, view});
        int i4 = WakelockPlusApi + 125;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtils(StockTradingDetailFragment stockTradingDetailFragment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(stockTradingDetailFragment, view);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 65;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTradingDetailFragment stockTradingDetailFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(stockTradingDetailFragment);
        int i4 = WakelockPlusApi + 83;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitToggleMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTradingDetailFragment stockTradingDetailFragment, StockTradingOrderDetailCancelDialog stockTradingOrderDetailCancelDialog) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(stockTradingDetailFragment, stockTradingOrderDetailCancelDialog);
        }
        IsEnabledMessage(stockTradingDetailFragment, stockTradingOrderDetailCancelDialog);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTradingDetailFragment stockTradingDetailFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(stockTradingDetailFragment);
        int i4 = ToggleMessageCompanion + 41;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 47 / 0;
        }
        return unitWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static /* synthetic */ void IsEnabledMessage(StockTradingDetailFragment stockTradingDetailFragment, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        WakelockPlusApiCompanion(stockTradingDetailFragment, view);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ToggleMessageCompanion + 61;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(StockTradingDetailFragment stockTradingDetailFragment, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(stockTradingDetailFragment, view);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(StockTradingDetailFragment stockTradingDetailFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(stockTradingDetailFragment);
        int i4 = WakelockPlusApi + 125;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitMessages_gKt;
    }
}
