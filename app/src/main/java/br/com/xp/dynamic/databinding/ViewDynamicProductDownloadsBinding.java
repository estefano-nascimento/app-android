package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.data.model.ProductDownloadsVO;
import br.com.xp.dynamic.domain.ActionControl;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicProductDownloadsBinding extends ViewDataBinding {

    @Bindable
    protected ProductDownloadsVO ColorUtils;

    @Bindable
    protected ActionControl ColorUtilsCompanion;
    public final TextView FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;

    public abstract void ColorUtilsCompanion(ActionControl actionControl);

    public abstract void FlutterError(ProductDownloadsVO productDownloadsVO);

    protected ViewDynamicProductDownloadsBinding(Object obj, View view, ConstraintLayout constraintLayout, ImageView imageView, TextView textView) {
        super(obj, view, 0);
        this.IsEnabledMessage = constraintLayout;
        this.IsEnabledMessageCompanion = imageView;
        this.FlutterError = textView;
    }
}
