package br.com.xpinc.stock.trading.tradinginformation.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.trading.tradinginformation.R;
import br.com.xpinc.stock.widget.xpviewcomponents.textview.XpTwoLineItemView;

/* JADX INFO: loaded from: classes4.dex */
public class StockTradingInformationFragmentBindingImpl extends StockTradingInformationFragmentBinding {
    private static final SparseIntArray ColorUtilsCompanion;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessage = null;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private final ConstraintLayout Messages_gKt;
    private long WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ColorUtilsCompanion = sparseIntArray;
        sparseIntArray.put(R.id.IsEnabledMessage, 1);
        sparseIntArray.put(R.id.ColorUtilsCompanion, 2);
        sparseIntArray.put(R.id.ColorUtils, 3);
        int i = WakelockPlusApi + 79;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public StockTradingInformationFragmentBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, IsEnabledMessage, ColorUtilsCompanion));
    }

    private StockTradingInformationFragmentBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (XpTwoLineItemView) objArr[3], (XpTwoLineItemView) objArr[1], (View) objArr[2]);
        this.WakelockPlusApiCompanion = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.Messages_gKt = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanion = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanion != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.WakelockPlusApiCompanion = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i4 = i3 + 47;
        ToggleMessage = i4 % 128;
        boolean z = i4 % 2 == 0;
        int i5 = i3 + 25;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 73 / 0;
        }
        return z;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessage;
        int i5 = i4 + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        boolean z = !(i5 % 2 != 0);
        int i6 = i4 + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
        int i7 = i6 % 2;
        return z;
    }
}
