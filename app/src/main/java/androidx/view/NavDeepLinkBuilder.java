package androidx.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.app.TaskStackBuilder;
import androidx.view.NavDestination;
import androidx.view.Navigator;
import androidx.view.NavigatorProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB\u0011\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0003\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R\u0018\u0010\f\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u0014\u0010\u0016\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001d"}, d2 = {"Landroidx/navigation/NavDeepLinkBuilder;", "", "Landroidx/navigation/NavController;", "p0", "<init>", "(Landroidx/navigation/NavController;)V", "Landroid/content/Context;", "(Landroid/content/Context;)V", "Landroidx/core/app/TaskStackBuilder;", "ColorUtilsCompanion", "()Landroidx/core/app/TaskStackBuilder;", "", "IsEnabledMessage", "()V", "", "Landroidx/navigation/NavDestination;", "ColorUtils", "(I)Landroidx/navigation/NavDestination;", "IsEnabledMessageCompanion", "Landroid/content/Context;", "", "Landroidx/navigation/NavDeepLinkBuilder$DeepLinkDestination;", "FlutterError", "Ljava/util/List;", "Landroid/os/Bundle;", "Landroid/os/Bundle;", "Landroidx/navigation/NavGraph;", "Landroidx/navigation/NavGraph;", "Landroid/content/Intent;", "Landroid/content/Intent;", "DeepLinkDestination", "PermissiveNavigatorProvider"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NavDeepLinkBuilder {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final Intent FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    NavGraph IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final List<DeepLinkDestination> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Context ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    Bundle ColorUtilsCompanion;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000e"}, d2 = {"Landroidx/navigation/NavDeepLinkBuilder$DeepLinkDestination;", "", "", "p0", "Landroid/os/Bundle;", "p1", "<init>", "(ILandroid/os/Bundle;)V", "ColorUtilsCompanion", "Landroid/os/Bundle;", "IsEnabledMessage", "()Landroid/os/Bundle;", "FlutterError", "I", "()I", "ColorUtils"}, k = 1, mv = {1, 6, 0}, xi = 48)
    static final class DeepLinkDestination {
        private final Bundle ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final int ColorUtils;

        public DeepLinkDestination(int i, Bundle bundle) {
            this.ColorUtils = i;
            this.ColorUtilsCompanion = bundle;
        }

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final int getColorUtils() {
            return this.ColorUtils;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final Bundle getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }
    }

    private NavDeepLinkBuilder(Context context) {
        Intent launchIntentForPackage;
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = context;
        if (context instanceof Activity) {
            launchIntentForPackage = new Intent(context, context.getClass());
        } else {
            launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage == null) {
                launchIntentForPackage = new Intent();
            }
        }
        launchIntentForPackage.addFlags(268468224);
        this.FlutterError = launchIntentForPackage;
        this.IsEnabledMessageCompanion = new ArrayList();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavDeepLinkBuilder(NavController navController) {
        this(navController.getWakelockPlusApiCompanion());
        Intrinsics.checkNotNullParameter(navController, "");
        this.IsEnabledMessage = navController.ToggleMessage();
    }

    public static /* synthetic */ NavDeepLinkBuilder FlutterError(NavDeepLinkBuilder navDeepLinkBuilder, int i) {
        navDeepLinkBuilder.IsEnabledMessageCompanion.clear();
        navDeepLinkBuilder.IsEnabledMessageCompanion.add(new DeepLinkDestination(i, null));
        if (navDeepLinkBuilder.IsEnabledMessage != null) {
            navDeepLinkBuilder.IsEnabledMessageCompanion();
        }
        return navDeepLinkBuilder;
    }

    private final NavDestination ColorUtils(int p0) {
        ArrayDeque arrayDeque = new ArrayDeque();
        NavGraph navGraph = this.IsEnabledMessage;
        Intrinsics.checkNotNull(navGraph);
        arrayDeque.add(navGraph);
        while (!arrayDeque.isEmpty()) {
            NavDestination navDestination = (NavDestination) arrayDeque.removeFirst();
            if (navDestination.Messages_gKt == p0) {
                return navDestination;
            }
            if (navDestination instanceof NavGraph) {
                Iterator<NavDestination> it = ((NavGraph) navDestination).iterator();
                while (it.hasNext()) {
                    arrayDeque.add(it.next());
                }
            }
        }
        return null;
    }

    final void IsEnabledMessageCompanion() {
        Iterator<DeepLinkDestination> it = this.IsEnabledMessageCompanion.iterator();
        while (it.hasNext()) {
            int colorUtils = it.next().getColorUtils();
            if (ColorUtils(colorUtils) == null) {
                NavDestination.Companion companion = NavDestination.IsEnabledMessageCompanion;
                String strIsEnabledMessageCompanion = NavDestination.Companion.IsEnabledMessageCompanion(this.ColorUtils, colorUtils);
                StringBuilder sb = new StringBuilder("Navigation destination ");
                sb.append(strIsEnabledMessageCompanion);
                sb.append(" cannot be found in the navigation graph ");
                sb.append(this.IsEnabledMessage);
                throw new IllegalArgumentException(sb.toString());
            }
        }
    }

    private final void IsEnabledMessage() {
        ArrayList arrayList = new ArrayList();
        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
        NavDestination navDestination = null;
        for (DeepLinkDestination deepLinkDestination : this.IsEnabledMessageCompanion) {
            int colorUtils = deepLinkDestination.getColorUtils();
            Bundle colorUtilsCompanion = deepLinkDestination.getColorUtilsCompanion();
            NavDestination navDestinationColorUtils = ColorUtils(colorUtils);
            if (navDestinationColorUtils == null) {
                NavDestination.Companion companion = NavDestination.IsEnabledMessageCompanion;
                String strIsEnabledMessageCompanion = NavDestination.Companion.IsEnabledMessageCompanion(this.ColorUtils, colorUtils);
                StringBuilder sb = new StringBuilder("Navigation destination ");
                sb.append(strIsEnabledMessageCompanion);
                sb.append(" cannot be found in the navigation graph ");
                sb.append(this.IsEnabledMessage);
                throw new IllegalArgumentException(sb.toString());
            }
            for (int i : navDestinationColorUtils.ColorUtils(navDestination)) {
                arrayList.add(Integer.valueOf(i));
                arrayList2.add(colorUtilsCompanion);
            }
            navDestination = navDestinationColorUtils;
        }
        this.FlutterError.putExtra("android-support-nav:controller:deepLinkIds", CollectionsKt.toIntArray(arrayList));
        this.FlutterError.putParcelableArrayListExtra("android-support-nav:controller:deepLinkArgs", arrayList2);
    }

    public final TaskStackBuilder ColorUtilsCompanion() {
        if (this.IsEnabledMessage == null) {
            throw new IllegalStateException("You must call setGraph() before constructing the deep link".toString());
        }
        if (!(!this.IsEnabledMessageCompanion.isEmpty())) {
            throw new IllegalStateException("You must call setDestination() or addDestination() before constructing the deep link".toString());
        }
        IsEnabledMessage();
        TaskStackBuilder taskStackBuilderColorUtils = TaskStackBuilder.ColorUtilsCompanion(this.ColorUtils).ColorUtils(new Intent(this.FlutterError));
        Intrinsics.checkNotNullExpressionValue(taskStackBuilderColorUtils, "");
        int size = taskStackBuilderColorUtils.FlutterError.size();
        for (int i = 0; i < size; i++) {
            Intent intent = taskStackBuilderColorUtils.FlutterError.get(i);
            if (intent != null) {
                intent.putExtra("android-support-nav:controller:deepLinkIntent", this.FlutterError);
            }
        }
        return taskStackBuilderColorUtils;
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\u00028\u0000\"\u0010\b\u0000\u0010\u0006*\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/navigation/NavDeepLinkBuilder$PermissiveNavigatorProvider;", "Landroidx/navigation/NavigatorProvider;", "<init>", "()V", "Landroidx/navigation/Navigator;", "Landroidx/navigation/NavDestination;", "T", "", "p0", "IsEnabledMessage", "(Ljava/lang/String;)Landroidx/navigation/Navigator;", "ColorUtils", "Landroidx/navigation/Navigator;"}, k = 1, mv = {1, 6, 0}, xi = 48)
    static final class PermissiveNavigatorProvider extends NavigatorProvider {
        private final Navigator<NavDestination> ColorUtils = new Navigator<NavDestination>() { // from class: androidx.navigation.NavDeepLinkBuilder$PermissiveNavigatorProvider$mDestNavigator$1
            @Override // androidx.view.Navigator
            public final NavDestination FlutterError() {
                return new NavDestination("permissive");
            }

            @Override // androidx.view.Navigator
            public final NavDestination ColorUtilsCompanion(NavDestination p0, Bundle p1, NavOptions p2, Navigator.Extras p3) {
                Intrinsics.checkNotNullParameter(p0, "");
                throw new IllegalStateException("navigate is not supported");
            }

            @Override // androidx.view.Navigator
            public final boolean IsEnabledMessage() {
                throw new IllegalStateException("popBackStack is not supported");
            }
        };

        public PermissiveNavigatorProvider() {
            NavGraphNavigator navGraphNavigator = new NavGraphNavigator(this);
            Intrinsics.checkNotNullParameter(navGraphNavigator, "");
            ColorUtilsCompanion(NavigatorProvider.Companion.IsEnabledMessageCompanion(navGraphNavigator.getClass()), navGraphNavigator);
        }

        @Override // androidx.view.NavigatorProvider
        public final <T extends Navigator<? extends NavDestination>> T IsEnabledMessage(String p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            try {
                return (T) super.IsEnabledMessage(p0);
            } catch (IllegalStateException unused) {
                return this.ColorUtils;
            }
        }
    }
}
