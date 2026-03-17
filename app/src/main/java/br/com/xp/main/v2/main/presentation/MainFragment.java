package br.com.xp.main.v2.main.presentation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.view.MutableLiveData;
import androidx.view.NavController;
import androidx.view.NavDestination;
import androidx.view.NavGraph;
import androidx.view.Navigation;
import androidx.view.ViewModelProvider;
import br.com.xp.components.XPValueSelectorView;
import br.com.xp.main.R;
import br.com.xp.main.databinding.FragmentMainBinding;
import br.com.xp.main.v2.main.domain.data.NavigationSection;
import br.com.xp.main.v2.main.presentation.MainTooltip;
import br.com.xp.main.v2.main.presentation.navigation.NavigationUi;
import br.com.xp.shared.extensions.AnimationExtensionsKt;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import br.com.xpinc.widgets.shared.edit.presentation.model.EditItemVO;
import br.com.xpinc.widgets.tabbar.presentation.TabBarNavController;
import br.com.xpinc.widgets.tabbar.presentation.TabBarSettings;
import com.google.android.material.bottomnavigation.BottomNavigationMenuView;
import com.xpinc.soma.bottomnavigation.SomaBottomNavigation;
import com.xpinc.soma.tooltip.SomaTooltip;
import com.xpinc.soma.tooltip.SomaTooltipKt;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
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
import kotlinx.coroutines.rx2.RxSingleKt$$ExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u001f\u0010\u0011\u001a\u00020\u000e2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0011\u0010\u0016R\u0016\u0010\u0013\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u001b\u0010\u0011\u001a\u00020\u00198CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001b\u001a\u00020\u001d8WX\u0097\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0016\u0010\"\u001a\u00020!8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\"\u0010#"}, d2 = {"Lbr/com/xp/main/v2/main/presentation/MainFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "Lbr/com/xpinc/widgets/tabbar/presentation/TabBarNavController;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "IsEnabledMessage", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "", "Lbr/com/xpinc/widgets/shared/edit/presentation/model/EditItemVO;", "(Ljava/util/List;)V", "Lbr/com/xp/main/databinding/FragmentMainBinding;", "Lbr/com/xp/main/databinding/FragmentMainBinding;", "Lbr/com/xp/main/v2/main/presentation/MainViewModel;", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "FlutterError", "()Lbr/com/xp/main/v2/main/presentation/MainViewModel;", "Landroidx/navigation/NavController;", "ColorUtils", "Lkotlin/Lazy;", "()Landroidx/navigation/NavController;", "", "navigationGraphId", "I", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MainFragment extends BaseMvvmFragment implements TabBarNavController {
    private static int ColorUtilsCompanion = 0;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xp.main.v2.main.presentation.MainFragment$$ExternalSyntheticLambda0
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 27;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            NavController navController$r8$lambda$wzkNpB7ulM2I5i0eVB4_Mds63YU = MainFragment.$r8$lambda$wzkNpB7ulM2I5i0eVB4_Mds63YU(this.ColorUtilsCompanion);
            if (i3 != 0) {
                int i4 = 99 / 0;
            }
            return navController$r8$lambda$wzkNpB7ulM2I5i0eVB4_Mds63YU;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private FragmentMainBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate IsEnabledMessage;

    @Inject
    @Named(IsEnabledMessage = "NavigationGraphId")
    public int navigationGraphId;
    static final /* synthetic */ KProperty<Object>[] FlutterError = {Reflection.property1(new PropertyReference1Impl(MainFragment.class, "viewModel", "getViewModel()Lbr/com/xp/main/v2/main/presentation/MainViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i4;
        int i9 = i6 | i7 | i8;
        int i10 = ~(i4 | i7);
        int i11 = (~(i7 | i8)) | (~i6);
        int i12 = i6 + i3 + i + ((-1537480081) * i2) + ((-1176924877) * i5);
        int i13 = i12 * i12;
        int i14 = (((-324914750) * i6) - 1179058176) + ((-1443770816) * i3) + (1588055615 * i9) + (i10 * (-1588055615)) + ((-1588055615) * i11) + (1263140864 * i) + (1226178560 * i2) + ((-1044512768) * i5) + (1201733632 * i13);
        int i15 = (i6 * 1018573086) + 1206756779 + (i3 * 1018572224) + (i9 * (-431)) + (i10 * 431) + (i11 * 431) + (i * 1018572655) + (i2 * (-758184159)) + (i5 * (-595421667)) + (i13 * (-1647378432));
        int i16 = i14 + (i15 * i15 * 1518272512);
        return i16 != 1 ? i16 != 2 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr) : ColorUtils(objArr);
    }

    public MainFragment() {
        final MainFragment mainFragment = this;
        this.IsEnabledMessage = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(MainViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xp.main.v2.main.presentation.MainFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 43;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryIsEnabledMessage = IsEnabledMessage();
                int i4 = FlutterError + 89;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return factoryIsEnabledMessage;
                }
                throw null;
            }

            private ViewModelProvider.Factory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 65;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    return mainFragment.requireBaseActivity().getVmFactory();
                }
                int i3 = 44 / 0;
                return mainFragment.requireBaseActivity().getVmFactory();
            }
        });
    }

    static {
        int i = ToggleMessageCompanion + 121;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    private final MainViewModel FlutterError() {
        ActivityVMFragmentDelegate activityVMFragmentDelegate;
        MainFragment mainFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            activityVMFragmentDelegate = this.IsEnabledMessage;
            mainFragment = this;
            kProperty = FlutterError[0];
        } else {
            activityVMFragmentDelegate = this.IsEnabledMessage;
            mainFragment = this;
            kProperty = FlutterError[0];
        }
        MainViewModel mainViewModel = (MainViewModel) activityVMFragmentDelegate.IsEnabledMessage(mainFragment, kProperty);
        int i3 = WakelockPlusApi + 21;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return mainViewModel;
        }
        throw null;
    }

    @Override // br.com.xpinc.widgets.tabbar.presentation.TabBarNavController
    public final NavController ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        NavController navController = (NavController) this.FlutterError.getValue();
        int i4 = WakelockPlusApi + 29;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return navController;
    }

    private static final NavController IsEnabledMessage(MainFragment mainFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(mainFragment, "");
        FragmentActivity fragmentActivityRequireActivity = mainFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
        NavController navControllerFlutterError = Navigation.FlutterError(fragmentActivityRequireActivity, R.id.ToggleMessage);
        int i4 = WakelockPlusApi + 47;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return navControllerFlutterError;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentMainBinding fragmentMainBindingFlutterError = FragmentMainBinding.FlutterError(p0, p1);
        this.IsEnabledMessageCompanion = fragmentMainBindingFlutterError;
        if (fragmentMainBindingFlutterError == null) {
            int i2 = ColorUtilsCompanion + 11;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApi + 37;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            fragmentMainBindingFlutterError = null;
        }
        CoordinatorLayout coordinatorLayoutIsEnabledMessage = fragmentMainBindingFlutterError.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(coordinatorLayoutIsEnabledMessage, "");
        return coordinatorLayoutIsEnabledMessage;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        ColorUtilsCompanion();
        IsEnabledMessageCompanion();
        IsEnabledMessage();
        int i4 = WakelockPlusApi + 15;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 13 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        MainFragment mainFragment = (MainFragment) objArr[0];
        Integer num = (Integer) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(mainFragment, "");
        NavDestination navDestinationIsEnabledMessage = mainFragment.ColorUtils().ToggleMessage().IsEnabledMessage(R.id.ColorUtilsCompanion, true);
        if (navDestinationIsEnabledMessage != null) {
            int i2 = WakelockPlusApi + 13;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNull(num);
                ((NavGraph) navDestinationIsEnabledMessage).ColorUtils(num.intValue());
                throw null;
            }
            Intrinsics.checkNotNull(num);
            ((NavGraph) navDestinationIsEnabledMessage).ColorUtils(num.intValue());
        }
        Unit unit = Unit.INSTANCE;
        int i3 = ColorUtilsCompanion + 115;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    private static final Unit ColorUtilsCompanion(MainFragment mainFragment, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(mainFragment, "");
        mainFragment.IsEnabledMessage((List<EditItemVO>) list);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 53;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        MainFragment mainFragment = (MainFragment) objArr[0];
        MainState mainState = (MainState) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        ColorUtilsCompanion = i2 % 128;
        FragmentMainBinding fragmentMainBinding = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(mainFragment, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(mainFragment, "");
        if (mainState != null && WhenMappings.$EnumSwitchMapping$0[mainState.ordinal()] == 1) {
            int i3 = ColorUtilsCompanion + 19;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 == 0) {
                FragmentMainBinding fragmentMainBinding2 = mainFragment.IsEnabledMessageCompanion;
                throw null;
            }
            FragmentMainBinding fragmentMainBinding3 = mainFragment.IsEnabledMessageCompanion;
            if (fragmentMainBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                fragmentMainBinding = fragmentMainBinding3;
            }
            SomaBottomNavigation somaBottomNavigation = fragmentMainBinding.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(somaBottomNavigation, "");
            AnimationExtensionsKt.ColorUtilsCompanion$default(somaBottomNavigation, 0.0f, null, null, 7, null);
        }
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        FlutterError().ColorUtilsCompanion().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainFragment$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 103;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM213$r8$lambda$DKxrxPAx5e1fZTE2kQhgsMqrN0 = MainFragment.m213$r8$lambda$DKxrxPAx5e1fZTE2kQhgsMqrN0(this.IsEnabledMessage, (Integer) obj);
                int i5 = IsEnabledMessageCompanion + 93;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitM213$r8$lambda$DKxrxPAx5e1fZTE2kQhgsMqrN0;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        ((MutableLiveData) MainViewModel.FlutterError(955826751, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), -955826746, new Object[]{FlutterError()})).observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainFragment$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 13;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$zwJRvm1IQWz5TlRT0T7wdG3VeLM = MainFragment.$r8$lambda$zwJRvm1IQWz5TlRT0T7wdG3VeLM(this.IsEnabledMessageCompanion, (List) obj);
                int i5 = ColorUtilsCompanion + 99;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$zwJRvm1IQWz5TlRT0T7wdG3VeLM;
            }
        }));
        FlutterError().WakelockPlusApiCompanion().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainFragment$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 35;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$GleUOalJJcRKcSmdmFB6yUAUTYw = MainFragment.$r8$lambda$GleUOalJJcRKcSmdmFB6yUAUTYw(this.ColorUtilsCompanion, (MainState) obj);
                int i5 = IsEnabledMessage + 49;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit$r8$lambda$GleUOalJJcRKcSmdmFB6yUAUTYw;
                }
                throw null;
            }
        }));
        FlutterError().WakelockPlusApi().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainFragment$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 27;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$umfGKzRddV1ggVkH49bRSVXx3lA = MainFragment.$r8$lambda$umfGKzRddV1ggVkH49bRSVXx3lA(this.IsEnabledMessage, (MainTooltip) obj);
                int i5 = ColorUtils + 49;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 10 / 0;
                }
                return unit$r8$lambda$umfGKzRddV1ggVkH49bRSVXx3lA;
            }
        }));
        int i2 = WakelockPlusApi + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessage(final MainFragment mainFragment, final MainTooltip mainTooltip) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(mainFragment, "");
        if (!(mainTooltip instanceof MainTooltip.ShowTooltipNavigation)) {
            throw new NoWhenBranchMatchedException();
        }
        SomaTooltip somaTooltipIsEnabledMessage = SomaTooltipKt.IsEnabledMessage(new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainFragment$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 31;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                Unit unitM214$r8$lambda$d34UQzQ89K9u0O3jxUvZjnnhw = MainFragment.m214$r8$lambda$d34UQzQ89K9u0O3jxUvZjnnhw(mainTooltip, mainFragment, (SomaTooltip) obj);
                int i7 = FlutterError + 37;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                return unitM214$r8$lambda$d34UQzQ89K9u0O3jxUvZjnnhw;
            }
        });
        FragmentManager childFragmentManager = mainFragment.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "");
        Intrinsics.checkNotNullParameter(childFragmentManager, "");
        somaTooltipIsEnabledMessage.show(childFragmentManager, "SomaTooltip");
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 23;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 85 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        MainTooltip mainTooltip = (MainTooltip) objArr[0];
        MainFragment mainFragment = (MainFragment) objArr[1];
        SomaTooltip somaTooltip = (SomaTooltip) objArr[2];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(mainFragment, "");
        Intrinsics.checkNotNullParameter(somaTooltip, "");
        MainTooltip.ShowTooltipNavigation showTooltipNavigation = (MainTooltip.ShowTooltipNavigation) mainTooltip;
        somaTooltip.IsEnabledMessage(showTooltipNavigation.IsEnabledMessageCompanion());
        FragmentMainBinding fragmentMainBinding = mainFragment.IsEnabledMessageCompanion;
        FragmentMainBinding fragmentMainBinding2 = null;
        if (fragmentMainBinding == null) {
            int i4 = ColorUtilsCompanion + 85;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentMainBinding = null;
        }
        View childAt = fragmentMainBinding.ColorUtilsCompanion.getChildAt(0);
        Intrinsics.checkNotNull(childAt, "");
        View childAt2 = ((BottomNavigationMenuView) childAt).getChildAt(showTooltipNavigation.IsEnabledMessage());
        Intrinsics.checkNotNullExpressionValue(childAt2, "");
        float fCenterX = KotlinExtensionsKt.IsEnabledMessageCompanion(childAt2).centerX();
        FragmentMainBinding fragmentMainBinding3 = mainFragment.IsEnabledMessageCompanion;
        if (fragmentMainBinding3 == null) {
            int i6 = ColorUtilsCompanion + 19;
            WakelockPlusApi = i6 % 128;
            if (i6 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragmentMainBinding2 = fragmentMainBinding3;
        }
        SomaBottomNavigation somaBottomNavigation = fragmentMainBinding2.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(somaBottomNavigation, "");
        float f = KotlinExtensionsKt.IsEnabledMessageCompanion((View) somaBottomNavigation).top;
        somaTooltip.ICustomTabsCallbackDefault = Float.valueOf(fCenterX);
        somaTooltip._BOUNDARY = Float.valueOf(f);
        Unit unit = Unit.INSTANCE;
        int i7 = ColorUtilsCompanion + 103;
        WakelockPlusApi = i7 % 128;
        int i8 = i7 % 2;
        return unit;
    }

    private final void ColorUtilsCompanion() {
        TabBarSettings tabBarSettings;
        int i = 2 % 2;
        NavGraph navGraphIsEnabledMessage = ColorUtils().WakelockPlusApiCompanion().IsEnabledMessage(this.navigationGraphId);
        KeyEventDispatcher.Component componentRequireActivity = requireActivity();
        FragmentMainBinding fragmentMainBinding = null;
        if (componentRequireActivity instanceof TabBarSettings) {
            tabBarSettings = (TabBarSettings) componentRequireActivity;
            int i2 = ColorUtilsCompanion + 21;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
        } else {
            tabBarSettings = null;
        }
        if (tabBarSettings != null) {
            int i4 = WakelockPlusApi + 99;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                navGraphIsEnabledMessage.ColorUtils(tabBarSettings.ColorUtilsCompanion());
            } else {
                navGraphIsEnabledMessage.ColorUtils(tabBarSettings.ColorUtilsCompanion());
                fragmentMainBinding.hashCode();
                throw null;
            }
        }
        NavController navControllerColorUtils = ColorUtils();
        Intrinsics.checkNotNullParameter(navGraphIsEnabledMessage, "");
        navControllerColorUtils.IsEnabledMessage(navGraphIsEnabledMessage, null);
        NavigationUi.Companion companion = NavigationUi.INSTANCE;
        FragmentMainBinding fragmentMainBinding2 = this.IsEnabledMessageCompanion;
        if (fragmentMainBinding2 == null) {
            int i5 = WakelockPlusApi + 27;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragmentMainBinding = fragmentMainBinding2;
        }
        SomaBottomNavigation somaBottomNavigation = fragmentMainBinding.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(somaBottomNavigation, "");
        NavigationUi.Companion.ColorUtils(somaBottomNavigation, ColorUtils(), new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainFragment$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = ColorUtilsCompanion + 13;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                MainFragment mainFragment = this.ColorUtils;
                MenuItem menuItem = (MenuItem) obj;
                if (i9 == 0) {
                    return MainFragment.m215$r8$lambda$ms8rqRiSDW4TX_9qkxukME5n4g(mainFragment, menuItem);
                }
                MainFragment.m215$r8$lambda$ms8rqRiSDW4TX_9qkxukME5n4g(mainFragment, menuItem);
                throw null;
            }
        });
    }

    private static final Unit ColorUtils(MainFragment mainFragment, MenuItem menuItem) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(mainFragment, "");
            Intrinsics.checkNotNullParameter(menuItem, "");
            mainFragment.FlutterError().ColorUtils(String.valueOf(menuItem.getTitle()));
            unit = Unit.INSTANCE;
            int i3 = 89 / 0;
        } else {
            Intrinsics.checkNotNullParameter(mainFragment, "");
            Intrinsics.checkNotNullParameter(menuItem, "");
            mainFragment.FlutterError().ColorUtils(String.valueOf(menuItem.getTitle()));
            unit = Unit.INSTANCE;
        }
        int i4 = WakelockPlusApi + 67;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 47;
        WakelockPlusApi = i3 % 128;
        FragmentMainBinding fragmentMainBinding = null;
        if (i3 % 2 == 0) {
            fragmentMainBinding.hashCode();
            throw null;
        }
        FragmentMainBinding fragmentMainBinding2 = this.IsEnabledMessageCompanion;
        if (fragmentMainBinding2 == null) {
            int i4 = i2 + 11;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentMainBinding2 = null;
        }
        SomaBottomNavigation somaBottomNavigation = fragmentMainBinding2.ColorUtilsCompanion;
        FragmentMainBinding fragmentMainBinding3 = this.IsEnabledMessageCompanion;
        if (fragmentMainBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragmentMainBinding = fragmentMainBinding3;
        }
        CoordinatorLayout coordinatorLayout = fragmentMainBinding.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(coordinatorLayout, "");
        somaBottomNavigation.setY(KotlinExtensionsKt.IsEnabledMessageCompanion((View) coordinatorLayout).bottom + getResources().getDimension(R.dimen.IsEnabledMessageCompanion));
    }

    private final void IsEnabledMessage(List<EditItemVO> p0) {
        int i = 2 % 2;
        FragmentMainBinding fragmentMainBinding = this.IsEnabledMessageCompanion;
        if (fragmentMainBinding == null) {
            int i2 = ColorUtilsCompanion + 31;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentMainBinding = null;
        }
        Menu menu = fragmentMainBinding.ColorUtilsCompanion.getMenu();
        menu.clear();
        if (p0 != null) {
            for (EditItemVO editItemVO : p0) {
                NavigationSection.Companion companion = NavigationSection.INSTANCE;
                MenuItem menuItemAdd = menu.add(0, NavigationSection.Companion.ColorUtilsCompanion(Integer.valueOf(editItemVO.getId())).FlutterError(), 0, editItemVO.getTitle());
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
                String image = editItemVO.getImage();
                StringBuilder sb = new StringBuilder();
                sb.append(image);
                sb.append("_states");
                menuItemAdd.setIcon(ContextExtensionKt.IsEnabledMessage(contextRequireContext, sb.toString()));
                int i4 = WakelockPlusApi + 95;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/main/v2/main/presentation/MainFragment$Companion;", "", "<init>", "()V", "Lbr/com/xp/main/v2/main/presentation/MainFragment;", "FlutterError", "()Lbr/com/xp/main/v2/main/presentation/MainFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static MainFragment FlutterError() {
            int i = 2 % 2;
            MainFragment mainFragment = new MainFragment();
            int i2 = IsEnabledMessageCompanion + 31;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return mainFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final Unit ColorUtilsCompanion(MainTooltip mainTooltip, MainFragment mainFragment, SomaTooltip somaTooltip) {
        return (Unit) ColorUtils(RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), -1278406305, new Object[]{mainTooltip, mainFragment, somaTooltip}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), 1278406305);
    }

    private static final Unit FlutterError(MainFragment mainFragment, MainState mainState) {
        return (Unit) ColorUtils(RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), -1226144457, new Object[]{mainFragment, mainState}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), 1226144459);
    }

    private static final Unit ColorUtils(MainFragment mainFragment, Integer num) {
        return (Unit) ColorUtils(RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), -1635256753, new Object[]{mainFragment, num}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), 1635256754);
    }

    public static /* synthetic */ Unit $r8$lambda$zwJRvm1IQWz5TlRT0T7wdG3VeLM(MainFragment mainFragment, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(mainFragment, list);
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(mainFragment, list);
        int i3 = ColorUtilsCompanion + 53;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ NavController $r8$lambda$wzkNpB7ulM2I5i0eVB4_Mds63YU(MainFragment mainFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        NavController navControllerIsEnabledMessage = IsEnabledMessage(mainFragment);
        if (i3 == 0) {
            int i4 = 17 / 0;
        }
        int i5 = WakelockPlusApi + 61;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return navControllerIsEnabledMessage;
    }

    public static /* synthetic */ Unit $r8$lambda$umfGKzRddV1ggVkH49bRSVXx3lA(MainFragment mainFragment, MainTooltip mainTooltip) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 41;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessage(mainFragment, mainTooltip);
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(mainFragment, mainTooltip);
        int i3 = ColorUtilsCompanion + 111;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$ms8rqR-iSDW4TX_9qkxukME5n4g, reason: not valid java name */
    public static /* synthetic */ Unit m215$r8$lambda$ms8rqRiSDW4TX_9qkxukME5n4g(MainFragment mainFragment, MenuItem menuItem) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(mainFragment, menuItem);
        int i4 = WakelockPlusApi + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$d34UQzQ8-9K9u0O3j-xUvZjnnhw, reason: not valid java name */
    public static /* synthetic */ Unit m214$r8$lambda$d34UQzQ89K9u0O3jxUvZjnnhw(MainTooltip mainTooltip, MainFragment mainFragment, SomaTooltip somaTooltip) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (Unit) ColorUtils(RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), -1278406305, new Object[]{mainTooltip, mainFragment, somaTooltip}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), 1278406305);
        }
        Object[] objArr = {mainTooltip, mainFragment, somaTooltip};
        int i3 = 48 / 0;
        return (Unit) ColorUtils(RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), -1278406305, objArr, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), 1278406305);
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[MainState.values().length];
            try {
                iArr[MainState.IsEnabledMessage.ordinal()] = 1;
                int i = IsEnabledMessageCompanion + 93;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = IsEnabledMessageCompanion + 115;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 88 / 0;
            }
        }
    }

    public static /* synthetic */ Unit $r8$lambda$GleUOalJJcRKcSmdmFB6yUAUTYw(MainFragment mainFragment, MainState mainState) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtils(RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), -1226144457, new Object[]{mainFragment, mainState}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), 1226144459);
        int i4 = ColorUtilsCompanion + 49;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$DKxrxPAx5e1-fZTE2kQhgsMqrN0, reason: not valid java name */
    public static /* synthetic */ Unit m213$r8$lambda$DKxrxPAx5e1fZTE2kQhgsMqrN0(MainFragment mainFragment, Integer num) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtils(RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), -1635256753, new Object[]{mainFragment, num}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), 1635256754);
        int i4 = WakelockPlusApi + 73;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }
}
