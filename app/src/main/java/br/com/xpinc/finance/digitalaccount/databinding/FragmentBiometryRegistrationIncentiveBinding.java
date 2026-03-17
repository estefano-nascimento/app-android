package br.com.xpinc.finance.digitalaccount.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.ViewFlipper;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.digitalaccount.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentBiometryRegistrationIncentiveBinding extends ViewDataBinding {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;
    public final SomaTextView ColorUtils;
    public final LinkText ColorUtilsCompanion;
    public final SomaButton FlutterError;
    public final SomaLoadingButton IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final SomaTextView ToggleMessage;
    public final SomaToolbar WakelockPlusApi;
    public final ViewFlipper WakelockPlusApiCompanion;

    protected FragmentBiometryRegistrationIncentiveBinding(Object obj, View view, ImageView imageView, SomaLoadingButton somaLoadingButton, SomaButton somaButton, LinkText linkText, SomaTextView somaTextView, SomaTextView somaTextView2, SomaToolbar somaToolbar, ViewFlipper viewFlipper) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = imageView;
        this.IsEnabledMessage = somaLoadingButton;
        this.FlutterError = somaButton;
        this.ColorUtilsCompanion = linkText;
        this.ColorUtils = somaTextView;
        this.ToggleMessage = somaTextView2;
        this.WakelockPlusApi = somaToolbar;
        this.WakelockPlusApiCompanion = viewFlipper;
    }

    public static FragmentBiometryRegistrationIncentiveBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 125;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FragmentBiometryRegistrationIncentiveBinding fragmentBiometryRegistrationIncentiveBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater, DataBindingUtil.getDefaultComponent());
        int i4 = Messages_gKt + 47;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return fragmentBiometryRegistrationIncentiveBindingColorUtilsCompanion;
    }

    @Deprecated
    private static FragmentBiometryRegistrationIncentiveBinding ColorUtilsCompanion(LayoutInflater layoutInflater, Object obj) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 63;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.IsEnabledMessageCompanion;
            z = true;
        } else {
            i = R.layout.IsEnabledMessageCompanion;
            z = false;
        }
        FragmentBiometryRegistrationIncentiveBinding fragmentBiometryRegistrationIncentiveBinding = (FragmentBiometryRegistrationIncentiveBinding) ViewDataBinding.inflateInternal(layoutInflater, i, null, z, obj);
        int i4 = ToggleMessageCompanion + 105;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return fragmentBiometryRegistrationIncentiveBinding;
    }
}
