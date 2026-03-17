package br.com.xpinc.stock.commonsui.characteristic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.commonsui.characteristic.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class StockCharacteristicItemBindingImpl extends StockCharacteristicItemBinding {
    private static final ViewDataBinding.IncludedLayouts ColorUtils = null;
    private static final SparseIntArray FlutterError;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    private long ColorUtilsCompanion;
    private final ConstraintLayout Messages_gKt;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        FlutterError = sparseIntArray;
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 1);
        sparseIntArray.put(R.id.ColorUtils, 2);
        int i = ToggleMessageCompanion + 91;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public StockCharacteristicItemBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, ColorUtils, FlutterError));
    }

    private StockCharacteristicItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaTextView) objArr[2], (SomaTextView) objArr[1]);
        this.ColorUtilsCompanion = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.Messages_gKt = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ColorUtilsCompanion = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ColorUtilsCompanion != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.ColorUtilsCompanion = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion;
        int i4 = i3 + 51;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 97;
        ToggleMessage = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanion;
        int i5 = i4 + 125;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 25;
        ToggleMessage = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
