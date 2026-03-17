package br.com.xpinc.stock.widget.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.widget.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public class BottomSheetDialogOptionsBindingImpl extends BottomSheetDialogOptionsBinding {
    private static final ViewDataBinding.IncludedLayouts FlutterError = null;
    private static final SparseIntArray Messages_gKt;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private long WakelockPlusApi;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Messages_gKt = sparseIntArray;
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplApi215, 1);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaItem1, 2);
        sparseIntArray.put(R.id.MediaControllerCompatCallbackMessageHandler, 3);
        int i = WakelockPlusApiCompanion + 49;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public BottomSheetDialogOptionsBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, FlutterError, Messages_gKt));
    }

    private BottomSheetDialogOptionsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ConstraintLayout) objArr[0], (RecyclerView) objArr[1], (SomaTextView) objArr[2], (View) objArr[3]);
        this.WakelockPlusApi = -1L;
        this.ColorUtilsCompanion.setTag(null);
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
        int i3 = ToggleMessage + 19;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        return i3 % 2 != 0;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessage + 123;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        return i4 % 2 == 0;
    }
}
