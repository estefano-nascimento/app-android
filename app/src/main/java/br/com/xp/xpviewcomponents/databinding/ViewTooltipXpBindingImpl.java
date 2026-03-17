package br.com.xp.xpviewcomponents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xp.shared.binding.BindingAdapters;
import br.com.xp.xpviewcomponents.BR;
import br.com.xp.xpviewcomponents.R;
import br.com.xpinc.credit.servicecore.R;

/* JADX INFO: loaded from: classes3.dex */
public class ViewTooltipXpBindingImpl extends ViewTooltipXpBinding {
    private static final ViewDataBinding.IncludedLayouts Messages_gKt = null;
    private static int ToggleMessageCompanion = 0;
    private static final SparseIntArray WakelockPlusApi;
    private static int WakelockPlusApiCompanion = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private long ToggleMessage;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApi = sparseIntArray;
        sparseIntArray.put(R.id.ToggleMessage, 2);
        sparseIntArray.put(R.id.ICustomTabsCallback, 3);
        int i = WakelockPlusApiCompanion + 123;
        ToggleMessageCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public ViewTooltipXpBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, Messages_gKt, WakelockPlusApi));
    }

    private ViewTooltipXpBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (CardView) objArr[2], (ImageView) objArr[3], (ConstraintLayout) objArr[0], (TextView) objArr[1]);
        this.ToggleMessage = -1L;
        this.FlutterError.setTag(null);
        this.ColorUtils.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessage = 2L;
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
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 != 0) {
            if (BR.IsEnabledMessage != i) {
                return false;
            }
            ColorUtils((String) obj);
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        int i6 = BR.IsEnabledMessage;
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xp.xpviewcomponents.databinding.ViewTooltipXpBinding
    public final void ColorUtils(String str) {
        this.IsEnabledMessageCompanion = str;
        synchronized (this) {
            this.ToggleMessage |= 1;
        }
        notifyPropertyChanged(BR.IsEnabledMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.ToggleMessage;
            this.ToggleMessage = 0L;
        }
        String str = this.IsEnabledMessageCompanion;
        if ((j & 3) != 0) {
            Object[] objArr = {this.ColorUtils, str};
            int iIsEnabledMessage = R.raw.IsEnabledMessage();
            BindingAdapters.IsEnabledMessageCompanion(-1428731257, R.raw.IsEnabledMessage(), objArr, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), 1428731257, iIsEnabledMessage);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }
}
