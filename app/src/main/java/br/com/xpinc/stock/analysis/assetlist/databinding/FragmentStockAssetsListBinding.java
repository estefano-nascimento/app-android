package br.com.xpinc.stock.analysis.assetlist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.stock.analysis.assetlist.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentStockAssetsListBinding extends ViewDataBinding {
    private static int ColorUtils = 0;
    private static int ToggleMessage = 1;
    public final ConstraintLayout ColorUtilsCompanion;
    public final StockAssetsListLoadingStateBinding FlutterError;
    public final RecyclerView IsEnabledMessage;
    public final SomaXpFeedbackMessageView IsEnabledMessageCompanion;

    protected FragmentStockAssetsListBinding(Object obj, View view, ConstraintLayout constraintLayout, SomaXpFeedbackMessageView somaXpFeedbackMessageView, StockAssetsListLoadingStateBinding stockAssetsListLoadingStateBinding, RecyclerView recyclerView) {
        super(obj, view, 1);
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessageCompanion = somaXpFeedbackMessageView;
        this.FlutterError = stockAssetsListLoadingStateBinding;
        this.IsEnabledMessage = recyclerView;
    }

    public static FragmentStockAssetsListBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return ColorUtilsCompanion(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    private static FragmentStockAssetsListBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FragmentStockAssetsListBinding fragmentStockAssetsListBinding = (FragmentStockAssetsListBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ColorUtils, viewGroup, false, obj);
        int i4 = ToggleMessage + 17;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return fragmentStockAssetsListBinding;
    }
}
