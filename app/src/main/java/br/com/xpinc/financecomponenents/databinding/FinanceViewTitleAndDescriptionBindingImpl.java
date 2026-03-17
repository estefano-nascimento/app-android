package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xpinc.financecomponenents.BR;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class FinanceViewTitleAndDescriptionBindingImpl extends FinanceViewTitleAndDescriptionBinding {
    private static final ViewDataBinding.IncludedLayouts FlutterError = null;
    private static int Messages_gKt = 1;
    private static int ToggleMessage;
    private static final SparseIntArray ToggleMessageCompanion = null;
    private long WakelockPlusApi;
    private final LinearLayout WakelockPlusApiCompanion;

    public FinanceViewTitleAndDescriptionBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, FlutterError, ToggleMessageCompanion));
    }

    private FinanceViewTitleAndDescriptionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaTextView) objArr[2], (SomaTextView) objArr[1]);
        this.WakelockPlusApi = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.WakelockPlusApiCompanion = linearLayout;
        linearLayout.setTag(null);
        this.IsEnabledMessageCompanion.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApi = 4L;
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
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 109;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            if (BR.ColorUtilsCompanion != i) {
                if (BR.IsEnabledMessage != i) {
                    return false;
                }
                IsEnabledMessageCompanion((String) obj);
            } else {
                int i4 = Messages_gKt + 95;
                ToggleMessage = i4 % 128;
                int i5 = i4 % 2;
                ColorUtilsCompanion((String) obj);
                int i6 = ToggleMessage + 27;
                Messages_gKt = i6 % 128;
                int i7 = i6 % 2;
            }
            return true;
        }
        int i8 = BR.ColorUtilsCompanion;
        throw null;
    }

    @Override // br.com.xpinc.financecomponenents.databinding.FinanceViewTitleAndDescriptionBinding
    public final void ColorUtilsCompanion(String str) {
        this.ColorUtils = str;
        synchronized (this) {
            this.WakelockPlusApi |= 1;
        }
        notifyPropertyChanged(BR.ColorUtilsCompanion);
        super.requestRebind();
    }

    @Override // br.com.xpinc.financecomponenents.databinding.FinanceViewTitleAndDescriptionBinding
    public final void IsEnabledMessageCompanion(String str) {
        this.IsEnabledMessage = str;
        synchronized (this) {
            this.WakelockPlusApi |= 2;
        }
        notifyPropertyChanged(BR.IsEnabledMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.WakelockPlusApi;
            this.WakelockPlusApi = 0L;
        }
        String str = this.ColorUtils;
        String str2 = this.IsEnabledMessage;
        if ((6 & j) != 0) {
            TextViewBindingAdapter.setText(this.IsEnabledMessageCompanion, str2);
        }
        if ((j & 5) != 0) {
            TextViewBindingAdapter.setText(this.ColorUtilsCompanion, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = Messages_gKt + 97;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }
}
