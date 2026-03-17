package br.com.xpinc.finance.digitalaccount.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ViewFlipper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.digitalaccount.R;
import br.com.xpinc.financecomponenents.databinding.SkeletonHomeBinding;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentBiometryRegistrationIncentiveBindingImpl extends FragmentBiometryRegistrationIncentiveBinding {
    private static final ViewDataBinding.IncludedLayouts Messages_gKt = null;
    private static final SparseIntArray ToggleMessageCompanion;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanioncodec2 = 0;
    private static int _BOUNDARY = 1;
    private final SkeletonHomeBinding ArtificialStackFrames;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.id.IPostMessageService_Parcel, 2);
        sparseIntArray.put(R.id.ICustomTabsCallback_Parcel, 3);
        sparseIntArray.put(R.id.ITrustedWebActivityCallback, 4);
        sparseIntArray.put(R.id.IEngagementSignalsCallbackStubProxy, 5);
        sparseIntArray.put(R.id.IPostMessageServiceDefault, 6);
        sparseIntArray.put(R.id.IPostMessageService, 7);
        sparseIntArray.put(R.id.IEngagementSignalsCallback_Parcel, 8);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
        WakelockPlusApiCodec = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public FragmentBiometryRegistrationIncentiveBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 9, Messages_gKt, ToggleMessageCompanion));
    }

    private FragmentBiometryRegistrationIncentiveBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        SkeletonHomeBinding skeletonHomeBindingColorUtilsCompanion;
        super(dataBindingComponent, view, (ImageView) objArr[3], (SomaLoadingButton) objArr[8], (SomaButton) objArr[7], (LinkText) objArr[6], (SomaTextView) objArr[5], (SomaTextView) objArr[4], (SomaToolbar) objArr[2], (ViewFlipper) objArr[0]);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1L;
        Object obj = objArr[1];
        if (obj != null) {
            skeletonHomeBindingColorUtilsCompanion = SkeletonHomeBinding.ColorUtilsCompanion((View) obj);
            int i = WakelockPlusApiCompanioncodec2 + 23;
            _BOUNDARY = i % 128;
            if (i % 2 != 0) {
                int i2 = 2 % 2;
            }
        } else {
            int i3 = _BOUNDARY + 19;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 5 / 5;
            } else {
                int i5 = 2 % 2;
            }
            skeletonHomeBindingColorUtilsCompanion = null;
        }
        this.ArtificialStackFrames = skeletonHomeBindingColorUtilsCompanion;
        this.WakelockPlusApiCompanion.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 1L;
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
    public void executeBindings() {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanioncodec2 + 1;
        int i4 = i3 % 128;
        _BOUNDARY = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 21;
        WakelockPlusApiCompanioncodec2 = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = _BOUNDARY + 125;
        int i5 = i4 % 128;
        WakelockPlusApiCompanioncodec2 = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 79;
        _BOUNDARY = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
