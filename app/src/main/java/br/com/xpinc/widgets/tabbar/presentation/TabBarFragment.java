package br.com.xpinc.widgets.tabbar.presentation;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import androidx.view.LifecycleOwner;
import androidx.view.NavController;
import androidx.view.NavGraph;
import androidx.view.fragment.NavHostFragment;
import androidx.view.ui.BottomNavigationViewKt;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.extensions.SpringAnimationType;
import br.com.xpinc.mobile.commons.extensions.ViewExtensionsKt;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl;
import br.com.xpinc.viewbinding.FragmentBindViewBindingDelegate;
import br.com.xpinc.viewbinding.FragmentViewBindingDelegateKt;
import br.com.xpinc.widgets.shared.extensions.ContextExtensionKt;
import br.com.xpinc.widgets.tabbar.R;
import br.com.xpinc.widgets.tabbar.data.model.ModalPendency;
import br.com.xpinc.widgets.tabbar.data.model.TabBarItem;
import br.com.xpinc.widgets.tabbar.data.model.TabBarList;
import br.com.xpinc.widgets.tabbar.databinding.FragmentTabBarBinding;
import com.google.android.material.navigation.NavigationBarView;
import com.xpinc.soma.bottomnavigation.SomaBottomNavigation;
import com.xpinc.soma.utils.ViewExtentionKt;
import java.util.Iterator;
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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 32\u00020\u00012\u00020\u00022\u00020\u0003:\u00013B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0015\u001a\u00020\u000f*\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0015\u0010\u0019J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u0015\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001b\u0010 \u001a\u00020\u001f8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010\u0015\u001a\u00020$8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010%\u001a\u0004\b \u0010&R\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00188WX\u0097\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010'\u001a\u0004\b\u0015\u0010(R\u0016\u0010*\u001a\u00020)8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\"\u0010-\u001a\u00020,8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102"}, d2 = {"Lbr/com/xpinc/widgets/tabbar/presentation/TabBarFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "Lbr/com/xpinc/widgets/tabbar/presentation/TabBarNavController;", "Lbr/com/xpinc/widgets/tabbar/presentation/PendencyDialogClickListener;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "ColorUtilsCompanion", "IsEnabledMessage", "Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;", "ColorUtils", "(Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;)V", "Lcom/xpinc/soma/bottomnavigation/SomaBottomNavigation;", "Landroidx/navigation/NavController;", "(Lcom/xpinc/soma/bottomnavigation/SomaBottomNavigation;Landroidx/navigation/NavController;)V", "", "(Ljava/lang/String;)V", "Landroid/content/DialogInterface;", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lbr/com/xpinc/widgets/tabbar/presentation/TabBarViewModel;", "FlutterError", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/widgets/tabbar/presentation/TabBarViewModel;", "Lbr/com/xpinc/widgets/tabbar/databinding/FragmentTabBarBinding;", "Lbr/com/xpinc/viewbinding/FragmentBindViewBindingDelegate;", "()Lbr/com/xpinc/widgets/tabbar/databinding/FragmentTabBarBinding;", "Lkotlin/Lazy;", "()Landroidx/navigation/NavController;", "", "navigationGraphId", "I", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "selectedFlavor", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "getSelectedFlavor", "()Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "setSelectedFlavor", "(Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TabBarFragment extends BaseMvvmFragment implements TabBarNavController, PendencyDialogClickListener {
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    private final FragmentViewModelDelegate FlutterError;

    @Inject
    @Named(IsEnabledMessage = "NavigationGraphId")
    public int navigationGraphId;

    @Inject
    public SelectedFlavor selectedFlavor;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessageCompanion = {Reflection.property1(new PropertyReference1Impl(TabBarFragment.class, "viewModel", "getViewModel()Lbr/com/xpinc/widgets/tabbar/presentation/TabBarViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(TabBarFragment.class, "binding", "getBinding()Lbr/com/xpinc/widgets/tabbar/databinding/FragmentTabBarBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FragmentBindViewBindingDelegate ColorUtils = FragmentViewBindingDelegateKt.IsEnabledMessageCompanion(TabBarFragment$binding$2.IsEnabledMessage);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.widgets.tabbar.presentation.TabBarFragment$$ExternalSyntheticLambda1
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 73;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            NavController navControllerIsEnabledMessageCompanion = TabBarFragment.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
            int i4 = FlutterError + 71;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 32 / 0;
            }
            return navControllerIsEnabledMessageCompanion;
        }
    });

    public static /* synthetic */ Object ColorUtilsCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        View viewInflate;
        int i7 = ~((~i3) | i4);
        int i8 = ~((~i4) | i2);
        int i9 = i8 | i7;
        int i10 = i8 | (~((~i2) | i4));
        int i11 = i4 + i2 + i6 + (762724209 * i5) + (1201824936 * i);
        int i12 = i11 * i11;
        int i13 = ((-126223985) * i4) + 43253760 + (1339426419 * i2) + ((-1465650404) * i7) + (1465650404 * i9) + (1414658446 * i10) + ((-1540882432) * i6) + (1302855680 * i5) + (1514143744 * i) + (1905524736 * i12);
        int i14 = ((i4 * 162561953) - 555857873) + (i2 * 162559997) + (i7 * 1956) + (i9 * (-1956)) + (i10 * 978) + (i6 * 162560975) + (i5 * 701011807) + (i * 237771736) + (i12 * (-223608832));
        int i15 = i13 + (i14 * i14 * 703332352);
        if (i15 == 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i15 == 2) {
            return IsEnabledMessage(objArr);
        }
        if (i15 != 3) {
            return FlutterError(objArr);
        }
        LayoutInflater layoutInflater = (LayoutInflater) objArr[1];
        ViewGroup viewGroup = (ViewGroup) objArr[2];
        int i16 = 2 % 2;
        int i17 = ToggleMessageCompanion + 107;
        ColorUtilsCompanion = i17 % 128;
        if (i17 % 2 != 0) {
            Intrinsics.checkNotNullParameter(layoutInflater, "");
            viewInflate = layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, true);
        } else {
            Intrinsics.checkNotNullParameter(layoutInflater, "");
            viewInflate = layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false);
        }
        int i18 = ToggleMessageCompanion + 25;
        ColorUtilsCompanion = i18 % 128;
        int i19 = i18 % 2;
        return viewInflate;
    }

    public TabBarFragment() {
        final TabBarFragment tabBarFragment = this;
        this.FlutterError = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(TabBarViewModel.class), tabBarFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.widgets.tabbar.presentation.TabBarFragment$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int FlutterError;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtils + 45;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    tabBarFragment.getFactory();
                    throw null;
                }
                DaggerViewModelFactory factory = tabBarFragment.getFactory();
                int i3 = ColorUtils + 49;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 33;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i4 = ColorUtils + 77;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return daggerViewModelFactoryColorUtilsCompanion;
                }
                throw null;
            }
        });
    }

    static {
        int i = ToggleMessage + 45;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    private final TabBarViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        TabBarViewModel tabBarViewModel = (TabBarViewModel) this.FlutterError.FlutterError(this, IsEnabledMessageCompanion[0]);
        int i4 = ColorUtilsCompanion + 17;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return tabBarViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        TabBarFragment tabBarFragment = (TabBarFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentTabBarBinding fragmentTabBarBinding = (FragmentTabBarBinding) tabBarFragment.ColorUtils.ColorUtils(tabBarFragment, IsEnabledMessageCompanion[1]);
        int i4 = ColorUtilsCompanion + 25;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return fragmentTabBarBinding;
        }
        throw null;
    }

    @Override // br.com.xpinc.widgets.tabbar.presentation.TabBarNavController
    public final NavController ColorUtils() {
        NavController navController;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            navController = (NavController) this.IsEnabledMessage.getValue();
            int i3 = 54 / 0;
        } else {
            navController = (NavController) this.IsEnabledMessage.getValue();
        }
        int i4 = ToggleMessageCompanion + 101;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 81 / 0;
        }
        return navController;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0038 A[PHI: r4
      0x0038: PHI (r4v3 androidx.fragment.app.Fragment) = (r4v2 androidx.fragment.app.Fragment), (r4v11 androidx.fragment.app.Fragment) binds: [B:8:0x0036, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final androidx.view.NavController FlutterError(br.com.xpinc.widgets.tabbar.presentation.TabBarFragment r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.widgets.tabbar.presentation.TabBarFragment.ToggleMessageCompanion
            int r1 = r1 + 83
            int r2 = r1 % 128
            br.com.xpinc.widgets.tabbar.presentation.TabBarFragment.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            r3 = 0
            if (r1 == 0) goto L27
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            androidx.fragment.app.FragmentManager r4 = r4.getChildFragmentManager()
            int r1 = br.com.xpinc.widgets.tabbar.R.id.FlutterError
            androidx.fragment.app.Fragment r4 = r4.findFragmentById(r1)
            boolean r1 = r4 instanceof androidx.view.fragment.NavHostFragment
            r2 = 22
            int r2 = r2 / 0
            if (r1 == 0) goto L44
            goto L38
        L27:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            androidx.fragment.app.FragmentManager r4 = r4.getChildFragmentManager()
            int r1 = br.com.xpinc.widgets.tabbar.R.id.FlutterError
            androidx.fragment.app.Fragment r4 = r4.findFragmentById(r1)
            boolean r1 = r4 instanceof androidx.view.fragment.NavHostFragment
            if (r1 == 0) goto L44
        L38:
            androidx.navigation.fragment.NavHostFragment r4 = (androidx.view.fragment.NavHostFragment) r4
            int r1 = br.com.xpinc.widgets.tabbar.presentation.TabBarFragment.ToggleMessageCompanion
            int r1 = r1 + 3
            int r2 = r1 % 128
            br.com.xpinc.widgets.tabbar.presentation.TabBarFragment.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            goto L4e
        L44:
            int r4 = br.com.xpinc.widgets.tabbar.presentation.TabBarFragment.ToggleMessageCompanion
            int r4 = r4 + 73
            int r1 = r4 % 128
            br.com.xpinc.widgets.tabbar.presentation.TabBarFragment.ColorUtilsCompanion = r1
            int r4 = r4 % r0
            r4 = r3
        L4e:
            if (r4 == 0) goto L5d
            int r1 = br.com.xpinc.widgets.tabbar.presentation.TabBarFragment.ToggleMessageCompanion
            int r1 = r1 + 87
            int r2 = r1 % 128
            br.com.xpinc.widgets.tabbar.presentation.TabBarFragment.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            androidx.navigation.NavController r3 = r4.FlutterError()
        L5d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.widgets.tabbar.presentation.TabBarFragment.FlutterError(br.com.xpinc.widgets.tabbar.presentation.TabBarFragment):androidx.navigation.NavController");
    }

    public final SelectedFlavor getSelectedFlavor() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 25;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        SelectedFlavor selectedFlavor = this.selectedFlavor;
        if (selectedFlavor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i2 + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return selectedFlavor;
        }
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        TabBarSettings tabBarSettings;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        Fragment fragmentFindFragmentById = getChildFragmentManager().findFragmentById(R.id.FlutterError);
        Intrinsics.checkNotNull(fragmentFindFragmentById, "");
        NavController navControllerFlutterError = ((NavHostFragment) fragmentFindFragmentById).FlutterError();
        NavGraph navGraphIsEnabledMessage = navControllerFlutterError.WakelockPlusApiCompanion().IsEnabledMessage(this.navigationGraphId);
        KeyEventDispatcher.Component componentRequireActivity = requireActivity();
        if (!(componentRequireActivity instanceof TabBarSettings)) {
            int i4 = ColorUtilsCompanion + 39;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            tabBarSettings = null;
        } else {
            tabBarSettings = (TabBarSettings) componentRequireActivity;
        }
        if (tabBarSettings != null) {
            navGraphIsEnabledMessage.ColorUtils(tabBarSettings.ColorUtilsCompanion());
        }
        Intrinsics.checkNotNullParameter(navGraphIsEnabledMessage, "");
        navControllerFlutterError.IsEnabledMessage(navGraphIsEnabledMessage, null);
        SomaBottomNavigation somaBottomNavigation = ((FragmentTabBarBinding) ColorUtilsCompanion(R.animator.FlutterError(), new Object[]{this}, 609297646, R.animator.FlutterError(), -609297645, R.animator.FlutterError(), R.animator.FlutterError())).FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaBottomNavigation, "");
        ColorUtils(somaBottomNavigation, navControllerFlutterError);
        IsEnabledMessage();
        ColorUtilsCompanion();
        TabBarViewModel.ColorUtilsCompanion(PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), -1977244859, new Object[]{IsEnabledMessageCompanion()}, 1977244860);
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaBottomNavigation somaBottomNavigation = ((FragmentTabBarBinding) ColorUtilsCompanion(R.animator.FlutterError(), new Object[]{this}, 609297646, R.animator.FlutterError(), -609297645, R.animator.FlutterError(), R.animator.FlutterError())).FlutterError;
        ConstraintLayout constraintLayout = ((FragmentTabBarBinding) ColorUtilsCompanion(R.animator.FlutterError(), new Object[]{this}, 609297646, R.animator.FlutterError(), -609297645, R.animator.FlutterError(), R.animator.FlutterError())).IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        somaBottomNavigation.setY(ViewExtensionsKt.ColorUtils(constraintLayout).bottom + getResources().getDimension(br.com.xpinc.widgets.tabbar.R.dimen.IsEnabledMessageCompanion));
        int i4 = ColorUtilsCompanion + 61;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(TabBarFragment tabBarFragment, TabBarList tabBarList) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(tabBarFragment, "");
        Intrinsics.checkNotNull(tabBarList);
        tabBarFragment.ColorUtils(tabBarList);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 9;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        TabBarFragment tabBarFragment = (TabBarFragment) objArr[0];
        TabBarState tabBarState = (TabBarState) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(tabBarFragment, "");
        Intrinsics.checkNotNullParameter(tabBarState, "");
        FragmentTabBarBinding fragmentTabBarBinding = (FragmentTabBarBinding) ColorUtilsCompanion(R.animator.FlutterError(), new Object[]{tabBarFragment}, 609297646, R.animator.FlutterError(), -609297645, R.animator.FlutterError(), R.animator.FlutterError());
        int i4 = WhenMappings.$EnumSwitchMapping$0[tabBarState.ordinal()];
        if (i4 != 1) {
            int i5 = ToggleMessageCompanion + 19;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            if (i4 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            SomaBottomNavigation somaBottomNavigation = fragmentTabBarBinding.FlutterError;
            Intrinsics.checkNotNullExpressionValue(somaBottomNavigation, "");
            ViewExtentionKt.FlutterError(somaBottomNavigation);
            SomaBottomNavigation somaBottomNavigation2 = fragmentTabBarBinding.FlutterError;
            Intrinsics.checkNotNullExpressionValue(somaBottomNavigation2, "");
            ViewExtensionsKt.ColorUtils(somaBottomNavigation2, 0.0f, SpringAnimationType.IsEnabledMessage);
            int i7 = ColorUtilsCompanion + 75;
            ToggleMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        } else {
            SomaBottomNavigation somaBottomNavigation3 = fragmentTabBarBinding.FlutterError;
            Intrinsics.checkNotNullExpressionValue(somaBottomNavigation3, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaBottomNavigation3);
        }
        Unit unit = Unit.INSTANCE;
        int i9 = ToggleMessageCompanion + 63;
        ColorUtilsCompanion = i9 % 128;
        int i10 = i9 % 2;
        return unit;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        IsEnabledMessageCompanion().IsEnabledMessage().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.widgets.tabbar.presentation.TabBarFragment$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 43;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    TabBarFragment.IsEnabledMessageCompanion(this.IsEnabledMessage, (TabBarList) obj);
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = TabBarFragment.IsEnabledMessageCompanion(this.IsEnabledMessage, (TabBarList) obj);
                int i4 = ColorUtils + 53;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }));
        SingleLiveEvent<TabBarState> singleLiveEventToggleMessageCompanion = IsEnabledMessageCompanion().ToggleMessageCompanion();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "");
        singleLiveEventToggleMessageCompanion.observe(viewLifecycleOwner, new SafeObserver(new Function1() { // from class: br.com.xpinc.widgets.tabbar.presentation.TabBarFragment$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 63;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
                Unit unit = (Unit) TabBarFragment.ColorUtilsCompanion(R.animator.FlutterError(), new Object[]{this.ColorUtils, (TabBarState) obj}, -1128434645, R.animator.FlutterError(), 1128434647, R.animator.FlutterError(), R.animator.FlutterError());
                int i4 = FlutterError + 5;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return unit;
                }
                throw null;
            }
        }));
        IsEnabledMessageCompanion().IsEnabledMessageCompanion().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.widgets.tabbar.presentation.TabBarFragment$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 119;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    TabBarFragment.ColorUtils(this.ColorUtils, (Boolean) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtils = TabBarFragment.ColorUtils(this.ColorUtils, (Boolean) obj);
                int i4 = IsEnabledMessage + 125;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtils;
            }
        }));
        int i2 = ToggleMessageCompanion + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(TabBarFragment tabBarFragment, Boolean bool) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(tabBarFragment, "");
        if (bool.booleanValue()) {
            Object[] objArr = {tabBarFragment.IsEnabledMessageCompanion()};
            new PendencyDialogFragment((ModalPendency) TabBarViewModel.ColorUtilsCompanion(PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), -1609076214, objArr, 1609076216)).show(tabBarFragment.getChildFragmentManager(), Reflection.getOrCreateKotlinClass(PendencyDialogFragment.class).getSimpleName());
            int i4 = ColorUtilsCompanion + 63;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        return Unit.INSTANCE;
    }

    private final void ColorUtils(TabBarList p0) {
        int i = 2 % 2;
        Menu menu = ((FragmentTabBarBinding) ColorUtilsCompanion(R.animator.FlutterError(), new Object[]{this}, 609297646, R.animator.FlutterError(), -609297645, R.animator.FlutterError(), R.animator.FlutterError())).FlutterError.getMenu();
        menu.clear();
        Iterator<T> it = p0.getItems().iterator();
        while (!(!it.hasNext())) {
            int i2 = ToggleMessageCompanion + 107;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            TabBarItem tabBarItem = (TabBarItem) it.next();
            MenuItem menuItemAdd = menu.add(0, IsEnabledMessageCompanion().IsEnabledMessageCompanion(tabBarItem.getItem().getId()), 0, tabBarItem.getTitle());
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
            IsEnabledMessageCompanion();
            menuItemAdd.setIcon(ContextExtensionKt.IsEnabledMessageCompanion(contextRequireContext, TabBarViewModel.ColorUtils(tabBarItem))).setShowAsAction(2);
        }
        int i4 = ColorUtilsCompanion + 11;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils(final SomaBottomNavigation somaBottomNavigation, final NavController navController) {
        int i = 2 % 2;
        BottomNavigationViewKt.IsEnabledMessageCompanion(somaBottomNavigation, navController);
        somaBottomNavigation.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() { // from class: br.com.xpinc.widgets.tabbar.presentation.TabBarFragment$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 53;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                TabBarFragment tabBarFragment = this.ColorUtils;
                if (i4 == 0) {
                    return TabBarFragment.IsEnabledMessageCompanion(tabBarFragment, somaBottomNavigation, navController, menuItem);
                }
                boolean zIsEnabledMessageCompanion = TabBarFragment.IsEnabledMessageCompanion(tabBarFragment, somaBottomNavigation, navController, menuItem);
                int i5 = 86 / 0;
                return zIsEnabledMessageCompanion;
            }
        });
        int i2 = ToggleMessageCompanion + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 85 / 0;
        }
    }

    private static final boolean ColorUtilsCompanion(TabBarFragment tabBarFragment, SomaBottomNavigation somaBottomNavigation, NavController navController, MenuItem menuItem) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(tabBarFragment, "");
        Intrinsics.checkNotNullParameter(somaBottomNavigation, "");
        Intrinsics.checkNotNullParameter(navController, "");
        Intrinsics.checkNotNullParameter(menuItem, "");
        tabBarFragment.IsEnabledMessageCompanion().FlutterError(String.valueOf(menuItem.getTitle()));
        if (((FragmentTabBarBinding) ColorUtilsCompanion(R.animator.FlutterError(), new Object[]{tabBarFragment}, 609297646, R.animator.FlutterError(), -609297645, R.animator.FlutterError(), R.animator.FlutterError())).FlutterError.getSelectedItemId() == menuItem.getItemId()) {
            return false;
        }
        tabBarFragment.IsEnabledMessageCompanion().ColorUtils(menuItem.getItemId());
        KeyEventDispatcher.Component activity = tabBarFragment.getActivity();
        TabBarClickListener tabBarClickListener = activity instanceof TabBarClickListener ? (TabBarClickListener) activity : null;
        if (tabBarClickListener == null) {
            navController.IsEnabledMessageCompanion(menuItem.getItemId(), null, null);
            return true;
        }
        int i4 = ToggleMessageCompanion + 109;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return tabBarClickListener.IsEnabledMessageCompanion(navController, menuItem);
        }
        int i5 = 22 / 0;
        return tabBarClickListener.IsEnabledMessageCompanion(navController, menuItem);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/widgets/tabbar/presentation/TabBarFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/widgets/tabbar/presentation/TabBarFragment;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/widgets/tabbar/presentation/TabBarFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static TabBarFragment IsEnabledMessageCompanion() {
            int i = 2 % 2;
            TabBarFragment tabBarFragment = new TabBarFragment();
            int i2 = IsEnabledMessageCompanion + 75;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return tabBarFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.widgets.tabbar.presentation.PendencyDialogClickListener
    public final void ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Uri uri = Uri.parse(p0);
            Intrinsics.checkNotNullExpressionValue(uri, "");
            Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(uri);
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
            DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, contextRequireContext);
            return;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Uri uri2 = Uri.parse(p0);
        Intrinsics.checkNotNullExpressionValue(uri2, "");
        Intent intentColorUtils2 = DeeplinkExtensionsKt.ColorUtils(uri2);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "");
        DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils2, contextRequireContext2);
        throw null;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ((FragmentTabBarBinding) ColorUtilsCompanion(R.animator.FlutterError(), new Object[]{this}, 609297646, R.animator.FlutterError(), -609297645, R.animator.FlutterError(), R.animator.FlutterError())).FlutterError.setSelectedItemId(IsEnabledMessageCompanion().FlutterError().getId());
            throw null;
        }
        ((FragmentTabBarBinding) ColorUtilsCompanion(R.animator.FlutterError(), new Object[]{this}, 609297646, R.animator.FlutterError(), -609297645, R.animator.FlutterError(), R.animator.FlutterError())).FlutterError.setSelectedItemId(IsEnabledMessageCompanion().FlutterError().getId());
        int i3 = ToggleMessageCompanion + 69;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        TabBarFragment tabBarFragment = (TabBarFragment) objArr[0];
        TabBarState tabBarState = (TabBarState) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtilsCompanion(R.animator.FlutterError(), new Object[]{tabBarFragment, tabBarState}, 675747292, R.animator.FlutterError(), -675747292, R.animator.FlutterError(), R.animator.FlutterError());
        int i4 = ColorUtilsCompanion + 45;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void setSelectedFlavor(SelectedFlavor selectedFlavor) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(selectedFlavor, "");
        this.selectedFlavor = selectedFlavor;
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 109;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        return (View) ColorUtilsCompanion(R.animator.FlutterError(), new Object[]{this, p0, p1, p2}, 884593905, R.animator.FlutterError(), -884593902, R.animator.FlutterError(), R.animator.FlutterError());
    }

    private static final Unit ColorUtils(TabBarFragment tabBarFragment, TabBarState tabBarState) {
        return (Unit) ColorUtilsCompanion(R.animator.FlutterError(), new Object[]{tabBarFragment, tabBarState}, 675747292, R.animator.FlutterError(), -675747292, R.animator.FlutterError(), R.animator.FlutterError());
    }

    private final FragmentTabBarBinding FlutterError() {
        return (FragmentTabBarBinding) ColorUtilsCompanion(R.animator.FlutterError(), new Object[]{this}, 609297646, R.animator.FlutterError(), -609297645, R.animator.FlutterError(), R.animator.FlutterError());
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(TabBarFragment tabBarFragment, TabBarState tabBarState) {
        return (Unit) ColorUtilsCompanion(R.animator.FlutterError(), new Object[]{tabBarFragment, tabBarState}, -1128434645, R.animator.FlutterError(), 1128434647, R.animator.FlutterError(), R.animator.FlutterError());
    }

    public static /* synthetic */ Unit ColorUtils(TabBarFragment tabBarFragment, Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(tabBarFragment, bool);
        int i4 = ColorUtilsCompanion + 81;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(TabBarFragment tabBarFragment, TabBarList tabBarList) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 91;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FlutterError(tabBarFragment, tabBarList);
            throw null;
        }
        Unit unitFlutterError = FlutterError(tabBarFragment, tabBarList);
        int i3 = ToggleMessageCompanion + 79;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unitFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int FlutterError;

        static {
            int[] iArr = new int[TabBarState.values().length];
            try {
                iArr[TabBarState.ColorUtilsCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TabBarState.ColorUtils.ordinal()] = 2;
                int i = FlutterError + 89;
                ColorUtils = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = ColorUtils + 99;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public static /* synthetic */ boolean IsEnabledMessageCompanion(TabBarFragment tabBarFragment, SomaBottomNavigation somaBottomNavigation, NavController navController, MenuItem menuItem) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtilsCompanion = ColorUtilsCompanion(tabBarFragment, somaBottomNavigation, navController, menuItem);
        int i4 = ColorUtilsCompanion + 43;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zColorUtilsCompanion;
    }

    public static /* synthetic */ NavController IsEnabledMessageCompanion(TabBarFragment tabBarFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        NavController navControllerFlutterError = FlutterError(tabBarFragment);
        int i4 = ColorUtilsCompanion + 107;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return navControllerFlutterError;
    }
}
