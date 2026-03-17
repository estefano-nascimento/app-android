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
public final class FragmentFixedIncomeSuccessBinding implements ViewBinding {
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    public final AcquisitionErrorView ColorUtils;
    public final FragmentFixedIncomeSuccessSkeletonBinding ColorUtilsCompanion;
    public final ViewFlipper FlutterError;
    public final FragmentFixedIncomeSuccessContentBinding IsEnabledMessage;
    private final ViewFlipper IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 105;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private FragmentFixedIncomeSuccessBinding(ViewFlipper viewFlipper, FragmentFixedIncomeSuccessContentBinding fragmentFixedIncomeSuccessContentBinding, AcquisitionErrorView acquisitionErrorView, FragmentFixedIncomeSuccessSkeletonBinding fragmentFixedIncomeSuccessSkeletonBinding, ViewFlipper viewFlipper2) {
        this.IsEnabledMessageCompanion = viewFlipper;
        this.IsEnabledMessage = fragmentFixedIncomeSuccessContentBinding;
        this.ColorUtils = acquisitionErrorView;
        this.ColorUtilsCompanion = fragmentFixedIncomeSuccessSkeletonBinding;
        this.FlutterError = viewFlipper2;
    }

    public static FragmentFixedIncomeSuccessBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FragmentFixedIncomeSuccessBinding fragmentFixedIncomeSuccessBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false));
        int i4 = WakelockPlusApiCompanion + 45;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return fragmentFixedIncomeSuccessBindingColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static FragmentFixedIncomeSuccessBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = R.id.ToggleMessageCompanion;
            View viewFindChildViewById = ViewBindings.findChildViewById(view, i3);
            if (viewFindChildViewById != null) {
                FragmentFixedIncomeSuccessContentBinding fragmentFixedIncomeSuccessContentBindingIsEnabledMessage = FragmentFixedIncomeSuccessContentBinding.IsEnabledMessage(viewFindChildViewById);
                i3 = R.id.WakelockPlusApiCompanioncodec2;
                AcquisitionErrorView acquisitionErrorView = (AcquisitionErrorView) ViewBindings.findChildViewById(view, i3);
                if (acquisitionErrorView != null) {
                    int i4 = WakelockPlusApiCompanion + 85;
                    WakelockPlusApi = i4 % 128;
                    int i5 = i4 % 2;
                    i3 = R.id.ICustomTabsService;
                    View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i3);
                    if (viewFindChildViewById2 != null) {
                        ViewFlipper viewFlipper = (ViewFlipper) view;
                        return new FragmentFixedIncomeSuccessBinding(viewFlipper, fragmentFixedIncomeSuccessContentBindingIsEnabledMessage, acquisitionErrorView, FragmentFixedIncomeSuccessSkeletonBinding.ColorUtils(viewFindChildViewById2), viewFlipper);
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        ViewBindings.findChildViewById(view, R.id.ToggleMessageCompanion);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ViewFlipper ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 51;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        ViewFlipper viewFlipper = this.IsEnabledMessageCompanion;
        int i5 = i2 + 33;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return viewFlipper;
        }
        throw null;
    }
}
