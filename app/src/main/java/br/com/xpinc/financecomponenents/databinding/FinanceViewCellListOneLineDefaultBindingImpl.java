package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class FinanceViewCellListOneLineDefaultBindingImpl extends FinanceViewCellListOneLineDefaultBinding {
    private static int ArtificialStackFrames = 1;
    private static final ViewDataBinding.IncludedLayouts ColorUtils = null;
    private static final SparseIntArray IsEnabledMessage;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;
    private long ToggleMessage;
    private final ConstraintLayout WakelockPlusApi;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        IsEnabledMessage = sparseIntArray;
        sparseIntArray.put(R.id.IEngagementSignalsCallbackStub, 1);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserServiceCallbackImpl, 2);
        sparseIntArray.put(R.id.IPostMessageService, 3);
        int i = Messages_gKt + 115;
        ToggleMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public FinanceViewCellListOneLineDefaultBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, ColorUtils, IsEnabledMessage));
    }

    private FinanceViewCellListOneLineDefaultBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (AppCompatImageView) objArr[3], (AppCompatImageView) objArr[1], (SomaTextView) objArr[2]);
        this.ToggleMessage = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApi = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessage = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ToggleMessage != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.ToggleMessage = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ArtificialStackFrames + 57;
        int i4 = i3 % 128;
        WakelockPlusApiCompanion = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 23;
        ArtificialStackFrames = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 47 / 0;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ArtificialStackFrames + 25;
        int i5 = i4 % 128;
        WakelockPlusApiCompanion = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 97;
        ArtificialStackFrames = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        throw null;
    }
}
