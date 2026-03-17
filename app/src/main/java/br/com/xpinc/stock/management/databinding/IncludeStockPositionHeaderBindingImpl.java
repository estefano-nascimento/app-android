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
import br.com.xpinc.stock.widget.xpviewcomponents.XPSimpleFilter;

/* JADX INFO: loaded from: classes3.dex */
public class IncludeStockPositionHeaderBindingImpl extends IncludeStockPositionHeaderBinding implements OnClickListener.Listener {
    private static int ArtificialStackFrames = 0;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion = null;
    private static final SparseIntArray WakelockPlusApi = null;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private final View.OnClickListener Messages_gKt;
    private final View.OnClickListener ToggleMessage;
    private final View.OnClickListener ToggleMessageCompanion;
    private long WakelockPlusApiCompanion;
    private final ConstraintLayout WakelockPlusApiCompanionExternalSyntheticLambda1;

    public IncludeStockPositionHeaderBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, IsEnabledMessageCompanion, WakelockPlusApi));
    }

    private IncludeStockPositionHeaderBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ImageView) objArr[2], (ImageView) objArr[3], (XPSimpleFilter) objArr[1]);
        this.WakelockPlusApiCompanion = -1L;
        this.IsEnabledMessage.setTag(null);
        this.ColorUtils.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        this.Messages_gKt = new OnClickListener(this, 3);
        this.ToggleMessageCompanion = new OnClickListener(this, 1);
        this.ToggleMessage = new OnClickListener(this, 2);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanion = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanion != 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean setVariable(int r5, java.lang.Object r6) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.management.databinding.IncludeStockPositionHeaderBindingImpl.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 97
            int r2 = r1 % 128
            br.com.xpinc.stock.management.databinding.IncludeStockPositionHeaderBindingImpl.ArtificialStackFrames = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L17
            int r1 = br.com.xpinc.stock.management.BR.IsEnabledMessage
            r3 = 14
            int r3 = r3 / r2
            if (r1 != r5) goto L22
            goto L1b
        L17:
            int r1 = br.com.xpinc.stock.management.BR.IsEnabledMessage
            if (r1 != r5) goto L22
        L1b:
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel r6 = (br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel) r6
            r4.FlutterError(r6)
            r2 = 1
            goto L2b
        L22:
            int r5 = br.com.xpinc.stock.management.databinding.IncludeStockPositionHeaderBindingImpl.WakelockPlusApiCompanioncodec2
            int r5 = r5 + 17
            int r6 = r5 % 128
            br.com.xpinc.stock.management.databinding.IncludeStockPositionHeaderBindingImpl.ArtificialStackFrames = r6
            int r5 = r5 % r0
        L2b:
            int r5 = br.com.xpinc.stock.management.databinding.IncludeStockPositionHeaderBindingImpl.WakelockPlusApiCompanioncodec2
            int r5 = r5 + 75
            int r6 = r5 % 128
            br.com.xpinc.stock.management.databinding.IncludeStockPositionHeaderBindingImpl.ArtificialStackFrames = r6
            int r5 = r5 % r0
            if (r5 != 0) goto L37
            return r2
        L37:
            r5 = 0
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.databinding.IncludeStockPositionHeaderBindingImpl.setVariable(int, java.lang.Object):boolean");
    }

    @Override // br.com.xpinc.stock.management.databinding.IncludeStockPositionHeaderBinding
    public final void FlutterError(StockPositionFragmentViewModel stockPositionFragmentViewModel) {
        this.FlutterError = stockPositionFragmentViewModel;
        synchronized (this) {
            this.WakelockPlusApiCompanion |= 8;
        }
        notifyPropertyChanged(BR.IsEnabledMessage);
        super.requestRebind();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001a, code lost:
    
        r2 = r2 + 1;
        r1 = r2 % 128;
        br.com.xpinc.stock.management.databinding.IncludeStockPositionHeaderBindingImpl.ArtificialStackFrames = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if ((r2 % 2) == 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0023, code lost:
    
        if (r5 == 5) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0026, code lost:
    
        if (r5 == 2) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0028, code lost:
    
        r1 = r1 + 73;
        br.com.xpinc.stock.management.databinding.IncludeStockPositionHeaderBindingImpl.WakelockPlusApiCompanioncodec2 = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0030, code lost:
    
        r6 = (androidx.view.MutableLiveData) r6;
        r5 = ColorUtilsCompanion(r7);
        r6 = br.com.xpinc.stock.management.databinding.IncludeStockPositionHeaderBindingImpl.ArtificialStackFrames + 11;
        br.com.xpinc.stock.management.databinding.IncludeStockPositionHeaderBindingImpl.WakelockPlusApiCompanioncodec2 = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        if ((r6 % 2) != 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        r6 = 22 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0045, code lost:
    
        r6 = (androidx.view.MutableLiveData) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        return FlutterError(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        r6 = (androidx.view.MutableLiveData) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
    
        return IsEnabledMessageCompanion(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r5 != 0) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r5 != 0) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
    
        if (r5 == 1) goto L22;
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
            int r1 = br.com.xpinc.stock.management.databinding.IncludeStockPositionHeaderBindingImpl.ArtificialStackFrames
            int r1 = r1 + 113
            int r2 = r1 % 128
            br.com.xpinc.stock.management.databinding.IncludeStockPositionHeaderBindingImpl.WakelockPlusApiCompanioncodec2 = r2
            int r1 = r1 % r0
            r3 = 0
            if (r1 != 0) goto L15
            r1 = 14
            int r1 = r1 / r3
            if (r5 == 0) goto L4c
            goto L17
        L15:
            if (r5 == 0) goto L4c
        L17:
            r1 = 1
            if (r5 == r1) goto L45
            int r2 = r2 + r1
            int r1 = r2 % 128
            br.com.xpinc.stock.management.databinding.IncludeStockPositionHeaderBindingImpl.ArtificialStackFrames = r1
            int r2 = r2 % r0
            if (r2 == 0) goto L26
            r2 = 5
            if (r5 == r2) goto L30
            goto L28
        L26:
            if (r5 == r0) goto L30
        L28:
            int r1 = r1 + 73
            int r5 = r1 % 128
            br.com.xpinc.stock.management.databinding.IncludeStockPositionHeaderBindingImpl.WakelockPlusApiCompanioncodec2 = r5
            int r1 = r1 % r0
            return r3
        L30:
            androidx.lifecycle.MutableLiveData r6 = (androidx.view.MutableLiveData) r6
            boolean r5 = r4.ColorUtilsCompanion(r7)
            int r6 = br.com.xpinc.stock.management.databinding.IncludeStockPositionHeaderBindingImpl.ArtificialStackFrames
            int r6 = r6 + 11
            int r7 = r6 % 128
            br.com.xpinc.stock.management.databinding.IncludeStockPositionHeaderBindingImpl.WakelockPlusApiCompanioncodec2 = r7
            int r6 = r6 % r0
            if (r6 != 0) goto L44
            r6 = 22
            int r6 = r6 / r3
        L44:
            return r5
        L45:
            androidx.lifecycle.MutableLiveData r6 = (androidx.view.MutableLiveData) r6
            boolean r5 = r4.FlutterError(r7)
            return r5
        L4c:
            androidx.lifecycle.MutableLiveData r6 = (androidx.view.MutableLiveData) r6
            boolean r5 = r4.IsEnabledMessageCompanion(r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.databinding.IncludeStockPositionHeaderBindingImpl.onFieldChange(int, java.lang.Object, int):boolean");
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanion |= 1;
        }
        return true;
    }

    private boolean FlutterError(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanion |= 2;
        }
        return true;
    }

    private boolean ColorUtilsCompanion(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanion |= 4;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005d  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.databinding.IncludeStockPositionHeaderBindingImpl.executeBindings():void");
    }

    @Override // br.com.xpinc.stock.management.generated.callback.OnClickListener.Listener
    public final void IsEnabledMessage(int i) {
        int i2 = 2 % 2;
        if (i == 1) {
            StockPositionFragmentViewModel stockPositionFragmentViewModel = this.FlutterError;
            if (stockPositionFragmentViewModel != null) {
                stockPositionFragmentViewModel.ArtificialStackFrames();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == 3) {
                int i3 = ArtificialStackFrames + 67;
                WakelockPlusApiCompanioncodec2 = i3 % 128;
                int i4 = i3 % 2;
                StockPositionFragmentViewModel stockPositionFragmentViewModel2 = this.FlutterError;
                if (stockPositionFragmentViewModel2 != null) {
                    stockPositionFragmentViewModel2._CREATION();
                    return;
                }
                return;
            }
            return;
        }
        StockPositionFragmentViewModel stockPositionFragmentViewModel3 = this.FlutterError;
        if (stockPositionFragmentViewModel3 != null) {
            int i5 = WakelockPlusApiCompanioncodec2 + 89;
            ArtificialStackFrames = i5 % 128;
            if (i5 % 2 == 0) {
                stockPositionFragmentViewModel3.ICustomTabsCallbackDefault();
            } else {
                stockPositionFragmentViewModel3.ICustomTabsCallbackDefault();
                int i6 = 38 / 0;
            }
        }
    }
}
