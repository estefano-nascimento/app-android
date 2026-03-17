package br.com.xpinc.financeui.bankcontacts.contacts.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financeui.bankcontacts.contacts.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewFinanceItemContactHeaderBindingImpl extends ViewFinanceItemContactHeaderBinding {
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion = null;
    private static int Messages_gKt = 1;
    private static final SparseIntArray ToggleMessageCompanion;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private final ConstraintLayout ToggleMessage;
    private long WakelockPlusApi;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.id.ColorUtilsCompanion, 1);
        sparseIntArray.put(R.id.ICustomTabsCallbackDefault, 2);
        sparseIntArray.put(R.id.ICustomTabsCallback, 3);
        sparseIntArray.put(R.id.CoroutineDebuggingKt, 4);
        int i = WakelockPlusApiCompanion + 65;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public ViewFinanceItemContactHeaderBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, IsEnabledMessageCompanion, ToggleMessageCompanion));
    }

    private ViewFinanceItemContactHeaderBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ImageView) objArr[1], (SomaTextView) objArr[2], (SomaTextView) objArr[4], (SomaTextView) objArr[3]);
        this.WakelockPlusApi = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ToggleMessage = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApi = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApi != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.WakelockPlusApi = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanioncodec2 + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        return i3 % 2 != 0;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanioncodec2;
        int i5 = i4 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
