package br.com.xpinc.stock.analysis.assetlist.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwner;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.stock.analysis.assetlist.BR;
import br.com.xpinc.stock.analysis.assetlist.R;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentStockAssetsListBindingImpl extends FragmentStockAssetsListBinding {
    private static final ViewDataBinding.IncludedLayouts ColorUtils;
    private static int ToggleMessage = 1;
    private static final SparseIntArray ToggleMessageCompanion;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private long Messages_gKt;
    private final ConstraintLayout WakelockPlusApiCompanion;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(5);
        ColorUtils = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"stock_assets_list_loading_state"}, new int[]{1}, new int[]{R.layout.IsEnabledMessageCompanion});
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.id.ColorUtilsCompanion, 2);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 3);
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 4);
        int i = ToggleMessage + 123;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public FragmentStockAssetsListBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, ColorUtils, ToggleMessageCompanion));
    }

    private FragmentStockAssetsListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ConstraintLayout) objArr[2], (SomaXpFeedbackMessageView) objArr[4], (StockAssetsListLoadingStateBinding) objArr[1], (RecyclerView) objArr[3]);
        this.Messages_gKt = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCompanion = constraintLayout;
        constraintLayout.setTag(null);
        setContainedBinding(this.FlutterError);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Messages_gKt = 2L;
        }
        this.FlutterError.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.Messages_gKt != 0) {
                return true;
            }
            return this.FlutterError.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 59;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        super.setLifecycleOwner(lifecycleOwner);
        this.FlutterError.setLifecycleOwner(lifecycleOwner);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 11;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0020, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
    
        r5 = null;
        r5.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
    
        r6 = (br.com.xpinc.stock.analysis.assetlist.databinding.StockAssetsListLoadingStateBinding) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        return IsEnabledMessageCompanion(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r5 != 0) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r5 != 0) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        r2 = r2 + 67;
        br.com.xpinc.stock.analysis.assetlist.databinding.FragmentStockAssetsListBindingImpl.WakelockPlusApiCompanioncodec2 = r2 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        if ((r2 % 2) == 0) goto L11;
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
            int r1 = br.com.xpinc.stock.analysis.assetlist.databinding.FragmentStockAssetsListBindingImpl.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 97
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.assetlist.databinding.FragmentStockAssetsListBindingImpl.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r1 = r1 % r0
            r3 = 0
            if (r1 == 0) goto L15
            r1 = 80
            int r1 = r1 / r3
            if (r5 == 0) goto L26
            goto L17
        L15:
            if (r5 == 0) goto L26
        L17:
            int r2 = r2 + 67
            int r5 = r2 % 128
            br.com.xpinc.stock.analysis.assetlist.databinding.FragmentStockAssetsListBindingImpl.WakelockPlusApiCompanioncodec2 = r5
            int r2 = r2 % r0
            if (r2 == 0) goto L21
            return r3
        L21:
            r5 = 0
            r5.hashCode()
            throw r5
        L26:
            br.com.xpinc.stock.analysis.assetlist.databinding.StockAssetsListLoadingStateBinding r6 = (br.com.xpinc.stock.analysis.assetlist.databinding.StockAssetsListLoadingStateBinding) r6
            boolean r5 = r4.IsEnabledMessageCompanion(r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.assetlist.databinding.FragmentStockAssetsListBindingImpl.onFieldChange(int, java.lang.Object, int):boolean");
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.Messages_gKt |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.Messages_gKt = 0L;
        }
        executeBindingsOn(this.FlutterError);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanioncodec2;
        int i4 = i3 + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }
}
