package br.com.xpinc.stock.dynamic.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.dynamic.data.model.SimpleHorizontalItemVO;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemSimpleLinearHorizontalBinding extends ViewDataBinding {

    @Bindable
    protected SimpleHorizontalItemVO IsEnabledMessage;

    public abstract void ColorUtilsCompanion(SimpleHorizontalItemVO simpleHorizontalItemVO);

    protected ItemSimpleLinearHorizontalBinding(Object obj, View view) {
        super(obj, view, 0);
    }
}
