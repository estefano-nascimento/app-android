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
public class ViewOpenBankingPaymentStatusCellListBindingImpl extends ViewOpenBankingPaymentStatusCellListBinding {
    private static final ViewDataBinding.IncludedLayouts FlutterError = null;
    private static final SparseIntArray IsEnabledMessage;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanion;
    private long Messages_gKt;
    private final ConstraintLayout WakelockPlusApi;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        IsEnabledMessage = sparseIntArray;
        sparseIntArray.put(R.id.ITrustedWebActivityCallbackDefault, 1);
        sparseIntArray.put(R.id.MediaBrowserCompatSearchCallback, 2);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplApi212, 3);
        int i = WakelockPlusApiCompanion + 79;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    public ViewOpenBankingPaymentStatusCellListBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, FlutterError, IsEnabledMessage));
    }

    private ViewOpenBankingPaymentStatusCellListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (AppCompatImageView) objArr[1], (SomaTextView) objArr[3], (SomaTextView) objArr[2]);
        this.Messages_gKt = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApi = constraintLayout;
        constraintLayout.setTag(null);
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
        int i3 = WakelockPlusApiCodec;
        int i4 = i3 + 7;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 57;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return true;
        }
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessageCompanion + 23;
        int i5 = i4 % 128;
        WakelockPlusApiCodec = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 123;
        ToggleMessageCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        throw null;
    }
}
