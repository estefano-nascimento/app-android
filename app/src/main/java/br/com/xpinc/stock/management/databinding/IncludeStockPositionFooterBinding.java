package br.com.xpinc.stock.management.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel;
import br.com.xpinc.stock.widget.xpviewcomponents.textview.XpTwoLineItemView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class IncludeStockPositionFooterBinding extends ViewDataBinding {
    public final XpTwoLineItemView ColorUtils;
    public final View ColorUtilsCompanion;
    public final XpTwoLineItemView FlutterError;
    public final AppCompatImageView IsEnabledMessage;

    @Bindable
    protected StockPositionFragmentViewModel IsEnabledMessageCompanion;

    public abstract void IsEnabledMessageCompanion(StockPositionFragmentViewModel stockPositionFragmentViewModel);

    protected IncludeStockPositionFooterBinding(Object obj, View view, XpTwoLineItemView xpTwoLineItemView, XpTwoLineItemView xpTwoLineItemView2, AppCompatImageView appCompatImageView, View view2) {
        super(obj, view, 1);
        this.FlutterError = xpTwoLineItemView;
        this.ColorUtils = xpTwoLineItemView2;
        this.IsEnabledMessage = appCompatImageView;
        this.ColorUtilsCompanion = view2;
    }
}
