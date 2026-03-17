package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.data.model.ProductDetailHeaderVO;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicProductDetailHeaderBinding extends ViewDataBinding {
    public final View ColorUtils;
    public final TextView ColorUtilsCompanion;
    public final TextView FlutterError;

    @Bindable
    protected ProductDetailHeaderVO IsEnabledMessage;

    public abstract void ColorUtils(ProductDetailHeaderVO productDetailHeaderVO);

    protected ViewDynamicProductDetailHeaderBinding(Object obj, View view, TextView textView, TextView textView2, View view2) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = textView;
        this.FlutterError = textView2;
        this.ColorUtils = view2;
    }
}
