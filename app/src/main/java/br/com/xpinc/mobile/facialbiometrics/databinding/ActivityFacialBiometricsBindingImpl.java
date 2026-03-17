package br.com.xpinc.mobile.facialbiometrics.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
import androidx.camera.view.PreviewView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.facialbiometrics.BR;
import br.com.xpinc.mobile.facialbiometrics.R;
import br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel;
import br.com.xpinc.mobile.facialbiometrics.generated.callback.OnClickListener;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityFacialBiometricsBindingImpl extends ActivityFacialBiometricsBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts ArtificialStackFrames = null;
    private static int CoroutineDebuggingKt = 1;
    private static int ICustomTabsCallback = 1;
    private static int ICustomTabsCallbackDefault;
    private static final SparseIntArray WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static int _BOUNDARY;
    private final View.OnClickListener WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final View.OnClickListener WakelockPlusApiCompanioncodec2;
    private long _CREATION;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanionExternalSyntheticLambda1 = sparseIntArray;
        sparseIntArray.put(R.id.IPostMessageServiceStubProxy, 7);
        sparseIntArray.put(R.id.IPostMessageService, 8);
        sparseIntArray.put(R.id.FlutterError, 9);
        int i = ICustomTabsCallback + 63;
        _BOUNDARY = i % 128;
        int i2 = i % 2;
    }

    public ActivityFacialBiometricsBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 10, ArtificialStackFrames, WakelockPlusApiCompanionExternalSyntheticLambda1));
    }

    private ActivityFacialBiometricsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ImageView) objArr[6], (SomaButton) objArr[9], (ImageView) objArr[3], (ImageView) objArr[4], (SomaXpFeedbackMessageView) objArr[1], (SomaLoadingButton) objArr[2], (LinearLayout) objArr[5], (SomaTextView) objArr[8], (PreviewView) objArr[7], (ViewFlipper) objArr[0]);
        this._CREATION = -1L;
        this.ColorUtilsCompanion.setTag(null);
        this.ColorUtils.setTag(null);
        this.IsEnabledMessage.setTag(null);
        this.FlutterError.setTag(null);
        this.WakelockPlusApi.setTag(null);
        this.Messages_gKt.setTag(null);
        this.WakelockPlusApiCodec.setTag(null);
        setRootTag(view);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new OnClickListener(this, 2);
        this.WakelockPlusApiCompanioncodec2 = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this._CREATION = 64L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this._CREATION != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallbackDefault + 79;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
        if (BR.IsEnabledMessageCompanion != i) {
            return false;
        }
        ColorUtils((FacialBiometricsViewModel) obj);
        int i5 = ICustomTabsCallbackDefault + 75;
        CoroutineDebuggingKt = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.databinding.ActivityFacialBiometricsBinding
    public final void ColorUtils(FacialBiometricsViewModel facialBiometricsViewModel) {
        this.ToggleMessageCompanion = facialBiometricsViewModel;
        synchronized (this) {
            this._CREATION |= 32;
        }
        notifyPropertyChanged(BR.IsEnabledMessageCompanion);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        if (i == 0) {
            return FlutterError(i2);
        }
        int i4 = ICustomTabsCallbackDefault;
        int i5 = i4 + 107;
        CoroutineDebuggingKt = i5 % 128;
        Object obj2 = null;
        if (i5 % 2 != 0 ? i == 1 : i == 1) {
            boolean zToggleMessageCompanion = ToggleMessageCompanion(i2);
            int i6 = CoroutineDebuggingKt + 19;
            ICustomTabsCallbackDefault = i6 % 128;
            if (i6 % 2 == 0) {
                return zToggleMessageCompanion;
            }
            throw null;
        }
        int i7 = i4 + 27;
        CoroutineDebuggingKt = i7 % 128;
        if (i7 % 2 != 0 ? i == 2 : i == 4) {
            return IsEnabledMessage(i2);
        }
        if (i == 3) {
            return ColorUtils(i2);
        }
        if (i != 4) {
            return false;
        }
        boolean zColorUtilsCompanion = ColorUtilsCompanion(i2);
        int i8 = ICustomTabsCallbackDefault + 85;
        CoroutineDebuggingKt = i8 % 128;
        if (i8 % 2 != 0) {
            return zColorUtilsCompanion;
        }
        obj2.hashCode();
        throw null;
    }

    private boolean FlutterError(int i) {
        if (i != BR.FlutterError) {
            return false;
        }
        synchronized (this) {
            this._CREATION |= 1;
        }
        return true;
    }

    private boolean ToggleMessageCompanion(int i) {
        if (i != BR.FlutterError) {
            return false;
        }
        synchronized (this) {
            this._CREATION |= 2;
        }
        return true;
    }

    private boolean IsEnabledMessage(int i) {
        if (i != BR.FlutterError) {
            return false;
        }
        synchronized (this) {
            this._CREATION |= 4;
        }
        return true;
    }

    private boolean ColorUtils(int i) {
        if (i != BR.FlutterError) {
            return false;
        }
        synchronized (this) {
            this._CREATION |= 8;
        }
        return true;
    }

    private boolean ColorUtilsCompanion(int i) {
        if (i != BR.FlutterError) {
            return false;
        }
        synchronized (this) {
            this._CREATION |= 16;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006c A[PHI: r2
      0x006c: PHI (r2v4 long) = (r2v0 long), (r2v14 long) binds: [B:9:0x0023, B:23:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b9 A[PHI: r2
      0x00b9: PHI (r2v6 long) = (r2v5 long), (r2v12 long) binds: [B:36:0x008c, B:50:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00eb A[PHI: r2
      0x00eb: PHI (r2v8 long) = (r2v7 long), (r2v10 long) binds: [B:54:0x00be, B:68:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0161  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            Method dump skipped, instruction units count: 374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.facialbiometrics.databinding.ActivityFacialBiometricsBindingImpl.executeBindings():void");
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.generated.callback.OnClickListener.Listener
    public final void IsEnabledMessageCompanion(int i) {
        int i2 = 2 % 2;
        if (i != 1) {
            int i3 = ICustomTabsCallbackDefault + 73;
            CoroutineDebuggingKt = i3 % 128;
            if (i3 % 2 != 0 ? i == 2 : i == 4) {
                FacialBiometricsViewModel facialBiometricsViewModel = this.ToggleMessageCompanion;
                if (facialBiometricsViewModel != null) {
                    facialBiometricsViewModel.ArtificialStackFrames();
                    return;
                }
            }
        } else {
            FacialBiometricsViewModel facialBiometricsViewModel2 = this.ToggleMessageCompanion;
            if (facialBiometricsViewModel2 != null) {
                facialBiometricsViewModel2._CREATION();
            }
        }
        int i4 = CoroutineDebuggingKt + 11;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
