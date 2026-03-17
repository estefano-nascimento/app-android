package br.com.xpinc.stock.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.dynamic.R;
import br.com.xpinc.stock.widget.xpviewcomponents.XPCheckboxButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewDynamicOptionsFilterStockBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    public final SomaTextView ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final XPCheckboxButton IsEnabledMessageCompanion;
    private final ConstraintLayout Messages_gKt;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 != 0) {
            int i4 = 98 / 0;
        }
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private ViewDynamicOptionsFilterStockBinding(ConstraintLayout constraintLayout, XPCheckboxButton xPCheckboxButton, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.Messages_gKt = constraintLayout;
        this.IsEnabledMessageCompanion = xPCheckboxButton;
        this.ColorUtilsCompanion = constraintLayout2;
        this.FlutterError = constraintLayout3;
        this.ColorUtils = somaTextView;
        this.IsEnabledMessage = somaTextView2;
    }

    public static ViewDynamicOptionsFilterStockBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 51;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.ToggleMessage;
            z = true;
        } else {
            i = R.layout.ToggleMessage;
            z = false;
        }
        View viewInflate = layoutInflater.inflate(i, viewGroup, z);
        viewGroup.addView(viewInflate);
        return ColorUtilsCompanion(viewInflate);
    }

    private static ViewDynamicOptionsFilterStockBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 25;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ColorUtils;
        XPCheckboxButton xPCheckboxButton = (XPCheckboxButton) ViewBindings.findChildViewById(view, i4);
        if (xPCheckboxButton != null) {
            i4 = R.id.ColorUtilsCompanion;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i4);
            if (constraintLayout != null) {
                int i5 = WakelockPlusApi + 21;
                ToggleMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) view;
                i4 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda1;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                if (somaTextView != null) {
                    int i7 = WakelockPlusApi + 123;
                    ToggleMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    i4 = R.id.WakelockPlusApiCompanioncodec2;
                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                    if (somaTextView2 != null) {
                        ViewDynamicOptionsFilterStockBinding viewDynamicOptionsFilterStockBinding = new ViewDynamicOptionsFilterStockBinding(constraintLayout2, xPCheckboxButton, constraintLayout, constraintLayout2, somaTextView, somaTextView2);
                        int i9 = WakelockPlusApi + 105;
                        ToggleMessageCompanion = i9 % 128;
                        if (i9 % 2 == 0) {
                            return viewDynamicOptionsFilterStockBinding;
                        }
                        throw null;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.Messages_gKt;
        int i5 = i3 + 43;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        throw null;
    }
}
