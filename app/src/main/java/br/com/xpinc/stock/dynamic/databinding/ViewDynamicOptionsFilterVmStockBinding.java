package br.com.xpinc.stock.dynamic.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.dynamic.data.model.OptionFilterVO;
import br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionFilterControl;
import br.com.xpinc.stock.widget.xpviewcomponents.XPCheckboxButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewDynamicOptionsFilterVmStockBinding extends ViewDataBinding {

    @Bindable
    protected OptionFilterVO ColorUtils;
    public final XPCheckboxButton ColorUtilsCompanion;

    @Bindable
    protected OptionFilterControl FlutterError;
    public final ImageView IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;
    public final ConstraintLayout ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final TextView WakelockPlusApi;

    public abstract void IsEnabledMessage(OptionFilterVO optionFilterVO);

    public abstract void IsEnabledMessage(OptionFilterControl optionFilterControl);

    protected ViewDynamicOptionsFilterVmStockBinding(Object obj, View view, XPCheckboxButton xPCheckboxButton, ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, SomaTextView somaTextView, TextView textView) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = xPCheckboxButton;
        this.IsEnabledMessageCompanion = constraintLayout;
        this.IsEnabledMessage = imageView;
        this.ToggleMessage = constraintLayout2;
        this.ToggleMessageCompanion = somaTextView;
        this.WakelockPlusApi = textView;
    }
}
