package br.com.xpinc.stock.analysis.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.analysis.BR;
import br.com.xpinc.stock.analysis.R;
import br.com.xpinc.stock.analysis.generated.callback.OnClickListener;
import br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistBottomSheetViewModel;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentWatchlistsBottomSheetBindingImpl extends FragmentWatchlistsBottomSheetBinding implements OnClickListener.Listener {
    private static int CoroutineDebuggingKt = 0;
    private static int ICustomTabsCallbackDefault = 1;
    private static final ViewDataBinding.IncludedLayouts Messages_gKt = null;
    private static int WakelockPlusApiCodec = 0;
    private static final SparseIntArray WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static int _BOUNDARY = 1;
    private final View.OnClickListener ArtificialStackFrames;
    private long WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final ConstraintLayout WakelockPlusApiCompanioncodec2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanionExternalSyntheticLambda1 = sparseIntArray;
        sparseIntArray.put(R.id.MediaBrowserCompatItemCallback, 3);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplApi211, 4);
        sparseIntArray.put(R.id.IEngagementSignalsCallbackStubProxy, 5);
        sparseIntArray.put(R.id.ITrustedWebActivityCallbackStub, 6);
        sparseIntArray.put(R.id.IEngagementSignalsCallbackStub, 7);
        int i = WakelockPlusApiCodec + 119;
        ICustomTabsCallbackDefault = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public FragmentWatchlistsBottomSheetBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 8, Messages_gKt, WakelockPlusApiCompanionExternalSyntheticLambda1));
    }

    private FragmentWatchlistsBottomSheetBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaButton) objArr[2], (ProgressBar) objArr[7], (RecyclerView) objArr[5], (SomaTextView) objArr[6], (SomaTextView) objArr[1], (View) objArr[3], (ViewFlipper) objArr[4]);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = -1L;
        this.ColorUtils.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCompanioncodec2 = constraintLayout;
        constraintLayout.setTag(null);
        this.ToggleMessageCompanion.setTag(null);
        setRootTag(view);
        this.ArtificialStackFrames = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda0 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = _BOUNDARY + 23;
        CoroutineDebuggingKt = i3 % 128;
        if (i3 % 2 == 0) {
            if (BR.IsEnabledMessageCompanion == i) {
                ColorUtils((WatchlistBottomSheetViewModel) obj);
            } else {
                if (BR.ColorUtilsCompanion != i) {
                    return false;
                }
                int i4 = _BOUNDARY + 65;
                CoroutineDebuggingKt = i4 % 128;
                int i5 = i4 % 2;
                ColorUtilsCompanion((String) obj);
            }
            return true;
        }
        int i6 = BR.IsEnabledMessageCompanion;
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.databinding.FragmentWatchlistsBottomSheetBinding
    public final void ColorUtils(WatchlistBottomSheetViewModel watchlistBottomSheetViewModel) {
        this.IsEnabledMessage = watchlistBottomSheetViewModel;
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 |= 1;
        }
        notifyPropertyChanged(BR.IsEnabledMessageCompanion);
        super.requestRebind();
    }

    @Override // br.com.xpinc.stock.analysis.databinding.FragmentWatchlistsBottomSheetBinding
    public final void ColorUtilsCompanion(String str) {
        this.FlutterError = str;
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 |= 2;
        }
        notifyPropertyChanged(BR.ColorUtilsCompanion);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0L;
        }
        WatchlistBottomSheetViewModel watchlistBottomSheetViewModel = this.IsEnabledMessage;
        String str = this.FlutterError;
        if ((4 & j) != 0) {
            this.ColorUtils.setOnClickListener(this.ArtificialStackFrames);
        }
        if ((j & 6) != 0) {
            TextViewBindingAdapter.setText(this.ToggleMessageCompanion, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b A[PHI: r0
      0x001b: PHI (r0v5 br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistBottomSheetViewModel) = 
      (r0v4 br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistBottomSheetViewModel)
      (r0v9 br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistBottomSheetViewModel)
     binds: [B:8:0x0019, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xpinc.stock.analysis.generated.callback.OnClickListener.Listener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(int r3) {
        /*
            r2 = this;
            r3 = 2
            int r0 = r3 % r3
            int r0 = br.com.xpinc.stock.analysis.databinding.FragmentWatchlistsBottomSheetBindingImpl._BOUNDARY
            int r0 = r0 + 75
            int r1 = r0 % 128
            br.com.xpinc.stock.analysis.databinding.FragmentWatchlistsBottomSheetBindingImpl.CoroutineDebuggingKt = r1
            int r0 = r0 % r3
            if (r0 == 0) goto L17
            br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistBottomSheetViewModel r0 = r2.IsEnabledMessage
            r1 = 87
            int r1 = r1 / 0
            if (r0 == 0) goto L1e
            goto L1b
        L17:
            br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistBottomSheetViewModel r0 = r2.IsEnabledMessage
            if (r0 == 0) goto L1e
        L1b:
            r0.WakelockPlusApi()
        L1e:
            int r0 = br.com.xpinc.stock.analysis.databinding.FragmentWatchlistsBottomSheetBindingImpl.CoroutineDebuggingKt
            int r0 = r0 + 17
            int r1 = r0 % 128
            br.com.xpinc.stock.analysis.databinding.FragmentWatchlistsBottomSheetBindingImpl._BOUNDARY = r1
            int r0 = r0 % r3
            if (r0 != 0) goto L2d
            r3 = 89
            int r3 = r3 / 0
        L2d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.databinding.FragmentWatchlistsBottomSheetBindingImpl.ColorUtilsCompanion(int):void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = CoroutineDebuggingKt;
        int i5 = i4 + 93;
        _BOUNDARY = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 11;
        _BOUNDARY = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        throw null;
    }
}
