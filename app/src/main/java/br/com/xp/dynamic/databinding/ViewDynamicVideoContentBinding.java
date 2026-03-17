package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.data.model.VideoContentVO;
import br.com.xp.dynamic.domain.ActionVideoControl;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicVideoContentBinding extends ViewDataBinding {
    public final ImageView ColorUtils;
    public final ImageView ColorUtilsCompanion;

    @Bindable
    protected ActionVideoControl FlutterError;
    public final ImageView IsEnabledMessage;

    @Bindable
    protected VideoContentVO IsEnabledMessageCompanion;
    public final TextView Messages_gKt;
    public final ConstraintLayout ToggleMessageCompanion;
    public final TextView WakelockPlusApi;
    public final View WakelockPlusApiCompanion;

    public abstract void ColorUtilsCompanion(ActionVideoControl actionVideoControl);

    public abstract void FlutterError(VideoContentVO videoContentVO);

    protected ViewDynamicVideoContentBinding(Object obj, View view, ImageView imageView, ImageView imageView2, ImageView imageView3, ConstraintLayout constraintLayout, TextView textView, TextView textView2, View view2) {
        super(obj, view, 0);
        this.IsEnabledMessage = imageView;
        this.ColorUtils = imageView2;
        this.ColorUtilsCompanion = imageView3;
        this.ToggleMessageCompanion = constraintLayout;
        this.WakelockPlusApi = textView;
        this.Messages_gKt = textView2;
        this.WakelockPlusApiCompanion = view2;
    }
}
