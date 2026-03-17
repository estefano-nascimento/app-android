package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.data.model.ProductDetailDisclaimerVO;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ItemProductMultipleDisclaimerBinding extends ViewDataBinding {
    public final ImageView ColorUtilsCompanion;

    @Bindable
    protected ProductDetailDisclaimerVO IsEnabledMessage;
    public final TextView IsEnabledMessageCompanion;

    public abstract void FlutterError(ProductDetailDisclaimerVO productDetailDisclaimerVO);

    protected ItemProductMultipleDisclaimerBinding(Object obj, View view, ImageView imageView, TextView textView) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = imageView;
        this.IsEnabledMessageCompanion = textView;
    }
}
