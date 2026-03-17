package br.com.xpinc.stock.dynamic.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.dynamic.data.model.InsightHeaderVO;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewDynamicNewsHeaderStockBinding extends ViewDataBinding {
    public final SomaTextView ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final LinearLayout FlutterError;

    @Bindable
    protected InsightHeaderVO IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    public abstract void ColorUtils(InsightHeaderVO insightHeaderVO);

    protected ViewDynamicNewsHeaderStockBinding(Object obj, View view, LinearLayout linearLayout, ImageView imageView, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.FlutterError = linearLayout;
        this.ColorUtilsCompanion = imageView;
        this.IsEnabledMessageCompanion = somaTextView;
        this.ColorUtils = somaTextView2;
    }
}
