package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.mobile.soma.toggles.SomaXpCheckboxTermConditionsView;
import com.xpinc.soma.toggles.SomaCheckBox;

/* JADX INFO: loaded from: classes3.dex */
public class CheckboxDigitalAccountActivationBindingImpl extends CheckboxDigitalAccountActivationBinding {
    private static final SparseIntArray ColorUtils;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessage = null;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private final LinearLayout ToggleMessage;
    private long WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ColorUtils = sparseIntArray;
        sparseIntArray.put(R.id.ToggleMessage, 1);
        sparseIntArray.put(R.id.MediaMetadataCompat, 2);
        sparseIntArray.put(R.id.MediaMetadataCompatBuilder, 3);
        int i = WakelockPlusApi + 29;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public CheckboxDigitalAccountActivationBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, IsEnabledMessage, ColorUtils));
    }

    private CheckboxDigitalAccountActivationBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (LinearLayout) objArr[1], (SomaCheckBox) objArr[2], (SomaXpCheckboxTermConditionsView) objArr[3]);
        this.WakelockPlusApiCompanion = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.ToggleMessage = linearLayout;
        linearLayout.setTag(null);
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
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 123;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessageCompanion;
        int i5 = i4 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        boolean z = i5 % 2 == 0;
        int i6 = i4 + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
        int i7 = i6 % 2;
        return z;
    }
}
