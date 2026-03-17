package br.com.xpinc.stock.home.investment.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.home.investment.R;
import br.com.xpinc.stock.widget.xpviewcomponents.XPUnderButtonStock;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class InvestmentWatchlistSelectionBinding extends ViewDataBinding {
    private static int FlutterError = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final RecyclerView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final XPUnderButtonStock IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;

    protected InvestmentWatchlistSelectionBinding(Object obj, View view, ConstraintLayout constraintLayout, RecyclerView recyclerView, SomaTextView somaTextView, XPUnderButtonStock xPUnderButtonStock) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = constraintLayout;
        this.ColorUtils = recyclerView;
        this.ColorUtilsCompanion = somaTextView;
        this.IsEnabledMessage = xPUnderButtonStock;
    }

    public static InvestmentWatchlistSelectionBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        InvestmentWatchlistSelectionBinding investmentWatchlistSelectionBindingColorUtils = ColorUtils(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent());
        int i4 = WakelockPlusApiCompanion + 113;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return investmentWatchlistSelectionBindingColorUtils;
    }

    @Deprecated
    private static InvestmentWatchlistSelectionBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        InvestmentWatchlistSelectionBinding investmentWatchlistSelectionBinding = (InvestmentWatchlistSelectionBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ColorUtils, viewGroup, true, obj);
        int i4 = FlutterError + 5;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 16 / 0;
        }
        return investmentWatchlistSelectionBinding;
    }
}
