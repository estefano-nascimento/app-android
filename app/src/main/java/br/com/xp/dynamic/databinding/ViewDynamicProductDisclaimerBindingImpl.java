package br.com.xp.dynamic.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.data.model.ProductDetailDisclaimerVO;
import br.com.xp.dynamic.domain.ActionControl;
import br.com.xp.dynamic.generated.callback.OnClickListener;
import br.com.xp.shared.binding.BindingAdapters;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicProductDisclaimerBindingImpl extends ViewDynamicProductDisclaimerBinding implements OnClickListener.Listener {
    private static final SparseIntArray Messages_gKt = null;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApi = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private long ToggleMessageCompanion;
    private final ConstraintLayout WakelockPlusApiCodec;
    private final View.OnClickListener WakelockPlusApiCompanion;

    public ViewDynamicProductDisclaimerBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, WakelockPlusApi, Messages_gKt));
    }

    private ViewDynamicProductDisclaimerBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ImageView) objArr[1], (ImageView) objArr[2], (TextView) objArr[4], (TextView) objArr[3]);
        this.ToggleMessageCompanion = -1L;
        this.ColorUtils.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCodec = constraintLayout;
        constraintLayout.setTag(null);
        this.FlutterError.setTag(null);
        this.ToggleMessage.setTag(null);
        setRootTag(view);
        this.WakelockPlusApiCompanion = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessageCompanion = 4L;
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
        int i2;
        int i3 = 2 % 2;
        if (BR.WakelockPlusApiCodec == i) {
            int i4 = WakelockPlusApiCompanioncodec2 + 67;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
            FlutterError((ProductDetailDisclaimerVO) obj);
            i2 = WakelockPlusApiCompanioncodec2 + 17;
        } else {
            if (BR.ToggleMessage != i) {
                return false;
            }
            IsEnabledMessage((ActionControl) obj);
            i2 = WakelockPlusApiCompanioncodec2 + 95;
        }
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i6 = i2 % 2;
        int i7 = WakelockPlusApiCompanioncodec2 + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i7 % 128;
        int i8 = i7 % 2;
        return true;
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicProductDisclaimerBinding
    public final void FlutterError(ProductDetailDisclaimerVO productDetailDisclaimerVO) {
        this.IsEnabledMessageCompanion = productDetailDisclaimerVO;
        synchronized (this) {
            this.ToggleMessageCompanion |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicProductDisclaimerBinding
    public final void IsEnabledMessage(ActionControl actionControl) {
        this.IsEnabledMessage = actionControl;
        synchronized (this) {
            this.ToggleMessageCompanion |= 2;
        }
        notifyPropertyChanged(BR.ToggleMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        boolean zIsEmpty;
        String str;
        String title;
        String str2;
        String body;
        String titleColor;
        String icon;
        synchronized (this) {
            j = this.ToggleMessageCompanion;
            this.ToggleMessageCompanion = 0L;
        }
        ProductDetailDisclaimerVO productDetailDisclaimerVO = this.IsEnabledMessageCompanion;
        ActionControl actionControl = this.IsEnabledMessage;
        long j2 = 5 & j;
        String action = null;
        if (j2 != 0) {
            if (productDetailDisclaimerVO != null) {
                action = productDetailDisclaimerVO.getAction();
                titleColor = productDetailDisclaimerVO.getTitleColor();
                title = productDetailDisclaimerVO.getTitle();
                icon = productDetailDisclaimerVO.getIcon();
                body = productDetailDisclaimerVO.getBody();
            } else {
                body = null;
                titleColor = null;
                title = null;
                icon = null;
            }
            String str3 = titleColor;
            str = body;
            zIsEmpty = TextUtils.isEmpty(action);
            action = icon;
            str2 = str3;
        } else {
            zIsEmpty = false;
            str = null;
            title = null;
            str2 = null;
        }
        if (j2 != 0) {
            BindingAdapters.ColorUtilsCompanion(this.ColorUtils, action);
            BindingAdapters.ColorUtilsCompanion(this.ColorUtilsCompanion, zIsEmpty);
            TextViewBindingAdapter.setText(this.FlutterError, str);
            TextViewBindingAdapter.setText(this.ToggleMessage, title);
            BindingAdapters.FlutterError(this.ToggleMessage, str2);
        }
        if ((j & 4) != 0) {
            this.ColorUtilsCompanion.setOnClickListener(this.WakelockPlusApiCompanion);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    @Override // br.com.xp.dynamic.generated.callback.OnClickListener.Listener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(int r5) {
        /*
            r4 = this;
            r5 = 2
            int r0 = r5 % r5
            int r0 = br.com.xp.dynamic.databinding.ViewDynamicProductDisclaimerBindingImpl.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r0 = r0 + 45
            int r1 = r0 % 128
            br.com.xp.dynamic.databinding.ViewDynamicProductDisclaimerBindingImpl.WakelockPlusApiCompanioncodec2 = r1
            int r0 = r0 % r5
            br.com.xp.dynamic.data.model.ProductDetailDisclaimerVO r0 = r4.IsEnabledMessageCompanion
            br.com.xp.dynamic.domain.ActionControl r1 = r4.IsEnabledMessage
            if (r1 == 0) goto L2c
            int r2 = br.com.xp.dynamic.databinding.ViewDynamicProductDisclaimerBindingImpl.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r2 = r2 + 71
            int r3 = r2 % 128
            br.com.xp.dynamic.databinding.ViewDynamicProductDisclaimerBindingImpl.WakelockPlusApiCompanioncodec2 = r3
            int r2 = r2 % r5
            if (r2 != 0) goto L23
            r2 = 6
            int r2 = r2 / 0
            if (r0 == 0) goto L2c
            goto L25
        L23:
            if (r0 == 0) goto L2c
        L25:
            java.lang.String r0 = r0.getAction()
            r1.onActionSelected(r0)
        L2c:
            int r0 = br.com.xp.dynamic.databinding.ViewDynamicProductDisclaimerBindingImpl.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r0 = r0 + 57
            int r1 = r0 % 128
            br.com.xp.dynamic.databinding.ViewDynamicProductDisclaimerBindingImpl.WakelockPlusApiCompanioncodec2 = r1
            int r0 = r0 % r5
            if (r0 == 0) goto L38
            return
        L38:
            r5 = 0
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.databinding.ViewDynamicProductDisclaimerBindingImpl.FlutterError(int):void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 73;
        int i5 = i4 % 128;
        WakelockPlusApiCompanioncodec2 = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
