package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.ViewFlipper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.bottomsheet.termbottomsheet.BottomSheetWebView;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public class BottomSheetTermBindingImpl extends BottomSheetTermBinding {
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion = null;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static final SparseIntArray WakelockPlusApi;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private long ToggleMessageCompanion;
    private final RelativeLayout WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApi = sparseIntArray;
        sparseIntArray.put(R.id.IEngagementSignalsCallbackDefault, 1);
        sparseIntArray.put(R.id.MediaControllerCompatTransportControlsApi24, 2);
        sparseIntArray.put(R.id.MediaSessionCompatMediaSessionImpl, 3);
        sparseIntArray.put(R.id.ColorUtils, 4);
        int i = Messages_gKt + 33;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    public BottomSheetTermBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, IsEnabledMessageCompanion, WakelockPlusApi));
    }

    private BottomSheetTermBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaButton) objArr[4], (ImageView) objArr[1], (ViewFlipper) objArr[2], (BottomSheetWebView) objArr[3]);
        this.ToggleMessageCompanion = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.WakelockPlusApiCompanion = relativeLayout;
        relativeLayout.setTag(null);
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
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i4 = i3 + 43;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 55;
        WakelockPlusApiCompanioncodec2 = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i5 = i4 + 77;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 83;
        WakelockPlusApiCompanioncodec2 = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 72 / 0;
        }
        return false;
    }
}
