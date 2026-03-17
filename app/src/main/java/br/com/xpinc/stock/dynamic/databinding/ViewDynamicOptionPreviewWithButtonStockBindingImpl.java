package br.com.xpinc.stock.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xpinc.stock.dynamic.BR;
import br.com.xpinc.stock.dynamic.R;
import br.com.xpinc.stock.dynamic.data.model.OptionPreviewVO;
import br.com.xpinc.stock.dynamic.generated.callback.OnClickListener;
import br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionPreviewWithButtonControl;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewDynamicOptionPreviewWithButtonStockBindingImpl extends ViewDynamicOptionPreviewWithButtonStockBinding implements OnClickListener.Listener {
    private static int CoroutineDebuggingKt = 1;
    private static int ICustomTabsCallbackDefault = 0;
    private static final ViewDataBinding.IncludedLayouts ToggleMessage = null;
    private static final SparseIntArray WakelockPlusApi;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int _BOUNDARY = 1;
    private long ArtificialStackFrames;
    private final View.OnClickListener Messages_gKt;
    private final View.OnClickListener WakelockPlusApiCodec;
    private final ConstraintLayout WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final View.OnClickListener WakelockPlusApiCompanioncodec2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApi = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 5);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 71;
        _BOUNDARY = i % 128;
        if (i % 2 == 0) {
            int i2 = 23 / 0;
        }
    }

    public ViewDynamicOptionPreviewWithButtonStockBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, ToggleMessage, WakelockPlusApi));
    }

    private ViewDynamicOptionPreviewWithButtonStockBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ImageView) objArr[2], (ImageView) objArr[5], (ImageView) objArr[1], (SomaTextView) objArr[4], (SomaTextView) objArr[3]);
        this.ArtificialStackFrames = -1L;
        this.IsEnabledMessageCompanion.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = constraintLayout;
        constraintLayout.setTag(null);
        this.FlutterError.setTag(null);
        this.WakelockPlusApiCompanion.setTag(null);
        this.ToggleMessageCompanion.setTag(null);
        setRootTag(view);
        this.WakelockPlusApiCodec = new OnClickListener(this, 3);
        this.Messages_gKt = new OnClickListener(this, 1);
        this.WakelockPlusApiCompanioncodec2 = new OnClickListener(this, 2);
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

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean setVariable(int r3, java.lang.Object r4) {
        /*
            r2 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.dynamic.BR.FlutterError
            if (r1 != r3) goto Ld
            br.com.xpinc.stock.dynamic.data.model.OptionPreviewVO r4 = (br.com.xpinc.stock.dynamic.data.model.OptionPreviewVO) r4
            r2.ColorUtilsCompanion(r4)
            goto L1f
        Ld:
            int r1 = br.com.xpinc.stock.dynamic.BR.IsEnabledMessageCompanion
            if (r1 != r3) goto L21
            int r3 = br.com.xpinc.stock.dynamic.databinding.ViewDynamicOptionPreviewWithButtonStockBindingImpl.CoroutineDebuggingKt
            int r3 = r3 + 11
            int r1 = r3 % 128
            br.com.xpinc.stock.dynamic.databinding.ViewDynamicOptionPreviewWithButtonStockBindingImpl.ICustomTabsCallbackDefault = r1
            int r3 = r3 % r0
            br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionPreviewWithButtonControl r4 = (br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionPreviewWithButtonControl) r4
            r2.IsEnabledMessageCompanion(r4)
        L1f:
            r3 = 1
            goto L22
        L21:
            r3 = 0
        L22:
            int r4 = br.com.xpinc.stock.dynamic.databinding.ViewDynamicOptionPreviewWithButtonStockBindingImpl.CoroutineDebuggingKt
            int r4 = r4 + 53
            int r1 = r4 % 128
            br.com.xpinc.stock.dynamic.databinding.ViewDynamicOptionPreviewWithButtonStockBindingImpl.ICustomTabsCallbackDefault = r1
            int r4 = r4 % r0
            if (r4 != 0) goto L2e
            return r3
        L2e:
            r3 = 0
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.dynamic.databinding.ViewDynamicOptionPreviewWithButtonStockBindingImpl.setVariable(int, java.lang.Object):boolean");
    }

    @Override // br.com.xpinc.stock.dynamic.databinding.ViewDynamicOptionPreviewWithButtonStockBinding
    public final void ColorUtilsCompanion(OptionPreviewVO optionPreviewVO) {
        this.ColorUtils = optionPreviewVO;
        synchronized (this) {
            this.ArtificialStackFrames |= 1;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // br.com.xpinc.stock.dynamic.databinding.ViewDynamicOptionPreviewWithButtonStockBinding
    public final void IsEnabledMessageCompanion(OptionPreviewWithButtonControl optionPreviewWithButtonControl) {
        this.IsEnabledMessage = optionPreviewWithButtonControl;
        synchronized (this) {
            this.ArtificialStackFrames |= 2;
        }
        notifyPropertyChanged(BR.IsEnabledMessageCompanion);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String title;
        String name;
        synchronized (this) {
            j = this.ArtificialStackFrames;
            this.ArtificialStackFrames = 0L;
        }
        OptionPreviewVO optionPreviewVO = this.ColorUtils;
        OptionPreviewWithButtonControl optionPreviewWithButtonControl = this.IsEnabledMessage;
        long j2 = 5 & j;
        if (j2 == 0 || optionPreviewVO == null) {
            title = null;
            name = null;
        } else {
            title = optionPreviewVO.getTitle();
            name = optionPreviewVO.getName();
        }
        if ((j & 4) != 0) {
            this.IsEnabledMessageCompanion.setOnClickListener(this.WakelockPlusApiCompanioncodec2);
            this.FlutterError.setOnClickListener(this.Messages_gKt);
            this.WakelockPlusApiCompanion.setOnClickListener(this.WakelockPlusApiCodec);
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.WakelockPlusApiCompanion, name);
            TextViewBindingAdapter.setText(this.ToggleMessageCompanion, title);
        }
    }

    @Override // br.com.xpinc.stock.dynamic.generated.callback.OnClickListener.Listener
    public final void ColorUtils(int i) {
        int i2 = 2 % 2;
        if (i != 1) {
            int i3 = ICustomTabsCallbackDefault + 45;
            CoroutineDebuggingKt = i3 % 128;
            int i4 = i3 % 2;
            if (i != 2) {
                if (i == 3 && this.IsEnabledMessage != null) {
                    return;
                }
            } else if (this.IsEnabledMessage != null) {
                return;
            }
        } else {
            OptionPreviewVO optionPreviewVO = this.ColorUtils;
            OptionPreviewWithButtonControl optionPreviewWithButtonControl = this.IsEnabledMessage;
        }
        int i5 = CoroutineDebuggingKt + 19;
        ICustomTabsCallbackDefault = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsCallbackDefault + 27;
        int i5 = i4 % 128;
        CoroutineDebuggingKt = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 13;
        ICustomTabsCallbackDefault = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
