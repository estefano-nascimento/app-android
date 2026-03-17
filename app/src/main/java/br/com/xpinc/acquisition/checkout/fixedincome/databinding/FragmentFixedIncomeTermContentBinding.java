package br.com.xpinc.acquisition.checkout.fixedincome.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.acquisition.checkout.fixedincome.R;

/* JADX INFO: loaded from: classes7.dex */
public final class FragmentFixedIncomeTermContentBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final ScrollView ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final LinearLayout IsEnabledMessage;
    public final FragmentContainerView IsEnabledMessageCompanion;
    private final ConstraintLayout ToggleMessage;
    public final ViewFlipper ToggleMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i4 = Messages_gKt + 119;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 72 / 0;
        }
        return constraintLayoutColorUtils;
    }

    private FragmentFixedIncomeTermContentBinding(ConstraintLayout constraintLayout, ScrollView scrollView, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, FragmentContainerView fragmentContainerView, ViewFlipper viewFlipper) {
        this.ToggleMessage = constraintLayout;
        this.ColorUtils = scrollView;
        this.IsEnabledMessage = linearLayout;
        this.ColorUtilsCompanion = linearLayout2;
        this.FlutterError = linearLayout3;
        this.IsEnabledMessageCompanion = fragmentContainerView;
        this.ToggleMessageCompanion = viewFlipper;
    }

    public static FragmentFixedIncomeTermContentBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = R.id.FlutterError;
        ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i2);
        if (scrollView != null) {
            i2 = R.id.Messages_gKt;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
            if (linearLayout != null) {
                int i3 = Messages_gKt + 27;
                WakelockPlusApiCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                i2 = R.id.WakelockPlusApiCompanion;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                if (linearLayout2 != null) {
                    i2 = R.id.WakelockPlusApiCodec;
                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                    if (linearLayout3 != null) {
                        i2 = R.id.ArtificialStackFrames;
                        FragmentContainerView fragmentContainerView = (FragmentContainerView) ViewBindings.findChildViewById(view, i2);
                        if (fragmentContainerView != null) {
                            i2 = R.id.ICustomTabsServiceDefault;
                            ViewFlipper viewFlipper = (ViewFlipper) ViewBindings.findChildViewById(view, i2);
                            if (viewFlipper != null) {
                                FragmentFixedIncomeTermContentBinding fragmentFixedIncomeTermContentBinding = new FragmentFixedIncomeTermContentBinding((ConstraintLayout) view, scrollView, linearLayout, linearLayout2, linearLayout3, fragmentContainerView, viewFlipper);
                                int i4 = Messages_gKt + 33;
                                WakelockPlusApiCompanion = i4 % 128;
                                int i5 = i4 % 2;
                                return fragmentFixedIncomeTermContentBinding;
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ToggleMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
