package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class FinanceItemCellBankStatementItemBindingImpl extends FinanceItemCellBankStatementItemBinding {
    private static int ArtificialStackFrames = 0;
    private static final SparseIntArray ToggleMessage;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApi = null;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private long WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessage = sparseIntArray;
        sparseIntArray.put(R.id.IMediaSession_Parcel, 1);
        sparseIntArray.put(R.id.IMediaSessionStub, 2);
        sparseIntArray.put(R.id.MediaControllerCompatCallbackMediaControllerCallbackApi21, 3);
        sparseIntArray.put(R.id.MediaControllerCompatCallback, 4);
        sparseIntArray.put(R.id.ICustomTabsServiceDefault, 5);
        sparseIntArray.put(R.id.ArtificialStackFrames, 6);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        ArtificialStackFrames = i % 128;
        if (i % 2 != 0) {
            int i2 = 23 / 0;
        }
    }

    public FinanceItemCellBankStatementItemBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 7, WakelockPlusApi, ToggleMessage));
    }

    private FinanceItemCellBankStatementItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (View) objArr[6], (Guideline) objArr[5], (ConstraintLayout) objArr[0], (SomaTextView) objArr[3], (SomaTextView) objArr[1], (SomaTextView) objArr[4], (SomaTextView) objArr[2]);
        this.WakelockPlusApiCompanion = -1L;
        this.ColorUtils.setTag(null);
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
        int i3 = WakelockPlusApiCodec;
        int i4 = i3 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCodec + 105;
        int i5 = i4 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 17;
        WakelockPlusApiCodec = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
