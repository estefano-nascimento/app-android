package br.com.xpinc.stock.trading.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.trading.R;
import br.com.xpinc.stock.trading.newturbotrade.terms.presentation.binding.BindingAdapter;
import br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityStockTurboTradingTermsBindingImpl extends ActivityStockTurboTradingTermsBinding {
    private static int ArtificialStackFrames = 1;
    private static int ToggleMessage = 0;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApi = null;
    private static final SparseIntArray WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private final ConstraintLayout Messages_gKt;
    private long ToggleMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanion = sparseIntArray;
        sparseIntArray.put(R.id.IEngagementSignalsCallback_Parcel, 2);
        sparseIntArray.put(R.id.IPostMessageService_Parcel, 3);
        sparseIntArray.put(R.id.ICustomTabsServiceDefault, 4);
        sparseIntArray.put(R.id.FlutterError, 5);
        int i = ToggleMessage + 115;
        ArtificialStackFrames = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public ActivityStockTurboTradingTermsBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, WakelockPlusApi, WakelockPlusApiCompanion));
    }

    private ActivityStockTurboTradingTermsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (XPButtonStock) objArr[5], (View) objArr[4], (SomaToolbar) objArr[2], (SomaTextView) objArr[1], (SomaTextView) objArr[3]);
        this.ToggleMessageCompanion = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.Messages_gKt = constraintLayout;
        constraintLayout.setTag(null);
        this.IsEnabledMessageCompanion.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessageCompanion = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ToggleMessageCompanion != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.ToggleMessageCompanion;
            this.ToggleMessageCompanion = 0L;
        }
        if ((j & 1) != 0) {
            BindingAdapter.ColorUtils(this.IsEnabledMessageCompanion, "terms.txt");
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 39;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        return i3 % 2 != 0;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i5 = i4 + 33;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 73;
        WakelockPlusApiCompanioncodec2 = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        throw null;
    }
}
