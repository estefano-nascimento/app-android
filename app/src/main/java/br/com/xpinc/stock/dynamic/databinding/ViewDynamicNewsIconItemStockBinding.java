package br.com.xpinc.stock.dynamic.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.dynamic.data.model.InsightItemVO;
import br.com.xpinc.stock.dynamic.domain.ActionNewsItemVo;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewDynamicNewsIconItemStockBinding extends ViewDataBinding {
    public final ImageView ColorUtils;
    public final ImageView ColorUtilsCompanion;

    @Bindable
    protected ActionNewsItemVo FlutterError;
    public final SomaTextView IsEnabledMessage;

    @Bindable
    protected InsightItemVO IsEnabledMessageCompanion;

    public abstract void ColorUtils(InsightItemVO insightItemVO);

    public abstract void ColorUtilsCompanion(ActionNewsItemVo actionNewsItemVo);

    protected ViewDynamicNewsIconItemStockBinding(Object obj, View view, ImageView imageView, ImageView imageView2, SomaTextView somaTextView) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = imageView;
        this.ColorUtils = imageView2;
        this.IsEnabledMessage = somaTextView;
    }
}
