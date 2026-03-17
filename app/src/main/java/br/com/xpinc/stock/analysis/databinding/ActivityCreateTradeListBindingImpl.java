package br.com.xpinc.stock.analysis.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.binding.BindingAdapters;
import br.com.xpinc.stock.analysis.BR;
import br.com.xpinc.stock.analysis.R;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchListViewModel;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityCreateTradeListBindingImpl extends ActivityCreateTradeListBinding {
    private static int ArtificialStackFrames = 1;
    private static int ToggleMessage = 0;
    private static final SparseIntArray ToggleMessageCompanion;
    private static int WakelockPlusApiCodec = 1;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanion = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long Messages_gKt;
    private final ConstraintLayout WakelockPlusApi;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.id.ITrustedWebActivityService_Parcel, 2);
        sparseIntArray.put(R.id.ToggleMessageCompanion, 3);
        sparseIntArray.put(R.id.FlutterError, 4);
        int i = WakelockPlusApiCodec + 105;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    public ActivityCreateTradeListBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, WakelockPlusApiCompanion, ToggleMessageCompanion));
    }

    private ActivityCreateTradeListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaLoadingButton) objArr[4], (FrameLayout) objArr[3], (ProgressBar) objArr[1], (SomaToolbar) objArr[2]);
        this.Messages_gKt = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApi = constraintLayout;
        constraintLayout.setTag(null);
        this.IsEnabledMessage.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Messages_gKt = 4L;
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
        int i2 = 2 % 2;
        int i3 = ArtificialStackFrames + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        if (BR.IsEnabledMessageCompanion != i) {
            return false;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 95;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        ColorUtils((CreateWatchListViewModel) obj);
        return true;
    }

    @Override // br.com.xpinc.stock.analysis.databinding.ActivityCreateTradeListBinding
    public final void ColorUtils(CreateWatchListViewModel createWatchListViewModel) {
        this.FlutterError = createWatchListViewModel;
        synchronized (this) {
            this.Messages_gKt |= 2;
        }
        notifyPropertyChanged(BR.IsEnabledMessageCompanion);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i5 = i4 + 101;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        if (i == 0) {
            return IsEnabledMessageCompanion(i2);
        }
        int i7 = i4 + 107;
        ArtificialStackFrames = i7 % 128;
        boolean z = i7 % 2 == 0;
        int i8 = i4 + 13;
        ArtificialStackFrames = i8 % 128;
        if (i8 % 2 != 0) {
            return z;
        }
        throw null;
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.FlutterError) {
            return false;
        }
        synchronized (this) {
            this.Messages_gKt |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.Messages_gKt;
            this.Messages_gKt = 0L;
        }
        CreateWatchListViewModel createWatchListViewModel = this.FlutterError;
        long j2 = j & 7;
        int iSafeUnbox = 0;
        if (j2 != 0) {
            MutableLiveData<Integer> mutableLiveDataColorUtils = createWatchListViewModel != null ? createWatchListViewModel.ColorUtils() : null;
            updateLiveDataRegistration(0, mutableLiveDataColorUtils);
            iSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveDataColorUtils != null ? mutableLiveDataColorUtils.getValue() : null);
        }
        if (j2 != 0) {
            BindingAdapters.ColorUtilsCompanion(this.IsEnabledMessage, iSafeUnbox);
        }
    }
}
