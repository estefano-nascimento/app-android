package br.com.xpinc.stock.widget.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.widget.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public class ItemOverviewBindingImpl extends ItemOverviewBinding {
    private static final ViewDataBinding.IncludedLayouts ColorUtils = null;
    private static final SparseIntArray FlutterError;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    private long ColorUtilsCompanion;
    private final ConstraintLayout ToggleMessage;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        FlutterError = sparseIntArray;
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1, 1);
        sparseIntArray.put(R.id.MediaBrowserCompatSubscription, 2);
        int i = WakelockPlusApi + 31;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public ItemOverviewBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, ColorUtils, FlutterError));
    }

    private ItemOverviewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaTextView) objArr[1], (SomaTextView) objArr[2]);
        this.ColorUtilsCompanion = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ToggleMessage = constraintLayout;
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
        int i3 = ToggleMessageCompanion + 95;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanion;
        int i5 = i4 + 103;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 97;
        ToggleMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
