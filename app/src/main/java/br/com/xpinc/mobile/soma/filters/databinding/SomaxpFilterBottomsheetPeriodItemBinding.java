package br.com.xpinc.mobile.soma.filters.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.filters.R;
import com.google.android.material.chip.ChipGroup;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaxpFilterBottomsheetPeriodItemBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    public final SomaEditText ColorUtils;
    public final SomaEditText ColorUtilsCompanion;
    public final SomaInputLayout FlutterError;
    public final ChipGroup IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    private final ConstraintLayout ToggleMessageCompanion;
    public final SomaInputLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 41;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = WakelockPlusApi + 89;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayoutColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SomaxpFilterBottomsheetPeriodItemBinding(ConstraintLayout constraintLayout, ChipGroup chipGroup, ConstraintLayout constraintLayout2, SomaEditText somaEditText, SomaEditText somaEditText2, SomaInputLayout somaInputLayout, SomaInputLayout somaInputLayout2, SomaTextView somaTextView) {
        this.ToggleMessageCompanion = constraintLayout;
        this.IsEnabledMessage = chipGroup;
        this.IsEnabledMessageCompanion = constraintLayout2;
        this.ColorUtils = somaEditText;
        this.ColorUtilsCompanion = somaEditText2;
        this.FlutterError = somaInputLayout;
        this.WakelockPlusApiCompanion = somaInputLayout2;
        this.Messages_gKt = somaTextView;
    }

    public static SomaxpFilterBottomsheetPeriodItemBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = R.id.ColorUtils;
        ChipGroup chipGroup = (ChipGroup) ViewBindings.findChildViewById(view, i2);
        if (chipGroup != null) {
            int i3 = ToggleMessage + 51;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 != 0) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i2 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda1;
                SomaEditText somaEditText = (SomaEditText) ViewBindings.findChildViewById(view, i2);
                if (somaEditText != null) {
                    i2 = R.id.WakelockPlusApiCompanioncodec2;
                    SomaEditText somaEditText2 = (SomaEditText) ViewBindings.findChildViewById(view, i2);
                    if (somaEditText2 != null) {
                        i2 = R.id.ICustomTabsCallback;
                        SomaInputLayout somaInputLayout = (SomaInputLayout) ViewBindings.findChildViewById(view, i2);
                        if (somaInputLayout != null) {
                            i2 = R.id.ICustomTabsCallbackDefault;
                            SomaInputLayout somaInputLayout2 = (SomaInputLayout) ViewBindings.findChildViewById(view, i2);
                            if (somaInputLayout2 != null) {
                                int i4 = WakelockPlusApi + 103;
                                ToggleMessage = i4 % 128;
                                int i5 = i4 % 2;
                                i2 = R.id.ICustomTabsService;
                                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                                if (somaTextView != null) {
                                    return new SomaxpFilterBottomsheetPeriodItemBinding(constraintLayout, chipGroup, constraintLayout, somaEditText, somaEditText2, somaInputLayout, somaInputLayout2, somaTextView);
                                }
                            }
                        }
                    }
                }
            } else {
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ToggleMessageCompanion;
        }
        throw null;
    }
}
