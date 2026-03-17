package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.data.model.StackItemVO;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicStackItemDatabindingBinding extends ViewDataBinding {
    public final TextView ColorUtilsCompanion;

    @Bindable
    protected StackItemVO FlutterError;
    public final View IsEnabledMessage;
    public final TextView IsEnabledMessageCompanion;

    public abstract void IsEnabledMessage(StackItemVO stackItemVO);

    protected ViewDynamicStackItemDatabindingBinding(Object obj, View view, TextView textView, TextView textView2, View view2) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = textView;
        this.IsEnabledMessageCompanion = textView2;
        this.IsEnabledMessage = view2;
    }
}
