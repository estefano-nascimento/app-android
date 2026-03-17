package br.com.xpinc.treasury.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.acquisition.components.toolbar.AcquisitionSuccessToolbarView;
import br.com.xpinc.treasury.R;

/* JADX INFO: loaded from: classes9.dex */
public final class FragmentTreasurySummaryContentBinding implements ViewBinding {
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    private final ConstraintLayout ColorUtils;
    public final AcquisitionSuccessToolbarView ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final LinearLayout IsEnabledMessage;
    public final ScrollView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = WakelockPlusApiCompanion + 25;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private FragmentTreasurySummaryContentBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, LinearLayout linearLayout2, ScrollView scrollView, AcquisitionSuccessToolbarView acquisitionSuccessToolbarView) {
        this.ColorUtils = constraintLayout;
        this.IsEnabledMessage = linearLayout;
        this.FlutterError = linearLayout2;
        this.IsEnabledMessageCompanion = scrollView;
        this.ColorUtilsCompanion = acquisitionSuccessToolbarView;
    }

    public static FragmentTreasurySummaryContentBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = R.id.ToggleMessage;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i3);
            if (linearLayout != null) {
                i3 = R.id.WakelockPlusApiCompanioncodec2;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i3);
                if (linearLayout2 != null) {
                    i3 = R.id._BOUNDARY;
                    ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i3);
                    if (scrollView != null) {
                        i3 = R.id.ICustomTabsCallbackStubProxy;
                        AcquisitionSuccessToolbarView acquisitionSuccessToolbarView = (AcquisitionSuccessToolbarView) ViewBindings.findChildViewById(view, i3);
                        if (acquisitionSuccessToolbarView != null) {
                            FragmentTreasurySummaryContentBinding fragmentTreasurySummaryContentBinding = new FragmentTreasurySummaryContentBinding((ConstraintLayout) view, linearLayout, linearLayout2, scrollView, acquisitionSuccessToolbarView);
                            int i4 = WakelockPlusApiCompanion + 117;
                            WakelockPlusApi = i4 % 128;
                            int i5 = i4 % 2;
                            return fragmentTreasurySummaryContentBinding;
                        }
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        throw null;
    }

    private ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.ColorUtils;
        int i5 = i3 + 65;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
