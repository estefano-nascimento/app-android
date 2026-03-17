package br.com.xpinc.finance.activation.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewFlipper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.finance.activation.R;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityDigitalAccountTermsAndConditionsBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    public final ActivityDigitalAccountActivationSkeletonBinding ColorUtils;
    public final RecyclerView ColorUtilsCompanion;
    public final SomaCheckBox FlutterError;
    public final SomaLoadingButton IsEnabledMessage;
    public final SomaXpErrorView IsEnabledMessageCompanion;
    public final SomaToolbar Messages_gKt;
    public final ViewFlipper ToggleMessage;
    public final SomaTextView WakelockPlusApi;
    private final ViewFlipper WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ViewFlipper viewFlipperColorUtils = ColorUtils();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewFlipperColorUtils;
    }

    private ActivityDigitalAccountTermsAndConditionsBinding(ViewFlipper viewFlipper, SomaLoadingButton somaLoadingButton, SomaCheckBox somaCheckBox, SomaXpErrorView somaXpErrorView, ActivityDigitalAccountActivationSkeletonBinding activityDigitalAccountActivationSkeletonBinding, RecyclerView recyclerView, SomaToolbar somaToolbar, SomaTextView somaTextView, ViewFlipper viewFlipper2) {
        this.WakelockPlusApiCompanion = viewFlipper;
        this.IsEnabledMessage = somaLoadingButton;
        this.FlutterError = somaCheckBox;
        this.IsEnabledMessageCompanion = somaXpErrorView;
        this.ColorUtils = activityDigitalAccountActivationSkeletonBinding;
        this.ColorUtilsCompanion = recyclerView;
        this.Messages_gKt = somaToolbar;
        this.WakelockPlusApi = somaTextView;
        this.ToggleMessage = viewFlipper2;
    }

    public static ActivityDigitalAccountTermsAndConditionsBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(layoutInflater);
            throw null;
        }
        ActivityDigitalAccountTermsAndConditionsBinding activityDigitalAccountTermsAndConditionsBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 88 / 0;
        }
        return activityDigitalAccountTermsAndConditionsBindingColorUtilsCompanion;
    }

    private static ActivityDigitalAccountTermsAndConditionsBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.FlutterError;
            z = true;
        } else {
            i = R.layout.FlutterError;
            z = false;
        }
        ActivityDigitalAccountTermsAndConditionsBinding activityDigitalAccountTermsAndConditionsBindingFlutterError = FlutterError(layoutInflater.inflate(i, (ViewGroup) null, z));
        int i4 = ToggleMessageCompanion + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return activityDigitalAccountTermsAndConditionsBindingFlutterError;
        }
        throw null;
    }

    private static ActivityDigitalAccountTermsAndConditionsBinding FlutterError(View view) {
        View viewFindChildViewById;
        int i = 2 % 2;
        int i2 = R.id.ColorUtilsCompanion;
        SomaLoadingButton somaLoadingButton = (SomaLoadingButton) ViewBindings.findChildViewById(view, i2);
        if (somaLoadingButton != null) {
            int i3 = ToggleMessageCompanion + 67;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            i2 = R.id.IsEnabledMessage;
            SomaCheckBox somaCheckBox = (SomaCheckBox) ViewBindings.findChildViewById(view, i2);
            if (somaCheckBox != null) {
                i2 = R.id.FlutterError;
                SomaXpErrorView somaXpErrorView = (SomaXpErrorView) ViewBindings.findChildViewById(view, i2);
                if (somaXpErrorView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.ArtificialStackFrames))) != null) {
                    ActivityDigitalAccountActivationSkeletonBinding activityDigitalAccountActivationSkeletonBindingIsEnabledMessage = ActivityDigitalAccountActivationSkeletonBinding.IsEnabledMessage(viewFindChildViewById);
                    i2 = R.id.WakelockPlusApiCompanioncodec2;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i2);
                    if (recyclerView != null) {
                        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
                        ToggleMessageCompanion = i4 % 128;
                        int i5 = i4 % 2;
                        i2 = R.id.CoroutineDebuggingKt;
                        SomaToolbar somaToolbar = (SomaToolbar) ViewBindings.findChildViewById(view, i2);
                        if (somaToolbar != null) {
                            int i6 = ToggleMessageCompanion + 33;
                            WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
                            int i7 = i6 % 2;
                            i2 = R.id._CREATION;
                            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                            if (somaTextView != null) {
                                ViewFlipper viewFlipper = (ViewFlipper) view;
                                ActivityDigitalAccountTermsAndConditionsBinding activityDigitalAccountTermsAndConditionsBinding = new ActivityDigitalAccountTermsAndConditionsBinding(viewFlipper, somaLoadingButton, somaCheckBox, somaXpErrorView, activityDigitalAccountActivationSkeletonBindingIsEnabledMessage, recyclerView, somaToolbar, somaTextView, viewFlipper);
                                int i8 = ToggleMessageCompanion + 119;
                                WakelockPlusApiCompanionExternalSyntheticLambda0 = i8 % 128;
                                if (i8 % 2 == 0) {
                                    int i9 = 50 / 0;
                                }
                                return activityDigitalAccountTermsAndConditionsBinding;
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ViewFlipper ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        ViewFlipper viewFlipper = this.WakelockPlusApiCompanion;
        int i5 = i3 + 87;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return viewFlipper;
    }
}
