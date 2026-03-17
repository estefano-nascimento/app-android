package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SimpleFeedbackViewBinding extends ViewDataBinding {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessageCompanion = 1;
    public final RelativeLayout ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final SomaProgressView FlutterError;
    public final SomaTextView IsEnabledMessageCompanion;

    protected SimpleFeedbackViewBinding(Object obj, View view, RelativeLayout relativeLayout, ImageView imageView, SomaProgressView somaProgressView, SomaTextView somaTextView) {
        super(obj, view, 0);
        this.ColorUtils = relativeLayout;
        this.ColorUtilsCompanion = imageView;
        this.FlutterError = somaProgressView;
        this.IsEnabledMessageCompanion = somaTextView;
    }

    public static SimpleFeedbackViewBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return ColorUtilsCompanion(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    private static SimpleFeedbackViewBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        IsEnabledMessage = i2 % 128;
        return (SimpleFeedbackViewBinding) ViewDataBinding.inflateInternal(layoutInflater, i2 % 2 != 0 ? R.layout.IPostMessageServiceStub : R.layout.IPostMessageServiceStub, viewGroup, true, obj);
    }
}
