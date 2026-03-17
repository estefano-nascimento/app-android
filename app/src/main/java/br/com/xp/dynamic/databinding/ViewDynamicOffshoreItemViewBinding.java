package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.data.model.OffshoreItemVO;
import br.com.xp.dynamic.presentation.adapter.renderers.OffshoreItemControl;
import br.com.xp.dynamic.presentation.adapter.renderers.OffshoreItemViewRenderer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicOffshoreItemViewBinding extends ViewDataBinding {

    @Bindable
    protected OffshoreItemVO ColorUtils;

    @Bindable
    protected OffshoreItemViewRenderer ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final ImageView IsEnabledMessage;

    @Bindable
    protected OffshoreItemControl IsEnabledMessageCompanion;
    public final ViewFlipper Messages_gKt;
    public final View ToggleMessage;
    public final TextView ToggleMessageCompanion;
    public final View WakelockPlusApi;
    public final TextView WakelockPlusApiCompanion;

    public abstract void ColorUtils(OffshoreItemControl offshoreItemControl);

    public abstract void ColorUtilsCompanion(OffshoreItemVO offshoreItemVO);

    public abstract void IsEnabledMessageCompanion(OffshoreItemViewRenderer offshoreItemViewRenderer);

    protected ViewDynamicOffshoreItemViewBinding(Object obj, View view, ImageView imageView, ConstraintLayout constraintLayout, TextView textView, TextView textView2, View view2, View view3, ViewFlipper viewFlipper) {
        super(obj, view, 1);
        this.IsEnabledMessage = imageView;
        this.FlutterError = constraintLayout;
        this.WakelockPlusApiCompanion = textView;
        this.ToggleMessageCompanion = textView2;
        this.WakelockPlusApi = view2;
        this.ToggleMessage = view3;
        this.Messages_gKt = viewFlipper;
    }
}
