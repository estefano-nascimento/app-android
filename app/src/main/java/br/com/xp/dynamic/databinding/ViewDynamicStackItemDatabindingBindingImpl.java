package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.data.model.StackItemVO;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicStackItemDatabindingBindingImpl extends ViewDynamicStackItemDatabindingBinding {
    private static final ViewDataBinding.IncludedLayouts ColorUtils = null;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCodec = 1;
    private static final SparseIntArray WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long ToggleMessage;
    private final ConstraintLayout WakelockPlusApi;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanion = sparseIntArray;
        sparseIntArray.put(R.id.MediaMetadataCompatBuilder, 3);
        int i = ToggleMessageCompanion + 81;
        Messages_gKt = i % 128;
        if (i % 2 != 0) {
            int i2 = 73 / 0;
        }
    }

    public ViewDynamicStackItemDatabindingBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, ColorUtils, WakelockPlusApiCompanion));
    }

    private ViewDynamicStackItemDatabindingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (TextView) objArr[1], (TextView) objArr[2], (View) objArr[3]);
        this.ToggleMessage = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApi = constraintLayout;
        constraintLayout.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        this.IsEnabledMessageCompanion.setTag(null);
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
        int i3 = WakelockPlusApiCodec + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        if (BR.WakelockPlusApiCodec != i) {
            return false;
        }
        IsEnabledMessage((StackItemVO) obj);
        int i5 = WakelockPlusApiCodec + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicStackItemDatabindingBinding
    public final void IsEnabledMessage(StackItemVO stackItemVO) {
        this.FlutterError = stackItemVO;
        synchronized (this) {
            this.ToggleMessage |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String value;
        String title;
        synchronized (this) {
            j = this.ToggleMessage;
            this.ToggleMessage = 0L;
        }
        StackItemVO stackItemVO = this.FlutterError;
        long j2 = j & 3;
        if (j2 == 0 || stackItemVO == null) {
            value = null;
            title = null;
        } else {
            value = stackItemVO.getValue();
            title = stackItemVO.getTitle();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.ColorUtilsCompanion, title);
            TextViewBindingAdapter.setText(this.IsEnabledMessageCompanion, value);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i5 = i4 + 47;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 87;
        WakelockPlusApiCodec = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
