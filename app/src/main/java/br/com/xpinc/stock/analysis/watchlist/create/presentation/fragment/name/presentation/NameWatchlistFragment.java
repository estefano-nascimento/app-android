package br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.name.presentation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.view.ViewModelProvider;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.stock.analysis.R;
import br.com.xpinc.stock.analysis.databinding.FragmentNewWatchlistNameBinding;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchListViewModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u000e\u001a\u00020\r8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0010\u001a\u00020\u00128\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/name/presentation/NameWatchlistFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateWatchListViewModel;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "ColorUtils", "()Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateWatchListViewModel;", "Lbr/com/xpinc/stock/analysis/databinding/FragmentNewWatchlistNameBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/analysis/databinding/FragmentNewWatchlistNameBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NameWatchlistFragment extends BaseMvvmFragment {
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private FragmentNewWatchlistNameBinding ColorUtils;
    private final ActivityVMFragmentDelegate IsEnabledMessageCompanion;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage = {Reflection.property1(new PropertyReference1Impl(NameWatchlistFragment.class, "vmMain", "getVmMain()Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateWatchListViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public NameWatchlistFragment() {
        final NameWatchlistFragment nameWatchlistFragment = this;
        this.IsEnabledMessageCompanion = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(CreateWatchListViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.name.presentation.NameWatchlistFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 123;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryColorUtilsCompanion = ColorUtilsCompanion();
                int i4 = FlutterError + 53;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return factoryColorUtilsCompanion;
                }
                throw null;
            }

            private ViewModelProvider.Factory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 69;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = nameWatchlistFragment.requireBaseActivity().getVmFactory();
                int i4 = ColorUtilsCompanion + 113;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return vmFactory;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/name/presentation/NameWatchlistFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/name/presentation/NameWatchlistFragment;", "FlutterError", "()Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/name/presentation/NameWatchlistFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        public static NameWatchlistFragment FlutterError() {
            int i = 2 % 2;
            NameWatchlistFragment nameWatchlistFragment = new NameWatchlistFragment();
            int i2 = FlutterError + 79;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 71 / 0;
            }
            return nameWatchlistFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = FlutterError + 31;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    private CreateWatchListViewModel ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        CreateWatchListViewModel createWatchListViewModel = (CreateWatchListViewModel) this.IsEnabledMessageCompanion.IsEnabledMessage(this, IsEnabledMessage[0]);
        int i4 = WakelockPlusApi + 23;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return createWatchListViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentNewWatchlistNameBinding fragmentNewWatchlistNameBinding = (FragmentNewWatchlistNameBinding) DataBindingUtil.inflate(p0, R.layout.IsEnabledMessage, p1, false);
        this.ColorUtils = fragmentNewWatchlistNameBinding;
        FragmentNewWatchlistNameBinding fragmentNewWatchlistNameBinding2 = null;
        if (fragmentNewWatchlistNameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentNewWatchlistNameBinding = null;
        }
        fragmentNewWatchlistNameBinding.setLifecycleOwner(this);
        FragmentNewWatchlistNameBinding fragmentNewWatchlistNameBinding3 = this.ColorUtils;
        if (fragmentNewWatchlistNameBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentNewWatchlistNameBinding3 = null;
        }
        fragmentNewWatchlistNameBinding3.ColorUtils(ColorUtils());
        FragmentNewWatchlistNameBinding fragmentNewWatchlistNameBinding4 = this.ColorUtils;
        if (fragmentNewWatchlistNameBinding4 == null) {
            int i2 = WakelockPlusApi + 39;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApi + 1;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        } else {
            fragmentNewWatchlistNameBinding2 = fragmentNewWatchlistNameBinding4;
        }
        View root = fragmentNewWatchlistNameBinding2.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        return root;
    }
}
