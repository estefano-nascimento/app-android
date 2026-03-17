package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class FinanceViewCellFutureStatementItemBindingImpl extends FinanceViewCellFutureStatementItemBinding {
    private static final SparseIntArray ColorUtils;
    private static final ViewDataBinding.IncludedLayouts ColorUtilsCompanion = null;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    private long FlutterError;
    private final LinearLayout ToggleMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ColorUtils = sparseIntArray;
        sparseIntArray.put(R.id.MediaControllerCompatCallbackStubCompat, 1);
        sparseIntArray.put(R.id.MediaControllerCompatMediaControllerImplApi21, 2);
        int i = WakelockPlusApiCompanion + 75;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public FinanceViewCellFutureStatementItemBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, ColorUtilsCompanion, ColorUtils));
    }

    private FinanceViewCellFutureStatementItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaTextView) objArr[1], (SomaTextView) objArr[2]);
        this.FlutterError = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.ToggleMessageCompanion = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.FlutterError = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.FlutterError != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.FlutterError = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 27;
        WakelockPlusApi = i3 % 128;
        return i3 % 2 != 0;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApi + 9;
        int i5 = i4 % 128;
        ToggleMessage = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 33;
        WakelockPlusApi = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        throw null;
    }
}
