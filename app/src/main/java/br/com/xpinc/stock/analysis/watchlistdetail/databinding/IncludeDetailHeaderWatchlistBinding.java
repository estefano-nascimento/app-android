package br.com.xpinc.stock.analysis.watchlistdetail.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.analysis.watchlistdetail.domain.model.WatchlistDetail;
import br.com.xpinc.stock.widget.xpviewcomponents.textview.XpTwoLineItemView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class IncludeDetailHeaderWatchlistBinding extends ViewDataBinding {
    public final View ColorUtils;
    public final XpTwoLineItemView ColorUtilsCompanion;
    public final View FlutterError;
    public final View IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    public final XpTwoLineItemView Messages_gKt;

    @Bindable
    protected Boolean ToggleMessage;
    public final XpTwoLineItemView ToggleMessageCompanion;

    @Bindable
    protected WatchlistDetail WakelockPlusApi;
    public final XpTwoLineItemView WakelockPlusApiCompanion;
    public final XpTwoLineItemView WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final XpTwoLineItemView WakelockPlusApiCompanionExternalSyntheticLambda1;

    public abstract void ColorUtils(WatchlistDetail watchlistDetail);

    public abstract void IsEnabledMessageCompanion(Boolean bool);

    protected IncludeDetailHeaderWatchlistBinding(Object obj, View view, XpTwoLineItemView xpTwoLineItemView, View view2, View view3, View view4, View view5, XpTwoLineItemView xpTwoLineItemView2, XpTwoLineItemView xpTwoLineItemView3, XpTwoLineItemView xpTwoLineItemView4, XpTwoLineItemView xpTwoLineItemView5, XpTwoLineItemView xpTwoLineItemView6) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = xpTwoLineItemView;
        this.FlutterError = view2;
        this.IsEnabledMessageCompanion = view3;
        this.IsEnabledMessage = view4;
        this.ColorUtils = view5;
        this.Messages_gKt = xpTwoLineItemView2;
        this.ToggleMessageCompanion = xpTwoLineItemView3;
        this.WakelockPlusApiCompanion = xpTwoLineItemView4;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = xpTwoLineItemView5;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = xpTwoLineItemView6;
    }
}
