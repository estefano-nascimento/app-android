package br.com.xpinc.acquisition.components.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.acquisition.components.R;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes7.dex */
public final class ExpandableToolbarContentBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    public final FrameLayout ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final SomaToolbar FlutterError;
    public final LinearLayout IsEnabledMessage;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ToggleMessageCompanion + 29;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 98 / 0;
        }
        return constraintLayoutColorUtilsCompanion;
    }

    private ExpandableToolbarContentBinding(ConstraintLayout constraintLayout, FrameLayout frameLayout, ConstraintLayout constraintLayout2, LinearLayout linearLayout, SomaToolbar somaToolbar) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.ColorUtils = frameLayout;
        this.ColorUtilsCompanion = constraintLayout2;
        this.IsEnabledMessage = linearLayout;
        this.FlutterError = somaToolbar;
    }

    public static ExpandableToolbarContentBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0, viewGroup, false);
        viewGroup.addView(viewInflate);
        ExpandableToolbarContentBinding expandableToolbarContentBindingFlutterError = FlutterError(viewInflate);
        int i4 = ToggleMessageCompanion + 97;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 43 / 0;
        }
        return expandableToolbarContentBindingFlutterError;
    }

    private static ExpandableToolbarContentBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i3 = R.id.ColorUtilsCompanion;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i3);
        if (frameLayout != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i3 = R.id.ToggleMessageCompanion;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i3);
            if (linearLayout != null) {
                int i4 = ToggleMessageCompanion + 45;
                WakelockPlusApi = i4 % 128;
                int i5 = i4 % 2;
                i3 = R.id._CREATION;
                SomaToolbar somaToolbar = (SomaToolbar) ViewBindings.findChildViewById(view, i3);
                if (somaToolbar != null) {
                    ExpandableToolbarContentBinding expandableToolbarContentBinding = new ExpandableToolbarContentBinding(constraintLayout, frameLayout, constraintLayout, linearLayout, somaToolbar);
                    int i6 = ToggleMessageCompanion + 99;
                    WakelockPlusApi = i6 % 128;
                    int i7 = i6 % 2;
                    return expandableToolbarContentBinding;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    private ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessageCompanion;
        }
        throw null;
    }
}
