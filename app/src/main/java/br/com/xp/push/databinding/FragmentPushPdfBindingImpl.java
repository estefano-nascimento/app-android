package br.com.xp.push.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xp.push.BR;
import br.com.xp.push.R;
import br.com.xp.push.generated.callback.OnClickListener;
import br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfViewModel;
import com.github.barteksc.pdfviewer.PDFView;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentPushPdfBindingImpl extends FragmentPushPdfBinding implements OnClickListener.Listener {
    private static int CoroutineDebuggingKt = 1;
    private static int ICustomTabsCallback = 0;
    private static int ICustomTabsCallbackDefault = 1;
    private static final SparseIntArray ToggleMessage;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanion = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final View.OnClickListener ArtificialStackFrames;
    private final View.OnClickListener WakelockPlusApiCodec;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final ConstraintLayout WakelockPlusApiCompanioncodec2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessage = sparseIntArray;
        sparseIntArray.put(R.id.IEngagementSignalsCallback_Parcel, 5);
        sparseIntArray.put(R.id.CoroutineDebuggingKt, 6);
        sparseIntArray.put(R.id.IEngagementSignalsCallback, 7);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        CoroutineDebuggingKt = i % 128;
        int i2 = i % 2;
    }

    public FragmentPushPdfBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 8, WakelockPlusApiCompanion, ToggleMessage));
    }

    private FragmentPushPdfBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaButton) objArr[3], (ImageView) objArr[6], (PDFView) objArr[7], (ConstraintLayout) objArr[5], (ImageView) objArr[4], (TextView) objArr[1], (TextView) objArr[2]);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1L;
        this.IsEnabledMessageCompanion.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCompanioncodec2 = constraintLayout;
        constraintLayout.setTag(null);
        this.WakelockPlusApi.setTag(null);
        this.Messages_gKt.setTag(null);
        this.ToggleMessageCompanion.setTag(null);
        setRootTag(view);
        this.WakelockPlusApiCodec = new OnClickListener(this, 1);
        this.ArtificialStackFrames = new OnClickListener(this, 2);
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
        boolean z;
        int i2 = 2 % 2;
        if (BR.FlutterError == i) {
            int i3 = ICustomTabsCallback + 7;
            ICustomTabsCallbackDefault = i3 % 128;
            int i4 = i3 % 2;
            IsEnabledMessageCompanion((PushPdfViewModel) obj);
            z = true;
        } else {
            z = false;
        }
        int i5 = ICustomTabsCallbackDefault + 117;
        ICustomTabsCallback = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 87 / 0;
        }
        return z;
    }

    @Override // br.com.xp.push.databinding.FragmentPushPdfBinding
    public final void IsEnabledMessageCompanion(PushPdfViewModel pushPdfViewModel) {
        this.ColorUtilsCompanion = pushPdfViewModel;
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 |= 4;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
    
        r5 = (androidx.view.MutableLiveData) r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0021, code lost:
    
        return FlutterError(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
    
        r5 = (androidx.view.MutableLiveData) r5;
        r4 = ColorUtilsCompanion(r6);
        r5 = br.com.xp.push.databinding.FragmentPushPdfBindingImpl.ICustomTabsCallback + 7;
        br.com.xp.push.databinding.FragmentPushPdfBindingImpl.ICustomTabsCallbackDefault = r5 % 128;
        r5 = r5 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r4 != 0) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r4 != 0) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
    
        if (r4 == 1) goto L11;
     */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onFieldChange(int r4, java.lang.Object r5, int r6) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.push.databinding.FragmentPushPdfBindingImpl.ICustomTabsCallbackDefault
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xp.push.databinding.FragmentPushPdfBindingImpl.ICustomTabsCallback = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L15
            r1 = 56
            int r1 = r1 / r2
            if (r4 == 0) goto L22
            goto L17
        L15:
            if (r4 == 0) goto L22
        L17:
            r0 = 1
            if (r4 == r0) goto L1b
            return r2
        L1b:
            androidx.lifecycle.MutableLiveData r5 = (androidx.view.MutableLiveData) r5
            boolean r4 = r3.FlutterError(r6)
            return r4
        L22:
            androidx.lifecycle.MutableLiveData r5 = (androidx.view.MutableLiveData) r5
            boolean r4 = r3.ColorUtilsCompanion(r6)
            int r5 = br.com.xp.push.databinding.FragmentPushPdfBindingImpl.ICustomTabsCallback
            int r5 = r5 + 7
            int r6 = r5 % 128
            br.com.xp.push.databinding.FragmentPushPdfBindingImpl.ICustomTabsCallbackDefault = r6
            int r5 = r5 % r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.databinding.FragmentPushPdfBindingImpl.onFieldChange(int, java.lang.Object, int):boolean");
    }

    private boolean ColorUtilsCompanion(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 |= 1;
        }
        return true;
    }

    private boolean FlutterError(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 |= 2;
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
            long r0 = r13.WakelockPlusApiCompanionExternalSyntheticLambda1     // Catch: java.lang.Throwable -> L79
            r2 = 0
            r13.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2     // Catch: java.lang.Throwable -> L79
            monitor-exit(r13)
            br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfViewModel r4 = r13.ColorUtilsCompanion
            r5 = 15
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            r6 = 14
            r8 = 13
            r10 = 0
            if (r5 == 0) goto L4e
            long r11 = r0 & r8
            int r5 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r5 == 0) goto L31
            if (r4 == 0) goto L23
            androidx.lifecycle.MutableLiveData r5 = r4.IsEnabledMessage()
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
            if (r11 == 0) goto L4f
            if (r4 == 0) goto L3f
            androidx.lifecycle.MutableLiveData r4 = r4.IsEnabledMessageCompanion()
            goto L40
        L3f:
            r4 = r10
        L40:
            r11 = 1
            r13.updateLiveDataRegistration(r11, r4)
            if (r4 == 0) goto L4f
            java.lang.Object r4 = r4.getValue()
            r10 = r4
            java.lang.String r10 = (java.lang.String) r10
            goto L4f
        L4e:
            r5 = r10
        L4f:
            r11 = 8
            long r11 = r11 & r0
            int r4 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r4 == 0) goto L64
            com.xpinc.soma.buttons.SomaButton r4 = r13.IsEnabledMessageCompanion
            android.view.View$OnClickListener r11 = r13.WakelockPlusApiCodec
            r4.setOnClickListener(r11)
            android.widget.ImageView r4 = r13.WakelockPlusApi
            android.view.View$OnClickListener r11 = r13.ArtificialStackFrames
            r4.setOnClickListener(r11)
        L64:
            long r6 = r6 & r0
            int r4 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r4 == 0) goto L6e
            android.widget.TextView r4 = r13.Messages_gKt
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r4, r10)
        L6e:
            long r0 = r0 & r8
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L78
            android.widget.TextView r0 = r13.ToggleMessageCompanion
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r0, r5)
        L78:
            return
        L79:
            r0 = move-exception
            monitor-exit(r13)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.databinding.FragmentPushPdfBindingImpl.executeBindings():void");
    }

    @Override // br.com.xp.push.generated.callback.OnClickListener.Listener
    public final void IsEnabledMessageCompanion(int i) {
        PushPdfViewModel pushPdfViewModel;
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallbackDefault + 53;
        int i4 = i3 % 128;
        ICustomTabsCallback = i4;
        int i5 = i3 % 2;
        if (i != 1) {
            int i6 = i4 + 7;
            ICustomTabsCallbackDefault = i6 % 128;
            int i7 = i6 % 2;
            if (i == 2 && (pushPdfViewModel = this.ColorUtilsCompanion) != null) {
                pushPdfViewModel.FlutterError();
                return;
            }
        } else {
            PushPdfViewModel pushPdfViewModel2 = this.ColorUtilsCompanion;
            if (pushPdfViewModel2 != null) {
                pushPdfViewModel2.ColorUtils();
            }
        }
        int i8 = ICustomTabsCallback + 63;
        ICustomTabsCallbackDefault = i8 % 128;
        int i9 = i8 % 2;
    }
}
