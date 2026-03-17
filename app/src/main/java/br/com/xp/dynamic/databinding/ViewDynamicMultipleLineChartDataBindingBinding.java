package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.component.XPDynamicMultipleLineChartView;
import br.com.xp.dynamic.data.model.WealthLineChartVO;
import br.com.xp.dynamic.presentation.adapter.renderers.SelectableTextViewRenderer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicMultipleLineChartDataBindingBinding extends ViewDataBinding {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;

    @Bindable
    protected SelectableTextViewRenderer.TextSelectedListener ColorUtils;
    public final LinearLayout ColorUtilsCompanion;

    @Bindable
    protected WealthLineChartVO FlutterError;
    public final XPDynamicMultipleLineChartView IsEnabledMessage;

    @Bindable
    protected XPDynamicMultipleLineChartView.OnIndexerChangeListener IsEnabledMessageCompanion;

    public abstract void ColorUtilsCompanion(SelectableTextViewRenderer.TextSelectedListener textSelectedListener);

    public abstract void IsEnabledMessage(XPDynamicMultipleLineChartView.OnIndexerChangeListener onIndexerChangeListener);

    public abstract void IsEnabledMessageCompanion(WealthLineChartVO wealthLineChartVO);

    protected ViewDynamicMultipleLineChartDataBindingBinding(Object obj, View view, XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView, LinearLayout linearLayout) {
        super(obj, view, 0);
        this.IsEnabledMessage = xPDynamicMultipleLineChartView;
        this.ColorUtilsCompanion = linearLayout;
    }

    public final WealthLineChartVO FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 65;
        Messages_gKt = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        WealthLineChartVO wealthLineChartVO = this.FlutterError;
        int i4 = i2 + 65;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return wealthLineChartVO;
        }
        obj.hashCode();
        throw null;
    }
}
