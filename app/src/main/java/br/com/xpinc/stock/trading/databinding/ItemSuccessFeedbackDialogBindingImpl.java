package br.com.xpinc.stock.trading.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.trading.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public class ItemSuccessFeedbackDialogBindingImpl extends ItemSuccessFeedbackDialogBinding {
    private static final SparseIntArray ColorUtils;
    private static final ViewDataBinding.IncludedLayouts ColorUtilsCompanion = null;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    private long FlutterError;
    private final ConstraintLayout ToggleMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ColorUtils = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApiCompanioncodec2, 1);
        sparseIntArray.put(R.id.IPostMessageServiceStubProxy, 2);
        int i = WakelockPlusApi + 107;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public ItemSuccessFeedbackDialogBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, ColorUtilsCompanion, ColorUtils));
    }

    private ItemSuccessFeedbackDialogBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaTextView) objArr[1], (SomaTextView) objArr[2]);
        this.FlutterError = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ToggleMessageCompanion = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.FlutterError = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.FlutterError != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.FlutterError = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 59;
        int i4 = i3 % 128;
        Messages_gKt = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 49;
        ToggleMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return true;
        }
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = Messages_gKt;
        int i5 = i4 + 49;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 35;
        ToggleMessage = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 3 / 0;
        }
        return false;
    }
}
