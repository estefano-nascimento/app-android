package br.com.xpinc.stock.trading.order.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.trading.order.R;
import br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderFeedbackView;
import br.com.xpinc.stock.widget.card.TradingCountCardView;
import br.com.xpinc.stock.widget.databinding.TradingCountCardLoadingBinding;
import br.com.xpinc.stock.widget.xpviewcomponents.XPStatusView;
import br.com.xpinc.stock.widget.xpviewcomponents.banner.ServiceDialog;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class StockTradingOrderFragmentBinding extends ViewDataBinding {
    private static int ArtificialStackFrames = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    public final LinearLayoutCompat ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final StockTradingOrderFeedbackView FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final ServiceDialog IsEnabledMessageCompanion;
    public final RecyclerView Messages_gKt;
    public final XPStatusView ToggleMessage;
    public final FrameLayout ToggleMessageCompanion;
    public final LinearLayoutCompat WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCodec;
    public final TradingCountCardLoadingBinding WakelockPlusApiCompanion;
    public final RecyclerView WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final TradingCountCardView WakelockPlusApiCompanionExternalSyntheticLambda1;

    protected StockTradingOrderFragmentBinding(Object obj, View view, ConstraintLayout constraintLayout, LinearLayoutCompat linearLayoutCompat, SomaTextView somaTextView, ServiceDialog serviceDialog, StockTradingOrderFeedbackView stockTradingOrderFeedbackView, XPStatusView xPStatusView, LinearLayoutCompat linearLayoutCompat2, FrameLayout frameLayout, TradingCountCardLoadingBinding tradingCountCardLoadingBinding, RecyclerView recyclerView, RecyclerView recyclerView2, TradingCountCardView tradingCountCardView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtils = linearLayoutCompat;
        this.ColorUtilsCompanion = somaTextView;
        this.IsEnabledMessageCompanion = serviceDialog;
        this.FlutterError = stockTradingOrderFeedbackView;
        this.ToggleMessage = xPStatusView;
        this.WakelockPlusApi = linearLayoutCompat2;
        this.ToggleMessageCompanion = frameLayout;
        this.WakelockPlusApiCompanion = tradingCountCardLoadingBinding;
        this.Messages_gKt = recyclerView;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = recyclerView2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = tradingCountCardView;
        this.WakelockPlusApiCodec = somaTextView2;
    }

    public static StockTradingOrderFragmentBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 69;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderFragmentBinding stockTradingOrderFragmentBindingIsEnabledMessage = IsEnabledMessage(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
        int i4 = WakelockPlusApiCompanioncodec2 + 105;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingOrderFragmentBindingIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Deprecated
    private static StockTradingOrderFragmentBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 41;
        ArtificialStackFrames = i2 % 128;
        return (StockTradingOrderFragmentBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ColorUtilsCompanion, viewGroup, i2 % 2 != 0, obj);
    }
}
