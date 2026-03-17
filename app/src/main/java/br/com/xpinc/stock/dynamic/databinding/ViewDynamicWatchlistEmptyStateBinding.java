package br.com.xpinc.stock.dynamic.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewDynamicWatchlistEmptyStateBinding extends ViewDataBinding {

    @Bindable
    protected SimpleVO FlutterError;

    public abstract void ColorUtils(SimpleVO simpleVO);

    protected ViewDynamicWatchlistEmptyStateBinding(Object obj, View view) {
        super(obj, view, 0);
    }
}
