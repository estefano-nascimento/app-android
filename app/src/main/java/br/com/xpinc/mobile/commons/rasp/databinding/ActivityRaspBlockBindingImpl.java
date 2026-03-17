package br.com.xpinc.mobile.commons.rasp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.commons.rasp.BR;
import br.com.xpinc.mobile.commons.rasp.R;
import br.com.xpinc.mobile.commons.rasp.generated.callback.OnClickListener;
import br.com.xpinc.mobile.commons.rasp.presentation.RaspBlockViewModel;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityRaspBlockBindingImpl extends ActivityRaspBlockBinding implements OnClickListener.Listener {
    private static int CoroutineDebuggingKt = 1;
    private static int ICustomTabsCallbackDefault = 1;
    private static final ViewDataBinding.IncludedLayouts Messages_gKt = null;
    private static int WakelockPlusApiCodec;
    private static final SparseIntArray WakelockPlusApiCompanioncodec2;
    private static int _BOUNDARY;
    private final ScrollView ArtificialStackFrames;
    private final View.OnClickListener WakelockPlusApiCompanionExternalSyntheticLambda0;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanioncodec2 = sparseIntArray;
        sparseIntArray.put(R.id.ColorUtils, 2);
        sparseIntArray.put(R.id.ToggleMessage, 3);
        sparseIntArray.put(R.id.WakelockPlusApi, 4);
        sparseIntArray.put(R.id.IsEnabledMessage, 5);
        sparseIntArray.put(R.id.ColorUtilsCompanion, 6);
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 7);
        sparseIntArray.put(R.id.FlutterError, 8);
        int i = ICustomTabsCallbackDefault + 85;
        WakelockPlusApiCodec = i % 128;
        int i2 = i % 2;
    }

    public ActivityRaspBlockBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 9, Messages_gKt, WakelockPlusApiCompanioncodec2));
    }

    private ActivityRaspBlockBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaTextView) objArr[5], (SomaTextView) objArr[8], (LinkText) objArr[1], (SomaTextView) objArr[7], (SomaTextView) objArr[6], (View) objArr[2], (ImageView) objArr[3], (SomaTextView) objArr[4]);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1L;
        this.IsEnabledMessageCompanion.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.ArtificialStackFrames = scrollView;
        scrollView.setTag(null);
        setRootTag(view);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new OnClickListener(this);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        if (BR.IsEnabledMessage != i) {
            return false;
        }
        int i3 = _BOUNDARY + 117;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
        FlutterError((RaspBlockViewModel) obj);
        int i5 = CoroutineDebuggingKt + 99;
        _BOUNDARY = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    @Override // br.com.xpinc.mobile.commons.rasp.databinding.ActivityRaspBlockBinding
    public final void FlutterError(RaspBlockViewModel raspBlockViewModel) {
        this.ToggleMessage = raspBlockViewModel;
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 |= 1;
        }
        notifyPropertyChanged(BR.IsEnabledMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0L;
        }
        RaspBlockViewModel raspBlockViewModel = this.ToggleMessage;
        if ((j & 2) != 0) {
            this.IsEnabledMessageCompanion.setOnClickListener(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        }
    }

    @Override // br.com.xpinc.mobile.commons.rasp.generated.callback.OnClickListener.Listener
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 99;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        RaspBlockViewModel raspBlockViewModel = this.ToggleMessage;
        if (raspBlockViewModel != null) {
            int i4 = CoroutineDebuggingKt + 89;
            _BOUNDARY = i4 % 128;
            int i5 = i4 % 2;
            raspBlockViewModel.ColorUtilsCompanion();
        }
        int i6 = CoroutineDebuggingKt + 21;
        _BOUNDARY = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = CoroutineDebuggingKt + 1;
        int i5 = i4 % 128;
        _BOUNDARY = i5;
        boolean z = i4 % 2 != 0;
        int i6 = i5 + 41;
        CoroutineDebuggingKt = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 81 / 0;
        }
        return z;
    }
}
