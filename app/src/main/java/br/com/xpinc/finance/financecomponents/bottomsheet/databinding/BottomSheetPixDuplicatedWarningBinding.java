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
public abstract class BottomSheetPixDuplicatedWarningBinding extends ViewDataBinding {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    public final ImageView ColorUtils;
    public final SomaLoadingButton ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final SomaLoadingButton IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaTextView WakelockPlusApiCompanion;

    protected BottomSheetPixDuplicatedWarningBinding(Object obj, View view, LinearLayout linearLayout, ImageView imageView, ImageView imageView2, SomaLoadingButton somaLoadingButton, SomaLoadingButton somaLoadingButton2, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.FlutterError = linearLayout;
        this.ColorUtils = imageView;
        this.IsEnabledMessageCompanion = imageView2;
        this.ColorUtilsCompanion = somaLoadingButton;
        this.IsEnabledMessage = somaLoadingButton2;
        this.WakelockPlusApiCompanion = somaTextView;
        this.Messages_gKt = somaTextView2;
    }

    public static BottomSheetPixDuplicatedWarningBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 43;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        BottomSheetPixDuplicatedWarningBinding bottomSheetPixDuplicatedWarningBindingIsEnabledMessage = IsEnabledMessage(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
        int i4 = WakelockPlusApi + 73;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return bottomSheetPixDuplicatedWarningBindingIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Deprecated
    private static BottomSheetPixDuplicatedWarningBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 43;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        BottomSheetPixDuplicatedWarningBinding bottomSheetPixDuplicatedWarningBinding = (BottomSheetPixDuplicatedWarningBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.FlutterError, viewGroup, false, obj);
        int i4 = ToggleMessage + 107;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return bottomSheetPixDuplicatedWarningBinding;
    }
}
