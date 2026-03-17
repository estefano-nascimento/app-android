package androidx.view;

import android.os.Bundle;
import androidx.view.Navigator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Navigator.Name(ColorUtils = "navigation")
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\u000e\u001a\u00020\r2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Landroidx/navigation/NavGraphNavigator;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/NavGraph;", "Landroidx/navigation/NavigatorProvider;", "p0", "<init>", "(Landroidx/navigation/NavigatorProvider;)V", "", "Landroidx/navigation/NavBackStackEntry;", "Landroidx/navigation/NavOptions;", "p1", "Landroidx/navigation/Navigator$Extras;", "p2", "", "ColorUtils", "(Ljava/util/List;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V", "IsEnabledMessage", "Landroidx/navigation/NavigatorProvider;"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class NavGraphNavigator extends Navigator<NavGraph> {
    private final NavigatorProvider IsEnabledMessage;

    public NavGraphNavigator(NavigatorProvider navigatorProvider) {
        Intrinsics.checkNotNullParameter(navigatorProvider, "");
        this.IsEnabledMessage = navigatorProvider;
    }

    @Override // androidx.view.Navigator
    public final void ColorUtils(List<NavBackStackEntry> p0, NavOptions p1, Navigator.Extras p2) {
        NavDestination navDestinationIsEnabledMessage;
        Intrinsics.checkNotNullParameter(p0, "");
        for (NavBackStackEntry navBackStackEntry : p0) {
            NavGraph navGraph = (NavGraph) navBackStackEntry.ColorUtilsCompanion;
            Bundle colorUtils = navBackStackEntry.getColorUtils();
            int i = navGraph.ColorUtils;
            String str = navGraph.ToggleMessage;
            if (i == 0 && str == null) {
                StringBuilder sb = new StringBuilder("no start destination defined via app:startDestination for ");
                sb.append(navGraph.ColorUtils());
                throw new IllegalStateException(sb.toString().toString());
            }
            if (str != null) {
                navDestinationIsEnabledMessage = navGraph.ColorUtils(str, false);
            } else {
                navDestinationIsEnabledMessage = navGraph.IsEnabledMessage(i, false);
            }
            if (navDestinationIsEnabledMessage == null) {
                if (navGraph.ColorUtilsCompanion == null) {
                    String strValueOf = navGraph.ToggleMessage;
                    if (strValueOf == null) {
                        strValueOf = String.valueOf(navGraph.ColorUtils);
                    }
                    navGraph.ColorUtilsCompanion = strValueOf;
                }
                String str2 = navGraph.ColorUtilsCompanion;
                Intrinsics.checkNotNull(str2);
                StringBuilder sb2 = new StringBuilder("navigation destination ");
                sb2.append(str2);
                sb2.append(" is not a direct child of this NavGraph");
                throw new IllegalArgumentException(sb2.toString());
            }
            Navigator navigatorIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage(navDestinationIsEnabledMessage.getWakelockPlusApiCompanionExternalSyntheticLambda0());
            NavigatorState navigatorState = this.ColorUtils;
            if (navigatorState != null) {
                navigatorIsEnabledMessage.ColorUtils(CollectionsKt.listOf(navigatorState.IsEnabledMessage(navDestinationIsEnabledMessage, navDestinationIsEnabledMessage.FlutterError(colorUtils))), p1, p2);
            } else {
                throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached".toString());
            }
        }
    }

    @Override // androidx.view.Navigator
    public final /* synthetic */ NavDestination FlutterError() {
        return new NavGraph(this);
    }
}
