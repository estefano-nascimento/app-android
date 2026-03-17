package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewErrorRetryBinding extends ViewDataBinding {
    private static int ColorUtils = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final ImageView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;

    protected ViewErrorRetryBinding(Object obj, View view, SomaButton somaButton, ImageView imageView, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = somaButton;
        this.ColorUtilsCompanion = imageView;
        this.IsEnabledMessage = somaTextView;
        this.FlutterError = somaTextView2;
    }

    public static ViewErrorRetryBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewErrorRetryBinding viewErrorRetryBindingColorUtils = ColorUtils(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent());
        int i4 = WakelockPlusApiCompanion + 111;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return viewErrorRetryBindingColorUtils;
    }

    @Deprecated
    private static ViewErrorRetryBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewErrorRetryBinding viewErrorRetryBinding = (ViewErrorRetryBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ITrustedWebActivityCallback_Parcel, viewGroup, true, obj);
        int i4 = WakelockPlusApiCompanion + 83;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return viewErrorRetryBinding;
    }
}
