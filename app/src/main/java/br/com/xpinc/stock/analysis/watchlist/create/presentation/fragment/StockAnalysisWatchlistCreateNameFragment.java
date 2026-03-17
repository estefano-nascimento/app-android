package br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.view.ViewModelProvider;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistCreateNameFragmentBinding;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.StockAnalysisWatchlistCreateViewModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J!\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0003R\u001b\u0010\u0016\u001a\u00020\u00128GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00178CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/StockAnalysisWatchlistCreateNameFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onDestroyView", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "ColorUtils", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/StockAnalysisWatchlistCreateViewModel;", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "FlutterError", "()Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/StockAnalysisWatchlistCreateViewModel;", "IsEnabledMessage", "Lbr/com/xpinc/stock/analysis/watchlist/create/databinding/StockAnalysisWatchlistCreateNameFragmentBinding;", "Lbr/com/xpinc/stock/analysis/watchlist/create/databinding/StockAnalysisWatchlistCreateNameFragmentBinding;", "()Lbr/com/xpinc/stock/analysis/watchlist/create/databinding/StockAnalysisWatchlistCreateNameFragmentBinding;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockAnalysisWatchlistCreateNameFragment extends BaseMvvmFragment {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 0;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessageCompanion = {Reflection.property1(new PropertyReference1Impl(StockAnalysisWatchlistCreateNameFragment.class, "viewModel", "getViewModel()Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/StockAnalysisWatchlistCreateViewModel;", 0))};
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private StockAnalysisWatchlistCreateNameFragmentBinding ColorUtils;

    public StockAnalysisWatchlistCreateNameFragment() {
        final StockAnalysisWatchlistCreateNameFragment stockAnalysisWatchlistCreateNameFragment = this;
        this.IsEnabledMessage = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(StockAnalysisWatchlistCreateViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistCreateNameFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 109;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryColorUtilsCompanion = ColorUtilsCompanion();
                if (i3 == 0) {
                    int i4 = 60 / 0;
                }
                return factoryColorUtilsCompanion;
            }

            private ViewModelProvider.Factory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = FlutterError + 105;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = stockAnalysisWatchlistCreateNameFragment.requireBaseActivity().getVmFactory();
                int i4 = ColorUtilsCompanion + 79;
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

    static {
        int i = IsEnabledMessage + 79;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 2 / 0;
        }
    }

    public final StockAnalysisWatchlistCreateViewModel FlutterError() {
        ActivityVMFragmentDelegate activityVMFragmentDelegate;
        StockAnalysisWatchlistCreateNameFragment stockAnalysisWatchlistCreateNameFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            activityVMFragmentDelegate = this.IsEnabledMessage;
            stockAnalysisWatchlistCreateNameFragment = this;
            kProperty = IsEnabledMessageCompanion[1];
        } else {
            activityVMFragmentDelegate = this.IsEnabledMessage;
            stockAnalysisWatchlistCreateNameFragment = this;
            kProperty = IsEnabledMessageCompanion[0];
        }
        return (StockAnalysisWatchlistCreateViewModel) activityVMFragmentDelegate.IsEnabledMessage(stockAnalysisWatchlistCreateNameFragment, kProperty);
    }

    private final StockAnalysisWatchlistCreateNameFragmentBinding IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 23;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNull(this.ColorUtils);
            throw null;
        }
        StockAnalysisWatchlistCreateNameFragmentBinding stockAnalysisWatchlistCreateNameFragmentBinding = this.ColorUtils;
        Intrinsics.checkNotNull(stockAnalysisWatchlistCreateNameFragmentBinding);
        int i3 = ToggleMessageCompanion + 49;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return stockAnalysisWatchlistCreateNameFragmentBinding;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils = StockAnalysisWatchlistCreateNameFragmentBinding.FlutterError(p0);
        ConstraintLayout constraintLayoutFlutterError = IsEnabledMessage().FlutterError();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFlutterError, "");
        ConstraintLayout constraintLayout = constraintLayoutFlutterError;
        int i4 = WakelockPlusApi + 69;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 35;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.ColorUtils = null;
        if (i3 != 0) {
            throw null;
        }
        int i4 = ToggleMessageCompanion + 31;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        ColorUtils();
        int i4 = WakelockPlusApi + 85;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ColorUtils() {
        int i = 2 % 2;
        IsEnabledMessage().IsEnabledMessageCompanion.addTextChangedListener(new TextWatcher() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistCreateNameFragment$setupListeners$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable p0) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 105;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    this.ColorUtilsCompanion.FlutterError().FlutterError(String.valueOf(p0));
                } else {
                    this.ColorUtilsCompanion.FlutterError().FlutterError(String.valueOf(p0));
                    int i4 = 64 / 0;
                }
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 89;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 1;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        IsEnabledMessage().ColorUtilsCompanion.addTextChangedListener(new TextWatcher() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistCreateNameFragment$setupListeners$2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable p0) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 35;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                this.FlutterError.FlutterError().ColorUtilsCompanion(String.valueOf(p0));
                int i5 = IsEnabledMessage + 83;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 123;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 3;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = WakelockPlusApi + 47;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 68 / 0;
        }
    }
}
