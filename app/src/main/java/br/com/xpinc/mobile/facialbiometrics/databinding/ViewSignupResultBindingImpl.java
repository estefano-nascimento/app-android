package br.com.xpinc.mobile.facialbiometrics.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.facialbiometrics.R;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.feedback.SomaFeedback;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewSignupResultBindingImpl extends ViewSignupResultBinding {
    private static int ArtificialStackFrames = 1;
    private static final ViewDataBinding.IncludedLayouts Messages_gKt = null;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static final SparseIntArray WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private long WakelockPlusApi;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanion = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApiCompanioncodec2, 1);
        sparseIntArray.put(R.id.WakelockPlusApi, 2);
        sparseIntArray.put(R.id.IEngagementSignalsCallbackDefault, 3);
        sparseIntArray.put(R.id.IEngagementSignalsCallbackStubProxy, 4);
        int i = ToggleMessage + 49;
        ToggleMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 25 / 0;
        }
    }

    public ViewSignupResultBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, Messages_gKt, WakelockPlusApiCompanion));
    }

    private ViewSignupResultBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaFeedback) objArr[2], (SomaFeedback) objArr[1], (LinearLayout) objArr[0], (SomaDialog) objArr[3], (SomaTextView) objArr[4]);
        this.WakelockPlusApi = -1L;
        this.IsEnabledMessage.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApi = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApi != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.WakelockPlusApi = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        ArtificialStackFrames = i3 % 128;
        return i3 % 2 != 0;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        int i5 = i4 % 128;
        ArtificialStackFrames = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
