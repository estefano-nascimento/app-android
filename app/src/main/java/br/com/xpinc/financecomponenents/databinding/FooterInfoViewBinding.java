package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FooterInfoViewBinding extends ViewDataBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public final SomaTextView ColorUtils;

    protected FooterInfoViewBinding(Object obj, View view, SomaTextView somaTextView) {
        super(obj, view, 0);
        this.ColorUtils = somaTextView;
    }

    public static FooterInfoViewBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        FlutterError = i2 % 128;
        return ColorUtils(layoutInflater, viewGroup, i2 % 2 == 0, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    private static FooterInfoViewBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FooterInfoViewBinding footerInfoViewBinding = (FooterInfoViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ICustomTabsService, viewGroup, true, obj);
        int i4 = IsEnabledMessage + 47;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return footerInfoViewBinding;
    }
}
