package br.com.xpinc.stock.management.position.graph.presentation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.stock.commons.extensions.ContextExtensionKt;
import br.com.xpinc.stock.management.R;
import br.com.xpinc.stock.management.databinding.FragmentStockPositionGraphBinding;
import br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphState;
import com.google.android.gms.internal.location.zzct;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003R\u001b\u0010\u0017\u001a\u00020\u00138CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0012\u001a\u00020\u00188\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a"}, d2 = {"Lbr/com/xpinc/stock/management/position/graph/presentation/StockPositionGraphFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "FlutterError", "Lbr/com/xpinc/stock/management/position/graph/presentation/StockPositionGraphFragmentViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/management/position/graph/presentation/StockPositionGraphFragmentViewModel;", "ColorUtils", "Lbr/com/xpinc/stock/management/databinding/FragmentStockPositionGraphBinding;", "IsEnabledMessage", "Lbr/com/xpinc/stock/management/databinding/FragmentStockPositionGraphBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionGraphFragment extends BaseMvvmFragment {
    private static int ColorUtils = 0;
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.property1(new PropertyReference1Impl(StockPositionGraphFragment.class, "vm", "getVm()Lbr/com/xpinc/stock/management/position/graph/presentation/StockPositionGraphFragmentViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FragmentViewModelDelegate ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private FragmentStockPositionGraphBinding FlutterError;

    public StockPositionGraphFragment() {
        final StockPositionGraphFragment stockPositionGraphFragment = this;
        this.ColorUtils = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(StockPositionGraphFragmentViewModel.class), stockPositionGraphFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphFragment$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            private DaggerViewModelFactory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = ColorUtils + 95;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = stockPositionGraphFragment.getFactory();
                int i4 = FlutterError + 45;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return factory;
                }
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 109;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessage = IsEnabledMessage();
                if (i3 != 0) {
                    int i4 = 18 / 0;
                }
                return daggerViewModelFactoryIsEnabledMessage;
            }
        });
    }

    static {
        int i = WakelockPlusApi + 101;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 30 / 0;
        }
    }

    private final StockPositionGraphFragmentViewModel IsEnabledMessageCompanion() {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        StockPositionGraphFragment stockPositionGraphFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            fragmentViewModelDelegate = this.ColorUtils;
            stockPositionGraphFragment = this;
            kProperty = ColorUtilsCompanion[1];
        } else {
            fragmentViewModelDelegate = this.ColorUtils;
            stockPositionGraphFragment = this;
            kProperty = ColorUtilsCompanion[0];
        }
        StockPositionGraphFragmentViewModel stockPositionGraphFragmentViewModel = (StockPositionGraphFragmentViewModel) fragmentViewModelDelegate.FlutterError(stockPositionGraphFragment, kProperty);
        int i3 = IsEnabledMessageCompanion + 9;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return stockPositionGraphFragmentViewModel;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        getLifecycle().addObserver(IsEnabledMessageCompanion());
        int i4 = IsEnabledMessageCompanion + 99;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        FragmentStockPositionGraphBinding fragmentStockPositionGraphBinding = (FragmentStockPositionGraphBinding) ContextExtensionKt.IsEnabledMessage(contextRequireContext, R.layout.WakelockPlusApi, p1, false);
        this.FlutterError = fragmentStockPositionGraphBinding;
        FragmentStockPositionGraphBinding fragmentStockPositionGraphBinding2 = null;
        if (fragmentStockPositionGraphBinding == null) {
            int i4 = IsEnabledMessageCompanion + 25;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i5 = 54 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            fragmentStockPositionGraphBinding = null;
        }
        fragmentStockPositionGraphBinding.setLifecycleOwner(this);
        FragmentStockPositionGraphBinding fragmentStockPositionGraphBinding3 = this.FlutterError;
        if (fragmentStockPositionGraphBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStockPositionGraphBinding3 = null;
        }
        fragmentStockPositionGraphBinding3.ColorUtils(IsEnabledMessageCompanion());
        FragmentStockPositionGraphBinding fragmentStockPositionGraphBinding4 = this.FlutterError;
        if (fragmentStockPositionGraphBinding4 == null) {
            int i6 = ColorUtils + 73;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragmentStockPositionGraphBinding2 = fragmentStockPositionGraphBinding4;
        }
        View root = fragmentStockPositionGraphBinding2.getRoot();
        int i8 = ColorUtils + 105;
        IsEnabledMessageCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 15 / 0;
        }
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 41;
        ColorUtils = i3 % 128;
        Object obj = null;
        byte b = 0;
        byte b2 = 0;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        FragmentStockPositionGraphBinding fragmentStockPositionGraphBinding = this.FlutterError;
        if (fragmentStockPositionGraphBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStockPositionGraphBinding = null;
        }
        RecyclerView recyclerView = fragmentStockPositionGraphBinding.ColorUtils;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        recyclerView.setAdapter(new StockPositionGraphAdapter(contextRequireContext, b2 == true ? 1 : 0, i, b == true ? 1 : 0));
        FlutterError();
        int i4 = IsEnabledMessageCompanion + 93;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final void FlutterError() {
        int i = 2 % 2;
        IsEnabledMessageCompanion().ColorUtils().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphFragment$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitColorUtilsCompanion;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 17;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    unitColorUtilsCompanion = StockPositionGraphFragment.ColorUtilsCompanion(this.ColorUtils, (StockPositionGraphState) obj);
                    int i4 = 49 / 0;
                } else {
                    unitColorUtilsCompanion = StockPositionGraphFragment.ColorUtilsCompanion(this.ColorUtils, (StockPositionGraphState) obj);
                }
                int i5 = ColorUtilsCompanion + 7;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        }));
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 78 / 0;
        }
    }

    private static final Unit IsEnabledMessage(StockPositionGraphFragment stockPositionGraphFragment, StockPositionGraphState stockPositionGraphState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionGraphFragment, "");
        if (!(stockPositionGraphState instanceof StockPositionGraphState.ShowGraph)) {
            throw new NoWhenBranchMatchedException();
        }
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FragmentStockPositionGraphBinding fragmentStockPositionGraphBinding = stockPositionGraphFragment.FlutterError;
        if (fragmentStockPositionGraphBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStockPositionGraphBinding = null;
        }
        RecyclerView.Adapter adapter = fragmentStockPositionGraphBinding.ColorUtils.getAdapter();
        Intrinsics.checkNotNull(adapter, "");
        StockPositionGraphState.ShowGraph showGraph = (StockPositionGraphState.ShowGraph) stockPositionGraphState;
        StockPositionGraphAdapter.FlutterError(zzct.ColorUtils(), -2023031320, new Object[]{(StockPositionGraphAdapter) adapter, showGraph.ColorUtils(), showGraph.IsEnabledMessage(), Boolean.valueOf(showGraph.FlutterError())}, zzct.ColorUtils(), 2023031321, zzct.ColorUtils(), zzct.ColorUtils());
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 111;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/management/position/graph/presentation/StockPositionGraphFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/management/position/graph/presentation/StockPositionGraphFragment;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/management/position/graph/presentation/StockPositionGraphFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static StockPositionGraphFragment ColorUtilsCompanion() {
            int i = 2 % 2;
            StockPositionGraphFragment stockPositionGraphFragment = new StockPositionGraphFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_IS_SWING", true);
            stockPositionGraphFragment.setArguments(bundle);
            int i2 = IsEnabledMessage + 57;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return stockPositionGraphFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockPositionGraphFragment stockPositionGraphFragment, StockPositionGraphState stockPositionGraphState) {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(stockPositionGraphFragment, stockPositionGraphState);
        int i4 = IsEnabledMessageCompanion + 117;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 31 / 0;
        }
        return unitIsEnabledMessage;
    }
}
