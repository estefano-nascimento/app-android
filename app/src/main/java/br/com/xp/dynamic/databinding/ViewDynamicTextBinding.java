package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.component.XPDynamicTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewDynamicTextBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final LinearLayout FlutterError;
    public final XPDynamicTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ViewDynamicTextBinding(LinearLayout linearLayout, XPDynamicTextView xPDynamicTextView) {
        this.FlutterError = linearLayout;
        this.IsEnabledMessageCompanion = xPDynamicTextView;
    }

    public static ViewDynamicTextBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicTextBinding viewDynamicTextBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater);
        int i4 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 65 / 0;
        }
        return viewDynamicTextBindingIsEnabledMessageCompanion;
    }

    private static ViewDynamicTextBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicTextBinding viewDynamicTextBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.AudioAttributesImplBaseParcelizer, (ViewGroup) null, false));
        int i4 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewDynamicTextBindingColorUtilsCompanion;
    }

    private static ViewDynamicTextBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IMediaControllerCallbackStubProxy;
        XPDynamicTextView xPDynamicTextView = (XPDynamicTextView) ViewBindings.findChildViewById(view, i4);
        if (xPDynamicTextView != null) {
            ViewDynamicTextBinding viewDynamicTextBinding = new ViewDynamicTextBinding((LinearLayout) view, xPDynamicTextView);
            int i5 = ColorUtilsCompanion + 59;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return viewDynamicTextBinding;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final LinearLayout ColorUtils() {
        LinearLayout linearLayout;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 65;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            linearLayout = this.FlutterError;
            int i4 = 92 / 0;
        } else {
            linearLayout = this.FlutterError;
        }
        int i5 = i2 + 17;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return linearLayout;
    }
}
