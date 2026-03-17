package br.com.xpinc.stock.analysis.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.analysis.BR;
import br.com.xpinc.stock.analysis.R;
import br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolViewModel;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityAddSymbolBindingImpl extends ActivityAddSymbolBinding {
    private static final ViewDataBinding.IncludedLayouts ColorUtils = null;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static final SparseIntArray WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private long ToggleMessage;
    private final ConstraintLayout WakelockPlusApi;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanion = sparseIntArray;
        sparseIntArray.put(R.id.ITrustedWebActivityService_Parcel, 1);
        sparseIntArray.put(R.id.IPostMessageService, 2);
        sparseIntArray.put(R.id.IsEnabledMessage, 3);
        int i = Messages_gKt + 9;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public ActivityAddSymbolBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, ColorUtils, WakelockPlusApiCompanion));
    }

    private ActivityAddSymbolBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaLoadingButton) objArr[3], (FrameLayout) objArr[2], (SomaToolbar) objArr[1]);
        this.ToggleMessage = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApi = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessage = 2L;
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
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            if (BR.IsEnabledMessageCompanion != i) {
                int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
                WakelockPlusApiCompanioncodec2 = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            IsEnabledMessageCompanion((AddSymbolViewModel) obj);
            int i6 = WakelockPlusApiCompanioncodec2 + 123;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        int i8 = BR.IsEnabledMessageCompanion;
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.databinding.ActivityAddSymbolBinding
    public final void IsEnabledMessageCompanion(AddSymbolViewModel addSymbolViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 111;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion = addSymbolViewModel;
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.ToggleMessage = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanioncodec2;
        int i5 = i4 + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
