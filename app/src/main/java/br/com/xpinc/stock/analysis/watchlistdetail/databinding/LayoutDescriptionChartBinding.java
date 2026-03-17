package br.com.xpinc.stock.analysis.watchlistdetail.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.ChartDescription;
import br.com.xpinc.stock.widget.xpviewcomponents.XPTitleDescriptionRowView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class LayoutDescriptionChartBinding extends ViewDataBinding {
    public final XPTitleDescriptionRowView ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final XPTitleDescriptionRowView FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final XPTitleDescriptionRowView IsEnabledMessageCompanion;
    public final View Messages_gKt;

    @Bindable
    protected ChartDescription ToggleMessage;
    public final XPTitleDescriptionRowView ToggleMessageCompanion;
    public final XPTitleDescriptionRowView WakelockPlusApi;
    public final XPTitleDescriptionRowView WakelockPlusApiCompanion;

    public abstract void ColorUtils(ChartDescription chartDescription);

    protected LayoutDescriptionChartBinding(Object obj, View view, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, XPTitleDescriptionRowView xPTitleDescriptionRowView, XPTitleDescriptionRowView xPTitleDescriptionRowView2, XPTitleDescriptionRowView xPTitleDescriptionRowView3, XPTitleDescriptionRowView xPTitleDescriptionRowView4, XPTitleDescriptionRowView xPTitleDescriptionRowView5, XPTitleDescriptionRowView xPTitleDescriptionRowView6, View view2) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessage = constraintLayout2;
        this.ColorUtils = xPTitleDescriptionRowView;
        this.IsEnabledMessageCompanion = xPTitleDescriptionRowView2;
        this.FlutterError = xPTitleDescriptionRowView3;
        this.ToggleMessageCompanion = xPTitleDescriptionRowView4;
        this.WakelockPlusApi = xPTitleDescriptionRowView5;
        this.WakelockPlusApiCompanion = xPTitleDescriptionRowView6;
        this.Messages_gKt = view2;
    }
}
