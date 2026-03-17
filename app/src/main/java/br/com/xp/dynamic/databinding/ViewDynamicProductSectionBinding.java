package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.components.XPBadge;
import br.com.xp.dynamic.data.model.ProductSectionVO;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicProductSectionBinding extends ViewDataBinding {
    public final XPBadge ColorUtilsCompanion;
    public final TextView FlutterError;
    public final ConstraintLayout IsEnabledMessage;

    @Bindable
    protected ProductSectionVO IsEnabledMessageCompanion;

    public abstract void IsEnabledMessageCompanion(ProductSectionVO productSectionVO);

    protected ViewDynamicProductSectionBinding(Object obj, View view, ConstraintLayout constraintLayout, TextView textView, XPBadge xPBadge) {
        super(obj, view, 0);
        this.IsEnabledMessage = constraintLayout;
        this.FlutterError = textView;
        this.ColorUtilsCompanion = xPBadge;
    }
}
