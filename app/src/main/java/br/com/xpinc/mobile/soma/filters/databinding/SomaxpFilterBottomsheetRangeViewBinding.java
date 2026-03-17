package br.com.xpinc.mobile.soma.filters.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.filters.R;
import com.xpinc.soma.progress.SomaSlider;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaxpFilterBottomsheetRangeViewBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessageCompanion = 1;
    public final SomaTextView ColorUtils;
    private final ConstraintLayout ColorUtilsCompanion;
    public final SomaSlider FlutterError;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private SomaxpFilterBottomsheetRangeViewBinding(ConstraintLayout constraintLayout, SomaSlider somaSlider, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.ColorUtilsCompanion = constraintLayout;
        this.FlutterError = somaSlider;
        this.ColorUtils = somaTextView;
        this.IsEnabledMessageCompanion = somaTextView2;
    }

    public static SomaxpFilterBottomsheetRangeViewBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            int i3 = R.id.ToggleMessageCompanion;
            SomaSlider somaSlider = (SomaSlider) ViewBindings.findChildViewById(view, i3);
            if (somaSlider != null) {
                i3 = R.id._CREATION;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                if (somaTextView != null) {
                    int i4 = ToggleMessageCompanion + 45;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    i3 = R.id.ICustomTabsCallbackStub;
                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                    if (somaTextView2 != null) {
                        SomaxpFilterBottomsheetRangeViewBinding somaxpFilterBottomsheetRangeViewBinding = new SomaxpFilterBottomsheetRangeViewBinding((ConstraintLayout) view, somaSlider, somaTextView, somaTextView2);
                        int i6 = ToggleMessageCompanion + 119;
                        IsEnabledMessage = i6 % 128;
                        if (i6 % 2 == 0) {
                            return somaxpFilterBottomsheetRangeViewBinding;
                        }
                        obj.hashCode();
                        throw null;
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        throw null;
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 99;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        int i5 = i2 + 71;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
