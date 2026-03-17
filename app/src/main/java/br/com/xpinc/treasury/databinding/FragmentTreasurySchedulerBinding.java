package br.com.xpinc.treasury.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewFlipper;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView;
import br.com.xpinc.treasury.R;

/* JADX INFO: loaded from: classes9.dex */
public final class FragmentTreasurySchedulerBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final ViewFlipper ColorUtils;
    public final FragmentTreasurySchedulerContentBinding ColorUtilsCompanion;
    public final ViewFlipper FlutterError;
    public final AcquisitionErrorView IsEnabledMessage;
    public final FragmentTreasurySchedulerSkeletonBinding IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewFlipper viewFlipperFlutterError = FlutterError();
        int i4 = ToggleMessageCompanion + 53;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return viewFlipperFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FragmentTreasurySchedulerBinding(ViewFlipper viewFlipper, FragmentTreasurySchedulerContentBinding fragmentTreasurySchedulerContentBinding, AcquisitionErrorView acquisitionErrorView, FragmentTreasurySchedulerSkeletonBinding fragmentTreasurySchedulerSkeletonBinding, ViewFlipper viewFlipper2) {
        this.ColorUtils = viewFlipper;
        this.ColorUtilsCompanion = fragmentTreasurySchedulerContentBinding;
        this.IsEnabledMessage = acquisitionErrorView;
        this.IsEnabledMessageCompanion = fragmentTreasurySchedulerSkeletonBinding;
        this.FlutterError = viewFlipper2;
    }

    public static FragmentTreasurySchedulerBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentTreasurySchedulerBinding fragmentTreasurySchedulerBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(R.layout.FlutterError, viewGroup, false));
        int i4 = ToggleMessageCompanion + 7;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 59 / 0;
        }
        return fragmentTreasurySchedulerBindingIsEnabledMessage;
    }

    private static FragmentTreasurySchedulerBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 119;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            int i3 = R.id.IsEnabledMessage;
            View viewFindChildViewById = ViewBindings.findChildViewById(view, i3);
            if (viewFindChildViewById != null) {
                FragmentTreasurySchedulerContentBinding fragmentTreasurySchedulerContentBindingColorUtilsCompanion = FragmentTreasurySchedulerContentBinding.ColorUtilsCompanion(viewFindChildViewById);
                i3 = R.id.WakelockPlusApi;
                AcquisitionErrorView acquisitionErrorView = (AcquisitionErrorView) ViewBindings.findChildViewById(view, i3);
                if (acquisitionErrorView != null) {
                    int i4 = ToggleMessage + 119;
                    ToggleMessageCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        i3 = R.id.ICustomTabsCallbackDefault;
                        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i3);
                        if (viewFindChildViewById2 != null) {
                            ViewFlipper viewFlipper = (ViewFlipper) view;
                            FragmentTreasurySchedulerBinding fragmentTreasurySchedulerBinding = new FragmentTreasurySchedulerBinding(viewFlipper, fragmentTreasurySchedulerContentBindingColorUtilsCompanion, acquisitionErrorView, FragmentTreasurySchedulerSkeletonBinding.IsEnabledMessageCompanion(viewFindChildViewById2), viewFlipper);
                            int i5 = ToggleMessageCompanion + 23;
                            ToggleMessage = i5 % 128;
                            int i6 = i5 % 2;
                            return fragmentTreasurySchedulerBinding;
                        }
                    } else {
                        ViewBindings.findChildViewById(view, R.id.ICustomTabsCallbackDefault);
                        obj.hashCode();
                        throw null;
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        ViewBindings.findChildViewById(view, R.id.IsEnabledMessage);
        obj.hashCode();
        throw null;
    }

    public final ViewFlipper FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 47;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        ViewFlipper viewFlipper = this.ColorUtils;
        int i4 = i2 + 19;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return viewFlipper;
        }
        throw null;
    }
}
