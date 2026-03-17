package br.com.xpinc.mobile.soma.toggle.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.toggle.R;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpCheckboxTermsConditionsBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SomaTextView ColorUtils;
    public final LinkText ColorUtilsCompanion;
    public final SomaCheckBox IsEnabledMessage;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApiCompanion + 83;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessage;
    }

    private ViewSomaXpCheckboxTermsConditionsBinding(ConstraintLayout constraintLayout, SomaCheckBox somaCheckBox, LinkText linkText, SomaTextView somaTextView) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.IsEnabledMessage = somaCheckBox;
        this.ColorUtilsCompanion = linkText;
        this.ColorUtils = somaTextView;
    }

    public static ViewSomaXpCheckboxTermsConditionsBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        WakelockPlusApiCompanion = i2 % 128;
        View viewInflate = i2 % 2 == 0 ? layoutInflater.inflate(R.layout.ColorUtils, viewGroup, false) : layoutInflater.inflate(R.layout.ColorUtils, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewSomaXpCheckboxTermsConditionsBinding viewSomaXpCheckboxTermsConditionsBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewInflate);
        int i3 = WakelockPlusApiCompanion + 35;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return viewSomaXpCheckboxTermsConditionsBindingIsEnabledMessageCompanion;
    }

    private static ViewSomaXpCheckboxTermsConditionsBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.FlutterError;
        SomaCheckBox somaCheckBox = (SomaCheckBox) ViewBindings.findChildViewById(view, i4);
        if (somaCheckBox != null) {
            int i5 = FlutterError + 121;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            i4 = R.id.ColorUtilsCompanion;
            LinkText linkText = (LinkText) ViewBindings.findChildViewById(view, i4);
            if (linkText != null) {
                int i7 = WakelockPlusApiCompanion + 81;
                FlutterError = i7 % 128;
                if (i7 % 2 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                i4 = R.id.IsEnabledMessageCompanion;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                if (somaTextView != null) {
                    ViewSomaXpCheckboxTermsConditionsBinding viewSomaXpCheckboxTermsConditionsBinding = new ViewSomaXpCheckboxTermsConditionsBinding((ConstraintLayout) view, somaCheckBox, linkText, somaTextView);
                    int i8 = WakelockPlusApiCompanion + 39;
                    FlutterError = i8 % 128;
                    int i9 = i8 % 2;
                    return viewSomaXpCheckboxTermsConditionsBinding;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 3;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return constraintLayout;
        }
        throw null;
    }
}
