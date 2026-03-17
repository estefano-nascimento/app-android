package br.com.xp.dynamic.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.components.XPButton;
import br.com.xp.dynamic.data.model.ButtonVO;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewXpbuttonBinding extends ViewDataBinding {

    @Bindable
    protected ButtonVO ColorUtils;
    public final XPButton IsEnabledMessage;

    public abstract void FlutterError(ButtonVO buttonVO);

    protected ViewXpbuttonBinding(Object obj, View view, XPButton xPButton) {
        super(obj, view, 0);
        this.IsEnabledMessage = xPButton;
    }
}
