package br.com.xpinc.stock.dynamic.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.dynamic.data.model.BookVO;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewDynamicBookTradingItemStockBinding extends ViewDataBinding {
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final SomaTextView IsEnabledMessage;

    @Bindable
    protected BookVO IsEnabledMessageCompanion;
    public final ConstraintLayout ToggleMessageCompanion;

    protected ViewDynamicBookTradingItemStockBinding(Object obj, View view, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaTextView somaTextView4, ConstraintLayout constraintLayout) {
        super(obj, view, 0);
        this.FlutterError = somaTextView;
        this.ColorUtilsCompanion = somaTextView2;
        this.ColorUtils = somaTextView3;
        this.IsEnabledMessage = somaTextView4;
        this.ToggleMessageCompanion = constraintLayout;
    }
}
