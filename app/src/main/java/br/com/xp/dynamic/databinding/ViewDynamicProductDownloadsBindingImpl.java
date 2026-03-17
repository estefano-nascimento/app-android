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
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.data.model.ProductDownloadsVO;
import br.com.xp.dynamic.domain.ActionControl;
import br.com.xp.dynamic.generated.callback.OnClickListener;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicProductDownloadsBindingImpl extends ViewDynamicProductDownloadsBinding implements OnClickListener.Listener {
    private static int ArtificialStackFrames = 1;
    private static int Messages_gKt = 0;
    private static final ViewDataBinding.IncludedLayouts ToggleMessage = null;
    private static final SparseIntArray ToggleMessageCompanion;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final View.OnClickListener WakelockPlusApi;
    private long WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.id.IEngagementSignalsCallbackStub, 2);
        int i = ArtificialStackFrames + 67;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public ViewDynamicProductDownloadsBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, ToggleMessage, ToggleMessageCompanion));
    }

    private ViewDynamicProductDownloadsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ConstraintLayout) objArr[0], (ImageView) objArr[2], (TextView) objArr[1]);
        this.WakelockPlusApiCompanion = -1L;
        this.IsEnabledMessage.setTag(null);
        this.FlutterError.setTag(null);
        setRootTag(view);
        this.WakelockPlusApi = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanion = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanion != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        if (BR.WakelockPlusApiCodec == i) {
            FlutterError((ProductDownloadsVO) obj);
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
        } else {
            if (BR.ToggleMessage != i) {
                return false;
            }
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
            WakelockPlusApiCodec = i5 % 128;
            int i6 = i5 % 2;
            ColorUtilsCompanion((ActionControl) obj);
        }
        return true;
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicProductDownloadsBinding
    public final void FlutterError(ProductDownloadsVO productDownloadsVO) {
        this.ColorUtils = productDownloadsVO;
        synchronized (this) {
            this.WakelockPlusApiCompanion |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicProductDownloadsBinding
    public final void ColorUtilsCompanion(ActionControl actionControl) {
        this.ColorUtilsCompanion = actionControl;
        synchronized (this) {
            this.WakelockPlusApiCompanion |= 2;
        }
        notifyPropertyChanged(BR.ToggleMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.WakelockPlusApiCompanion;
            this.WakelockPlusApiCompanion = 0L;
        }
        ProductDownloadsVO productDownloadsVO = this.ColorUtils;
        ActionControl actionControl = this.ColorUtilsCompanion;
        long j2 = 5 & j;
        String title = (j2 == 0 || productDownloadsVO == null) ? null : productDownloadsVO.getTitle();
        if ((j & 4) != 0) {
            this.IsEnabledMessage.setOnClickListener(this.WakelockPlusApi);
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.FlutterError, title);
        }
    }

    @Override // br.com.xp.dynamic.generated.callback.OnClickListener.Listener
    public final void FlutterError(int i) {
        int i2 = 2 % 2;
        ProductDownloadsVO productDownloadsVO = this.ColorUtils;
        ActionControl actionControl = this.ColorUtilsCompanion;
        if (actionControl != null) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
            int i4 = i3 % 128;
            WakelockPlusApiCodec = i4;
            int i5 = i3 % 2;
            if (productDownloadsVO != null) {
                int i6 = i4 + 111;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
                int i7 = i6 % 2;
                actionControl.onActionSelected(productDownloadsVO.getUrl());
            }
        }
        int i8 = WakelockPlusApiCodec + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i8 % 128;
        int i9 = i8 % 2;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCodec;
        int i5 = i4 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
