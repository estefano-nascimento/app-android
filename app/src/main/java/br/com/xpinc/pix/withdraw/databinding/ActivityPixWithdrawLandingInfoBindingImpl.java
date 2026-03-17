package br.com.xpinc.pix.withdraw.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.pix.withdraw.R;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityPixWithdrawLandingInfoBindingImpl extends ActivityPixWithdrawLandingInfoBinding {
    private static int ArtificialStackFrames = 1;
    private static final SparseIntArray FlutterError;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessage = null;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    private static int WakelockPlusApiCompanion;
    private final LinearLayout Messages_gKt;
    private long WakelockPlusApi;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        FlutterError = sparseIntArray;
        sparseIntArray.put(R.id.Messages_gKt, 1);
        sparseIntArray.put(R.id.FlutterError, 2);
        sparseIntArray.put(R.id.ColorUtilsCompanion, 3);
        int i = ToggleMessageCompanion + 53;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    public ActivityPixWithdrawLandingInfoBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, IsEnabledMessage, FlutterError));
    }

    private ActivityPixWithdrawLandingInfoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaTextView) objArr[3], (SomaTextView) objArr[2], (SomaToolbar) objArr[1]);
        this.WakelockPlusApi = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.Messages_gKt = linearLayout;
        linearLayout.setTag(null);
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
        int i3 = ArtificialStackFrames + 31;
        WakelockPlusApiCompanion = i3 % 128;
        return i3 % 2 == 0;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanion;
        int i5 = i4 + 63;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 125;
        ArtificialStackFrames = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        throw null;
    }
}
