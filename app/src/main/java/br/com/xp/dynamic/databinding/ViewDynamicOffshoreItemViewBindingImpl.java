package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.data.model.OffshoreItemVO;
import br.com.xp.dynamic.generated.callback.OnClickListener;
import br.com.xp.dynamic.presentation.adapter.renderers.OffshoreItemControl;
import br.com.xp.dynamic.presentation.adapter.renderers.OffshoreItemViewRenderer;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicOffshoreItemViewBindingImpl extends ViewDynamicOffshoreItemViewBinding implements OnClickListener.Listener {
    private static final SparseIntArray ArtificialStackFrames;
    private static int CoroutineDebuggingKt = 1;
    private static int ICustomTabsCallback = 1;
    private static int ICustomTabsCallbackDefault;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanioncodec2 = null;
    private long WakelockPlusApiCodec;
    private final View.OnClickListener WakelockPlusApiCompanionExternalSyntheticLambda0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ArtificialStackFrames = sparseIntArray;
        sparseIntArray.put(R.id.MediaDescriptionCompatBuilder, 4);
        sparseIntArray.put(R.id.RatingCompat1, 5);
        sparseIntArray.put(R.id.IPostMessageServiceDefault, 6);
        int i = ICustomTabsCallback + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        int i2 = i % 2;
    }

    public ViewDynamicOffshoreItemViewBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 7, WakelockPlusApiCompanioncodec2, ArtificialStackFrames));
    }

    private ViewDynamicOffshoreItemViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ImageView) objArr[6], (ConstraintLayout) objArr[0], (TextView) objArr[1], (TextView) objArr[3], (View) objArr[4], (View) objArr[5], (ViewFlipper) objArr[2]);
        this.WakelockPlusApiCodec = -1L;
        this.FlutterError.setTag(null);
        this.WakelockPlusApiCompanion.setTag(null);
        this.ToggleMessageCompanion.setTag(null);
        this.Messages_gKt.setTag(null);
        setRootTag(view);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCodec = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCodec != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2;
        int i3 = 2 % 2;
        if (BR.WakelockPlusApiCompanionExternalSyntheticLambda0 == i) {
            int i4 = ICustomTabsCallbackDefault + 7;
            CoroutineDebuggingKt = i4 % 128;
            int i5 = i4 % 2;
            IsEnabledMessageCompanion((OffshoreItemViewRenderer) obj);
        } else {
            if (BR.WakelockPlusApiCodec == i) {
                ColorUtilsCompanion((OffshoreItemVO) obj);
                i2 = CoroutineDebuggingKt + 25;
            } else {
                if (BR.Messages_gKt != i) {
                    return false;
                }
                int i6 = CoroutineDebuggingKt + 3;
                ICustomTabsCallbackDefault = i6 % 128;
                int i7 = i6 % 2;
                ColorUtils((OffshoreItemControl) obj);
                if (i7 != 0) {
                    throw null;
                }
                i2 = CoroutineDebuggingKt + 109;
            }
            ICustomTabsCallbackDefault = i2 % 128;
            int i8 = i2 % 2;
        }
        return true;
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicOffshoreItemViewBinding
    public final void IsEnabledMessageCompanion(OffshoreItemViewRenderer offshoreItemViewRenderer) {
        this.ColorUtilsCompanion = offshoreItemViewRenderer;
        synchronized (this) {
            this.WakelockPlusApiCodec |= 2;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCompanionExternalSyntheticLambda0);
        super.requestRebind();
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicOffshoreItemViewBinding
    public final void ColorUtilsCompanion(OffshoreItemVO offshoreItemVO) {
        this.ColorUtils = offshoreItemVO;
        synchronized (this) {
            this.WakelockPlusApiCodec |= 4;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicOffshoreItemViewBinding
    public final void ColorUtils(OffshoreItemControl offshoreItemControl) {
        this.IsEnabledMessageCompanion = offshoreItemControl;
        synchronized (this) {
            this.WakelockPlusApiCodec |= 8;
        }
        notifyPropertyChanged(BR.Messages_gKt);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsCallbackDefault;
        int i5 = i4 + 91;
        CoroutineDebuggingKt = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
        if (i == 0) {
            return ColorUtils(i2);
        }
        int i6 = i4 + 115;
        CoroutineDebuggingKt = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    private boolean ColorUtils(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCodec |= 1;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            r11 = this;
            monitor-enter(r11)
            long r0 = r11.WakelockPlusApiCodec     // Catch: java.lang.Throwable -> L61
            r2 = 0
            r11.WakelockPlusApiCodec = r2     // Catch: java.lang.Throwable -> L61
            monitor-exit(r11)
            br.com.xp.dynamic.presentation.adapter.renderers.OffshoreItemViewRenderer r4 = r11.ColorUtilsCompanion
            br.com.xp.dynamic.data.model.OffshoreItemVO r5 = r11.ColorUtils
            br.com.xp.dynamic.presentation.adapter.renderers.OffshoreItemControl r6 = r11.IsEnabledMessageCompanion
            r6 = 19
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            r7 = 0
            if (r6 == 0) goto L2b
            if (r4 == 0) goto L1d
            androidx.lifecycle.MutableLiveData r4 = r4.getViewFlipperDisplayChild()
            goto L1e
        L1d:
            r4 = r7
        L1e:
            r8 = 0
            r11.updateLiveDataRegistration(r8, r4)
            if (r4 == 0) goto L2b
            java.lang.Object r4 = r4.getValue()
            java.lang.Integer r4 = (java.lang.Integer) r4
            goto L2c
        L2b:
            r4 = r7
        L2c:
            r8 = 20
            long r8 = r8 & r0
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r8 == 0) goto L3e
            if (r5 == 0) goto L3e
            java.lang.String r7 = r5.getTitle()
            java.lang.String r5 = r5.getValue()
            goto L3f
        L3e:
            r5 = r7
        L3f:
            r9 = 16
            long r0 = r0 & r9
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L4d
            androidx.constraintlayout.widget.ConstraintLayout r0 = r11.FlutterError
            android.view.View$OnClickListener r1 = r11.WakelockPlusApiCompanionExternalSyntheticLambda0
            r0.setOnClickListener(r1)
        L4d:
            if (r8 == 0) goto L59
            android.widget.TextView r0 = r11.WakelockPlusApiCompanion
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r0, r7)
            android.widget.TextView r0 = r11.ToggleMessageCompanion
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r0, r5)
        L59:
            if (r6 == 0) goto L60
            android.widget.ViewFlipper r0 = r11.Messages_gKt
            br.com.xpinc.mobile.commons.bindingadapters.CoreBindingAdapters.ColorUtilsCompanion(r0, r4)
        L60:
            return
        L61:
            r0 = move-exception
            monitor-exit(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.databinding.ViewDynamicOffshoreItemViewBindingImpl.executeBindings():void");
    }

    @Override // br.com.xp.dynamic.generated.callback.OnClickListener.Listener
    public final void FlutterError(int i) {
        OffshoreItemVO offshoreItemVO;
        OffshoreItemControl offshoreItemControl;
        int i2 = 2 % 2;
        int i3 = CoroutineDebuggingKt + 121;
        ICustomTabsCallbackDefault = i3 % 128;
        if (i3 % 2 != 0) {
            offshoreItemVO = this.ColorUtils;
            offshoreItemControl = this.IsEnabledMessageCompanion;
            int i4 = 92 / 0;
            if (offshoreItemControl == null) {
                return;
            }
        } else {
            offshoreItemVO = this.ColorUtils;
            offshoreItemControl = this.IsEnabledMessageCompanion;
            if (offshoreItemControl == null) {
                return;
            }
        }
        if (offshoreItemVO != null) {
            int i5 = ICustomTabsCallbackDefault + 125;
            CoroutineDebuggingKt = i5 % 128;
            int i6 = i5 % 2;
            offshoreItemControl.onActionSelected(offshoreItemVO.getAction());
            int i7 = CoroutineDebuggingKt + 59;
            ICustomTabsCallbackDefault = i7 % 128;
            int i8 = i7 % 2;
        }
    }
}
