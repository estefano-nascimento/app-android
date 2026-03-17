package br.com.xpinc.stock.management.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwner;
import br.com.xpinc.stock.management.BR;
import br.com.xpinc.stock.management.R;
import br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphFragmentViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentStockPositionGraphBindingImpl extends FragmentStockPositionGraphBinding {
    private static final SparseIntArray IsEnabledMessage;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private long ColorUtilsCompanion;
    private final ConstraintLayout ToggleMessage;
    private final IncludeStockPositionErrorStateGraphBinding ToggleMessageCompanion;
    private final ViewFlipper WakelockPlusApi;
    private final IncludeStockPositionEmptyStateBinding WakelockPlusApiCompanion;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(5);
        IsEnabledMessageCompanion = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"include_stock_position_error_state_graph", "include_stock_position_empty_state"}, new int[]{3, 4}, new int[]{R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0, R.layout.ToggleMessageCompanion});
        Object obj = null;
        IsEnabledMessage = null;
        int i = WakelockPlusApiCodec + 35;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public FragmentStockPositionGraphBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, IsEnabledMessageCompanion, IsEnabledMessage));
    }

    private FragmentStockPositionGraphBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (RecyclerView) objArr[2]);
        this.ColorUtilsCompanion = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ToggleMessage = constraintLayout;
        constraintLayout.setTag(null);
        ViewFlipper viewFlipper = (ViewFlipper) objArr[1];
        this.WakelockPlusApi = viewFlipper;
        viewFlipper.setTag(null);
        IncludeStockPositionErrorStateGraphBinding includeStockPositionErrorStateGraphBinding = (IncludeStockPositionErrorStateGraphBinding) objArr[3];
        this.ToggleMessageCompanion = includeStockPositionErrorStateGraphBinding;
        setContainedBinding(includeStockPositionErrorStateGraphBinding);
        IncludeStockPositionEmptyStateBinding includeStockPositionEmptyStateBinding = (IncludeStockPositionEmptyStateBinding) objArr[4];
        this.WakelockPlusApiCompanion = includeStockPositionEmptyStateBinding;
        setContainedBinding(includeStockPositionEmptyStateBinding);
        this.ColorUtils.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ColorUtilsCompanion = 16L;
        }
        this.ToggleMessageCompanion.invalidateAll();
        this.WakelockPlusApiCompanion.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.ColorUtilsCompanion != 0) {
                return true;
            }
            return this.ToggleMessageCompanion.hasPendingBindings() || this.WakelockPlusApiCompanion.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        if (BR.IsEnabledMessage == i) {
            int i3 = WakelockPlusApiCompanioncodec2 + 77;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
            ColorUtils((StockPositionGraphFragmentViewModel) obj);
            z = i4 != 0;
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            int i6 = i5 % 2;
        }
        return z;
    }

    @Override // br.com.xpinc.stock.management.databinding.FragmentStockPositionGraphBinding
    public final void ColorUtils(StockPositionGraphFragmentViewModel stockPositionGraphFragmentViewModel) {
        this.FlutterError = stockPositionGraphFragmentViewModel;
        synchronized (this) {
            this.ColorUtilsCompanion |= 8;
        }
        notifyPropertyChanged(BR.IsEnabledMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            super.setLifecycleOwner(lifecycleOwner);
            this.ToggleMessageCompanion.setLifecycleOwner(lifecycleOwner);
            this.WakelockPlusApiCompanion.setLifecycleOwner(lifecycleOwner);
        } else {
            super.setLifecycleOwner(lifecycleOwner);
            this.ToggleMessageCompanion.setLifecycleOwner(lifecycleOwner);
            this.WakelockPlusApiCompanion.setLifecycleOwner(lifecycleOwner);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        if (i == 0) {
            return IsEnabledMessage(i2);
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            return ColorUtils(i2);
        }
        boolean zFlutterError = FlutterError(i2);
        int i6 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        WakelockPlusApiCompanioncodec2 = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 5 / 0;
        }
        return zFlutterError;
    }

    private boolean IsEnabledMessage(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.ColorUtilsCompanion |= 1;
        }
        return true;
    }

    private boolean FlutterError(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.ColorUtilsCompanion |= 2;
        }
        return true;
    }

    private boolean ColorUtils(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.ColorUtilsCompanion |= 4;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0071  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            r18 = this;
            r1 = r18
            monitor-enter(r18)
            long r2 = r1.ColorUtilsCompanion     // Catch: java.lang.Throwable -> Lac
            r4 = 0
            r1.ColorUtilsCompanion = r4     // Catch: java.lang.Throwable -> Lac
            monitor-exit(r18)
            br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphFragmentViewModel r0 = r1.FlutterError
            r6 = 31
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 28
            r9 = 26
            r11 = 25
            if (r6 == 0) goto L74
            long r14 = r2 & r11
            int r6 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r6 == 0) goto L34
            if (r0 == 0) goto L26
            androidx.lifecycle.MutableLiveData r6 = r0.IsEnabledMessageCompanion()
            goto L27
        L26:
            r6 = 0
        L27:
            r14 = 0
            r1.updateLiveDataRegistration(r14, r6)
            if (r6 == 0) goto L34
            java.lang.Object r6 = r6.getValue()
            java.lang.Integer r6 = (java.lang.Integer) r6
            goto L35
        L34:
            r6 = 0
        L35:
            long r14 = r2 & r9
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r14 == 0) goto L50
            if (r0 == 0) goto L42
            androidx.lifecycle.MutableLiveData r14 = r0.FlutterError()
            goto L43
        L42:
            r14 = 0
        L43:
            r15 = 1
            r1.updateLiveDataRegistration(r15, r14)
            if (r14 == 0) goto L51
            java.lang.Object r15 = r14.getValue()
            java.lang.Integer r15 = (java.lang.Integer) r15
            goto L51
        L50:
            r14 = 0
        L51:
            long r15 = r2 & r7
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto L71
            if (r0 == 0) goto L5e
            androidx.lifecycle.MutableLiveData r15 = r0.IsEnabledMessage()
            goto L5f
        L5e:
            r15 = 0
        L5f:
            r13 = 2
            r1.updateLiveDataRegistration(r13, r15)
            if (r15 == 0) goto L71
            java.lang.Object r13 = r15.getValue()
            java.lang.String r13 = (java.lang.String) r13
            r17 = r13
            r13 = r6
            r6 = r17
            goto L77
        L71:
            r13 = r6
            r6 = 0
            goto L77
        L74:
            r6 = 0
            r13 = 0
            r14 = 0
        L77:
            long r11 = r11 & r2
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r11 == 0) goto L81
            android.widget.ViewFlipper r11 = r1.WakelockPlusApi
            br.com.xpinc.commons.shared.binding.BindingAdapters.ColorUtils(r11, r13)
        L81:
            r11 = 24
            long r11 = r11 & r2
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r11 == 0) goto L8d
            br.com.xpinc.stock.management.databinding.IncludeStockPositionErrorStateGraphBinding r11 = r1.ToggleMessageCompanion
            r11.FlutterError(r0)
        L8d:
            long r7 = r7 & r2
            int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r0 == 0) goto L97
            br.com.xpinc.stock.management.databinding.IncludeStockPositionEmptyStateBinding r0 = r1.WakelockPlusApiCompanion
            r0.IsEnabledMessage(r6)
        L97:
            long r2 = r2 & r9
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto La1
            androidx.recyclerview.widget.RecyclerView r0 = r1.ColorUtils
            br.com.xpinc.commons.shared.binding.BindingAdapters.IsEnabledMessage(r0, r14)
        La1:
            br.com.xpinc.stock.management.databinding.IncludeStockPositionErrorStateGraphBinding r0 = r1.ToggleMessageCompanion
            executeBindingsOn(r0)
            br.com.xpinc.stock.management.databinding.IncludeStockPositionEmptyStateBinding r0 = r1.WakelockPlusApiCompanion
            executeBindingsOn(r0)
            return
        Lac:
            r0 = move-exception
            monitor-exit(r18)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.databinding.FragmentStockPositionGraphBindingImpl.executeBindings():void");
    }
}
