package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.data.model.ProductDetailOrdersVO;
import br.com.xp.dynamic.presentation.adapter.Dynamic;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicProductDetailOrdersBinding extends ViewDataBinding {

    @Bindable
    protected Dynamic ColorUtils;

    @Bindable
    protected ProductDetailOrdersVO ColorUtilsCompanion;
    public final RecyclerView FlutterError;
    public final TextView IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final View ToggleMessageCompanion;

    public abstract void ColorUtilsCompanion(ProductDetailOrdersVO productDetailOrdersVO);

    public abstract void ColorUtilsCompanion(Dynamic dynamic);

    protected ViewDynamicProductDetailOrdersBinding(Object obj, View view, ImageView imageView, RecyclerView recyclerView, TextView textView, View view2) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = imageView;
        this.FlutterError = recyclerView;
        this.IsEnabledMessage = textView;
        this.ToggleMessageCompanion = view2;
    }
}
