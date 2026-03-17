package br.com.xpinc.riskgenius.riskgenius.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.riskgenius.riskgenius.R;
import br.com.xpinc.soma.riskgenius.SomaCardRisk;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.toggles.SomaCheckBox;

/* JADX INFO: loaded from: classes3.dex */
public class PortfolioRiskBottomSheetBindingImpl extends PortfolioRiskBottomSheetBinding {
    private static final ViewDataBinding.IncludedLayouts Messages_gKt = null;
    private static int WakelockPlusApi = 0;
    private static final SparseIntArray WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private long ToggleMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanion = sparseIntArray;
        sparseIntArray.put(R.id.FlutterError, 1);
        sparseIntArray.put(R.id.IsEnabledMessage, 2);
        sparseIntArray.put(R.id.ColorUtils, 3);
        sparseIntArray.put(R.id.ColorUtilsCompanion, 4);
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 5);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 61;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public PortfolioRiskBottomSheetBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, Messages_gKt, WakelockPlusApiCompanion));
    }

    private PortfolioRiskBottomSheetBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaCardRisk) objArr[1], (SomaDialog) objArr[4], (SomaDialog) objArr[3], (SomaDialog) objArr[2], (NestedScrollView) objArr[0], (SomaCheckBox) objArr[5]);
        this.ToggleMessageCompanion = -1L;
        this.ColorUtilsCompanion.setTag(null);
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
        int i3 = WakelockPlusApiCompanioncodec2;
        int i4 = i3 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        boolean z = i4 % 2 != 0;
        int i5 = i3 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 21;
        int i5 = i4 % 128;
        WakelockPlusApiCompanioncodec2 = i5;
        boolean z = i4 % 2 != 0;
        int i6 = i5 + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        int i7 = i6 % 2;
        return z;
    }
}
