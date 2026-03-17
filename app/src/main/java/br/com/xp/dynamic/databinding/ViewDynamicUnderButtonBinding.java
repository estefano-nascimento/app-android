package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.components.XPUnderButton;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewDynamicUnderButtonBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ConstraintLayout ColorUtilsCompanion;
    public final XPUnderButton IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        if (i3 == 0) {
            int i4 = 89 / 0;
        }
        return constraintLayoutColorUtils;
    }

    private ViewDynamicUnderButtonBinding(ConstraintLayout constraintLayout, XPUnderButton xPUnderButton) {
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessage = xPUnderButton;
    }

    public static ViewDynamicUnderButtonBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FlutterError(layoutInflater);
            obj.hashCode();
            throw null;
        }
        ViewDynamicUnderButtonBinding viewDynamicUnderButtonBindingFlutterError = FlutterError(layoutInflater);
        int i3 = FlutterError + 1;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return viewDynamicUnderButtonBindingFlutterError;
        }
        throw null;
    }

    private static ViewDynamicUnderButtonBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessageCompanion = i2 % 128;
        return ColorUtilsCompanion(layoutInflater.inflate(i2 % 2 == 0 ? R.layout.MediaBrowserCompatCallbackHandler : R.layout.MediaBrowserCompatCallbackHandler, (ViewGroup) null, false));
    }

    private static ViewDynamicUnderButtonBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.WakelockPlusApiCompanioncodec2;
        XPUnderButton xPUnderButton = (XPUnderButton) ViewBindings.findChildViewById(view, i4);
        if (xPUnderButton != null) {
            ViewDynamicUnderButtonBinding viewDynamicUnderButtonBinding = new ViewDynamicUnderButtonBinding((ConstraintLayout) view, xPUnderButton);
            int i5 = IsEnabledMessageCompanion + 39;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return viewDynamicUnderButtonBinding;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 61;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        int i4 = i2 + 107;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayout;
        }
        obj.hashCode();
        throw null;
    }
}
