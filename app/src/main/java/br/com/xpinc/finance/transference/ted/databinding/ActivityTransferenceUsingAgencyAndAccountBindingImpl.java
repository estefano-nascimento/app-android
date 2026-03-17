package br.com.xpinc.finance.transference.ted.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentContainerView;
import br.com.xpinc.finance.transference.ted.R;
import com.xpinc.soma.toolbar.SomaProgressBar;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityTransferenceUsingAgencyAndAccountBindingImpl extends ActivityTransferenceUsingAgencyAndAccountBinding {
    private static final SparseIntArray ColorUtilsCompanion;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion = null;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private long Messages_gKt;
    private final ConstraintLayout ToggleMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ColorUtilsCompanion = sparseIntArray;
        sparseIntArray.put(R.id.IEngagementSignalsCallback, 1);
        sparseIntArray.put(R.id.CoroutineDebuggingKt, 2);
        sparseIntArray.put(R.id.ICustomTabsService_Parcel, 3);
        int i = WakelockPlusApi + 45;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    public ActivityTransferenceUsingAgencyAndAccountBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, IsEnabledMessageCompanion, ColorUtilsCompanion));
    }

    private ActivityTransferenceUsingAgencyAndAccountBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaProgressBar) objArr[2], (SomaToolbar) objArr[1], (FragmentContainerView) objArr[3]);
        this.Messages_gKt = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ToggleMessageCompanion = constraintLayout;
        constraintLayout.setTag(null);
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
        int i3 = WakelockPlusApiCompanion + 35;
        int i4 = i3 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 87;
        WakelockPlusApiCompanion = i6 % 128;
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
        int i4 = WakelockPlusApiCompanion + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        return i4 % 2 == 0;
    }
}
