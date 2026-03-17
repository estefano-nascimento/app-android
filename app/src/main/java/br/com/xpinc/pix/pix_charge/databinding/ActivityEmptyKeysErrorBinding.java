package br.com.xpinc.pix.pix_charge.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.pix.pix_charge.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityEmptyKeysErrorBinding extends ViewDataBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final ImageView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final ImageView IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;

    protected ActivityEmptyKeysErrorBinding(Object obj, View view, SomaButton somaButton, ImageView imageView, ImageView imageView2, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = somaButton;
        this.IsEnabledMessage = imageView;
        this.ColorUtils = imageView2;
        this.FlutterError = somaTextView;
        this.ColorUtilsCompanion = somaTextView2;
    }

    public static ActivityEmptyKeysErrorBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityEmptyKeysErrorBinding activityEmptyKeysErrorBindingColorUtils = ColorUtils(layoutInflater, DataBindingUtil.getDefaultComponent());
        int i4 = ToggleMessage + 29;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return activityEmptyKeysErrorBindingColorUtils;
    }

    @Deprecated
    private static ActivityEmptyKeysErrorBinding ColorUtils(LayoutInflater layoutInflater, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        WakelockPlusApiCompanion = i2 % 128;
        return (ActivityEmptyKeysErrorBinding) ViewDataBinding.inflateInternal(layoutInflater, i2 % 2 == 0 ? R.layout.IsEnabledMessageCompanion : R.layout.IsEnabledMessageCompanion, null, false, obj);
    }
}
