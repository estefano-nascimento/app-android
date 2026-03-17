package br.com.xpinc.stock.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.commons.shared.binding.BindingAdapters;
import br.com.xpinc.stock.dynamic.BR;
import br.com.xpinc.stock.dynamic.data.model.InsightItemVO;
import br.com.xpinc.stock.dynamic.domain.ActionNewsItemVo;
import br.com.xpinc.stock.dynamic.generated.callback.OnClickListener;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewDynamicNewsItemStockBindingImpl extends ViewDynamicNewsItemStockBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts ToggleMessageCompanion = null;
    private static final SparseIntArray WakelockPlusApi = null;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private long Messages_gKt;
    private final View.OnClickListener ToggleMessage;
    private final ConstraintLayout WakelockPlusApiCompanionExternalSyntheticLambda1;

    public ViewDynamicNewsItemStockBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, ToggleMessageCompanion, WakelockPlusApi));
    }

    private ViewDynamicNewsItemStockBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (AppCompatImageView) objArr[4], (SomaTextView) objArr[3], (SomaTextView) objArr[2], (SomaTextView) objArr[1]);
        this.Messages_gKt = -1L;
        this.ColorUtils.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = constraintLayout;
        constraintLayout.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        this.IsEnabledMessage.setTag(null);
        this.WakelockPlusApiCompanion.setTag(null);
        setRootTag(view);
        this.ToggleMessage = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Messages_gKt = 4L;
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
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        if (BR.FlutterError != i) {
            if (BR.IsEnabledMessage != i) {
                return false;
            }
            int i5 = WakelockPlusApiCodec + 103;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            int i6 = i5 % 2;
            IsEnabledMessage((ActionNewsItemVo) obj);
            if (i6 != 0) {
                throw null;
            }
        } else {
            int i7 = WakelockPlusApiCodec + 73;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
            int i8 = i7 % 2;
            IsEnabledMessageCompanion((InsightItemVO) obj);
        }
        int i9 = WakelockPlusApiCodec + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i9 % 128;
        int i10 = i9 % 2;
        return true;
    }

    @Override // br.com.xpinc.stock.dynamic.databinding.ViewDynamicNewsItemStockBinding
    public final void IsEnabledMessageCompanion(InsightItemVO insightItemVO) {
        this.IsEnabledMessageCompanion = insightItemVO;
        synchronized (this) {
            this.Messages_gKt |= 1;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // br.com.xpinc.stock.dynamic.databinding.ViewDynamicNewsItemStockBinding
    public final void IsEnabledMessage(ActionNewsItemVo actionNewsItemVo) {
        this.FlutterError = actionNewsItemVo;
        synchronized (this) {
            this.Messages_gKt |= 2;
        }
        notifyPropertyChanged(BR.IsEnabledMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String dateString;
        String summary;
        String image;
        String title;
        synchronized (this) {
            j = this.Messages_gKt;
            this.Messages_gKt = 0L;
        }
        InsightItemVO insightItemVO = this.IsEnabledMessageCompanion;
        ActionNewsItemVo actionNewsItemVo = this.FlutterError;
        long j2 = 5 & j;
        if (j2 == 0 || insightItemVO == null) {
            dateString = null;
            summary = null;
            image = null;
            title = null;
        } else {
            dateString = insightItemVO.getDateString();
            image = insightItemVO.getImage();
            title = insightItemVO.getTitle();
            summary = insightItemVO.getSummary();
        }
        if (j2 != 0) {
            BindingAdapters.FlutterError(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -735238863, new Object[]{this.ColorUtils, image}, 735238866, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
            TextViewBindingAdapter.setText(this.ColorUtilsCompanion, dateString);
            TextViewBindingAdapter.setText(this.IsEnabledMessage, summary);
            TextViewBindingAdapter.setText(this.WakelockPlusApiCompanion, title);
        }
        if ((j & 4) != 0) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.setOnClickListener(this.ToggleMessage);
        }
    }

    @Override // br.com.xpinc.stock.dynamic.generated.callback.OnClickListener.Listener
    public final void ColorUtils(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCodec + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            InsightItemVO insightItemVO = this.IsEnabledMessageCompanion;
            ActionNewsItemVo actionNewsItemVo = this.FlutterError;
            if (actionNewsItemVo != null) {
                actionNewsItemVo.FlutterError(insightItemVO);
                int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
                WakelockPlusApiCodec = i4 % 128;
                int i5 = i4 % 2;
                return;
            }
            return;
        }
        InsightItemVO insightItemVO2 = this.IsEnabledMessageCompanion;
        ActionNewsItemVo actionNewsItemVo2 = this.FlutterError;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCodec;
        int i5 = i4 + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 54 / 0;
        }
        return false;
    }
}
