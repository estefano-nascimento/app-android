package br.com.xpinc.preferencecenter.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.preferencecenter.R;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ItemPreferenceCenterSingleChannelBindingImpl extends ItemPreferenceCenterSingleChannelBinding {
    private static final SparseIntArray ColorUtilsCompanion;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion = null;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private long Messages_gKt;
    private final FrameLayout WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ColorUtilsCompanion = sparseIntArray;
        sparseIntArray.put(R.id.Messages_gKt, 1);
        sparseIntArray.put(R.id.ColorUtilsCompanion, 2);
        sparseIntArray.put(R.id.FlutterError, 3);
        int i = ToggleMessage + 87;
        WakelockPlusApi = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public ItemPreferenceCenterSingleChannelBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, IsEnabledMessageCompanion, ColorUtilsCompanion));
    }

    private ItemPreferenceCenterSingleChannelBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaCheckBox) objArr[2], (SomaTextView) objArr[3], (SomaTextView) objArr[1]);
        this.Messages_gKt = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.WakelockPlusApiCompanion = frameLayout;
        frameLayout.setTag(null);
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
        int i3 = ToggleMessageCompanion;
        int i4 = i3 + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessageCompanion;
        int i5 = i4 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        boolean z = i5 % 2 == 0;
        int i6 = i4 + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 62 / 0;
        }
        return z;
    }
}
