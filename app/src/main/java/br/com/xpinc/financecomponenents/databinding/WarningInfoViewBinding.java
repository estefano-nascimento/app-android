package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class WarningInfoViewBinding extends ViewDataBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    public final ImageView FlutterError;
    public final SomaTextView IsEnabledMessage;

    protected WarningInfoViewBinding(Object obj, View view, SomaTextView somaTextView, ImageView imageView) {
        super(obj, view, 0);
        this.IsEnabledMessage = somaTextView;
        this.FlutterError = imageView;
    }

    public static WarningInfoViewBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        return ColorUtilsCompanion(layoutInflater, viewGroup, i2 % 2 != 0, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    private static WarningInfoViewBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WarningInfoViewBinding warningInfoViewBinding = (WarningInfoViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ITrustedWebActivityServiceStub, viewGroup, true, obj);
        int i4 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return warningInfoViewBinding;
    }
}
