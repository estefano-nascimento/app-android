package br.com.xpinc.mobile.soma.feedbackmessage.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.feedbackmessage.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewSomaXpFeedbackMessageBinding implements ViewBinding {
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private final ConstraintLayout ArtificialStackFrames;
    public final SomaButton ColorUtils;
    public final SomaButton ColorUtilsCompanion;
    public final RelativeLayout FlutterError;
    public final LinearLayout IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final ImageView ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    public final SomaProgressView WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 57;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 84 / 0;
        }
        return constraintLayoutColorUtils;
    }

    private ViewSomaXpFeedbackMessageBinding(ConstraintLayout constraintLayout, SomaButton somaButton, SomaButton somaButton2, LinearLayout linearLayout, ConstraintLayout constraintLayout2, RelativeLayout relativeLayout, ImageView imageView, SomaProgressView somaProgressView, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3) {
        this.ArtificialStackFrames = constraintLayout;
        this.ColorUtils = somaButton;
        this.ColorUtilsCompanion = somaButton2;
        this.IsEnabledMessage = linearLayout;
        this.IsEnabledMessageCompanion = constraintLayout2;
        this.FlutterError = relativeLayout;
        this.ToggleMessageCompanion = imageView;
        this.WakelockPlusApiCompanion = somaProgressView;
        this.Messages_gKt = somaTextView;
        this.WakelockPlusApi = somaTextView2;
        this.ToggleMessage = somaTextView3;
    }

    public static ViewSomaXpFeedbackMessageBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.ColorUtilsCompanion;
        SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i2);
        if (somaButton != null) {
            i2 = R.id.IsEnabledMessageCompanion;
            SomaButton somaButton2 = (SomaButton) ViewBindings.findChildViewById(view, i2);
            if (somaButton2 != null) {
                int i3 = WakelockPlusApiCodec + 45;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
                int i4 = i3 % 2;
                i2 = R.id.ColorUtils;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                if (linearLayout != null) {
                    i2 = R.id.IsEnabledMessage;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
                    if (constraintLayout != null) {
                        i2 = R.id.FlutterError;
                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i2);
                        if (relativeLayout != null) {
                            i2 = R.id.WakelockPlusApiCompanion;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                            if (imageView != null) {
                                i2 = R.id.WakelockPlusApi;
                                SomaProgressView somaProgressView = (SomaProgressView) ViewBindings.findChildViewById(view, i2);
                                if (somaProgressView != null) {
                                    int i5 = WakelockPlusApiCodec + 87;
                                    WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
                                    int i6 = i5 % 2;
                                    i2 = R.id.ToggleMessage;
                                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                                    if (somaTextView != null) {
                                        i2 = R.id.Messages_gKt;
                                        SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                                        if (somaTextView2 != null) {
                                            i2 = R.id.ToggleMessageCompanion;
                                            SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                                            if (somaTextView3 != null) {
                                                return new ViewSomaXpFeedbackMessageBinding((ConstraintLayout) view, somaButton, somaButton2, linearLayout, constraintLayout, relativeLayout, imageView, somaProgressView, somaTextView, somaTextView2, somaTextView3);
                                            }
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

    private ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 41;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.ArtificialStackFrames;
        int i5 = i2 + 89;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
