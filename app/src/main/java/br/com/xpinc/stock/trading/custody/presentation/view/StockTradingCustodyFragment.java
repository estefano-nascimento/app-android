package br.com.xpinc.stock.trading.custody.presentation.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.view.MutableLiveData;
import br.com.xp.repository.BuildConfig;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.stock.trading.custody.databinding.StockTradingCustodyFragmentBinding;
import br.com.xpinc.stock.trading.custody.presentation.model.StockCustodyState;
import br.com.xpinc.stock.trading.custody.presentation.model.StockTradingCustodyUiModel;
import br.com.xpinc.stock.trading.custody.presentation.view.adapter.StockCustodyAdapter;
import br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel;
import com.facetec.sdk.fp;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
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
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 !2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0003J#\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00122\u0006\u0010\u0005\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0017\u001a\u00020\u00168CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u0014\u001a\u00020\u001b8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001d\u001a\u00020\u001f8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0010\u0010 "}, d2 = {"Lbr/com/xpinc/stock/trading/custody/presentation/view/StockTradingCustodyFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "FlutterError", "Lbr/com/xpinc/stock/trading/custody/presentation/model/StockTradingCustodyUiModel;", "", "", "ColorUtils", "(Lbr/com/xpinc/stock/trading/custody/presentation/model/StockTradingCustodyUiModel;)Ljava/util/List;", "Lbr/com/xpinc/stock/trading/custody/presentation/viewmodel/StockTradingCustodyViewModel;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/trading/custody/presentation/viewmodel/StockTradingCustodyViewModel;", "Lbr/com/xpinc/stock/trading/custody/presentation/view/adapter/StockCustodyAdapter;", "Lkotlin/Lazy;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/trading/custody/presentation/view/adapter/StockCustodyAdapter;", "Lbr/com/xpinc/stock/trading/custody/databinding/StockTradingCustodyFragmentBinding;", "Lbr/com/xpinc/stock/trading/custody/databinding/StockTradingCustodyFragmentBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingCustodyFragment extends BaseMvvmFragment {
    private static int ColorUtils = 0;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private final FragmentViewModelDelegate ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private StockTradingCustodyFragmentBinding IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.trading.custody.presentation.view.StockTradingCustodyFragment$$ExternalSyntheticLambda1
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 105;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            StockCustodyAdapter stockCustodyAdapterColorUtilsCompanion = StockTradingCustodyFragment.ColorUtilsCompanion();
            int i4 = ColorUtilsCompanion + 57;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return stockCustodyAdapterColorUtilsCompanion;
        }
    });
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage = {Reflection.property1(new PropertyReference1Impl(StockTradingCustodyFragment.class, "vm", "getVm()Lbr/com/xpinc/stock/trading/custody/presentation/viewmodel/StockTradingCustodyViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i4;
        int i8 = i6 | i7;
        int i9 = ~i;
        int i10 = ~((~i6) | i7);
        int i11 = i4 + i + i3 + (1977613057 * i5) + (454551927 * i2);
        int i12 = i11 * i11;
        int i13 = (1378041352 * i4) + 473956352 + (953991674 * i) + (212024839 * i8) + (i9 * (-212024839)) + ((-212024839) * i10) + (1166016512 * i3) + ((-981467136) * i5) + ((-830472192) * i2) + ((-499122176) * i12);
        int i14 = (i4 * (-1131120504)) + 246467939 + (i * (-1131119078)) + (i8 * (-713)) + (i9 * 713) + (i10 * 713) + (i3 * (-1131119791)) + (i5 * (-1039407535)) + (i2 * 1820920743) + (i12 * 1447034880);
        return i13 + ((i14 * i14) * 1170210816) != 1 ? FlutterError(objArr) : IsEnabledMessage(objArr);
    }

    public StockTradingCustodyFragment() {
        final StockTradingCustodyFragment stockTradingCustodyFragment = this;
        this.ColorUtilsCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(StockTradingCustodyViewModel.class), stockTradingCustodyFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.trading.custody.presentation.view.StockTradingCustodyFragment$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            private DaggerViewModelFactory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 115;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = stockTradingCustodyFragment.getFactory();
                int i4 = ColorUtilsCompanion + 25;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return factory;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 57;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessage = IsEnabledMessage();
                if (i3 != 0) {
                    int i4 = 14 / 0;
                }
                return daggerViewModelFactoryIsEnabledMessage;
            }
        });
    }

    static {
        int i = ToggleMessage + 109;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    private final StockTradingCustodyViewModel IsEnabledMessageCompanion() {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        StockTradingCustodyFragment stockTradingCustodyFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            fragmentViewModelDelegate = this.ColorUtilsCompanion;
            stockTradingCustodyFragment = this;
            kProperty = IsEnabledMessage[1];
        } else {
            fragmentViewModelDelegate = this.ColorUtilsCompanion;
            stockTradingCustodyFragment = this;
            kProperty = IsEnabledMessage[0];
        }
        return (StockTradingCustodyViewModel) fragmentViewModelDelegate.FlutterError(stockTradingCustodyFragment, kProperty);
    }

    private final StockCustodyAdapter IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        StockCustodyAdapter stockCustodyAdapter = (StockCustodyAdapter) this.ColorUtils.getValue();
        int i4 = ColorUtils + 23;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return stockCustodyAdapter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final StockCustodyAdapter ColorUtils() {
        int i = 2 % 2;
        StockCustodyAdapter stockCustodyAdapter = new StockCustodyAdapter();
        int i2 = ColorUtils + 73;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 34 / 0;
        }
        return stockCustodyAdapter;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/trading/custody/presentation/view/StockTradingCustodyFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/custody/presentation/view/StockTradingCustodyFragment;", "FlutterError", "()Lbr/com/xpinc/stock/trading/custody/presentation/view/StockTradingCustodyFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        public static StockTradingCustodyFragment FlutterError() {
            int i = 2 % 2;
            StockTradingCustodyFragment stockTradingCustodyFragment = new StockTradingCustodyFragment();
            int i2 = ColorUtils + 59;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return stockTradingCustodyFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        StockTradingCustodyFragmentBinding stockTradingCustodyFragmentBindingIsEnabledMessageCompanion = StockTradingCustodyFragmentBinding.IsEnabledMessageCompanion(p0, p1);
        this.IsEnabledMessage = stockTradingCustodyFragmentBindingIsEnabledMessageCompanion;
        StockTradingCustodyFragmentBinding stockTradingCustodyFragmentBinding = null;
        if (stockTradingCustodyFragmentBindingIsEnabledMessageCompanion == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApi + 13;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            stockTradingCustodyFragmentBindingIsEnabledMessageCompanion = null;
        }
        stockTradingCustodyFragmentBindingIsEnabledMessageCompanion.setLifecycleOwner(this);
        getLifecycle().addObserver(IsEnabledMessageCompanion());
        StockTradingCustodyFragmentBinding stockTradingCustodyFragmentBinding2 = this.IsEnabledMessage;
        if (stockTradingCustodyFragmentBinding2 == null) {
            int i6 = WakelockPlusApi + 55;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i8 = ColorUtils + 65;
            WakelockPlusApi = i8 % 128;
            int i9 = i8 % 2;
        } else {
            stockTradingCustodyFragmentBinding = stockTradingCustodyFragmentBinding2;
        }
        return stockTradingCustodyFragmentBinding.getRoot();
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockTradingCustodyFragment stockTradingCustodyFragment = (StockTradingCustodyFragment) objArr[0];
        View view = (View) objArr[1];
        Bundle bundle = (Bundle) objArr[2];
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(view, "");
            super.onViewCreated(view, bundle);
            stockTradingCustodyFragment.FlutterError();
            StockTradingCustodyFragmentBinding stockTradingCustodyFragmentBinding = stockTradingCustodyFragment.IsEnabledMessage;
            throw null;
        }
        Intrinsics.checkNotNullParameter(view, "");
        super.onViewCreated(view, bundle);
        stockTradingCustodyFragment.FlutterError();
        StockTradingCustodyFragmentBinding stockTradingCustodyFragmentBinding2 = stockTradingCustodyFragment.IsEnabledMessage;
        if (stockTradingCustodyFragmentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockTradingCustodyFragmentBinding2 = null;
        }
        stockTradingCustodyFragmentBinding2.IsEnabledMessageCompanion.setAdapter(stockTradingCustodyFragment.IsEnabledMessage());
        int i3 = WakelockPlusApi + 47;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 62 / 0;
        }
        return null;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        ((MutableLiveData) StockTradingCustodyViewModel.FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{IsEnabledMessageCompanion()}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 874258507, -874258503, fp.AnonymousClass4.ColorUtils())).observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.view.StockTradingCustodyFragment$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 65;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockTradingCustodyFragment.IsEnabledMessage(this.ColorUtils, (StockCustodyState) obj);
                int i5 = IsEnabledMessage + 43;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 5 / 0;
                }
                return unitIsEnabledMessage;
            }
        }));
        int i2 = WakelockPlusApi + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0070 A[PHI: r4
      0x0070: PHI (r4v29 br.com.xpinc.stock.trading.custody.databinding.StockTradingCustodyFragmentBinding) = 
      (r4v25 br.com.xpinc.stock.trading.custody.databinding.StockTradingCustodyFragmentBinding)
      (r4v30 br.com.xpinc.stock.trading.custody.databinding.StockTradingCustodyFragmentBinding)
     binds: [B:22:0x0063, B:19:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessage(java.lang.Object[] r12) {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.custody.presentation.view.StockTradingCustodyFragment.IsEnabledMessage(java.lang.Object[]):java.lang.Object");
    }

    private static List<List<String>> ColorUtils(StockTradingCustodyUiModel p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List<List<String>> listListOf = CollectionsKt.listOf((Object[]) new List[]{CollectionsKt.listOf((Object[]) new String[]{p0.getPositionLabel(), p0.getPositionValue()}), CollectionsKt.listOf((Object[]) new String[]{p0.getAveragePriceLabel(), p0.getAveragePriceValue()}), CollectionsKt.listOf((Object[]) new String[]{p0.getGainLossLabel(), p0.getGainLossValue()}), CollectionsKt.listOf((Object[]) new String[]{p0.getTotalLabel(), p0.getTotalValue()})});
        int i4 = WakelockPlusApi + 113;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 34 / 0;
        }
        return listListOf;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        FlutterError(1034700536, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -1034700536, new Object[]{this, p0, p1}, BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion);
    }

    private static final Unit FlutterError(StockTradingCustodyFragment stockTradingCustodyFragment, StockCustodyState stockCustodyState) {
        return (Unit) FlutterError(158941185, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -158941184, new Object[]{stockTradingCustodyFragment, stockCustodyState}, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
    }

    public static /* synthetic */ StockCustodyAdapter ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockCustodyAdapter stockCustodyAdapterColorUtils = ColorUtils();
        int i4 = ColorUtils + 95;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return stockCustodyAdapterColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingCustodyFragment stockTradingCustodyFragment, StockCustodyState stockCustodyState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        Unit unit = (Unit) FlutterError(158941185, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -158941184, new Object[]{stockTradingCustodyFragment, stockCustodyState}, BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion);
        int i4 = WakelockPlusApi + 53;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }
}
