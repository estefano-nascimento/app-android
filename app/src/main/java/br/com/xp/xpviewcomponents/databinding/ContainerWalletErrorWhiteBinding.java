package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.components.XPUnderButton;
import br.com.xp.xpviewcomponents.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ContainerWalletErrorWhiteBinding implements ViewBinding {
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    public final TextView ColorUtils;
    public final TextView ColorUtilsCompanion;
    public final ImageView FlutterError;
    private final ConstraintLayout IsEnabledMessage;
    public final XPUnderButton IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = WakelockPlusApiCompanion + 103;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutFlutterError;
    }

    private ContainerWalletErrorWhiteBinding(ConstraintLayout constraintLayout, XPUnderButton xPUnderButton, ImageView imageView, TextView textView, TextView textView2) {
        this.IsEnabledMessage = constraintLayout;
        this.IsEnabledMessageCompanion = xPUnderButton;
        this.FlutterError = imageView;
        this.ColorUtils = textView;
        this.ColorUtilsCompanion = textView2;
    }

    public static ContainerWalletErrorWhiteBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = R.id.WakelockPlusApiCodec;
            XPUnderButton xPUnderButton = (XPUnderButton) ViewBindings.findChildViewById(view, i3);
            if (xPUnderButton != null) {
                i3 = R.id.ICustomTabsCallback;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i3);
                if (imageView != null) {
                    i3 = R.id.ITrustedWebActivityServiceStub;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i3);
                    if (textView != null) {
                        int i4 = WakelockPlusApiCompanion + 121;
                        WakelockPlusApi = i4 % 128;
                        int i5 = i4 % 2;
                        i3 = R.id.ITrustedWebActivityService_Parcel;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i3);
                        if (textView2 != null) {
                            ContainerWalletErrorWhiteBinding containerWalletErrorWhiteBinding = new ContainerWalletErrorWhiteBinding((ConstraintLayout) view, xPUnderButton, imageView, textView, textView2);
                            int i6 = WakelockPlusApiCompanion + 79;
                            WakelockPlusApi = i6 % 128;
                            int i7 = i6 % 2;
                            return containerWalletErrorWhiteBinding;
                        }
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 43;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessage;
        int i5 = i3 + 65;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return constraintLayout;
        }
        throw null;
    }
}
