package br.com.xpinc.pix.pix_charge.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.ViewFlipper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.pix.pix_charge.BR;
import br.com.xpinc.pix.pix_charge.R;
import br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowViewModel;
import br.com.xpinc.pix.pix_charge.generated.callback.OnClickListener;
import br.com.xpinc.pix.pix_charge.steps.amount.presentation.PixChargeAmountViewModel;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.inputtransaction.SomaInputTransaction;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.watcher.NumberFormatterWatcher;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentPixChargeAmountBindingImpl extends FragmentPixChargeAmountBinding implements OnClickListener.Listener {
    private static final SparseIntArray ArtificialStackFrames;
    private static int ICustomTabsCallback = 1;
    private static int ICustomTabsCallbackDefault = 1;
    private static final ViewDataBinding.IncludedLayouts ToggleMessage = null;
    private static int _BOUNDARY;
    private static int _CREATION;
    private final SomaXpErrorView CoroutineDebuggingKt;
    private final View.OnClickListener WakelockPlusApiCodec;
    private long WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final ViewFlipper WakelockPlusApiCompanionExternalSyntheticLambda1;
    private Function0Impl WakelockPlusApiCompanioncodec2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ArtificialStackFrames = sparseIntArray;
        sparseIntArray.put(R.id.ICustomTabsCallbackDefault, 4);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 5);
        sparseIntArray.put(R.id.ArtificialStackFrames, 6);
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 7);
        sparseIntArray.put(R.id.FlutterError, 8);
        int i = _CREATION + 119;
        ICustomTabsCallbackDefault = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public FragmentPixChargeAmountBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 9, ToggleMessage, ArtificialStackFrames));
    }

    private FragmentPixChargeAmountBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (RelativeLayout) objArr[7], (Spinner) objArr[1], (SomaEditText) objArr[8], (SomaLoadingButton) objArr[2], (SomaInputTransaction) objArr[6], (SomaTextView) objArr[5], (SomaTextView) objArr[4]);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = -1L;
        this.IsEnabledMessage.setTag(null);
        ViewFlipper viewFlipper = (ViewFlipper) objArr[0];
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = viewFlipper;
        viewFlipper.setTag(null);
        SomaXpErrorView somaXpErrorView = (SomaXpErrorView) objArr[3];
        this.CoroutineDebuggingKt = somaXpErrorView;
        somaXpErrorView.setTag(null);
        this.WakelockPlusApiCompanion.setTag(null);
        setRootTag(view);
        this.WakelockPlusApiCodec = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 16L;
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
        if (BR.IsEnabledMessageCompanion == i) {
            FlutterError((PixChargeFlowViewModel) obj);
            int i3 = ICustomTabsCallback + 11;
            _BOUNDARY = i3 % 128;
            int i4 = i3 % 2;
        } else {
            if (BR.FlutterError != i) {
                return false;
            }
            int i5 = _BOUNDARY + 75;
            ICustomTabsCallback = i5 % 128;
            int i6 = i5 % 2;
            IsEnabledMessageCompanion((PixChargeAmountViewModel) obj);
            if (i6 == 0) {
                throw null;
            }
        }
        return true;
    }

    @Override // br.com.xpinc.pix.pix_charge.databinding.FragmentPixChargeAmountBinding
    public final void FlutterError(PixChargeFlowViewModel pixChargeFlowViewModel) {
        this.FlutterError = pixChargeFlowViewModel;
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 |= 4;
        }
        notifyPropertyChanged(BR.IsEnabledMessageCompanion);
        super.requestRebind();
    }

    @Override // br.com.xpinc.pix.pix_charge.databinding.FragmentPixChargeAmountBinding
    public final void IsEnabledMessageCompanion(PixChargeAmountViewModel pixChargeAmountViewModel) {
        this.IsEnabledMessageCompanion = pixChargeAmountViewModel;
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 |= 8;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        if (i == 0) {
            return IsEnabledMessage(i2);
        }
        int i4 = _BOUNDARY;
        int i5 = i4 + 73;
        ICustomTabsCallback = i5 % 128;
        if (i5 % 2 != 0 ? i == 1 : i == 0) {
            return ColorUtilsCompanion(i2);
        }
        int i6 = i4 + 19;
        ICustomTabsCallback = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    private boolean IsEnabledMessage(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 |= 1;
        }
        return true;
    }

    private boolean ColorUtilsCompanion(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 |= 2;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0060  */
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
            long r2 = r1.WakelockPlusApiCompanionExternalSyntheticLambda0     // Catch: java.lang.Throwable -> La0
            r4 = 0
            r1.WakelockPlusApiCompanionExternalSyntheticLambda0 = r4     // Catch: java.lang.Throwable -> La0
            monitor-exit(r17)
            br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowViewModel r0 = r1.FlutterError
            br.com.xpinc.pix.pix_charge.steps.amount.presentation.PixChargeAmountViewModel r0 = r1.IsEnabledMessageCompanion
            r6 = 27
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 24
            r9 = 26
            r11 = 25
            r13 = 0
            if (r6 == 0) goto L6f
            long r14 = r2 & r11
            int r6 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r6 == 0) goto L37
            if (r0 == 0) goto L29
            androidx.lifecycle.MutableLiveData r6 = r0.ColorUtils()
            goto L2a
        L29:
            r6 = r13
        L2a:
            r14 = 0
            r1.updateLiveDataRegistration(r14, r6)
            if (r6 == 0) goto L37
            java.lang.Object r6 = r6.getValue()
            java.lang.Integer r6 = (java.lang.Integer) r6
            goto L38
        L37:
            r6 = r13
        L38:
            long r14 = r2 & r9
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r14 == 0) goto L53
            if (r0 == 0) goto L45
            androidx.lifecycle.MutableLiveData r14 = r0.IsEnabledMessage()
            goto L46
        L45:
            r14 = r13
        L46:
            r15 = 1
            r1.updateLiveDataRegistration(r15, r14)
            if (r14 == 0) goto L53
            java.lang.Object r14 = r14.getValue()
            java.util.List r14 = (java.util.List) r14
            goto L54
        L53:
            r14 = r13
        L54:
            long r15 = r2 & r7
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto L6c
            if (r0 == 0) goto L6c
            br.com.xpinc.pix.pix_charge.databinding.FragmentPixChargeAmountBindingImpl$Function0Impl r13 = r1.WakelockPlusApiCompanioncodec2
            if (r13 != 0) goto L67
            br.com.xpinc.pix.pix_charge.databinding.FragmentPixChargeAmountBindingImpl$Function0Impl r13 = new br.com.xpinc.pix.pix_charge.databinding.FragmentPixChargeAmountBindingImpl$Function0Impl
            r13.<init>()
            r1.WakelockPlusApiCompanioncodec2 = r13
        L67:
            br.com.xpinc.pix.pix_charge.databinding.FragmentPixChargeAmountBindingImpl$Function0Impl r0 = r13.IsEnabledMessage(r0)
            r13 = r0
        L6c:
            r0 = r13
            r13 = r14
            goto L71
        L6f:
            r0 = r13
            r6 = r0
        L71:
            long r9 = r9 & r2
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 == 0) goto L7b
            android.widget.Spinner r9 = r1.IsEnabledMessage
            br.com.xpinc.databinding.BindingAdapters.IsEnabledMessageCompanion(r9, r13)
        L7b:
            long r9 = r2 & r11
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 == 0) goto L86
            android.widget.ViewFlipper r9 = r1.WakelockPlusApiCompanionExternalSyntheticLambda1
            br.com.xpinc.databinding.BindingAdapters.IsEnabledMessageCompanion(r9, r6)
        L86:
            long r6 = r2 & r7
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 == 0) goto L91
            br.com.xpinc.mobile.soma.error.SomaXpErrorView r6 = r1.CoroutineDebuggingKt
            br.com.xpinc.databinding.BindingAdapters.FlutterError(r6, r0)
        L91:
            r6 = 16
            long r2 = r2 & r6
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L9f
            com.xpinc.soma.buttons.SomaLoadingButton r0 = r1.WakelockPlusApiCompanion
            android.view.View$OnClickListener r2 = r1.WakelockPlusApiCodec
            r0.setOnClickListener(r2)
        L9f:
            return
        La0:
            r0 = move-exception
            monitor-exit(r17)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_charge.databinding.FragmentPixChargeAmountBindingImpl.executeBindings():void");
    }

    public static class Function0Impl implements Function0<Unit> {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;
        private PixChargeAmountViewModel ColorUtils;

        @Override // kotlin.jvm.functions.Function0
        public /* synthetic */ Unit invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 73;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                IsEnabledMessageCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = IsEnabledMessageCompanion + 99;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return unitIsEnabledMessageCompanion;
        }

        private Unit IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 115;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            this.ColorUtils.onCreate();
            int i4 = IsEnabledMessageCompanion + 115;
            FlutterError = i4 % 128;
            Object obj = null;
            if (i4 % 2 != 0) {
                return null;
            }
            obj.hashCode();
            throw null;
        }

        public final Function0Impl IsEnabledMessage(PixChargeAmountViewModel pixChargeAmountViewModel) {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 19;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            this.ColorUtils = pixChargeAmountViewModel;
            if (pixChargeAmountViewModel != null) {
                int i5 = i2 + 89;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return this;
            }
            int i7 = i2 + 19;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                return null;
            }
            int i8 = 33 / 0;
            return null;
        }
    }

    @Override // br.com.xpinc.pix.pix_charge.generated.callback.OnClickListener.Listener
    public final void ColorUtils(int i) {
        int i2 = 2 % 2;
        int i3 = _BOUNDARY + 5;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        PixChargeFlowViewModel pixChargeFlowViewModel = this.FlutterError;
        if (pixChargeFlowViewModel == null || this.IsEnabledMessage == null) {
            return;
        }
        int i5 = ICustomTabsCallback + 1;
        _BOUNDARY = i5 % 128;
        if (i5 % 2 != 0) {
            this.IsEnabledMessage.getSelectedItem();
            int i6 = 83 / 0;
            if (this.ToggleMessageCompanion == null) {
                return;
            }
        } else {
            this.IsEnabledMessage.getSelectedItem();
            if (this.ToggleMessageCompanion == null) {
                return;
            }
        }
        NumberFormatterWatcher numberFormatterWatcher = this.ToggleMessageCompanion.IsEnabledMessageCompanion.WakelockPlusApiCompanion.ColorUtilsCompanion;
        if (numberFormatterWatcher != null) {
            int i7 = _BOUNDARY + 87;
            ICustomTabsCallback = i7 % 128;
            if (i7 % 2 == 0) {
                numberFormatterWatcher.ColorUtils(String.valueOf(numberFormatterWatcher.ColorUtilsCompanion.getText()));
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            numberFormatterWatcher.ColorUtils(String.valueOf(numberFormatterWatcher.ColorUtilsCompanion.getText()));
            int i8 = ICustomTabsCallback + 61;
            _BOUNDARY = i8 % 128;
            int i9 = i8 % 2;
        }
        if (this.ColorUtilsCompanion != null) {
            this.ColorUtilsCompanion.getText();
            if (this.ColorUtilsCompanion.getText() != null) {
                this.ColorUtilsCompanion.getText();
                Object selectedItem = this.IsEnabledMessage.getSelectedItem();
                NumberFormatterWatcher numberFormatterWatcher2 = this.ToggleMessageCompanion.IsEnabledMessageCompanion.WakelockPlusApiCompanion.ColorUtilsCompanion;
                pixChargeFlowViewModel.IsEnabledMessage(selectedItem, numberFormatterWatcher2 != null ? numberFormatterWatcher2.ColorUtils(String.valueOf(numberFormatterWatcher2.ColorUtilsCompanion.getText())) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, this.ColorUtilsCompanion.getText().toString());
            }
        }
    }
}
