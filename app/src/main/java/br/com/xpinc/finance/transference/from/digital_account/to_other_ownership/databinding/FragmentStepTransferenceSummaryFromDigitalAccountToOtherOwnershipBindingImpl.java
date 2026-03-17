package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ViewFlipper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.BR;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.R;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.generated.callback.OnClickListener;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceViewModel;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation.StepTransferenceSummaryViewModel;
import br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBindingImpl extends FragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBinding implements OnClickListener.Listener {
    private static final SparseIntArray ArtificialStackFrames;
    private static int ICustomTabsCallback = 0;
    private static int ICustomTabsCallbackStub = 0;
    private static int ICustomTabsService = 1;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCodec = null;
    private static int _BOUNDARY = 1;
    private Function0Impl CoroutineDebuggingKt;
    private long ICustomTabsCallbackDefault;
    private final View.OnClickListener WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final View.OnClickListener WakelockPlusApiCompanioncodec2;
    private final SomaXpErrorView _CREATION;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ArtificialStackFrames = sparseIntArray;
        sparseIntArray.put(R.id.ToggleMessage, 7);
        sparseIntArray.put(R.id.WakelockPlusApiCompanioncodec2, 8);
        sparseIntArray.put(R.id.ColorUtils, 9);
        int i = ICustomTabsCallback + 47;
        _BOUNDARY = i % 128;
        int i2 = i % 2;
    }

    public FragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 10, WakelockPlusApiCodec, ArtificialStackFrames));
    }

    private FragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (HeaderSummaryInfo) objArr[1], (SomaEditText) objArr[9], (View) objArr[7], (SomaLoadingButton) objArr[5], (SomaXpInfoSheetView) objArr[3], (SomaXpInfoSheetView) objArr[2], (SomaXpInfoSheetView) objArr[4], (SomaInputLayout) objArr[8], (ViewFlipper) objArr[0]);
        this.ICustomTabsCallbackDefault = -1L;
        this.ColorUtils.setTag(null);
        SomaXpErrorView somaXpErrorView = (SomaXpErrorView) objArr[6];
        this._CREATION = somaXpErrorView;
        somaXpErrorView.setTag(null);
        this.ToggleMessageCompanion.setTag(null);
        this.ToggleMessage.setTag(null);
        this.WakelockPlusApi.setTag(null);
        this.Messages_gKt.setTag(null);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.setTag(null);
        setRootTag(view);
        this.WakelockPlusApiCompanioncodec2 = new OnClickListener(this, 2);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ICustomTabsCallbackDefault = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ICustomTabsCallbackDefault != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        if (BR.ColorUtils != i) {
            if (BR.IsEnabledMessageCompanion != i) {
                return false;
            }
            int i3 = ICustomTabsCallbackStub + 33;
            ICustomTabsService = i3 % 128;
            int i4 = i3 % 2;
            ColorUtils((ToOtherOwnershipTransferenceViewModel) obj);
            if (i4 == 0) {
                throw null;
            }
        } else {
            int i5 = ICustomTabsCallbackStub + 103;
            ICustomTabsService = i5 % 128;
            if (i5 % 2 == 0) {
                ColorUtils((StepTransferenceSummaryViewModel) obj);
                throw null;
            }
            ColorUtils((StepTransferenceSummaryViewModel) obj);
        }
        return true;
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.databinding.FragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBinding
    public final void ColorUtils(StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel) {
        this.IsEnabledMessage = stepTransferenceSummaryViewModel;
        synchronized (this) {
            this.ICustomTabsCallbackDefault |= 8;
        }
        notifyPropertyChanged(BR.ColorUtils);
        super.requestRebind();
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.databinding.FragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBinding
    public final void ColorUtils(ToOtherOwnershipTransferenceViewModel toOtherOwnershipTransferenceViewModel) {
        this.IsEnabledMessageCompanion = toOtherOwnershipTransferenceViewModel;
        synchronized (this) {
            this.ICustomTabsCallbackDefault |= 16;
        }
        notifyPropertyChanged(BR.IsEnabledMessageCompanion);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        if (i == 0) {
            return IsEnabledMessageCompanion(i2);
        }
        if (i == 1) {
            return ColorUtilsCompanion(i2);
        }
        int i4 = ICustomTabsCallbackStub + 5;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 == 0) {
            if (i != 5) {
                return false;
            }
        } else if (i != 2) {
            return false;
        }
        boolean zIsEnabledMessage = IsEnabledMessage(i2);
        int i5 = ICustomTabsCallbackStub + 25;
        ICustomTabsService = i5 % 128;
        int i6 = i5 % 2;
        return zIsEnabledMessage;
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.IsEnabledMessage) {
            return false;
        }
        synchronized (this) {
            this.ICustomTabsCallbackDefault |= 1;
        }
        return true;
    }

    private boolean ColorUtilsCompanion(int i) {
        if (i != BR.IsEnabledMessage) {
            return false;
        }
        synchronized (this) {
            this.ICustomTabsCallbackDefault |= 2;
        }
        return true;
    }

    private boolean IsEnabledMessage(int i) {
        if (i != BR.IsEnabledMessage) {
            return false;
        }
        synchronized (this) {
            this.ICustomTabsCallbackDefault |= 4;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013c  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            Method dump skipped, instruction units count: 457
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.databinding.FragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBindingImpl.executeBindings():void");
    }

    public static class Function0Impl implements Function0<Unit> {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;
        private StepTransferenceSummaryViewModel IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public /* synthetic */ Unit invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 71;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return IsEnabledMessage();
            }
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private Unit IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 39;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                this.IsEnabledMessage.onCreate();
                throw null;
            }
            this.IsEnabledMessage.onCreate();
            int i3 = IsEnabledMessageCompanion + 29;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return null;
        }

        public final Function0Impl IsEnabledMessageCompanion(StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel) {
            Function0Impl function0Impl;
            int i = 2 % 2;
            this.IsEnabledMessage = stepTransferenceSummaryViewModel;
            Object obj = null;
            if (stepTransferenceSummaryViewModel == null) {
                int i2 = ColorUtilsCompanion + 23;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    obj.hashCode();
                    throw null;
                }
                function0Impl = null;
            } else {
                function0Impl = this;
            }
            int i3 = IsEnabledMessageCompanion + 31;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return function0Impl;
            }
            throw null;
        }
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.generated.callback.OnClickListener.Listener
    public final void FlutterError(int i) {
        StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel;
        int i2 = 2 % 2;
        int i3 = ICustomTabsService + 113;
        ICustomTabsCallbackStub = i3 % 128;
        if (i3 % 2 == 0 ? i != 1 : i != 1) {
            if (i != 2 || (stepTransferenceSummaryViewModel = this.IsEnabledMessage) == null) {
                return;
            }
            stepTransferenceSummaryViewModel.onCreate();
            return;
        }
        StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel2 = this.IsEnabledMessage;
        if (stepTransferenceSummaryViewModel2 != null) {
            int i4 = ICustomTabsCallbackStub + 39;
            ICustomTabsService = i4 % 128;
            int i5 = i4 % 2;
            stepTransferenceSummaryViewModel2.ToggleMessageCompanion();
        }
    }
}
