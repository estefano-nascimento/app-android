package br.com.xpinc.stock.management.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.management.BR;
import br.com.xpinc.stock.management.R;
import br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel;
import br.com.xpinc.stock.widget.xpviewcomponents.textview.XpTwoLineItemView;

/* JADX INFO: loaded from: classes3.dex */
public class IncludeStockPositionFooterBindingImpl extends IncludeStockPositionFooterBinding {
    private static int ArtificialStackFrames = 1;
    private static int Messages_gKt = 0;
    private static final ViewDataBinding.IncludedLayouts ToggleMessageCompanion = null;
    private static final SparseIntArray WakelockPlusApi;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private long ToggleMessage;
    private final ConstraintLayout WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApi = sparseIntArray;
        sparseIntArray.put(R.id.ICustomTabsService, 3);
        sparseIntArray.put(R.id.CoroutineDebuggingKt, 4);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 53;
        Messages_gKt = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public IncludeStockPositionFooterBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, ToggleMessageCompanion, WakelockPlusApi));
    }

    private IncludeStockPositionFooterBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (XpTwoLineItemView) objArr[2], (XpTwoLineItemView) objArr[1], (AppCompatImageView) objArr[4], (View) objArr[3]);
        this.ToggleMessage = -1L;
        this.FlutterError.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCompanion = constraintLayout;
        constraintLayout.setTag(null);
        this.ColorUtils.setTag(null);
        setRootTag(view);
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

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanioncodec2 + 115;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            if (BR.IsEnabledMessage == i) {
                int i4 = WakelockPlusApiCompanioncodec2 + 73;
                ArtificialStackFrames = i4 % 128;
                int i5 = i4 % 2;
                IsEnabledMessageCompanion((StockPositionFragmentViewModel) obj);
                z = true;
            } else {
                z = false;
            }
            int i6 = ArtificialStackFrames + 23;
            WakelockPlusApiCompanioncodec2 = i6 % 128;
            int i7 = i6 % 2;
            return z;
        }
        int i8 = BR.IsEnabledMessage;
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.databinding.IncludeStockPositionFooterBinding
    public final void IsEnabledMessageCompanion(StockPositionFragmentViewModel stockPositionFragmentViewModel) {
        this.IsEnabledMessageCompanion = stockPositionFragmentViewModel;
        synchronized (this) {
            this.ToggleMessage |= 2;
        }
        notifyPropertyChanged(BR.IsEnabledMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ArtificialStackFrames + 109;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        if (i != 0) {
            return false;
        }
        boolean zIsEnabledMessage = IsEnabledMessage(i2);
        int i6 = WakelockPlusApiCompanioncodec2 + 97;
        ArtificialStackFrames = i6 % 128;
        int i7 = i6 % 2;
        return zIsEnabledMessage;
    }

    private boolean IsEnabledMessage(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.ToggleMessage |= 1;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            r8 = this;
            monitor-enter(r8)
            long r0 = r8.ToggleMessage     // Catch: java.lang.Throwable -> L4f
            r2 = 0
            r8.ToggleMessage = r2     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r8)
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel r4 = r8.IsEnabledMessageCompanion
            r5 = 7
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            if (r0 == 0) goto L3b
            if (r4 == 0) goto L19
            androidx.lifecycle.MutableLiveData r2 = r4.WakelockPlusApiCompanionExternalSyntheticLambda1()
            goto L1a
        L19:
            r2 = r1
        L1a:
            r3 = 0
            r8.updateLiveDataRegistration(r3, r2)
            if (r2 == 0) goto L27
            java.lang.Object r2 = r2.getValue()
            br.com.xpinc.stock.management.position.positiontab.domain.model.StockFooterPosition r2 = (br.com.xpinc.stock.management.position.positiontab.domain.model.StockFooterPosition) r2
            goto L28
        L27:
            r2 = r1
        L28:
            if (r2 == 0) goto L3b
            java.lang.String r1 = r2.getTotalPositionString()
            java.lang.Double r3 = r2.getTotalPosition()
            java.lang.String r2 = r2.getTotalPLString()
            r7 = r2
            r2 = r1
            r1 = r3
            r3 = r7
            goto L3d
        L3b:
            r2 = r1
            r3 = r2
        L3d:
            if (r0 == 0) goto L4e
            br.com.xpinc.stock.widget.xpviewcomponents.textview.XpTwoLineItemView r0 = r8.FlutterError
            br.com.xpinc.stock.widget.xpviewcomponents.textview.XpTwoLineItemView.setColorByValue(r0, r1)
            br.com.xpinc.stock.widget.xpviewcomponents.textview.XpTwoLineItemView r0 = r8.FlutterError
            r0.setDescription(r2)
            br.com.xpinc.stock.widget.xpviewcomponents.textview.XpTwoLineItemView r0 = r8.ColorUtils
            r0.setDescription(r3)
        L4e:
            return
        L4f:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.databinding.IncludeStockPositionFooterBindingImpl.executeBindings():void");
    }
}
