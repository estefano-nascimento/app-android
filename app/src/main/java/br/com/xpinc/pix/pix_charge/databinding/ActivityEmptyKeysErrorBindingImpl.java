package br.com.xpinc.pix.pix_charge.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.pix.pix_charge.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityEmptyKeysErrorBindingImpl extends ActivityEmptyKeysErrorBinding {
    private static int ArtificialStackFrames = 0;
    private static final SparseIntArray Messages_gKt;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApi = null;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private long ToggleMessage;
    private final ConstraintLayout ToggleMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Messages_gKt = sparseIntArray;
        sparseIntArray.put(R.id.ColorUtils, 1);
        sparseIntArray.put(R.id.Messages_gKt, 2);
        sparseIntArray.put(R.id._BOUNDARY, 3);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 4);
        sparseIntArray.put(R.id.IsEnabledMessage, 5);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 39;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public ActivityEmptyKeysErrorBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, WakelockPlusApi, Messages_gKt));
    }

    private ActivityEmptyKeysErrorBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaButton) objArr[5], (ImageView) objArr[1], (ImageView) objArr[2], (SomaTextView) objArr[4], (SomaTextView) objArr[3]);
        this.ToggleMessage = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ToggleMessageCompanion = constraintLayout;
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
        int i3 = ArtificialStackFrames;
        int i4 = i3 + 45;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 1;
        WakelockPlusApiCompanioncodec2 = i6 % 128;
        if (i6 % 2 != 0) {
            return true;
        }
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanioncodec2;
        int i5 = i4 + 57;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 77;
        ArtificialStackFrames = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 50 / 0;
        }
        return false;
    }
}
