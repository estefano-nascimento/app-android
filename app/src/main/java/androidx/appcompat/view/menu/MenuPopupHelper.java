package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.core.view.GravityCompat;

/* JADX INFO: loaded from: classes2.dex */
public class MenuPopupHelper implements MenuHelper {
    public View ColorUtils;
    public MenuPopup ColorUtilsCompanion;
    public MenuPresenter.Callback FlutterError;
    PopupWindow.OnDismissListener IsEnabledMessage;
    public boolean IsEnabledMessageCompanion;
    private final PopupWindow.OnDismissListener Messages_gKt;
    private int ToggleMessage;
    private final Context ToggleMessageCompanion;
    private final boolean WakelockPlusApi;
    private final int WakelockPlusApiCodec;
    private final MenuBuilder WakelockPlusApiCompanion;
    private final int WakelockPlusApiCompanionExternalSyntheticLambda0;

    public MenuPopupHelper(Context context, MenuBuilder menuBuilder, View view, boolean z, int i) {
        this(context, menuBuilder, view, z, i, 0);
    }

    public MenuPopupHelper(Context context, MenuBuilder menuBuilder, View view, boolean z, int i, int i2) {
        this.ToggleMessage = 8388611;
        this.Messages_gKt = new PopupWindow.OnDismissListener() { // from class: androidx.appcompat.view.menu.MenuPopupHelper.1
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                MenuPopupHelper.this.IsEnabledMessage();
            }
        };
        this.ToggleMessageCompanion = context;
        this.WakelockPlusApiCompanion = menuBuilder;
        this.ColorUtils = view;
        this.WakelockPlusApi = z;
        this.WakelockPlusApiCodec = i;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i2;
    }

    public final MenuPopup ColorUtils() {
        MenuPopup standardMenuPopup;
        Display defaultDisplay = ((WindowManager) this.ToggleMessageCompanion.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        if (Math.min(point.x, point.y) >= this.ToggleMessageCompanion.getResources().getDimensionPixelSize(R.dimen.IsEnabledMessage)) {
            standardMenuPopup = new CascadingMenuPopup(this.ToggleMessageCompanion, this.ColorUtils, this.WakelockPlusApiCodec, this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.WakelockPlusApi);
        } else {
            standardMenuPopup = new StandardMenuPopup(this.ToggleMessageCompanion, this.WakelockPlusApiCompanion, this.ColorUtils, this.WakelockPlusApiCodec, this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.WakelockPlusApi);
        }
        standardMenuPopup.ColorUtilsCompanion(this.WakelockPlusApiCompanion);
        standardMenuPopup.ColorUtilsCompanion(this.Messages_gKt);
        standardMenuPopup.ColorUtils(this.ColorUtils);
        standardMenuPopup.setCallback(this.FlutterError);
        standardMenuPopup.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
        standardMenuPopup.IsEnabledMessage(this.ToggleMessage);
        return standardMenuPopup;
    }

    public final void ColorUtils(int i, int i2, boolean z, boolean z2) {
        if (this.ColorUtilsCompanion == null) {
            this.ColorUtilsCompanion = ColorUtils();
        }
        MenuPopup menuPopup = this.ColorUtilsCompanion;
        menuPopup.ColorUtils(z2);
        if (z) {
            if ((GravityCompat.ColorUtils(this.ToggleMessage, this.ColorUtils.getLayoutDirection()) & 7) == 5) {
                i -= this.ColorUtils.getWidth();
            }
            menuPopup.ColorUtilsCompanion(i);
            menuPopup.FlutterError(i2);
            int i3 = (int) ((this.ToggleMessageCompanion.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            menuPopup.WakelockPlusApi = new Rect(i - i3, i2 - i3, i + i3, i2 + i3);
        }
        menuPopup.g_();
    }

    public final void IsEnabledMessageCompanion() {
        MenuPopup menuPopup = this.ColorUtilsCompanion;
        if (menuPopup == null || !menuPopup.FlutterError()) {
            return;
        }
        this.ColorUtilsCompanion.ColorUtils();
    }

    public void IsEnabledMessage() {
        this.ColorUtilsCompanion = null;
        PopupWindow.OnDismissListener onDismissListener = this.IsEnabledMessage;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void ColorUtilsCompanion() {
        MenuPopup menuPopup = this.ColorUtilsCompanion;
        if (menuPopup == null || !menuPopup.FlutterError()) {
            if (this.ColorUtils == null) {
                throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
            }
            ColorUtils(0, 0, false, false);
        }
    }

    public final void FlutterError() {
        this.ToggleMessage = 8388613;
    }
}
