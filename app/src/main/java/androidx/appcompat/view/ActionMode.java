package androidx.appcompat.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ActionMode {
    boolean ColorUtils;
    Object FlutterError;

    public interface Callback {
        void ColorUtilsCompanion(ActionMode actionMode);

        boolean ColorUtilsCompanion(ActionMode actionMode, Menu menu);

        boolean FlutterError(ActionMode actionMode, Menu menu);

        boolean IsEnabledMessageCompanion(ActionMode actionMode, MenuItem menuItem);
    }

    public abstract void ColorUtils(CharSequence charSequence);

    public abstract Menu ColorUtilsCompanion();

    public abstract MenuInflater FlutterError();

    public abstract View IsEnabledMessage();

    public abstract void IsEnabledMessage(int i);

    public abstract void IsEnabledMessage(View view);

    public abstract void IsEnabledMessageCompanion();

    public abstract void IsEnabledMessageCompanion(int i);

    public abstract void IsEnabledMessageCompanion(CharSequence charSequence);

    public boolean Messages_gKt() {
        return false;
    }

    public abstract void ToggleMessageCompanion();

    public abstract CharSequence WakelockPlusApi();

    public abstract CharSequence WakelockPlusApiCompanion();

    public void IsEnabledMessageCompanion(boolean z) {
        this.ColorUtils = z;
    }
}
