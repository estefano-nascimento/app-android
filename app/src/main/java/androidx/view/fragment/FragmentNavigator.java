package androidx.view.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentManager.PopBackStackState;
import androidx.fragment.app.FragmentManager.SaveBackStackState;
import androidx.view.NavBackStackEntry;
import androidx.view.NavDestination;
import androidx.view.Navigator;
import androidx.view.NavigatorState;
import com.google.maps.android.BuildConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Navigator.Name(ColorUtils = "fragment")
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0017\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\"#$B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ1\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\r2\b\u0010\b\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0015J\u001f\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0013\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0010\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0013\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!"}, d2 = {"Landroidx/navigation/fragment/FragmentNavigator;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/fragment/FragmentNavigator$Destination;", "Landroid/content/Context;", "p0", "Landroidx/fragment/app/FragmentManager;", "p1", "", "p2", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;I)V", "", "Landroidx/navigation/NavBackStackEntry;", "Landroidx/navigation/NavOptions;", "Landroidx/navigation/Navigator$Extras;", "", "ColorUtils", "(Ljava/util/List;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V", "Landroid/os/Bundle;", "ColorUtilsCompanion", "(Landroid/os/Bundle;)V", "()Landroid/os/Bundle;", "", "(Landroidx/navigation/NavBackStackEntry;Z)V", "IsEnabledMessage", "I", "FlutterError", "IsEnabledMessageCompanion", "Landroid/content/Context;", "Landroidx/fragment/app/FragmentManager;", "", "", "WakelockPlusApiCompanion", "Ljava/util/Set;", "Companion", "Destination", "Extras"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class FragmentNavigator extends Navigator<Destination> {
    private static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FragmentManager ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Context ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Set<String> IsEnabledMessageCompanion;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\tR0\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/navigation/fragment/FragmentNavigator$Extras;", "Landroidx/navigation/Navigator$Extras;", "Ljava/util/LinkedHashMap;", "Landroid/view/View;", "", "Lkotlin/collections/FlutterError;", "ColorUtils", "Ljava/util/LinkedHashMap;", "ColorUtilsCompanion", "Builder"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Extras implements Navigator.Extras {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        final LinkedHashMap<View, String> ColorUtilsCompanion;

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R0\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t"}, d2 = {"Landroidx/navigation/fragment/FragmentNavigator$Extras$Builder;", "", "<init>", "()V", "Ljava/util/LinkedHashMap;", "Landroid/view/View;", "", "Lkotlin/collections/FlutterError;", "IsEnabledMessage", "Ljava/util/LinkedHashMap;", "FlutterError"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Builder {

            /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
            private final LinkedHashMap<View, String> FlutterError = new LinkedHashMap<>();
        }
    }

    public FragmentNavigator(Context context, FragmentManager fragmentManager, int i) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        this.ColorUtils = context;
        this.ColorUtilsCompanion = fragmentManager;
        this.FlutterError = i;
        this.IsEnabledMessageCompanion = new LinkedHashSet();
    }

    @Override // androidx.view.Navigator
    public final Bundle ColorUtilsCompanion() {
        if (this.IsEnabledMessageCompanion.isEmpty()) {
            return null;
        }
        return BundleKt.ColorUtils(TuplesKt.to("androidx-nav-fragment:navigator:savedIds", new ArrayList(this.IsEnabledMessageCompanion)));
    }

    @Override // androidx.view.Navigator
    public final void ColorUtilsCompanion(Bundle p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        ArrayList<String> stringArrayList = p0.getStringArrayList("androidx-nav-fragment:navigator:savedIds");
        if (stringArrayList != null) {
            this.IsEnabledMessageCompanion.clear();
            CollectionsKt.addAll(this.IsEnabledMessageCompanion, stringArrayList);
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Landroidx/navigation/fragment/FragmentNavigator$Destination;", "Landroidx/navigation/NavDestination;", "Landroidx/navigation/Navigator;", "p0", "<init>", "(Landroidx/navigation/Navigator;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroid/content/Context;", "Landroid/util/AttributeSet;", "p1", "", "IsEnabledMessageCompanion", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static class Destination extends NavDestination {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        String IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Destination(Navigator<? extends Destination> navigator) {
            super(navigator);
            Intrinsics.checkNotNullParameter(navigator, "");
        }

        @Override // androidx.view.NavDestination
        public final void IsEnabledMessageCompanion(Context p0, AttributeSet p1) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            super.IsEnabledMessageCompanion(p0, p1);
            TypedArray typedArrayObtainAttributes = p0.getResources().obtainAttributes(p1, R.styleable.ColorUtils);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "");
            String string = typedArrayObtainAttributes.getString(R.styleable.IsEnabledMessageCompanion);
            if (string != null) {
                Intrinsics.checkNotNullParameter(string, "");
                this.IsEnabledMessageCompanion = string;
            }
            Unit unit = Unit.INSTANCE;
            typedArrayObtainAttributes.recycle();
        }

        @Override // androidx.view.NavDestination
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            sb.append(" class=");
            String str = this.IsEnabledMessageCompanion;
            if (str == null) {
                sb.append(BuildConfig.TRAVIS);
            } else {
                sb.append(str);
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            return string;
        }

        @Override // androidx.view.NavDestination
        public boolean equals(Object p0) {
            return p0 != null && (p0 instanceof Destination) && super.equals(p0) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((Destination) p0).IsEnabledMessageCompanion);
        }

        @Override // androidx.view.NavDestination
        public int hashCode() {
            int iHashCode = super.hashCode();
            String str = this.IsEnabledMessageCompanion;
            return (iHashCode * 31) + (str != null ? str.hashCode() : 0);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/navigation/fragment/FragmentNavigator$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 6, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // androidx.view.Navigator
    public final /* synthetic */ NavDestination FlutterError() {
        return new Destination(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0166  */
    @Override // androidx.view.Navigator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtils(java.util.List<androidx.view.NavBackStackEntry> r19, androidx.view.NavOptions r20, androidx.navigation.Navigator.Extras r21) {
        /*
            Method dump skipped, instruction units count: 581
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.view.fragment.FragmentNavigator.ColorUtils(java.util.List, androidx.navigation.NavOptions, androidx.navigation.Navigator$Extras):void");
    }

    @Override // androidx.view.Navigator
    public final void ColorUtilsCompanion(NavBackStackEntry p0, boolean p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentManager fragmentManager = this.ColorUtilsCompanion;
        if (fragmentManager.ICustomTabsCallbackStub || fragmentManager.ICustomTabsCallbackStubProxy) {
            return;
        }
        if (p1) {
            NavigatorState navigatorState = this.ColorUtils;
            if (navigatorState != null) {
                List<NavBackStackEntry> listColorUtilsCompanion = navigatorState.ColorUtilsCompanion().ColorUtilsCompanion();
                NavBackStackEntry navBackStackEntry = (NavBackStackEntry) CollectionsKt.first((List) listColorUtilsCompanion);
                for (NavBackStackEntry navBackStackEntry2 : CollectionsKt.reversed(listColorUtilsCompanion.subList(listColorUtilsCompanion.indexOf(p0), listColorUtilsCompanion.size()))) {
                    if (!Intrinsics.areEqual(navBackStackEntry2, navBackStackEntry)) {
                        FragmentManager fragmentManager2 = this.ColorUtilsCompanion;
                        fragmentManager2.IsEnabledMessageCompanion((FragmentManager.OpGenerator) fragmentManager2.new SaveBackStackState(navBackStackEntry2.getWakelockPlusApiCompanion()), false);
                        this.IsEnabledMessageCompanion.add(navBackStackEntry2.getWakelockPlusApiCompanion());
                    }
                }
            } else {
                throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached".toString());
            }
        } else {
            FragmentManager fragmentManager3 = this.ColorUtilsCompanion;
            fragmentManager3.IsEnabledMessageCompanion((FragmentManager.OpGenerator) fragmentManager3.new PopBackStackState(p0.getWakelockPlusApiCompanion(), -1, 1), false);
        }
        NavigatorState navigatorState2 = this.ColorUtils;
        if (navigatorState2 == null) {
            throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached".toString());
        }
        navigatorState2.IsEnabledMessage(p0, p1);
    }
}
