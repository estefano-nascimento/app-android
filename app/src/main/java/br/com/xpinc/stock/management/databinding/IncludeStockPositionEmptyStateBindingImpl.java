package br.com.xpinc.stock.management.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xpinc.stock.management.BR;
import br.com.xpinc.stock.management.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class IncludeStockPositionEmptyStateBindingImpl extends IncludeStockPositionEmptyStateBinding {
    private static final ViewDataBinding.IncludedLayouts FlutterError = null;
    private static final SparseIntArray IsEnabledMessageCompanion;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private final ConstraintLayout WakelockPlusApi;
    private long WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        IsEnabledMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.id.ArtificialStackFrames, 2);
        int i = ToggleMessageCompanion + 77;
        ToggleMessage = i % 128;
        if (i % 2 != 0) {
            int i2 = 90 / 0;
        }
    }

    public IncludeStockPositionEmptyStateBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, FlutterError, IsEnabledMessageCompanion));
    }

    private IncludeStockPositionEmptyStateBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ImageView) objArr[2], (SomaTextView) objArr[1]);
        this.WakelockPlusApiCompanion = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApi = constraintLayout;
        constraintLayout.setTag(null);
        this.ColorUtils.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanion = 2L;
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
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        if (BR.ColorUtils != i) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 73;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        int i5 = Messages_gKt + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        IsEnabledMessage((String) obj);
        return i6 != 0;
    }

    @Override // br.com.xpinc.stock.management.databinding.IncludeStockPositionEmptyStateBinding
    public final void IsEnabledMessage(String str) {
        this.ColorUtilsCompanion = str;
        synchronized (this) {
            this.WakelockPlusApiCompanion |= 1;
        }
        notifyPropertyChanged(BR.ColorUtils);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.WakelockPlusApiCompanion;
            this.WakelockPlusApiCompanion = 0L;
        }
        String str = this.ColorUtilsCompanion;
        if ((j & 3) != 0) {
            TextViewBindingAdapter.setText(this.ColorUtils, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = Messages_gKt + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        return true ^ (i4 % 2 != 0);
    }
}
