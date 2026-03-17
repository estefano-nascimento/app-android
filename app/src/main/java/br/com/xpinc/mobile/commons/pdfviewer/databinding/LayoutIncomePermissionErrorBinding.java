package br.com.xpinc.mobile.commons.pdfviewer.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.commons.pdfviewer.R;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public final class LayoutIncomePermissionErrorBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    public final TextView ColorUtils;
    public final SomaButton ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final TextView IsEnabledMessage;
    private final LinearLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutFlutterError = FlutterError();
        int i4 = Messages_gKt + 7;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 43 / 0;
        }
        return linearLayoutFlutterError;
    }

    private LayoutIncomePermissionErrorBinding(LinearLayout linearLayout, SomaButton somaButton, ImageView imageView, TextView textView, TextView textView2) {
        this.IsEnabledMessageCompanion = linearLayout;
        this.ColorUtilsCompanion = somaButton;
        this.FlutterError = imageView;
        this.ColorUtils = textView;
        this.IsEnabledMessage = textView2;
    }

    public static LayoutIncomePermissionErrorBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IsEnabledMessage;
        SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i4);
        if (somaButton != null) {
            i4 = R.id.ColorUtils;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i4);
            if (imageView != null) {
                int i5 = ToggleMessage + 1;
                Messages_gKt = i5 % 128;
                int i6 = i5 % 2;
                i4 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda1;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i4);
                if (textView != null) {
                    i4 = R.id.WakelockPlusApiCodec;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i4);
                    if (textView2 != null) {
                        LayoutIncomePermissionErrorBinding layoutIncomePermissionErrorBinding = new LayoutIncomePermissionErrorBinding((LinearLayout) view, somaButton, imageView, textView, textView2);
                        int i7 = ToggleMessage + 95;
                        Messages_gKt = i7 % 128;
                        if (i7 % 2 != 0) {
                            int i8 = 49 / 0;
                        }
                        return layoutIncomePermissionErrorBinding;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private LinearLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 51;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        LinearLayout linearLayout = this.IsEnabledMessageCompanion;
        int i5 = i2 + 99;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return linearLayout;
    }
}
