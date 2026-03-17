package br.com.xpinc.stock.analysis.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.analysis.R;
import com.xpinc.soma.toggles.SomaRadioButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewWatchlistsBottomSheetBindingImpl extends ViewWatchlistsBottomSheetBinding {
    private static int ArtificialStackFrames = 1;
    private static int ToggleMessage = 0;
    private static final ViewDataBinding.IncludedLayouts ToggleMessageCompanion = null;
    private static int WakelockPlusApi = 1;
    private static final SparseIntArray WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private long Messages_gKt;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanion = sparseIntArray;
        sparseIntArray.put(R.id.IEngagementSignalsCallbackDefault, 1);
        sparseIntArray.put(R.id.ArtificialStackFrames, 2);
        sparseIntArray.put(R.id.ToggleMessage, 3);
        sparseIntArray.put(R.id.ITrustedWebActivityCallback, 4);
        int i = ToggleMessage + 61;
        WakelockPlusApi = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public ViewWatchlistsBottomSheetBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, ToggleMessageCompanion, WakelockPlusApiCompanion));
    }

    private ViewWatchlistsBottomSheetBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaRadioButton) objArr[3], (ConstraintLayout) objArr[0], (SomaTextView) objArr[2], (SomaTextView) objArr[1], (View) objArr[4]);
        this.Messages_gKt = -1L;
        this.IsEnabledMessage.setTag(null);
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
        int i4 = i3 + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ArtificialStackFrames + 83;
        int i5 = i4 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5;
        boolean z = i4 % 2 != 0;
        int i6 = i5 + 81;
        ArtificialStackFrames = i6 % 128;
        if (i6 % 2 != 0) {
            return z;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
