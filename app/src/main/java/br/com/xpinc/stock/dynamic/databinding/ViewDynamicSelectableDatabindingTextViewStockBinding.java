package br.com.xpinc.stock.dynamic.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.dynamic.data.model.SelectableTextVO;
import br.com.xpinc.stock.dynamic.domain.SelectableTextControl;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewDynamicSelectableDatabindingTextViewStockBinding extends ViewDataBinding {

    @Bindable
    protected SelectableTextControl ColorUtils;

    @Bindable
    protected SelectableTextVO FlutterError;
    public final SomaTextView IsEnabledMessageCompanion;

    public abstract void FlutterError(SelectableTextVO selectableTextVO);

    public abstract void IsEnabledMessage(SelectableTextControl selectableTextControl);

    protected ViewDynamicSelectableDatabindingTextViewStockBinding(Object obj, View view, SomaTextView somaTextView) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = somaTextView;
    }
}
