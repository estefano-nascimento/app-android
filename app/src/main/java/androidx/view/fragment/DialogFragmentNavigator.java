package androidx.view.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentOnAttachListener;
import androidx.view.FloatingWindow;
import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;
import androidx.view.NavBackStackEntry;
import androidx.view.NavDestination;
import androidx.view.NavOptions;
import androidx.view.Navigator;
import androidx.view.NavigatorState;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Navigator.Name(ColorUtils = "dialog")
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002!\"B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0015\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u0014\u0010\u0012\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 "}, d2 = {"Landroidx/navigation/fragment/DialogFragmentNavigator;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/fragment/DialogFragmentNavigator$Destination;", "Landroid/content/Context;", "p0", "Landroidx/fragment/app/FragmentManager;", "p1", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;)V", "", "Landroidx/navigation/NavBackStackEntry;", "Landroidx/navigation/NavOptions;", "Landroidx/navigation/Navigator$Extras;", "p2", "", "ColorUtils", "(Ljava/util/List;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V", "Landroidx/navigation/NavigatorState;", "FlutterError", "(Landroidx/navigation/NavigatorState;)V", "", "ColorUtilsCompanion", "(Landroidx/navigation/NavBackStackEntry;Z)V", "IsEnabledMessageCompanion", "Landroid/content/Context;", "Landroidx/fragment/app/FragmentManager;", "Landroidx/lifecycle/LifecycleEventObserver;", "IsEnabledMessage", "Landroidx/lifecycle/LifecycleEventObserver;", "", "", "WakelockPlusApiCompanion", "Ljava/util/Set;", "Companion", "Destination"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DialogFragmentNavigator extends Navigator<Destination> {
    private static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FragmentManager ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final LifecycleEventObserver FlutterError;
    private final Context IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Set<String> ColorUtils;

    public DialogFragmentNavigator(Context context, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        this.IsEnabledMessageCompanion = context;
        this.ColorUtilsCompanion = fragmentManager;
        this.ColorUtils = new LinkedHashSet();
        this.FlutterError = new LifecycleEventObserver() { // from class: androidx.navigation.fragment.DialogFragmentNavigator$$ExternalSyntheticLambda1
            @Override // androidx.view.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                DialogFragmentNavigator.IsEnabledMessageCompanion(this.FlutterError, lifecycleOwner, event);
            }
        };
    }

    @Override // androidx.view.Navigator
    public final void FlutterError(NavigatorState p0) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(p0, "");
        super.FlutterError(p0);
        for (NavBackStackEntry navBackStackEntry : p0.ColorUtilsCompanion().ColorUtilsCompanion()) {
            DialogFragment dialogFragment = (DialogFragment) this.ColorUtilsCompanion.findFragmentByTag(navBackStackEntry.getWakelockPlusApiCompanion());
            if (dialogFragment == null || (lifecycle = dialogFragment.getLifecycle()) == null) {
                this.ColorUtils.add(navBackStackEntry.getWakelockPlusApiCompanion());
            } else {
                lifecycle.addObserver(this.FlutterError);
            }
        }
        this.ColorUtilsCompanion._BOUNDARY.add(new FragmentOnAttachListener() { // from class: androidx.navigation.fragment.DialogFragmentNavigator$$ExternalSyntheticLambda0
            @Override // androidx.fragment.app.FragmentOnAttachListener
            public final void onAttachFragment(FragmentManager fragmentManager, Fragment fragment) {
                DialogFragmentNavigator.IsEnabledMessageCompanion(this.ColorUtils, fragmentManager, fragment);
            }
        });
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0018\u001a\u00020\u00148G¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Landroidx/navigation/fragment/DialogFragmentNavigator$Destination;", "Landroidx/navigation/NavDestination;", "Landroidx/navigation/FloatingWindow;", "Landroidx/navigation/Navigator;", "p0", "<init>", "(Landroidx/navigation/Navigator;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroid/content/Context;", "Landroid/util/AttributeSet;", "p1", "", "IsEnabledMessageCompanion", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "IsEnabledMessage", "Ljava/lang/String;", "FlutterError", "ColorUtilsCompanion", "()Ljava/lang/String;"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static class Destination extends NavDestination implements FloatingWindow {

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private String FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Destination(Navigator<? extends Destination> navigator) {
            super(navigator);
            Intrinsics.checkNotNullParameter(navigator, "");
        }

        public final String ColorUtilsCompanion() {
            String str = this.FlutterError;
            if (str == null) {
                throw new IllegalStateException("DialogFragment class was not set".toString());
            }
            if (str != null) {
                return str;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }

        @Override // androidx.view.NavDestination
        public final void IsEnabledMessageCompanion(Context p0, AttributeSet p1) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            super.IsEnabledMessageCompanion(p0, p1);
            TypedArray typedArrayObtainAttributes = p0.getResources().obtainAttributes(p1, R.styleable.FlutterError);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "");
            String string = typedArrayObtainAttributes.getString(R.styleable.ColorUtilsCompanion);
            if (string != null) {
                Intrinsics.checkNotNullParameter(string, "");
                this.FlutterError = string;
            }
            typedArrayObtainAttributes.recycle();
        }

        @Override // androidx.view.NavDestination
        public boolean equals(Object p0) {
            return p0 != null && (p0 instanceof Destination) && super.equals(p0) && Intrinsics.areEqual(this.FlutterError, ((Destination) p0).FlutterError);
        }

        @Override // androidx.view.NavDestination
        public int hashCode() {
            int iHashCode = super.hashCode();
            String str = this.FlutterError;
            return (iHashCode * 31) + (str != null ? str.hashCode() : 0);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/navigation/fragment/DialogFragmentNavigator$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 6, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(DialogFragmentNavigator dialogFragmentNavigator, FragmentManager fragmentManager, Fragment fragment) {
        Intrinsics.checkNotNullParameter(dialogFragmentNavigator, "");
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        Intrinsics.checkNotNullParameter(fragment, "");
        Set<String> set = dialogFragmentNavigator.ColorUtils;
        if (TypeIntrinsics.asMutableCollection(set).remove(fragment.getTag())) {
            fragment.getLifecycle().addObserver(dialogFragmentNavigator.FlutterError);
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(DialogFragmentNavigator dialogFragmentNavigator, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        NavBackStackEntry navBackStackEntryPrevious;
        Intrinsics.checkNotNullParameter(dialogFragmentNavigator, "");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
        Intrinsics.checkNotNullParameter(event, "");
        if (event == Lifecycle.Event.ON_CREATE) {
            DialogFragment dialogFragment = (DialogFragment) lifecycleOwner;
            NavigatorState navigatorState = dialogFragmentNavigator.ColorUtils;
            if (navigatorState == null) {
                throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached".toString());
            }
            List<NavBackStackEntry> listColorUtilsCompanion = navigatorState.ColorUtilsCompanion().ColorUtilsCompanion();
            if (!(listColorUtilsCompanion instanceof Collection) || !listColorUtilsCompanion.isEmpty()) {
                Iterator<T> it = listColorUtilsCompanion.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((NavBackStackEntry) it.next()).getWakelockPlusApiCompanion(), dialogFragment.getTag())) {
                        return;
                    }
                }
            }
            dialogFragment.dismiss();
            return;
        }
        if (event == Lifecycle.Event.ON_STOP) {
            DialogFragment dialogFragment2 = (DialogFragment) lifecycleOwner;
            if (dialogFragment2.requireDialog().isShowing()) {
                return;
            }
            NavigatorState navigatorState2 = dialogFragmentNavigator.ColorUtils;
            if (navigatorState2 == null) {
                throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached".toString());
            }
            List<NavBackStackEntry> listColorUtilsCompanion2 = navigatorState2.ColorUtilsCompanion().ColorUtilsCompanion();
            ListIterator<NavBackStackEntry> listIterator = listColorUtilsCompanion2.listIterator(listColorUtilsCompanion2.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    navBackStackEntryPrevious = null;
                    break;
                } else {
                    navBackStackEntryPrevious = listIterator.previous();
                    if (Intrinsics.areEqual(navBackStackEntryPrevious.getWakelockPlusApiCompanion(), dialogFragment2.getTag())) {
                        break;
                    }
                }
            }
            if (navBackStackEntryPrevious != null) {
                NavBackStackEntry navBackStackEntry = navBackStackEntryPrevious;
                Intrinsics.areEqual(CollectionsKt.lastOrNull((List) listColorUtilsCompanion2), navBackStackEntry);
                dialogFragmentNavigator.ColorUtilsCompanion(navBackStackEntry, false);
            } else {
                StringBuilder sb = new StringBuilder("Dialog ");
                sb.append(dialogFragment2);
                sb.append(" has already been popped off of the Navigation back stack");
                throw new IllegalStateException(sb.toString().toString());
            }
        }
    }

    @Override // androidx.view.Navigator
    public final /* synthetic */ NavDestination FlutterError() {
        return new Destination(this);
    }

    @Override // androidx.view.Navigator
    public final void ColorUtils(List<NavBackStackEntry> p0, NavOptions p1, Navigator.Extras p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentManager fragmentManager = this.ColorUtilsCompanion;
        if (fragmentManager.ICustomTabsCallbackStub || fragmentManager.ICustomTabsCallbackStubProxy) {
            return;
        }
        for (NavBackStackEntry navBackStackEntry : p0) {
            Destination destination = (Destination) navBackStackEntry.ColorUtilsCompanion;
            String strColorUtilsCompanion = destination.ColorUtilsCompanion();
            if (strColorUtilsCompanion.charAt(0) == '.') {
                StringBuilder sb = new StringBuilder();
                sb.append(this.IsEnabledMessageCompanion.getPackageName());
                sb.append(strColorUtilsCompanion);
                strColorUtilsCompanion = sb.toString();
            }
            Fragment fragmentFlutterError = this.ColorUtilsCompanion._BOUNDARY().FlutterError(this.IsEnabledMessageCompanion.getClassLoader(), strColorUtilsCompanion);
            Intrinsics.checkNotNullExpressionValue(fragmentFlutterError, "");
            if (!DialogFragment.class.isAssignableFrom(fragmentFlutterError.getClass())) {
                StringBuilder sb2 = new StringBuilder("Dialog destination ");
                sb2.append(destination.ColorUtilsCompanion());
                sb2.append(" is not an instance of DialogFragment");
                throw new IllegalArgumentException(sb2.toString().toString());
            }
            DialogFragment dialogFragment = (DialogFragment) fragmentFlutterError;
            dialogFragment.setArguments(navBackStackEntry.getColorUtils());
            dialogFragment.getLifecycle().addObserver(this.FlutterError);
            dialogFragment.show(this.ColorUtilsCompanion, navBackStackEntry.getWakelockPlusApiCompanion());
            NavigatorState navigatorState = this.ColorUtils;
            if (navigatorState == null) {
                throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached".toString());
            }
            navigatorState.IsEnabledMessage(navBackStackEntry);
        }
    }

    @Override // androidx.view.Navigator
    public final void ColorUtilsCompanion(NavBackStackEntry p0, boolean p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentManager fragmentManager = this.ColorUtilsCompanion;
        if (fragmentManager.ICustomTabsCallbackStub || fragmentManager.ICustomTabsCallbackStubProxy) {
            return;
        }
        NavigatorState navigatorState = this.ColorUtils;
        if (navigatorState != null) {
            List<NavBackStackEntry> listColorUtilsCompanion = navigatorState.ColorUtilsCompanion().ColorUtilsCompanion();
            Iterator it = CollectionsKt.reversed(listColorUtilsCompanion.subList(listColorUtilsCompanion.indexOf(p0), listColorUtilsCompanion.size())).iterator();
            while (it.hasNext()) {
                Fragment fragmentFindFragmentByTag = this.ColorUtilsCompanion.findFragmentByTag(((NavBackStackEntry) it.next()).getWakelockPlusApiCompanion());
                if (fragmentFindFragmentByTag != null) {
                    fragmentFindFragmentByTag.getLifecycle().removeObserver(this.FlutterError);
                    ((DialogFragment) fragmentFindFragmentByTag).dismiss();
                }
            }
            NavigatorState navigatorState2 = this.ColorUtils;
            if (navigatorState2 == null) {
                throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached".toString());
            }
            navigatorState2.IsEnabledMessage(p0, p1);
            return;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached".toString());
    }
}
