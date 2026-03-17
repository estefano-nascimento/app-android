package androidx.view.ui;

import androidx.view.NavController;
import com.google.android.material.navigation.NavigationBarView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/google/android/material/navigation/NavigationBarView;", "Landroidx/navigation/NavController;", "p0", "", "IsEnabledMessageCompanion", "(Lcom/google/android/material/navigation/NavigationBarView;Landroidx/navigation/NavController;)V"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class BottomNavigationViewKt {
    public static final void IsEnabledMessageCompanion(NavigationBarView navigationBarView, NavController navController) {
        Intrinsics.checkNotNullParameter(navigationBarView, "");
        Intrinsics.checkNotNullParameter(navController, "");
        NavigationUI.IsEnabledMessage(navigationBarView, navController);
    }
}
