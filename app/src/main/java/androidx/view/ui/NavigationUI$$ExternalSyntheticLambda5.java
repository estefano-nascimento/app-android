package androidx.view.ui;

import android.view.MenuItem;
import androidx.view.NavController;
import com.google.android.material.navigation.NavigationBarView;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class NavigationUI$$ExternalSyntheticLambda5 implements NavigationBarView.OnItemSelectedListener {
    public final /* synthetic */ boolean ColorUtilsCompanion;
    public final /* synthetic */ NavController FlutterError;

    @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
    public final boolean onNavigationItemSelected(MenuItem menuItem) {
        return NavigationUI.ColorUtilsCompanion(this.FlutterError, this.ColorUtilsCompanion, menuItem);
    }
}
