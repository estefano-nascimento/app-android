package br.com.xpinc.acquisition.checkout.fixedincome.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.acquisition.checkout.fixedincome.R;
import br.com.xpinc.acquisition.components.toolbar.AcquisitionSuccessToolbarView;

/* JADX INFO: loaded from: classes7.dex */
public final class FragmentFixedIncomeSuccessContentBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;
    public final ScrollView ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    private final ConstraintLayout IsEnabledMessage;
    public final AcquisitionSuccessToolbarView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i4 = Messages_gKt + 5;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtils;
    }

    private FragmentFixedIncomeSuccessContentBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, LinearLayout linearLayout2, ScrollView scrollView, AcquisitionSuccessToolbarView acquisitionSuccessToolbarView) {
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtilsCompanion = linearLayout;
        this.FlutterError = linearLayout2;
        this.ColorUtils = scrollView;
        this.IsEnabledMessageCompanion = acquisitionSuccessToolbarView;
    }

    public static FragmentFixedIncomeSuccessContentBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = R.id.ToggleMessageCompanion;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
        if (linearLayout != null) {
            i2 = R.id.WakelockPlusApiCodec;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
            if (linearLayout2 != null) {
                int i3 = WakelockPlusApi + 5;
                Messages_gKt = i3 % 128;
                int i4 = i3 % 2;
                i2 = R.id._BOUNDARY;
                ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i2);
                if (scrollView != null) {
                    i2 = R.id.ICustomTabsCallback_Parcel;
                    AcquisitionSuccessToolbarView acquisitionSuccessToolbarView = (AcquisitionSuccessToolbarView) ViewBindings.findChildViewById(view, i2);
                    if (acquisitionSuccessToolbarView != null) {
                        FragmentFixedIncomeSuccessContentBinding fragmentFixedIncomeSuccessContentBinding = new FragmentFixedIncomeSuccessContentBinding((ConstraintLayout) view, linearLayout, linearLayout2, scrollView, acquisitionSuccessToolbarView);
                        int i5 = WakelockPlusApi + 33;
                        Messages_gKt = i5 % 128;
                        if (i5 % 2 == 0) {
                            return fragmentFixedIncomeSuccessContentBinding;
                        }
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 37;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessage;
        if (i3 == 0) {
            int i4 = 32 / 0;
        }
        return constraintLayout;
    }
}
