package br.com.xpinc.pix.pix_receipts.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ListView;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.headerView.HeaderView;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.pix.pix_receipts.BR;
import br.com.xpinc.pix.pix_receipts.R;
import br.com.xpinc.pix.pix_receipts.expanded.presentation.PixReceiptExpandedViewModel;
import br.com.xpinc.pix.pix_receipts.generated.callback.OnClickListener;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityPixReceiptExpandedBindingImpl extends ActivityPixReceiptExpandedBinding implements OnClickListener.Listener {
    private static int ICustomTabsCallback = 1;
    private static int ICustomTabsCallbackDefault = 0;
    private static final ViewDataBinding.IncludedLayouts Messages_gKt = null;
    private static final SparseIntArray WakelockPlusApi;
    private static int WakelockPlusApiCodec = 0;
    private static int _BOUNDARY = 1;
    private Function0Impl ArtificialStackFrames;
    private final View.OnClickListener ToggleMessageCompanion;
    private final View.OnClickListener WakelockPlusApiCompanion;
    private long WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final ViewFlipper WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final ConstraintLayout WakelockPlusApiCompanioncodec2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApi = sparseIntArray;
        sparseIntArray.put(R.id.ArtificialStackFrames, 4);
        sparseIntArray.put(R.id.ColorUtils, 5);
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 6);
        int i = ICustomTabsCallback + 33;
        WakelockPlusApiCodec = i % 128;
        if (i % 2 != 0) {
            int i2 = 95 / 0;
        }
    }

    public ActivityPixReceiptExpandedBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 7, Messages_gKt, WakelockPlusApi));
    }

    private ActivityPixReceiptExpandedBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (HeaderView) objArr[5], (ListView) objArr[6], (SomaLoadingButton) objArr[2], (SomaXpErrorView) objArr[3], (SomaToolbar) objArr[4]);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCompanioncodec2 = constraintLayout;
        constraintLayout.setTag(null);
        ViewFlipper viewFlipper = (ViewFlipper) objArr[1];
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = viewFlipper;
        viewFlipper.setTag(null);
        this.FlutterError.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        setRootTag(view);
        this.WakelockPlusApiCompanion = new OnClickListener(this, 1);
        this.ToggleMessageCompanion = new OnClickListener(this, 2);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda0 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        if (BR.FlutterError != i) {
            return false;
        }
        int i3 = ICustomTabsCallbackDefault + 41;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion((PixReceiptExpandedViewModel) obj);
        int i5 = ICustomTabsCallbackDefault + 63;
        _BOUNDARY = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    @Override // br.com.xpinc.pix.pix_receipts.databinding.ActivityPixReceiptExpandedBinding
    public final void IsEnabledMessageCompanion(PixReceiptExpandedViewModel pixReceiptExpandedViewModel) {
        this.ColorUtils = pixReceiptExpandedViewModel;
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 |= 4;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        if (i == 0) {
            return ColorUtilsCompanion(i2);
        }
        int i4 = ICustomTabsCallbackDefault + 67;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            if (i != 0) {
                return false;
            }
        } else if (i != 1) {
            return false;
        }
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(i2);
        int i5 = ICustomTabsCallbackDefault + 57;
        _BOUNDARY = i5 % 128;
        int i6 = i5 % 2;
        return zIsEnabledMessageCompanion;
    }

    private boolean ColorUtilsCompanion(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 |= 1;
        }
        return true;
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 |= 2;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            r17 = this;
            r1 = r17
            monitor-enter(r17)
            long r2 = r1.WakelockPlusApiCompanionExternalSyntheticLambda0     // Catch: java.lang.Throwable -> La2
            r4 = 0
            r1.WakelockPlusApiCompanionExternalSyntheticLambda0 = r4     // Catch: java.lang.Throwable -> La2
            monitor-exit(r17)
            br.com.xpinc.pix.pix_receipts.expanded.presentation.PixReceiptExpandedViewModel r0 = r1.ColorUtils
            r6 = 15
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 12
            r9 = 14
            r11 = 13
            r13 = 0
            if (r6 == 0) goto L6b
            long r14 = r2 & r11
            int r6 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r6 == 0) goto L35
            if (r0 == 0) goto L27
            androidx.lifecycle.MutableLiveData r6 = r0.ColorUtils()
            goto L28
        L27:
            r6 = r13
        L28:
            r14 = 0
            r1.updateLiveDataRegistration(r14, r6)
            if (r6 == 0) goto L35
            java.lang.Object r6 = r6.getValue()
            java.lang.Integer r6 = (java.lang.Integer) r6
            goto L36
        L35:
            r6 = r13
        L36:
            long r14 = r2 & r7
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r14 == 0) goto L4e
            if (r0 == 0) goto L4e
            br.com.xpinc.pix.pix_receipts.databinding.ActivityPixReceiptExpandedBindingImpl$Function0Impl r14 = r1.ArtificialStackFrames
            if (r14 != 0) goto L49
            br.com.xpinc.pix.pix_receipts.databinding.ActivityPixReceiptExpandedBindingImpl$Function0Impl r14 = new br.com.xpinc.pix.pix_receipts.databinding.ActivityPixReceiptExpandedBindingImpl$Function0Impl
            r14.<init>()
            r1.ArtificialStackFrames = r14
        L49:
            br.com.xpinc.pix.pix_receipts.databinding.ActivityPixReceiptExpandedBindingImpl$Function0Impl r14 = r14.IsEnabledMessage(r0)
            goto L4f
        L4e:
            r14 = r13
        L4f:
            long r15 = r2 & r9
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto L6d
            if (r0 == 0) goto L5c
            androidx.lifecycle.MutableLiveData r0 = r0.WakelockPlusApi()
            goto L5d
        L5c:
            r0 = r13
        L5d:
            r15 = 1
            r1.updateLiveDataRegistration(r15, r0)
            if (r0 == 0) goto L6d
            java.lang.Object r0 = r0.getValue()
            r13 = r0
            java.lang.Integer r13 = (java.lang.Integer) r13
            goto L6d
        L6b:
            r6 = r13
            r14 = r6
        L6d:
            long r9 = r9 & r2
            int r0 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r0 == 0) goto L77
            android.widget.ViewFlipper r0 = r1.WakelockPlusApiCompanionExternalSyntheticLambda1
            br.com.xpinc.databinding.BindingAdapters.IsEnabledMessageCompanion(r0, r13)
        L77:
            long r9 = r2 & r11
            int r0 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r0 == 0) goto L82
            com.xpinc.soma.buttons.SomaLoadingButton r0 = r1.FlutterError
            br.com.xpinc.databinding.BindingAdapters.IsEnabledMessage(r0, r6)
        L82:
            r9 = 8
            long r9 = r9 & r2
            int r0 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r0 == 0) goto L97
            com.xpinc.soma.buttons.SomaLoadingButton r0 = r1.FlutterError
            android.view.View$OnClickListener r6 = r1.WakelockPlusApiCompanion
            r0.setOnClickListener(r6)
            br.com.xpinc.mobile.soma.error.SomaXpErrorView r0 = r1.ColorUtilsCompanion
            android.view.View$OnClickListener r6 = r1.ToggleMessageCompanion
            r0.setOnClickListener(r6)
        L97:
            long r2 = r2 & r7
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto La1
            br.com.xpinc.mobile.soma.error.SomaXpErrorView r0 = r1.ColorUtilsCompanion
            br.com.xpinc.databinding.BindingAdapters.FlutterError(r0, r14)
        La1:
            return
        La2:
            r0 = move-exception
            monitor-exit(r17)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_receipts.databinding.ActivityPixReceiptExpandedBindingImpl.executeBindings():void");
    }

    public static class Function0Impl implements Function0<Unit> {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        private PixReceiptExpandedViewModel ColorUtils;

        @Override // kotlin.jvm.functions.Function0
        public /* synthetic */ Unit invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 29;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return FlutterError();
            }
            FlutterError();
            throw null;
        }

        private Unit FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 97;
            IsEnabledMessage = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                this.ColorUtils.IsEnabledMessage();
                return null;
            }
            this.ColorUtils.IsEnabledMessage();
            obj.hashCode();
            throw null;
        }

        public final Function0Impl IsEnabledMessage(PixReceiptExpandedViewModel pixReceiptExpandedViewModel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 87;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            this.ColorUtils = pixReceiptExpandedViewModel;
            Function0Impl function0Impl = pixReceiptExpandedViewModel == null ? null : this;
            int i5 = i3 + 111;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return function0Impl;
            }
            throw null;
        }
    }

    @Override // br.com.xpinc.pix.pix_receipts.generated.callback.OnClickListener.Listener
    public final void ColorUtils(int i) {
        PixReceiptExpandedViewModel pixReceiptExpandedViewModel;
        int i2 = 2 % 2;
        if (i != 1) {
            int i3 = _BOUNDARY + 17;
            ICustomTabsCallbackDefault = i3 % 128;
            int i4 = i3 % 2;
            if (i != 2 || (pixReceiptExpandedViewModel = this.ColorUtils) == null) {
                return;
            }
            pixReceiptExpandedViewModel.IsEnabledMessage();
            return;
        }
        PixReceiptExpandedViewModel pixReceiptExpandedViewModel2 = this.ColorUtils;
        if (pixReceiptExpandedViewModel2 != null) {
            pixReceiptExpandedViewModel2.WakelockPlusApiCompanion();
            int i5 = ICustomTabsCallbackDefault + 103;
            _BOUNDARY = i5 % 128;
            int i6 = i5 % 2;
        }
    }
}
