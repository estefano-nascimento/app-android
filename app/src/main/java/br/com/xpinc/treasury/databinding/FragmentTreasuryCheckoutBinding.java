package br.com.xpinc.treasury.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView;
import br.com.xpinc.treasury.R;

/* JADX INFO: loaded from: classes9.dex */
public final class FragmentTreasuryCheckoutBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    public final FragmentTreasuryCheckoutSkeletonBinding ColorUtils;
    public final FragmentTreasuryCheckoutContentBinding ColorUtilsCompanion;
    private final ConstraintLayout FlutterError;
    public final ViewFlipper IsEnabledMessage;
    public final AcquisitionErrorView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 79;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i3 = WakelockPlusApi + 69;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return constraintLayoutFlutterError;
    }

    private FragmentTreasuryCheckoutBinding(ConstraintLayout constraintLayout, FragmentTreasuryCheckoutContentBinding fragmentTreasuryCheckoutContentBinding, AcquisitionErrorView acquisitionErrorView, FragmentTreasuryCheckoutSkeletonBinding fragmentTreasuryCheckoutSkeletonBinding, ViewFlipper viewFlipper) {
        this.FlutterError = constraintLayout;
        this.ColorUtilsCompanion = fragmentTreasuryCheckoutContentBinding;
        this.IsEnabledMessageCompanion = acquisitionErrorView;
        this.ColorUtils = fragmentTreasuryCheckoutSkeletonBinding;
        this.IsEnabledMessage = viewFlipper;
    }

    public static FragmentTreasuryCheckoutBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FragmentTreasuryCheckoutBinding fragmentTreasuryCheckoutBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater);
        int i4 = ToggleMessage + 47;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return fragmentTreasuryCheckoutBindingColorUtilsCompanion;
    }

    private static FragmentTreasuryCheckoutBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 29;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.IsEnabledMessageCompanion;
            z = true;
        } else {
            i = R.layout.IsEnabledMessageCompanion;
            z = false;
        }
        return ColorUtils(layoutInflater.inflate(i, (ViewGroup) null, z));
    }

    private static FragmentTreasuryCheckoutBinding ColorUtils(View view) {
        View viewFindChildViewById;
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = R.id.ToggleMessage;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i3);
            if (viewFindChildViewById2 != null) {
                int i4 = ToggleMessage + 41;
                WakelockPlusApi = i4 % 128;
                int i5 = i4 % 2;
                FragmentTreasuryCheckoutContentBinding fragmentTreasuryCheckoutContentBindingFlutterError = FragmentTreasuryCheckoutContentBinding.FlutterError(viewFindChildViewById2);
                i3 = R.id.WakelockPlusApi;
                AcquisitionErrorView acquisitionErrorView = (AcquisitionErrorView) ViewBindings.findChildViewById(view, i3);
                if (acquisitionErrorView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i3 = R.id.CoroutineDebuggingKt))) != null) {
                    FragmentTreasuryCheckoutSkeletonBinding fragmentTreasuryCheckoutSkeletonBindingColorUtilsCompanion = FragmentTreasuryCheckoutSkeletonBinding.ColorUtilsCompanion(viewFindChildViewById);
                    i3 = R.id.ICustomTabsService_Parcel;
                    ViewFlipper viewFlipper = (ViewFlipper) ViewBindings.findChildViewById(view, i3);
                    if (viewFlipper != null) {
                        FragmentTreasuryCheckoutBinding fragmentTreasuryCheckoutBinding = new FragmentTreasuryCheckoutBinding((ConstraintLayout) view, fragmentTreasuryCheckoutContentBindingFlutterError, acquisitionErrorView, fragmentTreasuryCheckoutSkeletonBindingColorUtilsCompanion, viewFlipper);
                        int i6 = ToggleMessage + 47;
                        WakelockPlusApi = i6 % 128;
                        int i7 = i6 % 2;
                        return fragmentTreasuryCheckoutBinding;
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        ViewBindings.findChildViewById(view, R.id.ToggleMessage);
        throw null;
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 93;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.FlutterError;
        int i5 = i3 + 37;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
