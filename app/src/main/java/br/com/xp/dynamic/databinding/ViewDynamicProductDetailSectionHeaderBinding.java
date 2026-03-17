package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.data.model.ProductDetailSectionHeaderVO;
import br.com.xp.dynamic.domain.ActionControl;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicProductDetailSectionHeaderBinding extends ViewDataBinding {
    public final TextView ColorUtils;

    @Bindable
    protected ProductDetailSectionHeaderVO ColorUtilsCompanion;
    public final TextView FlutterError;
    public final View IsEnabledMessage;

    @Bindable
    protected ActionControl IsEnabledMessageCompanion;
    public final View ToggleMessage;

    public abstract void ColorUtilsCompanion(ActionControl actionControl);

    public abstract void IsEnabledMessage(ProductDetailSectionHeaderVO productDetailSectionHeaderVO);

    protected ViewDynamicProductDetailSectionHeaderBinding(Object obj, View view, View view2, TextView textView, TextView textView2, View view3) {
        super(obj, view, 0);
        this.IsEnabledMessage = view2;
        this.ColorUtils = textView;
        this.FlutterError = textView2;
        this.ToggleMessage = view3;
    }
}
