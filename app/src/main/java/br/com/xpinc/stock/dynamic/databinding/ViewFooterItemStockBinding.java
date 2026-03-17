package br.com.xpinc.stock.dynamic.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.dynamic.data.model.FooterItemVO;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewFooterItemStockBinding extends ViewDataBinding {
    public final SomaTextView ColorUtils;

    @Bindable
    protected FooterItemVO ColorUtilsCompanion;
    public final SomaTextView IsEnabledMessage;

    public abstract void IsEnabledMessageCompanion(FooterItemVO footerItemVO);

    protected ViewFooterItemStockBinding(Object obj, View view, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.IsEnabledMessage = somaTextView;
        this.ColorUtils = somaTextView2;
    }
}
