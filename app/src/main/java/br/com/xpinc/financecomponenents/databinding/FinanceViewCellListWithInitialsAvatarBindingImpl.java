package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class FinanceViewCellListWithInitialsAvatarBindingImpl extends FinanceViewCellListWithInitialsAvatarBinding {
    private static int ArtificialStackFrames = 0;
    private static final ViewDataBinding.IncludedLayouts Messages_gKt = null;
    private static final SparseIntArray WakelockPlusApi;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private final ConstraintLayout ToggleMessage;
    private long ToggleMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApi = sparseIntArray;
        sparseIntArray.put(R.id.ITrustedWebActivityCallback, 1);
        sparseIntArray.put(R.id.RatingCompatStyle, 2);
        sparseIntArray.put(R.id.MediaControllerCompatMediaControllerImpl, 3);
        sparseIntArray.put(R.id.IEngagementSignalsCallbackStubProxy, 4);
        sparseIntArray.put(R.id.ArtificialStackFrames, 5);
        int i = WakelockPlusApiCompanion + 91;
        WakelockPlusApiCompanioncodec2 = i % 128;
        if (i % 2 == 0) {
            int i2 = 62 / 0;
        }
    }

    public FinanceViewCellListWithInitialsAvatarBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, Messages_gKt, WakelockPlusApi));
    }

    private FinanceViewCellListWithInitialsAvatarBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (View) objArr[5], (ImageView) objArr[1], (ImageView) objArr[4], (SomaTextView) objArr[2], (SomaTextView) objArr[3]);
        this.ToggleMessageCompanion = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ToggleMessage = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessageCompanion = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ToggleMessageCompanion != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.ToggleMessageCompanion = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ArtificialStackFrames + 77;
        int i4 = i3 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 27;
        ArtificialStackFrames = i6 % 128;
        if (i6 % 2 == 0) {
            return true;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i5 = i4 + 9;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 111;
        ArtificialStackFrames = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 59 / 0;
        }
        return false;
    }
}
