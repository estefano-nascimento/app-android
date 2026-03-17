package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.BR;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.comingsoon.ComingSoonViewModel;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityComingSoonBindingImpl extends ActivityComingSoonBinding {
    private static final SparseIntArray ToggleMessageCompanion;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApi = null;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private final ConstraintLayout ToggleMessage;
    private long WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.id.MediaControllerCompatMediaControllerImplApi21ExtraCallback, 5);
        int i = WakelockPlusApiCodec + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public ActivityComingSoonBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, WakelockPlusApi, ToggleMessageCompanion));
    }

    private ActivityComingSoonBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ImageView) objArr[1], (SomaButton) objArr[4], (SomaTextView) objArr[3], (SomaTextView) objArr[2], (SomaToolbar) objArr[5]);
        this.WakelockPlusApiCompanion = -1L;
        this.IsEnabledMessageCompanion.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ToggleMessage = constraintLayout;
        constraintLayout.setTag(null);
        this.ColorUtils.setTag(null);
        this.IsEnabledMessage.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        setRootTag(view);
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
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 111;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        if (BR.FlutterError == i) {
            int i5 = WakelockPlusApiCompanioncodec2 + 9;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            int i6 = i5 % 2;
            z = true;
            ColorUtils((ComingSoonViewModel) obj);
        } else {
            z = false;
        }
        int i7 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
        WakelockPlusApiCompanioncodec2 = i7 % 128;
        if (i7 % 2 == 0) {
            return z;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.financecomponenents.databinding.ActivityComingSoonBinding
    public final void ColorUtils(ComingSoonViewModel comingSoonViewModel) {
        this.FlutterError = comingSoonViewModel;
        synchronized (this) {
            this.WakelockPlusApiCompanion |= 2;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i5 = i4 + 73;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        if (i == 0) {
            return ColorUtilsCompanion(i2);
        }
        int i7 = i4 + 111;
        WakelockPlusApiCompanioncodec2 = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    private boolean ColorUtilsCompanion(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanion |= 1;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            r8 = this;
            monitor-enter(r8)
            long r0 = r8.WakelockPlusApiCompanion     // Catch: java.lang.Throwable -> L5a
            r2 = 0
            r8.WakelockPlusApiCompanion = r2     // Catch: java.lang.Throwable -> L5a
            monitor-exit(r8)
            br.com.xpinc.financecomponenents.comingsoon.ComingSoonViewModel r4 = r8.FlutterError
            r5 = 7
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            if (r0 == 0) goto L3c
            r2 = 0
            if (r4 == 0) goto L1a
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r3 = r4.IsEnabledMessage()
            goto L1b
        L1a:
            r3 = r2
        L1b:
            r8.updateLiveDataRegistration(r1, r3)
            if (r3 == 0) goto L26
            java.lang.Object r2 = r3.getValue()
            br.com.xpinc.financecomponenents.comingsoon.model.ComingSoon r2 = (br.com.xpinc.financecomponenents.comingsoon.model.ComingSoon) r2
        L26:
            if (r2 == 0) goto L3c
            int r1 = r2.getDescriptionText()
            int r3 = r2.getIllustrationRes()
            int r4 = r2.getHeadingText()
            int r2 = r2.getButtonText()
            r7 = r3
            r3 = r1
            r1 = r7
            goto L3f
        L3c:
            r2 = r1
            r3 = r2
            r4 = r3
        L3f:
            if (r0 == 0) goto L59
            android.widget.ImageView r0 = r8.IsEnabledMessageCompanion
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            br.com.xpinc.financecomponenents.comingsoon.BindingAdapter.IsEnabledMessage(r0, r1)
            com.xpinc.soma.buttons.SomaButton r0 = r8.ColorUtils
            r0.setText(r2)
            com.xpinc.soma.typography.SomaTextView r0 = r8.IsEnabledMessage
            r0.setText(r3)
            com.xpinc.soma.typography.SomaTextView r0 = r8.ColorUtilsCompanion
            r0.setText(r4)
        L59:
            return
        L5a:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.databinding.ActivityComingSoonBindingImpl.executeBindings():void");
    }
}
