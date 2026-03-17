package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.data.model.WealthPreviewVO;
import br.com.xp.dynamic.generated.callback.OnClickListener;
import br.com.xp.dynamic.presentation.adapter.renderers.WealthOptionPreviewControl;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicOptionPreviewDatabindingBindingImpl extends ViewDynamicOptionPreviewDatabindingBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts ToggleMessageCompanion = null;
    private static final SparseIntArray WakelockPlusApi = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long ArtificialStackFrames;
    private final View.OnClickListener Messages_gKt;
    private final View.OnClickListener ToggleMessage;
    private final View.OnClickListener WakelockPlusApiCompanioncodec2;

    public ViewDynamicOptionPreviewDatabindingBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, ToggleMessageCompanion, WakelockPlusApi));
    }

    private ViewDynamicOptionPreviewDatabindingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ConstraintLayout) objArr[0], (ImageView) objArr[3], (TextView) objArr[2], (TextView) objArr[1]);
        this.ArtificialStackFrames = -1L;
        this.FlutterError.setTag(null);
        this.ColorUtils.setTag(null);
        this.IsEnabledMessageCompanion.setTag(null);
        this.WakelockPlusApiCompanion.setTag(null);
        setRootTag(view);
        this.WakelockPlusApiCompanioncodec2 = new OnClickListener(this, 3);
        this.Messages_gKt = new OnClickListener(this, 1);
        this.ToggleMessage = new OnClickListener(this, 2);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ArtificialStackFrames = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ArtificialStackFrames != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = BR.WakelockPlusApiCodec;
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        if (BR.WakelockPlusApiCodec == i) {
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 85;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            int i6 = i5 % 2;
            ColorUtils((WealthPreviewVO) obj);
            int i7 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 67;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 5 % 3;
            }
        } else {
            if (BR.Messages_gKt != i) {
                int i9 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 25;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i9 % 128;
                int i10 = i9 % 2;
                return false;
            }
            ColorUtilsCompanion((WealthOptionPreviewControl) obj);
        }
        int i11 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i11 % 128;
        int i12 = i11 % 2;
        return true;
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicOptionPreviewDatabindingBinding
    public final void ColorUtils(WealthPreviewVO wealthPreviewVO) {
        this.IsEnabledMessage = wealthPreviewVO;
        synchronized (this) {
            this.ArtificialStackFrames |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicOptionPreviewDatabindingBinding
    public final void ColorUtilsCompanion(WealthOptionPreviewControl wealthOptionPreviewControl) {
        this.ColorUtilsCompanion = wealthOptionPreviewControl;
        synchronized (this) {
            this.ArtificialStackFrames |= 2;
        }
        notifyPropertyChanged(BR.Messages_gKt);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.ArtificialStackFrames;
            this.ArtificialStackFrames = 0L;
        }
        WealthPreviewVO wealthPreviewVO = this.IsEnabledMessage;
        WealthOptionPreviewControl wealthOptionPreviewControl = this.ColorUtilsCompanion;
        long j2 = 5 & j;
        String title = (j2 == 0 || wealthPreviewVO == null) ? null : wealthPreviewVO.getTitle();
        if ((j & 4) != 0) {
            this.ColorUtils.setOnClickListener(this.WakelockPlusApiCompanioncodec2);
            this.IsEnabledMessageCompanion.setOnClickListener(this.ToggleMessage);
            this.WakelockPlusApiCompanion.setOnClickListener(this.Messages_gKt);
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.WakelockPlusApiCompanion, title);
        }
    }

    @Override // br.com.xp.dynamic.generated.callback.OnClickListener.Listener
    public final void FlutterError(int i) {
        int i2 = 2 % 2;
        if (i == 1) {
            WealthPreviewVO wealthPreviewVO = this.IsEnabledMessage;
            WealthOptionPreviewControl wealthOptionPreviewControl = this.ColorUtilsCompanion;
            if (wealthOptionPreviewControl != null) {
                int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
                int i4 = i3 % 2;
                wealthOptionPreviewControl.onFilterOptionClicked(wealthPreviewVO);
                if (i4 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            return;
        }
        if (i != 2) {
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 87;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            if (i5 % 2 == 0) {
                if (i != 5) {
                    return;
                }
            } else if (i != 3) {
                return;
            }
            WealthPreviewVO wealthPreviewVO2 = this.IsEnabledMessage;
            WealthOptionPreviewControl wealthOptionPreviewControl2 = this.ColorUtilsCompanion;
            if (wealthOptionPreviewControl2 != null) {
                wealthOptionPreviewControl2.onFilterOptionClicked(wealthPreviewVO2);
                return;
            }
            return;
        }
        WealthPreviewVO wealthPreviewVO3 = this.IsEnabledMessage;
        WealthOptionPreviewControl wealthOptionPreviewControl3 = this.ColorUtilsCompanion;
        if (wealthOptionPreviewControl3 != null) {
            wealthOptionPreviewControl3.onFilterOptionClicked(wealthPreviewVO3);
            int i6 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 29;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i5 = i4 + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        throw null;
    }
}
