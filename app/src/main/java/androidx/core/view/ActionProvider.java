package androidx.core.view;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ActionProvider {
    public VisibilityListener FlutterError;
    public SubUiVisibilityListener IsEnabledMessage;
    private final Context IsEnabledMessageCompanion;

    public interface SubUiVisibilityListener {
        void FlutterError(boolean z);
    }

    public interface VisibilityListener {
        void FlutterError();
    }

    public boolean ColorUtils() {
        return false;
    }

    public boolean ColorUtilsCompanion() {
        return false;
    }

    public boolean FlutterError() {
        return false;
    }

    public boolean IsEnabledMessage() {
        return true;
    }

    public abstract View IsEnabledMessageCompanion();

    public void IsEnabledMessageCompanion(SubMenu subMenu) {
    }

    public ActionProvider(Context context) {
        this.IsEnabledMessageCompanion = context;
    }

    public View FlutterError(MenuItem menuItem) {
        return IsEnabledMessageCompanion();
    }

    public void ColorUtilsCompanion(VisibilityListener visibilityListener) {
        this.FlutterError = visibilityListener;
    }
}
