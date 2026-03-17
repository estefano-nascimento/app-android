package br.com.xpinc.stock.trading.externalorder.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.webkit.WebView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.stock.trading.externalorder.R;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityStockTradingExternalOrderBindingImpl extends ActivityStockTradingExternalOrderBinding {
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion = null;
    private static int Messages_gKt = 1;
    private static final SparseIntArray WakelockPlusApi;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private long ToggleMessage;
    private final ConstraintLayout ToggleMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApi = sparseIntArray;
        sparseIntArray.put(R.id.ColorUtils, 1);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 2);
        sparseIntArray.put(R.id.ToggleMessageCompanion, 3);
        sparseIntArray.put(R.id.IsEnabledMessage, 4);
        int i = WakelockPlusApiCompanion + 21;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public ActivityStockTradingExternalOrderBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, IsEnabledMessageCompanion, WakelockPlusApi));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private ActivityStockTradingExternalOrderBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        IncludeStockTradingExternalOrderLoadingBinding includeStockTradingExternalOrderLoadingBindingColorUtilsCompanion;
        SomaXpFeedbackMessageView somaXpFeedbackMessageView = (SomaXpFeedbackMessageView) objArr[4];
        Object obj = objArr[1];
        if (obj != null) {
            int i = WakelockPlusApiCompanioncodec2 + 21;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
            int i2 = i % 2;
            int i3 = 2 % 2;
            includeStockTradingExternalOrderLoadingBindingColorUtilsCompanion = IncludeStockTradingExternalOrderLoadingBinding.ColorUtilsCompanion((View) obj);
        } else {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            includeStockTradingExternalOrderLoadingBindingColorUtilsCompanion = null;
        }
        super(dataBindingComponent, view, somaXpFeedbackMessageView, includeStockTradingExternalOrderLoadingBindingColorUtilsCompanion, (SomaToolbar) objArr[2], (WebView) objArr[3]);
        this.ToggleMessage = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ToggleMessageCompanion = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessage = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ToggleMessage != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.ToggleMessage = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 41;
        int i4 = i3 % 128;
        WakelockPlusApiCompanioncodec2 = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        if (i6 % 2 != 0) {
            return true;
        }
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        return i4 % 2 != 0;
    }
}
