package br.com.xpinc.financeui.bankcontacts.contacts.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financeui.bankcontacts.contacts.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewFinanceChangeLimitBindingImpl extends ViewFinanceChangeLimitBinding {
    private static int ArtificialStackFrames = 1;
    private static final ViewDataBinding.IncludedLayouts FlutterError = null;
    private static final SparseIntArray IsEnabledMessage;
    private static int Messages_gKt = 1;
    private static int ToggleMessage;
    private static int ToggleMessageCompanion;
    private final ConstraintLayout WakelockPlusApi;
    private long WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        IsEnabledMessage = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 1);
        sparseIntArray.put(R.id.WakelockPlusApiCodec, 2);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 3);
        int i = ToggleMessageCompanion + 11;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public ViewFinanceChangeLimitBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, FlutterError, IsEnabledMessage));
    }

    private ViewFinanceChangeLimitBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (LinkText) objArr[3], (SomaTextView) objArr[2], (SomaTextView) objArr[1]);
        this.WakelockPlusApiCompanion = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApi = constraintLayout;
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
        int i3 = ArtificialStackFrames + 97;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessage;
        int i5 = i4 + 75;
        ArtificialStackFrames = i5 % 128;
        boolean z = i5 % 2 == 0;
        int i6 = i4 + 101;
        ArtificialStackFrames = i6 % 128;
        if (i6 % 2 != 0) {
            return z;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
