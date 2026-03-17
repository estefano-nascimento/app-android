package br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.view.ViewModelProvider;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.finance.transference.ted.databinding.FragmentStepTransferenceSummaryBinding;
import br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountViewModel;
import br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryIntent;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import com.dynatrace.android.callback.Callback;
import com.facetec.sdk.fp;
import com.xpinc.soma.textfield.SomaEditText;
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
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0003R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0017\u001a\u00020\u00168CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001d\u001a\u00020\u001c8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0019\u0010\u001fR\u001b\u0010\u001a\u001a\u00020 8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010!\u001a\u0004\b\u001d\u0010\"R\u001b\u0010\u0015\u001a\u00020#8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010$\u001a\u0004\b\u0017\u0010%"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "ToggleMessage", "Messages_gKt", "ColorUtils", "Lbr/com/xpinc/finance/transference/ted/databinding/FragmentStepTransferenceSummaryBinding;", "FlutterError", "Lbr/com/xpinc/finance/transference/ted/databinding/FragmentStepTransferenceSummaryBinding;", "IsEnabledMessage", "ColorUtilsCompanion", "()Lbr/com/xpinc/finance/transference/ted/databinding/FragmentStepTransferenceSummaryBinding;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryViewModel;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryViewModel;", "Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountViewModel;", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "()Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountViewModel;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryFragment$retryClickListener$2$1;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryFragment$retryClickListener$2$1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StepTransferenceSummaryFragment extends BaseMvvmFragment {
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.property1(new PropertyReference1Impl(StepTransferenceSummaryFragment.class, "vm", "getVm()Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(StepTransferenceSummaryFragment.class, "activityVM", "getActivityVM()Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountViewModel;", 0))};
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFragment$$ExternalSyntheticLambda0
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 69;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                StepTransferenceSummaryFragment.ColorUtilsCompanion(this.FlutterError);
                throw null;
            }
            StepTransferenceSummaryFragment$retryClickListener$2$1 stepTransferenceSummaryFragment$retryClickListener$2$1ColorUtilsCompanion = StepTransferenceSummaryFragment.ColorUtilsCompanion(this.FlutterError);
            int i3 = ColorUtilsCompanion + 23;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return stepTransferenceSummaryFragment$retryClickListener$2$1ColorUtilsCompanion;
        }
    });

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private FragmentStepTransferenceSummaryBinding IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate ColorUtilsCompanion;
    private final FragmentViewModelDelegate IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtils(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i;
        int i9 = (~(i7 | i8 | (~i5))) | (~(i4 | i | i5));
        int i10 = (~(i8 | i5)) | (~(i8 | i4));
        int i11 = (~(i5 | i)) | i4;
        int i12 = i4 + i + i2 + (1661237432 * i3) + (961048624 * i6);
        int i13 = i12 * i12;
        int i14 = ((119520104 * i4) - 281083904) + ((-1329838950) * i) + (i9 * 724679527) + (724679527 * i10) + ((-724679527) * i11) + ((-605159424) * i2) + ((-1559232512) * i3) + (1553989632 * i6) + (2020540416 * i13);
        int i15 = (i4 * (-2040814728)) + 92927091 + (i * (-2040813538)) + (i9 * (-595)) + (i10 * (-595)) + (i11 * 595) + (i2 * (-2040814133)) + (i3 * (-1614655000)) + (i6 * 500164112) + (i13 * 184877056);
        int i16 = i14 + (i15 * i15 * 1800994816);
        if (i16 != 1) {
            return i16 != 2 ? ColorUtilsCompanion(objArr) : ColorUtils(objArr);
        }
        StepTransferenceSummaryFragment stepTransferenceSummaryFragment = (StepTransferenceSummaryFragment) objArr[0];
        int i17 = 2 % 2;
        int i18 = WakelockPlusApi + 7;
        ToggleMessage = i18 % 128;
        int i19 = i18 % 2;
        stepTransferenceSummaryFragment.IsEnabledMessage = null;
        super.onDestroyView();
        int i20 = ToggleMessage + 75;
        WakelockPlusApi = i20 % 128;
        int i21 = i20 % 2;
        return null;
    }

    public StepTransferenceSummaryFragment() {
        final StepTransferenceSummaryFragment stepTransferenceSummaryFragment = this;
        this.IsEnabledMessageCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(StepTransferenceSummaryViewModel.class), stepTransferenceSummaryFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFragment$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 51;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = stepTransferenceSummaryFragment.getFactory();
                int i4 = IsEnabledMessageCompanion + 43;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 51;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    IsEnabledMessageCompanion();
                    throw null;
                }
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i3 = IsEnabledMessageCompanion + 15;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                return daggerViewModelFactoryIsEnabledMessageCompanion;
            }
        });
        this.ColorUtilsCompanion = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(TransferenceUsingAgencyAndAccountViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 123;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryColorUtils = ColorUtils();
                int i4 = ColorUtilsCompanion + 13;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 84 / 0;
                }
                return factoryColorUtils;
            }

            private ViewModelProvider.Factory ColorUtils() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 83;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return stepTransferenceSummaryFragment.requireBaseActivity().getVmFactory();
                }
                int i3 = 39 / 0;
                return stepTransferenceSummaryFragment.requireBaseActivity().getVmFactory();
            }
        });
    }

    public static final /* synthetic */ StepTransferenceSummaryViewModel IsEnabledMessage(StepTransferenceSummaryFragment stepTransferenceSummaryFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 33;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        StepTransferenceSummaryViewModel stepTransferenceSummaryViewModelIsEnabledMessage = stepTransferenceSummaryFragment.IsEnabledMessage();
        if (i3 == 0) {
            int i4 = 15 / 0;
        }
        return stepTransferenceSummaryViewModelIsEnabledMessage;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StepTransferenceSummaryFragment stepTransferenceSummaryFragment = (StepTransferenceSummaryFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 93;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNull(stepTransferenceSummaryFragment.IsEnabledMessage);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FragmentStepTransferenceSummaryBinding fragmentStepTransferenceSummaryBinding = stepTransferenceSummaryFragment.IsEnabledMessage;
        Intrinsics.checkNotNull(fragmentStepTransferenceSummaryBinding);
        int i3 = WakelockPlusApi + 125;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return fragmentStepTransferenceSummaryBinding;
    }

    static {
        int i = ToggleMessageCompanion + 5;
        Messages_gKt = i % 128;
        if (i % 2 != 0) {
            int i2 = 76 / 0;
        }
    }

    private final StepTransferenceSummaryViewModel IsEnabledMessage() {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        StepTransferenceSummaryFragment stepTransferenceSummaryFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 51;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            fragmentViewModelDelegate = this.IsEnabledMessageCompanion;
            stepTransferenceSummaryFragment = this;
            kProperty = ColorUtils[0];
        } else {
            fragmentViewModelDelegate = this.IsEnabledMessageCompanion;
            stepTransferenceSummaryFragment = this;
            kProperty = ColorUtils[0];
        }
        return (StepTransferenceSummaryViewModel) fragmentViewModelDelegate.FlutterError(stepTransferenceSummaryFragment, kProperty);
    }

    private final TransferenceUsingAgencyAndAccountViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModel = (TransferenceUsingAgencyAndAccountViewModel) this.ColorUtilsCompanion.IsEnabledMessage(this, ColorUtils[1]);
        int i4 = ToggleMessage + 41;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return transferenceUsingAgencyAndAccountViewModel;
    }

    private final StepTransferenceSummaryFragment$retryClickListener$2$1 FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        StepTransferenceSummaryFragment$retryClickListener$2$1 stepTransferenceSummaryFragment$retryClickListener$2$1 = (StepTransferenceSummaryFragment$retryClickListener$2$1) this.ColorUtils.getValue();
        int i4 = WakelockPlusApi + 119;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return stepTransferenceSummaryFragment$retryClickListener$2$1;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFragment$retryClickListener$2$1] */
    private static final StepTransferenceSummaryFragment$retryClickListener$2$1 ColorUtils(final StepTransferenceSummaryFragment stepTransferenceSummaryFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stepTransferenceSummaryFragment, "");
        ?? r1 = new SomaXpErrorView.RetryClickListener() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFragment$retryClickListener$2$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // br.com.xpinc.mobile.soma.error.SomaXpErrorView.RetryClickListener
            public final void IsEnabledMessageCompanion() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 31;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StepTransferenceSummaryFragment.IsEnabledMessage(this.FlutterError).ColorUtilsCompanion(StepTransferenceSummaryIntent.RetryClicked.INSTANCE);
                int i5 = IsEnabledMessage + 95;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        int i2 = WakelockPlusApi + 51;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return r1;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            super.onCreate(p0);
            getLifecycle().addObserver(IsEnabledMessage());
            int i3 = 19 / 0;
        } else {
            super.onCreate(p0);
            getLifecycle().addObserver(IsEnabledMessage());
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StepTransferenceSummaryFragment stepTransferenceSummaryFragment = (StepTransferenceSummaryFragment) objArr[0];
        LayoutInflater layoutInflater = (LayoutInflater) objArr[1];
        ViewGroup viewGroup = (ViewGroup) objArr[2];
        int i = 2 % 2;
        int i2 = ToggleMessage + 93;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(layoutInflater, "");
        FragmentStepTransferenceSummaryBinding fragmentStepTransferenceSummaryBinding = (FragmentStepTransferenceSummaryBinding) DataBindingUtil.inflate(layoutInflater, R.layout.ColorUtils, viewGroup, false);
        fragmentStepTransferenceSummaryBinding.ColorUtilsCompanion(stepTransferenceSummaryFragment.IsEnabledMessageCompanion());
        fragmentStepTransferenceSummaryBinding.FlutterError(stepTransferenceSummaryFragment.IsEnabledMessage());
        fragmentStepTransferenceSummaryBinding.setLifecycleOwner(stepTransferenceSummaryFragment.getViewLifecycleOwner());
        stepTransferenceSummaryFragment.IsEnabledMessage = fragmentStepTransferenceSummaryBinding;
        stepTransferenceSummaryFragment.Messages_gKt();
        stepTransferenceSummaryFragment.ColorUtils();
        View root = ((FragmentStepTransferenceSummaryBinding) ColorUtils(-1975645021, fp.AnonymousClass4.ColorUtils(), new Object[]{stepTransferenceSummaryFragment}, fp.AnonymousClass4.ColorUtils(), 1975645023, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils())).getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        int i4 = WakelockPlusApi + 21;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        ToggleMessage();
        int i4 = ToggleMessage + 1;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        IsEnabledMessage().ToggleMessage().observe(getViewLifecycleOwner(), new StepTransferenceSummaryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFragment$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 11;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    StepTransferenceSummaryFragment.FlutterError(this.ColorUtilsCompanion);
                    throw null;
                }
                Unit unitFlutterError = StepTransferenceSummaryFragment.FlutterError(this.ColorUtilsCompanion);
                int i4 = FlutterError + 93;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        }));
        int i2 = ToggleMessage + 53;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ToggleMessageCompanion(StepTransferenceSummaryFragment stepTransferenceSummaryFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 101;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepTransferenceSummaryFragment, "");
        stepTransferenceSummaryFragment.IsEnabledMessageCompanion().WakelockPlusApiCodec();
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 79;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 50 / 0;
        }
        return unit;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        FragmentStepTransferenceSummaryBinding fragmentStepTransferenceSummaryBinding = (FragmentStepTransferenceSummaryBinding) ColorUtils(-1975645021, fp.AnonymousClass4.ColorUtils(), new Object[]{this}, fp.AnonymousClass4.ColorUtils(), 1975645023, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
        fragmentStepTransferenceSummaryBinding.IsEnabledMessageCompanion.setRetryClickListener(FlutterError());
        fragmentStepTransferenceSummaryBinding.ToggleMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFragment$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 99;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    StepTransferenceSummaryFragment.IsEnabledMessageCompanion(this.FlutterError, view);
                    throw null;
                }
                StepTransferenceSummaryFragment.IsEnabledMessageCompanion(this.FlutterError, view);
                int i4 = ColorUtils + 107;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        int i2 = WakelockPlusApi + 25;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessageCompanion(StepTransferenceSummaryFragment stepTransferenceSummaryFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stepTransferenceSummaryFragment, "");
            stepTransferenceSummaryFragment.IsEnabledMessage().ColorUtilsCompanion(StepTransferenceSummaryIntent.ContinueToAuthClicked.INSTANCE);
            int i3 = 35 / 0;
        } else {
            Intrinsics.checkNotNullParameter(stepTransferenceSummaryFragment, "");
            stepTransferenceSummaryFragment.IsEnabledMessage().ColorUtilsCompanion(StepTransferenceSummaryIntent.ContinueToAuthClicked.INSTANCE);
        }
        int i4 = WakelockPlusApi + 9;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        SomaEditText somaEditText = ((FragmentStepTransferenceSummaryBinding) ColorUtils(-1975645021, fp.AnonymousClass4.ColorUtils(), new Object[]{this}, fp.AnonymousClass4.ColorUtils(), 1975645023, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils())).ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaEditText, "");
        somaEditText.addTextChangedListener(new TextWatcher() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFragment$setupTextWatchers$$inlined$doOnTextChanged$1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i2 = 2 % 2;
                StepTransferenceSummaryFragment.IsEnabledMessage(this.IsEnabledMessageCompanion).ColorUtilsCompanion(new StepTransferenceSummaryIntent.DescriptionChanged(String.valueOf(p0)));
                int i3 = FlutterError + 79;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 99;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable p0) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 25;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = ToggleMessage + 29;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ColorUtils(365518780, fp.AnonymousClass4.ColorUtils(), new Object[]{this}, fp.AnonymousClass4.ColorUtils(), -365518779, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        return (View) ColorUtils(462294210, fp.AnonymousClass4.ColorUtils(), new Object[]{this, p0, p1, p2}, fp.AnonymousClass4.ColorUtils(), -462294210, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    private static /* synthetic */ void ColorUtilsCompanion(StepTransferenceSummaryFragment stepTransferenceSummaryFragment, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 35;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(stepTransferenceSummaryFragment);
            Callback.onClick_exit();
            int i4 = ToggleMessage + 95;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final FragmentStepTransferenceSummaryBinding ColorUtilsCompanion() {
        return (FragmentStepTransferenceSummaryBinding) ColorUtils(-1975645021, fp.AnonymousClass4.ColorUtils(), new Object[]{this}, fp.AnonymousClass4.ColorUtils(), 1975645023, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    public static /* synthetic */ StepTransferenceSummaryFragment$retryClickListener$2$1 ColorUtilsCompanion(StepTransferenceSummaryFragment stepTransferenceSummaryFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        StepTransferenceSummaryFragment$retryClickListener$2$1 stepTransferenceSummaryFragment$retryClickListener$2$1ColorUtils = ColorUtils(stepTransferenceSummaryFragment);
        if (i3 != 0) {
            int i4 = 54 / 0;
        }
        int i5 = WakelockPlusApi + 59;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return stepTransferenceSummaryFragment$retryClickListener$2$1ColorUtils;
    }

    public static /* synthetic */ Unit FlutterError(StepTransferenceSummaryFragment stepTransferenceSummaryFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ToggleMessageCompanion(stepTransferenceSummaryFragment);
            throw null;
        }
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(stepTransferenceSummaryFragment);
        int i3 = ToggleMessage + 67;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return unitToggleMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(StepTransferenceSummaryFragment stepTransferenceSummaryFragment, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(stepTransferenceSummaryFragment, view);
        int i4 = WakelockPlusApi + 105;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
