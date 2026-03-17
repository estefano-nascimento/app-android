package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityRetryBindingImpl extends ActivityRetryBinding {
    private static int ArtificialStackFrames = 0;
    private static final ViewDataBinding.IncludedLayouts ToggleMessage = null;
    private static int ToggleMessageCompanion = 0;
    private static final SparseIntArray WakelockPlusApi;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private final ConstraintLayout Messages_gKt;
    private long WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApi = sparseIntArray;
        sparseIntArray.put(R.id.MediaControllerCompatMediaControllerImplApi21ExtraCallback, 1);
        sparseIntArray.put(R.id.IPostMessageServiceStub, 2);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplBase5, 3);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplApi213, 4);
        sparseIntArray.put(R.id.MediaBrowserCompat, 5);
        int i = ToggleMessageCompanion + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        int i2 = i % 2;
    }

    public ActivityRetryBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, ToggleMessage, WakelockPlusApi));
    }

    private ActivityRetryBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ImageView) objArr[2], (SomaButton) objArr[5], (SomaTextView) objArr[4], (SomaTextView) objArr[3], (SomaToolbar) objArr[1]);
        this.WakelockPlusApiCompanion = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.Messages_gKt = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanion = 1L;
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
    public void executeBindings() {
        synchronized (this) {
            this.WakelockPlusApiCompanion = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i4 = i3 + 119;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 117;
        ArtificialStackFrames = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 79 / 0;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }
}
