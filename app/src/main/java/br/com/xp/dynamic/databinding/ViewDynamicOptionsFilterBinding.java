package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.components.XPCheckboxButton;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewDynamicOptionsFilterBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    public final XPCheckboxButton ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final TextView FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final TextView IsEnabledMessageCompanion;
    private final ConstraintLayout ToggleMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            throw null;
        }
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = Messages_gKt + 39;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return constraintLayoutColorUtilsCompanion;
        }
        throw null;
    }

    private ViewDynamicOptionsFilterBinding(ConstraintLayout constraintLayout, XPCheckboxButton xPCheckboxButton, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView, TextView textView2) {
        this.ToggleMessageCompanion = constraintLayout;
        this.ColorUtils = xPCheckboxButton;
        this.ColorUtilsCompanion = constraintLayout2;
        this.IsEnabledMessage = constraintLayout3;
        this.IsEnabledMessageCompanion = textView;
        this.FlutterError = textView2;
    }

    public static ViewDynamicOptionsFilterBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 105;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(layoutInflater);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ViewDynamicOptionsFilterBinding viewDynamicOptionsFilterBindingFlutterError = FlutterError(layoutInflater);
        int i3 = ToggleMessage + 85;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return viewDynamicOptionsFilterBindingFlutterError;
    }

    private static ViewDynamicOptionsFilterBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicOptionsFilterBinding viewDynamicOptionsFilterBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(R.layout.IPostMessageServiceStubProxy, (ViewGroup) null, false));
        int i4 = ToggleMessage + 53;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 15 / 0;
        }
        return viewDynamicOptionsFilterBindingIsEnabledMessageCompanion;
    }

    private static ViewDynamicOptionsFilterBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.CoroutineDebuggingKt;
        XPCheckboxButton xPCheckboxButton = (XPCheckboxButton) ViewBindings.findChildViewById(view, i2);
        if (xPCheckboxButton != null) {
            int i3 = ToggleMessage + 25;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.ICustomTabsCallback;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
            if (constraintLayout != null) {
                ConstraintLayout constraintLayout2 = (ConstraintLayout) view;
                i2 = R.id.MediaBrowserCompatMediaBrowserImplApi211;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView != null) {
                    int i5 = ToggleMessage + 21;
                    Messages_gKt = i5 % 128;
                    if (i5 % 2 == 0) {
                        i2 = R.id.MediaBrowserCompatItemReceiver;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                        if (textView2 != null) {
                            return new ViewDynamicOptionsFilterBinding(constraintLayout2, xPCheckboxButton, constraintLayout, constraintLayout2, textView, textView2);
                        }
                    } else {
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.ToggleMessageCompanion;
        int i5 = i3 + 73;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 54 / 0;
        }
        return constraintLayout;
    }
}
