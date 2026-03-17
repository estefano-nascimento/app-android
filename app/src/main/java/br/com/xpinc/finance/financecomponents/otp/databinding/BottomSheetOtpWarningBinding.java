package br.com.xpinc.finance.financecomponents.otp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.financecomponents.otp.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BottomSheetOtpWarningBinding extends ViewDataBinding {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    public final SomaButton ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final ImageView IsEnabledMessage;
    public final ProgressBar IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaTextView WakelockPlusApiCompanion;

    protected BottomSheetOtpWarningBinding(Object obj, View view, ImageView imageView, ImageView imageView2, ProgressBar progressBar, SomaButton somaButton, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3) {
        super(obj, view, 0);
        this.IsEnabledMessage = imageView;
        this.ColorUtilsCompanion = imageView2;
        this.IsEnabledMessageCompanion = progressBar;
        this.ColorUtils = somaButton;
        this.FlutterError = somaTextView;
        this.Messages_gKt = somaTextView2;
        this.WakelockPlusApiCompanion = somaTextView3;
    }

    public static BottomSheetOtpWarningBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        BottomSheetOtpWarningBinding bottomSheetOtpWarningBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
        int i4 = WakelockPlusApi + 43;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bottomSheetOtpWarningBindingIsEnabledMessageCompanion;
    }

    @Deprecated
    private static BottomSheetOtpWarningBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 53;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        BottomSheetOtpWarningBinding bottomSheetOtpWarningBinding = (BottomSheetOtpWarningBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ColorUtils, viewGroup, false, obj);
        int i4 = ToggleMessageCompanion + 63;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return bottomSheetOtpWarningBinding;
    }
}
