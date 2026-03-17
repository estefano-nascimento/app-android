package br.com.xp.signature.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.signature.R;
import com.xpinc.soma.buttons.SomaLoadingButton;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityForgotSignatureBinding implements ViewBinding {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final ConstraintLayout ColorUtils;
    public final TextView ColorUtilsCompanion;
    public final TextView FlutterError;
    public final ImageView IsEnabledMessage;
    public final SomaLoadingButton IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 == 0) {
            int i4 = 89 / 0;
        }
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private ActivityForgotSignatureBinding(ConstraintLayout constraintLayout, SomaLoadingButton somaLoadingButton, ImageView imageView, TextView textView, TextView textView2) {
        this.ColorUtils = constraintLayout;
        this.IsEnabledMessageCompanion = somaLoadingButton;
        this.IsEnabledMessage = imageView;
        this.FlutterError = textView;
        this.ColorUtilsCompanion = textView2;
    }

    public static ActivityForgotSignatureBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityForgotSignatureBinding activityForgotSignatureBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater);
        int i4 = WakelockPlusApi + 113;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return activityForgotSignatureBindingIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static ActivityForgotSignatureBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 35;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityForgotSignatureBinding activityForgotSignatureBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(R.layout.ColorUtilsCompanion, (ViewGroup) null, false));
        int i4 = WakelockPlusApiCompanion + 79;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return activityForgotSignatureBindingIsEnabledMessage;
        }
        throw null;
    }

    private static ActivityForgotSignatureBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 79;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            int i3 = R.id.IsEnabledMessageCompanion;
            SomaLoadingButton somaLoadingButton = (SomaLoadingButton) ViewBindings.findChildViewById(view, i3);
            if (somaLoadingButton != null) {
                i3 = R.id.ToggleMessage;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i3);
                if (imageView != null) {
                    int i4 = WakelockPlusApiCompanion + 59;
                    WakelockPlusApi = i4 % 128;
                    if (i4 % 2 == 0) {
                        i3 = R.id.WakelockPlusApi;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i3);
                        if (textView != null) {
                            i3 = R.id.Messages_gKt;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i3);
                            if (textView2 != null) {
                                return new ActivityForgotSignatureBinding((ConstraintLayout) view, somaLoadingButton, imageView, textView, textView2);
                            }
                        }
                    } else {
                        throw null;
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        obj.hashCode();
        throw null;
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        throw null;
    }
}
