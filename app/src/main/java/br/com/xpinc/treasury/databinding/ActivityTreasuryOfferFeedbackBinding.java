package br.com.xpinc.treasury.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.treasury.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.feedback.SomaFeedback;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes9.dex */
public final class ActivityTreasuryOfferFeedbackBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    public final SomaProgressView ColorUtils;
    public final SomaFeedback ColorUtilsCompanion;
    public final SomaFeedback FlutterError;
    public final SomaButton IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;
    public final SomaToolbar ToggleMessageCompanion;
    private final ConstraintLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ToggleMessage + 55;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutColorUtilsCompanion;
        }
        throw null;
    }

    private ActivityTreasuryOfferFeedbackBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, SomaFeedback somaFeedback, SomaButton somaButton, SomaProgressView somaProgressView, SomaFeedback somaFeedback2, SomaToolbar somaToolbar) {
        this.WakelockPlusApiCompanion = constraintLayout;
        this.IsEnabledMessageCompanion = constraintLayout2;
        this.ColorUtilsCompanion = somaFeedback;
        this.IsEnabledMessage = somaButton;
        this.ColorUtils = somaProgressView;
        this.FlutterError = somaFeedback2;
        this.ToggleMessageCompanion = somaToolbar;
    }

    public static ActivityTreasuryOfferFeedbackBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 91;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ActivityTreasuryOfferFeedbackBinding activityTreasuryOfferFeedbackBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater);
        int i4 = WakelockPlusApi + 13;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return activityTreasuryOfferFeedbackBindingColorUtilsCompanion;
    }

    private static ActivityTreasuryOfferFeedbackBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 63;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.ColorUtils;
            z = true;
        } else {
            i = R.layout.ColorUtils;
            z = false;
        }
        ActivityTreasuryOfferFeedbackBinding activityTreasuryOfferFeedbackBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(i, (ViewGroup) null, z));
        int i4 = WakelockPlusApi + 93;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return activityTreasuryOfferFeedbackBindingIsEnabledMessageCompanion;
    }

    private static ActivityTreasuryOfferFeedbackBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IsEnabledMessage;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i4);
        if (constraintLayout != null) {
            i4 = R.id.WakelockPlusApiCompanion;
            SomaFeedback somaFeedback = (SomaFeedback) ViewBindings.findChildViewById(view, i4);
            if (somaFeedback != null) {
                i4 = R.id.WakelockPlusApiCodec;
                SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i4);
                if (somaButton != null) {
                    int i5 = ToggleMessage + 103;
                    WakelockPlusApi = i5 % 128;
                    if (i5 % 2 == 0) {
                        throw null;
                    }
                    i4 = R.id.ICustomTabsCallback_Parcel;
                    SomaProgressView somaProgressView = (SomaProgressView) ViewBindings.findChildViewById(view, i4);
                    if (somaProgressView != null) {
                        i4 = R.id.ICustomTabsServiceDefault;
                        SomaFeedback somaFeedback2 = (SomaFeedback) ViewBindings.findChildViewById(view, i4);
                        if (somaFeedback2 != null) {
                            int i6 = ToggleMessage + 95;
                            WakelockPlusApi = i6 % 128;
                            if (i6 % 2 == 0) {
                                throw null;
                            }
                            i4 = R.id.ICustomTabsService;
                            SomaToolbar somaToolbar = (SomaToolbar) ViewBindings.findChildViewById(view, i4);
                            if (somaToolbar != null) {
                                return new ActivityTreasuryOfferFeedbackBinding((ConstraintLayout) view, constraintLayout, somaFeedback, somaButton, somaProgressView, somaFeedback2, somaToolbar);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.WakelockPlusApiCompanion;
        int i5 = i3 + 115;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
