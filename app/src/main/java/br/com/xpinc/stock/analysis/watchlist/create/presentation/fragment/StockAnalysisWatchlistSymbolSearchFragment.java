package br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.ViewModelProvider;
import br.com.xpinc.commons.shared.binding.BindingAdapters;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.analysis.watchlist.create.R;
import br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistSymbolSearchFragmentBinding;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.adapter.StockAnalysisWatchlistSelectedSymbolSearchAdapter;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.adapter.StockAnalysisWatchlistSymbolSearchAdapter;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.StockAnalysisWatchlistCreateViewModel;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.StockAnalysisWatchlistSymbolSearchViewModel;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.SymbolSearchViewModelState;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.operators.observable.ObservableMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.serialization.json.internal.JsonToStringWriter;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u001f\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\r\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u0019\u0010\u001f\u001a\u00020\u001e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\u001b\u001a\u00020\u001e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001b\u0010 R\u001b\u0010\u001f\u001a\u00020!8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\"\u001a\u0004\b#\u0010$R\u001b\u0010\u001b\u001a\u00020%8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010&\u001a\u0004\b\u0015\u0010'R\"\u0010)\u001a\u00020(8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0016\u0010\u001c\u001a\u00020/8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u0010\u0015\u001a\u0002028\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0019\u00103R\u0018\u0010\u0019\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0015\u00105R\u0014\u00100\u001a\u0002048CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u00106R\u0018\u0010\u001a\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001c\u00108R\u0018\u0010#\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b9\u0010:"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/StockAnalysisWatchlistSymbolSearchFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "Landroidx/appcompat/widget/SearchView$OnQueryTextListener;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onDestroyView", "Landroid/view/Menu;", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "(Landroid/view/Menu;Landroid/view/MenuInflater;)V", "Landroidx/appcompat/widget/SearchView;", "FlutterError", "(Landroidx/appcompat/widget/SearchView;)V", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "IsEnabledMessage", "Messages_gKt", "IsEnabledMessageCompanion", "ColorUtils", "", "", "ColorUtilsCompanion", "(Ljava/lang/String;)Z", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/StockAnalysisWatchlistCreateViewModel;", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "ToggleMessageCompanion", "()Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/StockAnalysisWatchlistCreateViewModel;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/StockAnalysisWatchlistSymbolSearchViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/StockAnalysisWatchlistSymbolSearchViewModel;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "getReporter", "()Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "setReporter", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/adapter/StockAnalysisWatchlistSymbolSearchAdapter;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/adapter/StockAnalysisWatchlistSymbolSearchAdapter;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/adapter/StockAnalysisWatchlistSelectedSymbolSearchAdapter;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/adapter/StockAnalysisWatchlistSelectedSymbolSearchAdapter;", "Lbr/com/xpinc/stock/analysis/watchlist/create/databinding/StockAnalysisWatchlistSymbolSearchFragmentBinding;", "Lbr/com/xpinc/stock/analysis/watchlist/create/databinding/StockAnalysisWatchlistSymbolSearchFragmentBinding;", "()Lbr/com/xpinc/stock/analysis/watchlist/create/databinding/StockAnalysisWatchlistSymbolSearchFragmentBinding;", "Lio/reactivex/disposables/Disposable;", "Lio/reactivex/disposables/Disposable;", "ToggleMessage", "Landroidx/appcompat/widget/SearchView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockAnalysisWatchlistSymbolSearchFragment extends BaseMvvmFragment implements SearchView.OnQueryTextListener {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.property1(new PropertyReference1Impl(StockAnalysisWatchlistSymbolSearchFragment.class, "baseViewModel", "getBaseViewModel()Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/StockAnalysisWatchlistCreateViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(StockAnalysisWatchlistSymbolSearchFragment.class, "viewModel", "getViewModel()Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/StockAnalysisWatchlistSymbolSearchViewModel;", 0))};
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Disposable Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private StockAnalysisWatchlistSymbolSearchFragmentBinding IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private StockAnalysisWatchlistSelectedSymbolSearchAdapter FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final FragmentViewModelDelegate IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private SearchView ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private StockAnalysisWatchlistSymbolSearchAdapter ColorUtils;

    @Inject
    public IReporter reporter;

    public static /* synthetic */ Object ColorUtils(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i2;
        int i9 = ~(i7 | i8);
        int i10 = (~(i7 | i6)) | i9 | (~(i8 | i6));
        int i11 = ~i6;
        int i12 = (~(i11 | i8 | i3)) | (~(i7 | i11 | i2));
        int i13 = i3 + i2 + i4 + ((-195996979) * i5) + ((-904719387) * i);
        int i14 = i13 * i13;
        int i15 = (i3 * 1886715248) + 940376064 + (1886715248 * i2) + (i10 * (-42925423)) + (i9 * (-42925423)) + ((-42925423) * i12) + (1843789824 * i4) + ((-1389494272) * i5) + (1623064576 * i) + (1510801408 * i14);
        int i16 = (i3 * 1590984816) + 1398186415 + (i2 * 1590984816) + (i10 * 737) + (i9 * 737) + (i12 * 737) + (i4 * 1590985553) + (i5 * (-1025631779)) + (i * 1121679989) + (i14 * 622657536);
        int i17 = i15 + (i16 * i16 * (-1928134656));
        if (i17 == 1) {
            return IsEnabledMessage(objArr);
        }
        if (i17 == 2) {
            return FlutterError(objArr);
        }
        if (i17 == 3) {
            StockAnalysisWatchlistSymbolSearchFragment stockAnalysisWatchlistSymbolSearchFragment = (StockAnalysisWatchlistSymbolSearchFragment) objArr[0];
            QuoteSearchItem quoteSearchItem = (QuoteSearchItem) objArr[1];
            int i18 = 2 % 2;
            int i19 = ToggleMessageCompanion + 29;
            WakelockPlusApi = i19 % 128;
            int i20 = i19 % 2;
            Unit unitIsEnabledMessage = IsEnabledMessage(stockAnalysisWatchlistSymbolSearchFragment, quoteSearchItem);
            int i21 = WakelockPlusApi + 99;
            ToggleMessageCompanion = i21 % 128;
            int i22 = i21 % 2;
            return unitIsEnabledMessage;
        }
        if (i17 != 4) {
            return IsEnabledMessageCompanion(objArr);
        }
        StockAnalysisWatchlistSymbolSearchFragment stockAnalysisWatchlistSymbolSearchFragment2 = (StockAnalysisWatchlistSymbolSearchFragment) objArr[0];
        LayoutInflater layoutInflater = (LayoutInflater) objArr[1];
        int i23 = 2 % 2;
        int i24 = WakelockPlusApi + 115;
        ToggleMessageCompanion = i24 % 128;
        int i25 = i24 % 2;
        Intrinsics.checkNotNullParameter(layoutInflater, "");
        stockAnalysisWatchlistSymbolSearchFragment2.IsEnabledMessage = StockAnalysisWatchlistSymbolSearchFragmentBinding.IsEnabledMessageCompanion(layoutInflater);
        stockAnalysisWatchlistSymbolSearchFragment2.setHasOptionsMenu(true);
        ConstraintLayout constraintLayoutFlutterError = stockAnalysisWatchlistSymbolSearchFragment2.ColorUtilsCompanion().FlutterError();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFlutterError, "");
        ConstraintLayout constraintLayout = constraintLayoutFlutterError;
        int i26 = ToggleMessageCompanion + 31;
        WakelockPlusApi = i26 % 128;
        int i27 = i26 % 2;
        return constraintLayout;
    }

    public StockAnalysisWatchlistSymbolSearchFragment() {
        final StockAnalysisWatchlistSymbolSearchFragment stockAnalysisWatchlistSymbolSearchFragment = this;
        this.ColorUtilsCompanion = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(StockAnalysisWatchlistCreateViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 63;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryColorUtilsCompanion = ColorUtilsCompanion();
                int i4 = IsEnabledMessageCompanion + 35;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return factoryColorUtilsCompanion;
            }

            private ViewModelProvider.Factory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 45;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = stockAnalysisWatchlistSymbolSearchFragment.requireBaseActivity().getVmFactory();
                int i4 = ColorUtilsCompanion + 1;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }
        });
        this.IsEnabledMessageCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(StockAnalysisWatchlistSymbolSearchViewModel.class), stockAnalysisWatchlistSymbolSearchFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            private DaggerViewModelFactory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = FlutterError + 71;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = stockAnalysisWatchlistSymbolSearchFragment.getFactory();
                int i4 = FlutterError + 89;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 56 / 0;
                }
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessage;
                int i = 2 % 2;
                int i2 = ColorUtils + 77;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    daggerViewModelFactoryIsEnabledMessage = IsEnabledMessage();
                    int i3 = 85 / 0;
                } else {
                    daggerViewModelFactoryIsEnabledMessage = IsEnabledMessage();
                }
                int i4 = FlutterError + 93;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryIsEnabledMessage;
            }
        });
    }

    public static final /* synthetic */ StockAnalysisWatchlistSymbolSearchFragmentBinding ColorUtils(StockAnalysisWatchlistSymbolSearchFragment stockAnalysisWatchlistSymbolSearchFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            stockAnalysisWatchlistSymbolSearchFragment.ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        StockAnalysisWatchlistSymbolSearchFragmentBinding stockAnalysisWatchlistSymbolSearchFragmentBindingColorUtilsCompanion = stockAnalysisWatchlistSymbolSearchFragment.ColorUtilsCompanion();
        int i3 = ToggleMessageCompanion + 57;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return stockAnalysisWatchlistSymbolSearchFragmentBindingColorUtilsCompanion;
    }

    static {
        int i = WakelockPlusApiCodec + 69;
        WakelockPlusApiCompanioncodec2 = i % 128;
        int i2 = i % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockAnalysisWatchlistSymbolSearchFragment stockAnalysisWatchlistSymbolSearchFragment = (StockAnalysisWatchlistSymbolSearchFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        StockAnalysisWatchlistCreateViewModel stockAnalysisWatchlistCreateViewModel = (StockAnalysisWatchlistCreateViewModel) stockAnalysisWatchlistSymbolSearchFragment.ColorUtilsCompanion.IsEnabledMessage(stockAnalysisWatchlistSymbolSearchFragment, ColorUtilsCompanion[0]);
        int i4 = WakelockPlusApi + 9;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return stockAnalysisWatchlistCreateViewModel;
        }
        throw null;
    }

    public final StockAnalysisWatchlistSymbolSearchViewModel FlutterError() {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        StockAnalysisWatchlistSymbolSearchFragment stockAnalysisWatchlistSymbolSearchFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            fragmentViewModelDelegate = this.IsEnabledMessageCompanion;
            stockAnalysisWatchlistSymbolSearchFragment = this;
            kProperty = ColorUtilsCompanion[0];
        } else {
            fragmentViewModelDelegate = this.IsEnabledMessageCompanion;
            stockAnalysisWatchlistSymbolSearchFragment = this;
            kProperty = ColorUtilsCompanion[1];
        }
        return (StockAnalysisWatchlistSymbolSearchViewModel) fragmentViewModelDelegate.FlutterError(stockAnalysisWatchlistSymbolSearchFragment, kProperty);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if ((r2 % 2) != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
    
        r3.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0015, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001a, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        r2 = r2 + 55;
        br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment.ToggleMessageCompanion = r2 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.mobile.commons.reporter.IReporter getReporter() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment.ToggleMessageCompanion
            int r1 = r1 + 65
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment.WakelockPlusApi = r2
            int r1 = r1 % r0
            r3 = 0
            if (r1 != 0) goto L18
            br.com.xpinc.mobile.commons.reporter.IReporter r1 = r5.reporter
            r4 = 54
            int r4 = r4 / 0
            if (r1 == 0) goto L2a
            goto L1c
        L18:
            br.com.xpinc.mobile.commons.reporter.IReporter r1 = r5.reporter
            if (r1 == 0) goto L2a
        L1c:
            int r2 = r2 + 55
            int r4 = r2 % 128
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment.ToggleMessageCompanion = r4
            int r2 = r2 % r0
            if (r2 != 0) goto L26
            return r1
        L26:
            r3.hashCode()
            throw r3
        L2a:
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment.getReporter():br.com.xpinc.mobile.commons.reporter.IReporter");
    }

    private final StockAnalysisWatchlistSymbolSearchFragmentBinding ColorUtilsCompanion() {
        StockAnalysisWatchlistSymbolSearchFragmentBinding stockAnalysisWatchlistSymbolSearchFragmentBinding;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 17;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            stockAnalysisWatchlistSymbolSearchFragmentBinding = this.IsEnabledMessage;
            Intrinsics.checkNotNull(stockAnalysisWatchlistSymbolSearchFragmentBinding);
            int i3 = 68 / 0;
        } else {
            stockAnalysisWatchlistSymbolSearchFragmentBinding = this.IsEnabledMessage;
            Intrinsics.checkNotNull(stockAnalysisWatchlistSymbolSearchFragmentBinding);
        }
        int i4 = WakelockPlusApi + 65;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 12 / 0;
        }
        return stockAnalysisWatchlistSymbolSearchFragmentBinding;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 93;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.IsEnabledMessage = null;
        if (i3 != 0) {
            int i4 = 93 / 0;
        }
        int i5 = WakelockPlusApi + 3;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        View actionView;
        StockAnalysisWatchlistSymbolSearchFragment stockAnalysisWatchlistSymbolSearchFragment = (StockAnalysisWatchlistSymbolSearchFragment) objArr[0];
        Menu menu = (Menu) objArr[1];
        MenuInflater menuInflater = (MenuInflater) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(menu, "");
        Intrinsics.checkNotNullParameter(menuInflater, "");
        FragmentActivity activity = stockAnalysisWatchlistSymbolSearchFragment.getActivity();
        Object obj = null;
        if (activity != null) {
            int i2 = WakelockPlusApi + 45;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                activity.getMenuInflater();
                obj.hashCode();
                throw null;
            }
            MenuInflater menuInflater2 = activity.getMenuInflater();
            if (menuInflater2 != null) {
                menuInflater2.inflate(R.menu.IsEnabledMessageCompanion, menu);
            }
        }
        MenuItem menuItemFindItem = menu.findItem(R.id.ColorUtilsCompanion);
        if (menuItemFindItem != null) {
            int i3 = WakelockPlusApi + 11;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            actionView = menuItemFindItem.getActionView();
        } else {
            actionView = null;
        }
        SearchView searchView = actionView instanceof SearchView ? (SearchView) actionView : null;
        stockAnalysisWatchlistSymbolSearchFragment.ToggleMessageCompanion = searchView;
        if (searchView != null) {
            searchView.setOnQueryTextListener(stockAnalysisWatchlistSymbolSearchFragment);
        }
        ColorUtils(ObservableMap.ColorUtils(), 123420182, new Object[]{stockAnalysisWatchlistSymbolSearchFragment, stockAnalysisWatchlistSymbolSearchFragment.ToggleMessageCompanion}, -123420181, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils());
        SearchView searchView2 = stockAnalysisWatchlistSymbolSearchFragment.ToggleMessageCompanion;
        if (searchView2 != null) {
            searchView2.setQueryHint(stockAnalysisWatchlistSymbolSearchFragment.getResources().getString(R.string.ColorUtilsCompanion));
        }
        SearchView searchView3 = stockAnalysisWatchlistSymbolSearchFragment.ToggleMessageCompanion;
        if (searchView3 != null) {
            searchView3.setInputType(4096);
        }
        SearchView searchView4 = stockAnalysisWatchlistSymbolSearchFragment.ToggleMessageCompanion;
        if (searchView4 != null) {
            searchView4.setIconified(false);
        }
        menu.setGroupVisible(R.id.Messages_gKt, true);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c A[PHI: r7
      0x002c: PHI (r7v4 android.view.View) = (r7v3 android.view.View), (r7v27 android.view.View) binds: [B:10:0x002a, B:7:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessage(java.lang.Object[] r7) {
        /*
            r0 = 0
            r1 = r7[r0]
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment r1 = (br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment) r1
            r2 = 1
            r7 = r7[r2]
            androidx.appcompat.widget.SearchView r7 = (androidx.appcompat.widget.SearchView) r7
            r3 = 2
            int r4 = r3 % r3
            r4 = 0
            if (r7 == 0) goto L87
            int r5 = br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment.WakelockPlusApi
            int r5 = r5 + 9
            int r6 = r5 % 128
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment.ToggleMessageCompanion = r6
            int r5 = r5 % r3
            if (r5 == 0) goto L24
            android.view.View r7 = r7.getChildAt(r0)
            boolean r5 = r7 instanceof android.widget.LinearLayout
            if (r5 == 0) goto L2f
            goto L2c
        L24:
            android.view.View r7 = r7.getChildAt(r0)
            boolean r5 = r7 instanceof android.widget.LinearLayout
            if (r5 == 0) goto L2f
        L2c:
            android.widget.LinearLayout r7 = (android.widget.LinearLayout) r7
            goto L30
        L2f:
            r7 = r4
        L30:
            if (r7 == 0) goto L37
            android.view.View r7 = r7.getChildAt(r3)
            goto L38
        L37:
            r7 = r4
        L38:
            boolean r5 = r7 instanceof android.widget.LinearLayout
            if (r5 == 0) goto L4d
            int r5 = br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment.WakelockPlusApi
            int r5 = r5 + 9
            int r6 = r5 % 128
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment.ToggleMessageCompanion = r6
            int r5 = r5 % r3
            if (r5 != 0) goto L4a
            android.widget.LinearLayout r7 = (android.widget.LinearLayout) r7
            goto L4e
        L4a:
            android.widget.LinearLayout r7 = (android.widget.LinearLayout) r7
            throw r4
        L4d:
            r7 = r4
        L4e:
            if (r7 == 0) goto L55
            android.view.View r7 = r7.getChildAt(r2)
            goto L56
        L55:
            r7 = r4
        L56:
            boolean r5 = r7 instanceof android.widget.LinearLayout
            r5 = r5 ^ r2
            if (r5 == r2) goto L5e
            android.widget.LinearLayout r7 = (android.widget.LinearLayout) r7
            goto L5f
        L5e:
            r7 = r4
        L5f:
            if (r7 == 0) goto L6f
            int r2 = br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment.ToggleMessageCompanion
            int r2 = r2 + 43
            int r5 = r2 % 128
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment.WakelockPlusApi = r5
            int r2 = r2 % r3
            android.view.View r7 = r7.getChildAt(r0)
            goto L70
        L6f:
            r7 = r4
        L70:
            boolean r2 = r7 instanceof android.widget.AutoCompleteTextView
            if (r2 == 0) goto L77
            android.widget.AutoCompleteTextView r7 = (android.widget.AutoCompleteTextView) r7
            goto L78
        L77:
            r7 = r4
        L78:
            if (r7 == 0) goto L87
            android.content.res.Resources r1 = r1.getResources()
            int r2 = br.com.xpinc.stock.analysis.watchlist.create.R.dimen.FlutterError
            float r1 = r1.getDimension(r2)
            r7.setTextSize(r0, r1)
        L87:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment.IsEnabledMessage(java.lang.Object[]):java.lang.Object");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        IsEnabledMessage();
        ColorUtils();
        Messages_gKt();
        IsEnabledMessageCompanion();
        int i4 = ToggleMessageCompanion + 83;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessage(StockAnalysisWatchlistSymbolSearchFragment stockAnalysisWatchlistSymbolSearchFragment, QuoteSearchItem quoteSearchItem) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockAnalysisWatchlistSymbolSearchFragment, "");
        Intrinsics.checkNotNullParameter(quoteSearchItem, "");
        StockAnalysisWatchlistSymbolSearchViewModel.ColorUtils(-672760794, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), new Object[]{stockAnalysisWatchlistSymbolSearchFragment.FlutterError(), quoteSearchItem}, 672760794, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage());
        StockAnalysisWatchlistSelectedSymbolSearchAdapter stockAnalysisWatchlistSelectedSymbolSearchAdapter = stockAnalysisWatchlistSymbolSearchFragment.FlutterError;
        StockAnalysisWatchlistSymbolSearchAdapter stockAnalysisWatchlistSymbolSearchAdapter = null;
        if (stockAnalysisWatchlistSelectedSymbolSearchAdapter == null) {
            int i2 = ToggleMessageCompanion + 45;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 79 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            stockAnalysisWatchlistSelectedSymbolSearchAdapter = null;
        }
        stockAnalysisWatchlistSelectedSymbolSearchAdapter.notifyDataSetChanged();
        StockAnalysisWatchlistSymbolSearchAdapter stockAnalysisWatchlistSymbolSearchAdapter2 = stockAnalysisWatchlistSymbolSearchFragment.ColorUtils;
        if (stockAnalysisWatchlistSymbolSearchAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ToggleMessageCompanion + 77;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } else {
            stockAnalysisWatchlistSymbolSearchAdapter = stockAnalysisWatchlistSymbolSearchAdapter2;
        }
        stockAnalysisWatchlistSymbolSearchAdapter.ColorUtils(quoteSearchItem);
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        StockAnalysisWatchlistSymbolSearchAdapter stockAnalysisWatchlistSymbolSearchAdapter = new StockAnalysisWatchlistSymbolSearchAdapter(new StockAnalysisWatchlistSymbolSearchFragment$setupAdapters$1(FlutterError()), null, null, 6, null);
        this.ColorUtils = stockAnalysisWatchlistSymbolSearchAdapter;
        stockAnalysisWatchlistSymbolSearchAdapter.setHasStableIds(true);
        StockAnalysisWatchlistSelectedSymbolSearchAdapter stockAnalysisWatchlistSelectedSymbolSearchAdapter = new StockAnalysisWatchlistSelectedSymbolSearchAdapter(new StockAnalysisWatchlistSymbolSearchFragment$setupAdapters$2(FlutterError()), new Function2() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment$$ExternalSyntheticLambda4
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 53;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StockAnalysisWatchlistSymbolSearchFragment.ColorUtils(ObservableMap.ColorUtils(), -673305527, new Object[]{this.IsEnabledMessage, (QuoteSearchItem) obj}, 673305530, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils());
                int i5 = IsEnabledMessageCompanion + 13;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        });
        this.FlutterError = stockAnalysisWatchlistSelectedSymbolSearchAdapter;
        stockAnalysisWatchlistSelectedSymbolSearchAdapter.setHasStableIds(true);
        StockAnalysisWatchlistSelectedSymbolSearchAdapter stockAnalysisWatchlistSelectedSymbolSearchAdapter2 = this.FlutterError;
        StockAnalysisWatchlistSelectedSymbolSearchAdapter stockAnalysisWatchlistSelectedSymbolSearchAdapter3 = null;
        if (stockAnalysisWatchlistSelectedSymbolSearchAdapter2 == null) {
            int i2 = WakelockPlusApi + 67;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ToggleMessageCompanion + 71;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            stockAnalysisWatchlistSelectedSymbolSearchAdapter2 = null;
        }
        stockAnalysisWatchlistSelectedSymbolSearchAdapter2.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment$setupAdapters$4
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 93;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                int iIntValue = ((Integer) StockAnalysisWatchlistSymbolSearchViewModel.ColorUtils(-731691577, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), new Object[]{this.FlutterError.FlutterError()}, 731691579, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage())).intValue();
                if (iIntValue > 1) {
                    StockAnalysisWatchlistSymbolSearchFragment.ColorUtils(this.FlutterError).IsEnabledMessage.smoothScrollToPosition(iIntValue - 1);
                }
                int i9 = IsEnabledMessage + 125;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    int i10 = 26 / 0;
                }
            }
        });
        RecyclerView recyclerView = ColorUtilsCompanion().ColorUtils;
        StockAnalysisWatchlistSymbolSearchAdapter stockAnalysisWatchlistSymbolSearchAdapter2 = this.ColorUtils;
        if (stockAnalysisWatchlistSymbolSearchAdapter2 == null) {
            int i6 = ToggleMessageCompanion + 27;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockAnalysisWatchlistSymbolSearchAdapter2 = null;
        }
        recyclerView.setAdapter(stockAnalysisWatchlistSymbolSearchAdapter2);
        RecyclerView recyclerView2 = ColorUtilsCompanion().IsEnabledMessage;
        StockAnalysisWatchlistSelectedSymbolSearchAdapter stockAnalysisWatchlistSelectedSymbolSearchAdapter4 = this.FlutterError;
        if (stockAnalysisWatchlistSelectedSymbolSearchAdapter4 == null) {
            int i8 = ToggleMessageCompanion + 83;
            WakelockPlusApi = i8 % 128;
            if (i8 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockAnalysisWatchlistSelectedSymbolSearchAdapter3.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            stockAnalysisWatchlistSelectedSymbolSearchAdapter3 = stockAnalysisWatchlistSelectedSymbolSearchAdapter4;
        }
        recyclerView2.setAdapter(stockAnalysisWatchlistSelectedSymbolSearchAdapter3);
        ColorUtilsCompanion().IsEnabledMessage.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        int i9 = WakelockPlusApi + 123;
        ToggleMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 121;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private void Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        StockAnalysisWatchlistSymbolSearchAdapter stockAnalysisWatchlistSymbolSearchAdapter = this.ColorUtils;
        if (stockAnalysisWatchlistSymbolSearchAdapter == null) {
            int i5 = i3 + 31;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i6 == 0) {
                int i7 = 3 / 0;
            }
            stockAnalysisWatchlistSymbolSearchAdapter = null;
        }
        Observable<Pair<QuoteSearchItem, Integer>> observableColorUtilsCompanion = stockAnalysisWatchlistSymbolSearchAdapter.ColorUtilsCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessageCompanion;
                int i8 = 2 % 2;
                int i9 = ColorUtilsCompanion + 13;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 != 0) {
                    unitIsEnabledMessageCompanion = StockAnalysisWatchlistSymbolSearchFragment.IsEnabledMessageCompanion(this.FlutterError, (Pair) obj);
                    int i10 = 37 / 0;
                } else {
                    unitIsEnabledMessageCompanion = StockAnalysisWatchlistSymbolSearchFragment.IsEnabledMessageCompanion(this.FlutterError, (Pair) obj);
                }
                int i11 = IsEnabledMessageCompanion + 35;
                ColorUtilsCompanion = i11 % 128;
                int i12 = i11 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        Consumer<? super Pair<QuoteSearchItem, Integer>> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessage + 9;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                StockAnalysisWatchlistSymbolSearchFragment.FlutterError(function1, obj);
                int i11 = ColorUtilsCompanion + 13;
                IsEnabledMessage = i11 % 128;
                int i12 = i11 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i8 = 2 % 2;
                int i9 = ColorUtilsCompanion + 95;
                FlutterError = i9 % 128;
                if (i9 % 2 != 0) {
                    StockAnalysisWatchlistSymbolSearchFragment.IsEnabledMessage(this.IsEnabledMessageCompanion, (Throwable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessage = StockAnalysisWatchlistSymbolSearchFragment.IsEnabledMessage(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i10 = ColorUtilsCompanion + 25;
                FlutterError = i10 % 128;
                int i11 = i10 % 2;
                return unitIsEnabledMessage;
            }
        };
        this.Messages_gKt = observableColorUtilsCompanion.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessageCompanion + 41;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                StockAnalysisWatchlistSymbolSearchFragment.IsEnabledMessage(function12, obj);
                if (i10 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 8 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(StockAnalysisWatchlistSymbolSearchFragment stockAnalysisWatchlistSymbolSearchFragment, Pair pair) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockAnalysisWatchlistSymbolSearchFragment, "");
        stockAnalysisWatchlistSymbolSearchFragment.FlutterError().FlutterError((QuoteSearchItem) pair.getFirst());
        SearchView searchView = stockAnalysisWatchlistSymbolSearchFragment.ToggleMessageCompanion;
        if (searchView != null) {
            searchView.setQuery("", false);
        }
        StockAnalysisWatchlistSymbolSearchAdapter stockAnalysisWatchlistSymbolSearchAdapter = stockAnalysisWatchlistSymbolSearchFragment.ColorUtils;
        StockAnalysisWatchlistSelectedSymbolSearchAdapter stockAnalysisWatchlistSelectedSymbolSearchAdapter = null;
        if (stockAnalysisWatchlistSymbolSearchAdapter == null) {
            int i2 = WakelockPlusApi + 33;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 12 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            int i4 = ToggleMessageCompanion + 53;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            stockAnalysisWatchlistSymbolSearchAdapter = null;
        }
        stockAnalysisWatchlistSymbolSearchAdapter.notifyItemChanged(((Number) pair.getSecond()).intValue());
        StockAnalysisWatchlistSelectedSymbolSearchAdapter stockAnalysisWatchlistSelectedSymbolSearchAdapter2 = stockAnalysisWatchlistSymbolSearchFragment.FlutterError;
        if (stockAnalysisWatchlistSelectedSymbolSearchAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            stockAnalysisWatchlistSelectedSymbolSearchAdapter = stockAnalysisWatchlistSelectedSymbolSearchAdapter2;
        }
        stockAnalysisWatchlistSelectedSymbolSearchAdapter.notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    private static final Unit FlutterError(StockAnalysisWatchlistSymbolSearchFragment stockAnalysisWatchlistSymbolSearchFragment, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockAnalysisWatchlistSymbolSearchFragment, "");
        IReporter reporter = stockAnalysisWatchlistSymbolSearchFragment.getReporter();
        Intrinsics.checkNotNull(th);
        reporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 39;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        FlutterError().ColorUtilsCompanion().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 103;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StockAnalysisWatchlistSymbolSearchFragment.IsEnabledMessageCompanion(this.IsEnabledMessage, (SymbolSearchViewModelState) obj);
                int i5 = ColorUtilsCompanion + 89;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        }));
        int i2 = ToggleMessageCompanion + 75;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit FlutterError(br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment r12, br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.SymbolSearchViewModelState r13) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment.FlutterError(br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment, br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.SymbolSearchViewModelState):kotlin.Unit");
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 57;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            RecyclerView recyclerView = ColorUtilsCompanion().ColorUtils;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "");
            BindingAdapters.ColorUtils(recyclerView, ContextCompat.getDrawable(requireContext(), R.drawable.ColorUtilsCompanion));
            int i3 = ToggleMessageCompanion + 97;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            return;
        }
        RecyclerView recyclerView2 = ColorUtilsCompanion().ColorUtils;
        Intrinsics.checkNotNullExpressionValue(recyclerView2, "");
        BindingAdapters.ColorUtils(recyclerView2, ContextCompat.getDrawable(requireContext(), R.drawable.ColorUtilsCompanion));
        throw null;
    }

    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
    public final boolean IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        if (p0 != null) {
            if (p0.length() < 3) {
                return true;
            }
            StockAnalysisWatchlistSymbolSearchAdapter stockAnalysisWatchlistSymbolSearchAdapter = this.ColorUtils;
            if (stockAnalysisWatchlistSymbolSearchAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                stockAnalysisWatchlistSymbolSearchAdapter = null;
            }
            stockAnalysisWatchlistSymbolSearchAdapter.IsEnabledMessageCompanion();
            StockAnalysisWatchlistSymbolSearchViewModel.ColorUtils(FlutterError(), p0);
            int i2 = ToggleMessageCompanion + 81;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = ToggleMessageCompanion + 113;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    public final void setReporter(IReporter iReporter) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.reporter = iReporter;
        int i4 = ToggleMessageCompanion + 119;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
    public final boolean ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 83;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return true;
        }
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        return (View) ColorUtils(ObservableMap.ColorUtils(), -274921121, new Object[]{this, p0, p1, p2}, 274921125, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu p0, MenuInflater p1) {
        ColorUtils(ObservableMap.ColorUtils(), 1600627824, new Object[]{this, p0, p1}, -1600627824, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils());
    }

    private StockAnalysisWatchlistCreateViewModel ToggleMessageCompanion() {
        return (StockAnalysisWatchlistCreateViewModel) ColorUtils(ObservableMap.ColorUtils(), -902622168, new Object[]{this}, 902622170, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils());
    }

    private final void FlutterError(SearchView p0) {
        ColorUtils(ObservableMap.ColorUtils(), 123420182, new Object[]{this, p0}, -123420181, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils());
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockAnalysisWatchlistSymbolSearchFragment stockAnalysisWatchlistSymbolSearchFragment, Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(stockAnalysisWatchlistSymbolSearchFragment, pair);
        }
        ColorUtilsCompanion(stockAnalysisWatchlistSymbolSearchFragment, pair);
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockAnalysisWatchlistSymbolSearchFragment stockAnalysisWatchlistSymbolSearchFragment, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(stockAnalysisWatchlistSymbolSearchFragment, th);
            throw null;
        }
        Unit unitFlutterError = FlutterError(stockAnalysisWatchlistSymbolSearchFragment, th);
        int i3 = WakelockPlusApi + 47;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockAnalysisWatchlistSymbolSearchFragment stockAnalysisWatchlistSymbolSearchFragment, SymbolSearchViewModelState symbolSearchViewModelState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 13;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stockAnalysisWatchlistSymbolSearchFragment, symbolSearchViewModelState);
        if (i3 != 0) {
            int i4 = 17 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        if (i3 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(StockAnalysisWatchlistSymbolSearchFragment stockAnalysisWatchlistSymbolSearchFragment, QuoteSearchItem quoteSearchItem) {
        return (Unit) ColorUtils(ObservableMap.ColorUtils(), -673305527, new Object[]{stockAnalysisWatchlistSymbolSearchFragment, quoteSearchItem}, 673305530, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils());
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 79;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 26 / 0;
        }
        int i5 = ToggleMessageCompanion + 67;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
    }
}
