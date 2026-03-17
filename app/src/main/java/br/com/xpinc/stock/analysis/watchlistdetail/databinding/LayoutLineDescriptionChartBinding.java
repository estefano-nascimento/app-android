package br.com.xpinc.stock.analysis.watchlistdetail.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.ChartDescription;
import br.com.xpinc.stock.widget.xpviewcomponents.XPTitleDescriptionRowView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class LayoutLineDescriptionChartBinding extends ViewDataBinding {
    public final XPTitleDescriptionRowView ColorUtils;
    public final XPTitleDescriptionRowView ColorUtilsCompanion;
    public final XPTitleDescriptionRowView FlutterError;

    @Bindable
    protected ChartDescription IsEnabledMessageCompanion;

    public abstract void FlutterError(ChartDescription chartDescription);

    protected LayoutLineDescriptionChartBinding(Object obj, View view, XPTitleDescriptionRowView xPTitleDescriptionRowView, XPTitleDescriptionRowView xPTitleDescriptionRowView2, XPTitleDescriptionRowView xPTitleDescriptionRowView3) {
        super(obj, view, 0);
        this.FlutterError = xPTitleDescriptionRowView;
        this.ColorUtils = xPTitleDescriptionRowView2;
        this.ColorUtilsCompanion = xPTitleDescriptionRowView3;
    }
}
