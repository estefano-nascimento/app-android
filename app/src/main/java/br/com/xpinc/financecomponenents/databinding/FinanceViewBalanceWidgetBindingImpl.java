package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaHideableTextView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class FinanceViewBalanceWidgetBindingImpl extends FinanceViewBalanceWidgetBinding {
    private static int ArtificialStackFrames = 1;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion = null;
    private static int ToggleMessage = 0;
    private static final SparseIntArray ToggleMessageCompanion;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    private long Messages_gKt;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplBase2, 1);
        sparseIntArray.put(R.id.MediaDescriptionCompat1, 2);
        sparseIntArray.put(R.id.ITrustedWebActivityServiceStub, 3);
        int i = WakelockPlusApi + 69;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public FinanceViewBalanceWidgetBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, IsEnabledMessageCompanion, ToggleMessageCompanion));
    }

    private FinanceViewBalanceWidgetBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ConstraintLayout) objArr[0], (AppCompatImageView) objArr[3], (SomaTextView) objArr[1], (SomaHideableTextView) objArr[2]);
        this.Messages_gKt = -1L;
        this.ColorUtilsCompanion.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Messages_gKt = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.Messages_gKt != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.Messages_gKt = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ArtificialStackFrames;
        int i4 = i3 + 95;
        ToggleMessage = i4 % 128;
        boolean z = i4 % 2 == 0;
        int i5 = i3 + 107;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessage + 3;
        int i5 = i4 % 128;
        ArtificialStackFrames = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 5;
        ToggleMessage = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
