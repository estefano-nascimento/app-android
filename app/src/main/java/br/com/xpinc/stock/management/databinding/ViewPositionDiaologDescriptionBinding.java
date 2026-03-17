package br.com.xpinc.stock.management.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewPositionDiaologDescriptionBinding extends ViewDataBinding {

    @Bindable
    protected StockPositionFragmentViewModel ColorUtils;
    public final ImageView IsEnabledMessageCompanion;

    public abstract void ColorUtils(StockPositionFragmentViewModel stockPositionFragmentViewModel);

    protected ViewPositionDiaologDescriptionBinding(Object obj, View view, ImageView imageView) {
        super(obj, view, 2);
        this.IsEnabledMessageCompanion = imageView;
    }
}
