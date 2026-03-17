package br.com.xp.productoperations.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.components.XPUnderButton;
import br.com.xp.productoperations.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ContainerInternetErrorWhiteBinding implements ViewBinding {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    public final TextView ColorUtils;
    public final TextView ColorUtilsCompanion;
    private final LinearLayout FlutterError;
    public final XPUnderButton IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private ContainerInternetErrorWhiteBinding(LinearLayout linearLayout, XPUnderButton xPUnderButton, ImageView imageView, TextView textView, TextView textView2) {
        this.FlutterError = linearLayout;
        this.IsEnabledMessage = xPUnderButton;
        this.IsEnabledMessageCompanion = imageView;
        this.ColorUtils = textView;
        this.ColorUtilsCompanion = textView2;
    }

    public static ContainerInternetErrorWhiteBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.WakelockPlusApiCompanioncodec2;
        XPUnderButton xPUnderButton = (XPUnderButton) ViewBindings.findChildViewById(view, i2);
        if (xPUnderButton != null) {
            int i3 = ToggleMessage + 17;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            i2 = R.id.IPostMessageServiceStub;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView != null) {
                i2 = R.id.MediaBrowserCompatItemCallbackItemCallbackApi23;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView != null) {
                    i2 = R.id.MediaBrowserCompatMediaBrowserImplApi21;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView2 != null) {
                        ContainerInternetErrorWhiteBinding containerInternetErrorWhiteBinding = new ContainerInternetErrorWhiteBinding((LinearLayout) view, xPUnderButton, imageView, textView, textView2);
                        int i4 = ToggleMessage + 99;
                        WakelockPlusApi = i4 % 128;
                        int i5 = i4 % 2;
                        return containerInternetErrorWhiteBinding;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private LinearLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 11;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
