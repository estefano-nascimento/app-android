package br.com.xpinc.credit.rotativeloan.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.credit.network.databinding.CreditNetworkCommonErrorViewBinding;
import br.com.xpinc.credit.rotativeloan.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.feedback.SomaFeedback;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityRotativeLoanPaymentFeedbackBinding implements ViewBinding {
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    public final SomaToolbar ColorUtils;
    public final SomaButton ColorUtilsCompanion;
    public final SomaFeedback FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final CreditNetworkCommonErrorViewBinding IsEnabledMessageCompanion;
    private final ConstraintLayout Messages_gKt;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 != 0) {
            int i4 = 56 / 0;
        }
        return constraintLayoutColorUtilsCompanion;
    }

    private ActivityRotativeLoanPaymentFeedbackBinding(ConstraintLayout constraintLayout, SomaButton somaButton, CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBinding, ConstraintLayout constraintLayout2, SomaFeedback somaFeedback, SomaToolbar somaToolbar) {
        this.Messages_gKt = constraintLayout;
        this.ColorUtilsCompanion = somaButton;
        this.IsEnabledMessageCompanion = creditNetworkCommonErrorViewBinding;
        this.IsEnabledMessage = constraintLayout2;
        this.FlutterError = somaFeedback;
        this.ColorUtils = somaToolbar;
    }

    public static ActivityRotativeLoanPaymentFeedbackBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityRotativeLoanPaymentFeedbackBinding activityRotativeLoanPaymentFeedbackBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater);
        int i4 = WakelockPlusApi + 37;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return activityRotativeLoanPaymentFeedbackBindingColorUtilsCompanion;
        }
        throw null;
    }

    private static ActivityRotativeLoanPaymentFeedbackBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 75;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.ToggleMessageCompanion;
            z = true;
        } else {
            i = R.layout.ToggleMessageCompanion;
            z = false;
        }
        ActivityRotativeLoanPaymentFeedbackBinding activityRotativeLoanPaymentFeedbackBindingFlutterError = FlutterError(layoutInflater.inflate(i, (ViewGroup) null, z));
        int i4 = WakelockPlusApiCompanion + 109;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return activityRotativeLoanPaymentFeedbackBindingFlutterError;
    }

    private static ActivityRotativeLoanPaymentFeedbackBinding FlutterError(View view) {
        View viewFindChildViewById;
        int i = 2 % 2;
        int i2 = R.id.FlutterError;
        SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i2);
        if (somaButton != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.ICustomTabsService_Parcel))) != null) {
            CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBindingIsEnabledMessage = CreditNetworkCommonErrorViewBinding.IsEnabledMessage(viewFindChildViewById);
            i2 = R.id.MediaBrowserCompatMediaBrowserImplApi213;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
            if (constraintLayout != null) {
                int i3 = WakelockPlusApiCompanion + 67;
                WakelockPlusApi = i3 % 128;
                int i4 = i3 % 2;
                i2 = R.id.MediaBrowserCompatMediaBrowserImplApi215;
                SomaFeedback somaFeedback = (SomaFeedback) ViewBindings.findChildViewById(view, i2);
                if (somaFeedback != null) {
                    i2 = R.id.MediaBrowserCompatMediaBrowserImplBase3;
                    SomaToolbar somaToolbar = (SomaToolbar) ViewBindings.findChildViewById(view, i2);
                    if (somaToolbar != null) {
                        ActivityRotativeLoanPaymentFeedbackBinding activityRotativeLoanPaymentFeedbackBinding = new ActivityRotativeLoanPaymentFeedbackBinding((ConstraintLayout) view, somaButton, creditNetworkCommonErrorViewBindingIsEnabledMessage, constraintLayout, somaFeedback, somaToolbar);
                        int i5 = WakelockPlusApiCompanion + 63;
                        WakelockPlusApi = i5 % 128;
                        if (i5 % 2 == 0) {
                            int i6 = 12 / 0;
                        }
                        return activityRotativeLoanPaymentFeedbackBinding;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.Messages_gKt;
        }
        throw null;
    }
}
