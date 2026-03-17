package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toggles.SomaRadioButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class BottomSheetTransferOptionsBindingImpl extends BottomSheetTransferOptionsBinding {
    private static final SparseIntArray ArtificialStackFrames;
    private static int CoroutineDebuggingKt = 1;
    private static final ViewDataBinding.IncludedLayouts ToggleMessage = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private long WakelockPlusApiCodec;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ArtificialStackFrames = sparseIntArray;
        sparseIntArray.put(R.id.ITrustedWebActivityService, 1);
        sparseIntArray.put(R.id.MediaMetadataCompat1, 2);
        sparseIntArray.put(R.id.AudioAttributesImplApi21Parcelizer, 3);
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 4);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2, 5);
        sparseIntArray.put(R.id.ColorUtilsCompanion, 6);
        sparseIntArray.put(R.id.MediaBrowserCompatServiceBinderWrapper, 7);
        sparseIntArray.put(R.id.IsEnabledMessage, 8);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
        int i2 = i % 2;
    }

    public BottomSheetTransferOptionsBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 9, ToggleMessage, ArtificialStackFrames));
    }

    private BottomSheetTransferOptionsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaButton) objArr[8], (SomaRadioButton) objArr[4], (SomaRadioButton) objArr[6], (LinearLayout) objArr[0], (AppCompatImageView) objArr[1], (RadioGroup) objArr[3], (SomaTextView) objArr[2], (SomaTextView) objArr[5], (SomaTextView) objArr[7]);
        this.WakelockPlusApiCodec = -1L;
        this.IsEnabledMessage.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCodec = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCodec != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.WakelockPlusApiCodec = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = CoroutineDebuggingKt;
        int i4 = i3 + 35;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 47;
        WakelockPlusApiCompanioncodec2 = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = CoroutineDebuggingKt + 45;
        int i5 = i4 % 128;
        WakelockPlusApiCompanioncodec2 = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 103;
        CoroutineDebuggingKt = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 3 / 0;
        }
        return false;
    }
}
