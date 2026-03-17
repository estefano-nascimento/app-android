package br.com.xpinc.finance.activation.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.finance.activation.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityDigitalAccountActivationFeedbackBinding implements ViewBinding {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    public final ScrollView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaButton FlutterError;
    public final LinkText IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final SomaToolbar Messages_gKt;
    public final SomaTextView WakelockPlusApi;
    private final ConstraintLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private ActivityDigitalAccountActivationFeedbackBinding(ConstraintLayout constraintLayout, ImageView imageView, ScrollView scrollView, SomaButton somaButton, LinkText linkText, SomaTextView somaTextView, SomaTextView somaTextView2, SomaToolbar somaToolbar) {
        this.WakelockPlusApiCompanion = constraintLayout;
        this.IsEnabledMessageCompanion = imageView;
        this.ColorUtils = scrollView;
        this.FlutterError = somaButton;
        this.IsEnabledMessage = linkText;
        this.ColorUtilsCompanion = somaTextView;
        this.WakelockPlusApi = somaTextView2;
        this.Messages_gKt = somaToolbar;
    }

    public static ActivityDigitalAccountActivationFeedbackBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(layoutInflater);
            throw null;
        }
        ActivityDigitalAccountActivationFeedbackBinding activityDigitalAccountActivationFeedbackBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater);
        int i3 = ToggleMessage + 15;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return activityDigitalAccountActivationFeedbackBindingColorUtilsCompanion;
    }

    private static ActivityDigitalAccountActivationFeedbackBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 33;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityDigitalAccountActivationFeedbackBinding activityDigitalAccountActivationFeedbackBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.ColorUtilsCompanion, (ViewGroup) null, false));
        int i4 = ToggleMessageCompanion + 75;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 25 / 0;
        }
        return activityDigitalAccountActivationFeedbackBindingColorUtils;
    }

    private static ActivityDigitalAccountActivationFeedbackBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 119;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IsEnabledMessageCompanion;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i4);
        if (imageView != null) {
            i4 = R.id.WakelockPlusApiCodec;
            ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i4);
            if (scrollView != null) {
                int i5 = ToggleMessageCompanion + 69;
                ToggleMessage = i5 % 128;
                int i6 = i5 % 2;
                i4 = R.id.ICustomTabsCallbackDefault;
                SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i4);
                if (somaButton != null) {
                    int i7 = ToggleMessage + 107;
                    ToggleMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    i4 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    LinkText linkText = (LinkText) ViewBindings.findChildViewById(view, i4);
                    if (linkText != null) {
                        i4 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
                        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                        if (somaTextView != null) {
                            i4 = R.id._BOUNDARY;
                            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                            if (somaTextView2 != null) {
                                i4 = R.id.ICustomTabsCallback;
                                SomaToolbar somaToolbar = (SomaToolbar) ViewBindings.findChildViewById(view, i4);
                                if (somaToolbar != null) {
                                    ActivityDigitalAccountActivationFeedbackBinding activityDigitalAccountActivationFeedbackBinding = new ActivityDigitalAccountActivationFeedbackBinding((ConstraintLayout) view, imageView, scrollView, somaButton, linkText, somaTextView, somaTextView2, somaToolbar);
                                    int i9 = ToggleMessageCompanion + 11;
                                    ToggleMessage = i9 % 128;
                                    if (i9 % 2 == 0) {
                                        int i10 = 42 / 0;
                                    }
                                    return activityDigitalAccountActivationFeedbackBinding;
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 79;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.WakelockPlusApiCompanion;
        if (i3 != 0) {
            int i4 = 12 / 0;
        }
        return constraintLayout;
    }
}
