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
public final class TreasuryConfirmationFragmentBinding implements ViewBinding {
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    public final ViewFlipper ColorUtils;
    public final TreasuryConfirmationFragmentSkeletonBinding ColorUtilsCompanion;
    public final TreasuryConfirmationFragmentContentBinding FlutterError;
    private final ViewFlipper IsEnabledMessage;
    public final AcquisitionErrorView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ViewFlipper viewFlipperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = WakelockPlusApi + 63;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return viewFlipperIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private TreasuryConfirmationFragmentBinding(ViewFlipper viewFlipper, TreasuryConfirmationFragmentContentBinding treasuryConfirmationFragmentContentBinding, AcquisitionErrorView acquisitionErrorView, TreasuryConfirmationFragmentSkeletonBinding treasuryConfirmationFragmentSkeletonBinding, ViewFlipper viewFlipper2) {
        this.IsEnabledMessage = viewFlipper;
        this.FlutterError = treasuryConfirmationFragmentContentBinding;
        this.IsEnabledMessageCompanion = acquisitionErrorView;
        this.ColorUtilsCompanion = treasuryConfirmationFragmentSkeletonBinding;
        this.ColorUtils = viewFlipper2;
    }

    public static TreasuryConfirmationFragmentBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        TreasuryConfirmationFragmentBinding treasuryConfirmationFragmentBindingColorUtils = ColorUtils(layoutInflater);
        if (i3 == 0) {
            int i4 = 67 / 0;
        }
        return treasuryConfirmationFragmentBindingColorUtils;
    }

    private static TreasuryConfirmationFragmentBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        TreasuryConfirmationFragmentBinding treasuryConfirmationFragmentBindingFlutterError = FlutterError(layoutInflater.inflate(R.layout.IsEnabledMessage, (ViewGroup) null, false));
        int i4 = WakelockPlusApi + 49;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 54 / 0;
        }
        return treasuryConfirmationFragmentBindingFlutterError;
    }

    private static TreasuryConfirmationFragmentBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IsEnabledMessage;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i4);
        if (viewFindChildViewById != null) {
            TreasuryConfirmationFragmentContentBinding treasuryConfirmationFragmentContentBindingIsEnabledMessage = TreasuryConfirmationFragmentContentBinding.IsEnabledMessage(viewFindChildViewById);
            i4 = R.id.WakelockPlusApi;
            AcquisitionErrorView acquisitionErrorView = (AcquisitionErrorView) ViewBindings.findChildViewById(view, i4);
            if (acquisitionErrorView != null) {
                int i5 = WakelockPlusApi + 67;
                WakelockPlusApiCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    i4 = R.id.ICustomTabsCallbackDefault;
                    View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i4);
                    if (viewFindChildViewById2 != null) {
                        ViewFlipper viewFlipper = (ViewFlipper) view;
                        return new TreasuryConfirmationFragmentBinding(viewFlipper, treasuryConfirmationFragmentContentBindingIsEnabledMessage, acquisitionErrorView, TreasuryConfirmationFragmentSkeletonBinding.IsEnabledMessageCompanion(viewFindChildViewById2), viewFlipper);
                    }
                } else {
                    ViewBindings.findChildViewById(view, R.id.ICustomTabsCallbackDefault);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ViewFlipper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 51;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        ViewFlipper viewFlipper = this.IsEnabledMessage;
        int i5 = i2 + 27;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return viewFlipper;
        }
        throw null;
    }
}
