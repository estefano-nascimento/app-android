package br.com.xpinc.stock.trading.termtrading.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.trading.termtrading.R;
import com.xpinc.soma.toggles.SomaRadioButton;

/* JADX INFO: loaded from: classes4.dex */
public abstract class StockTradingTermTradeItemBinding extends ViewDataBinding {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    public final AppCompatTextView ArtificialStackFrames;
    public final LinearLayoutCompat ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final AppCompatTextView FlutterError;
    public final LinearLayoutCompat IsEnabledMessage;
    public final LinearLayoutCompat IsEnabledMessageCompanion;
    public final AppCompatTextView Messages_gKt;
    public final AppCompatTextView ToggleMessage;
    public final AppCompatTextView ToggleMessageCompanion;
    public final SomaRadioButton WakelockPlusApi;
    public final AppCompatTextView WakelockPlusApiCompanion;
    public final AppCompatTextView WakelockPlusApiCompanionExternalSyntheticLambda0;

    protected StockTradingTermTradeItemBinding(Object obj, View view, ConstraintLayout constraintLayout, LinearLayoutCompat linearLayoutCompat, LinearLayoutCompat linearLayoutCompat2, LinearLayoutCompat linearLayoutCompat3, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, SomaRadioButton somaRadioButton, AppCompatTextView appCompatTextView4, AppCompatTextView appCompatTextView5, AppCompatTextView appCompatTextView6, AppCompatTextView appCompatTextView7) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = constraintLayout;
        this.ColorUtils = linearLayoutCompat;
        this.IsEnabledMessage = linearLayoutCompat2;
        this.IsEnabledMessageCompanion = linearLayoutCompat3;
        this.FlutterError = appCompatTextView;
        this.Messages_gKt = appCompatTextView2;
        this.WakelockPlusApiCompanion = appCompatTextView3;
        this.WakelockPlusApi = somaRadioButton;
        this.ToggleMessage = appCompatTextView4;
        this.ToggleMessageCompanion = appCompatTextView5;
        this.ArtificialStackFrames = appCompatTextView6;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = appCompatTextView7;
    }

    public static StockTradingTermTradeItemBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 39;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        StockTradingTermTradeItemBinding stockTradingTermTradeItemBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 113;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingTermTradeItemBindingColorUtilsCompanion;
        }
        throw null;
    }

    @Deprecated
    private static StockTradingTermTradeItemBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        StockTradingTermTradeItemBinding stockTradingTermTradeItemBinding = (StockTradingTermTradeItemBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ColorUtils, viewGroup, true, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 33;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 34 / 0;
        }
        return stockTradingTermTradeItemBinding;
    }
}
