package br.com.xpinc.stock.dynamic.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.dynamic.data.model.ExchangeItemVO;
import br.com.xpinc.stock.dynamic.domain.ActionControl;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewDynamicExchangeItemStockBinding extends ViewDataBinding {

    @Bindable
    protected ActionControl ColorUtils;

    @Bindable
    protected ExchangeItemVO ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final LineChartView IsEnabledMessage;
    public final CardView IsEnabledMessageCompanion;
    public final ImageView Messages_gKt;
    public final TextView ToggleMessage;
    public final ShimmerFrameLayout ToggleMessageCompanion;
    public final TextView WakelockPlusApi;
    public final TextView WakelockPlusApiCodec;
    public final TextView WakelockPlusApiCompanion;
    public final TextView WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final View WakelockPlusApiCompanionExternalSyntheticLambda1;

    protected ViewDynamicExchangeItemStockBinding(Object obj, View view, CardView cardView, LineChartView lineChartView, ConstraintLayout constraintLayout, ShimmerFrameLayout shimmerFrameLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, View view2) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = cardView;
        this.IsEnabledMessage = lineChartView;
        this.FlutterError = constraintLayout;
        this.ToggleMessageCompanion = shimmerFrameLayout;
        this.Messages_gKt = imageView;
        this.WakelockPlusApiCompanion = textView;
        this.ToggleMessage = textView2;
        this.WakelockPlusApi = textView3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = textView4;
        this.WakelockPlusApiCodec = textView5;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = view2;
    }
}
