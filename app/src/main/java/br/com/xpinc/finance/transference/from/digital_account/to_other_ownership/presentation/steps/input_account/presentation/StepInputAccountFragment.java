package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.view.LifecycleOwner;
import androidx.view.fragment.FragmentKt;
import br.com.xpinc.finance.extensions.FinanceViewExtKt;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.R;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.databinding.FragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBinding;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountIntent;
import br.com.xpinc.finance.transference.ui.components.bottom_sheet.account_confirmation.TransferAccountConfirmationActionListener;
import br.com.xpinc.finance.transference.ui.components.bottom_sheet.account_confirmation.TransferAccountConfirmationBottomSheetFragment;
import br.com.xpinc.finance.transference.ui.components.bottom_sheet.account_confirmation.model.BeneficiaryInformation;
import br.com.xpinc.financecomponenents.DebounceClickListener;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import com.xpinc.soma.alerts.SomaAlert;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.textfield.SomaEditText;
import io.ktor.client.request.BuildersKt$post$$inlined$request$5;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0003R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0017\u001a\u00020\u001b8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u001eR\u001b\u0010\u001c\u001a\u00020\u001f8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010 \u001a\u0004\b\u001c\u0010!R\u001b\u0010\u0012\u001a\u00020\"8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010#\u001a\u0004\b\u0014\u0010$"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/presentation/StepInputAccountFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Messages_gKt", "ToggleMessageCompanion", "IsEnabledMessage", "", "ColorUtilsCompanion", "(I)V", "Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;)V", "ToggleMessage", "FlutterError", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/databinding/FragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBinding;", "ColorUtils", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/databinding/FragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBinding;", "()Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/databinding/FragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBinding;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/presentation/StepInputAccountViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/presentation/StepInputAccountViewModel;", "Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/TransferAccountConfirmationActionListener;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/TransferAccountConfirmationActionListener;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StepInputAccountFragment extends BaseMvvmFragment {
    private static int FlutterError = 0;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessageCompanion = {Reflection.property1(new PropertyReference1Impl(StepInputAccountFragment.class, "vm", "getVm()Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/presentation/StepInputAccountViewModel;", 0))};
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private FragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBinding FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final FragmentViewModelDelegate ColorUtils;
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountFragment$$ExternalSyntheticLambda0
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 39;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            StepInputAccountFragment$transferListener$2$1 stepInputAccountFragment$transferListener$2$1 = (StepInputAccountFragment$transferListener$2$1) StepInputAccountFragment.FlutterError(-1136466140, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), 1136466141, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{this.IsEnabledMessageCompanion});
            int i4 = FlutterError + 15;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return stepInputAccountFragment$transferListener$2$1;
        }
    });

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i;
        int i8 = ~((~i5) | i7);
        int i9 = ~(i2 | i7);
        int i10 = i8 | i9;
        int i11 = i9 | i5;
        int i12 = ~(i7 | i5);
        int i13 = i + i5 + i6 + (1577873432 * i3) + (977123338 * i4);
        int i14 = i13 * i13;
        int i15 = (((-1026819430) * i) - 865599488) + ((-647756440) * i5) + (i10 * 189531495) + ((-189531495) * i11) + (189531495 * i12) + ((-837287936) * i6) + ((-767557632) * i3) + (1290797056 * i4) + ((-539361280) * i14);
        int i16 = (i * (-1177406726)) + 1326046462 + (i5 * (-1177405720)) + (i10 * 503) + (i11 * AppToAppConstants.ERROR_INVALID_CARDINPUT) + (i12 * 503) + (i6 * (-1177406223)) + (i3 * 1546282648) + (i4 * (-1884272278)) + (i14 * 70909952);
        int i17 = i15 + (i16 * i16 * 451280896);
        if (i17 == 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i17 != 2) {
            return i17 != 3 ? FlutterError(objArr) : IsEnabledMessage(objArr);
        }
        StepInputAccountFragment stepInputAccountFragment = (StepInputAccountFragment) objArr[0];
        int i18 = 2 % 2;
        int i19 = FlutterError + 91;
        ToggleMessageCompanion = i19 % 128;
        int i20 = i19 % 2;
        StepInputAccountViewModel stepInputAccountViewModel = (StepInputAccountViewModel) FlutterError(-1400337384, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), 1400337384, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{stepInputAccountFragment});
        int i21 = ToggleMessageCompanion + 63;
        FlutterError = i21 % 128;
        int i22 = i21 % 2;
        return stepInputAccountViewModel;
    }

    public StepInputAccountFragment() {
        final StepInputAccountFragment stepInputAccountFragment = this;
        this.ColorUtils = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(StepInputAccountViewModel.class), stepInputAccountFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountFragment$special$$inlined$appViewModel$1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 43;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = stepInputAccountFragment.getFactory();
                int i4 = FlutterError + 93;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 47;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i4 = IsEnabledMessageCompanion + 107;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return daggerViewModelFactoryIsEnabledMessageCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    public static final /* synthetic */ void FlutterError(StepInputAccountFragment stepInputAccountFragment, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 49;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        stepInputAccountFragment.ColorUtilsCompanion(i);
        if (i4 != 0) {
            throw null;
        }
        int i5 = ToggleMessageCompanion + 69;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 74 / 0;
        }
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(StepInputAccountFragment stepInputAccountFragment, BeneficiaryInformation beneficiaryInformation) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        stepInputAccountFragment.IsEnabledMessageCompanion(beneficiaryInformation);
        if (i3 != 0) {
            int i4 = 49 / 0;
        }
        int i5 = FlutterError + 89;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    private final FragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBinding IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNull(this.FlutterError);
            throw null;
        }
        FragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBinding fragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBinding = this.FlutterError;
        Intrinsics.checkNotNull(fragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBinding);
        return fragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBinding;
    }

    static {
        int i = WakelockPlusApiCompanion + 115;
        ToggleMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 63 / 0;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StepInputAccountFragment stepInputAccountFragment = (StepInputAccountFragment) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        ToggleMessageCompanion = i2 % 128;
        return (StepInputAccountViewModel) (i2 % 2 == 0 ? stepInputAccountFragment.ColorUtils.FlutterError(stepInputAccountFragment, IsEnabledMessageCompanion[1]) : stepInputAccountFragment.ColorUtils.FlutterError(stepInputAccountFragment, IsEnabledMessageCompanion[0]));
    }

    private final TransferAccountConfirmationActionListener ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return (TransferAccountConfirmationActionListener) this.IsEnabledMessage.getValue();
        }
        throw null;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountFragment$transferListener$2$1] */
    private static final StepInputAccountFragment$transferListener$2$1 WakelockPlusApi(final StepInputAccountFragment stepInputAccountFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stepInputAccountFragment, "");
        ?? r1 = new TransferAccountConfirmationActionListener() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountFragment$transferListener$2$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // br.com.xpinc.finance.transference.ui.components.bottom_sheet.account_confirmation.TransferAccountConfirmationActionListener
            public final void IsEnabledMessageCompanion(BeneficiaryInformation p0) {
                int i2 = 2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                ((StepInputAccountViewModel) StepInputAccountFragment.FlutterError(2070801766, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), -2070801764, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{this.FlutterError})).IsEnabledMessage(new StepInputAccountIntent.ConfirmButtonOnBottomSheetClicked(p0));
                int i3 = IsEnabledMessage + 7;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
            }
        };
        int i2 = FlutterError + 29;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 26 / 0;
        }
        return r1;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBinding fragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBinding = (FragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBinding) DataBindingUtil.inflate(p0, R.layout.ColorUtilsCompanion, p1, false);
        fragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBinding.setLifecycleOwner(getViewLifecycleOwner());
        fragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBinding.IsEnabledMessageCompanion((StepInputAccountViewModel) FlutterError(-1400337384, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), 1400337384, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{this}));
        this.FlutterError = fragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBinding;
        View root = IsEnabledMessageCompanion().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        int i4 = FlutterError + 91;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 85 / 0;
        }
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            IsEnabledMessage();
            ToggleMessageCompanion();
            Messages_gKt();
            return;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        IsEnabledMessage();
        ToggleMessageCompanion();
        Messages_gKt();
        throw null;
    }

    private static final Unit ToggleMessageCompanion(StepInputAccountFragment stepInputAccountFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stepInputAccountFragment, "");
        ((StepInputAccountViewModel) FlutterError(-1400337384, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), 1400337384, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{stepInputAccountFragment})).IsEnabledMessage(new StepInputAccountIntent.GoToInputValueStep(String.valueOf(stepInputAccountFragment.IsEnabledMessageCompanion().IsEnabledMessage.getText())));
        Unit unit = Unit.INSTANCE;
        int i2 = FlutterError + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
        SomaLoadingButton somaLoadingButton = IsEnabledMessageCompanion().ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaLoadingButton, "");
        DebounceClickListener.Companion.IsEnabledMessage(somaLoadingButton, new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountFragment$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 35;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    unit = (Unit) StepInputAccountFragment.FlutterError(224948759, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), -224948756, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{this.ColorUtilsCompanion});
                    int i4 = 46 / 0;
                } else {
                    unit = (Unit) StepInputAccountFragment.FlutterError(224948759, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), -224948756, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{this.ColorUtilsCompanion});
                }
                int i5 = IsEnabledMessage + 89;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        });
        int i2 = ToggleMessageCompanion + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessage(StepInputAccountFragment stepInputAccountFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stepInputAccountFragment, "");
            stepInputAccountFragment.FlutterError();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stepInputAccountFragment, "");
        stepInputAccountFragment.FlutterError();
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(StepInputAccountFragment stepInputAccountFragment, Unit unit) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stepInputAccountFragment, "");
            Intrinsics.checkNotNullParameter(unit, "");
            stepInputAccountFragment.ToggleMessage();
            Unit unit2 = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(stepInputAccountFragment, "");
        Intrinsics.checkNotNullParameter(unit, "");
        stepInputAccountFragment.ToggleMessage();
        Unit unit3 = Unit.INSTANCE;
        int i3 = FlutterError + 5;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit3;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        ((StepInputAccountViewModel) FlutterError(-1400337384, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), 1400337384, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{this})).Messages_gKt().observe(getViewLifecycleOwner(), new StepInputAccountFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountFragment$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 75;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = StepInputAccountFragment.FlutterError(this.ColorUtils);
                int i5 = ColorUtilsCompanion + 95;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        }));
        SingleLiveEvent<Unit> singleLiveEventWakelockPlusApiCompanioncodec2 = ((StepInputAccountViewModel) FlutterError(-1400337384, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), 1400337384, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{this})).WakelockPlusApiCompanioncodec2();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "");
        singleLiveEventWakelockPlusApiCompanioncodec2.observe(viewLifecycleOwner, new StepInputAccountFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountFragment$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 13;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StepInputAccountFragment stepInputAccountFragment = this.ColorUtils;
                Unit unit = (Unit) obj;
                if (i4 != 0) {
                    return StepInputAccountFragment.FlutterError(stepInputAccountFragment, unit);
                }
                StepInputAccountFragment.FlutterError(stepInputAccountFragment, unit);
                throw null;
            }
        }));
        SingleLiveEvent<BeneficiaryInformation> singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda0 = ((StepInputAccountViewModel) FlutterError(-1400337384, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), 1400337384, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{this})).WakelockPlusApiCompanionExternalSyntheticLambda0();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "");
        singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda0.observe(viewLifecycleOwner2, new StepInputAccountFragment$sam$androidx_lifecycle_Observer$0(new StepInputAccountFragment$observeState$3(this)));
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) StepInputAccountViewModel.IsEnabledMessage(BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{(StepInputAccountViewModel) FlutterError(-1400337384, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), 1400337384, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{this})}, BuildersKt$post$$inlined$request$5.FlutterError(), 786288956, -786288956, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "");
        singleLiveEvent.observe(viewLifecycleOwner3, new StepInputAccountFragment$sam$androidx_lifecycle_Observer$0(new StepInputAccountFragment$observeState$4(this)));
        int i2 = FlutterError + 43;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 17 / 0;
        }
    }

    private final void ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaAlert.Companion companion = SomaAlert.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
        String string = getResources().getString(p0);
        Intrinsics.checkNotNullExpressionValue(string, "");
        FragmentActivity fragmentActivity = fragmentActivityRequireActivity;
        SomaAlert.Companion.IsEnabledMessage(fragmentActivity, null, string, SomaAlert.Mode.Type.ColorUtilsCompanion, SomaAlert.Gravity.Type.ColorUtils, 4000L, false, 66).show();
        int i4 = ToggleMessageCompanion + 69;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessageCompanion(BeneficiaryInformation p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        TransferAccountConfirmationBottomSheetFragment.Companion companion = TransferAccountConfirmationBottomSheetFragment.INSTANCE;
        TransferAccountConfirmationBottomSheetFragment transferAccountConfirmationBottomSheetFragmentColorUtilsCompanion = TransferAccountConfirmationBottomSheetFragment.Companion.ColorUtilsCompanion(p0);
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "");
        transferAccountConfirmationBottomSheetFragmentColorUtilsCompanion.ColorUtilsCompanion(childFragmentManager, ColorUtilsCompanion());
        int i4 = ToggleMessageCompanion + 29;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 62 / 0;
        }
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentKt.IsEnabledMessageCompanion(this).IsEnabledMessageCompanion(R.id.FlutterError, null, null);
        int i4 = ToggleMessageCompanion + 75;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            View currentFocus = requireActivity().getCurrentFocus();
            Object systemService = requireActivity().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "");
            FinanceViewExtKt.ColorUtils(currentFocus, (InputMethodManager) systemService);
            return;
        }
        View currentFocus2 = requireActivity().getCurrentFocus();
        Object systemService2 = requireActivity().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService2, "");
        FinanceViewExtKt.ColorUtils(currentFocus2, (InputMethodManager) systemService2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        SomaEditText somaEditText = IsEnabledMessageCompanion().IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(somaEditText, "");
        somaEditText.addTextChangedListener(new TextWatcher() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountFragment$setupTextWatchers$$inlined$doOnTextChanged$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i2 = 2 % 2;
                ((StepInputAccountViewModel) StepInputAccountFragment.FlutterError(2070801766, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), -2070801764, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{this.IsEnabledMessageCompanion})).IsEnabledMessage(new StepInputAccountIntent.QueryChanged(String.valueOf(p0)));
                int i3 = ColorUtilsCompanion + 1;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 25;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 26 / 0;
                }
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable p0) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 125;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
            }
        });
        int i2 = FlutterError + 7;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StepInputAccountFragment stepInputAccountFragment = (StepInputAccountFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ToggleMessageCompanion(stepInputAccountFragment);
            throw null;
        }
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(stepInputAccountFragment);
        int i3 = FlutterError + 35;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return unitToggleMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StepInputAccountFragment stepInputAccountFragment = (StepInputAccountFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StepInputAccountFragment$transferListener$2$1 stepInputAccountFragment$transferListener$2$1WakelockPlusApi = WakelockPlusApi(stepInputAccountFragment);
        if (i3 != 0) {
            int i4 = 91 / 0;
        }
        int i5 = FlutterError + 87;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return stepInputAccountFragment$transferListener$2$1WakelockPlusApi;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final StepInputAccountViewModel ColorUtils() {
        return (StepInputAccountViewModel) FlutterError(-1400337384, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), 1400337384, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{this});
    }

    public static final /* synthetic */ StepInputAccountViewModel IsEnabledMessageCompanion(StepInputAccountFragment stepInputAccountFragment) {
        return (StepInputAccountViewModel) FlutterError(2070801766, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), -2070801764, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{stepInputAccountFragment});
    }

    public static /* synthetic */ StepInputAccountFragment$transferListener$2$1 ColorUtils(StepInputAccountFragment stepInputAccountFragment) {
        return (StepInputAccountFragment$transferListener$2$1) FlutterError(-1136466140, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), 1136466141, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{stepInputAccountFragment});
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StepInputAccountFragment stepInputAccountFragment) {
        return (Unit) FlutterError(224948759, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), -224948756, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{stepInputAccountFragment});
    }

    public static /* synthetic */ Unit FlutterError(StepInputAccountFragment stepInputAccountFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(stepInputAccountFragment);
        int i4 = FlutterError + 117;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 87 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit FlutterError(StepInputAccountFragment stepInputAccountFragment, Unit unit) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stepInputAccountFragment, unit);
        if (i3 == 0) {
            int i4 = 2 / 0;
        }
        int i5 = FlutterError + 105;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 68 / 0;
        }
        return unitColorUtilsCompanion;
    }
}
