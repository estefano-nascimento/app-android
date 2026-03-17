package br.com.xpinc.stock.analysis.watchlistdetail.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.analysis.watchlistdetail.BR;
import br.com.xpinc.stock.analysis.watchlistdetail.R;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabViewModel;
import br.com.xpinc.stock.widget.xpviewcomponents.XPViewPager;
import com.xpinc.soma.tablayout.SomaTabLayout;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentDetailWatchlistTabBindingImpl extends FragmentDetailWatchlistTabBinding {
    private static final SparseIntArray ColorUtils;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion = null;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private long ToggleMessageCompanion;
    private final LinearLayout WakelockPlusApi;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ColorUtils = sparseIntArray;
        sparseIntArray.put(R.id._CREATION, 1);
        sparseIntArray.put(R.id._BOUNDARY, 2);
        int i = WakelockPlusApiCompanion + 75;
        ToggleMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public FragmentDetailWatchlistTabBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, IsEnabledMessageCompanion, ColorUtils));
    }

    private FragmentDetailWatchlistTabBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaTabLayout) objArr[1], (XPViewPager) objArr[2]);
        this.ToggleMessageCompanion = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.WakelockPlusApi = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessageCompanion = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ToggleMessageCompanion != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = BR.ColorUtils;
            throw null;
        }
        if (BR.ColorUtils != i) {
            return false;
        }
        ColorUtilsCompanion((WatchlistDetailTabViewModel) obj);
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 71;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.databinding.FragmentDetailWatchlistTabBinding
    public final void ColorUtilsCompanion(WatchlistDetailTabViewModel watchlistDetailTabViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion = watchlistDetailTabViewModel;
        if (i3 != 0) {
            int i4 = 24 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 71;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.ToggleMessageCompanion = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = Messages_gKt;
        int i5 = i4 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        throw null;
    }
}
