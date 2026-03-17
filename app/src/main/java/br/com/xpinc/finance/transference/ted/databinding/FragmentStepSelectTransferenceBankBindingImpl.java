package br.com.xpinc.finance.transference.ted.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.databinding.BindingAdapters;
import br.com.xpinc.finance.transference.ted.BR;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankViewModel;
import br.com.xpinc.financecomponenents.ScreenState;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterView;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import com.appsamurai.storyly.j;
import com.google.android.play.core.integrity.f;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentStepSelectTransferenceBankBindingImpl extends FragmentStepSelectTransferenceBankBinding {
    private static final ViewDataBinding.IncludedLayouts Messages_gKt = null;
    private static int WakelockPlusApiCodec = 0;
    private static final SparseIntArray WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private long ToggleMessage;
    private final ViewFlipper ToggleMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanion = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 1);
        sparseIntArray.put(R.id.ArtificialStackFrames, 2);
        sparseIntArray.put(R.id.WakelockPlusApiCompanioncodec2, 3);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 4);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 5);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public FragmentStepSelectTransferenceBankBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, Messages_gKt, WakelockPlusApiCompanion));
    }

    private FragmentStepSelectTransferenceBankBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaXpErrorView) objArr[5], (SomaXpSimpleFilterView) objArr[3], (Guideline) objArr[2], (Guideline) objArr[1], (RecyclerView) objArr[4]);
        this.ToggleMessage = -1L;
        ViewFlipper viewFlipper = (ViewFlipper) objArr[0];
        this.ToggleMessageCompanion = viewFlipper;
        viewFlipper.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessage = 4L;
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
        if (BR.IsEnabledMessageCompanion != i) {
            return false;
        }
        int i3 = WakelockPlusApiCompanioncodec2 + 95;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        FlutterError((StepSelectTransferenceBankViewModel) obj);
        int i5 = WakelockPlusApiCodec + 69;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    @Override // br.com.xpinc.finance.transference.ted.databinding.FragmentStepSelectTransferenceBankBinding
    public final void FlutterError(StepSelectTransferenceBankViewModel stepSelectTransferenceBankViewModel) {
        this.FlutterError = stepSelectTransferenceBankViewModel;
        synchronized (this) {
            this.ToggleMessage |= 2;
        }
        notifyPropertyChanged(BR.IsEnabledMessageCompanion);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCodec + 63;
        int i5 = i4 % 128;
        WakelockPlusApiCompanioncodec2 = i5;
        int i6 = i4 % 2;
        if (i == 0) {
            return FlutterError(i2);
        }
        int i7 = i5 + 105;
        WakelockPlusApiCodec = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    private boolean FlutterError(int i) {
        if (i != BR.FlutterError) {
            return false;
        }
        synchronized (this) {
            this.ToggleMessage |= 1;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        SingleLiveEvent singleLiveEvent;
        synchronized (this) {
            j = this.ToggleMessage;
            this.ToggleMessage = 0L;
        }
        StepSelectTransferenceBankViewModel stepSelectTransferenceBankViewModel = this.FlutterError;
        long j2 = j & 7;
        ScreenState screenState = null;
        if (j2 != 0) {
            if (stepSelectTransferenceBankViewModel != null) {
                singleLiveEvent = (SingleLiveEvent) StepSelectTransferenceBankViewModel.IsEnabledMessageCompanion(f.FlutterError(), f.FlutterError(), f.FlutterError(), 768945947, f.FlutterError(), -768945946, new Object[]{stepSelectTransferenceBankViewModel});
            } else {
                singleLiveEvent = null;
            }
            updateLiveDataRegistration(0, singleLiveEvent);
            if (singleLiveEvent != null) {
                screenState = (ScreenState) singleLiveEvent.getValue();
            }
        }
        if (j2 != 0) {
            BindingAdapters.ColorUtilsCompanion(j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), new Object[]{this.ToggleMessageCompanion, screenState}, j.ColorUtils(), 1834606209, -1834606209);
        }
    }
}
