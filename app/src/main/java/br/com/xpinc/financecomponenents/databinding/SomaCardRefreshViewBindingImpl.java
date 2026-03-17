package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class SomaCardRefreshViewBindingImpl extends SomaCardRefreshViewBinding {
    private static final ViewDataBinding.IncludedLayouts ColorUtils = null;
    private static final SparseIntArray IsEnabledMessage;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private long ToggleMessage;
    private final CardView ToggleMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        IsEnabledMessage = sparseIntArray;
        sparseIntArray.put(R.id.MediaDescriptionCompatBuilder, 1);
        sparseIntArray.put(R.id.IEngagementSignalsCallback, 2);
        sparseIntArray.put(R.id.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi21, 3);
        int i = WakelockPlusApi + 87;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 44 / 0;
        }
    }

    public SomaCardRefreshViewBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, ColorUtils, IsEnabledMessage));
    }

    private SomaCardRefreshViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (AppCompatImageView) objArr[2], (ConstraintLayout) objArr[1], (SomaTextView) objArr[3]);
        this.ToggleMessage = -1L;
        CardView cardView = (CardView) objArr[0];
        this.ToggleMessageCompanion = cardView;
        cardView.setTag(null);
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
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 125;
        int i4 = i3 % 128;
        Messages_gKt = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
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
        int i4 = Messages_gKt + 107;
        int i5 = i4 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 79;
        Messages_gKt = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 9 / 0;
        }
        return false;
    }
}
