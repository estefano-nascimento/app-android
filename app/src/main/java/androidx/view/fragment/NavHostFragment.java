package androidx.view.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.view.C0322R;
import androidx.view.NavBackStackEntry;
import androidx.view.NavBackStackEntryState;
import androidx.view.NavController;
import androidx.view.NavHost;
import androidx.view.NavHostController;
import androidx.view.Navigation;
import androidx.view.Navigator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0001-B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0006\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J)\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\fJ!\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\u001e\u001a\u00020!8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b \u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0011\u0010(\u001a\u00020&8G¢\u0006\u0006\u001a\u0004\b\u001e\u0010'R\u0018\u0010#\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b(\u0010*R\u0018\u0010,\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b%\u0010+"}, d2 = {"Landroidx/navigation/fragment/NavHostFragment;", "Landroidx/fragment/app/Fragment;", "Landroidx/navigation/NavHost;", "<init>", "()V", "Landroid/content/Context;", "p0", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "Landroid/util/AttributeSet;", "onInflate", "(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/os/Bundle;)V", "", "onPrimaryNavigationFragmentChanged", "(Z)V", "onSaveInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "FlutterError", "Z", "ColorUtilsCompanion", "", "I", "ColorUtils", "Ljava/lang/Boolean;", "IsEnabledMessageCompanion", "Landroidx/navigation/NavController;", "()Landroidx/navigation/NavController;", "IsEnabledMessage", "Landroidx/navigation/NavHostController;", "Landroidx/navigation/NavHostController;", "Landroid/view/View;", "WakelockPlusApiCompanion", "Companion"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class NavHostFragment extends Fragment implements NavHost {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private NavHostController ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private View WakelockPlusApiCompanion;

    public final NavController FlutterError() {
        NavHostController navHostController = this.ColorUtils;
        if (navHostController == null) {
            throw new IllegalStateException("NavController is not available before onCreate()".toString());
        }
        if (navHostController != null) {
            return navHostController;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.navigation.NavHostController");
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        super.onAttach(p0);
        if (this.ColorUtilsCompanion) {
            new BackStackRecord(getParentFragmentManager()).IsEnabledMessageCompanion(this).FlutterError();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r17) {
        /*
            Method dump skipped, instruction units count: 511
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.view.fragment.NavHostFragment.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public void onPrimaryNavigationFragmentChanged(boolean p0) {
        NavHostController navHostController = this.ColorUtils;
        if (navHostController == null) {
            this.IsEnabledMessageCompanion = Boolean.valueOf(p0);
        } else if (navHostController != null) {
            navHostController.ColorUtilsCompanion(p0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        FragmentContainerView fragmentContainerView = new FragmentContainerView(context);
        int id = getId();
        if (id == 0 || id == -1) {
            id = R.id.ColorUtilsCompanion;
        }
        fragmentContainerView.setId(id);
        return fragmentContainerView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View p0, Bundle p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        if (!(p0 instanceof ViewGroup)) {
            StringBuilder sb = new StringBuilder("created host view ");
            sb.append(p0);
            sb.append(" is not a ViewGroup");
            throw new IllegalStateException(sb.toString().toString());
        }
        Navigation.IsEnabledMessageCompanion(p0, this.ColorUtils);
        if (p0.getParent() != null) {
            Object parent = p0.getParent();
            if (parent == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.View");
            }
            View view = (View) parent;
            this.WakelockPlusApiCompanion = view;
            Intrinsics.checkNotNull(view);
            if (view.getId() == getId()) {
                View view2 = this.WakelockPlusApiCompanion;
                Intrinsics.checkNotNull(view2);
                Navigation.IsEnabledMessageCompanion(view2, this.ColorUtils);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onInflate(Context p0, AttributeSet p1, Bundle p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        super.onInflate(p0, p1, p2);
        TypedArray typedArrayObtainStyledAttributes = p0.obtainStyledAttributes(p1, C0322R.styleable.WakelockPlusApi);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C0322R.styleable.WakelockPlusApiCompanion, 0);
        if (resourceId != 0) {
            this.FlutterError = resourceId;
        }
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = p0.obtainStyledAttributes(p1, R.styleable.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes2, "");
        if (typedArrayObtainStyledAttributes2.getBoolean(R.styleable.ToggleMessage, false)) {
            this.ColorUtilsCompanion = true;
        }
        Unit unit2 = Unit.INSTANCE;
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle p0) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onSaveInstanceState(p0);
        NavHostController navHostController = this.ColorUtils;
        Intrinsics.checkNotNull(navHostController);
        ArrayList<String> arrayList = new ArrayList<>();
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : MapsKt.toMap(navHostController.IsEnabledMessageCompanion.IsEnabledMessageCompanion).entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleColorUtilsCompanion = ((Navigator) entry.getValue()).ColorUtilsCompanion();
            if (bundleColorUtilsCompanion != null) {
                arrayList.add(str);
                bundle2.putBundle(str, bundleColorUtilsCompanion);
            }
        }
        if (!arrayList.isEmpty()) {
            bundle = new Bundle();
            bundle2.putStringArrayList("android-support-nav:controller:navigatorState:names", arrayList);
            bundle.putBundle("android-support-nav:controller:navigatorState", bundle2);
        } else {
            bundle = null;
        }
        if (!navHostController.IsEnabledMessage().isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            Parcelable[] parcelableArr = new Parcelable[navHostController.IsEnabledMessage().size()];
            Iterator<NavBackStackEntry> it = navHostController.IsEnabledMessage().iterator();
            int i = 0;
            while (it.hasNext()) {
                parcelableArr[i] = new NavBackStackEntryState(it.next());
                i++;
            }
            bundle.putParcelableArray("android-support-nav:controller:backStack", parcelableArr);
        }
        if (!navHostController.ColorUtilsCompanion.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            int[] iArr = new int[navHostController.ColorUtilsCompanion.size()];
            ArrayList<String> arrayList2 = new ArrayList<>();
            int i2 = 0;
            for (Map.Entry<Integer, String> entry2 : navHostController.ColorUtilsCompanion.entrySet()) {
                int iIntValue = entry2.getKey().intValue();
                String value = entry2.getValue();
                iArr[i2] = iIntValue;
                arrayList2.add(value);
                i2++;
            }
            bundle.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
            bundle.putStringArrayList("android-support-nav:controller:backStackIds", arrayList2);
        }
        if (!navHostController.ColorUtils.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            ArrayList<String> arrayList3 = new ArrayList<>();
            for (Map.Entry<String, ArrayDeque<NavBackStackEntryState>> entry3 : navHostController.ColorUtils.entrySet()) {
                String key = entry3.getKey();
                ArrayDeque<NavBackStackEntryState> value2 = entry3.getValue();
                arrayList3.add(key);
                Parcelable[] parcelableArr2 = new Parcelable[value2.size()];
                int i3 = 0;
                for (NavBackStackEntryState navBackStackEntryState : value2) {
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    parcelableArr2[i3] = navBackStackEntryState;
                    i3++;
                }
                StringBuilder sb = new StringBuilder("android-support-nav:controller:backStackStates:");
                sb.append(key);
                bundle.putParcelableArray(sb.toString(), parcelableArr2);
            }
            bundle.putStringArrayList("android-support-nav:controller:backStackStates", arrayList3);
        }
        if (navHostController.ToggleMessageCompanion) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android-support-nav:controller:deepLinkHandled", navHostController.ToggleMessageCompanion);
        }
        if (bundle != null) {
            p0.putBundle("android-support-nav:fragment:navControllerState", bundle);
        }
        if (this.ColorUtilsCompanion) {
            p0.putBoolean("android-support-nav:fragment:defaultHost", true);
        }
        int i4 = this.FlutterError;
        if (i4 != 0) {
            p0.putInt("android-support-nav:fragment:graphId", i4);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        View view = this.WakelockPlusApiCompanion;
        if (view != null && Navigation.ColorUtils(view) == this.ColorUtils) {
            Navigation.IsEnabledMessageCompanion(view, null);
        }
        this.WakelockPlusApiCompanion = null;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/navigation/fragment/NavHostFragment$Companion;", "", "<init>", "()V", "Landroidx/fragment/app/Fragment;", "p0", "Landroidx/navigation/NavController;", "FlutterError", "(Landroidx/fragment/app/Fragment;)Landroidx/navigation/NavController;"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public static NavController FlutterError(Fragment p0) {
            Dialog dialog;
            Window window;
            Intrinsics.checkNotNullParameter(p0, "");
            for (Fragment parentFragment = p0; parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
                if (parentFragment instanceof NavHostFragment) {
                    NavHostController navHostController = ((NavHostFragment) parentFragment).ColorUtils;
                    if (navHostController != null) {
                        return navHostController;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type androidx.navigation.NavController");
                }
                Fragment fragment = parentFragment.getParentFragmentManager().ICustomTabsService;
                if (fragment instanceof NavHostFragment) {
                    NavHostController navHostController2 = ((NavHostFragment) fragment).ColorUtils;
                    if (navHostController2 != null) {
                        return navHostController2;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type androidx.navigation.NavController");
                }
            }
            View view = p0.getView();
            if (view != null) {
                return Navigation.ColorUtils(view);
            }
            View decorView = null;
            DialogFragment dialogFragment = p0 instanceof DialogFragment ? (DialogFragment) p0 : null;
            if (dialogFragment != null && (dialog = dialogFragment.getDialog()) != null && (window = dialog.getWindow()) != null) {
                decorView = window.getDecorView();
            }
            if (decorView != null) {
                return Navigation.ColorUtils(decorView);
            }
            StringBuilder sb = new StringBuilder("Fragment ");
            sb.append(p0);
            sb.append(" does not have a NavController set");
            throw new IllegalStateException(sb.toString());
        }

        public static /* synthetic */ NavHostFragment IsEnabledMessage(int i) {
            Bundle bundle;
            if (i != 0) {
                bundle = new Bundle();
                bundle.putInt("android-support-nav:fragment:graphId", i);
            } else {
                bundle = null;
            }
            NavHostFragment navHostFragment = new NavHostFragment();
            if (bundle != null) {
                navHostFragment.setArguments(bundle);
            }
            return navHostFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
