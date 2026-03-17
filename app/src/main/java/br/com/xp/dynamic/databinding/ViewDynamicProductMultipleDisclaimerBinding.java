package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.data.model.ProductDetailMultipleDisclaimerVO;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicProductMultipleDisclaimerBinding extends ViewDataBinding {
    public final LinearLayout ColorUtils;

    @Bindable
    protected ProductDetailMultipleDisclaimerVO ColorUtilsCompanion;
    public final ConstraintLayout IsEnabledMessageCompanion;

    public abstract void FlutterError(ProductDetailMultipleDisclaimerVO productDetailMultipleDisclaimerVO);

    protected ViewDynamicProductMultipleDisclaimerBinding(Object obj, View view, ConstraintLayout constraintLayout, LinearLayout linearLayout) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = constraintLayout;
        this.ColorUtils = linearLayout;
    }
}
