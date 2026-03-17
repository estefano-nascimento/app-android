package br.com.xpinc.finance.financecomponents.otp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.financecomponents.otp.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class BottomSheetOtpWarningBindingImpl extends BottomSheetOtpWarningBinding {
    private static int ArtificialStackFrames = 1;
    private static final SparseIntArray ToggleMessageCompanion;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApi = null;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private long ToggleMessage;
    private final ConstraintLayout WakelockPlusApiCompanionExternalSyntheticLambda1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.id.IsEnabledMessage, 1);
        sparseIntArray.put(R.id.ToggleMessage, 2);
        sparseIntArray.put(R.id.ColorUtilsCompanion, 3);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 4);
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 5);
        sparseIntArray.put(R.id.FlutterError, 6);
        sparseIntArray.put(R.id.ColorUtils, 7);
        int i = WakelockPlusApiCompanioncodec2 + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public BottomSheetOtpWarningBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 8, WakelockPlusApi, ToggleMessageCompanion));
    }

    private BottomSheetOtpWarningBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ImageView) objArr[5], (ImageView) objArr[1], (ProgressBar) objArr[3], (SomaButton) objArr[7], (SomaTextView) objArr[6], (SomaTextView) objArr[2], (SomaTextView) objArr[4]);
        this.ToggleMessage = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = constraintLayout;
        constraintLayout.setTag(null);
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
        int i3 = ArtificialStackFrames;
        int i4 = i3 + 9;
        WakelockPlusApiCodec = i4 % 128;
        boolean z = i4 % 2 == 0;
        int i5 = i3 + 55;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCodec;
        int i5 = i4 + 105;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 37;
        ArtificialStackFrames = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
