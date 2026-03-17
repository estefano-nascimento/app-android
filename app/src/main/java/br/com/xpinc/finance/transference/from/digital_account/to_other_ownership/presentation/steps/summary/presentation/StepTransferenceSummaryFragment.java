package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.view.ViewModelProvider;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.R;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.databinding.FragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBinding;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceViewModel;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import com.google.android.gms.internal.gtm.zznx;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00148CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0018R\u001b\u0010\u0013\u001a\u00020\u001a8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u001b\u0010 \u001a\u00020\u001d8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u001e\u001a\u0004\b\u0019\u0010\u001f"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/presentation/StepTransferenceSummaryFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/databinding/FragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/databinding/FragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBinding;", "IsEnabledMessage", "()Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/databinding/FragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBinding;", "FlutterError", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/presentation/StepTransferenceSummaryViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/presentation/StepTransferenceSummaryViewModel;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceViewModel;", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "()Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceViewModel;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StepTransferenceSummaryFragment extends BaseMvvmFragment {
    private static int ColorUtils = 0;
    static final /* synthetic */ KProperty<Object>[] FlutterError = {Reflection.property1(new PropertyReference1Impl(StepTransferenceSummaryFragment.class, "viewModel", "getViewModel()Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/presentation/StepTransferenceSummaryViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(StepTransferenceSummaryFragment.class, "activityViewModel", "getActivityViewModel()Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceViewModel;", 0))};
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private FragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBinding IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FragmentViewModelDelegate IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate ColorUtils;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i2;
        int i9 = ~(i7 | i8 | i);
        int i10 = ~((~i) | i8 | i3);
        int i11 = i9 | i10;
        int i12 = ~(i8 | i3);
        int i13 = (~(i | i7)) | (~(i7 | i2)) | i10;
        int i14 = i3 + i2 + i6 + (1787548100 * i4) + (1101416392 * i5);
        int i15 = i14 * i14;
        int i16 = (((-61410478) * i3) - 623378432) + (561581232 * i2) + (i11 * (-311495855)) + ((-311495855) * i12) + (311495855 * i13) + (250085376 * i6) + ((-778043392) * i4) + ((-46137344) * i5) + (324403200 * i15);
        int i17 = (i3 * (-930662234)) + 656878810 + (i2 * (-930660720)) + (i11 * (-757)) + (i12 * (-757)) + (i13 * 757) + (i6 * (-930661477)) + (i4 * 2052861356) + (i5 * 749768216) + (i15 * (-2028863488));
        if (i16 + (i17 * i17 * (-1850081280)) != 1) {
            return FlutterError(objArr);
        }
        final StepTransferenceSummaryFragment stepTransferenceSummaryFragment = (StepTransferenceSummaryFragment) objArr[0];
        int i18 = 2 % 2;
        stepTransferenceSummaryFragment.IsEnabledMessage().ColorUtils().observe(stepTransferenceSummaryFragment.getViewLifecycleOwner(), new StepTransferenceSummaryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation.StepTransferenceSummaryFragment$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i19 = 2 % 2;
                int i20 = ColorUtilsCompanion + 69;
                IsEnabledMessage = i20 % 128;
                if (i20 % 2 == 0) {
                    StepTransferenceSummaryFragment.ColorUtils(this.IsEnabledMessageCompanion);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtils = StepTransferenceSummaryFragment.ColorUtils(this.IsEnabledMessageCompanion);
                int i21 = ColorUtilsCompanion + 33;
                IsEnabledMessage = i21 % 128;
                int i22 = i21 % 2;
                return unitColorUtils;
            }
        }));
        int i19 = WakelockPlusApi + 41;
        ColorUtils = i19 % 128;
        int i20 = i19 % 2;
        return null;
    }

    public StepTransferenceSummaryFragment() {
        final StepTransferenceSummaryFragment stepTransferenceSummaryFragment = this;
        this.IsEnabledMessageCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(StepTransferenceSummaryViewModel.class), stepTransferenceSummaryFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation.StepTransferenceSummaryFragment$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            private DaggerViewModelFactory ColorUtils() {
                int i = 2 % 2;
                int i2 = FlutterError + 115;
                ColorUtilsCompanion = i2 % 128;
                Object obj = null;
                if (i2 % 2 == 0) {
                    stepTransferenceSummaryFragment.getFactory();
                    throw null;
                }
                DaggerViewModelFactory factory = stepTransferenceSummaryFragment.getFactory();
                int i3 = ColorUtilsCompanion + 43;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    return factory;
                }
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 123;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtils = ColorUtils();
                int i4 = FlutterError + 105;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryColorUtils;
            }
        });
        this.ColorUtils = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(ToOtherOwnershipTransferenceViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation.StepTransferenceSummaryFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory factoryFlutterError;
                int i = 2 % 2;
                int i2 = ColorUtils + 83;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    factoryFlutterError = FlutterError();
                    int i3 = 84 / 0;
                } else {
                    factoryFlutterError = FlutterError();
                }
                int i4 = ColorUtils + 73;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 64 / 0;
                }
                return factoryFlutterError;
            }

            private ViewModelProvider.Factory FlutterError() {
                int i = 2 % 2;
                int i2 = ColorUtils + 3;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = stepTransferenceSummaryFragment.requireBaseActivity().getVmFactory();
                int i4 = ColorUtils + 121;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }
        });
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StepTransferenceSummaryFragment stepTransferenceSummaryFragment = (StepTransferenceSummaryFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBinding fragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBinding = stepTransferenceSummaryFragment.IsEnabledMessage;
        Intrinsics.checkNotNull(fragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBinding);
        int i4 = WakelockPlusApi + 43;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return fragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBinding;
    }

    static {
        int i = ToggleMessageCompanion + 113;
        Messages_gKt = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final StepTransferenceSummaryViewModel IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel = (StepTransferenceSummaryViewModel) this.IsEnabledMessageCompanion.FlutterError(this, FlutterError[0]);
        int i4 = ColorUtils + 93;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return stepTransferenceSummaryViewModel;
    }

    private final ToOtherOwnershipTransferenceViewModel FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ToOtherOwnershipTransferenceViewModel toOtherOwnershipTransferenceViewModel = (ToOtherOwnershipTransferenceViewModel) this.ColorUtils.IsEnabledMessage(this, FlutterError[1]);
        int i4 = WakelockPlusApi + 87;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return toOtherOwnershipTransferenceViewModel;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            super.onCreate(p0);
            getLifecycle().addObserver(IsEnabledMessage());
            int i3 = 53 / 0;
        } else {
            super.onCreate(p0);
            getLifecycle().addObserver(IsEnabledMessage());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBinding fragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBinding = (FragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBinding) DataBindingUtil.inflate(p0, R.layout.IsEnabledMessage, p1, false);
        fragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBinding.setLifecycleOwner(getViewLifecycleOwner());
        fragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBinding.ColorUtils(IsEnabledMessage());
        fragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBinding.ColorUtils(FlutterError());
        this.IsEnabledMessage = fragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBinding;
        View root = ((FragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBinding) ColorUtilsCompanion(zznx.ColorUtils(), -1414796477, new Object[]{this}, 1414796477, zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils())).getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        int i4 = ColorUtils + 17;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return root;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        ColorUtilsCompanion(zznx.ColorUtils(), -1471767035, new Object[]{this}, 1471767036, zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils());
        int i4 = ColorUtils + 97;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.IsEnabledMessage = null;
        if (i3 != 0) {
            int i4 = 51 / 0;
        }
        int i5 = WakelockPlusApi + 49;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 70 / 0;
        }
    }

    private static final Unit FlutterError(StepTransferenceSummaryFragment stepTransferenceSummaryFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepTransferenceSummaryFragment, "");
        stepTransferenceSummaryFragment.FlutterError().Messages_gKt();
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 49;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private final void IsEnabledMessageCompanion() {
        ColorUtilsCompanion(zznx.ColorUtils(), -1471767035, new Object[]{this}, 1471767036, zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils());
    }

    private final FragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBinding ColorUtilsCompanion() {
        return (FragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBinding) ColorUtilsCompanion(zznx.ColorUtils(), -1414796477, new Object[]{this}, 1414796477, zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils());
    }

    public static /* synthetic */ Unit ColorUtils(StepTransferenceSummaryFragment stepTransferenceSummaryFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stepTransferenceSummaryFragment);
        if (i3 != 0) {
            int i4 = 8 / 0;
        }
        int i5 = WakelockPlusApi + 93;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return unitFlutterError;
    }
}
