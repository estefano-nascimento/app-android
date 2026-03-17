package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toggles.SomaRadioButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BottomSheetTransferOptionsBinding extends ViewDataBinding {
    private static int ArtificialStackFrames = 1;
    private static int ToggleMessage;
    public final SomaRadioButton ColorUtils;
    public final AppCompatImageView ColorUtilsCompanion;
    public final SomaButton FlutterError;
    public final LinearLayout IsEnabledMessage;
    public final SomaRadioButton IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaTextView ToggleMessageCompanion;
    public final RadioGroup WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCompanion;

    protected BottomSheetTransferOptionsBinding(Object obj, View view, SomaButton somaButton, SomaRadioButton somaRadioButton, SomaRadioButton somaRadioButton2, LinearLayout linearLayout, AppCompatImageView appCompatImageView, RadioGroup radioGroup, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3) {
        super(obj, view, 0);
        this.FlutterError = somaButton;
        this.IsEnabledMessageCompanion = somaRadioButton;
        this.ColorUtils = somaRadioButton2;
        this.IsEnabledMessage = linearLayout;
        this.ColorUtilsCompanion = appCompatImageView;
        this.WakelockPlusApi = radioGroup;
        this.WakelockPlusApiCompanion = somaTextView;
        this.Messages_gKt = somaTextView2;
        this.ToggleMessageCompanion = somaTextView3;
    }

    public static BottomSheetTransferOptionsBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 41;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        BottomSheetTransferOptionsBinding bottomSheetTransferOptionsBindingIsEnabledMessage = IsEnabledMessage(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
        int i4 = ToggleMessage + 29;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return bottomSheetTransferOptionsBindingIsEnabledMessage;
        }
        throw null;
    }

    @Deprecated
    private static BottomSheetTransferOptionsBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 115;
        ToggleMessage = i2 % 128;
        return (BottomSheetTransferOptionsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ToggleMessageCompanion, viewGroup, i2 % 2 != 0, obj);
    }
}
