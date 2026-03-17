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
public class BottomSheetChangeLimitWarningBindingImpl extends BottomSheetChangeLimitWarningBinding {
    private static final SparseIntArray Messages_gKt;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApi = null;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private long ToggleMessage;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Messages_gKt = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApi, 1);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 2);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 3);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 4);
        sparseIntArray.put(R.id.ToggleMessageCompanion, 5);
        sparseIntArray.put(R.id.ToggleMessage, 6);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 85;
        WakelockPlusApiCompanioncodec2 = i % 128;
        int i2 = i % 2;
    }

    public BottomSheetChangeLimitWarningBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 7, WakelockPlusApi, Messages_gKt));
    }

    private BottomSheetChangeLimitWarningBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (LinearLayout) objArr[0], (ImageView) objArr[2], (ImageView) objArr[1], (SomaLoadingButton) objArr[5], (SomaLoadingButton) objArr[6], (SomaTextView) objArr[4], (SomaTextView) objArr[3]);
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
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i4 = i3 + 101;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 83;
        WakelockPlusApiCodec = i6 % 128;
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
        int i4 = WakelockPlusApiCodec + 17;
        int i5 = i4 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 9;
        WakelockPlusApiCodec = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
