package br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentManager;
import androidx.view.ViewModelProvider;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.stock.analysis.watchlistdetail.R;
import br.com.xpinc.stock.analysis.watchlistdetail.databinding.FragmentDetailWatchlistTabBinding;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel;
import com.google.android.material.tabs.TabLayout;
import javax.inject.Inject;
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
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 &2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003R\"\u0010\u0015\u001a\u00020\u00148\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001f\u001a\u00020\u001b8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010\u0012\u001a\u00020 8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u0016\u0010\u001d\u001a\u00020$8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u001f\u0010%"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/WatchlistDetailTabFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "ColorUtils", "IsEnabledMessage", "", "quoteName", "Ljava/lang/String;", "getQuoteName", "()Ljava/lang/String;", "setQuoteName", "(Ljava/lang/String;)V", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/WatchlistDetailTabViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/WatchlistDetailTabViewModel;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchlistDetailViewModel;", "FlutterError", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "()Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchlistDetailViewModel;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/databinding/FragmentDetailWatchlistTabBinding;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/databinding/FragmentDetailWatchlistTabBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistDetailTabFragment extends BaseMvvmFragment {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.property1(new PropertyReference1Impl(WatchlistDetailTabFragment.class, "vm", "getVm()Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/WatchlistDetailTabViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(WatchlistDetailTabFragment.class, "activityVm", "getActivityVm()Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchlistDetailViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FragmentViewModelDelegate IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private FragmentDetailWatchlistTabBinding ColorUtilsCompanion;

    @Inject
    public String quoteName;

    public WatchlistDetailTabFragment() {
        final WatchlistDetailTabFragment watchlistDetailTabFragment = this;
        this.IsEnabledMessageCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(WatchlistDetailTabViewModel.class), watchlistDetailTabFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabFragment$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtils + 99;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    watchlistDetailTabFragment.getFactory();
                    throw null;
                }
                DaggerViewModelFactory factory = watchlistDetailTabFragment.getFactory();
                int i3 = ColorUtils + 95;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 27;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i4 = ColorUtils + 81;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return daggerViewModelFactoryColorUtilsCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.ColorUtils = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(WatchlistDetailViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 87;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryIsEnabledMessage = IsEnabledMessage();
                int i4 = ColorUtilsCompanion + 23;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return factoryIsEnabledMessage;
            }

            private ViewModelProvider.Factory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 55;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = watchlistDetailTabFragment.requireBaseActivity().getVmFactory();
                int i4 = IsEnabledMessageCompanion + 55;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }
        });
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/WatchlistDetailTabFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/WatchlistDetailTabFragment;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/WatchlistDetailTabFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static WatchlistDetailTabFragment IsEnabledMessage() {
            int i = 2 % 2;
            WatchlistDetailTabFragment watchlistDetailTabFragment = new WatchlistDetailTabFragment();
            int i2 = ColorUtilsCompanion + 67;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return watchlistDetailTabFragment;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String getQuoteName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 57;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.quoteName;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 25;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 72 / 0;
        }
        return str;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = WakelockPlusApi + 39;
        ToggleMessageCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public final WatchlistDetailTabViewModel ColorUtilsCompanion() {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        WatchlistDetailTabFragment watchlistDetailTabFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            fragmentViewModelDelegate = this.IsEnabledMessageCompanion;
            watchlistDetailTabFragment = this;
            kProperty = ColorUtilsCompanion[1];
        } else {
            fragmentViewModelDelegate = this.IsEnabledMessageCompanion;
            watchlistDetailTabFragment = this;
            kProperty = ColorUtilsCompanion[0];
        }
        WatchlistDetailTabViewModel watchlistDetailTabViewModel = (WatchlistDetailTabViewModel) fragmentViewModelDelegate.FlutterError(watchlistDetailTabFragment, kProperty);
        int i3 = IsEnabledMessage + 63;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return watchlistDetailTabViewModel;
    }

    public final WatchlistDetailViewModel FlutterError() {
        ActivityVMFragmentDelegate activityVMFragmentDelegate;
        WatchlistDetailTabFragment watchlistDetailTabFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            activityVMFragmentDelegate = this.ColorUtils;
            watchlistDetailTabFragment = this;
            kProperty = ColorUtilsCompanion[1];
        } else {
            activityVMFragmentDelegate = this.ColorUtils;
            watchlistDetailTabFragment = this;
            kProperty = ColorUtilsCompanion[1];
        }
        return (WatchlistDetailViewModel) activityVMFragmentDelegate.IsEnabledMessage(watchlistDetailTabFragment, kProperty);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        getLifecycle().addObserver(ColorUtilsCompanion());
        int i4 = IsEnabledMessage + 15;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentDetailWatchlistTabBinding fragmentDetailWatchlistTabBinding = (FragmentDetailWatchlistTabBinding) DataBindingUtil.inflate(p0.cloneInContext(new ContextThemeWrapper(getActivity(), R.style.IsEnabledMessageCompanion)), R.layout.FlutterError, p1, false);
        this.ColorUtilsCompanion = fragmentDetailWatchlistTabBinding;
        FragmentDetailWatchlistTabBinding fragmentDetailWatchlistTabBinding2 = null;
        if (fragmentDetailWatchlistTabBinding == null) {
            int i2 = IsEnabledMessage + 23;
            ToggleMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentDetailWatchlistTabBinding = null;
        }
        fragmentDetailWatchlistTabBinding.setLifecycleOwner(this);
        FragmentDetailWatchlistTabBinding fragmentDetailWatchlistTabBinding3 = this.ColorUtilsCompanion;
        if (fragmentDetailWatchlistTabBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = IsEnabledMessage + 47;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            fragmentDetailWatchlistTabBinding3 = null;
        }
        fragmentDetailWatchlistTabBinding3.ColorUtilsCompanion(ColorUtilsCompanion());
        FragmentDetailWatchlistTabBinding fragmentDetailWatchlistTabBinding4 = this.ColorUtilsCompanion;
        if (fragmentDetailWatchlistTabBinding4 == null) {
            int i5 = ToggleMessage + 57;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragmentDetailWatchlistTabBinding2 = fragmentDetailWatchlistTabBinding4;
        }
        return fragmentDetailWatchlistTabBinding2.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        WatchlistDetailTabAdapter watchlistDetailTabAdapter = new WatchlistDetailTabAdapter(childFragmentManager, contextRequireContext, false, getQuoteName(), 4, null);
        FragmentDetailWatchlistTabBinding fragmentDetailWatchlistTabBinding = this.ColorUtilsCompanion;
        if (fragmentDetailWatchlistTabBinding == null) {
            int i2 = IsEnabledMessage + 21;
            ToggleMessage = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentDetailWatchlistTabBinding = null;
        }
        fragmentDetailWatchlistTabBinding.FlutterError.setTouchEnabled(true);
        fragmentDetailWatchlistTabBinding.FlutterError.setAdapter(watchlistDetailTabAdapter);
        fragmentDetailWatchlistTabBinding.FlutterError.setOffscreenPageLimit(watchlistDetailTabAdapter.ColorUtilsCompanion());
        fragmentDetailWatchlistTabBinding.IsEnabledMessage.setupWithViewPager(fragmentDetailWatchlistTabBinding.FlutterError);
        IsEnabledMessage();
        ColorUtils();
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        FragmentDetailWatchlistTabBinding fragmentDetailWatchlistTabBinding = this.ColorUtilsCompanion;
        if (fragmentDetailWatchlistTabBinding == null) {
            int i2 = ToggleMessage + 51;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 != 0) {
                int i4 = 2 / 0;
            }
            int i5 = IsEnabledMessage + 77;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            fragmentDetailWatchlistTabBinding = null;
        }
        fragmentDetailWatchlistTabBinding.IsEnabledMessage.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabFragment$setupListener$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabSelected(TabLayout.Tab p0) {
                int position;
                int i7 = 2 % 2;
                int i8 = ColorUtils + 89;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 != 0) {
                    this.FlutterError.ColorUtilsCompanion();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                WatchlistDetailTabViewModel watchlistDetailTabViewModelColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion();
                if (p0 != null) {
                    position = p0.getPosition();
                    int i9 = IsEnabledMessageCompanion + 61;
                    ColorUtils = i9 % 128;
                    int i10 = i9 % 2;
                } else {
                    position = 1;
                }
                watchlistDetailTabViewModelColorUtilsCompanion.ColorUtils(position, this.FlutterError.getQuoteName());
                this.FlutterError.ColorUtilsCompanion().FlutterError();
                this.FlutterError.FlutterError().ColorUtils(p0 != null ? p0.getPosition() : 1);
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabUnselected(TabLayout.Tab p0) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessageCompanion + 109;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabReselected(TabLayout.Tab p0) {
                int i7 = 2 % 2;
                int i8 = ColorUtils + 55;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        ColorUtilsCompanion().IsEnabledMessageCompanion().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitColorUtilsCompanion;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 13;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    unitColorUtilsCompanion = WatchlistDetailTabFragment.ColorUtilsCompanion(this.FlutterError, (Integer) obj);
                    int i4 = 94 / 0;
                } else {
                    unitColorUtilsCompanion = WatchlistDetailTabFragment.ColorUtilsCompanion(this.FlutterError, (Integer) obj);
                }
                int i5 = IsEnabledMessageCompanion + 1;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        }));
        int i2 = IsEnabledMessage + 61;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessageCompanion(br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabFragment r7, java.lang.Integer r8) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            androidx.fragment.app.FragmentManager r2 = r7.getChildFragmentManager()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            android.content.Context r3 = r7.requireContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            r4 = 1
            if (r8 == 0) goto L33
            int r5 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabFragment.IsEnabledMessage
            int r5 = r5 + 105
            int r6 = r5 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabFragment.ToggleMessage = r6
            int r5 = r5 % r0
            if (r5 != 0) goto L2b
            int r8 = r8.intValue()
            if (r8 != 0) goto L33
            goto L31
        L2b:
            int r8 = r8.intValue()
            if (r8 != r4) goto L33
        L31:
            r8 = r4
            goto L34
        L33:
            r8 = 0
        L34:
            java.lang.String r5 = r7.getQuoteName()
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabAdapter r6 = new br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabAdapter
            r6.<init>(r2, r3, r8, r5)
            br.com.xpinc.stock.analysis.watchlistdetail.databinding.FragmentDetailWatchlistTabBinding r8 = r7.ColorUtilsCompanion
            r2 = 0
            if (r8 != 0) goto L4f
            int r8 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabFragment.IsEnabledMessage
            int r8 = r8 + 63
            int r3 = r8 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabFragment.ToggleMessage = r3
            int r8 = r8 % r0
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r8 = r2
        L4f:
            br.com.xpinc.stock.widget.xpviewcomponents.XPViewPager r8 = r8.FlutterError
            androidx.viewpager.widget.PagerAdapter r6 = (androidx.viewpager.widget.PagerAdapter) r6
            r8.setAdapter(r6)
            br.com.xpinc.stock.analysis.watchlistdetail.databinding.FragmentDetailWatchlistTabBinding r7 = r7.ColorUtilsCompanion
            if (r7 != 0) goto L67
            int r7 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabFragment.ToggleMessage
            int r7 = r7 + 75
            int r8 = r7 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabFragment.IsEnabledMessage = r8
            int r7 = r7 % r0
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            goto L68
        L67:
            r2 = r7
        L68:
            br.com.xpinc.stock.widget.xpviewcomponents.XPViewPager r7 = r2.FlutterError
            r7.setCurrentItem(r4, r4)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabFragment.IsEnabledMessageCompanion(br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabFragment, java.lang.Integer):kotlin.Unit");
    }

    public final void setQuoteName(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.quoteName = str;
        int i4 = ToggleMessage + 43;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(WatchlistDetailTabFragment watchlistDetailTabFragment, Integer num) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(watchlistDetailTabFragment, num);
        int i4 = IsEnabledMessage + 35;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }
}
