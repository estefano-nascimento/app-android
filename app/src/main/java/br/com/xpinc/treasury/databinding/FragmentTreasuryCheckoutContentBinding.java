package br.com.xpinc.treasury.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.treasury.R;

/* JADX INFO: loaded from: classes9.dex */
public final class FragmentTreasuryCheckoutContentBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApi = 1;
    public final LinearLayout ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    private final CoordinatorLayout FlutterError;
    public final LinearLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        CoordinatorLayout coordinatorLayoutFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 27;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return coordinatorLayoutFlutterError;
    }

    private FragmentTreasuryCheckoutContentBinding(CoordinatorLayout coordinatorLayout, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3) {
        this.FlutterError = coordinatorLayout;
        this.ColorUtils = linearLayout;
        this.ColorUtilsCompanion = linearLayout2;
        this.IsEnabledMessageCompanion = linearLayout3;
    }

    public static FragmentTreasuryCheckoutContentBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ToggleMessage;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i4);
        if (linearLayout != null) {
            i4 = R.id.WakelockPlusApiCompanioncodec2;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i4);
            if (linearLayout2 != null) {
                i4 = R.id._CREATION;
                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i4);
                if (linearLayout3 != null) {
                    FragmentTreasuryCheckoutContentBinding fragmentTreasuryCheckoutContentBinding = new FragmentTreasuryCheckoutContentBinding((CoordinatorLayout) view, linearLayout, linearLayout2, linearLayout3);
                    int i5 = IsEnabledMessage + 107;
                    WakelockPlusApi = i5 % 128;
                    int i6 = i5 % 2;
                    return fragmentTreasuryCheckoutContentBinding;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private CoordinatorLayout FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
