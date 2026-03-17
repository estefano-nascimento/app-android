package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.data.model.ProductDetailTextVO;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicProductDetailTextBinding extends ViewDataBinding {
    public final TextView ColorUtils;

    @Bindable
    protected ProductDetailTextVO ColorUtilsCompanion;
    public final TextView IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;

    public abstract void ColorUtilsCompanion(ProductDetailTextVO productDetailTextVO);

    protected ViewDynamicProductDetailTextBinding(Object obj, View view, ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = constraintLayout;
        this.ColorUtils = textView;
        this.IsEnabledMessage = textView2;
    }
}
