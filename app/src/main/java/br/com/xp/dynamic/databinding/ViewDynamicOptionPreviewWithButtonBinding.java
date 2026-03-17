package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.data.model.OptionPreviewVO;
import br.com.xp.dynamic.presentation.adapter.renderers.OptionPreviewWithButtonControl;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicOptionPreviewWithButtonBinding extends ViewDataBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final ImageView ColorUtils;
    public final ImageView ColorUtilsCompanion;

    @Bindable
    protected OptionPreviewVO FlutterError;

    @Bindable
    protected OptionPreviewWithButtonControl IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final TextView Messages_gKt;
    public final TextView WakelockPlusApi;

    public abstract void ColorUtilsCompanion(OptionPreviewWithButtonControl optionPreviewWithButtonControl);

    public abstract void IsEnabledMessage(OptionPreviewVO optionPreviewVO);

    protected ViewDynamicOptionPreviewWithButtonBinding(Object obj, View view, ImageView imageView, ImageView imageView2, ImageView imageView3, TextView textView, TextView textView2) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = imageView;
        this.ColorUtils = imageView2;
        this.ColorUtilsCompanion = imageView3;
        this.WakelockPlusApi = textView;
        this.Messages_gKt = textView2;
    }

    public final OptionPreviewVO FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 61;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        OptionPreviewVO optionPreviewVO = this.FlutterError;
        if (i3 == 0) {
            int i4 = 98 / 0;
        }
        return optionPreviewVO;
    }
}
