package androidx.view.ui;

import android.view.MenuItem;
import androidx.view.NavController;
import com.google.android.material.navigation.NavigationView;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class NavigationUI$$ExternalSyntheticLambda3 implements NavigationView.OnNavigationItemSelectedListener {
    public final /* synthetic */ NavigationView IsEnabledMessage;
    public final /* synthetic */ NavController IsEnabledMessageCompanion;

    @Override // com.google.android.material.navigation.NavigationView.OnNavigationItemSelectedListener
    public final boolean onNavigationItemSelected(MenuItem menuItem) {
        return NavigationUI.IsEnabledMessage(this.IsEnabledMessageCompanion, this.IsEnabledMessage, menuItem);
    }
}
