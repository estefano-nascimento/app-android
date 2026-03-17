package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.data.model.ProductDetailDisclaimerVO;
import br.com.xp.dynamic.domain.ActionControl;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicProductDisclaimerBinding extends ViewDataBinding {
    public final ImageView ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final TextView FlutterError;

    @Bindable
    protected ActionControl IsEnabledMessage;

    @Bindable
    protected ProductDetailDisclaimerVO IsEnabledMessageCompanion;
    public final TextView ToggleMessage;

    public abstract void FlutterError(ProductDetailDisclaimerVO productDetailDisclaimerVO);

    public abstract void IsEnabledMessage(ActionControl actionControl);

    protected ViewDynamicProductDisclaimerBinding(Object obj, View view, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2) {
        super(obj, view, 0);
        this.ColorUtils = imageView;
        this.ColorUtilsCompanion = imageView2;
        this.FlutterError = textView;
        this.ToggleMessage = textView2;
    }
}
