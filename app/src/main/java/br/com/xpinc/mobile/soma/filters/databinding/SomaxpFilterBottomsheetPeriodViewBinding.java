package br.com.xpinc.mobile.soma.filters.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.filters.R;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.toggles.SomaRadioButton;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaxpFilterBottomsheetPeriodViewBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;
    public final SomaInputLayout ColorUtils;
    public final SomaRadioButton ColorUtilsCompanion;
    public final SomaEditText FlutterError;
    public final SomaEditText IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;
    private final ConstraintLayout Messages_gKt;
    public final SomaInputLayout WakelockPlusApi;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 103;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ToggleMessageCompanion + 67;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private SomaxpFilterBottomsheetPeriodViewBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, SomaRadioButton somaRadioButton, SomaEditText somaEditText, SomaEditText somaEditText2, SomaInputLayout somaInputLayout, SomaInputLayout somaInputLayout2) {
        this.Messages_gKt = constraintLayout;
        this.IsEnabledMessageCompanion = constraintLayout2;
        this.ColorUtilsCompanion = somaRadioButton;
        this.FlutterError = somaEditText;
        this.IsEnabledMessage = somaEditText2;
        this.ColorUtils = somaInputLayout;
        this.WakelockPlusApi = somaInputLayout2;
    }

    public static SomaxpFilterBottomsheetPeriodViewBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i2 = R.id.WakelockPlusApiCompanion;
        SomaRadioButton somaRadioButton = (SomaRadioButton) ViewBindings.findChildViewById(view, i2);
        if (somaRadioButton != null) {
            i2 = R.id.WakelockPlusApiCodec;
            SomaEditText somaEditText = (SomaEditText) ViewBindings.findChildViewById(view, i2);
            if (somaEditText != null) {
                i2 = R.id.ArtificialStackFrames;
                SomaEditText somaEditText2 = (SomaEditText) ViewBindings.findChildViewById(view, i2);
                if (somaEditText2 != null) {
                    int i3 = ToggleMessageCompanion + 7;
                    WakelockPlusApiCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    i2 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    SomaInputLayout somaInputLayout = (SomaInputLayout) ViewBindings.findChildViewById(view, i2);
                    if (somaInputLayout != null) {
                        i2 = R.id._BOUNDARY;
                        SomaInputLayout somaInputLayout2 = (SomaInputLayout) ViewBindings.findChildViewById(view, i2);
                        if (somaInputLayout2 != null) {
                            SomaxpFilterBottomsheetPeriodViewBinding somaxpFilterBottomsheetPeriodViewBinding = new SomaxpFilterBottomsheetPeriodViewBinding(constraintLayout, constraintLayout, somaRadioButton, somaEditText, somaEditText2, somaInputLayout, somaInputLayout2);
                            int i4 = ToggleMessageCompanion + 125;
                            WakelockPlusApiCompanion = i4 % 128;
                            int i5 = i4 % 2;
                            return somaxpFilterBottomsheetPeriodViewBinding;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 31;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.Messages_gKt;
        }
        throw null;
    }
}
