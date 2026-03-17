package br.com.xp.dynamic.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.components.XPUnderButton;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.ClickControl;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicUnderButtonDataBindingBinding extends ViewDataBinding {
    public final XPUnderButton ColorUtils;

    @Bindable
    protected SimpleVO ColorUtilsCompanion;

    @Bindable
    protected ClickControl IsEnabledMessage;

    public abstract void FlutterError(SimpleVO simpleVO);

    public abstract void IsEnabledMessage(ClickControl clickControl);

    protected ViewDynamicUnderButtonDataBindingBinding(Object obj, View view, XPUnderButton xPUnderButton) {
        super(obj, view, 0);
        this.ColorUtils = xPUnderButton;
    }
}
