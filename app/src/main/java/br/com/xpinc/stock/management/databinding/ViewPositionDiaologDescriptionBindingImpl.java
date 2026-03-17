package br.com.xpinc.stock.management.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.management.BR;
import br.com.xpinc.stock.management.generated.callback.OnClickListener;
import br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewPositionDiaologDescriptionBindingImpl extends ViewPositionDiaologDescriptionBinding implements OnClickListener.Listener {
    private static final SparseIntArray FlutterError = null;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessage = null;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private final View.OnClickListener ColorUtilsCompanion;
    private long Messages_gKt;
    private final ConstraintLayout ToggleMessage;
    private final SomaTextView WakelockPlusApiCompanion;

    public ViewPositionDiaologDescriptionBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, IsEnabledMessage, FlutterError));
    }

    private ViewPositionDiaologDescriptionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ImageView) objArr[2]);
        this.Messages_gKt = -1L;
        this.IsEnabledMessageCompanion.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ToggleMessage = constraintLayout;
        constraintLayout.setTag(null);
        SomaTextView somaTextView = (SomaTextView) objArr[1];
        this.WakelockPlusApiCompanion = somaTextView;
        somaTextView.setTag(null);
        setRootTag(view);
        this.ColorUtilsCompanion = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Messages_gKt = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.Messages_gKt != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        if (BR.IsEnabledMessage != i) {
            int i3 = ToggleMessageCompanion + 71;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        int i5 = ToggleMessageCompanion + 99;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        ColorUtils((StockPositionFragmentViewModel) obj);
        return true;
    }

    @Override // br.com.xpinc.stock.management.databinding.ViewPositionDiaologDescriptionBinding
    public final void ColorUtils(StockPositionFragmentViewModel stockPositionFragmentViewModel) {
        this.ColorUtils = stockPositionFragmentViewModel;
        synchronized (this) {
            this.Messages_gKt |= 4;
        }
        notifyPropertyChanged(BR.IsEnabledMessage);
        super.requestRebind();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001a, code lost:
    
        r5 = r1 + 101;
        br.com.xpinc.stock.management.databinding.ViewPositionDiaologDescriptionBindingImpl.ToggleMessageCompanion = r5 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
    
        if ((r5 % 2) == 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0025, code lost:
    
        r1 = r1 + 93;
        br.com.xpinc.stock.management.databinding.ViewPositionDiaologDescriptionBindingImpl.ToggleMessageCompanion = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
    
        if ((r1 % 2) == 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
    
        r5 = 70 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        r6 = (androidx.view.MutableLiveData) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
    
        return ColorUtils(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0039, code lost:
    
        r6 = (androidx.view.MutableLiveData) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
    
        return FlutterError(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r5 != 0) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r5 != 0) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
    
        if (r5 == 1) goto L18;
     */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onFieldChange(int r5, java.lang.Object r6, int r7) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.management.databinding.ViewPositionDiaologDescriptionBindingImpl.WakelockPlusApi
            int r2 = r1 + 81
            int r3 = r2 % 128
            br.com.xpinc.stock.management.databinding.ViewPositionDiaologDescriptionBindingImpl.ToggleMessageCompanion = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 == 0) goto L15
            r2 = 82
            int r2 = r2 / r3
            if (r5 == 0) goto L39
            goto L17
        L15:
            if (r5 == 0) goto L39
        L17:
            r2 = 1
            if (r5 == r2) goto L32
            int r5 = r1 + 101
            int r6 = r5 % 128
            br.com.xpinc.stock.management.databinding.ViewPositionDiaologDescriptionBindingImpl.ToggleMessageCompanion = r6
            int r5 = r5 % r0
            if (r5 == 0) goto L24
            goto L25
        L24:
            r2 = r3
        L25:
            int r1 = r1 + 93
            int r5 = r1 % 128
            br.com.xpinc.stock.management.databinding.ViewPositionDiaologDescriptionBindingImpl.ToggleMessageCompanion = r5
            int r1 = r1 % r0
            if (r1 == 0) goto L31
            r5 = 70
            int r5 = r5 / r3
        L31:
            return r2
        L32:
            androidx.lifecycle.MutableLiveData r6 = (androidx.view.MutableLiveData) r6
            boolean r5 = r4.ColorUtils(r7)
            return r5
        L39:
            androidx.lifecycle.MutableLiveData r6 = (androidx.view.MutableLiveData) r6
            boolean r5 = r4.FlutterError(r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.databinding.ViewPositionDiaologDescriptionBindingImpl.onFieldChange(int, java.lang.Object, int):boolean");
    }

    private boolean FlutterError(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.Messages_gKt |= 1;
        }
        return true;
    }

    private boolean ColorUtils(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.Messages_gKt |= 2;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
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
            long r2 = r1.Messages_gKt     // Catch: java.lang.Throwable -> La2
            r4 = 0
            r1.Messages_gKt = r4     // Catch: java.lang.Throwable -> La2
            monitor-exit(r21)
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel r0 = r1.ColorUtils
            r6 = 15
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 14
            r9 = 13
            r11 = 0
            r12 = 0
            if (r6 == 0) goto L74
            long r13 = r2 & r9
            int r6 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r6 == 0) goto L33
            if (r0 == 0) goto L26
            androidx.lifecycle.MutableLiveData r6 = r0.IsEnabledMessageCompanion()
            goto L27
        L26:
            r6 = r12
        L27:
            r1.updateLiveDataRegistration(r11, r6)
            if (r6 == 0) goto L33
            java.lang.Object r6 = r6.getValue()
            java.lang.String r6 = (java.lang.String) r6
            goto L34
        L33:
            r6 = r12
        L34:
            long r13 = r2 & r7
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r13 == 0) goto L73
            r13 = 1
            if (r0 == 0) goto L62
            java.lang.Object[] r15 = new java.lang.Object[r13]
            r15[r11] = r0
            int r14 = br.com.xpinc.widgets.tabbar.R.string.IsEnabledMessage()
            int r19 = br.com.xpinc.widgets.tabbar.R.string.IsEnabledMessage()
            int r17 = br.com.xpinc.widgets.tabbar.R.string.IsEnabledMessage()
            int r0 = br.com.xpinc.widgets.tabbar.R.string.IsEnabledMessage()
            r16 = 434621624(0x19e7ccb8, float:2.3967525E-23)
            r20 = -434621584(0xffffffffe6183370, float:-1.7968714E23)
            r11 = r15
            r15 = r0
            r18 = r11
            java.lang.Object r0 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.ColorUtilsCompanion(r14, r15, r16, r17, r18, r19, r20)
            androidx.lifecycle.MutableLiveData r0 = (androidx.view.MutableLiveData) r0
            goto L63
        L62:
            r0 = r12
        L63:
            r1.updateLiveDataRegistration(r13, r0)
            if (r0 == 0) goto L6f
            java.lang.Object r0 = r0.getValue()
            r12 = r0
            java.lang.Boolean r12 = (java.lang.Boolean) r12
        L6f:
            boolean r11 = androidx.databinding.ViewDataBinding.safeUnbox(r12)
        L73:
            r12 = r6
        L74:
            r13 = 8
            long r13 = r13 & r2
            int r0 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r0 == 0) goto L82
            android.widget.ImageView r0 = r1.IsEnabledMessageCompanion
            android.view.View$OnClickListener r6 = r1.ColorUtilsCompanion
            r0.setOnClickListener(r6)
        L82:
            long r6 = r2 & r7
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 == 0) goto L97
            android.widget.ImageView r0 = r1.IsEnabledMessageCompanion
            br.com.xpinc.commons.shared.binding.BindingAdapters.FlutterError(r0, r11)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.ToggleMessage
            br.com.xpinc.commons.shared.binding.BindingAdapters.FlutterError(r0, r11)
            com.xpinc.soma.typography.SomaTextView r0 = r1.WakelockPlusApiCompanion
            br.com.xpinc.commons.shared.binding.BindingAdapters.FlutterError(r0, r11)
        L97:
            long r2 = r2 & r9
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto La1
            com.xpinc.soma.typography.SomaTextView r0 = r1.WakelockPlusApiCompanion
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r0, r12)
        La1:
            return
        La2:
            r0 = move-exception
            monitor-exit(r21)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.databinding.ViewPositionDiaologDescriptionBindingImpl.executeBindings():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b A[PHI: r0
      0x001b: PHI (r0v5 br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel) = 
      (r0v4 br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel)
      (r0v9 br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel)
     binds: [B:8:0x0019, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xpinc.stock.management.generated.callback.OnClickListener.Listener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(int r11) {
        /*
            r10 = this;
            r11 = 2
            int r0 = r11 % r11
            int r0 = br.com.xpinc.stock.management.databinding.ViewPositionDiaologDescriptionBindingImpl.WakelockPlusApi
            int r0 = r0 + 23
            int r1 = r0 % 128
            br.com.xpinc.stock.management.databinding.ViewPositionDiaologDescriptionBindingImpl.ToggleMessageCompanion = r1
            int r0 = r0 % r11
            r1 = 0
            if (r0 == 0) goto L17
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel r0 = r10.ColorUtils
            r2 = 44
            int r2 = r2 / r1
            if (r0 == 0) goto L39
            goto L1b
        L17:
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel r0 = r10.ColorUtils
            if (r0 == 0) goto L39
        L1b:
            r2 = 1
            java.lang.Object[] r7 = new java.lang.Object[r2]
            r7[r1] = r0
            int r3 = br.com.xpinc.widgets.tabbar.R.string.IsEnabledMessage()
            int r8 = br.com.xpinc.widgets.tabbar.R.string.IsEnabledMessage()
            int r6 = br.com.xpinc.widgets.tabbar.R.string.IsEnabledMessage()
            int r4 = br.com.xpinc.widgets.tabbar.R.string.IsEnabledMessage()
            r5 = -314527103(0xffffffffed40b281, float:-3.7273075E27)
            r9 = 314527112(0x12bf4d88, float:1.2072908E-27)
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.ColorUtilsCompanion(r3, r4, r5, r6, r7, r8, r9)
        L39:
            int r0 = br.com.xpinc.stock.management.databinding.ViewPositionDiaologDescriptionBindingImpl.WakelockPlusApi
            int r0 = r0 + 51
            int r1 = r0 % 128
            br.com.xpinc.stock.management.databinding.ViewPositionDiaologDescriptionBindingImpl.ToggleMessageCompanion = r1
            int r0 = r0 % r11
            if (r0 != 0) goto L45
            return
        L45:
            r11 = 0
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.databinding.ViewPositionDiaologDescriptionBindingImpl.IsEnabledMessage(int):void");
    }
}
