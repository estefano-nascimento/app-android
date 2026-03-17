package br.com.xpinc.finance.transference.receipt.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.view.MutableLiveData;
import br.com.xpinc.databinding.BindingAdapters;
import br.com.xpinc.finance.transference.receipt.BR;
import br.com.xpinc.finance.transference.receipt.R;
import br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptViewModel;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.cells.SomaCellItemView;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityCollapsedTransferReceiptBindingImpl extends ActivityCollapsedTransferReceiptBinding {
    private static int ArtificialStackFrames = 1;
    private static int CoroutineDebuggingKt = 1;
    private static final SparseIntArray ToggleMessageCompanion;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApi = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private static int _CREATION;
    private final ViewFlipper WakelockPlusApiCodec;
    private final ConstraintLayout WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long WakelockPlusApiCompanioncodec2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.id.ArtificialStackFrames, 2);
        sparseIntArray.put(R.id.ColorUtils, 3);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 4);
        sparseIntArray.put(R.id.WakelockPlusApiCodec, 5);
        sparseIntArray.put(R.id.ColorUtilsCompanion, 6);
        sparseIntArray.put(R.id.FlutterError, 7);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 8);
        int i = ArtificialStackFrames + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public ActivityCollapsedTransferReceiptBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 9, WakelockPlusApi, ToggleMessageCompanion));
    }

    private ActivityCollapsedTransferReceiptBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaCellItemView) objArr[7], (LinearLayout) objArr[6], (ConstraintLayout) objArr[3], (SomaButton) objArr[8], (SomaTextView) objArr[5], (SomaToolbar) objArr[2], (ImageView) objArr[4]);
        this.WakelockPlusApiCompanioncodec2 = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = constraintLayout;
        constraintLayout.setTag(null);
        ViewFlipper viewFlipper = (ViewFlipper) objArr[1];
        this.WakelockPlusApiCodec = viewFlipper;
        viewFlipper.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanioncodec2 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = _CREATION + 37;
        CoroutineDebuggingKt = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 18 / 0;
            if (BR.ColorUtilsCompanion != i) {
                return false;
            }
        } else if (BR.ColorUtilsCompanion != i) {
            return false;
        }
        FlutterError((CollapsedTransferReceiptViewModel) obj);
        int i5 = CoroutineDebuggingKt + 33;
        _CREATION = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    @Override // br.com.xpinc.finance.transference.receipt.databinding.ActivityCollapsedTransferReceiptBinding
    public final void FlutterError(CollapsedTransferReceiptViewModel collapsedTransferReceiptViewModel) {
        this.ColorUtils = collapsedTransferReceiptViewModel;
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 |= 2;
        }
        notifyPropertyChanged(BR.ColorUtilsCompanion);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = _CREATION + 99;
        int i5 = i4 % 128;
        CoroutineDebuggingKt = i5;
        int i6 = i4 % 2;
        if (i != 0) {
            int i7 = i5 + 7;
            _CREATION = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        boolean zFlutterError = FlutterError(i2);
        int i9 = _CREATION + 117;
        CoroutineDebuggingKt = i9 % 128;
        if (i9 % 2 != 0) {
            return zFlutterError;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private boolean FlutterError(int i) {
        if (i != BR.ColorUtils) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.WakelockPlusApiCompanioncodec2;
            this.WakelockPlusApiCompanioncodec2 = 0L;
        }
        CollapsedTransferReceiptViewModel collapsedTransferReceiptViewModel = this.ColorUtils;
        long j2 = j & 7;
        Integer value = null;
        if (j2 != 0) {
            MutableLiveData<Integer> mutableLiveDataIsEnabledMessage = collapsedTransferReceiptViewModel != null ? collapsedTransferReceiptViewModel.IsEnabledMessage() : null;
            updateLiveDataRegistration(0, mutableLiveDataIsEnabledMessage);
            if (mutableLiveDataIsEnabledMessage != null) {
                value = mutableLiveDataIsEnabledMessage.getValue();
            }
        }
        if (j2 != 0) {
            BindingAdapters.IsEnabledMessageCompanion(this.WakelockPlusApiCodec, value);
        }
    }
}
