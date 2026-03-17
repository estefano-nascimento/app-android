package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.components.XPCircularProgress;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.data.model.WealthProductHeaderVO;
import br.com.xp.shared.binding.BindingAdapters;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicProductHeaderPositionBindingImpl extends ViewDynamicProductHeaderPositionBinding {
    private static int ArtificialStackFrames = 1;
    private static final ViewDataBinding.IncludedLayouts ToggleMessage = null;
    private static final SparseIntArray WakelockPlusApi;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private final ConstraintLayout Messages_gKt;
    private long ToggleMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApi = sparseIntArray;
        sparseIntArray.put(R.id.ITrustedWebActivityServiceStub, 4);
        int i = WakelockPlusApiCompanioncodec2 + 59;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public ViewDynamicProductHeaderPositionBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, ToggleMessage, WakelockPlusApi));
    }

    private ViewDynamicProductHeaderPositionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (XPCircularProgress) objArr[2], (View) objArr[4], (RecyclerView) objArr[3], (TextView) objArr[1]);
        this.ToggleMessageCompanion = -1L;
        this.IsEnabledMessageCompanion.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.Messages_gKt = constraintLayout;
        constraintLayout.setTag(null);
        this.ColorUtils.setTag(null);
        this.IsEnabledMessage.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessageCompanion = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ToggleMessageCompanion != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 89;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        if (BR.WakelockPlusApiCodec == i) {
            IsEnabledMessageCompanion((WealthProductHeaderVO) obj);
            return true;
        }
        int i5 = ArtificialStackFrames + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicProductHeaderPositionBinding
    public final void IsEnabledMessageCompanion(WealthProductHeaderVO wealthProductHeaderVO) {
        this.ColorUtilsCompanion = wealthProductHeaderVO;
        synchronized (this) {
            this.ToggleMessageCompanion |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        float percentage;
        String title;
        synchronized (this) {
            j = this.ToggleMessageCompanion;
            this.ToggleMessageCompanion = 0L;
        }
        WealthProductHeaderVO wealthProductHeaderVO = this.ColorUtilsCompanion;
        long j2 = 3 & j;
        if (j2 == 0 || wealthProductHeaderVO == null) {
            percentage = 0.0f;
            title = null;
        } else {
            percentage = wealthProductHeaderVO.getPercentage();
            title = wealthProductHeaderVO.getTitle();
        }
        if (j2 != 0) {
            this.IsEnabledMessageCompanion.setProgress(percentage);
            TextViewBindingAdapter.setText(this.IsEnabledMessage, title);
        }
        if ((j & 2) != 0) {
            BindingAdapters.FlutterError(this.ColorUtils, AppCompatResources.ColorUtilsCompanion(this.ColorUtils.getContext(), R.drawable.ColorUtilsCompanion));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
        int i5 = i4 % 128;
        ArtificialStackFrames = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
