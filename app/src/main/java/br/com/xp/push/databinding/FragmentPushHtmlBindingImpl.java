package br.com.xp.push.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xp.push.BR;
import br.com.xp.push.R;
import br.com.xp.push.shoppingCart.presentation.fragment.html.presentation.PushHtmlViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentPushHtmlBindingImpl extends FragmentPushHtmlBinding {
    private static int ArtificialStackFrames = 1;
    private static int ToggleMessage = 0;
    private static final SparseIntArray ToggleMessageCompanion;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanion = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private final ConstraintLayout Messages_gKt;
    private long WakelockPlusApi;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApiCompanioncodec2, 3);
        sparseIntArray.put(R.id.write, 4);
        int i = ToggleMessage + 33;
        ArtificialStackFrames = i % 128;
        int i2 = i % 2;
    }

    public FragmentPushHtmlBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, WakelockPlusApiCompanion, ToggleMessageCompanion));
    }

    private FragmentPushHtmlBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ConstraintLayout) objArr[3], (TextView) objArr[1], (TextView) objArr[2], (WebView) objArr[4]);
        this.WakelockPlusApi = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.Messages_gKt = constraintLayout;
        constraintLayout.setTag(null);
        this.FlutterError.setTag(null);
        this.ColorUtils.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApi = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApi != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        if (BR.FlutterError != i) {
            int i3 = WakelockPlusApiCompanioncodec2 + 63;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 101;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        FlutterError((PushHtmlViewModel) obj);
        return i6 != 0;
    }

    @Override // br.com.xp.push.databinding.FragmentPushHtmlBinding
    public final void FlutterError(PushHtmlViewModel pushHtmlViewModel) {
        this.ColorUtilsCompanion = pushHtmlViewModel;
        synchronized (this) {
            this.WakelockPlusApi |= 4;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        if (i == 0) {
            boolean zIsEnabledMessage = IsEnabledMessage(i2);
            int i4 = WakelockPlusApiCompanioncodec2 + 67;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            if (i4 % 2 == 0) {
                return zIsEnabledMessage;
            }
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        if (i == 1) {
            return IsEnabledMessageCompanion(i2);
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        int i6 = i5 % 128;
        WakelockPlusApiCompanioncodec2 = i6;
        int i7 = i5 % 2;
        int i8 = i6 + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    private boolean IsEnabledMessage(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApi |= 1;
        }
        return true;
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApi |= 2;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            r13 = this;
            monitor-enter(r13)
            long r0 = r13.WakelockPlusApi     // Catch: java.lang.Throwable -> L66
            r2 = 0
            r13.WakelockPlusApi = r2     // Catch: java.lang.Throwable -> L66
            monitor-exit(r13)
            br.com.xp.push.shoppingCart.presentation.fragment.html.presentation.PushHtmlViewModel r4 = r13.ColorUtilsCompanion
            r5 = 15
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            r6 = 14
            r8 = 13
            r10 = 0
            if (r5 == 0) goto L50
            long r11 = r0 & r8
            int r5 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r5 == 0) goto L31
            if (r4 == 0) goto L23
            androidx.lifecycle.MutableLiveData r5 = r4.ColorUtils()
            goto L24
        L23:
            r5 = r10
        L24:
            r11 = 0
            r13.updateLiveDataRegistration(r11, r5)
            if (r5 == 0) goto L31
            java.lang.Object r5 = r5.getValue()
            java.lang.String r5 = (java.lang.String) r5
            goto L32
        L31:
            r5 = r10
        L32:
            long r11 = r0 & r6
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 == 0) goto L4d
            if (r4 == 0) goto L3f
            androidx.lifecycle.MutableLiveData r4 = r4.IsEnabledMessage()
            goto L40
        L3f:
            r4 = r10
        L40:
            r11 = 1
            r13.updateLiveDataRegistration(r11, r4)
            if (r4 == 0) goto L4d
            java.lang.Object r4 = r4.getValue()
            java.lang.String r4 = (java.lang.String) r4
            r10 = r4
        L4d:
            r4 = r10
            r10 = r5
            goto L51
        L50:
            r4 = r10
        L51:
            long r8 = r8 & r0
            int r5 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r5 == 0) goto L5b
            android.widget.TextView r5 = r13.FlutterError
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r5, r10)
        L5b:
            long r0 = r0 & r6
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L65
            android.widget.TextView r0 = r13.ColorUtils
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r0, r4)
        L65:
            return
        L66:
            r0 = move-exception
            monitor-exit(r13)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.databinding.FragmentPushHtmlBindingImpl.executeBindings():void");
    }
}
