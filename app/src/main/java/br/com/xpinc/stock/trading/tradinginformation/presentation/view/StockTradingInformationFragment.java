package br.com.xpinc.stock.trading.tradinginformation.presentation.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.stock.trading.tradinginformation.databinding.StockTradingInformationFragmentBinding;
import br.com.xpinc.stock.trading.tradinginformation.presentation.model.StockTradingInformationUIModel;
import br.com.xpinc.stock.trading.tradinginformation.presentation.viewmodel.StockTradingnformationViewModel;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u0003R\u001b\u0010\u0014\u001a\u00020\u000f8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u000e\u001a\u00020\u00158\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016"}, d2 = {"Lbr/com/xpinc/stock/trading/tradinginformation/presentation/view/StockTradingInformationFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "ColorUtils", "Lbr/com/xpinc/stock/trading/tradinginformation/presentation/viewmodel/StockTradingnformationViewModel;", "FlutterError", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/trading/tradinginformation/presentation/viewmodel/StockTradingnformationViewModel;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/trading/tradinginformation/databinding/StockTradingInformationFragmentBinding;", "Lbr/com/xpinc/stock/trading/tradinginformation/databinding/StockTradingInformationFragmentBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingInformationFragment extends BaseMvvmFragment {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;
    private StockTradingInformationFragmentBinding ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FragmentViewModelDelegate IsEnabledMessageCompanion;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessageCompanion = {Reflection.property1(new PropertyReference1Impl(StockTradingInformationFragment.class, "vm", "getVm()Lbr/com/xpinc/stock/trading/tradinginformation/presentation/viewmodel/StockTradingnformationViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public StockTradingInformationFragment() {
        final StockTradingInformationFragment stockTradingInformationFragment = this;
        this.IsEnabledMessageCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(StockTradingnformationViewModel.class), stockTradingInformationFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.trading.tradinginformation.presentation.view.StockTradingInformationFragment$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            private DaggerViewModelFactory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 117;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return stockTradingInformationFragment.getFactory();
                }
                stockTradingInformationFragment.getFactory();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 51;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessage = IsEnabledMessage();
                int i4 = ColorUtilsCompanion + 101;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 51 / 0;
                }
                return daggerViewModelFactoryIsEnabledMessage;
            }
        });
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/tradinginformation/presentation/view/StockTradingInformationFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = WakelockPlusApi + 25;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    private final StockTradingnformationViewModel ColorUtilsCompanion() {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        StockTradingInformationFragment stockTradingInformationFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            fragmentViewModelDelegate = this.IsEnabledMessageCompanion;
            stockTradingInformationFragment = this;
            kProperty = IsEnabledMessageCompanion[0];
        } else {
            fragmentViewModelDelegate = this.IsEnabledMessageCompanion;
            stockTradingInformationFragment = this;
            kProperty = IsEnabledMessageCompanion[0];
        }
        return (StockTradingnformationViewModel) fragmentViewModelDelegate.FlutterError(stockTradingInformationFragment, kProperty);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        StockTradingInformationFragmentBinding stockTradingInformationFragmentBindingColorUtilsCompanion = StockTradingInformationFragmentBinding.ColorUtilsCompanion(p0, p1);
        this.ColorUtils = stockTradingInformationFragmentBindingColorUtilsCompanion;
        StockTradingInformationFragmentBinding stockTradingInformationFragmentBinding = null;
        if (stockTradingInformationFragmentBindingColorUtilsCompanion == null) {
            int i2 = IsEnabledMessage + 9;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingInformationFragmentBinding.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingInformationFragmentBindingColorUtilsCompanion = null;
        }
        stockTradingInformationFragmentBindingColorUtilsCompanion.setLifecycleOwner(this);
        getLifecycle().addObserver(ColorUtilsCompanion());
        ColorUtils();
        StockTradingInformationFragmentBinding stockTradingInformationFragmentBinding2 = this.ColorUtils;
        if (stockTradingInformationFragmentBinding2 == null) {
            int i3 = ColorUtilsCompanion + 21;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i5 = IsEnabledMessage + 95;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        } else {
            stockTradingInformationFragmentBinding = stockTradingInformationFragmentBinding2;
        }
        return stockTradingInformationFragmentBinding.getRoot();
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        ColorUtilsCompanion().ColorUtils().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.trading.tradinginformation.presentation.view.StockTradingInformationFragment$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 117;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StockTradingInformationFragment.ColorUtilsCompanion(this.ColorUtils, (StockTradingInformationUIModel) obj);
                int i5 = FlutterError + 5;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(StockTradingInformationFragment stockTradingInformationFragment, StockTradingInformationUIModel stockTradingInformationUIModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingInformationFragment, "");
        StockTradingInformationFragmentBinding stockTradingInformationFragmentBinding = stockTradingInformationFragment.ColorUtils;
        StockTradingInformationFragmentBinding stockTradingInformationFragmentBinding2 = null;
        if (stockTradingInformationFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingInformationFragmentBinding = null;
        }
        stockTradingInformationFragmentBinding.IsEnabledMessageCompanion.setDescription(stockTradingInformationUIModel.getValueLote());
        StockTradingInformationFragmentBinding stockTradingInformationFragmentBinding3 = stockTradingInformationFragment.ColorUtils;
        if (stockTradingInformationFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = ColorUtilsCompanion + 119;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
        } else {
            stockTradingInformationFragmentBinding2 = stockTradingInformationFragmentBinding3;
        }
        stockTradingInformationFragmentBinding2.ColorUtils.setDescription(stockTradingInformationUIModel.getValueAction());
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 24 / 0;
        }
        return unit;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTradingInformationFragment stockTradingInformationFragment, StockTradingInformationUIModel stockTradingInformationUIModel) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stockTradingInformationFragment, stockTradingInformationUIModel);
        int i4 = IsEnabledMessage + 57;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
