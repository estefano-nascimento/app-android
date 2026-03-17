package br.com.xpinc.acquisition.checkout.fixedincome.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewFlipper;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView;
import br.com.xpinc.acquisition.checkout.fixedincome.R;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeConfirmationFragmentBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final AcquisitionErrorView ColorUtils;
    public final ViewFlipper ColorUtilsCompanion;
    private final ViewFlipper FlutterError;
    public final FixedIncomeConfirmationFragmentSkeletonBinding IsEnabledMessage;
    public final FixedIncomeConfirmationFragmentContentBinding IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FixedIncomeConfirmationFragmentBinding(ViewFlipper viewFlipper, FixedIncomeConfirmationFragmentContentBinding fixedIncomeConfirmationFragmentContentBinding, AcquisitionErrorView acquisitionErrorView, FixedIncomeConfirmationFragmentSkeletonBinding fixedIncomeConfirmationFragmentSkeletonBinding, ViewFlipper viewFlipper2) {
        this.FlutterError = viewFlipper;
        this.IsEnabledMessageCompanion = fixedIncomeConfirmationFragmentContentBinding;
        this.ColorUtils = acquisitionErrorView;
        this.IsEnabledMessage = fixedIncomeConfirmationFragmentSkeletonBinding;
        this.ColorUtilsCompanion = viewFlipper2;
    }

    public static FixedIncomeConfirmationFragmentBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils(layoutInflater);
            throw null;
        }
        FixedIncomeConfirmationFragmentBinding fixedIncomeConfirmationFragmentBindingColorUtils = ColorUtils(layoutInflater);
        int i3 = WakelockPlusApiCompanion + 87;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return fixedIncomeConfirmationFragmentBindingColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private static FixedIncomeConfirmationFragmentBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 47;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return ColorUtilsCompanion(layoutInflater.inflate(R.layout.FlutterError, (ViewGroup) null, false));
    }

    private static FixedIncomeConfirmationFragmentBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.WakelockPlusApi;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById != null) {
            FixedIncomeConfirmationFragmentContentBinding fixedIncomeConfirmationFragmentContentBindingIsEnabledMessage = FixedIncomeConfirmationFragmentContentBinding.IsEnabledMessage(viewFindChildViewById);
            i2 = R.id.WakelockPlusApiCompanioncodec2;
            AcquisitionErrorView acquisitionErrorView = (AcquisitionErrorView) ViewBindings.findChildViewById(view, i2);
            if (acquisitionErrorView != null) {
                int i3 = ToggleMessageCompanion + 123;
                WakelockPlusApiCompanion = i3 % 128;
                int i4 = i3 % 2;
                i2 = R.id.ICustomTabsCallbackStubProxy;
                View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i2);
                if (viewFindChildViewById2 != null) {
                    ViewFlipper viewFlipper = (ViewFlipper) view;
                    FixedIncomeConfirmationFragmentBinding fixedIncomeConfirmationFragmentBinding = new FixedIncomeConfirmationFragmentBinding(viewFlipper, fixedIncomeConfirmationFragmentContentBindingIsEnabledMessage, acquisitionErrorView, FixedIncomeConfirmationFragmentSkeletonBinding.ColorUtilsCompanion(viewFindChildViewById2), viewFlipper);
                    int i5 = ToggleMessageCompanion + 111;
                    WakelockPlusApiCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        return fixedIncomeConfirmationFragmentBinding;
                    }
                    throw null;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ViewFlipper ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        ViewFlipper viewFlipper = this.FlutterError;
        int i5 = i3 + 113;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return viewFlipper;
    }
}
