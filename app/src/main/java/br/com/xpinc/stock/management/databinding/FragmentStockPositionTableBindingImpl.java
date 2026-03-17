package br.com.xpinc.stock.management.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.view.LifecycleOwner;
import br.com.xpinc.stock.management.BR;
import br.com.xpinc.stock.management.R;
import br.com.xpinc.stock.management.position.table.presentation.StockPositionTableFragmentViewModel;
import com.evrencoskun.tableview.TableView;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentStockPositionTableBindingImpl extends FragmentStockPositionTableBinding {
    private static int ArtificialStackFrames = 1;
    private static final ViewDataBinding.IncludedLayouts ColorUtilsCompanion;
    private static final SparseIntArray IsEnabledMessageCompanion;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private final IncludeStockPositionErrorStateBinding Messages_gKt;
    private long ToggleMessage;
    private final ConstraintLayout ToggleMessageCompanion;
    private final ViewFlipper WakelockPlusApiCompanion;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(5);
        ColorUtilsCompanion = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"include_stock_position_error_state", "include_stock_position_empty_state"}, new int[]{3, 4}, new int[]{R.layout.Messages_gKt, R.layout.ToggleMessageCompanion});
        IsEnabledMessageCompanion = null;
        int i = WakelockPlusApiCodec + 43;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public FragmentStockPositionTableBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, ColorUtilsCompanion, IsEnabledMessageCompanion));
    }

    private FragmentStockPositionTableBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (IncludeStockPositionEmptyStateBinding) objArr[4], (TableView) objArr[2]);
        this.ToggleMessage = -1L;
        setContainedBinding(this.IsEnabledMessage);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ToggleMessageCompanion = constraintLayout;
        constraintLayout.setTag(null);
        ViewFlipper viewFlipper = (ViewFlipper) objArr[1];
        this.WakelockPlusApiCompanion = viewFlipper;
        viewFlipper.setTag(null);
        IncludeStockPositionErrorStateBinding includeStockPositionErrorStateBinding = (IncludeStockPositionErrorStateBinding) objArr[3];
        this.Messages_gKt = includeStockPositionErrorStateBinding;
        setContainedBinding(includeStockPositionErrorStateBinding);
        this.FlutterError.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessage = 32L;
        }
        this.Messages_gKt.invalidateAll();
        this.IsEnabledMessage.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.ToggleMessage != 0) {
                return true;
            }
            return this.Messages_gKt.hasPendingBindings() || this.IsEnabledMessage.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        if (BR.IsEnabledMessage != i) {
            int i3 = WakelockPlusApiCompanioncodec2 + 77;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        int i5 = ArtificialStackFrames + 31;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        FlutterError((StockPositionTableFragmentViewModel) obj);
        return true;
    }

    @Override // br.com.xpinc.stock.management.databinding.FragmentStockPositionTableBinding
    public final void FlutterError(StockPositionTableFragmentViewModel stockPositionTableFragmentViewModel) {
        this.ColorUtils = stockPositionTableFragmentViewModel;
        synchronized (this) {
            this.ToggleMessage |= 16;
        }
        notifyPropertyChanged(BR.IsEnabledMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 7;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            super.setLifecycleOwner(lifecycleOwner);
            this.Messages_gKt.setLifecycleOwner(lifecycleOwner);
            this.IsEnabledMessage.setLifecycleOwner(lifecycleOwner);
            int i3 = 29 / 0;
        } else {
            super.setLifecycleOwner(lifecycleOwner);
            this.Messages_gKt.setLifecycleOwner(lifecycleOwner);
            this.IsEnabledMessage.setLifecycleOwner(lifecycleOwner);
        }
        int i4 = ArtificialStackFrames + 29;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 65 / 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ArtificialStackFrames + 53;
        int i5 = i4 % 128;
        WakelockPlusApiCompanioncodec2 = i5;
        if (i4 % 2 != 0) {
            throw null;
        }
        if (i == 0) {
            return FlutterError(i2);
        }
        int i6 = i5 + 123;
        int i7 = i6 % 128;
        ArtificialStackFrames = i7;
        int i8 = i6 % 2;
        if (i == 1) {
            return IsEnabledMessage(i2);
        }
        if (i == 2) {
            return ColorUtilsCompanion(i2);
        }
        int i9 = i7 + 101;
        WakelockPlusApiCompanioncodec2 = i9 % 128;
        int i10 = i9 % 2;
        if (i == 3) {
            return IsEnabledMessageCompanion(i2);
        }
        int i11 = i7 + 91;
        WakelockPlusApiCompanioncodec2 = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    private boolean FlutterError(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.ToggleMessage |= 1;
        }
        return true;
    }

    private boolean IsEnabledMessage(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.ToggleMessage |= 2;
        }
        return true;
    }

    private boolean ColorUtilsCompanion(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.ToggleMessage |= 4;
        }
        return true;
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.ToggleMessage |= 8;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008a  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            r25 = this;
            r1 = r25
            monitor-enter(r25)
            long r2 = r1.ToggleMessage     // Catch: java.lang.Throwable -> Lc5
            r4 = 0
            r1.ToggleMessage = r4     // Catch: java.lang.Throwable -> Lc5
            monitor-exit(r25)
            br.com.xpinc.stock.management.position.table.presentation.StockPositionTableFragmentViewModel r0 = r1.ColorUtils
            r6 = 59
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 50
            r9 = 56
            r11 = 49
            if (r6 == 0) goto L8c
            long r14 = r2 & r11
            int r6 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r14 = 0
            if (r6 == 0) goto L34
            if (r0 == 0) goto L27
            androidx.lifecycle.MutableLiveData r6 = r0.ColorUtils()
            goto L28
        L27:
            r6 = 0
        L28:
            r1.updateLiveDataRegistration(r14, r6)
            if (r6 == 0) goto L34
            java.lang.Object r6 = r6.getValue()
            java.lang.Integer r6 = (java.lang.Integer) r6
            goto L35
        L34:
            r6 = 0
        L35:
            long r15 = r2 & r7
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r13 = 1
            if (r15 == 0) goto L50
            if (r0 == 0) goto L43
            androidx.lifecycle.MutableLiveData r15 = r0.FlutterError()
            goto L44
        L43:
            r15 = 0
        L44:
            r1.updateLiveDataRegistration(r13, r15)
            if (r15 == 0) goto L51
            java.lang.Object r17 = r15.getValue()
            java.lang.Integer r17 = (java.lang.Integer) r17
            goto L51
        L50:
            r15 = 0
        L51:
            long r17 = r2 & r9
            int r17 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r17 == 0) goto L8a
            if (r0 == 0) goto L7c
            java.lang.Object[] r13 = new java.lang.Object[r13]
            r13[r14] = r0
            int r20 = kotlinx.serialization.json.internal.JsonToStringWriter.IsEnabledMessage()
            int r21 = kotlinx.serialization.json.internal.JsonToStringWriter.IsEnabledMessage()
            int r24 = kotlinx.serialization.json.internal.JsonToStringWriter.IsEnabledMessage()
            int r18 = kotlinx.serialization.json.internal.JsonToStringWriter.IsEnabledMessage()
            r19 = -816598991(0xffffffffcf53b031, float:-3.5515395E9)
            r22 = 816598991(0x30ac4fcf, float:1.253733E-9)
            r23 = r13
            java.lang.Object r13 = br.com.xpinc.stock.management.position.table.presentation.StockPositionTableFragmentViewModel.ColorUtils(r18, r19, r20, r21, r22, r23, r24)
            androidx.lifecycle.MutableLiveData r13 = (androidx.view.MutableLiveData) r13
            goto L7d
        L7c:
            r13 = 0
        L7d:
            r14 = 3
            r1.updateLiveDataRegistration(r14, r13)
            if (r13 == 0) goto L8a
            java.lang.Object r13 = r13.getValue()
            java.lang.String r13 = (java.lang.String) r13
            goto L8f
        L8a:
            r13 = 0
            goto L8f
        L8c:
            r6 = 0
            r13 = 0
            r15 = 0
        L8f:
            long r9 = r9 & r2
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 == 0) goto L99
            br.com.xpinc.stock.management.databinding.IncludeStockPositionEmptyStateBinding r9 = r1.IsEnabledMessage
            r9.IsEnabledMessage(r13)
        L99:
            long r9 = r2 & r11
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 == 0) goto La4
            android.widget.ViewFlipper r9 = r1.WakelockPlusApiCompanion
            br.com.xpinc.commons.shared.binding.BindingAdapters.ColorUtils(r9, r6)
        La4:
            r9 = 48
            long r9 = r9 & r2
            int r6 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r6 == 0) goto Lb0
            br.com.xpinc.stock.management.databinding.IncludeStockPositionErrorStateBinding r6 = r1.Messages_gKt
            r6.ColorUtilsCompanion(r0)
        Lb0:
            long r2 = r2 & r7
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto Lba
            com.evrencoskun.tableview.TableView r0 = r1.FlutterError
            br.com.xpinc.stock.management.position.table.presentation.adapter.BindingAdapterTable.ColorUtils(r0, r15)
        Lba:
            br.com.xpinc.stock.management.databinding.IncludeStockPositionErrorStateBinding r0 = r1.Messages_gKt
            executeBindingsOn(r0)
            br.com.xpinc.stock.management.databinding.IncludeStockPositionEmptyStateBinding r0 = r1.IsEnabledMessage
            executeBindingsOn(r0)
            return
        Lc5:
            r0 = move-exception
            monitor-exit(r25)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.databinding.FragmentStockPositionTableBindingImpl.executeBindings():void");
    }
}
