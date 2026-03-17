package androidx.view.ui;

import android.view.MenuItem;
import androidx.view.NavController;
import com.google.android.material.navigation.NavigationView;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class NavigationUI$$ExternalSyntheticLambda0 implements NavigationView.OnNavigationItemSelectedListener {
    public final /* synthetic */ NavigationView ColorUtils;
    public final /* synthetic */ NavController ColorUtilsCompanion;
    public final /* synthetic */ boolean IsEnabledMessage;

    @Override // com.google.android.material.navigation.NavigationView.OnNavigationItemSelectedListener
    public final boolean onNavigationItemSelected(MenuItem menuItem) {
        return NavigationUI.IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils, menuItem);
    }
}
