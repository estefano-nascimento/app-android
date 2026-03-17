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
public class BottomSheetPixDuplicatedWarningBindingImpl extends BottomSheetPixDuplicatedWarningBinding {
    private static int ArtificialStackFrames = 1;
    private static final ViewDataBinding.IncludedLayouts ToggleMessage = null;
    private static final SparseIntArray WakelockPlusApi;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private long ToggleMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApi = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApi, 1);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 2);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 3);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 4);
        sparseIntArray.put(R.id.ToggleMessageCompanion, 5);
        sparseIntArray.put(R.id.ToggleMessage, 6);
        int i = WakelockPlusApiCompanioncodec2 + 83;
        ArtificialStackFrames = i % 128;
        if (i % 2 == 0) {
            int i2 = 56 / 0;
        }
    }

    public BottomSheetPixDuplicatedWarningBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 7, ToggleMessage, WakelockPlusApi));
    }

    private BottomSheetPixDuplicatedWarningBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (LinearLayout) objArr[0], (ImageView) objArr[2], (ImageView) objArr[1], (SomaLoadingButton) objArr[5], (SomaLoadingButton) objArr[6], (SomaTextView) objArr[4], (SomaTextView) objArr[3]);
        this.ToggleMessageCompanion = -1L;
        this.FlutterError.setTag(null);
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
        int i3 = WakelockPlusApiCodec;
        int i4 = i3 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i5 = i4 + 65;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 71;
        WakelockPlusApiCodec = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
