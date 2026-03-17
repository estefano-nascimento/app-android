package br.com.xpinc.finance.loading.presentation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.view.NavArgsLazy;
import androidx.view.ViewModelProvider;
import androidx.view.fragment.FragmentKt;
import br.com.xpinc.finance.digitalaccount.R;
import br.com.xpinc.finance.digitalaccount.biometry.domain.BiometryRegistrationStatus;
import br.com.xpinc.finance.digitalaccount.databinding.FragmentLoadingHomeBinding;
import br.com.xpinc.finance.digitalaccount.flutter.FinanceFlutterHomeFragmentArgs;
import br.com.xpinc.finance.loading.presentation.model.FinanceNavigationType;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0003R\u001b\u0010\u0013\u001a\u00020\u00128CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00178CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u0011\u001a\u00020\u001c8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b\u001b\u0010\u001e"}, d2 = {"Lbr/com/xpinc/finance/loading/presentation/LoadingHomeFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "IsEnabledMessage", "Lbr/com/xpinc/finance/loading/presentation/LoadingHomeViewModel;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "ColorUtilsCompanion", "()Lbr/com/xpinc/finance/loading/presentation/LoadingHomeViewModel;", "Lbr/com/xpinc/finance/digitalaccount/databinding/FragmentLoadingHomeBinding;", "Lbr/com/xpinc/finance/digitalaccount/databinding/FragmentLoadingHomeBinding;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/finance/digitalaccount/databinding/FragmentLoadingHomeBinding;", "FlutterError", "", "Lkotlin/Lazy;", "()Z", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LoadingHomeFragment extends BaseMvvmFragment {
    private static int ColorUtilsCompanion = 0;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private final ActivityVMFragmentDelegate ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private FragmentLoadingHomeBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.loading.presentation.LoadingHomeFragment$$ExternalSyntheticLambda1
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Boolean boolValueOf;
            int i = 2 % 2;
            int i2 = FlutterError + 71;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Object[] objArr = {this.IsEnabledMessage};
                boolValueOf = Boolean.valueOf(((Boolean) LoadingHomeFragment.IsEnabledMessage(554072105, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), objArr, -554072104, CrashlyticsController.AnonymousClass5.IsEnabledMessage())).booleanValue());
                int i3 = 61 / 0;
            } else {
                Object[] objArr2 = {this.IsEnabledMessage};
                boolValueOf = Boolean.valueOf(((Boolean) LoadingHomeFragment.IsEnabledMessage(554072105, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), objArr2, -554072104, CrashlyticsController.AnonymousClass5.IsEnabledMessage())).booleanValue());
            }
            int i4 = ColorUtilsCompanion + 55;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 25 / 0;
            }
            return boolValueOf;
        }
    });
    static final /* synthetic */ KProperty<Object>[] FlutterError = {Reflection.property1(new PropertyReference1Impl(LoadingHomeFragment.class, "vm", "getVm()Lbr/com/xpinc/finance/loading/presentation/LoadingHomeViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = (~((~i3) | i5)) | i;
        int i8 = ~i;
        int i9 = (~(i8 | i5)) | (~(i8 | i3)) | (~(i5 | i3));
        int i10 = (~(i3 | (~i5))) | i8;
        int i11 = i + i5 + i2 + ((-2137991558) * i6) + (111092868 * i4);
        int i12 = i11 * i11;
        int i13 = (((-431794203) * i) - 566755328) + (427185167 * i5) + (i7 * 1717982222) + (1717982222 * i9) + ((-1717982222) * i10) + ((-1290797056) * i2) + ((-1247805440) * i6) + ((-1807745024) * i4) + ((-591921152) * i12);
        int i14 = (i * (-1469267343)) + 1003592187 + (i5 * (-1469268429)) + (i7 * (-362)) + (i9 * (-362)) + (i10 * 362) + (i2 * (-1469268067)) + (i6 * 1951436498) + (i4 * (-746069772)) + (i12 * (-1529348096));
        return i13 + ((i14 * i14) * 1762131968) != 1 ? IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/loading/presentation/LoadingHomeFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public LoadingHomeFragment() {
        final LoadingHomeFragment loadingHomeFragment = this;
        this.ColorUtils = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(LoadingHomeViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.finance.loading.presentation.LoadingHomeFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 35;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    ColorUtilsCompanion();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                ViewModelProvider.Factory factoryColorUtilsCompanion = ColorUtilsCompanion();
                int i3 = IsEnabledMessageCompanion + 15;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                return factoryColorUtilsCompanion;
            }

            private ViewModelProvider.Factory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 43;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = loadingHomeFragment.requireBaseActivity().getVmFactory();
                int i4 = IsEnabledMessageCompanion + 101;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 78 / 0;
                }
                return vmFactory;
            }
        });
    }

    static {
        int i = ToggleMessageCompanion + 41;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    private final LoadingHomeViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        LoadingHomeViewModel loadingHomeViewModel = (LoadingHomeViewModel) this.ColorUtils.IsEnabledMessage(this, FlutterError[0]);
        int i4 = Messages_gKt + 63;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return loadingHomeViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final FragmentLoadingHomeBinding IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FragmentLoadingHomeBinding fragmentLoadingHomeBinding = this.IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(fragmentLoadingHomeBinding);
            return fragmentLoadingHomeBinding;
        }
        FragmentLoadingHomeBinding fragmentLoadingHomeBinding2 = this.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(fragmentLoadingHomeBinding2);
        int i3 = 30 / 0;
        return fragmentLoadingHomeBinding2;
    }

    private final boolean FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zBooleanValue = ((Boolean) this.IsEnabledMessage.getValue()).booleanValue();
        int i4 = ColorUtilsCompanion + 121;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    private static final boolean IsEnabledMessageCompanion(LoadingHomeFragment loadingHomeFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(loadingHomeFragment, "");
        final LoadingHomeFragment loadingHomeFragment2 = loadingHomeFragment;
        boolean zFlutterError = ((FinanceFlutterHomeFragmentArgs) new NavArgsLazy(Reflection.getOrCreateKotlinClass(FinanceFlutterHomeFragmentArgs.class), new Function0<Bundle>() { // from class: br.com.xpinc.finance.loading.presentation.LoadingHomeFragment$hasToToggleToInternationalAccount_delegate$lambda$0$$inlined$navArgs$1
            private static int $IsEnabledMessage = 0;
            private static int $IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Bundle invoke() {
                int i2 = 2 % 2;
                int i3 = $IsEnabledMessage + 17;
                $IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Bundle bundleIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i5 = $IsEnabledMessage + 67;
                $IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return bundleIsEnabledMessageCompanion;
            }

            public final Bundle IsEnabledMessageCompanion() {
                int i2 = 2 % 2;
                int i3 = $IsEnabledMessageCompanion + 25;
                $IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Bundle arguments = loadingHomeFragment2.getArguments();
                if (arguments != null) {
                    int i5 = $IsEnabledMessageCompanion + 77;
                    $IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    return arguments;
                }
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(loadingHomeFragment2);
                sb.append(" has null arguments");
                throw new IllegalStateException(sb.toString());
            }

            {
                super(0);
            }
        }).getValue()).FlutterError();
        int i2 = Messages_gKt + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return zFlutterError;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentLoadingHomeBinding fragmentLoadingHomeBinding = (FragmentLoadingHomeBinding) DataBindingUtil.inflate(p0, R.layout.ColorUtils, p1, false);
        fragmentLoadingHomeBinding.setLifecycleOwner(getViewLifecycleOwner());
        fragmentLoadingHomeBinding.ColorUtils(ColorUtilsCompanion());
        this.IsEnabledMessageCompanion = fragmentLoadingHomeBinding;
        View root = IsEnabledMessageCompanion().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        int i4 = Messages_gKt + 109;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        IsEnabledMessage();
        int i3 = ColorUtilsCompanion + 67;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        this.IsEnabledMessageCompanion = null;
        super.onDestroyView();
        int i4 = Messages_gKt + 59;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        ColorUtilsCompanion().IsEnabledMessageCompanion().observe(getViewLifecycleOwner(), new LoadingHomeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.loading.presentation.LoadingHomeFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 95;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    LoadingHomeFragment.FlutterError(this.FlutterError, (FinanceNavigationType) obj);
                    throw null;
                }
                Unit unitFlutterError = LoadingHomeFragment.FlutterError(this.FlutterError, (FinanceNavigationType) obj);
                int i4 = IsEnabledMessage + 29;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        }));
        int i2 = Messages_gKt + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        LoadingHomeFragment loadingHomeFragment = (LoadingHomeFragment) objArr[0];
        FinanceNavigationType financeNavigationType = (FinanceNavigationType) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(loadingHomeFragment, "");
        try {
            Bundle bundle = new Bundle();
            BiometryRegistrationStatus biometricStatus = financeNavigationType.getBiometricStatus();
            if (biometricStatus != null) {
                int i2 = Messages_gKt + 59;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                bundle.putSerializable("BIOMETRIC_STATUS_ARGS", biometricStatus);
            }
            bundle.putSerializable("hasToToggleToInternationalAccount", Boolean.valueOf(loadingHomeFragment.FlutterError()));
            FragmentKt.IsEnabledMessageCompanion(loadingHomeFragment).IsEnabledMessageCompanion(financeNavigationType.getNavigationId(), bundle, null);
        } catch (Throwable th) {
            loadingHomeFragment.ColorUtilsCompanion().ColorUtilsCompanion(th);
        }
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 23;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        LoadingHomeFragment loadingHomeFragment = (LoadingHomeFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(loadingHomeFragment);
        if (i3 == 0) {
            int i4 = 12 / 0;
        }
        return Boolean.valueOf(zIsEnabledMessageCompanion);
    }

    private static final Unit ColorUtils(LoadingHomeFragment loadingHomeFragment, FinanceNavigationType financeNavigationType) {
        Object[] objArr = {loadingHomeFragment, financeNavigationType};
        return (Unit) IsEnabledMessage(-809404891, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), objArr, 809404891, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
    }

    public static /* synthetic */ Unit FlutterError(LoadingHomeFragment loadingHomeFragment, FinanceNavigationType financeNavigationType) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int iIsEnabledMessage = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
            unit = (Unit) IsEnabledMessage(-809404891, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{loadingHomeFragment, financeNavigationType}, 809404891, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
            int i3 = 9 / 0;
        } else {
            int iIsEnabledMessage2 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
            unit = (Unit) IsEnabledMessage(-809404891, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage2, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{loadingHomeFragment, financeNavigationType}, 809404891, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
        }
        int i4 = Messages_gKt + 113;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ boolean IsEnabledMessage(LoadingHomeFragment loadingHomeFragment) {
        Object[] objArr = {loadingHomeFragment};
        return ((Boolean) IsEnabledMessage(554072105, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), objArr, -554072104, CrashlyticsController.AnonymousClass5.IsEnabledMessage())).booleanValue();
    }
}
