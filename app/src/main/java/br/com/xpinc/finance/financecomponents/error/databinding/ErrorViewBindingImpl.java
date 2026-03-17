package br.com.xpinc.finance.financecomponents.error.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.financecomponents.error.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.cells.SomaCellCardView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ErrorViewBindingImpl extends ErrorViewBinding {
    private static int ArtificialStackFrames = 1;
    private static final SparseIntArray ToggleMessage;
    private static int ToggleMessageCompanion = 0;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApi = null;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private long WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessage = sparseIntArray;
        sparseIntArray.put(R.id.ColorUtilsCompanion, 1);
        sparseIntArray.put(R.id.IsEnabledMessage, 2);
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 3);
        sparseIntArray.put(R.id.ColorUtils, 4);
        sparseIntArray.put(R.id.FlutterError, 5);
        int i = ToggleMessageCompanion + 35;
        WakelockPlusApiCodec = i % 128;
        if (i % 2 == 0) {
            int i2 = 66 / 0;
        }
    }

    public ErrorViewBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, WakelockPlusApi, ToggleMessage));
    }

    private ErrorViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ConstraintLayout) objArr[0], (AppCompatImageView) objArr[1], (SomaButton) objArr[5], (SomaCellCardView) objArr[4], (SomaTextView) objArr[3], (SomaTextView) objArr[2]);
        this.WakelockPlusApiCompanion = -1L;
        this.ColorUtils.setTag(null);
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
        int i3 = WakelockPlusApiCompanioncodec2 + 75;
        ArtificialStackFrames = i3 % 128;
        return i3 % 2 != 0;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ArtificialStackFrames;
        int i5 = i4 + 55;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 85;
        WakelockPlusApiCompanioncodec2 = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 75 / 0;
        }
        return false;
    }
}
