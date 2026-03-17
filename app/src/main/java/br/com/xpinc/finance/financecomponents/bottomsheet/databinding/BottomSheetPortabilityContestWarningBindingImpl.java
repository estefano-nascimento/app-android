package br.com.xpinc.finance.financecomponents.bottomsheet.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.financecomponents.bottomsheet.R;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class BottomSheetPortabilityContestWarningBindingImpl extends BottomSheetPortabilityContestWarningBinding {
    private static int ArtificialStackFrames = 1;
    private static final SparseIntArray Messages_gKt;
    private static final ViewDataBinding.IncludedLayouts ToggleMessageCompanion = null;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private long ToggleMessage;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Messages_gKt = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApi, 1);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 2);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 3);
        sparseIntArray.put(R.id.ArtificialStackFrames, 4);
        sparseIntArray.put(R.id.ColorUtilsCompanion, 5);
        int i = ArtificialStackFrames + 117;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public BottomSheetPortabilityContestWarningBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, ToggleMessageCompanion, Messages_gKt));
    }

    private BottomSheetPortabilityContestWarningBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaLoadingButton) objArr[5], (LinearLayout) objArr[0], (ImageView) objArr[1], (SomaTextView) objArr[3], (SomaTextView) objArr[2], (SomaLoadingButton) objArr[4]);
        this.ToggleMessage = -1L;
        this.IsEnabledMessageCompanion.setTag(null);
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
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 15;
        int i4 = i3 % 128;
        WakelockPlusApiCodec = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
        if (i6 % 2 != 0) {
            return true;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCodec;
        int i5 = i4 + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 3 / 0;
        }
        return false;
    }
}
