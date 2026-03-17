package br.com.xpinc.finance.digitalaccount.biometry.presentation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.view.LifecycleOwner;
import androidx.view.LifecycleOwnerKt;
import androidx.view.ViewModelProvider;
import androidx.view.fragment.FragmentKt;
import br.com.xpinc.finance.digitalaccount.biometry.domain.BiometryRegistrationStatus;
import br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveButtonsVO;
import br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveCommand;
import br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveIntent;
import br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveState;
import br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveVO;
import br.com.xpinc.finance.digitalaccount.databinding.FragmentBiometryRegistrationIncentiveBinding;
import br.com.xpinc.finance.extensions.FinanceDeepLinkExtKt;
import br.com.xpinc.finance.financecomponents.extensions.SomaAlertExtKt;
import br.com.xpinc.finance.loading.presentation.model.FinanceNavigationType;
import br.com.xpinc.financecomponenents.DebounceClickListener;
import br.com.xpinc.financecomponenents.ScreenState;
import br.com.xpinc.financecomponenents.bottomsheet.termbottomsheet.TermBottomSheetDialogFragment;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.soma.toggle.BuildConfig;
import br.com.xpinc.viewbinding.FragmentInflaterViewBindingDelegate;
import br.com.xpinc.viewbinding.FragmentViewBindingDelegateKt;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 &2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u0017\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u0017\u0010\u001dR\u001b\u0010\u0014\u001a\u00020\u001e8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u001f\u001a\u0004\b\u0014\u0010 R\u001b\u0010\u0012\u001a\u00020!8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\"\u001a\u0004\b\u0017\u0010#R\u0018\u0010\u0011\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010%"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/BiometryRegistrationIncentiveFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "ColorUtilsCompanion", "FlutterError", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveState;", "ColorUtils", "(Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveState;)V", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveCommand;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveCommand;)V", "", "(Ljava/lang/String;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType;", "(Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType;)V", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/BiometryRegistrationIncentiveViewModel;", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "()Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/BiometryRegistrationIncentiveViewModel;", "Lbr/com/xpinc/finance/digitalaccount/databinding/FragmentBiometryRegistrationIncentiveBinding;", "Lbr/com/xpinc/viewbinding/FragmentInflaterViewBindingDelegate;", "()Lbr/com/xpinc/finance/digitalaccount/databinding/FragmentBiometryRegistrationIncentiveBinding;", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BiometryRegistrationIncentiveFragment extends BaseMvvmFragment {
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Job ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FragmentInflaterViewBindingDelegate FlutterError = FragmentViewBindingDelegateKt.ColorUtilsCompanion(BiometryRegistrationIncentiveFragment$binding$2.ColorUtils);
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.property1(new PropertyReference1Impl(BiometryRegistrationIncentiveFragment.class, "vm", "getVm()Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/BiometryRegistrationIncentiveViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(BiometryRegistrationIncentiveFragment.class, "binding", "getBinding()Lbr/com/xpinc/finance/digitalaccount/databinding/FragmentBiometryRegistrationIncentiveBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i;
        int i9 = ~(i7 | i8);
        int i10 = i6 | i9;
        int i11 = (~(i7 | i6)) | i9 | (~(i8 | i6));
        int i12 = ~((~i6) | i4 | i);
        int i13 = i4 + i + i3 + ((-2027816600) * i5) + ((-1234684791) * i2);
        int i14 = i13 * i13;
        int i15 = (i4 * (-132237830)) + 1711013888 + ((-132237830) * i) + (i10 * 228444679) + (228444679 * i11) + ((-228444679) * i12) + (96206848 * i3) + (811597824 * i5) + (1100742656 * i2) + (1751056384 * i14);
        int i16 = ((i4 * 572746074) - 905264446) + (i * 572746074) + (i10 * (-489)) + (i11 * (-489)) + (i12 * 489) + (i3 * 572745585) + (i5 * 982511336) + (i2 * (-774025351)) + (i14 * 1257177088);
        int i17 = i15 + (i16 * i16 * 1874919424);
        return i17 != 1 ? i17 != 2 ? i17 != 3 ? ColorUtilsCompanion(objArr) : ColorUtils(objArr) : IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/BiometryRegistrationIncentiveFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public BiometryRegistrationIncentiveFragment() {
        final BiometryRegistrationIncentiveFragment biometryRegistrationIncentiveFragment = this;
        this.ColorUtils = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(BiometryRegistrationIncentiveViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveFragment$special$$inlined$appActivityViewModel$1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 115;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    return ColorUtils();
                }
                ColorUtils();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private ViewModelProvider.Factory ColorUtils() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 111;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    return biometryRegistrationIncentiveFragment.requireBaseActivity().getVmFactory();
                }
                int i3 = 54 / 0;
                return biometryRegistrationIncentiveFragment.requireBaseActivity().getVmFactory();
            }
        });
    }

    public static final /* synthetic */ void ColorUtilsCompanion(BiometryRegistrationIncentiveFragment biometryRegistrationIncentiveFragment, BiometryRegistrationIncentiveState biometryRegistrationIncentiveState) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        biometryRegistrationIncentiveFragment.ColorUtils(biometryRegistrationIncentiveState);
        int i4 = ToggleMessageCompanion + 61;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ BiometryRegistrationIncentiveViewModel IsEnabledMessage(BiometryRegistrationIncentiveFragment biometryRegistrationIncentiveFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModelColorUtils = biometryRegistrationIncentiveFragment.ColorUtils();
        int i4 = ToggleMessageCompanion + 57;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return biometryRegistrationIncentiveViewModelColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(BiometryRegistrationIncentiveFragment biometryRegistrationIncentiveFragment, BiometryRegistrationIncentiveCommand biometryRegistrationIncentiveCommand) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        biometryRegistrationIncentiveFragment.IsEnabledMessage(biometryRegistrationIncentiveCommand);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = WakelockPlusApiCompanion + 111;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    private final BiometryRegistrationIncentiveViewModel ColorUtils() {
        ActivityVMFragmentDelegate activityVMFragmentDelegate;
        BiometryRegistrationIncentiveFragment biometryRegistrationIncentiveFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            activityVMFragmentDelegate = this.ColorUtils;
            biometryRegistrationIncentiveFragment = this;
            kProperty = ColorUtils[0];
        } else {
            activityVMFragmentDelegate = this.ColorUtils;
            biometryRegistrationIncentiveFragment = this;
            kProperty = ColorUtils[0];
        }
        BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel = (BiometryRegistrationIncentiveViewModel) activityVMFragmentDelegate.IsEnabledMessage(biometryRegistrationIncentiveFragment, kProperty);
        int i3 = ColorUtilsCompanion + 123;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return biometryRegistrationIncentiveViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final FragmentBiometryRegistrationIncentiveBinding IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentBiometryRegistrationIncentiveBinding fragmentBiometryRegistrationIncentiveBinding = (FragmentBiometryRegistrationIncentiveBinding) this.FlutterError.IsEnabledMessageCompanion(this, ColorUtils[1]);
        int i4 = ColorUtilsCompanion + 121;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return fragmentBiometryRegistrationIncentiveBinding;
        }
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        View root = IsEnabledMessage().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        int i4 = ColorUtilsCompanion + 97;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return root;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Serializable serializable;
        BiometryRegistrationIncentiveFragment biometryRegistrationIncentiveFragment = (BiometryRegistrationIncentiveFragment) objArr[0];
        View view = (View) objArr[1];
        Bundle bundle = (Bundle) objArr[2];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        super.onViewCreated(view, bundle);
        biometryRegistrationIncentiveFragment.ColorUtilsCompanion();
        biometryRegistrationIncentiveFragment.FlutterError();
        Bundle arguments = biometryRegistrationIncentiveFragment.getArguments();
        Object obj = null;
        if (arguments != null) {
            int i4 = ColorUtilsCompanion + 79;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            serializable = arguments.getSerializable("BIOMETRIC_STATUS_ARGS");
        } else {
            serializable = null;
        }
        BiometryRegistrationStatus biometryRegistrationStatus = serializable instanceof BiometryRegistrationStatus ? (BiometryRegistrationStatus) serializable : null;
        if (biometryRegistrationStatus == null) {
            biometryRegistrationStatus = BiometryRegistrationStatus.ColorUtils;
        }
        biometryRegistrationIncentiveFragment.ColorUtils().ColorUtilsCompanion(new BiometryRegistrationIncentiveIntent.Load(biometryRegistrationStatus));
        int i6 = ColorUtilsCompanion + 23;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021 A[PHI: r1
      0x0021: PHI (r1v5 kotlinx.coroutines.Job) = (r1v4 kotlinx.coroutines.Job), (r1v9 kotlinx.coroutines.Job) binds: [B:8:0x001f, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onDestroyView() {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveFragment.ToggleMessageCompanion
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveFragment.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1a
            super.onDestroyView()
            kotlinx.coroutines.Job r1 = r3.ColorUtilsCompanion
            r2 = 42
            int r2 = r2 / 0
            if (r1 == 0) goto L24
            goto L21
        L1a:
            super.onDestroyView()
            kotlinx.coroutines.Job r1 = r3.ColorUtilsCompanion
            if (r1 == 0) goto L24
        L21:
            kotlinx.coroutines.Job.DefaultImpls.FlutterError(r1)
        L24:
            int r1 = br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveFragment.ToggleMessageCompanion
            int r1 = r1 + 19
            int r2 = r1 % 128
            br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveFragment.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L30
            return
        L30:
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveFragment.onDestroyView():void");
    }

    private static final Unit IsEnabledMessageCompanion(BiometryRegistrationIncentiveFragment biometryRegistrationIncentiveFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(biometryRegistrationIncentiveFragment, "");
        biometryRegistrationIncentiveFragment.ColorUtils().ColorUtilsCompanion(BiometryRegistrationIncentiveIntent.GoToInvestmentAccount.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 41;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ToggleMessageCompanion(BiometryRegistrationIncentiveFragment biometryRegistrationIncentiveFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(biometryRegistrationIncentiveFragment, "");
        biometryRegistrationIncentiveFragment.ColorUtils().ColorUtilsCompanion(BiometryRegistrationIncentiveIntent.Register.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 21;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
        SomaButton somaButton = IsEnabledMessage().FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaButton, "");
        DebounceClickListener.Companion.IsEnabledMessage(somaButton, new Function0() { // from class: br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveFragment$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 93;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Unit unit = (Unit) BiometryRegistrationIncentiveFragment.IsEnabledMessageCompanion(-1474341503, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 1474341503, new Object[]{this.ColorUtilsCompanion}, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
                int i4 = IsEnabledMessageCompanion + 53;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        });
        DebounceClickListener.Companion companion2 = DebounceClickListener.INSTANCE;
        SomaLoadingButton somaLoadingButton = IsEnabledMessage().IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(somaLoadingButton, "");
        DebounceClickListener.Companion.IsEnabledMessage(somaLoadingButton, new Function0() { // from class: br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 111;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    BiometryRegistrationIncentiveFragment.ColorUtilsCompanion(this.FlutterError);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Unit unitColorUtilsCompanion = BiometryRegistrationIncentiveFragment.ColorUtilsCompanion(this.FlutterError);
                int i4 = ColorUtilsCompanion + 121;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtilsCompanion;
            }
        });
        DebounceClickListener.Companion companion3 = DebounceClickListener.INSTANCE;
        LinkText linkText = IsEnabledMessage().ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(linkText, "");
        DebounceClickListener.Companion.IsEnabledMessage(linkText, new Function0() { // from class: br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveFragment$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 81;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = BiometryRegistrationIncentiveFragment.FlutterError(this.IsEnabledMessageCompanion);
                int i5 = FlutterError + 21;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitFlutterError;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 69;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        BiometryRegistrationIncentiveFragment biometryRegistrationIncentiveFragment = (BiometryRegistrationIncentiveFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(biometryRegistrationIncentiveFragment, "");
        biometryRegistrationIncentiveFragment.ColorUtils().ColorUtilsCompanion(BiometryRegistrationIncentiveIntent.OpenTerms.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 95;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "");
        this.ColorUtilsCompanion = BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new BiometryRegistrationIncentiveFragment$setupObservers$1(this, null), 3, null);
        int i2 = ColorUtilsCompanion + 7;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private final void ColorUtils(BiometryRegistrationIncentiveState p0) {
        int i;
        int i2;
        BiometryRegistrationIncentiveButtonsVO buttonsVO;
        BiometryRegistrationIncentiveButtonsVO buttonsVO2;
        BiometryRegistrationIncentiveButtonsVO buttonsVO3;
        BiometryRegistrationIncentiveButtonsVO buttonsVO4;
        int i3 = 2 % 2;
        SomaToolbar somaToolbar = IsEnabledMessage().WakelockPlusApi;
        BiometryRegistrationIncentiveVO vo = p0.getVo();
        String secondaryActionButton = null;
        somaToolbar.setTitle(vo != null ? vo.getNavigationTitle() : null);
        BiometryRegistrationIncentiveVO vo2 = p0.getVo();
        if (vo2 != null) {
            IsEnabledMessage().IsEnabledMessageCompanion.setImageResource(vo2.getIllustrationRes());
        }
        SomaTextView somaTextView = IsEnabledMessage().ToggleMessage;
        BiometryRegistrationIncentiveVO vo3 = p0.getVo();
        somaTextView.setText(vo3 != null ? vo3.getHeading() : null);
        SomaTextView somaTextView2 = IsEnabledMessage().ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        SomaTextView somaTextView3 = somaTextView2;
        BiometryRegistrationIncentiveVO vo4 = p0.getVo();
        int i4 = 0;
        if ((vo4 != null ? vo4.getDescription() : null) != null) {
            int i5 = ToggleMessageCompanion + 123;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            i = 0;
        } else {
            i = 8;
        }
        somaTextView3.setVisibility(i);
        SomaTextView somaTextView4 = IsEnabledMessage().ColorUtils;
        BiometryRegistrationIncentiveVO vo5 = p0.getVo();
        somaTextView4.setText(vo5 != null ? vo5.getDescription() : null);
        SomaLoadingButton somaLoadingButton = IsEnabledMessage().IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(somaLoadingButton, "");
        SomaLoadingButton somaLoadingButton2 = somaLoadingButton;
        BiometryRegistrationIncentiveVO vo6 = p0.getVo();
        if (((vo6 == null || (buttonsVO4 = vo6.getButtonsVO()) == null) ? null : buttonsVO4.getPrimaryActionButton()) != null) {
            int i7 = ColorUtilsCompanion + 11;
            ToggleMessageCompanion = i7 % 128;
            i2 = i7 % 2 == 0 ? 1 : 0;
        } else {
            i2 = 8;
        }
        somaLoadingButton2.setVisibility(i2);
        SomaButton somaButton = IsEnabledMessage().FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaButton, "");
        SomaButton somaButton2 = somaButton;
        BiometryRegistrationIncentiveVO vo7 = p0.getVo();
        somaButton2.setVisibility(((vo7 == null || (buttonsVO3 = vo7.getButtonsVO()) == null) ? null : buttonsVO3.getSecondaryActionButton()) != null ? 0 : 8);
        LinkText linkText = IsEnabledMessage().ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(linkText, "");
        LinkText linkText2 = linkText;
        BiometryRegistrationIncentiveVO vo8 = p0.getVo();
        if (vo8 == null || !vo8.getShowLinkText()) {
            i4 = 8;
        } else {
            int i8 = ColorUtilsCompanion + 53;
            ToggleMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
        }
        linkText2.setVisibility(i4);
        IsEnabledMessage().IsEnabledMessage.setLoading(p0.getShowLoadingButton());
        if (!p0.getShowLoadingButton()) {
            SomaLoadingButton somaLoadingButton3 = IsEnabledMessage().IsEnabledMessage;
            BiometryRegistrationIncentiveVO vo9 = p0.getVo();
            somaLoadingButton3.setText((vo9 == null || (buttonsVO2 = vo9.getButtonsVO()) == null) ? null : buttonsVO2.getPrimaryActionButton());
            SomaButton somaButton3 = IsEnabledMessage().FlutterError;
            BiometryRegistrationIncentiveVO vo10 = p0.getVo();
            if (vo10 != null && (buttonsVO = vo10.getButtonsVO()) != null) {
                int i10 = ColorUtilsCompanion + 117;
                ToggleMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
                secondaryActionButton = buttonsVO.getSecondaryActionButton();
            }
            somaButton3.setText(secondaryActionButton);
        }
        IsEnabledMessage().IsEnabledMessage.setEnabled(!p0.getShowLoadingButton());
        IsEnabledMessage().FlutterError.setEnabled(!p0.getShowLoadingButton());
        IsEnabledMessage().WakelockPlusApiCompanion.setDisplayedChild(p0.getShowLoadingView() ? ScreenState.FlutterError.ordinal() : p0.getShowErrorView() ? ScreenState.IsEnabledMessageCompanion.ordinal() : ScreenState.ColorUtilsCompanion.ordinal());
    }

    private final void IsEnabledMessage(BiometryRegistrationIncentiveCommand p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 23;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if (p0 instanceof BiometryRegistrationIncentiveCommand.NavigateByDeeplink) {
            IsEnabledMessage(((BiometryRegistrationIncentiveCommand.NavigateByDeeplink) p0).getDeeplink());
            return;
        }
        if (p0 instanceof BiometryRegistrationIncentiveCommand.NavigateByFinanceNavigation) {
            IsEnabledMessageCompanion(-479134946, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 479134949, new Object[]{this, ((BiometryRegistrationIncentiveCommand.NavigateByFinanceNavigation) p0).getNavigation()}, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
            return;
        }
        if (p0 instanceof BiometryRegistrationIncentiveCommand.ShowAlert) {
            int i6 = i2 + 9;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            FragmentActivity activity = getActivity();
            if (activity != null) {
                int i8 = ColorUtilsCompanion + 83;
                ToggleMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                SomaAlertExtKt.ColorUtilsCompanion(activity, ((BiometryRegistrationIncentiveCommand.ShowAlert) p0).getSomaAlertVO());
                return;
            }
            return;
        }
        if (!(p0 instanceof BiometryRegistrationIncentiveCommand.ShowTerms)) {
            throw new NoWhenBranchMatchedException();
        }
        int i10 = i4 + 97;
        ToggleMessageCompanion = i10 % 128;
        if (i10 % 2 != 0) {
            IsEnabledMessageCompanion(((BiometryRegistrationIncentiveCommand.ShowTerms) p0).getContent());
            return;
        }
        IsEnabledMessageCompanion(((BiometryRegistrationIncentiveCommand.ShowTerms) p0).getContent());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(FinanceDeepLinkExtKt.ColorUtils(p0));
        if (i3 == 0) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
            DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, contextRequireContext);
        } else {
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "");
            DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, contextRequireContext2);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private final void IsEnabledMessageCompanion(String p0) {
        TermBottomSheetDialogFragment termBottomSheetDialogFragmentIsEnabledMessage;
        FragmentManager childFragmentManager;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            TermBottomSheetDialogFragment.Companion companion = TermBottomSheetDialogFragment.INSTANCE;
            termBottomSheetDialogFragmentIsEnabledMessage = TermBottomSheetDialogFragment.Companion.IsEnabledMessage(p0, null, false);
            childFragmentManager = getChildFragmentManager();
        } else {
            TermBottomSheetDialogFragment.Companion companion2 = TermBottomSheetDialogFragment.INSTANCE;
            termBottomSheetDialogFragmentIsEnabledMessage = TermBottomSheetDialogFragment.Companion.IsEnabledMessage(p0, null, false);
            childFragmentManager = getChildFragmentManager();
        }
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "");
        termBottomSheetDialogFragmentIsEnabledMessage.ColorUtils(childFragmentManager);
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        BiometryRegistrationIncentiveFragment biometryRegistrationIncentiveFragment = (BiometryRegistrationIncentiveFragment) objArr[0];
        FinanceNavigationType financeNavigationType = (FinanceNavigationType) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        try {
            FragmentKt.IsEnabledMessageCompanion(biometryRegistrationIncentiveFragment).IsEnabledMessageCompanion(financeNavigationType.getNavigationId(), null, null);
            int i4 = ToggleMessageCompanion + 49;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return null;
            }
            throw null;
        } catch (Throwable th) {
            biometryRegistrationIncentiveFragment.ColorUtils().ColorUtilsCompanion(new BiometryRegistrationIncentiveIntent.NavigationError(th));
            return null;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        BiometryRegistrationIncentiveFragment biometryRegistrationIncentiveFragment = (BiometryRegistrationIncentiveFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(biometryRegistrationIncentiveFragment);
        int i4 = ToggleMessageCompanion + 109;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(184706854, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -184706853, new Object[]{this, p0, p1}, BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion);
    }

    private static final Unit WakelockPlusApi(BiometryRegistrationIncentiveFragment biometryRegistrationIncentiveFragment) {
        return (Unit) IsEnabledMessageCompanion(1859747158, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -1859747156, new Object[]{biometryRegistrationIncentiveFragment}, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
    }

    private final void IsEnabledMessage(FinanceNavigationType p0) {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(-479134946, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 479134949, new Object[]{this, p0}, BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion);
    }

    public static /* synthetic */ Unit FlutterError(BiometryRegistrationIncentiveFragment biometryRegistrationIncentiveFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[1];
        if (i2 % 2 == 0) {
            objArr[0] = biometryRegistrationIncentiveFragment;
            int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
            throw null;
        }
        objArr[0] = biometryRegistrationIncentiveFragment;
        int iColorUtilsCompanion2 = BuildConfig.ColorUtilsCompanion();
        Unit unit = (Unit) IsEnabledMessageCompanion(1859747158, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -1859747156, objArr, BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion2);
        int i3 = ColorUtilsCompanion + 71;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(BiometryRegistrationIncentiveFragment biometryRegistrationIncentiveFragment) {
        return (Unit) IsEnabledMessageCompanion(-1474341503, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 1474341503, new Object[]{biometryRegistrationIncentiveFragment}, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(BiometryRegistrationIncentiveFragment biometryRegistrationIncentiveFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(biometryRegistrationIncentiveFragment);
        int i4 = ColorUtilsCompanion + 11;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitToggleMessageCompanion;
    }
}
