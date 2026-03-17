package br.com.xp.dynamic.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.data.model.ProductDetailRiskGeniusDisclaimerVo;
import br.com.xp.dynamic.domain.ActionControl;
import br.com.xp.dynamic.generated.callback.OnClickListener;
import br.com.xp.shared.binding.BindingAdapters;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicProductRiskGeniusBindingImpl extends ViewDynamicProductRiskGeniusBinding implements OnClickListener.Listener {
    private static int ICustomTabsCallback = 1;
    private static final SparseIntArray WakelockPlusApiCodec = null;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanion = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final View.OnClickListener ArtificialStackFrames;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final ConstraintLayout WakelockPlusApiCompanioncodec2;

    public ViewDynamicProductRiskGeniusBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 7, WakelockPlusApiCompanion, WakelockPlusApiCodec));
    }

    private ViewDynamicProductRiskGeniusBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ImageView) objArr[1], (ImageView) objArr[4], (FrameLayout) objArr[3], (TextView) objArr[2], (TextView) objArr[6], (TextView) objArr[5]);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1L;
        this.ColorUtilsCompanion.setTag(null);
        this.FlutterError.setTag(null);
        this.ColorUtils.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCompanioncodec2 = constraintLayout;
        constraintLayout.setTag(null);
        this.WakelockPlusApi.setTag(null);
        this.ToggleMessageCompanion.setTag(null);
        this.ToggleMessage.setTag(null);
        setRootTag(view);
        this.ArtificialStackFrames = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        if (BR.WakelockPlusApiCodec == i) {
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
            ICustomTabsCallback = i5 % 128;
            int i6 = i5 % 2;
            ColorUtilsCompanion((ProductDetailRiskGeniusDisclaimerVo) obj);
        } else if (BR.ArtificialStackFrames == i) {
            int i7 = ICustomTabsCallback + 13;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
            if (i7 % 2 != 0) {
                ColorUtils((String) obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            ColorUtils((String) obj);
        } else {
            if (BR.ToggleMessage != i) {
                return false;
            }
            FlutterError((ActionControl) obj);
        }
        return true;
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicProductRiskGeniusBinding
    public final void ColorUtilsCompanion(ProductDetailRiskGeniusDisclaimerVo productDetailRiskGeniusDisclaimerVo) {
        this.Messages_gKt = productDetailRiskGeniusDisclaimerVo;
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicProductRiskGeniusBinding
    public final void ColorUtils(String str) {
        this.IsEnabledMessageCompanion = str;
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 |= 2;
        }
        notifyPropertyChanged(BR.ArtificialStackFrames);
        super.requestRebind();
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicProductRiskGeniusBinding
    public final void FlutterError(ActionControl actionControl) {
        this.IsEnabledMessage = actionControl;
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 |= 4;
        }
        notifyPropertyChanged(BR.ToggleMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        int i;
        String title;
        String str;
        String str2;
        String body;
        synchronized (this) {
            j = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0L;
        }
        ProductDetailRiskGeniusDisclaimerVo productDetailRiskGeniusDisclaimerVo = this.Messages_gKt;
        String str3 = this.IsEnabledMessageCompanion;
        ActionControl actionControl = this.IsEnabledMessage;
        long j2 = 9 & j;
        boolean zIsEmpty = false;
        int riskValue = 0;
        String action = null;
        if (j2 != 0) {
            if (productDetailRiskGeniusDisclaimerVo != null) {
                String color = productDetailRiskGeniusDisclaimerVo.getColor();
                action = productDetailRiskGeniusDisclaimerVo.getAction();
                title = productDetailRiskGeniusDisclaimerVo.getTitle();
                body = productDetailRiskGeniusDisclaimerVo.getBody();
                riskValue = productDetailRiskGeniusDisclaimerVo.getRiskValue();
                str2 = color;
            } else {
                str2 = null;
                title = null;
                body = null;
            }
            String str4 = body;
            str = str2;
            i = riskValue;
            zIsEmpty = TextUtils.isEmpty(action);
            action = str4;
        } else {
            i = 0;
            title = null;
            str = null;
        }
        if ((10 & j) != 0) {
            BindingAdapters.ColorUtilsCompanion((View) this.ColorUtilsCompanion, str3);
        }
        if (j2 != 0) {
            BindingAdapters.ColorUtilsCompanion(this.FlutterError, zIsEmpty);
            BindingAdapters.ColorUtilsCompanion(this.ColorUtils, zIsEmpty);
            BindingAdapters.FlutterError(this.WakelockPlusApi, Integer.valueOf(i));
            TextViewBindingAdapter.setText(this.ToggleMessageCompanion, action);
            TextViewBindingAdapter.setText(this.ToggleMessage, title);
            BindingAdapters.FlutterError(this.ToggleMessage, str);
        }
        if ((j & 8) != 0) {
            this.ColorUtils.setOnClickListener(this.ArtificialStackFrames);
        }
    }

    @Override // br.com.xp.dynamic.generated.callback.OnClickListener.Listener
    public final void FlutterError(int i) {
        int i2 = 2 % 2;
        ProductDetailRiskGeniusDisclaimerVo productDetailRiskGeniusDisclaimerVo = this.Messages_gKt;
        ActionControl actionControl = this.IsEnabledMessage;
        if (actionControl != null) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
            ICustomTabsCallback = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            if (productDetailRiskGeniusDisclaimerVo != null) {
                actionControl.onActionSelected(productDetailRiskGeniusDisclaimerVo.getAction());
                int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 25;
                ICustomTabsCallback = i4 % 128;
                int i5 = i4 % 2;
            }
        }
        int i6 = ICustomTabsCallback + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsCallback + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }
}
