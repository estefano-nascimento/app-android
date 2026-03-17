package br.com.xpinc.termspolicy.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.termspolicy.ui.R;
import br.com.xpinc.termspolicy.ui.base.TermsPolicyPrimaryButton;

/* JADX INFO: loaded from: classes9.dex */
public final class FragmentLgpdDialogBinding implements ViewBinding {
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final ImageView ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final TextView FlutterError;
    public final LinearLayout IsEnabledMessage;
    public final LinearLayout IsEnabledMessageCompanion;
    public final TextView Messages_gKt;
    public final Button ToggleMessage;
    public final LinearLayout ToggleMessageCompanion;
    public final TermsPolicyPrimaryButton WakelockPlusApi;
    private final FrameLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        FrameLayout frameLayoutFlutterError = FlutterError();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 83;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return frameLayoutFlutterError;
    }

    private FragmentLgpdDialogBinding(FrameLayout frameLayout, LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, LinearLayout linearLayout3, ImageView imageView, LinearLayout linearLayout4, TermsPolicyPrimaryButton termsPolicyPrimaryButton, Button button, TextView textView2) {
        this.WakelockPlusApiCompanion = frameLayout;
        this.ColorUtilsCompanion = linearLayout;
        this.FlutterError = textView;
        this.IsEnabledMessage = linearLayout2;
        this.IsEnabledMessageCompanion = linearLayout3;
        this.ColorUtils = imageView;
        this.ToggleMessageCompanion = linearLayout4;
        this.WakelockPlusApi = termsPolicyPrimaryButton;
        this.ToggleMessage = button;
        this.Messages_gKt = textView2;
    }

    public static FragmentLgpdDialogBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        FragmentLgpdDialogBinding fragmentLgpdDialogBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, viewGroup, false));
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return fragmentLgpdDialogBindingColorUtilsCompanion;
        }
        throw null;
    }

    private static FragmentLgpdDialogBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.ColorUtils;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
        if (linearLayout != null) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.WakelockPlusApi;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView != null) {
                i2 = R.id.Messages_gKt;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                if (linearLayout2 != null) {
                    int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
                    WakelockPlusApiCodec = i5 % 128;
                    Object obj = null;
                    if (i5 % 2 == 0) {
                        throw null;
                    }
                    i2 = R.id.WakelockPlusApiCompanion;
                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                    if (linearLayout3 != null) {
                        i2 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                        if (imageView != null) {
                            int i6 = WakelockPlusApiCodec + 5;
                            WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
                            if (i6 % 2 != 0) {
                                obj.hashCode();
                                throw null;
                            }
                            i2 = R.id.WakelockPlusApiCompanioncodec2;
                            LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                            if (linearLayout4 != null) {
                                i2 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda1;
                                TermsPolicyPrimaryButton termsPolicyPrimaryButton = (TermsPolicyPrimaryButton) ViewBindings.findChildViewById(view, i2);
                                if (termsPolicyPrimaryButton != null) {
                                    i2 = R.id.WakelockPlusApiCodec;
                                    Button button = (Button) ViewBindings.findChildViewById(view, i2);
                                    if (button != null) {
                                        i2 = R.id.ArtificialStackFrames;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                                        if (textView2 != null) {
                                            return new FragmentLgpdDialogBinding((FrameLayout) view, linearLayout, textView, linearLayout2, linearLayout3, imageView, linearLayout4, termsPolicyPrimaryButton, button, textView2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final FrameLayout FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        FrameLayout frameLayout = this.WakelockPlusApiCompanion;
        int i5 = i2 + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return frameLayout;
    }
}
