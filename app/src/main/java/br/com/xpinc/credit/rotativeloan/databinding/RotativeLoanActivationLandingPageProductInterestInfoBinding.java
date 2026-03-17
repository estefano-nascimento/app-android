package br.com.xpinc.credit.rotativeloan.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.credit.rotativeloan.R;
import com.google.android.material.card.MaterialCardView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanActivationLandingPageProductInterestInfoBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    public final SomaTextView ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    private final MaterialCardView ToggleMessage;
    public final Guideline WakelockPlusApi;
    public final ConstraintLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 89;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        MaterialCardView materialCardViewFlutterError = FlutterError();
        int i4 = Messages_gKt + 69;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return materialCardViewFlutterError;
    }

    private RotativeLoanActivationLandingPageProductInterestInfoBinding(MaterialCardView materialCardView, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaTextView somaTextView4, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Guideline guideline) {
        this.ToggleMessage = materialCardView;
        this.IsEnabledMessageCompanion = somaTextView;
        this.FlutterError = somaTextView2;
        this.ColorUtils = somaTextView3;
        this.IsEnabledMessage = somaTextView4;
        this.ColorUtilsCompanion = constraintLayout;
        this.WakelockPlusApiCompanion = constraintLayout2;
        this.WakelockPlusApi = guideline;
    }

    public static RotativeLoanActivationLandingPageProductInterestInfoBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.ToggleMessage;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
        if (somaTextView != null) {
            i2 = R.id.WakelockPlusApi;
            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
            if (somaTextView2 != null) {
                int i3 = Messages_gKt + 125;
                ToggleMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                i2 = R.id.Messages_gKt;
                SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                if (somaTextView3 != null) {
                    i2 = R.id.WakelockPlusApiCodec;
                    SomaTextView somaTextView4 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                    if (somaTextView4 != null) {
                        i2 = R.id.CoroutineDebuggingKt;
                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
                        if (constraintLayout != null) {
                            i2 = R.id.ICustomTabsCallbackDefault;
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
                            if (constraintLayout2 != null) {
                                i2 = R.id.IEngagementSignalsCallbackStub;
                                Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i2);
                                if (guideline != null) {
                                    RotativeLoanActivationLandingPageProductInterestInfoBinding rotativeLoanActivationLandingPageProductInterestInfoBinding = new RotativeLoanActivationLandingPageProductInterestInfoBinding((MaterialCardView) view, somaTextView, somaTextView2, somaTextView3, somaTextView4, constraintLayout, constraintLayout2, guideline);
                                    int i5 = Messages_gKt + 81;
                                    ToggleMessageCompanion = i5 % 128;
                                    int i6 = i5 % 2;
                                    return rotativeLoanActivationLandingPageProductInterestInfoBinding;
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private MaterialCardView FlutterError() {
        MaterialCardView materialCardView;
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        if (i2 % 2 == 0) {
            materialCardView = this.ToggleMessage;
            int i4 = 64 / 0;
        } else {
            materialCardView = this.ToggleMessage;
        }
        int i5 = i3 + 121;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return materialCardView;
    }
}
