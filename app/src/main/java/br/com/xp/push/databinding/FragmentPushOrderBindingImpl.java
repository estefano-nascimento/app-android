package br.com.xp.push.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.push.BR;
import br.com.xp.push.R;
import br.com.xp.push.shoppingCart.presentation.fragment.order.presentation.PushOrderViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentPushOrderBindingImpl extends FragmentPushOrderBinding {
    private static int CoroutineDebuggingKt = 1;
    private static final SparseIntArray WakelockPlusApi;
    private static int WakelockPlusApiCodec = 0;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanion = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final NestedScrollView ArtificialStackFrames;
    private long WakelockPlusApiCompanioncodec2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApi = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApiCompanioncodec2, 5);
        sparseIntArray.put(R.id._BOUNDARY, 6);
        sparseIntArray.put(R.id.IPostMessageServiceDefault, 7);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        int i2 = i % 2;
    }

    public FragmentPushOrderBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 8, WakelockPlusApiCompanion, WakelockPlusApi));
    }

    private FragmentPushOrderBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ConstraintLayout) objArr[5], (Group) objArr[6], (RecyclerView) objArr[7], (TextView) objArr[4], (TextView) objArr[3], (TextView) objArr[1], (TextView) objArr[2]);
        this.WakelockPlusApiCompanioncodec2 = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.ArtificialStackFrames = nestedScrollView;
        nestedScrollView.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        this.Messages_gKt.setTag(null);
        this.ToggleMessage.setTag(null);
        this.ToggleMessageCompanion.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanioncodec2 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        boolean z;
        int i2 = 2 % 2;
        int i3 = CoroutineDebuggingKt + 111;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        if (BR.FlutterError == i) {
            IsEnabledMessageCompanion((PushOrderViewModel) obj);
            int i5 = CoroutineDebuggingKt + 95;
            WakelockPlusApiCodec = i5 % 128;
            int i6 = i5 % 2;
            z = true;
        } else {
            z = false;
        }
        int i7 = WakelockPlusApiCodec + 3;
        CoroutineDebuggingKt = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 70 / 0;
        }
        return z;
    }

    @Override // br.com.xp.push.databinding.FragmentPushOrderBinding
    public final void IsEnabledMessageCompanion(PushOrderViewModel pushOrderViewModel) {
        this.IsEnabledMessageCompanion = pushOrderViewModel;
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 |= 16;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = CoroutineDebuggingKt;
        int i5 = i4 + 7;
        WakelockPlusApiCodec = i5 % 128;
        Object obj2 = null;
        if (i5 % 2 != 0) {
            throw null;
        }
        if (i == 0) {
            return FlutterError(i2);
        }
        int i6 = i4 + 95;
        int i7 = i6 % 128;
        WakelockPlusApiCodec = i7;
        if (i6 % 2 == 0 ? i == 1 : i == 0) {
            return IsEnabledMessageCompanion(i2);
        }
        if (i == 2) {
            return ColorUtilsCompanion(i2);
        }
        int i8 = i7 + 41;
        int i9 = i8 % 128;
        CoroutineDebuggingKt = i9;
        if (i8 % 2 != 0 ? i != 3 : i != 4) {
            int i10 = i9 + 59;
            WakelockPlusApiCodec = i10 % 128;
            return i10 % 2 != 0;
        }
        boolean zColorUtils = ColorUtils(i2);
        int i11 = CoroutineDebuggingKt + 79;
        WakelockPlusApiCodec = i11 % 128;
        if (i11 % 2 == 0) {
            return zColorUtils;
        }
        obj2.hashCode();
        throw null;
    }

    private boolean FlutterError(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 |= 1;
        }
        return true;
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 |= 2;
        }
        return true;
    }

    private boolean ColorUtilsCompanion(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 |= 4;
        }
        return true;
    }

    private boolean ColorUtils(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 |= 8;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008d  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            r21 = this;
            r1 = r21
            monitor-enter(r21)
            long r2 = r1.WakelockPlusApiCompanioncodec2     // Catch: java.lang.Throwable -> Lbf
            r4 = 0
            r1.WakelockPlusApiCompanioncodec2 = r4     // Catch: java.lang.Throwable -> Lbf
            monitor-exit(r21)
            br.com.xp.push.shoppingCart.presentation.fragment.order.presentation.PushOrderViewModel r0 = r1.IsEnabledMessageCompanion
            r6 = 63
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 50
            r9 = 56
            r11 = 52
            r13 = 49
            if (r6 == 0) goto L90
            long r16 = r2 & r13
            int r6 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r6 == 0) goto L36
            if (r0 == 0) goto L28
            androidx.lifecycle.MutableLiveData r6 = r0.ColorUtilsCompanion()
            goto L29
        L28:
            r6 = 0
        L29:
            r15 = 0
            r1.updateLiveDataRegistration(r15, r6)
            if (r6 == 0) goto L36
            java.lang.Object r6 = r6.getValue()
            java.lang.String r6 = (java.lang.String) r6
            goto L37
        L36:
            r6 = 0
        L37:
            long r17 = r2 & r7
            int r15 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r15 == 0) goto L52
            if (r0 == 0) goto L44
            androidx.lifecycle.MutableLiveData r15 = r0.IsEnabledMessageCompanion()
            goto L45
        L44:
            r15 = 0
        L45:
            r13 = 1
            r1.updateLiveDataRegistration(r13, r15)
            if (r15 == 0) goto L52
            java.lang.Object r13 = r15.getValue()
            java.lang.String r13 = (java.lang.String) r13
            goto L53
        L52:
            r13 = 0
        L53:
            long r14 = r2 & r11
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r14 == 0) goto L6e
            if (r0 == 0) goto L60
            androidx.lifecycle.MutableLiveData r14 = r0.ColorUtils()
            goto L61
        L60:
            r14 = 0
        L61:
            r15 = 2
            r1.updateLiveDataRegistration(r15, r14)
            if (r14 == 0) goto L6e
            java.lang.Object r14 = r14.getValue()
            java.lang.String r14 = (java.lang.String) r14
            goto L6f
        L6e:
            r14 = 0
        L6f:
            long r19 = r2 & r9
            int r15 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            if (r15 == 0) goto L8d
            if (r0 == 0) goto L7c
            androidx.lifecycle.MutableLiveData r0 = r0.FlutterError()
            goto L7d
        L7c:
            r0 = 0
        L7d:
            r15 = 3
            r1.updateLiveDataRegistration(r15, r0)
            if (r0 == 0) goto L8d
            java.lang.Object r0 = r0.getValue()
            r15 = r0
            java.lang.String r15 = (java.lang.String) r15
            r0 = r15
            r15 = r14
            goto L94
        L8d:
            r15 = r14
            r0 = 0
            goto L94
        L90:
            r0 = 0
            r6 = 0
            r13 = 0
            r15 = 0
        L94:
            long r11 = r11 & r2
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r11 == 0) goto L9e
            android.widget.TextView r11 = r1.ColorUtilsCompanion
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r11, r15)
        L9e:
            long r9 = r9 & r2
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 == 0) goto La8
            android.widget.TextView r9 = r1.Messages_gKt
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r9, r0)
        La8:
            long r7 = r7 & r2
            int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r0 == 0) goto Lb2
            android.widget.TextView r0 = r1.ToggleMessage
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r0, r13)
        Lb2:
            r7 = 49
            long r2 = r2 & r7
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto Lbe
            android.widget.TextView r0 = r1.ToggleMessageCompanion
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r0, r6)
        Lbe:
            return
        Lbf:
            r0 = move-exception
            monitor-exit(r21)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.databinding.FragmentPushOrderBindingImpl.executeBindings():void");
    }
}
