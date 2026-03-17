package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.toggles.SomaSwitch;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class DateOptionViewBindingImpl extends DateOptionViewBinding {
    private static int Messages_gKt = 0;
    private static final SparseIntArray ToggleMessageCompanion;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApi = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private final ConstraintLayout ToggleMessage;
    private long WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.id.IMediaSessionStubProxy, 1);
        sparseIntArray.put(R.id.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal, 2);
        sparseIntArray.put(R.id.WakelockPlusApiCompanioncodec2, 3);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 4);
        sparseIntArray.put(R.id.ICustomTabsCallbackStubProxy, 5);
        int i = Messages_gKt + 13;
        WakelockPlusApiCompanioncodec2 = i % 128;
        int i2 = i % 2;
    }

    public DateOptionViewBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, WakelockPlusApi, ToggleMessageCompanion));
    }

    private DateOptionViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaEditText) objArr[4], (SomaInputLayout) objArr[3], (ImageView) objArr[5], (SomaSwitch) objArr[2], (SomaTextView) objArr[1]);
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
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i4 = i3 + 117;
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
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i5 = i4 + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        boolean z = i5 % 2 == 0;
        int i6 = i4 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
        int i7 = i6 % 2;
        return z;
    }
}
