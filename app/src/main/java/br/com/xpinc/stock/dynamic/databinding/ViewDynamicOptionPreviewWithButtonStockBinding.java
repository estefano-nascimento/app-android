package br.com.xpinc.stock.dynamic.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.dynamic.data.model.OptionPreviewVO;
import br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionPreviewWithButtonControl;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewDynamicOptionPreviewWithButtonStockBinding extends ViewDataBinding {
    private static int Messages_gKt = 1;
    private static int ToggleMessage;

    @Bindable
    protected OptionPreviewVO ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final ImageView FlutterError;

    @Bindable
    protected OptionPreviewWithButtonControl IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final SomaTextView ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApiCompanion;

    public abstract void ColorUtilsCompanion(OptionPreviewVO optionPreviewVO);

    public abstract void IsEnabledMessageCompanion(OptionPreviewWithButtonControl optionPreviewWithButtonControl);

    protected ViewDynamicOptionPreviewWithButtonStockBinding(Object obj, View view, ImageView imageView, ImageView imageView2, ImageView imageView3, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = imageView;
        this.ColorUtilsCompanion = imageView2;
        this.FlutterError = imageView3;
        this.WakelockPlusApiCompanion = somaTextView;
        this.ToggleMessageCompanion = somaTextView2;
    }

    public final OptionPreviewVO IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 17;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        OptionPreviewVO optionPreviewVO = this.ColorUtils;
        int i5 = i3 + 49;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return optionPreviewVO;
    }
}
