package br.com.xpinc.acquisition.checkout.fixedincome.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView;
import br.com.xpinc.acquisition.checkout.fixedincome.R;

/* JADX INFO: loaded from: classes7.dex */
public final class FragmentFixedIncomeBuyCheckoutBinding implements ViewBinding {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    public final AcquisitionErrorView ColorUtils;
    public final ViewFlipper ColorUtilsCompanion;
    public final FragmentFixedIncomeCheckoutContentBinding FlutterError;
    public final FragmentFixedIncomeCheckoutSkeletonBinding IsEnabledMessage;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 37;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i3 = WakelockPlusApi + 25;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return constraintLayoutColorUtils;
    }

    private FragmentFixedIncomeBuyCheckoutBinding(ConstraintLayout constraintLayout, FragmentFixedIncomeCheckoutContentBinding fragmentFixedIncomeCheckoutContentBinding, AcquisitionErrorView acquisitionErrorView, FragmentFixedIncomeCheckoutSkeletonBinding fragmentFixedIncomeCheckoutSkeletonBinding, ViewFlipper viewFlipper) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.FlutterError = fragmentFixedIncomeCheckoutContentBinding;
        this.ColorUtils = acquisitionErrorView;
        this.IsEnabledMessage = fragmentFixedIncomeCheckoutSkeletonBinding;
        this.ColorUtilsCompanion = viewFlipper;
    }

    public static FragmentFixedIncomeBuyCheckoutBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 23;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FragmentFixedIncomeBuyCheckoutBinding fragmentFixedIncomeBuyCheckoutBindingIsEnabledMessage = IsEnabledMessage(layoutInflater);
        if (i3 == 0) {
            int i4 = 66 / 0;
        }
        int i5 = ToggleMessage + 43;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return fragmentFixedIncomeBuyCheckoutBindingIsEnabledMessage;
        }
        throw null;
    }

    private static FragmentFixedIncomeBuyCheckoutBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        ToggleMessage = i2 % 128;
        return IsEnabledMessageCompanion(layoutInflater.inflate(i2 % 2 == 0 ? R.layout.IsEnabledMessage : R.layout.IsEnabledMessage, (ViewGroup) null, false));
    }

    private static FragmentFixedIncomeBuyCheckoutBinding IsEnabledMessageCompanion(View view) {
        View viewFindChildViewById;
        int i = 2 % 2;
        int i2 = R.id.ToggleMessageCompanion;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById2 != null) {
            int i3 = WakelockPlusApi + 115;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            FragmentFixedIncomeCheckoutContentBinding fragmentFixedIncomeCheckoutContentBindingFlutterError = FragmentFixedIncomeCheckoutContentBinding.FlutterError(viewFindChildViewById2);
            i2 = R.id.WakelockPlusApiCompanioncodec2;
            AcquisitionErrorView acquisitionErrorView = (AcquisitionErrorView) ViewBindings.findChildViewById(view, i2);
            if (acquisitionErrorView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.ICustomTabsService))) != null) {
                FragmentFixedIncomeCheckoutSkeletonBinding fragmentFixedIncomeCheckoutSkeletonBindingIsEnabledMessageCompanion = FragmentFixedIncomeCheckoutSkeletonBinding.IsEnabledMessageCompanion(viewFindChildViewById);
                i2 = R.id.ICustomTabsServiceStub;
                ViewFlipper viewFlipper = (ViewFlipper) ViewBindings.findChildViewById(view, i2);
                if (viewFlipper != null) {
                    FragmentFixedIncomeBuyCheckoutBinding fragmentFixedIncomeBuyCheckoutBinding = new FragmentFixedIncomeBuyCheckoutBinding((ConstraintLayout) view, fragmentFixedIncomeCheckoutContentBindingFlutterError, acquisitionErrorView, fragmentFixedIncomeCheckoutSkeletonBindingIsEnabledMessageCompanion, viewFlipper);
                    int i5 = ToggleMessage + 95;
                    WakelockPlusApi = i5 % 128;
                    int i6 = i5 % 2;
                    return fragmentFixedIncomeBuyCheckoutBinding;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 27;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
