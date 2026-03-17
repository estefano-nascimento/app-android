package br.com.xpinc.pix.pix_charge.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentContainerView;
import br.com.xpinc.pix.pix_charge.BR;
import br.com.xpinc.pix.pix_charge.R;
import br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowViewModel;
import com.xpinc.soma.toolbar.SomaProgressBar;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityPixChargeFlowBindingImpl extends ActivityPixChargeFlowBinding {
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessage = null;
    private static int ToggleMessage = 0;
    private static final SparseIntArray ToggleMessageCompanion;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final ConstraintLayout Messages_gKt;
    private long WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.id.CoroutineDebuggingKt, 1);
        sparseIntArray.put(R.id._CREATION, 2);
        sparseIntArray.put(R.id.ToggleMessage, 3);
        int i = WakelockPlusApi + 99;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    public ActivityPixChargeFlowBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, IsEnabledMessage, ToggleMessageCompanion));
    }

    private ActivityPixChargeFlowBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (FragmentContainerView) objArr[3], (SomaProgressBar) objArr[2], (SomaToolbar) objArr[1]);
        this.WakelockPlusApiCompanion = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.Messages_gKt = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanion = 2L;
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
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        if (BR.FlutterError != i) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        IsEnabledMessageCompanion((PixChargeFlowViewModel) obj);
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    @Override // br.com.xpinc.pix.pix_charge.databinding.ActivityPixChargeFlowBinding
    public final void IsEnabledMessageCompanion(PixChargeFlowViewModel pixChargeFlowViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils = pixChargeFlowViewModel;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.WakelockPlusApiCompanion = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
        int i5 = i4 % 128;
        WakelockPlusApiCodec = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        throw null;
    }
}
