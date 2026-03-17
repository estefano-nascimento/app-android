package br.com.xpinc.stock.management.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class IncludeStockPositionEmptyStateBinding extends ViewDataBinding {
    public final SomaTextView ColorUtils;

    @Bindable
    protected String ColorUtilsCompanion;
    public final ImageView IsEnabledMessage;

    public abstract void IsEnabledMessage(String str);

    protected IncludeStockPositionEmptyStateBinding(Object obj, View view, ImageView imageView, SomaTextView somaTextView) {
        super(obj, view, 0);
        this.IsEnabledMessage = imageView;
        this.ColorUtils = somaTextView;
    }
}
