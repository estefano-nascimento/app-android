package br.com.xpinc.financeui.bankcontacts.contacts.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financeui.bankcontacts.contacts.R;
import com.xpinc.soma.cells.SomaCellItemView;

/* JADX INFO: loaded from: classes3.dex */
public class BankContactDeletableItemViewBindingImpl extends BankContactDeletableItemViewBinding {
    private static final ViewDataBinding.IncludedLayouts ColorUtils = null;
    private static final SparseIntArray IsEnabledMessageCompanion;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion = 1;
    private long IsEnabledMessage;
    private final RelativeLayout ToggleMessage;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        IsEnabledMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 1);
        sparseIntArray.put(R.id.ToggleMessageCompanion, 2);
        int i = Messages_gKt + 103;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 16 / 0;
        }
    }

    public BankContactDeletableItemViewBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, ColorUtils, IsEnabledMessageCompanion));
    }

    private BankContactDeletableItemViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (AppCompatImageView) objArr[2], (SomaCellItemView) objArr[1]);
        this.IsEnabledMessage = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.ToggleMessage = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.IsEnabledMessage = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.IsEnabledMessage != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.IsEnabledMessage = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 1;
        int i4 = i3 % 128;
        WakelockPlusApi = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 59;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessageCompanion + 115;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }
}
