package br.com.xpinc.stock.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xpinc.stock.dynamic.BR;
import br.com.xpinc.stock.dynamic.data.model.SelectableTextVO;
import br.com.xpinc.stock.dynamic.domain.SelectableTextControl;
import br.com.xpinc.stock.dynamic.generated.callback.OnClickListener;
import br.com.xpinc.stock.widget.xpviewcomponents.binding.BindingAdapters;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewDynamicSelectableDatabindingTextViewStockBindingImpl extends ViewDynamicSelectableDatabindingTextViewStockBinding implements OnClickListener.Listener {
    private static final SparseIntArray ColorUtilsCompanion = null;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessage = null;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final ConstraintLayout ToggleMessage;
    private final View.OnClickListener ToggleMessageCompanion;
    private long WakelockPlusApi;

    public ViewDynamicSelectableDatabindingTextViewStockBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, IsEnabledMessage, ColorUtilsCompanion));
    }

    private ViewDynamicSelectableDatabindingTextViewStockBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaTextView) objArr[1]);
        this.WakelockPlusApi = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ToggleMessage = constraintLayout;
        constraintLayout.setTag(null);
        this.IsEnabledMessageCompanion.setTag(null);
        setRootTag(view);
        this.ToggleMessageCompanion = new OnClickListener(this, 1);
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
        boolean z;
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 13;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (BR.FlutterError == i) {
            int i5 = WakelockPlusApiCompanion + 41;
            Messages_gKt = i5 % 128;
            if (i5 % 2 != 0) {
                FlutterError((SelectableTextVO) obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            FlutterError((SelectableTextVO) obj);
            int i6 = Messages_gKt + 89;
            WakelockPlusApiCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 5 / 4;
            }
        } else {
            if (BR.IsEnabledMessage != i) {
                z = false;
                int i8 = WakelockPlusApiCompanion + 107;
                Messages_gKt = i8 % 128;
                int i9 = i8 % 2;
                return z;
            }
            IsEnabledMessage((SelectableTextControl) obj);
        }
        z = true;
        int i82 = WakelockPlusApiCompanion + 107;
        Messages_gKt = i82 % 128;
        int i92 = i82 % 2;
        return z;
    }

    @Override // br.com.xpinc.stock.dynamic.databinding.ViewDynamicSelectableDatabindingTextViewStockBinding
    public final void FlutterError(SelectableTextVO selectableTextVO) {
        this.FlutterError = selectableTextVO;
        synchronized (this) {
            this.WakelockPlusApi |= 1;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // br.com.xpinc.stock.dynamic.databinding.ViewDynamicSelectableDatabindingTextViewStockBinding
    public final void IsEnabledMessage(SelectableTextControl selectableTextControl) {
        this.ColorUtils = selectableTextControl;
        synchronized (this) {
            this.WakelockPlusApi |= 2;
        }
        notifyPropertyChanged(BR.IsEnabledMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        int iSafeUnbox;
        int i;
        boolean z;
        Integer colorTextSelected;
        Boolean selected;
        String title;
        synchronized (this) {
            j = this.WakelockPlusApi;
            this.WakelockPlusApi = 0L;
        }
        SelectableTextVO selectableTextVO = this.FlutterError;
        SelectableTextControl selectableTextControl = this.ColorUtils;
        long j2 = 5 & j;
        String str = null;
        Integer colorBackgroundSelected = null;
        if (j2 != 0) {
            if (selectableTextVO != null) {
                colorBackgroundSelected = selectableTextVO.getColorBackgroundSelected();
                selected = selectableTextVO.getSelected();
                title = selectableTextVO.getTitle();
                colorTextSelected = selectableTextVO.getColorTextSelected();
            } else {
                colorTextSelected = null;
                selected = null;
                title = null;
            }
            int iSafeUnbox2 = ViewDataBinding.safeUnbox(colorBackgroundSelected);
            boolean zSafeUnbox = ViewDataBinding.safeUnbox(selected);
            iSafeUnbox = ViewDataBinding.safeUnbox(colorTextSelected);
            i = iSafeUnbox2;
            str = title;
            z = zSafeUnbox;
        } else {
            iSafeUnbox = 0;
            i = 0;
            z = false;
        }
        if ((j & 4) != 0) {
            this.ToggleMessage.setOnClickListener(this.ToggleMessageCompanion);
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.IsEnabledMessageCompanion, str);
            BindingAdapters.FlutterError(this.IsEnabledMessageCompanion, z, iSafeUnbox, i);
        }
    }

    @Override // br.com.xpinc.stock.dynamic.generated.callback.OnClickListener.Listener
    public final void ColorUtils(int i) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 41;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        SelectableTextVO selectableTextVO = this.FlutterError;
        SelectableTextControl selectableTextControl = this.ColorUtils;
        if (selectableTextControl != null) {
            int i5 = WakelockPlusApiCompanion + 103;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            selectableTextControl.ColorUtilsCompanion(selectableTextVO);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = Messages_gKt + 5;
        int i5 = i4 % 128;
        WakelockPlusApiCompanion = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 29;
        Messages_gKt = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 56 / 0;
        }
        return false;
    }
}
