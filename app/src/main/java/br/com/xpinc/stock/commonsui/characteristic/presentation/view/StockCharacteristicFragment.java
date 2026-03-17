package br.com.xpinc.stock.commonsui.characteristic.presentation.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.commonsui.characteristic.databinding.StockCharacteristicFragmentBinding;
import br.com.xpinc.stock.commonsui.characteristic.presentation.model.StockCharacteristicState;
import br.com.xpinc.stock.commonsui.characteristic.presentation.view.adapter.StockCharacteristicListAdapter;
import br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel;
import br.com.xpinc.stock.shared.R;
import com.pichillilorenzo.flutter_inappwebview_android.types.UserContentController;
import com.xpinc.soma.typography.SomaTextView;
import io.ktor.client.request.BuildersKt;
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
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003R\u001b\u0010\u0016\u001a\u00020\u00128CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00178\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u001b\u0010\u001b\u001a\u00020\u001a8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0016\u0010\u001d"}, d2 = {"Lbr/com/xpinc/stock/commonsui/characteristic/presentation/view/StockCharacteristicFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "WakelockPlusApi", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/commonsui/characteristic/presentation/viewmodel/StockCharacteristicViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "FlutterError", "()Lbr/com/xpinc/stock/commonsui/characteristic/presentation/viewmodel/StockCharacteristicViewModel;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/commonsui/characteristic/databinding/StockCharacteristicFragmentBinding;", "Lbr/com/xpinc/stock/commonsui/characteristic/databinding/StockCharacteristicFragmentBinding;", "ColorUtils", "Lbr/com/xpinc/stock/commonsui/characteristic/presentation/view/adapter/StockCharacteristicListAdapter;", "IsEnabledMessage", "Lkotlin/Lazy;", "()Lbr/com/xpinc/stock/commonsui/characteristic/presentation/view/adapter/StockCharacteristicListAdapter;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockCharacteristicFragment extends BaseMvvmFragment {
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.property1(new PropertyReference1Impl(StockCharacteristicFragment.class, "viewModel", "getViewModel()Lbr/com/xpinc/stock/commonsui/characteristic/presentation/viewmodel/StockCharacteristicViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private StockCharacteristicFragmentBinding ColorUtils;
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.commonsui.characteristic.presentation.view.StockCharacteristicFragment$$ExternalSyntheticLambda1
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 25;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                StockCharacteristicFragment.IsEnabledMessage();
                throw null;
            }
            StockCharacteristicListAdapter stockCharacteristicListAdapterIsEnabledMessage = StockCharacteristicFragment.IsEnabledMessage();
            int i3 = ColorUtilsCompanion + 3;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 61 / 0;
            }
            return stockCharacteristicListAdapterIsEnabledMessage;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FragmentViewModelDelegate ColorUtilsCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i4;
        int i9 = ~(i7 | i8);
        int i10 = (~(i7 | i5)) | i9 | (~(i8 | i5));
        int i11 = ~i5;
        int i12 = (~(i11 | i8 | i6)) | (~(i7 | i11 | i4));
        int i13 = i6 + i4 + i3 + ((-195996979) * i) + ((-904719387) * i2);
        int i14 = i13 * i13;
        int i15 = (i6 * 1886715248) + 940376064 + (1886715248 * i4) + (i10 * (-42925423)) + (i9 * (-42925423)) + ((-42925423) * i12) + (1843789824 * i3) + ((-1389494272) * i) + (1623064576 * i2) + (1510801408 * i14);
        int i16 = (i6 * 1590984816) + 1398186415 + (i4 * 1590984816) + (i10 * 737) + (i9 * 737) + (i12 * 737) + (i3 * 1590985553) + (i * (-1025631779)) + (i2 * 1121679989) + (i14 * 622657536);
        return i15 + ((i16 * i16) * (-1928134656)) != 1 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    public StockCharacteristicFragment() {
        final StockCharacteristicFragment stockCharacteristicFragment = this;
        this.ColorUtilsCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(StockCharacteristicViewModel.class), stockCharacteristicFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.commonsui.characteristic.presentation.view.StockCharacteristicFragment$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory ColorUtils() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 49;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    return stockCharacteristicFragment.getFactory();
                }
                stockCharacteristicFragment.getFactory();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 3;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtils = ColorUtils();
                int i4 = IsEnabledMessageCompanion + 67;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryColorUtils;
            }
        });
    }

    public static final /* synthetic */ StockCharacteristicViewModel IsEnabledMessage(StockCharacteristicFragment stockCharacteristicFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockCharacteristicViewModel stockCharacteristicViewModelFlutterError = stockCharacteristicFragment.FlutterError();
        int i4 = ToggleMessageCompanion + 19;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return stockCharacteristicViewModelFlutterError;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lbr/com/xpinc/stock/commonsui/characteristic/presentation/view/StockCharacteristicFragment$Companion;", "", "<init>", "()V", "STOCK_QUOTE_NAME", "", "STOCK_CHARACTERISTIC_THEME", "newInstance", "Lbr/com/xpinc/stock/commonsui/characteristic/presentation/view/StockCharacteristicFragment;", "theme", "", "quoteName", "characteristic_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        public static /* synthetic */ StockCharacteristicFragment ColorUtils(String str) {
            int i = 2 % 2;
            int i2 = ColorUtils + 73;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            StockCharacteristicFragment stockCharacteristicFragmentColorUtils = ColorUtils(R.style.ColorUtilsCompanion, str);
            int i4 = FlutterError + 65;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 8 / 0;
            }
            return stockCharacteristicFragmentColorUtils;
        }

        public static StockCharacteristicFragment ColorUtils(int i, String str) {
            int i2 = 2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            StockCharacteristicFragment stockCharacteristicFragment = new StockCharacteristicFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("stock_characteristic_theme", i);
            bundle.putString("stock_quote", str);
            stockCharacteristicFragment.setArguments(bundle);
            int i3 = ColorUtils + 45;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 3 / 0;
            }
            return stockCharacteristicFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = WakelockPlusApi + 67;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    private final StockCharacteristicViewModel FlutterError() {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        StockCharacteristicFragment stockCharacteristicFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            fragmentViewModelDelegate = this.ColorUtilsCompanion;
            stockCharacteristicFragment = this;
            kProperty = ColorUtils[1];
        } else {
            fragmentViewModelDelegate = this.ColorUtilsCompanion;
            stockCharacteristicFragment = this;
            kProperty = ColorUtils[0];
        }
        return (StockCharacteristicViewModel) fragmentViewModelDelegate.FlutterError(stockCharacteristicFragment, kProperty);
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockCharacteristicFragment stockCharacteristicFragment = (StockCharacteristicFragment) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockCharacteristicListAdapter stockCharacteristicListAdapter = (StockCharacteristicListAdapter) stockCharacteristicFragment.IsEnabledMessage.getValue();
        int i4 = FlutterError + 27;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return stockCharacteristicListAdapter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final StockCharacteristicListAdapter ColorUtils() {
        int i = 2 % 2;
        StockCharacteristicListAdapter stockCharacteristicListAdapter = new StockCharacteristicListAdapter();
        int i2 = FlutterError + 103;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 29 / 0;
        }
        return stockCharacteristicListAdapter;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            super.onCreate(p0);
            getLifecycle().addObserver(FlutterError());
            int i3 = FlutterError + 97;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 36 / 0;
                return;
            }
            return;
        }
        super.onCreate(p0);
        getLifecycle().addObserver(FlutterError());
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        StockCharacteristicFragmentBinding stockCharacteristicFragmentBindingColorUtilsCompanion = StockCharacteristicFragmentBinding.ColorUtilsCompanion(p0.cloneInContext(new ContextThemeWrapper(getActivity(), FlutterError().ColorUtils())), p1);
        this.ColorUtils = stockCharacteristicFragmentBindingColorUtilsCompanion;
        StockCharacteristicFragmentBinding stockCharacteristicFragmentBinding = null;
        if (stockCharacteristicFragmentBindingColorUtilsCompanion == null) {
            int i2 = ToggleMessageCompanion + 53;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ToggleMessageCompanion + 5;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            stockCharacteristicFragmentBindingColorUtilsCompanion = null;
        }
        stockCharacteristicFragmentBindingColorUtilsCompanion.setLifecycleOwner(this);
        getLifecycle().addObserver(FlutterError());
        StockCharacteristicFragmentBinding stockCharacteristicFragmentBinding2 = this.ColorUtils;
        if (stockCharacteristicFragmentBinding2 == null) {
            int i6 = FlutterError + 25;
            ToggleMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i7 = 54 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            stockCharacteristicFragmentBinding2 = null;
        }
        stockCharacteristicFragmentBinding2.IsEnabledMessage.setAdapter((StockCharacteristicListAdapter) IsEnabledMessage(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), new Object[]{this}, 724666137, UserContentController.AnonymousClass2.ColorUtilsCompanion(), -724666136));
        IsEnabledMessage(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), new Object[]{this}, -1110246797, UserContentController.AnonymousClass2.ColorUtilsCompanion(), 1110246797);
        WakelockPlusApi();
        StockCharacteristicFragmentBinding stockCharacteristicFragmentBinding3 = this.ColorUtils;
        if (stockCharacteristicFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            stockCharacteristicFragmentBinding = stockCharacteristicFragmentBinding3;
        }
        return stockCharacteristicFragmentBinding.getRoot();
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 45;
        FlutterError = i3 % 128;
        StockCharacteristicFragmentBinding stockCharacteristicFragmentBinding = null;
        if (i3 % 2 != 0) {
            stockCharacteristicFragmentBinding.hashCode();
            throw null;
        }
        StockCharacteristicFragmentBinding stockCharacteristicFragmentBinding2 = this.ColorUtils;
        if (stockCharacteristicFragmentBinding2 == null) {
            int i4 = i2 + 7;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 != 0) {
                int i6 = 18 / 0;
            }
        } else {
            stockCharacteristicFragmentBinding = stockCharacteristicFragmentBinding2;
        }
        stockCharacteristicFragmentBinding.IsEnabledMessage.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: br.com.xpinc.stock.commonsui.characteristic.presentation.view.StockCharacteristicFragment$setupView$1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView p0, int p1) {
                int i7 = 2 % 2;
                int i8 = FlutterError + 65;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                super.onScrollStateChanged(p0, p1);
                if (p1 != 0) {
                    StockCharacteristicFragment.IsEnabledMessage(this.IsEnabledMessage).ColorUtilsCompanion();
                    return;
                }
                StockCharacteristicViewModel.ColorUtilsCompanion(new Object[]{StockCharacteristicFragment.IsEnabledMessage(this.IsEnabledMessage)}, 1813478150, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), -1813478149);
                int i10 = ColorUtilsCompanion + 71;
                FlutterError = i10 % 128;
                int i11 = i10 % 2;
            }
        });
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final StockCharacteristicFragment stockCharacteristicFragment = (StockCharacteristicFragment) objArr[0];
        int i = 2 % 2;
        stockCharacteristicFragment.FlutterError().IsEnabledMessage().observe(stockCharacteristicFragment.getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.commonsui.characteristic.presentation.view.StockCharacteristicFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 99;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockCharacteristicFragment.IsEnabledMessage(this.IsEnabledMessageCompanion, (StockCharacteristicState) obj);
                int i5 = ColorUtils + 11;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        }));
        int i2 = FlutterError + 19;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(StockCharacteristicFragment stockCharacteristicFragment, StockCharacteristicState stockCharacteristicState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockCharacteristicFragment, "");
        StockCharacteristicFragmentBinding stockCharacteristicFragmentBinding = null;
        if (stockCharacteristicState instanceof StockCharacteristicState.Success) {
            int i2 = FlutterError + 57;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            StockCharacteristicFragmentBinding stockCharacteristicFragmentBinding2 = stockCharacteristicFragment.ColorUtils;
            if (stockCharacteristicFragmentBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockCharacteristicFragmentBinding2 = null;
            }
            RecyclerView recyclerView = stockCharacteristicFragmentBinding2.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "");
            KotlinExtensionsKt.ColorUtilsCompanion(recyclerView);
            StockCharacteristicFragmentBinding stockCharacteristicFragmentBinding3 = stockCharacteristicFragment.ColorUtils;
            if (stockCharacteristicFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockCharacteristicFragmentBinding = stockCharacteristicFragmentBinding3;
            }
            SomaTextView somaTextView = stockCharacteristicFragmentBinding.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            ((StockCharacteristicListAdapter) IsEnabledMessage(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), new Object[]{stockCharacteristicFragment}, 724666137, UserContentController.AnonymousClass2.ColorUtilsCompanion(), -724666136)).IsEnabledMessageCompanion(((StockCharacteristicState.Success) stockCharacteristicState).getList());
        } else {
            if (!Intrinsics.areEqual(stockCharacteristicState, StockCharacteristicState.Empty.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            StockCharacteristicFragmentBinding stockCharacteristicFragmentBinding4 = stockCharacteristicFragment.ColorUtils;
            if (stockCharacteristicFragmentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockCharacteristicFragmentBinding4 = null;
            }
            RecyclerView recyclerView2 = stockCharacteristicFragmentBinding4.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(recyclerView2, "");
            ExtentionsKt.FlutterError(recyclerView2);
            StockCharacteristicFragmentBinding stockCharacteristicFragmentBinding5 = stockCharacteristicFragment.ColorUtils;
            if (stockCharacteristicFragmentBinding5 == null) {
                int i4 = ToggleMessageCompanion + 89;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                stockCharacteristicFragmentBinding = stockCharacteristicFragmentBinding5;
            }
            SomaTextView somaTextView2 = stockCharacteristicFragmentBinding.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
            KotlinExtensionsKt.ColorUtilsCompanion(somaTextView2);
        }
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessageCompanion() {
        int iColorUtilsCompanion = UserContentController.AnonymousClass2.ColorUtilsCompanion();
        IsEnabledMessage(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), new Object[]{this}, -1110246797, iColorUtilsCompanion, 1110246797);
    }

    private final StockCharacteristicListAdapter ColorUtilsCompanion() {
        return (StockCharacteristicListAdapter) IsEnabledMessage(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), new Object[]{this}, 724666137, UserContentController.AnonymousClass2.ColorUtilsCompanion(), -724666136);
    }

    public static /* synthetic */ StockCharacteristicListAdapter IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockCharacteristicListAdapter stockCharacteristicListAdapterColorUtils = ColorUtils();
        int i4 = ToggleMessageCompanion + 35;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return stockCharacteristicListAdapterColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockCharacteristicFragment stockCharacteristicFragment, StockCharacteristicState stockCharacteristicState) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(stockCharacteristicFragment, stockCharacteristicState);
        if (i3 == 0) {
            int i4 = 31 / 0;
        }
        int i5 = ToggleMessageCompanion + 29;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return unitColorUtils;
    }
}
