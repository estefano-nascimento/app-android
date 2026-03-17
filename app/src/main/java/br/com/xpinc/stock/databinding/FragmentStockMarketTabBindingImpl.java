package br.com.xpinc.stock.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.stock.R;
import br.com.xpinc.stock.widget.xpviewcomponents.XPViewPager;
import com.xpinc.soma.tablayout.SomaTabLayout;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentStockMarketTabBindingImpl extends FragmentStockMarketTabBinding {
    private static final ViewDataBinding.IncludedLayouts ColorUtilsCompanion = null;
    private static final SparseIntArray ToggleMessageCompanion;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final LinearLayout Messages_gKt;
    private long ToggleMessage;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.id.Messages_gKt, 1);
        sparseIntArray.put(R.id.IsEnabledMessage, 2);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 3);
        sparseIntArray.put(R.id.ColorUtils, 4);
        int i = WakelockPlusApi + 43;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public FragmentStockMarketTabBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, ColorUtilsCompanion, ToggleMessageCompanion));
    }

    private FragmentStockMarketTabBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaXpFeedbackMessageView) objArr[4], (SomaTabLayout) objArr[2], (SomaToolbar) objArr[1], (XPViewPager) objArr[3]);
        this.ToggleMessage = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.Messages_gKt = linearLayout;
        linearLayout.setTag(null);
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
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i4 = i3 + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 16 / 0;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        return i4 % 2 == 0;
    }
}
