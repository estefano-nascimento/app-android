package br.com.xpinc.stock.widget.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.widget.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public class BottomSheetOutdatedProfileBindingImpl extends BottomSheetOutdatedProfileBinding {
    private static final SparseIntArray Messages_gKt;
    private static int ToggleMessageCompanion = 0;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApi = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private final ConstraintLayout ToggleMessage;
    private long WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Messages_gKt = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApiCompanioncodec2, 1);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaItem1, 2);
        sparseIntArray.put(R.id.MediaBrowserCompatItemCallback, 3);
        sparseIntArray.put(R.id.Messages_gKt, 4);
        sparseIntArray.put(R.id.ColorUtils, 5);
        int i = ToggleMessageCompanion + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        if (i % 2 == 0) {
            int i2 = 42 / 0;
        }
    }

    public BottomSheetOutdatedProfileBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, WakelockPlusApi, Messages_gKt));
    }

    private BottomSheetOutdatedProfileBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaButton) objArr[5], (SomaCheckBox) objArr[4], (ConstraintLayout) objArr[1], (SomaTextView) objArr[3], (SomaTextView) objArr[2]);
        this.WakelockPlusApiCompanion = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ToggleMessage = constraintLayout;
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
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        return i3 % 2 != 0;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanioncodec2 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        return true ^ (i4 % 2 == 0);
    }
}
