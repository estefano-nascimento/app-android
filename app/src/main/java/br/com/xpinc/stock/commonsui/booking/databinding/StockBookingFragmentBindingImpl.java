package br.com.xpinc.stock.commonsui.booking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.commonsui.booking.R;
import br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class StockBookingFragmentBindingImpl extends StockBookingFragmentBinding {
    private static int ICustomTabsCallbackDefault = 1;
    private static final ViewDataBinding.IncludedLayouts ToggleMessage = null;
    private static final SparseIntArray WakelockPlusApi;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long ArtificialStackFrames;
    private final ConstraintLayout WakelockPlusApiCompanioncodec2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApi = sparseIntArray;
        sparseIntArray.put(R.id.ColorUtilsCompanion, 1);
        sparseIntArray.put(R.id.WakelockPlusApiCodec, 2);
        sparseIntArray.put(R.id.ToggleMessage, 3);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 4);
        sparseIntArray.put(R.id.WakelockPlusApi, 5);
        sparseIntArray.put(R.id.Messages_gKt, 6);
        sparseIntArray.put(R.id.ColorUtils, 7);
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 8);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        if (i % 2 != 0) {
            int i2 = 64 / 0;
        }
    }

    public StockBookingFragmentBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 9, ToggleMessage, WakelockPlusApi));
    }

    private StockBookingFragmentBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[7], (XPProgressView) objArr[8], (RecyclerView) objArr[6], (SomaTextView) objArr[5], (SomaTextView) objArr[3], (SomaTextView) objArr[2], (SomaTextView) objArr[4]);
        this.ArtificialStackFrames = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCompanioncodec2 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ArtificialStackFrames = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ArtificialStackFrames != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.ArtificialStackFrames = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCodec + 17;
        int i4 = i3 % 128;
        ICustomTabsCallbackDefault = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 61;
        WakelockPlusApiCodec = i6 % 128;
        if (i6 % 2 == 0) {
            return true;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsCallbackDefault;
        int i5 = i4 + 17;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 39;
        WakelockPlusApiCodec = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 32 / 0;
        }
        return false;
    }
}
