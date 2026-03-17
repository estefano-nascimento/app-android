package br.com.xpinc.preferencecenter.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.preferencecenter.R;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ItemPreferenceCenterBellBindingImpl extends ItemPreferenceCenterBellBinding {
    private static final SparseIntArray ToggleMessage;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApi = null;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private final FrameLayout Messages_gKt;
    private long ToggleMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessage = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApi, 1);
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 2);
        sparseIntArray.put(R.id.ArtificialStackFrames, 3);
        sparseIntArray.put(R.id.FlutterError, 4);
        sparseIntArray.put(R.id.ColorUtils, 5);
        int i = WakelockPlusApiCodec + 17;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public ItemPreferenceCenterBellBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, WakelockPlusApi, ToggleMessage));
    }

    private ItemPreferenceCenterBellBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaCheckBox) objArr[5], (SomaTextView) objArr[4], (ImageView) objArr[2], (ConstraintLayout) objArr[1], (SomaTextView) objArr[3]);
        this.ToggleMessageCompanion = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.Messages_gKt = frameLayout;
        frameLayout.setTag(null);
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
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 13;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanioncodec2 + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        return i4 % 2 == 0;
    }
}
