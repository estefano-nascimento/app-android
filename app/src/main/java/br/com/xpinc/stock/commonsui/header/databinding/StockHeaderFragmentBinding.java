package br.com.xpinc.stock.commonsui.header.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.commonsui.header.R;
import br.com.xpinc.stock.widget.xpviewcomponents.textview.XpTwoLineItemView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class StockHeaderFragmentBinding extends ViewDataBinding {
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    public final SomaTextView ColorUtils;
    public final XpTwoLineItemView ColorUtilsCompanion;
    public final XpTwoLineItemView FlutterError;
    public final XpTwoLineItemView IsEnabledMessage;

    protected StockHeaderFragmentBinding(Object obj, View view, SomaTextView somaTextView, XpTwoLineItemView xpTwoLineItemView, XpTwoLineItemView xpTwoLineItemView2, XpTwoLineItemView xpTwoLineItemView3) {
        super(obj, view, 0);
        this.ColorUtils = somaTextView;
        this.ColorUtilsCompanion = xpTwoLineItemView;
        this.FlutterError = xpTwoLineItemView2;
        this.IsEnabledMessage = xpTwoLineItemView3;
    }

    public static StockHeaderFragmentBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return ColorUtils(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    private static StockHeaderFragmentBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 21;
        IsEnabledMessageCompanion = i2 % 128;
        return (StockHeaderFragmentBinding) ViewDataBinding.inflateInternal(layoutInflater, i2 % 2 != 0 ? R.layout.IsEnabledMessage : R.layout.IsEnabledMessage, viewGroup, false, obj);
    }
}
