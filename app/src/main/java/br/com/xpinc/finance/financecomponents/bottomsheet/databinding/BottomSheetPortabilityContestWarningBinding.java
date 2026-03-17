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
public abstract class BottomSheetPortabilityContestWarningBinding extends ViewDataBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final ImageView ColorUtils;
    public final SomaLoadingButton ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final LinearLayout IsEnabledMessageCompanion;
    public final SomaLoadingButton WakelockPlusApi;

    protected BottomSheetPortabilityContestWarningBinding(Object obj, View view, SomaLoadingButton somaLoadingButton, LinearLayout linearLayout, ImageView imageView, SomaTextView somaTextView, SomaTextView somaTextView2, SomaLoadingButton somaLoadingButton2) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = somaLoadingButton;
        this.IsEnabledMessageCompanion = linearLayout;
        this.ColorUtils = imageView;
        this.FlutterError = somaTextView;
        this.IsEnabledMessage = somaTextView2;
        this.WakelockPlusApi = somaLoadingButton2;
    }

    public static BottomSheetPortabilityContestWarningBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 97;
        WakelockPlusApiCompanion = i2 % 128;
        return i2 % 2 == 0 ? IsEnabledMessage(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent()) : IsEnabledMessage(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    private static BottomSheetPortabilityContestWarningBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return (BottomSheetPortabilityContestWarningBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.IsEnabledMessage, viewGroup, false, obj);
    }
}
