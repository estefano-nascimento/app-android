package br.com.xpinc.finance.transference.scheduled_list.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.MutableLiveData;
import br.com.xpinc.databinding.BindingAdapters;
import br.com.xpinc.finance.transference.scheduled_list.BR;
import br.com.xpinc.finance.transference.scheduled_list.R;
import br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListViewModel;
import br.com.xpinc.financecomponenents.ScreenState;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import com.appsamurai.storyly.j;
import com.xpinc.soma.toolbar.SomaToolbar;
import okhttp3.internal.ws.WebSocketReader;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityTransferenceScheduledListBindingImpl extends ActivityTransferenceScheduledListBinding {
    private static int ArtificialStackFrames = 0;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessage = null;
    private static final SparseIntArray Messages_gKt;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private final ConstraintLayout ToggleMessage;
    private final ViewFlipper WakelockPlusApi;
    private long WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Messages_gKt = sparseIntArray;
        sparseIntArray.put(R.id.ToggleMessageCompanion, 2);
        sparseIntArray.put(R.id.ColorUtilsCompanion, 3);
        sparseIntArray.put(R.id.FlutterError, 4);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 45;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public ActivityTransferenceScheduledListBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, IsEnabledMessage, Messages_gKt));
    }

    private ActivityTransferenceScheduledListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaXpErrorView) objArr[4], (RecyclerView) objArr[3], (SomaToolbar) objArr[2]);
        this.WakelockPlusApiCompanion = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ToggleMessage = constraintLayout;
        constraintLayout.setTag(null);
        ViewFlipper viewFlipper = (ViewFlipper) objArr[1];
        this.WakelockPlusApi = viewFlipper;
        viewFlipper.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanion = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanion != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        if (BR.FlutterError == i) {
            int i3 = ArtificialStackFrames + 5;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
            FlutterError((TransferenceScheduledListViewModel) obj);
            return i4 != 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 == 0) {
            return false;
        }
        int i6 = 3 % 5;
        return false;
    }

    @Override // br.com.xpinc.finance.transference.scheduled_list.databinding.ActivityTransferenceScheduledListBinding
    public final void FlutterError(TransferenceScheduledListViewModel transferenceScheduledListViewModel) {
        this.ColorUtils = transferenceScheduledListViewModel;
        synchronized (this) {
            this.WakelockPlusApiCompanion |= 2;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
        int i5 = i4 % 128;
        ArtificialStackFrames = i5;
        int i6 = i4 % 2;
        if (i == 0) {
            return IsEnabledMessageCompanion(i2);
        }
        int i7 = i5 + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanion |= 1;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        MutableLiveData mutableLiveData;
        synchronized (this) {
            j = this.WakelockPlusApiCompanion;
            this.WakelockPlusApiCompanion = 0L;
        }
        TransferenceScheduledListViewModel transferenceScheduledListViewModel = this.ColorUtils;
        long j2 = j & 7;
        ScreenState screenState = null;
        if (j2 != 0) {
            if (transferenceScheduledListViewModel != null) {
                mutableLiveData = (MutableLiveData) TransferenceScheduledListViewModel.ColorUtilsCompanion(WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -764034945, 764034946, WebSocketReader.ColorUtils(), new Object[]{transferenceScheduledListViewModel});
            } else {
                mutableLiveData = null;
            }
            updateLiveDataRegistration(0, mutableLiveData);
            if (mutableLiveData != null) {
                screenState = (ScreenState) mutableLiveData.getValue();
            }
        }
        if (j2 != 0) {
            BindingAdapters.ColorUtilsCompanion(j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), new Object[]{this.WakelockPlusApi, screenState}, j.ColorUtils(), 1834606209, -1834606209);
        }
    }
}
