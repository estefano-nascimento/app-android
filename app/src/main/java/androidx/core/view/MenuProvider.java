package androidx.core.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;

/* JADX INFO: loaded from: classes.dex */
public interface MenuProvider {
    void ColorUtilsCompanion(Menu menu, MenuInflater menuInflater);

    void IsEnabledMessage(Menu menu);

    void IsEnabledMessageCompanion(Menu menu);

    boolean IsEnabledMessageCompanion(MenuItem menuItem);
}
