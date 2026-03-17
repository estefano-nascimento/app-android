package br.com.xpinc.stock.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xpinc.stock.dynamic.BR;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewDynamicWatchlistEmptyStateBindingImpl extends ViewDynamicWatchlistEmptyStateBinding {
    private static final SparseIntArray ColorUtils = null;
    private static final ViewDataBinding.IncludedLayouts ColorUtilsCompanion = null;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private long IsEnabledMessage;
    private final LinearLayout IsEnabledMessageCompanion;
    private final SomaTextView ToggleMessage;

    public ViewDynamicWatchlistEmptyStateBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, ColorUtilsCompanion, ColorUtils));
    }

    private ViewDynamicWatchlistEmptyStateBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view);
        this.IsEnabledMessage = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.IsEnabledMessageCompanion = linearLayout;
        linearLayout.setTag(null);
        SomaTextView somaTextView = (SomaTextView) objArr[1];
        this.ToggleMessage = somaTextView;
        somaTextView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.IsEnabledMessage = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.IsEnabledMessage != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 95;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        if (BR.FlutterError == i) {
            ColorUtils((SimpleVO) obj);
            return true;
        }
        int i5 = WakelockPlusApi + 11;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    @Override // br.com.xpinc.stock.dynamic.databinding.ViewDynamicWatchlistEmptyStateBinding
    public final void ColorUtils(SimpleVO simpleVO) {
        this.FlutterError = simpleVO;
        synchronized (this) {
            this.IsEnabledMessage |= 1;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.IsEnabledMessage;
            this.IsEnabledMessage = 0L;
        }
        SimpleVO simpleVO = this.FlutterError;
        long j2 = j & 3;
        String title = (j2 == 0 || simpleVO == null) ? null : simpleVO.getTitle();
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.ToggleMessage, title);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessageCompanion + 3;
        int i5 = i4 % 128;
        WakelockPlusApi = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 23;
        ToggleMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
