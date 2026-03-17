package br.com.xpinc.stock.commonsui.header.presentation.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.stock.commonsui.header.databinding.StockHeaderFragmentBinding;
import br.com.xpinc.stock.commonsui.header.presentation.model.StockHeaderQuoteUIModel;
import br.com.xpinc.stock.commonsui.header.presentation.viewmodel.StockHeaderViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u0003R\u001b\u0010\u0014\u001a\u00020\u000f8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u000e\u001a\u00020\u00158\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016"}, d2 = {"Lbr/com/xpinc/stock/commonsui/header/presentation/view/StockHeaderFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/commonsui/header/presentation/viewmodel/StockHeaderViewModel;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/commonsui/header/presentation/viewmodel/StockHeaderViewModel;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/commonsui/header/databinding/StockHeaderFragmentBinding;", "Lbr/com/xpinc/stock/commonsui/header/databinding/StockHeaderFragmentBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockHeaderFragment extends BaseMvvmFragment {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FragmentViewModelDelegate IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private StockHeaderFragmentBinding ColorUtilsCompanion;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage = {Reflection.property1(new PropertyReference1Impl(StockHeaderFragment.class, "viewModel", "getViewModel()Lbr/com/xpinc/stock/commonsui/header/presentation/viewmodel/StockHeaderViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public StockHeaderFragment() {
        final StockHeaderFragment stockHeaderFragment = this;
        this.IsEnabledMessageCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(StockHeaderViewModel.class), stockHeaderFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.commonsui.header.presentation.view.StockHeaderFragment$special$$inlined$appViewModel$1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory FlutterError() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 35;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    stockHeaderFragment.getFactory();
                    throw null;
                }
                DaggerViewModelFactory factory = stockHeaderFragment.getFactory();
                int i3 = IsEnabledMessageCompanion + 17;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 123;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryFlutterError = FlutterError();
                int i4 = FlutterError + 57;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return daggerViewModelFactoryFlutterError;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/commonsui/header/presentation/view/StockHeaderFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/commonsui/header/presentation/view/StockHeaderFragment;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/commonsui/header/presentation/view/StockHeaderFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static StockHeaderFragment ColorUtilsCompanion() {
            int i = 2 % 2;
            StockHeaderFragment stockHeaderFragment = new StockHeaderFragment();
            int i2 = IsEnabledMessageCompanion + 55;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return stockHeaderFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = WakelockPlusApi + 1;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    private final StockHeaderViewModel IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockHeaderViewModel stockHeaderViewModel = (StockHeaderViewModel) this.IsEnabledMessageCompanion.FlutterError(this, IsEnabledMessage[0]);
        int i4 = ColorUtilsCompanion + 19;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 64 / 0;
        }
        return stockHeaderViewModel;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        StockHeaderFragmentBinding stockHeaderFragmentBindingColorUtilsCompanion = StockHeaderFragmentBinding.ColorUtilsCompanion(p0, p1);
        this.ColorUtilsCompanion = stockHeaderFragmentBindingColorUtilsCompanion;
        StockHeaderFragmentBinding stockHeaderFragmentBinding = null;
        if (stockHeaderFragmentBindingColorUtilsCompanion == null) {
            int i4 = FlutterError + 57;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = ColorUtilsCompanion + 81;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            stockHeaderFragmentBindingColorUtilsCompanion = null;
        }
        stockHeaderFragmentBindingColorUtilsCompanion.setLifecycleOwner(this);
        getLifecycle().addObserver(IsEnabledMessage());
        ColorUtilsCompanion();
        StockHeaderFragmentBinding stockHeaderFragmentBinding2 = this.ColorUtilsCompanion;
        if (stockHeaderFragmentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            stockHeaderFragmentBinding = stockHeaderFragmentBinding2;
        }
        View root = stockHeaderFragmentBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        return root;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        IsEnabledMessage().ColorUtilsCompanion().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.commonsui.header.presentation.view.StockHeaderFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 57;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockHeaderFragment stockHeaderFragment = this.ColorUtilsCompanion;
                StockHeaderQuoteUIModel stockHeaderQuoteUIModel = (StockHeaderQuoteUIModel) obj;
                if (i4 != 0) {
                    return StockHeaderFragment.FlutterError(stockHeaderFragment, stockHeaderQuoteUIModel);
                }
                StockHeaderFragment.FlutterError(stockHeaderFragment, stockHeaderQuoteUIModel);
                throw null;
            }
        }));
        int i2 = ColorUtilsCompanion + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(StockHeaderFragment stockHeaderFragment, StockHeaderQuoteUIModel stockHeaderQuoteUIModel) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        FlutterError = i2 % 128;
        StockHeaderFragmentBinding stockHeaderFragmentBinding = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockHeaderFragment, "");
            StockHeaderFragmentBinding stockHeaderFragmentBinding2 = stockHeaderFragment.ColorUtilsCompanion;
            stockHeaderFragmentBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockHeaderFragment, "");
        StockHeaderFragmentBinding stockHeaderFragmentBinding3 = stockHeaderFragment.ColorUtilsCompanion;
        if (stockHeaderFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockHeaderFragmentBinding3 = null;
        }
        stockHeaderFragmentBinding3.ColorUtils.setText(stockHeaderQuoteUIModel.getName());
        StockHeaderFragmentBinding stockHeaderFragmentBinding4 = stockHeaderFragment.ColorUtilsCompanion;
        if (stockHeaderFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockHeaderFragmentBinding4 = null;
        }
        stockHeaderFragmentBinding4.FlutterError.setDescriptionColor(Integer.valueOf(stockHeaderQuoteUIModel.getColorVariation()));
        StockHeaderFragmentBinding stockHeaderFragmentBinding5 = stockHeaderFragment.ColorUtilsCompanion;
        if (stockHeaderFragmentBinding5 == null) {
            int i3 = ColorUtilsCompanion + 35;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockHeaderFragmentBinding5 = null;
        }
        stockHeaderFragmentBinding5.FlutterError.setDescription(stockHeaderQuoteUIModel.getNetChangeString());
        StockHeaderFragmentBinding stockHeaderFragmentBinding6 = stockHeaderFragment.ColorUtilsCompanion;
        if (stockHeaderFragmentBinding6 == null) {
            int i5 = ColorUtilsCompanion + 83;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockHeaderFragmentBinding6 = null;
        }
        stockHeaderFragmentBinding6.ColorUtilsCompanion.setDescription(stockHeaderQuoteUIModel.getValueString());
        StockHeaderFragmentBinding stockHeaderFragmentBinding7 = stockHeaderFragment.ColorUtilsCompanion;
        if (stockHeaderFragmentBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i7 = ColorUtilsCompanion + 19;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        } else {
            stockHeaderFragmentBinding = stockHeaderFragmentBinding7;
        }
        stockHeaderFragmentBinding.IsEnabledMessage.setDescription(stockHeaderQuoteUIModel.getLastTimeString());
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit FlutterError(StockHeaderFragment stockHeaderFragment, StockHeaderQuoteUIModel stockHeaderQuoteUIModel) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(stockHeaderFragment, stockHeaderQuoteUIModel);
            throw null;
        }
        Unit unitColorUtils = ColorUtils(stockHeaderFragment, stockHeaderQuoteUIModel);
        int i3 = FlutterError + 83;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtils;
    }
}
