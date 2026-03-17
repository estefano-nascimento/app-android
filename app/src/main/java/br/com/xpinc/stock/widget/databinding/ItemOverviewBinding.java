package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.widget.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemOverviewBinding extends ViewDataBinding {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    public final SomaTextView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    protected ItemOverviewBinding(Object obj, View view, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = somaTextView;
        this.IsEnabledMessage = somaTextView2;
    }

    public static ItemOverviewBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ItemOverviewBinding itemOverviewBindingColorUtils = ColorUtils(layoutInflater, DataBindingUtil.getDefaultComponent());
        int i4 = ColorUtils + 51;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return itemOverviewBindingColorUtils;
    }

    @Deprecated
    private static ItemOverviewBinding ColorUtils(LayoutInflater layoutInflater, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        FlutterError = i2 % 128;
        return (ItemOverviewBinding) ViewDataBinding.inflateInternal(layoutInflater, i2 % 2 == 0 ? R.layout.ICustomTabsCallback_Parcel : R.layout.ICustomTabsCallback_Parcel, null, false, obj);
    }
}
