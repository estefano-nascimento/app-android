package br.com.xpinc.credit.rotativeloan.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.credit.network.databinding.CreditNetworkCommonErrorViewBinding;
import br.com.xpinc.credit.rotativeloan.R;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityRotativeLoanPaymentResumeBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    public final SomaProgressView ColorUtils;
    public final NestedScrollView ColorUtilsCompanion;
    public final SomaLoadingButton FlutterError;
    public final CreditNetworkCommonErrorViewBinding IsEnabledMessage;
    public final LinearLayoutCompat IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaToolbar ToggleMessageCompanion;
    private final ConstraintLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ActivityRotativeLoanPaymentResumeBinding(ConstraintLayout constraintLayout, SomaLoadingButton somaLoadingButton, CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBinding, NestedScrollView nestedScrollView, LinearLayoutCompat linearLayoutCompat, SomaProgressView somaProgressView, SomaTextView somaTextView, SomaToolbar somaToolbar) {
        this.WakelockPlusApiCompanion = constraintLayout;
        this.FlutterError = somaLoadingButton;
        this.IsEnabledMessage = creditNetworkCommonErrorViewBinding;
        this.ColorUtilsCompanion = nestedScrollView;
        this.IsEnabledMessageCompanion = linearLayoutCompat;
        this.ColorUtils = somaProgressView;
        this.Messages_gKt = somaTextView;
        this.ToggleMessageCompanion = somaToolbar;
    }

    public static ActivityRotativeLoanPaymentResumeBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(layoutInflater);
        }
        FlutterError(layoutInflater);
        throw null;
    }

    private static ActivityRotativeLoanPaymentResumeBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ActivityRotativeLoanPaymentResumeBinding activityRotativeLoanPaymentResumeBindingFlutterError = FlutterError(layoutInflater.inflate(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1, (ViewGroup) null, false));
        int i4 = WakelockPlusApi + 53;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return activityRotativeLoanPaymentResumeBindingFlutterError;
    }

    private static ActivityRotativeLoanPaymentResumeBinding FlutterError(View view) {
        View viewFindChildViewById;
        int i = 2 % 2;
        int i2 = R.id.FlutterError;
        SomaLoadingButton somaLoadingButton = (SomaLoadingButton) ViewBindings.findChildViewById(view, i2);
        if (somaLoadingButton != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.ICustomTabsService_Parcel))) != null) {
            CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBindingIsEnabledMessage = CreditNetworkCommonErrorViewBinding.IsEnabledMessage(viewFindChildViewById);
            i2 = R.id.ITrustedWebActivityServiceDefault;
            NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i2);
            if (nestedScrollView != null) {
                int i3 = ToggleMessage + 83;
                WakelockPlusApi = i3 % 128;
                int i4 = i3 % 2;
                i2 = R.id.ITrustedWebActivityServiceStubProxy;
                LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i2);
                if (linearLayoutCompat != null) {
                    i2 = R.id.AudioAttributesCompatParcelizer;
                    SomaProgressView somaProgressView = (SomaProgressView) ViewBindings.findChildViewById(view, i2);
                    if (somaProgressView != null) {
                        i2 = R.id.MediaBrowserCompatMediaBrowserImplBase1;
                        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                        if (somaTextView != null) {
                            i2 = R.id.MediaBrowserCompatMediaBrowserImplBase3;
                            SomaToolbar somaToolbar = (SomaToolbar) ViewBindings.findChildViewById(view, i2);
                            if (somaToolbar != null) {
                                ActivityRotativeLoanPaymentResumeBinding activityRotativeLoanPaymentResumeBinding = new ActivityRotativeLoanPaymentResumeBinding((ConstraintLayout) view, somaLoadingButton, creditNetworkCommonErrorViewBindingIsEnabledMessage, nestedScrollView, linearLayoutCompat, somaProgressView, somaTextView, somaToolbar);
                                int i5 = WakelockPlusApi + 111;
                                ToggleMessage = i5 % 128;
                                if (i5 % 2 == 0) {
                                    return activityRotativeLoanPaymentResumeBinding;
                                }
                                Object obj = null;
                                obj.hashCode();
                                throw null;
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        if (i2 % 2 != 0) {
            constraintLayout = this.WakelockPlusApiCompanion;
            int i4 = 66 / 0;
        } else {
            constraintLayout = this.WakelockPlusApiCompanion;
        }
        int i5 = i3 + 97;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 71 / 0;
        }
        return constraintLayout;
    }
}
