package br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.SearchView;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.TransitionManager;
import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.R;
import br.com.xpinc.stock.analysis.R;
import br.com.xpinc.stock.analysis.databinding.FragmentSymbolSearchBinding;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.adapter.SelectedSymbolSearchAdapter;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.adapter.SymbolSearchAdapter;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import br.com.xpinc.stock.widget.xpviewcomponents.XPStatusView;
import com.samsung.android.sdk.samsungpay.v2.card.CardManager$$ExternalSyntheticLambda10;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 72\u00020\u00012\u00020\u0002:\u00017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u001f\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u0019\u0010\u001b\u001a\u00020\u001e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001b\u0010\u001fJ\u0019\u0010\u001c\u001a\u00020\u001e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001c\u0010\u001fR\"\u0010!\u001a\u00020 8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001b\u0010\u001b\u001a\u00020'8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020,8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b*\u0010-R\u0016\u0010\u001c\u001a\u00020/8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u001b\u00100R\u0016\u0010*\u001a\u0002018\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0017\u00102R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u0010(\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b.\u00106"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/SymbolSearchFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "Landroidx/appcompat/widget/SearchView$OnQueryTextListener;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "Landroid/view/Menu;", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "(Landroid/view/Menu;Landroid/view/MenuInflater;)V", "Landroidx/appcompat/widget/SearchView;", "IsEnabledMessage", "(Landroidx/appcompat/widget/SearchView;)V", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "", "", "(Ljava/lang/String;)Z", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "getReporter", "()Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "setReporter", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/SymbolSearchViewModel;", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "FlutterError", "()Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/SymbolSearchViewModel;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/adapter/SymbolSearchAdapter;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/adapter/SymbolSearchAdapter;", "ColorUtils", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/adapter/SelectedSymbolSearchAdapter;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/adapter/SelectedSymbolSearchAdapter;", "Lbr/com/xpinc/stock/analysis/databinding/FragmentSymbolSearchBinding;", "Lbr/com/xpinc/stock/analysis/databinding/FragmentSymbolSearchBinding;", "ToggleMessage", "Landroidx/appcompat/widget/SearchView;", "Lio/reactivex/disposables/Disposable;", "Lio/reactivex/disposables/Disposable;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SymbolSearchFragment extends BaseMvvmFragment implements SearchView.OnQueryTextListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessageCompanion = {Reflection.property1(new PropertyReference1Impl(SymbolSearchFragment.class, "vm", "getVm()Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/SymbolSearchViewModel;", 0))};
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Disposable Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private SelectedSymbolSearchAdapter IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private SymbolSearchAdapter ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private FragmentSymbolSearchBinding FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final FragmentViewModelDelegate ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private SearchView IsEnabledMessage;

    @Inject
    public IReporter reporter;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~((~i5) | i7);
        int i9 = ~i3;
        int i10 = ~(i9 | i4);
        int i11 = ~(i7 | i3);
        int i12 = i8 | i10 | i11;
        int i13 = ~(i9 | i7 | i5);
        int i14 = (~(i5 | i7)) | i10 | i11;
        int i15 = i3 + i4 + i + (2052055731 * i6) + (1687666023 * i2);
        int i16 = i15 * i15;
        int i17 = (i3 * (-1966771951)) + 1000013824 + ((-1966771951) * i4) + ((-617538080) * i12) + ((-926307120) * i13) + (308769040 * i14) + (2019426304 * i) + (632946688 * i6) + ((-741212160) * i2) + (2121465856 * i16);
        int i18 = (i3 * 1533266457) + 1248777597 + (i4 * 1533266457) + (i12 * (-800)) + (i13 * (-1200)) + (i14 * 400) + (i * 1533266057) + (i6 * 706030027) + (i2 * 1023530015) + (i16 * (-2088042496));
        int i19 = i17 + (i18 * i18 * 1434255360);
        return i19 != 1 ? i19 != 2 ? i19 != 3 ? i19 != 4 ? FlutterError(objArr) : IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
    }

    public SymbolSearchFragment() {
        final SymbolSearchFragment symbolSearchFragment = this;
        this.ColorUtilsCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(SymbolSearchViewModel.class), symbolSearchFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            private DaggerViewModelFactory FlutterError() {
                int i = 2 % 2;
                int i2 = ColorUtils + 39;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = symbolSearchFragment.getFactory();
                int i4 = IsEnabledMessage + 99;
                ColorUtils = i4 % 128;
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
                int i2 = IsEnabledMessage + 125;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryFlutterError = FlutterError();
                int i4 = IsEnabledMessage + 101;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 45 / 0;
                }
                return daggerViewModelFactoryFlutterError;
            }
        });
    }

    public static final /* synthetic */ FragmentSymbolSearchBinding FlutterError(SymbolSearchFragment symbolSearchFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        FragmentSymbolSearchBinding fragmentSymbolSearchBinding = symbolSearchFragment.FlutterError;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 1;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return fragmentSymbolSearchBinding;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/SymbolSearchFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/SymbolSearchFragment;", "FlutterError", "()Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/SymbolSearchFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static SymbolSearchFragment FlutterError() {
            int i = 2 % 2;
            SymbolSearchFragment symbolSearchFragment = new SymbolSearchFragment();
            int i2 = IsEnabledMessageCompanion + 43;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return symbolSearchFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final IReporter getReporter() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 109;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        IReporter iReporter = this.reporter;
        if (iReporter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 35;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return iReporter;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = WakelockPlusApiCodec + 101;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public final SymbolSearchViewModel FlutterError() {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        SymbolSearchFragment symbolSearchFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            fragmentViewModelDelegate = this.ColorUtilsCompanion;
            symbolSearchFragment = this;
            kProperty = IsEnabledMessageCompanion[1];
        } else {
            fragmentViewModelDelegate = this.ColorUtilsCompanion;
            symbolSearchFragment = this;
            kProperty = IsEnabledMessageCompanion[0];
        }
        SymbolSearchViewModel symbolSearchViewModel = (SymbolSearchViewModel) fragmentViewModelDelegate.FlutterError(symbolSearchFragment, kProperty);
        int i3 = WakelockPlusApi + 115;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return symbolSearchViewModel;
        }
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 21;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        getLifecycle().addObserver(FlutterError());
        int i4 = ToggleMessageCompanion + 11;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 24 / 0;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 25;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentSymbolSearchBinding fragmentSymbolSearchBinding = (FragmentSymbolSearchBinding) DataBindingUtil.inflate(p0, R.layout.WakelockPlusApi, p1, false);
        this.FlutterError = fragmentSymbolSearchBinding;
        FragmentSymbolSearchBinding fragmentSymbolSearchBinding2 = null;
        if (fragmentSymbolSearchBinding == null) {
            int i4 = WakelockPlusApi + 25;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentSymbolSearchBinding = null;
        }
        fragmentSymbolSearchBinding.setLifecycleOwner(this);
        FragmentSymbolSearchBinding fragmentSymbolSearchBinding3 = this.FlutterError;
        if (fragmentSymbolSearchBinding3 == null) {
            int i6 = WakelockPlusApi + 47;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentSymbolSearchBinding3 = null;
        }
        fragmentSymbolSearchBinding3.ColorUtilsCompanion(FlutterError());
        setHasOptionsMenu(true);
        FragmentSymbolSearchBinding fragmentSymbolSearchBinding4 = this.FlutterError;
        if (fragmentSymbolSearchBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragmentSymbolSearchBinding2 = fragmentSymbolSearchBinding4;
        }
        View root = fragmentSymbolSearchBinding2.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 33;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            super.onDestroyView();
            FlutterError().onDestroy();
        } else {
            super.onDestroyView();
            FlutterError().onDestroy();
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu p0, MenuInflater p1) {
        SearchView searchView;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            int i2 = WakelockPlusApi + 79;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            MenuInflater menuInflater = activity.getMenuInflater();
            if (menuInflater != null) {
                menuInflater.inflate(R.menu.IsEnabledMessage, p0);
            }
        }
        MenuItem menuItemFindItem = p0.findItem(R.id.ColorUtilsCompanion);
        View actionView = menuItemFindItem != null ? menuItemFindItem.getActionView() : null;
        if (actionView instanceof SearchView) {
            int i4 = ToggleMessageCompanion + 85;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 != 0) {
                searchView = (SearchView) actionView;
                int i5 = 64 / 0;
            } else {
                searchView = (SearchView) actionView;
            }
        } else {
            searchView = null;
        }
        this.IsEnabledMessage = searchView;
        if (searchView != null) {
            int i6 = ToggleMessageCompanion + 21;
            WakelockPlusApi = i6 % 128;
            if (i6 % 2 != 0) {
                searchView.setOnQueryTextListener(this);
                throw null;
            }
            searchView.setOnQueryTextListener(this);
        }
        IsEnabledMessage(this.IsEnabledMessage);
        SearchView searchView2 = this.IsEnabledMessage;
        if (searchView2 != null) {
            int i7 = ToggleMessageCompanion + 59;
            WakelockPlusApi = i7 % 128;
            int i8 = i7 % 2;
            searchView2.setQueryHint(getResources().getString(R.string._BOUNDARY));
        }
        SearchView searchView3 = this.IsEnabledMessage;
        if (searchView3 != null) {
            int i9 = WakelockPlusApi + 85;
            ToggleMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            searchView3.setInputType(4096);
        }
        SearchView searchView4 = this.IsEnabledMessage;
        if (searchView4 != null) {
            searchView4.setIconified(false);
        }
        p0.setGroupVisible(R.id.CoroutineDebuggingKt, true);
    }

    private final void IsEnabledMessage(SearchView p0) {
        View childAt;
        LinearLayout linearLayout;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 23;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        if (p0 != null) {
            int i5 = i2 + 33;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            View childAt2 = p0.getChildAt(0);
            AutoCompleteTextView autoCompleteTextView = null;
            LinearLayout linearLayout2 = childAt2 instanceof LinearLayout ? (LinearLayout) childAt2 : null;
            if (linearLayout2 != null) {
                int i7 = WakelockPlusApi + 105;
                ToggleMessageCompanion = i7 % 128;
                childAt = i7 % 2 == 0 ? linearLayout2.getChildAt(4) : linearLayout2.getChildAt(2);
            } else {
                childAt = null;
            }
            if (childAt instanceof LinearLayout) {
                int i8 = ToggleMessageCompanion + 79;
                WakelockPlusApi = i8 % 128;
                if (i8 % 2 != 0) {
                    autoCompleteTextView.hashCode();
                    throw null;
                }
                linearLayout = (LinearLayout) childAt;
            } else {
                linearLayout = null;
            }
            View childAt3 = linearLayout != null ? linearLayout.getChildAt(1) : null;
            LinearLayout linearLayout3 = childAt3 instanceof LinearLayout ? (LinearLayout) childAt3 : null;
            View childAt4 = linearLayout3 != null ? linearLayout3.getChildAt(0) : null;
            if (childAt4 instanceof AutoCompleteTextView) {
                int i9 = ToggleMessageCompanion + 57;
                int i10 = i9 % 128;
                WakelockPlusApi = i10;
                int i11 = i9 % 2;
                int i12 = i10 + 15;
                ToggleMessageCompanion = i12 % 128;
                int i13 = i12 % 2;
                autoCompleteTextView = (AutoCompleteTextView) childAt4;
            }
            if (autoCompleteTextView != null) {
                autoCompleteTextView.setTextSize(0, getResources().getDimension(R.dimen.ColorUtils));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        int iColorUtils = R.drawable.ColorUtils();
        FlutterError(R.drawable.ColorUtils(), R.drawable.ColorUtils(), -596377319, 596377320, new Object[]{this}, iColorUtils, R.drawable.ColorUtils());
        int i4 = ToggleMessageCompanion + 91;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtils(br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment r5, br.com.xpinc.stock.exchange.model.QuoteSearchItem r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment.ToggleMessageCompanion
            int r1 = r1 + 9
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment.WakelockPlusApi = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 == 0) goto L25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchViewModel r1 = r5.FlutterError()
            r1.ColorUtilsCompanion(r6)
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.adapter.SelectedSymbolSearchAdapter r1 = r5.IsEnabledMessageCompanion
            r4 = 0
            int r4 = r4 / r4
            if (r1 != 0) goto L3a
            goto L36
        L25:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchViewModel r1 = r5.FlutterError()
            r1.ColorUtilsCompanion(r6)
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.adapter.SelectedSymbolSearchAdapter r1 = r5.IsEnabledMessageCompanion
            if (r1 != 0) goto L3a
        L36:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r1 = r2
        L3a:
            r1.notifyDataSetChanged()
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.adapter.SymbolSearchAdapter r5 = r5.ColorUtils
            if (r5 != 0) goto L45
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            goto L46
        L45:
            r2 = r5
        L46:
            r2.ColorUtils(r6)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            int r6 = br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment.ToggleMessageCompanion
            int r6 = r6 + 29
            int r1 = r6 % 128
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment.WakelockPlusApi = r1
            int r6 = r6 % r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment.ColorUtils(br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment, br.com.xpinc.stock.exchange.model.QuoteSearchItem):kotlin.Unit");
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 57;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SymbolSearchFragment symbolSearchFragment = (SymbolSearchFragment) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(symbolSearchFragment, "");
            IReporter reporter = symbolSearchFragment.getReporter();
            Intrinsics.checkNotNull(th);
            reporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(symbolSearchFragment, "");
        IReporter reporter2 = symbolSearchFragment.getReporter();
        Intrinsics.checkNotNull(th);
        reporter2.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003d A[PHI: r1
      0x003d: PHI (r1v6 androidx.appcompat.widget.SearchView) = (r1v5 androidx.appcompat.widget.SearchView), (r1v12 androidx.appcompat.widget.SearchView) binds: [B:8:0x003b, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessage(br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment r12, kotlin.Pair r13) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment.WakelockPlusApi
            int r1 = r1 + 77
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L29
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r3)
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchViewModel r1 = r12.FlutterError()
            java.lang.Object r4 = r13.getFirst()
            br.com.xpinc.stock.exchange.model.QuoteSearchItem r4 = (br.com.xpinc.stock.exchange.model.QuoteSearchItem) r4
            r1.IsEnabledMessage(r4)
            androidx.appcompat.widget.SearchView r1 = r12.IsEnabledMessage
            r4 = 76
            int r4 = r4 / r2
            if (r1 == 0) goto L43
            goto L3d
        L29:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r3)
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchViewModel r1 = r12.FlutterError()
            java.lang.Object r4 = r13.getFirst()
            br.com.xpinc.stock.exchange.model.QuoteSearchItem r4 = (br.com.xpinc.stock.exchange.model.QuoteSearchItem) r4
            r1.IsEnabledMessage(r4)
            androidx.appcompat.widget.SearchView r1 = r12.IsEnabledMessage
            if (r1 == 0) goto L43
        L3d:
            r4 = r3
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r1.setQuery(r4, r2)
        L43:
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchViewModel r1 = r12.FlutterError()
            r4 = 1
            java.lang.Object[] r10 = new java.lang.Object[r4]
            r10[r2] = r1
            int r5 = com.samsung.android.sdk.samsungpay.v2.card.CardManager$$ExternalSyntheticLambda10.FlutterError()
            int r9 = com.samsung.android.sdk.samsungpay.v2.card.CardManager$$ExternalSyntheticLambda10.FlutterError()
            int r11 = com.samsung.android.sdk.samsungpay.v2.card.CardManager$$ExternalSyntheticLambda10.FlutterError()
            int r6 = com.samsung.android.sdk.samsungpay.v2.card.CardManager$$ExternalSyntheticLambda10.FlutterError()
            r8 = 1861980820(0x6efb9294, float:3.892897E28)
            r7 = -1861980817(0xffffffff91046d6f, float:-1.0446686E-28)
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchViewModel.IsEnabledMessageCompanion(r5, r6, r7, r8, r9, r10, r11)
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.adapter.SymbolSearchAdapter r1 = r12.ColorUtils
            r2 = 0
            if (r1 != 0) goto L6e
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r1 = r2
        L6e:
            java.lang.Object r13 = r13.getSecond()
            java.lang.Number r13 = (java.lang.Number) r13
            int r13 = r13.intValue()
            r1.notifyItemChanged(r13)
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.adapter.SelectedSymbolSearchAdapter r12 = r12.IsEnabledMessageCompanion
            if (r12 != 0) goto L8c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            int r12 = br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment.ToggleMessageCompanion
            int r12 = r12 + 97
            int r13 = r12 % 128
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment.WakelockPlusApi = r13
            int r12 = r12 % r0
            goto L8d
        L8c:
            r2 = r12
        L8d:
            r2.notifyDataSetChanged()
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment.IsEnabledMessage(br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment, kotlin.Pair):kotlin.Unit");
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 107;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 51 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final SymbolSearchFragment symbolSearchFragment = (SymbolSearchFragment) objArr[0];
        int i = 2 % 2;
        SymbolSearchAdapter symbolSearchAdapter = new SymbolSearchAdapter(new SymbolSearchFragment$initialize$1(symbolSearchFragment.FlutterError()), null, null, 6, null);
        symbolSearchFragment.ColorUtils = symbolSearchAdapter;
        symbolSearchAdapter.setHasStableIds(true);
        SelectedSymbolSearchAdapter selectedSymbolSearchAdapter = new SelectedSymbolSearchAdapter(new SymbolSearchFragment$initialize$2(symbolSearchFragment.FlutterError()), new Function2() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit unitFlutterError;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 59;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    unitFlutterError = SymbolSearchFragment.FlutterError(this.ColorUtilsCompanion, (QuoteSearchItem) obj);
                    int i4 = 39 / 0;
                } else {
                    unitFlutterError = SymbolSearchFragment.FlutterError(this.ColorUtilsCompanion, (QuoteSearchItem) obj);
                }
                int i5 = IsEnabledMessage + 79;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        });
        symbolSearchFragment.IsEnabledMessageCompanion = selectedSymbolSearchAdapter;
        selectedSymbolSearchAdapter.setHasStableIds(true);
        SymbolSearchAdapter symbolSearchAdapter2 = symbolSearchFragment.ColorUtils;
        if (symbolSearchAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            symbolSearchAdapter2 = null;
        }
        Observable<Pair<QuoteSearchItem, Integer>> observableIsEnabledMessageCompanion = symbolSearchAdapter2.IsEnabledMessageCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 75;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = SymbolSearchFragment.FlutterError(this.IsEnabledMessage, (Pair) obj);
                int i5 = ColorUtils + 31;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 7 / 0;
                }
                return unitFlutterError;
            }
        };
        Consumer<? super Pair<QuoteSearchItem, Integer>> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 119;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    SymbolSearchFragment.ColorUtils(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                SymbolSearchFragment.ColorUtils(function1, obj);
                int i4 = IsEnabledMessageCompanion + 39;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 23 / 0;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 31;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    SymbolSearchFragment.ColorUtils(this.ColorUtilsCompanion, (Throwable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtils = SymbolSearchFragment.ColorUtils(this.ColorUtilsCompanion, (Throwable) obj);
                int i4 = ColorUtils + 119;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtils;
            }
        };
        symbolSearchFragment.Messages_gKt = observableIsEnabledMessageCompanion.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 31;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    SymbolSearchFragment.IsEnabledMessage(function12, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                SymbolSearchFragment.IsEnabledMessage(function12, obj);
                int i4 = ColorUtilsCompanion + 31;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        SelectedSymbolSearchAdapter selectedSymbolSearchAdapter2 = symbolSearchFragment.IsEnabledMessageCompanion;
        if (selectedSymbolSearchAdapter2 == null) {
            int i2 = ToggleMessageCompanion + 105;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            selectedSymbolSearchAdapter2 = null;
        }
        selectedSymbolSearchAdapter2.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment$initialize$6
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 13;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                int size = this.FlutterError.FlutterError().ColorUtilsCompanion().size();
                Object obj = null;
                if (size > 1) {
                    int i7 = IsEnabledMessage + 41;
                    ColorUtils = i7 % 128;
                    if (i7 % 2 != 0) {
                        SymbolSearchFragment.FlutterError(this.FlutterError);
                        throw null;
                    }
                    FragmentSymbolSearchBinding fragmentSymbolSearchBindingFlutterError = SymbolSearchFragment.FlutterError(this.FlutterError);
                    if (fragmentSymbolSearchBindingFlutterError == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        fragmentSymbolSearchBindingFlutterError = null;
                    }
                    fragmentSymbolSearchBindingFlutterError.FlutterError.smoothScrollToPosition(size - 1);
                }
                int i8 = ColorUtils + 99;
                IsEnabledMessage = i8 % 128;
                if (i8 % 2 != 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
        });
        FragmentSymbolSearchBinding fragmentSymbolSearchBinding = symbolSearchFragment.FlutterError;
        if (fragmentSymbolSearchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentSymbolSearchBinding = null;
        }
        RecyclerView recyclerView = fragmentSymbolSearchBinding.ColorUtils;
        SymbolSearchAdapter symbolSearchAdapter3 = symbolSearchFragment.ColorUtils;
        if (symbolSearchAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            symbolSearchAdapter3 = null;
        }
        recyclerView.setAdapter(symbolSearchAdapter3);
        FragmentSymbolSearchBinding fragmentSymbolSearchBinding2 = symbolSearchFragment.FlutterError;
        if (fragmentSymbolSearchBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentSymbolSearchBinding2 = null;
        }
        RecyclerView recyclerView2 = fragmentSymbolSearchBinding2.FlutterError;
        SelectedSymbolSearchAdapter selectedSymbolSearchAdapter3 = symbolSearchFragment.IsEnabledMessageCompanion;
        if (selectedSymbolSearchAdapter3 == null) {
            int i4 = WakelockPlusApi + 103;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            selectedSymbolSearchAdapter3 = null;
        }
        recyclerView2.setAdapter(selectedSymbolSearchAdapter3);
        FragmentSymbolSearchBinding fragmentSymbolSearchBinding3 = symbolSearchFragment.FlutterError;
        if (fragmentSymbolSearchBinding3 == null) {
            int i6 = ToggleMessageCompanion + 39;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentSymbolSearchBinding3 = null;
        }
        fragmentSymbolSearchBinding3.FlutterError.setLayoutManager(new LinearLayoutManager(symbolSearchFragment.getContext(), 0, false));
        symbolSearchFragment.IsEnabledMessage();
        symbolSearchFragment.IsEnabledMessageCompanion();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtils(br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment r3, java.util.List r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment.ToggleMessageCompanion
            int r1 = r1 + 21
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment.WakelockPlusApi = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.adapter.SymbolSearchAdapter r3 = r3.ColorUtils
            r1 = 44
            int r1 = r1 / 0
            if (r3 != 0) goto L27
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.adapter.SymbolSearchAdapter r3 = r3.ColorUtils
            if (r3 != 0) goto L27
        L23:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r3 = 0
        L27:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r3.FlutterError(r4)
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            int r4 = br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment.WakelockPlusApi
            int r4 = r4 + 35
            int r1 = r4 % 128
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment.ToggleMessageCompanion = r1
            int r4 = r4 % r0
            if (r4 != 0) goto L3e
            r4 = 34
            int r4 = r4 / 0
        L3e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment.ColorUtils(br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment, java.util.List):kotlin.Unit");
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        FlutterError().IsEnabledMessage().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 47;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = SymbolSearchFragment.IsEnabledMessage(this.ColorUtilsCompanion, (List) obj);
                int i5 = IsEnabledMessageCompanion + 119;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 79 / 0;
                }
                return unitIsEnabledMessage;
            }
        }));
        ((MutableLiveData) SymbolSearchViewModel.IsEnabledMessageCompanion(CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), -1515283711, 1515283717, CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{FlutterError()}, CardManager$$ExternalSyntheticLambda10.FlutterError())).observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 115;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) SymbolSearchFragment.FlutterError(R.drawable.ColorUtils(), R.drawable.ColorUtils(), -476959422, 476959426, new Object[]{this.IsEnabledMessageCompanion, (SymbolSearchViewModelState) obj}, R.drawable.ColorUtils(), R.drawable.ColorUtils());
                int i5 = ColorUtils + 75;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        }));
        int i2 = ToggleMessageCompanion + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SymbolSearchFragment symbolSearchFragment = (SymbolSearchFragment) objArr[0];
        SymbolSearchViewModelState symbolSearchViewModelState = (SymbolSearchViewModelState) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(symbolSearchFragment, "");
        FragmentSymbolSearchBinding fragmentSymbolSearchBinding = null;
        switch (symbolSearchViewModelState == null ? -1 : WhenMappings.$EnumSwitchMapping$0[symbolSearchViewModelState.ordinal()]) {
            case 1:
                FragmentSymbolSearchBinding fragmentSymbolSearchBinding2 = symbolSearchFragment.FlutterError;
                if (fragmentSymbolSearchBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    fragmentSymbolSearchBinding2 = null;
                }
                XPStatusView xPStatusView = fragmentSymbolSearchBinding2.IsEnabledMessageCompanion;
                String string = symbolSearchFragment.getString(br.com.xpinc.stock.analysis.R.string.ColorUtils);
                Intrinsics.checkNotNullExpressionValue(string, "");
                xPStatusView.setStatusText(string);
                FragmentSymbolSearchBinding fragmentSymbolSearchBinding3 = symbolSearchFragment.FlutterError;
                if (fragmentSymbolSearchBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i2 = WakelockPlusApi + 107;
                    ToggleMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                } else {
                    fragmentSymbolSearchBinding = fragmentSymbolSearchBinding3;
                }
                fragmentSymbolSearchBinding.IsEnabledMessageCompanion.ColorUtils();
                break;
            case 2:
                FragmentSymbolSearchBinding fragmentSymbolSearchBinding4 = symbolSearchFragment.FlutterError;
                if (fragmentSymbolSearchBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    fragmentSymbolSearchBinding4 = null;
                }
                XPStatusView xPStatusView2 = fragmentSymbolSearchBinding4.IsEnabledMessageCompanion;
                String string2 = symbolSearchFragment.getString(br.com.xpinc.stock.analysis.R.string.ColorUtilsCompanion);
                Intrinsics.checkNotNullExpressionValue(string2, "");
                xPStatusView2.setStatusText(string2);
                FragmentSymbolSearchBinding fragmentSymbolSearchBinding5 = symbolSearchFragment.FlutterError;
                if (fragmentSymbolSearchBinding5 == null) {
                    int i4 = WakelockPlusApi + 109;
                    ToggleMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    fragmentSymbolSearchBinding5 = null;
                }
                fragmentSymbolSearchBinding5.IsEnabledMessageCompanion.ColorUtils();
                FragmentSymbolSearchBinding fragmentSymbolSearchBinding6 = symbolSearchFragment.FlutterError;
                if (fragmentSymbolSearchBinding6 == null) {
                    int i6 = ToggleMessageCompanion + 79;
                    WakelockPlusApi = i6 % 128;
                    int i7 = i6 % 2;
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    fragmentSymbolSearchBinding = fragmentSymbolSearchBinding6;
                }
                fragmentSymbolSearchBinding.IsEnabledMessageCompanion.ColorUtils(1000L);
                break;
            case 3:
                FragmentSymbolSearchBinding fragmentSymbolSearchBinding7 = symbolSearchFragment.FlutterError;
                if (fragmentSymbolSearchBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    fragmentSymbolSearchBinding7 = null;
                }
                XPStatusView xPStatusView3 = fragmentSymbolSearchBinding7.IsEnabledMessageCompanion;
                String string3 = symbolSearchFragment.getString(br.com.xpinc.stock.analysis.R.string.FlutterError);
                Intrinsics.checkNotNullExpressionValue(string3, "");
                xPStatusView3.setStatusText(string3);
                FragmentSymbolSearchBinding fragmentSymbolSearchBinding8 = symbolSearchFragment.FlutterError;
                if (fragmentSymbolSearchBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i8 = WakelockPlusApi + 9;
                    ToggleMessageCompanion = i8 % 128;
                    int i9 = i8 % 2;
                } else {
                    fragmentSymbolSearchBinding = fragmentSymbolSearchBinding8;
                }
                fragmentSymbolSearchBinding.IsEnabledMessageCompanion.ColorUtils();
                break;
            case 4:
                FragmentSymbolSearchBinding fragmentSymbolSearchBinding9 = symbolSearchFragment.FlutterError;
                if (fragmentSymbolSearchBinding9 == null) {
                    int i10 = ToggleMessageCompanion + 75;
                    WakelockPlusApi = i10 % 128;
                    int i11 = i10 % 2;
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    fragmentSymbolSearchBinding = fragmentSymbolSearchBinding9;
                }
                fragmentSymbolSearchBinding.ToggleMessage.setVisibility(0);
                break;
            case 5:
                FragmentSymbolSearchBinding fragmentSymbolSearchBinding10 = symbolSearchFragment.FlutterError;
                if (fragmentSymbolSearchBinding10 == null) {
                    int i12 = WakelockPlusApi + 109;
                    ToggleMessageCompanion = i12 % 128;
                    int i13 = i12 % 2;
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    fragmentSymbolSearchBinding = fragmentSymbolSearchBinding10;
                }
                fragmentSymbolSearchBinding.ToggleMessage.setVisibility(8);
                break;
            case 6:
                FragmentSymbolSearchBinding fragmentSymbolSearchBinding11 = symbolSearchFragment.FlutterError;
                if (fragmentSymbolSearchBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    fragmentSymbolSearchBinding = fragmentSymbolSearchBinding11;
                }
                TransitionManager.ColorUtils(fragmentSymbolSearchBinding.ColorUtilsCompanion);
                break;
            case 7:
                FragmentSymbolSearchBinding fragmentSymbolSearchBinding12 = symbolSearchFragment.FlutterError;
                if (fragmentSymbolSearchBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    fragmentSymbolSearchBinding = fragmentSymbolSearchBinding12;
                }
                TransitionManager.ColorUtils(fragmentSymbolSearchBinding.ColorUtilsCompanion);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessageCompanion() {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment.WakelockPlusApi
            int r1 = r1 + 27
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            br.com.xpinc.stock.analysis.databinding.FragmentSymbolSearchBinding r1 = r3.FlutterError
            r2 = 55
            int r2 = r2 / 0
            if (r1 != 0) goto L21
            goto L1b
        L17:
            br.com.xpinc.stock.analysis.databinding.FragmentSymbolSearchBinding r1 = r3.FlutterError
            if (r1 != 0) goto L21
        L1b:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        L21:
            androidx.recyclerview.widget.RecyclerView r1 = r1.ColorUtils
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment$setupPagination$1 r2 = new br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment$setupPagination$1
            r2.<init>()
            androidx.recyclerview.widget.RecyclerView$OnScrollListener r2 = (androidx.recyclerview.widget.RecyclerView.OnScrollListener) r2
            r1.addOnScrollListener(r2)
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment.WakelockPlusApi
            int r1 = r1 + 69
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment.IsEnabledMessageCompanion():void");
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SymbolSearchFragment symbolSearchFragment = (SymbolSearchFragment) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        if (str != null) {
            int i2 = ToggleMessageCompanion + 105;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 == 0 ? str.length() < 3 : str.length() < 2) {
                return true;
            }
            SymbolSearchAdapter symbolSearchAdapter = symbolSearchFragment.ColorUtils;
            if (symbolSearchAdapter == null) {
                int i3 = WakelockPlusApi + 33;
                ToggleMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                symbolSearchAdapter = null;
            }
            symbolSearchAdapter.FlutterError();
            SymbolSearchViewModel.FlutterError(symbolSearchFragment.FlutterError(), str, 1);
        }
        return true;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SymbolSearchFragment symbolSearchFragment = (SymbolSearchFragment) objArr[0];
        SymbolSearchViewModelState symbolSearchViewModelState = (SymbolSearchViewModelState) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        Object[] objArr2 = new Object[2];
        if (i2 % 2 == 0) {
            objArr2[0] = symbolSearchFragment;
            objArr2[1] = symbolSearchViewModelState;
            int iColorUtils = R.drawable.ColorUtils();
            obj.hashCode();
            throw null;
        }
        objArr2[0] = symbolSearchFragment;
        objArr2[1] = symbolSearchViewModelState;
        int iColorUtils2 = R.drawable.ColorUtils();
        Unit unit = (Unit) FlutterError(R.drawable.ColorUtils(), R.drawable.ColorUtils(), -2012471736, 2012471738, objArr2, iColorUtils2, R.drawable.ColorUtils());
        int i3 = WakelockPlusApi + 9;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    public final void setReporter(IReporter iReporter) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.reporter = iReporter;
        int i4 = ToggleMessageCompanion + 31;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
    public final boolean ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 35;
        ToggleMessageCompanion = i2 % 128;
        return i2 % 2 != 0;
    }

    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
    public final boolean IsEnabledMessageCompanion(String p0) {
        return ((Boolean) FlutterError(R.drawable.ColorUtils(), R.drawable.ColorUtils(), -1320844814, 1320844814, new Object[]{this, p0}, R.drawable.ColorUtils(), R.drawable.ColorUtils())).booleanValue();
    }

    private static final Unit ColorUtilsCompanion(SymbolSearchFragment symbolSearchFragment, SymbolSearchViewModelState symbolSearchViewModelState) {
        return (Unit) FlutterError(R.drawable.ColorUtils(), R.drawable.ColorUtils(), -2012471736, 2012471738, new Object[]{symbolSearchFragment, symbolSearchViewModelState}, R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }

    private static final Unit ColorUtilsCompanion(SymbolSearchFragment symbolSearchFragment, Throwable th) {
        return (Unit) FlutterError(R.drawable.ColorUtils(), R.drawable.ColorUtils(), -1274088400, 1274088403, new Object[]{symbolSearchFragment, th}, R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }

    private final void ColorUtilsCompanion() {
        int iColorUtils = R.drawable.ColorUtils();
        FlutterError(R.drawable.ColorUtils(), R.drawable.ColorUtils(), -596377319, 596377320, new Object[]{this}, iColorUtils, R.drawable.ColorUtils());
    }

    public static /* synthetic */ Unit FlutterError(SymbolSearchFragment symbolSearchFragment, Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(symbolSearchFragment, pair);
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(symbolSearchFragment, pair);
        int i3 = ToggleMessageCompanion + 81;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 41 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit FlutterError(SymbolSearchFragment symbolSearchFragment, QuoteSearchItem quoteSearchItem) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(symbolSearchFragment, quoteSearchItem);
        int i4 = WakelockPlusApi + 45;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit IsEnabledMessage(SymbolSearchFragment symbolSearchFragment, SymbolSearchViewModelState symbolSearchViewModelState) {
        return (Unit) FlutterError(R.drawable.ColorUtils(), R.drawable.ColorUtils(), -476959422, 476959426, new Object[]{symbolSearchFragment, symbolSearchViewModelState}, R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }

    public static /* synthetic */ Unit IsEnabledMessage(SymbolSearchFragment symbolSearchFragment, List list) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(symbolSearchFragment, list);
        int i4 = ToggleMessageCompanion + 55;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 91;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        int i4 = ToggleMessageCompanion + 25;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        static {
            int[] iArr = new int[SymbolSearchViewModelState.values().length];
            try {
                iArr[SymbolSearchViewModelState.ColorUtilsCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SymbolSearchViewModelState.FlutterError.ordinal()] = 2;
                int i = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SymbolSearchViewModelState.ColorUtils.ordinal()] = 3;
                int i2 = FlutterError + 31;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                int i4 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SymbolSearchViewModelState.Messages_gKt.ordinal()] = 4;
                int i5 = ColorUtilsCompanion + 113;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                int i7 = 2 % 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SymbolSearchViewModelState.IsEnabledMessage.ordinal()] = 5;
                int i8 = 2 % 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SymbolSearchViewModelState.IsEnabledMessageCompanion.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SymbolSearchViewModelState.WakelockPlusApiCompanion.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ Unit ColorUtils(SymbolSearchFragment symbolSearchFragment, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = R.drawable.ColorUtils();
        Unit unit = (Unit) FlutterError(R.drawable.ColorUtils(), R.drawable.ColorUtils(), -1274088400, 1274088403, new Object[]{symbolSearchFragment, th}, iColorUtils, R.drawable.ColorUtils());
        int i4 = WakelockPlusApi + 63;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = ToggleMessageCompanion + 97;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }
}
