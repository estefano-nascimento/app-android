package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.data.model.WealthPreviewVO;
import br.com.xp.dynamic.presentation.adapter.renderers.WealthOptionPreviewControl;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicOptionPreviewDatabindingBinding extends ViewDataBinding {
    public final ImageView ColorUtils;

    @Bindable
    protected WealthOptionPreviewControl ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;

    @Bindable
    protected WealthPreviewVO IsEnabledMessage;
    public final TextView IsEnabledMessageCompanion;
    public final TextView WakelockPlusApiCompanion;

    public abstract void ColorUtils(WealthPreviewVO wealthPreviewVO);

    public abstract void ColorUtilsCompanion(WealthOptionPreviewControl wealthOptionPreviewControl);

    protected ViewDynamicOptionPreviewDatabindingBinding(Object obj, View view, ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, 0);
        this.FlutterError = constraintLayout;
        this.ColorUtils = imageView;
        this.IsEnabledMessageCompanion = textView;
        this.WakelockPlusApiCompanion = textView2;
    }
}
