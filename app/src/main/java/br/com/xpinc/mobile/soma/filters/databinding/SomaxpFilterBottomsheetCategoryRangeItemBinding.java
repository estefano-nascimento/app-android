package br.com.xpinc.mobile.soma.filters.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.filters.R;
import com.xpinc.soma.progress.SomaSlider;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaxpFilterBottomsheetCategoryRangeItemBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    private final LinearLayout IsEnabledMessage;
    public final SomaSlider IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutIsEnabledMessage = IsEnabledMessage();
        if (i3 == 0) {
            int i4 = 59 / 0;
        }
        return linearLayoutIsEnabledMessage;
    }

    private SomaxpFilterBottomsheetCategoryRangeItemBinding(LinearLayout linearLayout, SomaSlider somaSlider, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3) {
        this.IsEnabledMessage = linearLayout;
        this.IsEnabledMessageCompanion = somaSlider;
        this.ColorUtils = somaTextView;
        this.ColorUtilsCompanion = somaTextView2;
        this.FlutterError = somaTextView3;
    }

    public static SomaxpFilterBottomsheetCategoryRangeItemBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 35;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ToggleMessageCompanion;
        SomaSlider somaSlider = (SomaSlider) ViewBindings.findChildViewById(view, i4);
        if (somaSlider != null) {
            i4 = R.id._CREATION;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
            if (somaTextView != null) {
                int i5 = ToggleMessage + 37;
                WakelockPlusApi = i5 % 128;
                int i6 = i5 % 2;
                i4 = R.id.ICustomTabsCallbackStub;
                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                if (somaTextView2 != null) {
                    i4 = R.id.ICustomTabsService;
                    SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                    if (somaTextView3 != null) {
                        return new SomaxpFilterBottomsheetCategoryRangeItemBinding((LinearLayout) view, somaSlider, somaTextView, somaTextView2, somaTextView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private LinearLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 85;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        LinearLayout linearLayout = this.IsEnabledMessage;
        int i5 = i2 + 19;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 90 / 0;
        }
        return linearLayout;
    }
}
