package br.com.xpinc.stock.dynamic.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.dynamic.data.model.InsightItemVO;
import br.com.xpinc.stock.dynamic.domain.ActionNewsItemVo;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewDynamicNewsItemStockBinding extends ViewDataBinding {
    public final AppCompatImageView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;

    @Bindable
    protected ActionNewsItemVo FlutterError;
    public final SomaTextView IsEnabledMessage;

    @Bindable
    protected InsightItemVO IsEnabledMessageCompanion;
    public final SomaTextView WakelockPlusApiCompanion;

    public abstract void IsEnabledMessage(ActionNewsItemVo actionNewsItemVo);

    public abstract void IsEnabledMessageCompanion(InsightItemVO insightItemVO);

    protected ViewDynamicNewsItemStockBinding(Object obj, View view, AppCompatImageView appCompatImageView, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3) {
        super(obj, view, 0);
        this.ColorUtils = appCompatImageView;
        this.ColorUtilsCompanion = somaTextView;
        this.IsEnabledMessage = somaTextView2;
        this.WakelockPlusApiCompanion = somaTextView3;
    }
}
