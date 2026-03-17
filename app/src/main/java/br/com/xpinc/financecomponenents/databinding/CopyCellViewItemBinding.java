package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class CopyCellViewItemBinding extends ViewDataBinding {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public final SomaTextView ColorUtils;
    public final LinearLayout IsEnabledMessage;

    protected CopyCellViewItemBinding(Object obj, View view, LinearLayout linearLayout, SomaTextView somaTextView) {
        super(obj, view, 0);
        this.IsEnabledMessage = linearLayout;
        this.ColorUtils = somaTextView;
    }

    public static CopyCellViewItemBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtilsCompanion = i2 % 128;
        return IsEnabledMessage(layoutInflater, viewGroup, i2 % 2 == 0, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    private static CopyCellViewItemBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        CopyCellViewItemBinding copyCellViewItemBinding = (CopyCellViewItemBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.Messages_gKt, viewGroup, true, obj);
        int i4 = FlutterError + 15;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return copyCellViewItemBinding;
    }
}
