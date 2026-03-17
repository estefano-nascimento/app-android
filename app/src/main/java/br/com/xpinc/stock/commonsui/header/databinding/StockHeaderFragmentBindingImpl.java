package br.com.xpinc.stock.commonsui.header.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.commonsui.header.R;
import br.com.xpinc.stock.widget.xpviewcomponents.textview.XpTwoLineItemView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class StockHeaderFragmentBindingImpl extends StockHeaderFragmentBinding {
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion = null;
    private static int Messages_gKt = 1;
    private static final SparseIntArray ToggleMessageCompanion;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private final ConstraintLayout ToggleMessage;
    private long WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.id.FlutterError, 1);
        sparseIntArray.put(R.id.ColorUtilsCompanion, 2);
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 3);
        sparseIntArray.put(R.id.IsEnabledMessage, 4);
        int i = Messages_gKt + 43;
        WakelockPlusApi = i % 128;
        if (i % 2 != 0) {
            int i2 = 12 / 0;
        }
    }

    public StockHeaderFragmentBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, IsEnabledMessageCompanion, ToggleMessageCompanion));
    }

    private StockHeaderFragmentBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaTextView) objArr[1], (XpTwoLineItemView) objArr[3], (XpTwoLineItemView) objArr[2], (XpTwoLineItemView) objArr[4]);
        this.WakelockPlusApiCompanion = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ToggleMessage = constraintLayout;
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
        int i3 = WakelockPlusApiCompanioncodec2;
        int i4 = i3 + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 21 / 0;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i5 = i4 + 115;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 41;
        WakelockPlusApiCompanioncodec2 = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
