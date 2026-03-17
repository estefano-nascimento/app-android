package br.com.xpinc.stock.analysis.assetlist.presentation.view;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.view.ViewModelProvider;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.stock.analysis.assetlist.R;
import br.com.xpinc.stock.analysis.assetlist.databinding.FragmentStockAssetsListBinding;
import br.com.xpinc.stock.analysis.assetlist.presentation.view.adapter.OnStockAssetsListListener;
import br.com.xpinc.stock.analysis.assetlist.presentation.view.adapter.StockAssetsListAdapter;
import br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.AssetsListState;
import br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.StockAssetsListViewModel;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity;
import com.xpinc.soma.utils.ViewExtentionKt;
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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0001\u001eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0011\u001a\u00020\u00138CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0015\u001a\u00020\u00178\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R\u001b\u0010\u001d\u001a\u00020\u00198CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0011\u0010\u001c"}, d2 = {"Lbr/com/xpinc/stock/analysis/assetlist/presentation/view/StockAssetsListFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "Lbr/com/xpinc/stock/analysis/assetlist/presentation/view/adapter/OnStockAssetsListListener;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "IsEnabledMessageCompanion", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "Lbr/com/xpinc/stock/analysis/assetlist/presentation/viewmodel/StockAssetsListViewModel;", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "ColorUtils", "()Lbr/com/xpinc/stock/analysis/assetlist/presentation/viewmodel/StockAssetsListViewModel;", "Lbr/com/xpinc/stock/analysis/assetlist/databinding/FragmentStockAssetsListBinding;", "Lbr/com/xpinc/stock/analysis/assetlist/databinding/FragmentStockAssetsListBinding;", "Lbr/com/xpinc/stock/analysis/assetlist/presentation/view/adapter/StockAssetsListAdapter;", "FlutterError", "Lkotlin/Lazy;", "()Lbr/com/xpinc/stock/analysis/assetlist/presentation/view/adapter/StockAssetsListAdapter;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockAssetsListFragment extends BaseMvvmFragment implements OnStockAssetsListListener {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.property1(new PropertyReference1Impl(StockAssetsListFragment.class, "viewModel", "getViewModel()Lbr/com/xpinc/stock/analysis/assetlist/presentation/viewmodel/StockAssetsListViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion = 1;
    private FragmentStockAssetsListBinding ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.analysis.assetlist.presentation.view.StockAssetsListFragment$$ExternalSyntheticLambda1
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            StockAssetsListAdapter stockAssetsListAdapterIsEnabledMessageCompanion;
            int i = 2 % 2;
            int i2 = ColorUtils + 39;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                stockAssetsListAdapterIsEnabledMessageCompanion = StockAssetsListFragment.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
                int i3 = 28 / 0;
            } else {
                stockAssetsListAdapterIsEnabledMessageCompanion = StockAssetsListFragment.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
            }
            int i4 = IsEnabledMessage + 43;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return stockAssetsListAdapterIsEnabledMessageCompanion;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate IsEnabledMessage;

    public StockAssetsListFragment() {
        final StockAssetsListFragment stockAssetsListFragment = this;
        this.IsEnabledMessage = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(StockAssetsListViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.stock.analysis.assetlist.presentation.view.StockAssetsListFragment$special$$inlined$appActivityViewModel$1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 23;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return ColorUtilsCompanion();
                }
                ColorUtilsCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private ViewModelProvider.Factory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = FlutterError + 51;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = stockAssetsListFragment.requireBaseActivity().getVmFactory();
                int i4 = IsEnabledMessageCompanion + 109;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return vmFactory;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/analysis/assetlist/presentation/view/StockAssetsListFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/analysis/assetlist/presentation/view/StockAssetsListFragment;", "FlutterError", "()Lbr/com/xpinc/stock/analysis/assetlist/presentation/view/StockAssetsListFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        public static StockAssetsListFragment FlutterError() {
            int i = 2 % 2;
            StockAssetsListFragment stockAssetsListFragment = new StockAssetsListFragment();
            int i2 = FlutterError + 57;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return stockAssetsListFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = WakelockPlusApi + 61;
        ToggleMessage = i % 128;
        if (i % 2 != 0) {
            int i2 = 44 / 0;
        }
    }

    private final StockAssetsListViewModel ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockAssetsListViewModel stockAssetsListViewModel = (StockAssetsListViewModel) this.IsEnabledMessage.IsEnabledMessage(this, ColorUtilsCompanion[0]);
        int i4 = WakelockPlusApiCompanion + 73;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockAssetsListViewModel;
    }

    private final StockAssetsListAdapter IsEnabledMessage() {
        StockAssetsListAdapter stockAssetsListAdapter;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            stockAssetsListAdapter = (StockAssetsListAdapter) this.ColorUtilsCompanion.getValue();
            int i3 = 56 / 0;
        } else {
            stockAssetsListAdapter = (StockAssetsListAdapter) this.ColorUtilsCompanion.getValue();
        }
        int i4 = IsEnabledMessage + 81;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockAssetsListAdapter;
    }

    private static final StockAssetsListAdapter FlutterError(StockAssetsListFragment stockAssetsListFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockAssetsListFragment, "");
        StockAssetsListAdapter stockAssetsListAdapter = new StockAssetsListAdapter(stockAssetsListFragment);
        int i2 = IsEnabledMessage + 7;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockAssetsListAdapter;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) {
        /*
            r4 = this;
            r7 = 2
            int r0 = r7 % r7
            int r0 = br.com.xpinc.stock.analysis.assetlist.presentation.view.StockAssetsListFragment.WakelockPlusApiCompanion
            int r0 = r0 + 109
            int r1 = r0 % 128
            br.com.xpinc.stock.analysis.assetlist.presentation.view.StockAssetsListFragment.IsEnabledMessage = r1
            int r0 = r0 % r7
            r1 = 0
            r2 = 0
            java.lang.String r3 = ""
            if (r0 == 0) goto L21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            br.com.xpinc.stock.analysis.assetlist.databinding.FragmentStockAssetsListBinding r5 = br.com.xpinc.stock.analysis.assetlist.databinding.FragmentStockAssetsListBinding.IsEnabledMessageCompanion(r5, r6)
            r4.ColorUtils = r5
            r6 = 34
            int r6 = r6 / r1
            if (r5 != 0) goto L30
            goto L2c
        L21:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            br.com.xpinc.stock.analysis.assetlist.databinding.FragmentStockAssetsListBinding r5 = br.com.xpinc.stock.analysis.assetlist.databinding.FragmentStockAssetsListBinding.IsEnabledMessageCompanion(r5, r6)
            r4.ColorUtils = r5
            if (r5 != 0) goto L30
        L2c:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r5 = r2
        L30:
            r6 = r4
            androidx.lifecycle.LifecycleOwner r6 = (androidx.view.LifecycleOwner) r6
            r5.setLifecycleOwner(r6)
            androidx.lifecycle.Lifecycle r5 = r4.getLifecycle()
            br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.StockAssetsListViewModel r6 = r4.ColorUtils()
            androidx.lifecycle.LifecycleObserver r6 = (androidx.view.LifecycleObserver) r6
            r5.addObserver(r6)
            br.com.xpinc.stock.analysis.assetlist.databinding.FragmentStockAssetsListBinding r5 = r4.ColorUtils
            if (r5 != 0) goto L54
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            int r5 = br.com.xpinc.stock.analysis.assetlist.presentation.view.StockAssetsListFragment.IsEnabledMessage
            int r5 = r5 + 17
            int r6 = r5 % 128
            br.com.xpinc.stock.analysis.assetlist.presentation.view.StockAssetsListFragment.WakelockPlusApiCompanion = r6
            int r5 = r5 % r7
            r5 = r2
        L54:
            androidx.recyclerview.widget.RecyclerView r5 = r5.IsEnabledMessage
            br.com.xpinc.stock.analysis.assetlist.presentation.view.adapter.StockAssetsListAdapter r6 = r4.IsEnabledMessage()
            androidx.recyclerview.widget.RecyclerView$Adapter r6 = (androidx.recyclerview.widget.RecyclerView.Adapter) r6
            r5.setAdapter(r6)
            br.com.xpinc.stock.analysis.assetlist.databinding.FragmentStockAssetsListBinding r5 = r4.ColorUtils
            if (r5 != 0) goto L67
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r5 = r2
        L67:
            androidx.recyclerview.widget.RecyclerView r5 = r5.IsEnabledMessage
            androidx.recyclerview.widget.RecyclerView$ItemAnimator r5 = r5.getItemAnimator()
            boolean r6 = r5 instanceof androidx.recyclerview.widget.SimpleItemAnimator
            if (r6 == 0) goto L76
            androidx.recyclerview.widget.SimpleItemAnimator r5 = (androidx.recyclerview.widget.SimpleItemAnimator) r5
            r5.setSupportsChangeAnimations(r1)
        L76:
            r4.IsEnabledMessageCompanion()
            br.com.xpinc.stock.analysis.assetlist.databinding.FragmentStockAssetsListBinding r5 = r4.ColorUtils
            if (r5 != 0) goto L81
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            goto L82
        L81:
            r2 = r5
        L82:
            android.view.View r5 = r2.getRoot()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.assetlist.presentation.view.StockAssetsListFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ColorUtils().ColorUtilsCompanion().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.assetlist.presentation.view.StockAssetsListFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 103;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockAssetsListFragment.IsEnabledMessage(this.IsEnabledMessage, (AssetsListState) obj);
                int i5 = ColorUtils + 59;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 33 / 0;
                }
                return unitIsEnabledMessage;
            }
        }));
        int i2 = WakelockPlusApiCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtilsCompanion(StockAssetsListFragment stockAssetsListFragment, AssetsListState assetsListState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockAssetsListFragment, "");
        FragmentStockAssetsListBinding fragmentStockAssetsListBinding = null;
        if (Intrinsics.areEqual(assetsListState, AssetsListState.Loading.INSTANCE)) {
            int i4 = WakelockPlusApiCompanion + 93;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            FragmentStockAssetsListBinding fragmentStockAssetsListBinding2 = stockAssetsListFragment.ColorUtils;
            if (fragmentStockAssetsListBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentStockAssetsListBinding2 = null;
            }
            ConstraintLayout constraintLayout = fragmentStockAssetsListBinding2.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
            ViewExtentionKt.IsEnabledMessageCompanion(constraintLayout);
            FragmentStockAssetsListBinding fragmentStockAssetsListBinding3 = stockAssetsListFragment.ColorUtils;
            if (fragmentStockAssetsListBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentStockAssetsListBinding3 = null;
            }
            View root = fragmentStockAssetsListBinding3.FlutterError.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "");
            ViewExtentionKt.FlutterError(root);
            FragmentStockAssetsListBinding fragmentStockAssetsListBinding4 = stockAssetsListFragment.ColorUtils;
            if (fragmentStockAssetsListBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentStockAssetsListBinding4 = null;
            }
            SomaXpFeedbackMessageView somaXpFeedbackMessageView = fragmentStockAssetsListBinding4.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaXpFeedbackMessageView, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaXpFeedbackMessageView);
            FragmentStockAssetsListBinding fragmentStockAssetsListBinding5 = stockAssetsListFragment.ColorUtils;
            if (fragmentStockAssetsListBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                fragmentStockAssetsListBinding = fragmentStockAssetsListBinding5;
            }
            fragmentStockAssetsListBinding.FlutterError.FlutterError.IsEnabledMessage();
        } else if (!(!(assetsListState instanceof AssetsListState.Success))) {
            FragmentStockAssetsListBinding fragmentStockAssetsListBinding6 = stockAssetsListFragment.ColorUtils;
            if (fragmentStockAssetsListBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentStockAssetsListBinding6 = null;
            }
            ConstraintLayout constraintLayout2 = fragmentStockAssetsListBinding6.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(constraintLayout2, "");
            ViewExtentionKt.FlutterError(constraintLayout2);
            stockAssetsListFragment.IsEnabledMessage().ColorUtils(((AssetsListState.Success) assetsListState).ColorUtilsCompanion());
            FragmentStockAssetsListBinding fragmentStockAssetsListBinding7 = stockAssetsListFragment.ColorUtils;
            if (fragmentStockAssetsListBinding7 == null) {
                int i6 = IsEnabledMessage + 125;
                WakelockPlusApiCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    fragmentStockAssetsListBinding.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentStockAssetsListBinding7 = null;
            }
            View root2 = fragmentStockAssetsListBinding7.FlutterError.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "");
            ViewExtentionKt.IsEnabledMessageCompanion(root2);
            FragmentStockAssetsListBinding fragmentStockAssetsListBinding8 = stockAssetsListFragment.ColorUtils;
            if (fragmentStockAssetsListBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentStockAssetsListBinding8 = null;
            }
            SomaXpFeedbackMessageView somaXpFeedbackMessageView2 = fragmentStockAssetsListBinding8.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaXpFeedbackMessageView2, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaXpFeedbackMessageView2);
            FragmentStockAssetsListBinding fragmentStockAssetsListBinding9 = stockAssetsListFragment.ColorUtils;
            if (fragmentStockAssetsListBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                fragmentStockAssetsListBinding = fragmentStockAssetsListBinding9;
            }
            fragmentStockAssetsListBinding.FlutterError.FlutterError.IsEnabledMessageCompanion();
        } else if (!(!Intrinsics.areEqual(assetsListState, AssetsListState.Empty.INSTANCE))) {
            int i7 = WakelockPlusApiCompanion + 59;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            FragmentStockAssetsListBinding fragmentStockAssetsListBinding10 = stockAssetsListFragment.ColorUtils;
            if (fragmentStockAssetsListBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentStockAssetsListBinding10 = null;
            }
            View root3 = fragmentStockAssetsListBinding10.FlutterError.getRoot();
            Intrinsics.checkNotNullExpressionValue(root3, "");
            ViewExtentionKt.IsEnabledMessageCompanion(root3);
            FragmentStockAssetsListBinding fragmentStockAssetsListBinding11 = stockAssetsListFragment.ColorUtils;
            if (fragmentStockAssetsListBinding11 == null) {
                int i9 = IsEnabledMessage + 39;
                WakelockPlusApiCompanion = i9 % 128;
                int i10 = i9 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentStockAssetsListBinding11 = null;
            }
            ConstraintLayout constraintLayout3 = fragmentStockAssetsListBinding11.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(constraintLayout3, "");
            ViewExtentionKt.IsEnabledMessageCompanion(constraintLayout3);
            FragmentStockAssetsListBinding fragmentStockAssetsListBinding12 = stockAssetsListFragment.ColorUtils;
            if (fragmentStockAssetsListBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentStockAssetsListBinding12 = null;
            }
            SomaXpFeedbackMessageView somaXpFeedbackMessageView3 = fragmentStockAssetsListBinding12.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaXpFeedbackMessageView3, "");
            ViewExtentionKt.FlutterError(somaXpFeedbackMessageView3);
            FragmentStockAssetsListBinding fragmentStockAssetsListBinding13 = stockAssetsListFragment.ColorUtils;
            if (fragmentStockAssetsListBinding13 == null) {
                int i11 = IsEnabledMessage + 21;
                WakelockPlusApiCompanion = i11 % 128;
                int i12 = i11 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i13 = WakelockPlusApiCompanion + 3;
                IsEnabledMessage = i13 % 128;
                int i14 = i13 % 2;
                fragmentStockAssetsListBinding13 = null;
            }
            fragmentStockAssetsListBinding13.IsEnabledMessageCompanion.setFeedbackMessageIconAction(null);
            FragmentStockAssetsListBinding fragmentStockAssetsListBinding14 = stockAssetsListFragment.ColorUtils;
            if (fragmentStockAssetsListBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentStockAssetsListBinding14 = null;
            }
            fragmentStockAssetsListBinding14.IsEnabledMessageCompanion.setFeedbackMessageTitle(stockAssetsListFragment.getString(R.string.ColorUtilsCompanion));
            FragmentStockAssetsListBinding fragmentStockAssetsListBinding15 = stockAssetsListFragment.ColorUtils;
            if (fragmentStockAssetsListBinding15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentStockAssetsListBinding15 = null;
            }
            fragmentStockAssetsListBinding15.IsEnabledMessageCompanion.setFeedbackMessageSubtitle(stockAssetsListFragment.getString(R.string.IsEnabledMessage));
            FragmentStockAssetsListBinding fragmentStockAssetsListBinding16 = stockAssetsListFragment.ColorUtils;
            if (fragmentStockAssetsListBinding16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                fragmentStockAssetsListBinding = fragmentStockAssetsListBinding16;
            }
            fragmentStockAssetsListBinding.IsEnabledMessageCompanion.setFeedbackMessageState(SomaXpFeedbackMessageView.State.IsEnabledMessage);
        } else {
            if (!(assetsListState instanceof AssetsListState.Update)) {
                throw new NoWhenBranchMatchedException();
            }
            int i15 = WakelockPlusApiCompanion + 43;
            IsEnabledMessage = i15 % 128;
            if (i15 % 2 != 0) {
                stockAssetsListFragment.IsEnabledMessage().ColorUtilsCompanion(((AssetsListState.Update) assetsListState).IsEnabledMessageCompanion());
                int i16 = 41 / 0;
            } else {
                stockAssetsListFragment.IsEnabledMessage().ColorUtilsCompanion(((AssetsListState.Update) assetsListState).IsEnabledMessageCompanion());
            }
        }
        return Unit.INSTANCE;
    }

    @Override // br.com.xpinc.stock.analysis.assetlist.presentation.view.adapter.OnStockAssetsListListener
    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        WatchlistDetailActivity.Companion companion = WatchlistDetailActivity.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
        startActivity(WatchlistDetailActivity.Companion.ColorUtilsCompanion(fragmentActivityRequireActivity, p0));
        StockAssetsListViewModel.ColorUtilsCompanion(new Object[]{ColorUtils(), p0}, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), 51038499, R.animator.FlutterError(), -51038498);
        int i4 = IsEnabledMessage + 97;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ StockAssetsListAdapter IsEnabledMessageCompanion(StockAssetsListFragment stockAssetsListFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockAssetsListAdapter stockAssetsListAdapterFlutterError = FlutterError(stockAssetsListFragment);
        int i4 = WakelockPlusApiCompanion + 49;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockAssetsListAdapterFlutterError;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockAssetsListFragment stockAssetsListFragment, AssetsListState assetsListState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockAssetsListFragment, assetsListState);
        int i4 = WakelockPlusApiCompanion + 49;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
