package br.com.xpinc.stock.trading.warranty.presentation.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.trading.warranty.databinding.StockTradingWarrantyFragmentBinding;
import br.com.xpinc.stock.trading.warranty.presentation.model.StockTradingWarrantyState;
import br.com.xpinc.stock.trading.warranty.presentation.viewmodel.StockTradingWarrantyViewModel;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout;
import com.dynatrace.android.agent.Global;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.typography.SomaTextView;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003R\u001b\u0010\u0018\u001a\u00020\u00138CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0018\u0010\u001a"}, d2 = {"Lbr/com/xpinc/stock/trading/warranty/presentation/view/StockTradingWarrantyFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "FlutterError", "Lbr/com/xpinc/stock/trading/warranty/presentation/viewmodel/StockTradingWarrantyViewModel;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/trading/warranty/presentation/viewmodel/StockTradingWarrantyViewModel;", "IsEnabledMessage", "Lbr/com/xpinc/stock/trading/warranty/databinding/StockTradingWarrantyFragmentBinding;", "Lbr/com/xpinc/stock/trading/warranty/databinding/StockTradingWarrantyFragmentBinding;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingWarrantyFragment extends BaseMvvmFragment {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.property1(new PropertyReference1Impl(StockTradingWarrantyFragment.class, "vm", "getVm()Lbr/com/xpinc/stock/trading/warranty/presentation/viewmodel/StockTradingWarrantyViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int Messages_gKt = 1;
    private static int ToggleMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FragmentViewModelDelegate IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private StockTradingWarrantyFragmentBinding ColorUtilsCompanion;

    public StockTradingWarrantyFragment() {
        final StockTradingWarrantyFragment stockTradingWarrantyFragment = this;
        this.IsEnabledMessage = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(StockTradingWarrantyViewModel.class), stockTradingWarrantyFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.trading.warranty.presentation.view.StockTradingWarrantyFragment$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 99;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    return stockTradingWarrantyFragment.getFactory();
                }
                int i3 = 70 / 0;
                return stockTradingWarrantyFragment.getFactory();
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 121;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i4 = ColorUtilsCompanion + 107;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return daggerViewModelFactoryColorUtilsCompanion;
                }
                throw null;
            }
        });
    }

    static {
        int i = Messages_gKt + 117;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    private final StockTradingWarrantyViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingWarrantyViewModel stockTradingWarrantyViewModel = (StockTradingWarrantyViewModel) this.IsEnabledMessage.FlutterError(this, ColorUtilsCompanion[0]);
        int i4 = FlutterError + 49;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingWarrantyViewModel;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/trading/warranty/presentation/view/StockTradingWarrantyFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/warranty/presentation/view/StockTradingWarrantyFragment;", "FlutterError", "()Lbr/com/xpinc/stock/trading/warranty/presentation/view/StockTradingWarrantyFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static StockTradingWarrantyFragment FlutterError() {
            int i = 2 % 2;
            StockTradingWarrantyFragment stockTradingWarrantyFragment = new StockTradingWarrantyFragment();
            int i2 = FlutterError + 27;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return stockTradingWarrantyFragment;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            super.onCreate(p0);
            getLifecycle().addObserver(IsEnabledMessageCompanion());
            int i3 = 54 / 0;
        } else {
            super.onCreate(p0);
            getLifecycle().addObserver(IsEnabledMessageCompanion());
        }
        int i4 = IsEnabledMessageCompanion + 101;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        StockTradingWarrantyFragmentBinding stockTradingWarrantyFragmentBindingIsEnabledMessageCompanion = StockTradingWarrantyFragmentBinding.IsEnabledMessageCompanion(p0, p1);
        this.ColorUtilsCompanion = stockTradingWarrantyFragmentBindingIsEnabledMessageCompanion;
        StockTradingWarrantyFragmentBinding stockTradingWarrantyFragmentBinding = null;
        if (stockTradingWarrantyFragmentBindingIsEnabledMessageCompanion == null) {
            int i2 = IsEnabledMessageCompanion + 39;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingWarrantyFragmentBindingIsEnabledMessageCompanion = null;
        }
        stockTradingWarrantyFragmentBindingIsEnabledMessageCompanion.setLifecycleOwner(this);
        getLifecycle().addObserver(IsEnabledMessageCompanion());
        StockTradingWarrantyFragmentBinding stockTradingWarrantyFragmentBinding2 = this.ColorUtilsCompanion;
        if (stockTradingWarrantyFragmentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            stockTradingWarrantyFragmentBinding = stockTradingWarrantyFragmentBinding2;
        }
        LinearLayoutCompat linearLayoutCompat = stockTradingWarrantyFragmentBinding.IsEnabledMessage;
        int i4 = FlutterError + 81;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return linearLayoutCompat;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        FlutterError();
        int i4 = IsEnabledMessageCompanion + 65;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 91 / 0;
        }
    }

    private final void FlutterError() {
        int i = 2 % 2;
        IsEnabledMessageCompanion().IsEnabledMessage().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.trading.warranty.presentation.view.StockTradingWarrantyFragment$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 101;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StockTradingWarrantyFragment.IsEnabledMessageCompanion(this.FlutterError, (StockTradingWarrantyState) obj);
                int i5 = IsEnabledMessageCompanion + 71;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        }));
        int i2 = IsEnabledMessageCompanion + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 78 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(StockTradingWarrantyFragment stockTradingWarrantyFragment, StockTradingWarrantyState stockTradingWarrantyState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingWarrantyFragment, "");
        StockTradingWarrantyFragmentBinding stockTradingWarrantyFragmentBinding = null;
        if (Intrinsics.areEqual(stockTradingWarrantyState, StockTradingWarrantyState.Error.INSTANCE)) {
            StockTradingWarrantyFragmentBinding stockTradingWarrantyFragmentBinding2 = stockTradingWarrantyFragment.ColorUtilsCompanion;
            if (stockTradingWarrantyFragmentBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingWarrantyFragmentBinding2 = null;
            }
            ShimmerFrameLayout shimmerFrameLayout = stockTradingWarrantyFragmentBinding2.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(shimmerFrameLayout, "");
            ExtentionsKt.FlutterError(shimmerFrameLayout);
            StockTradingWarrantyFragmentBinding stockTradingWarrantyFragmentBinding3 = stockTradingWarrantyFragment.ColorUtilsCompanion;
            if (stockTradingWarrantyFragmentBinding3 == null) {
                int i2 = IsEnabledMessageCompanion + 9;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i3 = 54 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                }
                stockTradingWarrantyFragmentBinding3 = null;
            }
            ShimmerFrameLayout shimmerFrameLayout2 = stockTradingWarrantyFragmentBinding3.FlutterError;
            Intrinsics.checkNotNullExpressionValue(shimmerFrameLayout2, "");
            ExtentionsKt.FlutterError(shimmerFrameLayout2);
            StockTradingWarrantyFragmentBinding stockTradingWarrantyFragmentBinding4 = stockTradingWarrantyFragment.ColorUtilsCompanion;
            if (stockTradingWarrantyFragmentBinding4 == null) {
                int i4 = FlutterError + 15;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i6 = FlutterError + 25;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                stockTradingWarrantyFragmentBinding4 = null;
            }
            stockTradingWarrantyFragmentBinding4.IsEnabledMessageCompanion.setText(Global.HYPHEN);
            StockTradingWarrantyFragmentBinding stockTradingWarrantyFragmentBinding5 = stockTradingWarrantyFragment.ColorUtilsCompanion;
            if (stockTradingWarrantyFragmentBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingWarrantyFragmentBinding5 = null;
            }
            stockTradingWarrantyFragmentBinding5.ColorUtils.setText(Global.HYPHEN);
            StockTradingWarrantyFragmentBinding stockTradingWarrantyFragmentBinding6 = stockTradingWarrantyFragment.ColorUtilsCompanion;
            if (stockTradingWarrantyFragmentBinding6 == null) {
                int i8 = IsEnabledMessageCompanion + 69;
                FlutterError = i8 % 128;
                if (i8 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    stockTradingWarrantyFragmentBinding.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingWarrantyFragmentBinding6 = null;
            }
            SomaTextView somaTextView = stockTradingWarrantyFragmentBinding6.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            StockTradingWarrantyFragmentBinding stockTradingWarrantyFragmentBinding7 = stockTradingWarrantyFragment.ColorUtilsCompanion;
            if (stockTradingWarrantyFragmentBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingWarrantyFragmentBinding = stockTradingWarrantyFragmentBinding7;
            }
            SomaTextView somaTextView2 = stockTradingWarrantyFragmentBinding.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        } else if (Intrinsics.areEqual(stockTradingWarrantyState, StockTradingWarrantyState.Loading.INSTANCE)) {
            StockTradingWarrantyFragmentBinding stockTradingWarrantyFragmentBinding8 = stockTradingWarrantyFragment.ColorUtilsCompanion;
            if (stockTradingWarrantyFragmentBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingWarrantyFragmentBinding8 = null;
            }
            SomaTextView somaTextView3 = stockTradingWarrantyFragmentBinding8.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaTextView3, "");
            ExtentionsKt.FlutterError(somaTextView3);
            StockTradingWarrantyFragmentBinding stockTradingWarrantyFragmentBinding9 = stockTradingWarrantyFragment.ColorUtilsCompanion;
            if (stockTradingWarrantyFragmentBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingWarrantyFragmentBinding9 = null;
            }
            SomaTextView somaTextView4 = stockTradingWarrantyFragmentBinding9.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView4, "");
            ExtentionsKt.FlutterError(somaTextView4);
            StockTradingWarrantyFragmentBinding stockTradingWarrantyFragmentBinding10 = stockTradingWarrantyFragment.ColorUtilsCompanion;
            if (stockTradingWarrantyFragmentBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingWarrantyFragmentBinding10 = null;
            }
            ShimmerFrameLayout shimmerFrameLayout3 = stockTradingWarrantyFragmentBinding10.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(shimmerFrameLayout3, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{shimmerFrameLayout3}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            StockTradingWarrantyFragmentBinding stockTradingWarrantyFragmentBinding11 = stockTradingWarrantyFragment.ColorUtilsCompanion;
            if (stockTradingWarrantyFragmentBinding11 == null) {
                int i9 = FlutterError + 3;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i10 = 97 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                }
                stockTradingWarrantyFragmentBinding11 = null;
            }
            ShimmerFrameLayout shimmerFrameLayout4 = stockTradingWarrantyFragmentBinding11.FlutterError;
            Intrinsics.checkNotNullExpressionValue(shimmerFrameLayout4, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{shimmerFrameLayout4}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            StockTradingWarrantyFragmentBinding stockTradingWarrantyFragmentBinding12 = stockTradingWarrantyFragment.ColorUtilsCompanion;
            if (stockTradingWarrantyFragmentBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingWarrantyFragmentBinding12 = null;
            }
            stockTradingWarrantyFragmentBinding12.FlutterError.IsEnabledMessage();
            StockTradingWarrantyFragmentBinding stockTradingWarrantyFragmentBinding13 = stockTradingWarrantyFragment.ColorUtilsCompanion;
            if (stockTradingWarrantyFragmentBinding13 == null) {
                int i11 = IsEnabledMessageCompanion + 41;
                FlutterError = i11 % 128;
                if (i11 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingWarrantyFragmentBinding = stockTradingWarrantyFragmentBinding13;
            }
            stockTradingWarrantyFragmentBinding.ColorUtilsCompanion.IsEnabledMessage();
        } else {
            if (!(stockTradingWarrantyState instanceof StockTradingWarrantyState.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            int i12 = FlutterError + 117;
            int i13 = i12 % 128;
            IsEnabledMessageCompanion = i13;
            int i14 = i12 % 2;
            StockTradingWarrantyFragmentBinding stockTradingWarrantyFragmentBinding14 = stockTradingWarrantyFragment.ColorUtilsCompanion;
            if (stockTradingWarrantyFragmentBinding14 == null) {
                int i15 = i13 + 33;
                FlutterError = i15 % 128;
                int i16 = i15 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingWarrantyFragmentBinding14 = null;
            }
            ShimmerFrameLayout shimmerFrameLayout5 = stockTradingWarrantyFragmentBinding14.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(shimmerFrameLayout5, "");
            ExtentionsKt.FlutterError(shimmerFrameLayout5);
            StockTradingWarrantyFragmentBinding stockTradingWarrantyFragmentBinding15 = stockTradingWarrantyFragment.ColorUtilsCompanion;
            if (stockTradingWarrantyFragmentBinding15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingWarrantyFragmentBinding15 = null;
            }
            ShimmerFrameLayout shimmerFrameLayout6 = stockTradingWarrantyFragmentBinding15.FlutterError;
            Intrinsics.checkNotNullExpressionValue(shimmerFrameLayout6, "");
            ExtentionsKt.FlutterError(shimmerFrameLayout6);
            StockTradingWarrantyFragmentBinding stockTradingWarrantyFragmentBinding16 = stockTradingWarrantyFragment.ColorUtilsCompanion;
            if (stockTradingWarrantyFragmentBinding16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingWarrantyFragmentBinding16 = null;
            }
            StockTradingWarrantyState.Success success = (StockTradingWarrantyState.Success) stockTradingWarrantyState;
            stockTradingWarrantyFragmentBinding16.IsEnabledMessageCompanion.setText(success.getWarranty().getValueLimit());
            StockTradingWarrantyFragmentBinding stockTradingWarrantyFragmentBinding17 = stockTradingWarrantyFragment.ColorUtilsCompanion;
            if (stockTradingWarrantyFragmentBinding17 == null) {
                int i17 = IsEnabledMessageCompanion + 81;
                FlutterError = i17 % 128;
                if (i17 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i18 = 5 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                }
                stockTradingWarrantyFragmentBinding17 = null;
            }
            stockTradingWarrantyFragmentBinding17.ColorUtils.setText(success.getWarranty().getValueRequired());
            StockTradingWarrantyFragmentBinding stockTradingWarrantyFragmentBinding18 = stockTradingWarrantyFragment.ColorUtilsCompanion;
            if (stockTradingWarrantyFragmentBinding18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockTradingWarrantyFragmentBinding18 = null;
            }
            SomaTextView somaTextView5 = stockTradingWarrantyFragmentBinding18.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaTextView5, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView5}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            StockTradingWarrantyFragmentBinding stockTradingWarrantyFragmentBinding19 = stockTradingWarrantyFragment.ColorUtilsCompanion;
            if (stockTradingWarrantyFragmentBinding19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockTradingWarrantyFragmentBinding = stockTradingWarrantyFragmentBinding19;
            }
            SomaTextView somaTextView6 = stockTradingWarrantyFragmentBinding.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView6, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView6}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            int i19 = IsEnabledMessageCompanion + 29;
            FlutterError = i19 % 128;
            int i20 = i19 % 2;
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTradingWarrantyFragment stockTradingWarrantyFragment, StockTradingWarrantyState stockTradingWarrantyState) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(stockTradingWarrantyFragment, stockTradingWarrantyState);
        }
        ColorUtilsCompanion(stockTradingWarrantyFragment, stockTradingWarrantyState);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
