package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewFinanceCellBetweenMyAccountsBindingImpl extends ViewFinanceCellBetweenMyAccountsBinding {
    private static int ArtificialStackFrames = 0;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static final SparseIntArray WakelockPlusApi;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanion = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private long ToggleMessage;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApi = sparseIntArray;
        sparseIntArray.put(R.id.IEngagementSignalsCallbackStub, 1);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplBase5, 2);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplApi213, 3);
        sparseIntArray.put(R.id.IPostMessageService, 4);
        int i = Messages_gKt + 117;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public ViewFinanceCellBetweenMyAccountsBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, WakelockPlusApiCompanion, WakelockPlusApi));
    }

    private ViewFinanceCellBetweenMyAccountsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (LinearLayout) objArr[0], (AppCompatImageView) objArr[4], (AppCompatImageView) objArr[1], (SomaTextView) objArr[3], (SomaTextView) objArr[2]);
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
        int i3 = ArtificialStackFrames;
        int i4 = i3 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        if (i6 % 2 != 0) {
            return true;
        }
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
        int i5 = i4 % 128;
        ArtificialStackFrames = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
