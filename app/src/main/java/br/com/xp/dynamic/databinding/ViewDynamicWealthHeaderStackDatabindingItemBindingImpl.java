package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.data.model.StackHeaderItemVO;
import br.com.xp.dynamic.domain.ActionControl;
import br.com.xp.dynamic.generated.callback.OnClickListener;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicWealthHeaderStackDatabindingItemBindingImpl extends ViewDynamicWealthHeaderStackDatabindingItemBinding implements OnClickListener.Listener {
    private static int ArtificialStackFrames = 1;
    private static final SparseIntArray Messages_gKt;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApi = null;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long ToggleMessage;
    private final View.OnClickListener ToggleMessageCompanion;
    private final RelativeLayout WakelockPlusApiCompanioncodec2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Messages_gKt = sparseIntArray;
        sparseIntArray.put(R.id.ITrustedWebActivityCallbackStub, 4);
        int i = ArtificialStackFrames + 21;
        WakelockPlusApiCodec = i % 128;
        if (i % 2 != 0) {
            int i2 = 92 / 0;
        }
    }

    public ViewDynamicWealthHeaderStackDatabindingItemBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, WakelockPlusApi, Messages_gKt));
    }

    private ViewDynamicWealthHeaderStackDatabindingItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ImageView) objArr[3], (ImageView) objArr[4], (TextView) objArr[1], (TextView) objArr[2]);
        this.ToggleMessage = -1L;
        this.IsEnabledMessageCompanion.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.WakelockPlusApiCompanioncodec2 = relativeLayout;
        relativeLayout.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        this.WakelockPlusApiCompanion.setTag(null);
        setRootTag(view);
        this.ToggleMessageCompanion = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessage = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ToggleMessage != 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean setVariable(int r4, java.lang.Object r5) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.databinding.ViewDynamicWealthHeaderStackDatabindingItemBindingImpl.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 67
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ViewDynamicWealthHeaderStackDatabindingItemBindingImpl.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L32
            int r1 = br.com.xp.dynamic.BR.WakelockPlusApiCodec
            if (r1 != r4) goto L19
            br.com.xp.dynamic.data.model.StackHeaderItemVO r5 = (br.com.xp.dynamic.data.model.StackHeaderItemVO) r5
            r3.IsEnabledMessage(r5)
            goto L22
        L19:
            int r1 = br.com.xp.dynamic.BR.ColorUtilsCompanion
            if (r1 != r4) goto L24
            br.com.xp.dynamic.domain.ActionControl r5 = (br.com.xp.dynamic.domain.ActionControl) r5
            r3.ColorUtilsCompanion(r5)
        L22:
            r4 = 1
            goto L25
        L24:
            r4 = 0
        L25:
            int r5 = br.com.xp.dynamic.databinding.ViewDynamicWealthHeaderStackDatabindingItemBindingImpl.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r5 = r5 + 101
            int r1 = r5 % 128
            br.com.xp.dynamic.databinding.ViewDynamicWealthHeaderStackDatabindingItemBindingImpl.WakelockPlusApiCompanionExternalSyntheticLambda1 = r1
            int r5 = r5 % r0
            if (r5 != 0) goto L31
            return r4
        L31:
            throw r2
        L32:
            int r4 = br.com.xp.dynamic.BR.WakelockPlusApiCodec
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.databinding.ViewDynamicWealthHeaderStackDatabindingItemBindingImpl.setVariable(int, java.lang.Object):boolean");
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicWealthHeaderStackDatabindingItemBinding
    public final void IsEnabledMessage(StackHeaderItemVO stackHeaderItemVO) {
        this.ColorUtils = stackHeaderItemVO;
        synchronized (this) {
            this.ToggleMessage |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicWealthHeaderStackDatabindingItemBinding
    public final void ColorUtilsCompanion(ActionControl actionControl) {
        this.IsEnabledMessage = actionControl;
        synchronized (this) {
            this.ToggleMessage |= 2;
        }
        notifyPropertyChanged(BR.ColorUtilsCompanion);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String value;
        String title;
        synchronized (this) {
            j = this.ToggleMessage;
            this.ToggleMessage = 0L;
        }
        StackHeaderItemVO stackHeaderItemVO = this.ColorUtils;
        ActionControl actionControl = this.IsEnabledMessage;
        long j2 = 5 & j;
        if (j2 == 0 || stackHeaderItemVO == null) {
            value = null;
            title = null;
        } else {
            value = stackHeaderItemVO.getValue();
            title = stackHeaderItemVO.getTitle();
        }
        if ((j & 4) != 0) {
            this.IsEnabledMessageCompanion.setOnClickListener(this.ToggleMessageCompanion);
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.ColorUtilsCompanion, title);
            TextViewBindingAdapter.setText(this.WakelockPlusApiCompanion, value);
        }
    }

    @Override // br.com.xp.dynamic.generated.callback.OnClickListener.Listener
    public final void FlutterError(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            StackHeaderItemVO stackHeaderItemVO = this.ColorUtils;
            ActionControl actionControl = this.IsEnabledMessage;
            if (actionControl == null || stackHeaderItemVO == null) {
                return;
            }
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 87;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            if (i4 % 2 != 0) {
                actionControl.onActionSelected(stackHeaderItemVO.getAction());
                return;
            } else {
                actionControl.onActionSelected(stackHeaderItemVO.getAction());
                throw null;
            }
        }
        StackHeaderItemVO stackHeaderItemVO2 = this.ColorUtils;
        ActionControl actionControl2 = this.IsEnabledMessage;
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
        int i5 = i4 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
