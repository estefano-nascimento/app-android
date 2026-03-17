package br.com.xp.dynamic.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.components.XPUnderButton;
import br.com.xp.dynamic.data.model.ButtonVO;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewXpUnderlineButtonBinding extends ViewDataBinding {
    public final XPUnderButton ColorUtils;

    @Bindable
    protected ButtonVO FlutterError;

    public abstract void ColorUtilsCompanion(ButtonVO buttonVO);

    protected ViewXpUnderlineButtonBinding(Object obj, View view, XPUnderButton xPUnderButton) {
        super(obj, view, 0);
        this.ColorUtils = xPUnderButton;
    }
}
