package br.com.xpinc.pix.pix_receipts.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView;
import br.com.xpinc.pix.pix_receipts.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityPixPendingReceiptBindingImpl extends ActivityPixPendingReceiptBinding {
    private static int CoroutineDebuggingKt = 1;
    private static int ICustomTabsCallback = 0;
    private static int ICustomTabsCallbackDefault = 0;
    private static final SparseIntArray WakelockPlusApiCodec;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
    private static int _CREATION = 1;
    private long ArtificialStackFrames;
    private final ConstraintLayout WakelockPlusApiCompanioncodec2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCodec = sparseIntArray;
        sparseIntArray.put(R.id.ArtificialStackFrames, 1);
        sparseIntArray.put(R.id.ToggleMessage, 2);
        sparseIntArray.put(R.id.ColorUtilsCompanion, 3);
        sparseIntArray.put(R.id.WakelockPlusApiCodec, 4);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 5);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 6);
        sparseIntArray.put(R.id.IsEnabledMessage, 7);
        sparseIntArray.put(R.id.Messages_gKt, 8);
        sparseIntArray.put(R.id.WakelockPlusApi, 9);
        sparseIntArray.put(R.id.ToggleMessageCompanion, 10);
        sparseIntArray.put(R.id.FlutterError, 11);
        int i = ICustomTabsCallbackDefault + 117;
        _CREATION = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public ActivityPixPendingReceiptBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 12, WakelockPlusApiCompanionExternalSyntheticLambda0, WakelockPlusApiCodec));
    }

    private ActivityPixPendingReceiptBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (LinearLayout) objArr[7], (LinearLayout) objArr[3], (SomaButton) objArr[11], (ScrollView) objArr[2], (SomaXpInfoSheetView) objArr[10], (SomaXpInfoSheetView) objArr[9], (SomaXpInfoSheetView) objArr[8], (SomaTextView) objArr[6], (SomaTextView) objArr[5], (SomaToolbar) objArr[1], (ImageView) objArr[4]);
        this.ArtificialStackFrames = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCompanioncodec2 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ArtificialStackFrames = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ArtificialStackFrames != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.ArtificialStackFrames = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = CoroutineDebuggingKt;
        int i4 = i3 + 21;
        ICustomTabsCallback = i4 % 128;
        boolean z = i4 % 2 == 0;
        int i5 = i3 + 69;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = CoroutineDebuggingKt + 35;
        ICustomTabsCallback = i4 % 128;
        return i4 % 2 != 0;
    }
}
