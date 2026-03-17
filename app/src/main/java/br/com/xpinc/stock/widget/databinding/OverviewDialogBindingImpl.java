package br.com.xpinc.stock.widget.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.widget.R;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public class OverviewDialogBindingImpl extends OverviewDialogBinding {
    private static final ViewDataBinding.IncludedLayouts Messages_gKt = null;
    private static final SparseIntArray WakelockPlusApi;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private final LinearLayout ArtificialStackFrames;
    private long ToggleMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApi = sparseIntArray;
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 1);
        sparseIntArray.put(R.id.IEngagementSignalsCallbackDefault, 2);
        sparseIntArray.put(R.id.IPostMessageService, 3);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaItem1, 4);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplApi215, 5);
        sparseIntArray.put(R.id.ITrustedWebActivityCallback, 6);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplApi21, 7);
        int i = WakelockPlusApiCompanioncodec2 + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        int i2 = i % 2;
    }

    public OverviewDialogBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 8, Messages_gKt, WakelockPlusApi));
    }

    private OverviewDialogBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (View) objArr[1], (ConstraintLayout) objArr[2], (AppCompatImageView) objArr[3], (SomaDialog) objArr[6], (SomaLoadingButton) objArr[7], (RecyclerView) objArr[5], (SomaTextView) objArr[4]);
        this.ToggleMessageCompanion = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.ArtificialStackFrames = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessageCompanion = 1L;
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
    public void executeBindings() {
        synchronized (this) {
            this.ToggleMessageCompanion = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i4 = i3 + 17;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 59;
        WakelockPlusApiCodec = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCodec + 65;
        int i5 = i4 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 75;
        WakelockPlusApiCodec = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
