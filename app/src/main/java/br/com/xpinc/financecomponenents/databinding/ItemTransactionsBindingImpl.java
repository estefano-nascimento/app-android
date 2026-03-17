package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.view.LifecycleOwner;
import br.com.xpinc.financecomponenents.BR;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.cells.SomaCellItemView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ItemTransactionsBindingImpl extends ItemTransactionsBinding {
    private static final SparseIntArray Messages_gKt;
    private static int WakelockPlusApiCodec = 0;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private long ArtificialStackFrames;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(8);
        WakelockPlusApiCompanion = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"item_transaction_skeleton"}, new int[]{1}, new int[]{R.layout.IEngagementSignalsCallbackStubProxy});
        SparseIntArray sparseIntArray = new SparseIntArray();
        Messages_gKt = sparseIntArray;
        sparseIntArray.put(R.id.INotificationSideChannelStub, 2);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplBase6, 3);
        sparseIntArray.put(R.id.INotificationSideChannel, 4);
        sparseIntArray.put(R.id.MediaBrowserCompatCustomActionCallback, 5);
        sparseIntArray.put(R.id.MediaBrowserCompatCustomActionResultReceiver, 6);
        sparseIntArray.put(R.id.MediaBrowserCompatItemCallback, 7);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 49;
        WakelockPlusApiCompanioncodec2 = i % 128;
        int i2 = i % 2;
    }

    public ItemTransactionsBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 8, WakelockPlusApiCompanion, Messages_gKt));
    }

    private ItemTransactionsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ItemTransactionSkeletonBinding) objArr[1], (LinearLayout) objArr[4], (LinearLayout) objArr[2], (SomaCellItemView) objArr[7], (SomaCellItemView) objArr[6], (SomaCellItemView) objArr[5], (SomaTextView) objArr[3], (FrameLayout) objArr[0]);
        this.ArtificialStackFrames = -1L;
        setContainedBinding(this.ColorUtilsCompanion);
        this.ToggleMessageCompanion.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ArtificialStackFrames = 2L;
        }
        this.ColorUtilsCompanion.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.ArtificialStackFrames != 0) {
                return true;
            }
            return this.ColorUtilsCompanion.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            super.setLifecycleOwner(lifecycleOwner);
            this.ColorUtilsCompanion.setLifecycleOwner(lifecycleOwner);
            int i3 = 99 / 0;
        } else {
            super.setLifecycleOwner(lifecycleOwner);
            this.ColorUtilsCompanion.setLifecycleOwner(lifecycleOwner);
        }
        int i4 = WakelockPlusApiCodec + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        if (i == 0) {
            return ColorUtilsCompanion(i2);
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i5 = i4 + 35;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 47;
        WakelockPlusApiCodec = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private boolean ColorUtilsCompanion(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.ArtificialStackFrames |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.ArtificialStackFrames = 0L;
        }
        executeBindingsOn(this.ColorUtilsCompanion);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCodec + 103;
        int i4 = i3 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 121;
        WakelockPlusApiCodec = i6 % 128;
        if (i6 % 2 == 0) {
            return true;
        }
        throw null;
    }
}
