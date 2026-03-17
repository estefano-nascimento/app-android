package br.com.xpinc.global.customeradditionalquestions.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentContainerView;
import br.com.xpinc.global.customeradditionalquestions.R;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityQuestionsFormBindingImpl extends ActivityQuestionsFormBinding {
    private static final ViewDataBinding.IncludedLayouts ColorUtilsCompanion = null;
    private static final SparseIntArray IsEnabledMessage;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private final ConstraintLayout ToggleMessage;
    private long WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        IsEnabledMessage = sparseIntArray;
        sparseIntArray.put(R.id.ArtificialStackFrames, 1);
        sparseIntArray.put(R.id.ToggleMessage, 2);
        sparseIntArray.put(R.id.FlutterError, 3);
        int i = Messages_gKt + 19;
        WakelockPlusApi = i % 128;
        if (i % 2 != 0) {
            int i2 = 59 / 0;
        }
    }

    public ActivityQuestionsFormBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, ColorUtilsCompanion, IsEnabledMessage));
    }

    private ActivityQuestionsFormBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (FragmentContainerView) objArr[3], (SomaProgressView) objArr[2], (SomaToolbar) objArr[1]);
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
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        int i4 = i3 % 128;
        ToggleMessageCompanion = i4;
        boolean z = i3 % 2 == 0;
        int i5 = i4 + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessageCompanion + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }
}
