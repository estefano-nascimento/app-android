package androidx.view.ui;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.widget.Openable;
import androidx.view.ActivityNavigator;
import androidx.view.NavBackStackEntry;
import androidx.view.NavController;
import androidx.view.NavDestination;
import androidx.view.NavGraph;
import androidx.view.NavOptions;
import androidx.view.ui.AppBarConfiguration;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.navigation.NavigationBarView;
import com.google.android.material.navigation.NavigationView;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0007\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0007\u0010\u0013J\u001f\u0010\r\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\r\u0010\u0016J\u001b\u0010\r\u001a\u00020\f*\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\r\u0010\u0019J#\u0010\r\u001a\u00020\f*\u00020\u00172\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u001aH\u0001¢\u0006\u0004\b\r\u0010\u001b"}, d2 = {"Landroidx/navigation/ui/NavigationUI;", "", "<init>", "()V", "Landroid/view/View;", "p0", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "IsEnabledMessageCompanion", "(Landroid/view/View;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroidx/navigation/NavController;", "Landroidx/navigation/ui/AppBarConfiguration;", "p1", "", "IsEnabledMessage", "(Landroidx/navigation/NavController;Landroidx/navigation/ui/AppBarConfiguration;)Z", "Landroid/view/MenuItem;", "ColorUtilsCompanion", "(Landroid/view/MenuItem;Landroidx/navigation/NavController;)Z", "p2", "(Landroid/view/MenuItem;Landroidx/navigation/NavController;Z)Z", "Lcom/google/android/material/navigation/NavigationBarView;", "", "(Lcom/google/android/material/navigation/NavigationBarView;Landroidx/navigation/NavController;)V", "Landroidx/navigation/NavDestination;", "", "(Landroidx/navigation/NavDestination;I)Z", "", "(Landroidx/navigation/NavDestination;Ljava/util/Set;)Z"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NavigationUI {
    public static final NavigationUI INSTANCE = new NavigationUI();

    private NavigationUI() {
    }

    @JvmStatic
    private static boolean ColorUtilsCompanion(MenuItem p0, NavController p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        NavOptions.Builder builder = new NavOptions.Builder();
        builder.WakelockPlusApiCompanion = true;
        builder.WakelockPlusApi = true;
        NavBackStackEntry navBackStackEntryLastOrNull = p1.IsEnabledMessage().lastOrNull();
        NavDestination navDestination = navBackStackEntryLastOrNull != null ? navBackStackEntryLastOrNull.ColorUtilsCompanion : null;
        Intrinsics.checkNotNull(navDestination);
        NavGraph navGraph = navDestination.WakelockPlusApi;
        Intrinsics.checkNotNull(navGraph);
        if (navGraph.IsEnabledMessage(p0.getItemId(), true) instanceof ActivityNavigator.Destination) {
            builder.ColorUtils = R.anim.ColorUtilsCompanion;
            builder.IsEnabledMessage = R.anim.IsEnabledMessage;
            builder.FlutterError = R.anim.IsEnabledMessageCompanion;
            builder.IsEnabledMessageCompanion = R.anim.FlutterError;
        } else {
            builder.ColorUtils = R.animator.ColorUtilsCompanion;
            builder.IsEnabledMessage = R.animator.IsEnabledMessageCompanion;
            builder.FlutterError = R.animator.FlutterError;
            builder.IsEnabledMessageCompanion = R.animator.IsEnabledMessage;
        }
        if ((p0.getOrder() & 196608) == 0) {
            NavGraph.Companion companion = NavGraph.INSTANCE;
            builder.ColorUtilsCompanion = NavGraph.Companion.ColorUtilsCompanion(p1.ToggleMessage()).Messages_gKt;
            builder.ToggleMessage = null;
            builder.Messages_gKt = false;
            builder.ToggleMessageCompanion = true;
        }
        try {
            p1.IsEnabledMessageCompanion(p0.getItemId(), null, builder.FlutterError());
            NavBackStackEntry navBackStackEntryLastOrNull2 = p1.IsEnabledMessage().lastOrNull();
            NavDestination navDestination2 = navBackStackEntryLastOrNull2 != null ? navBackStackEntryLastOrNull2.ColorUtilsCompanion : null;
            if (navDestination2 != null) {
                if (IsEnabledMessage(navDestination2, p0.getItemId())) {
                    return true;
                }
            }
        } catch (IllegalArgumentException unused) {
        }
        return false;
    }

    @NavigationUiSaveStateControl
    @JvmStatic
    private static boolean IsEnabledMessageCompanion(MenuItem p0, NavController p1, boolean p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (!(!p2)) {
            throw new IllegalStateException("Leave the saveState parameter out entirely to use the non-experimental version of this API, which saves the state by default".toString());
        }
        NavOptions.Builder builder = new NavOptions.Builder();
        builder.WakelockPlusApiCompanion = true;
        NavBackStackEntry navBackStackEntryLastOrNull = p1.IsEnabledMessage().lastOrNull();
        NavDestination navDestination = navBackStackEntryLastOrNull != null ? navBackStackEntryLastOrNull.ColorUtilsCompanion : null;
        Intrinsics.checkNotNull(navDestination);
        NavGraph navGraph = navDestination.WakelockPlusApi;
        Intrinsics.checkNotNull(navGraph);
        if (navGraph.IsEnabledMessage(p0.getItemId(), true) instanceof ActivityNavigator.Destination) {
            builder.ColorUtils = R.anim.ColorUtilsCompanion;
            builder.IsEnabledMessage = R.anim.IsEnabledMessage;
            builder.FlutterError = R.anim.IsEnabledMessageCompanion;
            builder.IsEnabledMessageCompanion = R.anim.FlutterError;
        } else {
            builder.ColorUtils = R.animator.ColorUtilsCompanion;
            builder.IsEnabledMessage = R.animator.IsEnabledMessageCompanion;
            builder.FlutterError = R.animator.FlutterError;
            builder.IsEnabledMessageCompanion = R.animator.IsEnabledMessage;
        }
        if ((p0.getOrder() & 196608) == 0) {
            NavGraph.Companion companion = NavGraph.INSTANCE;
            NavOptions.Builder.ColorUtils(builder, NavGraph.Companion.ColorUtilsCompanion(p1.ToggleMessage()).Messages_gKt, false);
        }
        try {
            p1.IsEnabledMessageCompanion(p0.getItemId(), null, builder.FlutterError());
            NavBackStackEntry navBackStackEntryLastOrNull2 = p1.IsEnabledMessage().lastOrNull();
            NavDestination navDestination2 = navBackStackEntryLastOrNull2 != null ? navBackStackEntryLastOrNull2.ColorUtilsCompanion : null;
            if (navDestination2 != null) {
                if (IsEnabledMessage(navDestination2, p0.getItemId())) {
                    return true;
                }
            }
        } catch (IllegalArgumentException unused) {
        }
        return false;
    }

    @JvmStatic
    private static boolean IsEnabledMessage(NavController p0, AppBarConfiguration p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Openable isEnabledMessageCompanion = p1.getIsEnabledMessageCompanion();
        NavBackStackEntry navBackStackEntryLastOrNull = p0.IsEnabledMessage().lastOrNull();
        NavDestination navDestination = navBackStackEntryLastOrNull != null ? navBackStackEntryLastOrNull.ColorUtilsCompanion : null;
        Set<Integer> setIsEnabledMessageCompanion = p1.IsEnabledMessageCompanion();
        if (isEnabledMessageCompanion != null && navDestination != null && IsEnabledMessage(navDestination, setIsEnabledMessageCompanion)) {
            isEnabledMessageCompanion.IsEnabledMessageCompanion();
            return true;
        }
        if (p0.WakelockPlusApi()) {
            return true;
        }
        AppBarConfiguration.OnNavigateUpListener isEnabledMessage = p1.getIsEnabledMessage();
        if (isEnabledMessage != null) {
            return isEnabledMessage.FlutterError();
        }
        return false;
    }

    @JvmStatic
    private static BottomSheetBehavior<?> IsEnabledMessageCompanion(View p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        ViewGroup.LayoutParams layoutParams = p0.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.LayoutParams)) {
            Object parent = p0.getParent();
            if (parent instanceof View) {
                return IsEnabledMessageCompanion((View) parent);
            }
            return null;
        }
        CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).ToggleMessageCompanion;
        if (behavior instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) behavior;
        }
        return null;
    }

    @JvmStatic
    public static final void IsEnabledMessage(NavigationBarView p0, final NavController p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        p0.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() { // from class: androidx.navigation.ui.NavigationUI$$ExternalSyntheticLambda2
            @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                return NavigationUI.ColorUtilsCompanion(p1, menuItem);
            }
        });
        final WeakReference weakReference = new WeakReference(p0);
        p1.ColorUtilsCompanion(new NavController.OnDestinationChangedListener() { // from class: androidx.navigation.ui.NavigationUI$setupWithNavController$9
            @Override // androidx.navigation.NavController.OnDestinationChangedListener
            public final void IsEnabledMessage(NavController p02, NavDestination p12, Bundle p2) {
                Intrinsics.checkNotNullParameter(p02, "");
                Intrinsics.checkNotNullParameter(p12, "");
                NavigationBarView navigationBarView = weakReference.get();
                if (navigationBarView == null) {
                    NavController navController = p1;
                    NavigationUI$setupWithNavController$9 navigationUI$setupWithNavController$9 = this;
                    Intrinsics.checkNotNullParameter(navigationUI$setupWithNavController$9, "");
                    navController.ArtificialStackFrames.remove(navigationUI$setupWithNavController$9);
                    return;
                }
                Menu menu = navigationBarView.getMenu();
                Intrinsics.checkNotNullExpressionValue(menu, "");
                int size = menu.size();
                for (int i = 0; i < size; i++) {
                    MenuItem item = menu.getItem(i);
                    Intrinsics.checkExpressionValueIsNotNull(item, "");
                    if (NavigationUI.IsEnabledMessage(p12, item.getItemId())) {
                        item.setChecked(true);
                    }
                }
            }
        });
    }

    @JvmStatic
    public static final boolean IsEnabledMessage(NavDestination navDestination, int i) {
        Intrinsics.checkNotNullParameter(navDestination, "");
        NavDestination.Companion companion = NavDestination.IsEnabledMessageCompanion;
        Iterator<NavDestination> it = NavDestination.Companion.IsEnabledMessageCompanion(navDestination).iterator();
        while (it.hasNext()) {
            if (it.next().Messages_gKt == i) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean IsEnabledMessage(NavDestination navDestination, Set<Integer> set) {
        Intrinsics.checkNotNullParameter(navDestination, "");
        Intrinsics.checkNotNullParameter(set, "");
        NavDestination.Companion companion = NavDestination.IsEnabledMessageCompanion;
        Iterator<NavDestination> it = NavDestination.Companion.IsEnabledMessageCompanion(navDestination).iterator();
        while (it.hasNext()) {
            if (set.contains(Integer.valueOf(it.next().Messages_gKt))) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ void FlutterError(NavController navController, AppBarConfiguration appBarConfiguration, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(navController, "");
            Intrinsics.checkNotNullParameter(appBarConfiguration, "");
            IsEnabledMessage(navController, appBarConfiguration);
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ boolean IsEnabledMessage(NavController navController, NavigationView navigationView, MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(navController, "");
        Intrinsics.checkNotNullParameter(navigationView, "");
        Intrinsics.checkNotNullParameter(menuItem, "");
        boolean zColorUtilsCompanion = ColorUtilsCompanion(menuItem, navController);
        if (zColorUtilsCompanion) {
            ViewParent parent = navigationView.getParent();
            if (parent instanceof Openable) {
                ((Openable) parent).FlutterError();
            } else {
                BottomSheetBehavior<?> bottomSheetBehaviorIsEnabledMessageCompanion = IsEnabledMessageCompanion(navigationView);
                if (bottomSheetBehaviorIsEnabledMessageCompanion != null) {
                    bottomSheetBehaviorIsEnabledMessageCompanion.setState(5);
                }
            }
        }
        return zColorUtilsCompanion;
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(NavController navController, MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(navController, "");
        Intrinsics.checkNotNullParameter(menuItem, "");
        return ColorUtilsCompanion(menuItem, navController);
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(NavController navController, boolean z, MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(navController, "");
        Intrinsics.checkNotNullParameter(menuItem, "");
        return IsEnabledMessageCompanion(menuItem, navController, z);
    }

    public static /* synthetic */ boolean IsEnabledMessageCompanion(NavController navController, boolean z, NavigationView navigationView, MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(navController, "");
        Intrinsics.checkNotNullParameter(navigationView, "");
        Intrinsics.checkNotNullParameter(menuItem, "");
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(menuItem, navController, z);
        if (zIsEnabledMessageCompanion) {
            ViewParent parent = navigationView.getParent();
            if (parent instanceof Openable) {
                ((Openable) parent).FlutterError();
            } else {
                BottomSheetBehavior<?> bottomSheetBehaviorIsEnabledMessageCompanion = IsEnabledMessageCompanion(navigationView);
                if (bottomSheetBehaviorIsEnabledMessageCompanion != null) {
                    bottomSheetBehaviorIsEnabledMessageCompanion.setState(5);
                }
            }
        }
        return zIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void ColorUtilsCompanion(NavController navController, AppBarConfiguration appBarConfiguration, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(navController, "");
            Intrinsics.checkNotNullParameter(appBarConfiguration, "");
            IsEnabledMessage(navController, appBarConfiguration);
        } finally {
            Callback.onClick_exit();
        }
    }
}
