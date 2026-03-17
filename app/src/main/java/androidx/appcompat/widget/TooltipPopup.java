package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes2.dex */
class TooltipPopup {
    final int[] ColorUtils;
    final WindowManager.LayoutParams ColorUtilsCompanion;
    final View FlutterError;
    final Context IsEnabledMessage;
    final TextView IsEnabledMessageCompanion;
    final int[] ToggleMessage;
    final Rect WakelockPlusApiCompanion;

    TooltipPopup(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.ColorUtilsCompanion = layoutParams;
        this.WakelockPlusApiCompanion = new Rect();
        this.ColorUtils = new int[2];
        this.ToggleMessage = new int[2];
        this.IsEnabledMessage = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ICustomTabsCallbackStubProxy, (ViewGroup) null);
        this.FlutterError = viewInflate;
        this.IsEnabledMessageCompanion = (TextView) viewInflate.findViewById(R.id.ICustomTabsServiceDefault);
        layoutParams.setTitle(getClass().getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = R.style.ColorUtils;
        layoutParams.flags = 24;
    }

    final void ColorUtilsCompanion() {
        if (this.FlutterError.getParent() != null) {
            ((WindowManager) this.IsEnabledMessage.getSystemService("window")).removeView(this.FlutterError);
        }
    }

    static View ColorUtils(View view) {
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if ((layoutParams instanceof WindowManager.LayoutParams) && ((WindowManager.LayoutParams) layoutParams).type == 2) {
            return rootView;
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return ((Activity) context).getWindow().getDecorView();
            }
        }
        return rootView;
    }
}
