package br.com.xp.dynamic.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.components.XPUnderButton;
import br.com.xp.dynamic.data.model.InfoButtonVO;
import br.com.xp.dynamic.domain.ActionControl;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicInfoButtonDataBindingBinding extends ViewDataBinding {

    @Bindable
    protected ActionControl ColorUtils;
    public final XPUnderButton FlutterError;

    @Bindable
    protected InfoButtonVO IsEnabledMessageCompanion;

    public abstract void ColorUtils(InfoButtonVO infoButtonVO);

    public abstract void ColorUtilsCompanion(ActionControl actionControl);

    protected ViewDynamicInfoButtonDataBindingBinding(Object obj, View view, XPUnderButton xPUnderButton) {
        super(obj, view, 0);
        this.FlutterError = xPUnderButton;
    }
}
