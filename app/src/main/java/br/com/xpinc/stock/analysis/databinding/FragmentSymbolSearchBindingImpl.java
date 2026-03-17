package br.com.xpinc.stock.analysis.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.shared.binding.BindingAdapters;
import br.com.xpinc.stock.analysis.BR;
import br.com.xpinc.stock.analysis.R;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchViewModel;
import br.com.xpinc.stock.widget.xpviewcomponents.XPStatusView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentSymbolSearchBindingImpl extends FragmentSymbolSearchBinding {
    private static int ArtificialStackFrames = 1;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApi = null;
    private static int WakelockPlusApiCodec = 1;
    private static final SparseIntArray WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long Messages_gKt;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanion = sparseIntArray;
        sparseIntArray.put(R.id.ICustomTabsCallbackStub, 2);
        sparseIntArray.put(R.id.INotificationSideChannel_Parcel, 3);
        sparseIntArray.put(R.id.AudioAttributesImplApi21Parcelizer, 4);
        sparseIntArray.put(R.id.IPostMessageServiceStubProxy, 5);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
        ArtificialStackFrames = i % 128;
        int i2 = i % 2;
    }

    public FragmentSymbolSearchBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, WakelockPlusApi, WakelockPlusApiCompanion));
    }

    private FragmentSymbolSearchBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (XPStatusView) objArr[2], (RecyclerView) objArr[1], (RecyclerView) objArr[5], (ConstraintLayout) objArr[0], (SomaTextView) objArr[3], (View) objArr[4]);
        this.Messages_gKt = -1L;
        this.ColorUtils.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Messages_gKt = 2L;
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
        boolean z;
        int i2 = 2 % 2;
        if (BR.IsEnabledMessageCompanion == i) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
            z = true;
            ColorUtilsCompanion((SymbolSearchViewModel) obj);
        } else {
            z = false;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 35;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Override // br.com.xpinc.stock.analysis.databinding.FragmentSymbolSearchBinding
    public final void ColorUtilsCompanion(SymbolSearchViewModel symbolSearchViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage = symbolSearchViewModel;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.Messages_gKt;
            this.Messages_gKt = 0L;
        }
        if ((j & 2) != 0) {
            BindingAdapters.ColorUtils(this.ColorUtils, AppCompatResources.ColorUtilsCompanion(this.ColorUtils.getContext(), R.drawable.WakelockPlusApiCompanionExternalSyntheticLambda0));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCodec + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }
}
