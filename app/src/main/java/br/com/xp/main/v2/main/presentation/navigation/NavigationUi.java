package br.com.xp.main.v2.main.presentation.navigation;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.view.NavController;
import androidx.view.NavDestination;
import androidx.view.NavGraph;
import br.com.xp.main.v2.main.presentation.navigation.NavigationUi;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/main/v2/main/presentation/navigation/NavigationUi;", "", "<init>", "()V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NavigationUi {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError;

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000bJ\u001a\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\tH\u0002J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0016\u001a\u00020\u0017H\u0002¨\u0006\u0018"}, d2 = {"Lbr/com/xp/main/v2/main/presentation/navigation/NavigationUi$Companion;", "", "<init>", "()V", "setupWithNavController", "", "bottomNavigationView", "Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "navController", "Landroidx/navigation/NavController;", "navigationItemSelected", "Lkotlin/Function1;", "Landroid/view/MenuItem;", "matchDestination", "", FirebaseAnalytics.Param.DESTINATION, "Landroidx/navigation/NavDestination;", "destId", "", "onNavDestinationSelected", "item", "findStartDestination", "graph", "Landroidx/navigation/NavGraph;", "main_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static final /* synthetic */ boolean access$matchDestination(Companion companion, NavDestination navDestination, int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 27;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            boolean zColorUtilsCompanion = ColorUtilsCompanion(navDestination, i);
            int i5 = IsEnabledMessageCompanion + 65;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return zColorUtilsCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ void setupWithNavController$default(Companion companion, BottomNavigationView bottomNavigationView, NavController navController, Function1 function1, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 125;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            Object obj2 = null;
            if (i3 % 2 == 0 ? (i & 4) != 0 : (i & 2) != 0) {
                int i5 = i4 + 105;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                function1 = null;
            }
            ColorUtils(bottomNavigationView, navController, function1);
            int i7 = IsEnabledMessageCompanion + 121;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                return;
            }
            obj2.hashCode();
            throw null;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static final boolean ColorUtilsCompanion(kotlin.jvm.functions.Function1 r3, androidx.view.NavController r4, android.view.MenuItem r5) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xp.main.v2.main.presentation.navigation.NavigationUi.Companion.ColorUtilsCompanion
                int r1 = r1 + 1
                int r2 = r1 % 128
                br.com.xp.main.v2.main.presentation.navigation.NavigationUi.Companion.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                java.lang.String r2 = ""
                if (r1 != 0) goto L1d
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
                r1 = 15
                int r1 = r1 / 0
                if (r3 == 0) goto L28
                goto L25
            L1d:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
                if (r3 == 0) goto L28
            L25:
                r3.invoke(r5)
            L28:
                br.com.xp.main.v2.main.presentation.navigation.NavigationUi$Companion r3 = br.com.xp.main.v2.main.presentation.navigation.NavigationUi.INSTANCE
                boolean r3 = IsEnabledMessageCompanion(r5, r4)
                int r4 = br.com.xp.main.v2.main.presentation.navigation.NavigationUi.Companion.ColorUtilsCompanion
                int r4 = r4 + 119
                int r5 = r4 % 128
                br.com.xp.main.v2.main.presentation.navigation.NavigationUi.Companion.IsEnabledMessageCompanion = r5
                int r4 = r4 % r0
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xp.main.v2.main.presentation.navigation.NavigationUi.Companion.ColorUtilsCompanion(kotlin.jvm.functions.Function1, androidx.navigation.NavController, android.view.MenuItem):boolean");
        }

        public static void ColorUtils(BottomNavigationView bottomNavigationView, final NavController navController, final Function1<? super MenuItem, Unit> function1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(bottomNavigationView, "");
            Intrinsics.checkNotNullParameter(navController, "");
            bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() { // from class: br.com.xp.main.v2.main.presentation.navigation.NavigationUi$Companion$$ExternalSyntheticLambda0
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
                public final boolean onNavigationItemSelected(MenuItem menuItem) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 39;
                    IsEnabledMessage = i3 % 128;
                    if (i3 % 2 == 0) {
                        NavigationUi.Companion.$r8$lambda$mCboR7KSAQdq5LeWCYiZSByH4UQ(function1, navController, menuItem);
                        throw null;
                    }
                    boolean z$r8$lambda$mCboR7KSAQdq5LeWCYiZSByH4UQ = NavigationUi.Companion.$r8$lambda$mCboR7KSAQdq5LeWCYiZSByH4UQ(function1, navController, menuItem);
                    int i4 = FlutterError + 7;
                    IsEnabledMessage = i4 % 128;
                    if (i4 % 2 == 0) {
                        int i5 = 75 / 0;
                    }
                    return z$r8$lambda$mCboR7KSAQdq5LeWCYiZSByH4UQ;
                }
            });
            final WeakReference weakReference = new WeakReference(bottomNavigationView);
            navController.ColorUtilsCompanion(new NavController.OnDestinationChangedListener() { // from class: br.com.xp.main.v2.main.presentation.navigation.NavigationUi$Companion$setupWithNavController$2
                private static int ColorUtils = 0;
                private static int ColorUtilsCompanion = 1;

                @Override // androidx.navigation.NavController.OnDestinationChangedListener
                public final void IsEnabledMessage(NavController p0, NavDestination p1, Bundle p2) {
                    int i2 = 2 % 2;
                    Intrinsics.checkNotNullParameter(p0, "");
                    Intrinsics.checkNotNullParameter(p1, "");
                    BottomNavigationView bottomNavigationView2 = weakReference.get();
                    if (bottomNavigationView2 == null) {
                        NavController navController2 = navController;
                        NavigationUi$Companion$setupWithNavController$2 navigationUi$Companion$setupWithNavController$2 = this;
                        Intrinsics.checkNotNullParameter(navigationUi$Companion$setupWithNavController$2, "");
                        navController2.ArtificialStackFrames.remove(navigationUi$Companion$setupWithNavController$2);
                        return;
                    }
                    Menu menu = bottomNavigationView2.getMenu();
                    Intrinsics.checkNotNullExpressionValue(menu, "");
                    int size = menu.size();
                    boolean z = false;
                    for (int i3 = 0; i3 < size; i3++) {
                        MenuItem item = menu.getItem(i3);
                        if (NavigationUi.Companion.access$matchDestination(NavigationUi.INSTANCE, p1, item.getItemId())) {
                            item.setChecked(true);
                            z = true;
                        }
                    }
                    if (!z) {
                        int i4 = ColorUtilsCompanion + 109;
                        ColorUtils = i4 % 128;
                        if (i4 % 2 != 0) {
                            menu.setGroupCheckable(1, true, false);
                        } else {
                            menu.setGroupCheckable(0, true, false);
                        }
                        int size2 = menu.size();
                        for (int i5 = 0; i5 < size2; i5++) {
                            menu.getItem(i5).setChecked(false);
                        }
                        menu.setGroupCheckable(0, true, true);
                        int i6 = ColorUtilsCompanion + 113;
                        ColorUtils = i6 % 128;
                        if (i6 % 2 != 0) {
                            int i7 = 2 / 4;
                        }
                    }
                    int i8 = ColorUtilsCompanion + 113;
                    ColorUtils = i8 % 128;
                    int i9 = i8 % 2;
                }
            });
            int i2 = IsEnabledMessageCompanion + 47;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
        
            if (r3.Messages_gKt != r4) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
        
            r3 = br.com.xp.main.v2.main.presentation.navigation.NavigationUi.Companion.IsEnabledMessageCompanion + 7;
            br.com.xp.main.v2.main.presentation.navigation.NavigationUi.Companion.ColorUtilsCompanion = r3 % 128;
            r3 = r3 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
        
            r3 = br.com.xp.main.v2.main.presentation.navigation.NavigationUi.Companion.IsEnabledMessageCompanion + 117;
            br.com.xp.main.v2.main.presentation.navigation.NavigationUi.Companion.ColorUtilsCompanion = r3 % 128;
            r3 = r3 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0040, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:?, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static boolean ColorUtilsCompanion(androidx.view.NavDestination r3, int r4) {
            /*
                r0 = 2
                int r1 = r0 % r0
            L3:
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                int r1 = r3.Messages_gKt
                if (r1 == r4) goto L27
                androidx.navigation.NavGraph r1 = r3.WakelockPlusApi
                if (r1 == 0) goto L27
                int r1 = br.com.xp.main.v2.main.presentation.navigation.NavigationUi.Companion.IsEnabledMessageCompanion
                int r1 = r1 + 37
                int r2 = r1 % 128
                br.com.xp.main.v2.main.presentation.navigation.NavigationUi.Companion.ColorUtilsCompanion = r2
                int r1 = r1 % r0
                if (r1 != 0) goto L1e
                androidx.navigation.NavGraph r3 = r3.WakelockPlusApi
                androidx.navigation.NavDestination r3 = (androidx.view.NavDestination) r3
                goto L3
            L1e:
                androidx.navigation.NavGraph r3 = r3.WakelockPlusApi
                androidx.navigation.NavDestination r3 = (androidx.view.NavDestination) r3
                r3 = 0
                r3.hashCode()
                throw r3
            L27:
                int r3 = r3.Messages_gKt
                if (r3 != r4) goto L36
                int r3 = br.com.xp.main.v2.main.presentation.navigation.NavigationUi.Companion.IsEnabledMessageCompanion
                int r3 = r3 + 7
                int r4 = r3 % 128
                br.com.xp.main.v2.main.presentation.navigation.NavigationUi.Companion.ColorUtilsCompanion = r4
                int r3 = r3 % r0
                r3 = 1
                goto L40
            L36:
                int r3 = br.com.xp.main.v2.main.presentation.navigation.NavigationUi.Companion.IsEnabledMessageCompanion
                int r3 = r3 + 117
                int r4 = r3 % 128
                br.com.xp.main.v2.main.presentation.navigation.NavigationUi.Companion.ColorUtilsCompanion = r4
                int r3 = r3 % r0
                r3 = 0
            L40:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xp.main.v2.main.presentation.navigation.NavigationUi.Companion.ColorUtilsCompanion(androidx.navigation.NavDestination, int):boolean");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0048 A[PHI: r3
          0x0048: PHI (r3v11 androidx.navigation.NavDestination) = (r3v10 androidx.navigation.NavDestination), (r3v13 androidx.navigation.NavDestination) binds: [B:10:0x0046, B:7:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static boolean IsEnabledMessageCompanion(android.view.MenuItem r7, androidx.view.NavController r8) {
            /*
                r0 = 2
                int r1 = r0 % r0
                androidx.navigation.NavOptions$Builder r1 = new androidx.navigation.NavOptions$Builder
                r1.<init>()
                r2 = 1
                r1.WakelockPlusApiCompanion = r2
                int r3 = br.com.xp.main.R.anim.FlutterError
                r1.ColorUtils = r3
                int r3 = br.com.xp.main.R.anim.ColorUtilsCompanion
                r1.IsEnabledMessage = r3
                int r3 = br.com.xp.main.R.anim.IsEnabledMessageCompanion
                r1.FlutterError = r3
                int r3 = br.com.xp.main.R.anim.IsEnabledMessage
                r1.IsEnabledMessageCompanion = r3
                int r3 = r7.getOrder()
                r4 = 196608(0x30000, float:2.75506E-40)
                r3 = r3 & r4
                r4 = 0
                if (r3 != 0) goto L5e
                int r3 = br.com.xp.main.v2.main.presentation.navigation.NavigationUi.Companion.ColorUtilsCompanion
                int r3 = r3 + 39
                int r5 = r3 % 128
                br.com.xp.main.v2.main.presentation.navigation.NavigationUi.Companion.IsEnabledMessageCompanion = r5
                int r3 = r3 % r0
                if (r3 != 0) goto L3e
                androidx.navigation.NavGraph r3 = r8.ToggleMessage()
                androidx.navigation.NavDestination r3 = IsEnabledMessageCompanion(r3)
                r5 = 25
                int r5 = r5 / r4
                if (r3 == 0) goto L5e
                goto L48
            L3e:
                androidx.navigation.NavGraph r3 = r8.ToggleMessage()
                androidx.navigation.NavDestination r3 = IsEnabledMessageCompanion(r3)
                if (r3 == 0) goto L5e
            L48:
                int r5 = br.com.xp.main.v2.main.presentation.navigation.NavigationUi.Companion.IsEnabledMessageCompanion
                int r5 = r5 + 77
                int r6 = r5 % 128
                br.com.xp.main.v2.main.presentation.navigation.NavigationUi.Companion.ColorUtilsCompanion = r6
                int r5 = r5 % r0
                if (r5 == 0) goto L59
                int r0 = r3.Messages_gKt
                androidx.navigation.NavOptions.Builder.ColorUtils(r1, r0, r2)
                goto L5e
            L59:
                int r0 = r3.Messages_gKt
                androidx.navigation.NavOptions.Builder.ColorUtils(r1, r0, r4)
            L5e:
                androidx.navigation.NavOptions r0 = r1.FlutterError()
                int r7 = r7.getItemId()     // Catch: java.lang.IllegalArgumentException -> L6b
                r1 = 0
                r8.IsEnabledMessageCompanion(r7, r1, r0)     // Catch: java.lang.IllegalArgumentException -> L6b
                goto L6c
            L6b:
                r2 = r4
            L6c:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xp.main.v2.main.presentation.navigation.NavigationUi.Companion.IsEnabledMessageCompanion(android.view.MenuItem, androidx.navigation.NavController):boolean");
        }

        private static NavDestination IsEnabledMessageCompanion(NavGraph navGraph) {
            NavGraph navGraphIsEnabledMessage;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 27;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                navGraphIsEnabledMessage = navGraph;
                int i3 = 23 / 0;
            } else {
                navGraphIsEnabledMessage = navGraph;
            }
            while (!(!(navGraphIsEnabledMessage instanceof NavGraph))) {
                int i4 = IsEnabledMessageCompanion + 73;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                NavGraph navGraph2 = (NavGraph) navGraphIsEnabledMessage;
                navGraphIsEnabledMessage = navGraph2.IsEnabledMessage(navGraph2.ColorUtils, true);
            }
            int i6 = IsEnabledMessageCompanion + 35;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return navGraphIsEnabledMessage;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ boolean $r8$lambda$mCboR7KSAQdq5LeWCYiZSByH4UQ(Function1 function1, NavController navController, MenuItem menuItem) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 115;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                ColorUtilsCompanion(function1, navController, menuItem);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            boolean zColorUtilsCompanion = ColorUtilsCompanion(function1, navController, menuItem);
            int i3 = IsEnabledMessageCompanion + 85;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return zColorUtilsCompanion;
        }
    }

    static {
        int i = ColorUtilsCompanion + 57;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 37 / 0;
        }
    }
}
