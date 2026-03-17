package br.com.xpinc.stock.analysis.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.analysis.R;
import br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationViewModel;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityWatchlistOrdinationBindingImpl extends ActivityWatchlistOrdinationBinding {
    private static int Messages_gKt = 1;
    private static final SparseIntArray ToggleMessage;
    private static int ToggleMessageCompanion = 0;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanion = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private long WakelockPlusApi;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessage = sparseIntArray;
        sparseIntArray.put(R.id.ITrustedWebActivityService_Parcel, 1);
        sparseIntArray.put(R.id.IPostMessageServiceDefault, 2);
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 3);
        int i = Messages_gKt + 117;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public ActivityWatchlistOrdinationBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, WakelockPlusApiCompanion, ToggleMessage));
    }

    private ActivityWatchlistOrdinationBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaLoadingButton) objArr[3], (RecyclerView) objArr[2], (ConstraintLayout) objArr[0], (SomaToolbar) objArr[1]);
        this.WakelockPlusApi = -1L;
        this.FlutterError.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApi = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApi != 0;
        }
    }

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
            int r1 = br.com.xpinc.stock.analysis.databinding.ActivityWatchlistOrdinationBindingImpl.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 71
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.databinding.ActivityWatchlistOrdinationBindingImpl.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L17
            int r1 = br.com.xpinc.stock.analysis.BR.IsEnabledMessageCompanion
            r3 = 60
            int r3 = r3 / r2
            if (r1 != r5) goto L21
            goto L1b
        L17:
            int r1 = br.com.xpinc.stock.analysis.BR.IsEnabledMessageCompanion
            if (r1 != r5) goto L21
        L1b:
            br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationViewModel r6 = (br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationViewModel) r6
            r4.ColorUtilsCompanion(r6)
            r2 = 1
        L21:
            int r5 = br.com.xpinc.stock.analysis.databinding.ActivityWatchlistOrdinationBindingImpl.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r5 = r5 + 101
            int r6 = r5 % 128
            br.com.xpinc.stock.analysis.databinding.ActivityWatchlistOrdinationBindingImpl.WakelockPlusApiCompanionExternalSyntheticLambda0 = r6
            int r5 = r5 % r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.databinding.ActivityWatchlistOrdinationBindingImpl.setVariable(int, java.lang.Object):boolean");
    }

    @Override // br.com.xpinc.stock.analysis.databinding.ActivityWatchlistOrdinationBinding
    public final void ColorUtilsCompanion(WatchlistOrdinationViewModel watchlistOrdinationViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage = watchlistOrdinationViewModel;
        if (i3 == 0) {
            int i4 = 34 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.WakelockPlusApi = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i5 = i4 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
