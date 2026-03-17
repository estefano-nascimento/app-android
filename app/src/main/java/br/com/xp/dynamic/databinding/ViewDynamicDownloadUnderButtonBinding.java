package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.components.XPUnderButton;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewDynamicDownloadUnderButtonBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    public final ImageView FlutterError;
    private final ConstraintLayout IsEnabledMessage;
    public final XPUnderButton IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ViewDynamicDownloadUnderButtonBinding(ConstraintLayout constraintLayout, XPUnderButton xPUnderButton, ImageView imageView) {
        this.IsEnabledMessage = constraintLayout;
        this.IsEnabledMessageCompanion = xPUnderButton;
        this.FlutterError = imageView;
    }

    public static ViewDynamicDownloadUnderButtonBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            FlutterError(layoutInflater);
            obj.hashCode();
            throw null;
        }
        ViewDynamicDownloadUnderButtonBinding viewDynamicDownloadUnderButtonBindingFlutterError = FlutterError(layoutInflater);
        int i3 = ColorUtilsCompanion + 125;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return viewDynamicDownloadUnderButtonBindingFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    private static ViewDynamicDownloadUnderButtonBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicDownloadUnderButtonBinding viewDynamicDownloadUnderButtonBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(R.layout.ICustomTabsService, (ViewGroup) null, false));
        int i4 = ColorUtils + 25;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewDynamicDownloadUnderButtonBindingIsEnabledMessageCompanion;
    }

    private static ViewDynamicDownloadUnderButtonBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.WakelockPlusApiCompanioncodec2;
        XPUnderButton xPUnderButton = (XPUnderButton) ViewBindings.findChildViewById(view, i4);
        if (xPUnderButton != null) {
            i4 = R.id.IPostMessageServiceDefault;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i4);
            if (imageView != null) {
                ViewDynamicDownloadUnderButtonBinding viewDynamicDownloadUnderButtonBinding = new ViewDynamicDownloadUnderButtonBinding((ConstraintLayout) view, xPUnderButton, imageView);
                int i5 = ColorUtils + 25;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return viewDynamicDownloadUnderButtonBinding;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessage;
        if (i3 != 0) {
            int i4 = 21 / 0;
        }
        return constraintLayout;
    }
}
