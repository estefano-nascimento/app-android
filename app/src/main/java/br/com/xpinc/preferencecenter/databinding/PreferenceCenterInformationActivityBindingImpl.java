package br.com.xpinc.preferencecenter.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.preferencecenter.BR;
import br.com.xpinc.preferencecenter.R;
import br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationViewModel;
import br.com.xpinc.preferencecenter.information.presentation.bindingadapters.PreferenceCenterInformationBindingAdapter;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public class PreferenceCenterInformationActivityBindingImpl extends PreferenceCenterInformationActivityBinding {
    private static int ArtificialStackFrames = 0;
    private static int Messages_gKt = 0;
    private static final ViewDataBinding.IncludedLayouts ToggleMessage = null;
    private static final SparseIntArray WakelockPlusApi;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private long ToggleMessageCompanion;
    private final ViewFlipper WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApi = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 2);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 3);
        sparseIntArray.put(R.id.IsEnabledMessage, 4);
        int i = Messages_gKt + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        int i2 = i % 2;
    }

    public PreferenceCenterInformationActivityBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, ToggleMessage, WakelockPlusApi));
    }

    private PreferenceCenterInformationActivityBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaXpErrorView) objArr[4], (RecyclerView) objArr[3], (LinearLayout) objArr[0], (SomaToolbar) objArr[2]);
        this.ToggleMessageCompanion = -1L;
        ViewFlipper viewFlipper = (ViewFlipper) objArr[1];
        this.WakelockPlusApiCompanion = viewFlipper;
        viewFlipper.setTag(null);
        this.FlutterError.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessageCompanion = 4L;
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
        boolean z;
        int i2 = 2 % 2;
        int i3 = ArtificialStackFrames + 105;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = BR.FlutterError;
            throw null;
        }
        if (BR.FlutterError == i) {
            ColorUtilsCompanion((PreferenceCenterInformationViewModel) obj);
            z = true;
        } else {
            z = false;
        }
        int i5 = ArtificialStackFrames + 57;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Override // br.com.xpinc.preferencecenter.databinding.PreferenceCenterInformationActivityBinding
    public final void ColorUtilsCompanion(PreferenceCenterInformationViewModel preferenceCenterInformationViewModel) {
        this.ColorUtils = preferenceCenterInformationViewModel;
        synchronized (this) {
            this.ToggleMessageCompanion |= 2;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ArtificialStackFrames + 89;
        int i5 = i4 % 128;
        WakelockPlusApiCompanioncodec2 = i5;
        int i6 = i4 % 2;
        if (i != 0) {
            int i7 = i5 + 71;
            ArtificialStackFrames = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        boolean zIsEnabledMessage = IsEnabledMessage(i2);
        int i9 = ArtificialStackFrames + 59;
        WakelockPlusApiCompanioncodec2 = i9 % 128;
        if (i9 % 2 != 0) {
            return zIsEnabledMessage;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private boolean IsEnabledMessage(int i) {
        if (i != BR.IsEnabledMessage) {
            return false;
        }
        synchronized (this) {
            this.ToggleMessageCompanion |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.ToggleMessageCompanion;
            this.ToggleMessageCompanion = 0L;
        }
        PreferenceCenterInformationViewModel preferenceCenterInformationViewModel = this.ColorUtils;
        long j2 = j & 7;
        int iSafeUnbox = 0;
        if (j2 != 0) {
            MutableLiveData<Integer> mutableLiveDataFlutterError = preferenceCenterInformationViewModel != null ? preferenceCenterInformationViewModel.FlutterError() : null;
            updateLiveDataRegistration(0, mutableLiveDataFlutterError);
            iSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveDataFlutterError != null ? mutableLiveDataFlutterError.getValue() : null);
        }
        if (j2 != 0) {
            PreferenceCenterInformationBindingAdapter.IsEnabledMessage(this.WakelockPlusApiCompanion, iSafeUnbox);
        }
    }
}
