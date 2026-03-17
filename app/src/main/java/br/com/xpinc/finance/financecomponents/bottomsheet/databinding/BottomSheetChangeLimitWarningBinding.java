package br.com.xpinc.finance.financecomponents.bottomsheet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.financecomponents.bottomsheet.R;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BottomSheetChangeLimitWarningBinding extends ViewDataBinding {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;
    public final ImageView ColorUtils;
    public final SomaLoadingButton ColorUtilsCompanion;
    public final SomaLoadingButton FlutterError;
    public final ImageView IsEnabledMessage;
    public final LinearLayout IsEnabledMessageCompanion;
    public final SomaTextView ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApiCompanion;

    protected BottomSheetChangeLimitWarningBinding(Object obj, View view, LinearLayout linearLayout, ImageView imageView, ImageView imageView2, SomaLoadingButton somaLoadingButton, SomaLoadingButton somaLoadingButton2, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = linearLayout;
        this.IsEnabledMessage = imageView;
        this.ColorUtils = imageView2;
        this.FlutterError = somaLoadingButton;
        this.ColorUtilsCompanion = somaLoadingButton2;
        this.WakelockPlusApiCompanion = somaTextView;
        this.ToggleMessageCompanion = somaTextView2;
    }

    public static BottomSheetChangeLimitWarningBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        BottomSheetChangeLimitWarningBinding bottomSheetChangeLimitWarningBindingFlutterError = FlutterError(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
        int i4 = Messages_gKt + 119;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return bottomSheetChangeLimitWarningBindingFlutterError;
    }

    @Deprecated
    private static BottomSheetChangeLimitWarningBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        WakelockPlusApi = i2 % 128;
        BottomSheetChangeLimitWarningBinding bottomSheetChangeLimitWarningBinding = (BottomSheetChangeLimitWarningBinding) ViewDataBinding.inflateInternal(layoutInflater, i2 % 2 != 0 ? R.layout.ColorUtils : R.layout.ColorUtils, viewGroup, false, obj);
        int i3 = Messages_gKt + 37;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return bottomSheetChangeLimitWarningBinding;
    }
}
