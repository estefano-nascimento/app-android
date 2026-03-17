package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.data.model.FeedWarningVO;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicFeedWarningsBindingImpl extends ViewDynamicFeedWarningsBinding {
    private static final SparseIntArray FlutterError = null;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessage = null;
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;
    private long ColorUtilsCompanion;
    private final RelativeLayout ToggleMessageCompanion;

    public ViewDynamicFeedWarningsBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, IsEnabledMessage, FlutterError));
    }

    private ViewDynamicFeedWarningsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (TextView) objArr[1]);
        this.ColorUtilsCompanion = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.ToggleMessageCompanion = relativeLayout;
        relativeLayout.setTag(null);
        this.ColorUtils.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ColorUtilsCompanion = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ColorUtilsCompanion != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 25;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        if (BR.WakelockPlusApiCodec == i) {
            ColorUtilsCompanion((FeedWarningVO) obj);
            return true;
        }
        int i5 = WakelockPlusApi + 83;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicFeedWarningsBinding
    public final void ColorUtilsCompanion(FeedWarningVO feedWarningVO) {
        this.IsEnabledMessageCompanion = feedWarningVO;
        synchronized (this) {
            this.ColorUtilsCompanion |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.ColorUtilsCompanion;
            this.ColorUtilsCompanion = 0L;
        }
        FeedWarningVO feedWarningVO = this.IsEnabledMessageCompanion;
        long j2 = j & 3;
        String description = (j2 == 0 || feedWarningVO == null) ? null : feedWarningVO.getDescription();
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.ColorUtils, description);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = Messages_gKt + 41;
        int i5 = i4 % 128;
        WakelockPlusApi = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 115;
        Messages_gKt = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        throw null;
    }
}
