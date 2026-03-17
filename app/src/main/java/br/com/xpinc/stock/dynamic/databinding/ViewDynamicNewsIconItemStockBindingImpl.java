package br.com.xpinc.stock.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xpinc.commons.shared.binding.BindingAdapters;
import br.com.xpinc.stock.dynamic.BR;
import br.com.xpinc.stock.dynamic.R;
import br.com.xpinc.stock.dynamic.data.model.InsightItemVO;
import br.com.xpinc.stock.dynamic.domain.ActionNewsItemVo;
import br.com.xpinc.stock.dynamic.generated.callback.OnClickListener;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewDynamicNewsIconItemStockBindingImpl extends ViewDynamicNewsIconItemStockBinding implements OnClickListener.Listener {
    private static int ArtificialStackFrames = 1;
    private static final ViewDataBinding.IncludedLayouts ToggleMessage = null;
    private static final SparseIntArray ToggleMessageCompanion;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private final View.OnClickListener Messages_gKt;
    private final RelativeLayout WakelockPlusApi;
    private long WakelockPlusApiCompanion;
    private final SomaTextView WakelockPlusApiCompanionExternalSyntheticLambda0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApi, 4);
        int i = WakelockPlusApiCompanioncodec2 + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        int i2 = i % 2;
    }

    public ViewDynamicNewsIconItemStockBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, ToggleMessage, ToggleMessageCompanion));
    }

    private ViewDynamicNewsIconItemStockBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ImageView) objArr[4], (ImageView) objArr[1], (SomaTextView) objArr[2]);
        this.WakelockPlusApiCompanion = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.WakelockPlusApi = relativeLayout;
        relativeLayout.setTag(null);
        SomaTextView somaTextView = (SomaTextView) objArr[3];
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = somaTextView;
        somaTextView.setTag(null);
        this.ColorUtils.setTag(null);
        this.IsEnabledMessage.setTag(null);
        setRootTag(view);
        this.Messages_gKt = new OnClickListener(this, 1);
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
        int i3 = ArtificialStackFrames + 125;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            if (BR.FlutterError == i) {
                ColorUtils((InsightItemVO) obj);
            } else {
                if (BR.IsEnabledMessage != i) {
                    return false;
                }
                int i4 = ArtificialStackFrames + 85;
                WakelockPlusApiCodec = i4 % 128;
                int i5 = i4 % 2;
                ColorUtilsCompanion((ActionNewsItemVo) obj);
            }
            return true;
        }
        int i6 = BR.FlutterError;
        throw null;
    }

    @Override // br.com.xpinc.stock.dynamic.databinding.ViewDynamicNewsIconItemStockBinding
    public final void ColorUtils(InsightItemVO insightItemVO) {
        this.IsEnabledMessageCompanion = insightItemVO;
        synchronized (this) {
            this.WakelockPlusApiCompanion |= 1;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // br.com.xpinc.stock.dynamic.databinding.ViewDynamicNewsIconItemStockBinding
    public final void ColorUtilsCompanion(ActionNewsItemVo actionNewsItemVo) {
        this.FlutterError = actionNewsItemVo;
        synchronized (this) {
            this.WakelockPlusApiCompanion |= 2;
        }
        notifyPropertyChanged(BR.IsEnabledMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String dateString;
        String title;
        String image;
        synchronized (this) {
            j = this.WakelockPlusApiCompanion;
            this.WakelockPlusApiCompanion = 0L;
        }
        InsightItemVO insightItemVO = this.IsEnabledMessageCompanion;
        ActionNewsItemVo actionNewsItemVo = this.FlutterError;
        long j2 = 5 & j;
        if (j2 == 0 || insightItemVO == null) {
            dateString = null;
            title = null;
            image = null;
        } else {
            dateString = insightItemVO.getDateString();
            image = insightItemVO.getImage();
            title = insightItemVO.getTitle();
        }
        if ((j & 4) != 0) {
            this.WakelockPlusApi.setOnClickListener(this.Messages_gKt);
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.WakelockPlusApiCompanionExternalSyntheticLambda0, dateString);
            BindingAdapters.IsEnabledMessageCompanion(this.ColorUtils, image);
            TextViewBindingAdapter.setText(this.IsEnabledMessage, title);
        }
    }

    @Override // br.com.xpinc.stock.dynamic.generated.callback.OnClickListener.Listener
    public final void ColorUtils(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCodec + 63;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        InsightItemVO insightItemVO = this.IsEnabledMessageCompanion;
        ActionNewsItemVo actionNewsItemVo = this.FlutterError;
        if (actionNewsItemVo != null) {
            int i5 = WakelockPlusApiCodec + 61;
            ArtificialStackFrames = i5 % 128;
            int i6 = i5 % 2;
            actionNewsItemVo.FlutterError(insightItemVO);
            if (i6 == 0) {
                throw null;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ArtificialStackFrames + 15;
        int i5 = i4 % 128;
        WakelockPlusApiCodec = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 53;
        ArtificialStackFrames = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        throw null;
    }
}
