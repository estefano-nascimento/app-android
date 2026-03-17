package br.com.xpinc.pix.pix_charge.steps.summary.presentation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.view.ViewModelProvider;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.pix.pix_charge.R;
import br.com.xpinc.pix.pix_charge.databinding.FragmentPixChargeSummaryBinding;
import br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowViewModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0003R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0014\u001a\u00020\u00178C@BX\u0083\u008c\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0012\u0010\u001aR\u001b\u0010\u001d\u001a\u00020\u001b8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/steps/summary/presentation/PixChargeSummaryFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lbr/com/xpinc/pix/pix_charge/databinding/FragmentPixChargeSummaryBinding;", "ColorUtils", "Lbr/com/xpinc/pix/pix_charge/databinding/FragmentPixChargeSummaryBinding;", "IsEnabledMessage", "()Lbr/com/xpinc/pix/pix_charge/databinding/FragmentPixChargeSummaryBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/pix/pix_charge/steps/summary/presentation/PixChargeSummaryViewModel;", "FlutterError", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xpinc/pix/pix_charge/steps/summary/presentation/PixChargeSummaryViewModel;", "Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModel;", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "ColorUtilsCompanion", "()Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixChargeSummaryFragment extends BaseMvvmFragment {
    private static int ColorUtilsCompanion = 0;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessageCompanion = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(PixChargeSummaryFragment.class, "vm", "getVm()Lbr/com/xpinc/pix/pix_charge/steps/summary/presentation/PixChargeSummaryViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(PixChargeSummaryFragment.class, "activityVm", "getActivityVm()Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModel;", 0))};
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;
    private FragmentPixChargeSummaryBinding ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FragmentViewModelDelegate IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate ColorUtilsCompanion;

    public PixChargeSummaryFragment() {
        final PixChargeSummaryFragment pixChargeSummaryFragment = this;
        this.IsEnabledMessage = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(PixChargeSummaryViewModel.class), pixChargeSummaryFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.pix.pix_charge.steps.summary.presentation.PixChargeSummaryFragment$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 39;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return pixChargeSummaryFragment.getFactory();
                }
                pixChargeSummaryFragment.getFactory();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 115;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return IsEnabledMessageCompanion();
                }
                IsEnabledMessageCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.ColorUtilsCompanion = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(PixChargeFlowViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.pix.pix_charge.steps.summary.presentation.PixChargeSummaryFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 113;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    ColorUtils();
                    throw null;
                }
                ViewModelProvider.Factory factoryColorUtils = ColorUtils();
                int i3 = ColorUtilsCompanion + 99;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 67 / 0;
                }
                return factoryColorUtils;
            }

            private ViewModelProvider.Factory ColorUtils() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 103;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    return pixChargeSummaryFragment.requireBaseActivity().getVmFactory();
                }
                pixChargeSummaryFragment.requireBaseActivity().getVmFactory();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private final FragmentPixChargeSummaryBinding IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 111;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentPixChargeSummaryBinding fragmentPixChargeSummaryBinding = this.ColorUtils;
        Intrinsics.checkNotNull(fragmentPixChargeSummaryBinding);
        int i4 = ToggleMessageCompanion + 51;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return fragmentPixChargeSummaryBinding;
        }
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 63;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    private final PixChargeSummaryViewModel ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 63;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixChargeSummaryViewModel pixChargeSummaryViewModel = (PixChargeSummaryViewModel) this.IsEnabledMessage.FlutterError(this, IsEnabledMessageCompanion[0]);
        int i4 = ToggleMessageCompanion + 21;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pixChargeSummaryViewModel;
    }

    private final PixChargeFlowViewModel ColorUtilsCompanion() {
        ActivityVMFragmentDelegate activityVMFragmentDelegate;
        PixChargeSummaryFragment pixChargeSummaryFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 75;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            activityVMFragmentDelegate = this.ColorUtilsCompanion;
            pixChargeSummaryFragment = this;
            kProperty = IsEnabledMessageCompanion[1];
        } else {
            activityVMFragmentDelegate = this.ColorUtilsCompanion;
            pixChargeSummaryFragment = this;
            kProperty = IsEnabledMessageCompanion[1];
        }
        PixChargeFlowViewModel pixChargeFlowViewModel = (PixChargeFlowViewModel) activityVMFragmentDelegate.IsEnabledMessage(pixChargeSummaryFragment, kProperty);
        int i3 = ToggleMessageCompanion + 61;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return pixChargeFlowViewModel;
        }
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils = (FragmentPixChargeSummaryBinding) DataBindingUtil.inflate(p0, R.layout.ColorUtils, p1, false);
        View root = IsEnabledMessage().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        int i4 = ToggleMessageCompanion + 57;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 11 / 0;
        }
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 119;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        IsEnabledMessage().ColorUtils(ColorUtils());
        IsEnabledMessage().FlutterError(ColorUtilsCompanion());
        IsEnabledMessage().setLifecycleOwner(getViewLifecycleOwner());
        int i4 = WakelockPlusApiCompanion + 29;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 95;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.ColorUtils = null;
        if (i3 != 0) {
            int i4 = 43 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 3;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 84 / 0;
        }
    }
}
