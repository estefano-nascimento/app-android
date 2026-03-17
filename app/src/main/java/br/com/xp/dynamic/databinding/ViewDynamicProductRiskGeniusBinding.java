package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.data.model.ProductDetailRiskGeniusDisclaimerVo;
import br.com.xp.dynamic.domain.ActionControl;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicProductRiskGeniusBinding extends ViewDataBinding {
    public final FrameLayout ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final ImageView FlutterError;

    @Bindable
    protected ActionControl IsEnabledMessage;

    @Bindable
    protected String IsEnabledMessageCompanion;

    @Bindable
    protected ProductDetailRiskGeniusDisclaimerVo Messages_gKt;
    public final TextView ToggleMessage;
    public final TextView ToggleMessageCompanion;
    public final TextView WakelockPlusApi;

    public abstract void ColorUtils(String str);

    public abstract void ColorUtilsCompanion(ProductDetailRiskGeniusDisclaimerVo productDetailRiskGeniusDisclaimerVo);

    public abstract void FlutterError(ActionControl actionControl);

    protected ViewDynamicProductRiskGeniusBinding(Object obj, View view, ImageView imageView, ImageView imageView2, FrameLayout frameLayout, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = imageView;
        this.FlutterError = imageView2;
        this.ColorUtils = frameLayout;
        this.WakelockPlusApi = textView;
        this.ToggleMessageCompanion = textView2;
        this.ToggleMessage = textView3;
    }
}
