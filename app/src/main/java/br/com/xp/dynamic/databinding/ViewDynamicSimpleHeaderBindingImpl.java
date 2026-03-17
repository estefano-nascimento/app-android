package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.data.model.SimpleHeaderVO;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicSimpleHeaderBindingImpl extends ViewDynamicSimpleHeaderBinding {
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessage = null;
    private static final SparseIntArray IsEnabledMessageCompanion = null;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private long Messages_gKt;
    private final ConstraintLayout ToggleMessage;
    private final SomaTextView WakelockPlusApi;

    public ViewDynamicSimpleHeaderBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, IsEnabledMessage, IsEnabledMessageCompanion));
    }

    private ViewDynamicSimpleHeaderBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaButton) objArr[3], (SomaTextView) objArr[1]);
        this.Messages_gKt = -1L;
        this.ColorUtils.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ToggleMessage = constraintLayout;
        constraintLayout.setTag(null);
        SomaTextView somaTextView = (SomaTextView) objArr[2];
        this.WakelockPlusApi = somaTextView;
        somaTextView.setTag(null);
        this.FlutterError.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Messages_gKt = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.Messages_gKt != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 23;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (BR.WakelockPlusApiCodec != i) {
            return false;
        }
        ColorUtilsCompanion((SimpleHeaderVO) obj);
        int i5 = WakelockPlusApiCompanion + 39;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicSimpleHeaderBinding
    public final void ColorUtilsCompanion(SimpleHeaderVO simpleHeaderVO) {
        this.ColorUtilsCompanion = simpleHeaderVO;
        synchronized (this) {
            this.Messages_gKt |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String string;
        String description;
        int quantity;
        String actionDescription;
        synchronized (this) {
            j = this.Messages_gKt;
            this.Messages_gKt = 0L;
        }
        SimpleHeaderVO simpleHeaderVO = this.ColorUtilsCompanion;
        long j2 = j & 3;
        String str = null;
        if (j2 != 0) {
            if (simpleHeaderVO != null) {
                quantity = simpleHeaderVO.getQuantity();
                actionDescription = simpleHeaderVO.getActionDescription();
                description = simpleHeaderVO.getDescription();
            } else {
                description = null;
                quantity = 0;
                actionDescription = null;
            }
            String str2 = actionDescription;
            string = Integer.toString(quantity);
            str = str2;
        } else {
            string = null;
            description = null;
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.ColorUtils, str);
            TextViewBindingAdapter.setText(this.WakelockPlusApi, description);
            TextViewBindingAdapter.setText(this.FlutterError, string);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessageCompanion;
        int i5 = i4 + 49;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 55;
        WakelockPlusApiCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 6 / 0;
        }
        return false;
    }
}
