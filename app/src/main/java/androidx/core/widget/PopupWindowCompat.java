package androidx.core.widget;

import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes2.dex */
public final class PopupWindowCompat {
    private PopupWindowCompat() {
    }

    public static void IsEnabledMessage(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        popupWindow.showAsDropDown(view, i, i2, i3);
    }

    public static void IsEnabledMessage(PopupWindow popupWindow, boolean z) {
        Api23Impl.IsEnabledMessage(popupWindow, z);
    }

    public static void ColorUtilsCompanion(PopupWindow popupWindow, int i) {
        Api23Impl.FlutterError(popupWindow, i);
    }

    static class Api23Impl {
        private Api23Impl() {
        }

        static void IsEnabledMessage(PopupWindow popupWindow, boolean z) {
            popupWindow.setOverlapAnchor(z);
        }

        static void FlutterError(PopupWindow popupWindow, int i) {
            popupWindow.setWindowLayoutType(i);
        }
    }
}
