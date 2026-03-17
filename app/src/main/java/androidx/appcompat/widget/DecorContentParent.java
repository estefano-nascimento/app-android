package androidx.appcompat.widget;

import android.view.Menu;
import android.view.Window;
import androidx.appcompat.view.menu.MenuPresenter;

/* JADX INFO: loaded from: classes2.dex */
public interface DecorContentParent {
    boolean ColorUtils();

    boolean ColorUtilsCompanion();

    void FlutterError(int i);

    boolean FlutterError();

    void IsEnabledMessage();

    boolean ToggleMessage();

    boolean WakelockPlusApiCompanion();

    void setMenu(Menu menu, MenuPresenter.Callback callback);

    void setMenuPrepared();

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);
}
