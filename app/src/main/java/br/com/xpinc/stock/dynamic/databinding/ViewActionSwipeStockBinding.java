package br.com.xpinc.stock.dynamic.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.dynamic.data.model.ButtonVO;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewActionSwipeStockBinding extends ViewDataBinding {
    public final ConstraintLayout ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final SomaTextView FlutterError;

    @Bindable
    protected ButtonVO IsEnabledMessage;

    public abstract void FlutterError(ButtonVO buttonVO);

    protected ViewActionSwipeStockBinding(Object obj, View view, SomaTextView somaTextView, ImageView imageView, ConstraintLayout constraintLayout) {
        super(obj, view, 0);
        this.FlutterError = somaTextView;
        this.ColorUtilsCompanion = imageView;
        this.ColorUtils = constraintLayout;
    }
}
