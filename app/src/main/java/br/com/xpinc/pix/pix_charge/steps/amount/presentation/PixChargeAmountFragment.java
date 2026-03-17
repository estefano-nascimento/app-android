package br.com.xpinc.pix.pix_charge.steps.amount.presentation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentActivity;
import androidx.view.LifecycleOwner;
import androidx.view.ViewModelProvider;
import br.com.xpinc.finance.navigations.model.pix.PixChargeScreen;
import br.com.xpinc.financecomponenents.handler.IPixIntentHandler;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.pix.pix_charge.R;
import br.com.xpinc.pix.pix_charge.databinding.FragmentPixChargeAmountBinding;
import br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowViewModel;
import br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowViewModelState;
import com.jakewharton.rxbinding2.widget.RxToolbar$$ExternalSyntheticLambda1;
import com.xpinc.soma.inputtransaction.SomaInputTransaction;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0003R\"\u0010\u0015\u001a\u00020\u00148\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001b8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010#\u001a\u00020 8C@BX\u0083\u008c\u0002¢\u0006\f\n\u0004\b\u0012\u0010!\u001a\u0004\b\u001c\u0010\"R\u001b\u0010\u0011\u001a\u00020$8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010%\u001a\u0004\b#\u0010&R\u0018\u0010\u0012\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010("}, d2 = {"Lbr/com/xpinc/pix/pix_charge/steps/amount/presentation/PixChargeAmountFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "IsEnabledMessageCompanion", "ColorUtils", "onDestroyView", "Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;", "intentHandler", "Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;", "getIntentHandler", "()Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;", "setIntentHandler", "(Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;)V", "Lbr/com/xpinc/pix/pix_charge/databinding/FragmentPixChargeAmountBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/pix/pix_charge/databinding/FragmentPixChargeAmountBinding;", "FlutterError", "()Lbr/com/xpinc/pix/pix_charge/databinding/FragmentPixChargeAmountBinding;", "Lbr/com/xpinc/pix/pix_charge/steps/amount/presentation/PixChargeAmountViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xpinc/pix/pix_charge/steps/amount/presentation/PixChargeAmountViewModel;", "IsEnabledMessage", "Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModel;", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "()Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModel;", "Lbr/com/xpinc/finance/navigations/model/pix/PixChargeScreen$InputValue;", "Lbr/com/xpinc/finance/navigations/model/pix/PixChargeScreen$InputValue;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixChargeAmountFragment extends BaseMvvmFragment {
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(PixChargeAmountFragment.class, "vm", "getVm()Lbr/com/xpinc/pix/pix_charge/steps/amount/presentation/PixChargeAmountViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(PixChargeAmountFragment.class, "activityVm", "getActivityVm()Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModel;", 0))};
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FragmentViewModelDelegate IsEnabledMessage;
    private FragmentPixChargeAmountBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private PixChargeScreen.InputValue ColorUtils;

    @Inject
    public IPixIntentHandler intentHandler;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~(i7 | i6 | i5);
        int i9 = (~((~i5) | i6)) | (~(i6 | i4));
        int i10 = i6 + i4 + i + (32217706 * i3) + (238734613 * i2);
        int i11 = i10 * i10;
        int i12 = ((1127137324 * i6) - 440746823) + (i4 * 1127135646) + (i8 * 839) + (i7 * (-839)) + (i9 * 839) + (1127136485 * i) + (976419026 * i3) + (1106960329 * i2) + (i11 * 279773184);
        if ((((-3446596) * i6) - 528416768) + (677943110 * i4) + (i8 * 1806788795) + ((-1806788795) * i7) + (1806788795 * i9) + ((-1810235392) * i) + ((-154927104) * i3) + ((-131989504) * i2) + ((-1876361216) * i11) + (i12 * i12 * (-1943076864)) != 1) {
            return IsEnabledMessage(objArr);
        }
        PixChargeAmountFragment pixChargeAmountFragment = (PixChargeAmountFragment) objArr[0];
        View view = (View) objArr[1];
        Bundle bundle = (Bundle) objArr[2];
        int i13 = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        super.onViewCreated(view, bundle);
        pixChargeAmountFragment.FlutterError().IsEnabledMessageCompanion(pixChargeAmountFragment.ColorUtilsCompanion());
        pixChargeAmountFragment.FlutterError().FlutterError(pixChargeAmountFragment.IsEnabledMessage());
        pixChargeAmountFragment.FlutterError().setLifecycleOwner(pixChargeAmountFragment.getViewLifecycleOwner());
        SomaInputTransaction.setup$default(pixChargeAmountFragment.FlutterError().ToggleMessageCompanion, new SomaInputTransaction.Options(1, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32766, null), null, 2, null);
        pixChargeAmountFragment.IsEnabledMessageCompanion();
        int i14 = Messages_gKt + 81;
        ToggleMessage = i14 % 128;
        int i15 = i14 % 2;
        return null;
    }

    public PixChargeAmountFragment() {
        final PixChargeAmountFragment pixChargeAmountFragment = this;
        this.IsEnabledMessage = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(PixChargeAmountViewModel.class), pixChargeAmountFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.pix.pix_charge.steps.amount.presentation.PixChargeAmountFragment$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            private DaggerViewModelFactory ColorUtils() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 87;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    return pixChargeAmountFragment.getFactory();
                }
                pixChargeAmountFragment.getFactory();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                DaggerViewModelFactory daggerViewModelFactoryColorUtils;
                int i = 2 % 2;
                int i2 = FlutterError + 105;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    daggerViewModelFactoryColorUtils = ColorUtils();
                    int i3 = 26 / 0;
                } else {
                    daggerViewModelFactoryColorUtils = ColorUtils();
                }
                int i4 = ColorUtilsCompanion + 37;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return daggerViewModelFactoryColorUtils;
                }
                throw null;
            }
        });
        this.IsEnabledMessageCompanion = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(PixChargeFlowViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.pix.pix_charge.steps.amount.presentation.PixChargeAmountFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 105;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryColorUtils = ColorUtils();
                int i4 = ColorUtilsCompanion + 45;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 96 / 0;
                }
                return factoryColorUtils;
            }

            private ViewModelProvider.Factory ColorUtils() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 97;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = pixChargeAmountFragment.requireBaseActivity().getVmFactory();
                int i4 = ColorUtilsCompanion + 95;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return vmFactory;
                }
                throw null;
            }
        });
    }

    public final IPixIntentHandler getIntentHandler() {
        int i = 2 % 2;
        IPixIntentHandler iPixIntentHandler = this.intentHandler;
        if (iPixIntentHandler != null) {
            int i2 = Messages_gKt + 109;
            ToggleMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 75 / 0;
            }
            return iPixIntentHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = Messages_gKt + 43;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private final FragmentPixChargeAmountBinding FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNull(this.ColorUtilsCompanion);
            throw null;
        }
        FragmentPixChargeAmountBinding fragmentPixChargeAmountBinding = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(fragmentPixChargeAmountBinding);
        return fragmentPixChargeAmountBinding;
    }

    static {
        int i = ToggleMessageCompanion + 3;
        WakelockPlusApi = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private final PixChargeAmountViewModel ColorUtilsCompanion() {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        PixChargeAmountFragment pixChargeAmountFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            fragmentViewModelDelegate = this.IsEnabledMessage;
            pixChargeAmountFragment = this;
            kProperty = IsEnabledMessage[0];
        } else {
            fragmentViewModelDelegate = this.IsEnabledMessage;
            pixChargeAmountFragment = this;
            kProperty = IsEnabledMessage[0];
        }
        return (PixChargeAmountViewModel) fragmentViewModelDelegate.FlutterError(pixChargeAmountFragment, kProperty);
    }

    private final PixChargeFlowViewModel IsEnabledMessage() {
        ActivityVMFragmentDelegate activityVMFragmentDelegate;
        PixChargeAmountFragment pixChargeAmountFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ToggleMessage + 111;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            activityVMFragmentDelegate = this.IsEnabledMessageCompanion;
            pixChargeAmountFragment = this;
            kProperty = IsEnabledMessage[0];
        } else {
            activityVMFragmentDelegate = this.IsEnabledMessageCompanion;
            pixChargeAmountFragment = this;
            kProperty = IsEnabledMessage[1];
        }
        PixChargeFlowViewModel pixChargeFlowViewModel = (PixChargeFlowViewModel) activityVMFragmentDelegate.IsEnabledMessage(pixChargeAmountFragment, kProperty);
        int i3 = Messages_gKt + 109;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return pixChargeFlowViewModel;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        FragmentPixChargeAmountBinding fragmentPixChargeAmountBindingFlutterError;
        int i = 2 % 2;
        int i2 = ToggleMessage + 47;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion = (FragmentPixChargeAmountBinding) DataBindingUtil.inflate(p0, R.layout.IsEnabledMessage, p1, true);
            fragmentPixChargeAmountBindingFlutterError = FlutterError();
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion = (FragmentPixChargeAmountBinding) DataBindingUtil.inflate(p0, R.layout.IsEnabledMessage, p1, false);
            fragmentPixChargeAmountBindingFlutterError = FlutterError();
        }
        View root = fragmentPixChargeAmountBindingFlutterError.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 89;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int iColorUtilsCompanion = RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion();
        ColorUtilsCompanion(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), new Object[]{this}, -1702666806, iColorUtilsCompanion, 1702666806);
        int i4 = Messages_gKt + 15;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtils(PixChargeAmountFragment pixChargeAmountFragment, Unit unit) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pixChargeAmountFragment, "");
            Intrinsics.checkNotNullParameter(unit, "");
            pixChargeAmountFragment.getContext();
            throw null;
        }
        Intrinsics.checkNotNullParameter(pixChargeAmountFragment, "");
        Intrinsics.checkNotNullParameter(unit, "");
        Context context = pixChargeAmountFragment.getContext();
        if (context != null) {
            int i3 = ToggleMessage + 103;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            pixChargeAmountFragment.getIntentHandler().IsEnabledMessage(context);
            FragmentActivity activity = pixChargeAmountFragment.getActivity();
            if (activity != null) {
                activity.finish();
                int i5 = Messages_gKt + 115;
                ToggleMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        }
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        SingleLiveEvent<Unit> singleLiveEventFlutterError = ColorUtilsCompanion().FlutterError();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "");
        singleLiveEventFlutterError.observe(viewLifecycleOwner, new PixChargeAmountFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.pix.pix_charge.steps.amount.presentation.PixChargeAmountFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 39;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = PixChargeAmountFragment.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (Unit) obj);
                int i5 = IsEnabledMessage + 41;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        }));
        IsEnabledMessage().IsEnabledMessageCompanion().observe(getViewLifecycleOwner(), new PixChargeAmountFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.pix.pix_charge.steps.amount.presentation.PixChargeAmountFragment$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 1;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = PixChargeAmountFragment.ColorUtilsCompanion(this.ColorUtils, (PixChargeFlowViewModelState) obj);
                int i5 = FlutterError + 87;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        }));
        int i2 = ToggleMessage + 77;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit IsEnabledMessageCompanion(PixChargeAmountFragment pixChargeAmountFragment, PixChargeFlowViewModelState pixChargeFlowViewModelState) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 103;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pixChargeAmountFragment, "");
        if (pixChargeFlowViewModelState instanceof PixChargeFlowViewModelState.OnChargeVOReceived) {
            int i4 = Messages_gKt + 57;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            pixChargeAmountFragment.ColorUtils = ((PixChargeFlowViewModelState.OnChargeVOReceived) pixChargeFlowViewModelState).IsEnabledMessage().getInputValueScreenVO();
            int iColorUtilsCompanion = RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion();
            ColorUtilsCompanion(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), new Object[]{pixChargeAmountFragment}, -1702666806, iColorUtilsCompanion, 1702666806);
        }
        Unit unit = Unit.INSTANCE;
        int i6 = Messages_gKt + 37;
        ToggleMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 14 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        PixChargeAmountFragment pixChargeAmountFragment = (PixChargeAmountFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 7;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            PixChargeScreen.InputValue inputValue = pixChargeAmountFragment.ColorUtils;
            throw null;
        }
        PixChargeScreen.InputValue inputValue2 = pixChargeAmountFragment.ColorUtils;
        if (inputValue2 != null) {
            pixChargeAmountFragment.IsEnabledMessage().FlutterError(inputValue2.getToolbarTitle());
            pixChargeAmountFragment.FlutterError().WakelockPlusApi.setText(inputValue2.getHeader());
            int i3 = Messages_gKt + 7;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.ColorUtilsCompanion = null;
        if (i3 == 0) {
            int i4 = 4 / 0;
        }
    }

    public final void setIntentHandler(IPixIntentHandler iPixIntentHandler) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 113;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iPixIntentHandler, "");
        this.intentHandler = iPixIntentHandler;
        int i4 = Messages_gKt + 115;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int iColorUtilsCompanion = RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion();
        ColorUtilsCompanion(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), new Object[]{this, p0, p1}, -1642154338, iColorUtilsCompanion, 1642154339);
    }

    private final void ColorUtils() {
        int iColorUtilsCompanion = RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion();
        ColorUtilsCompanion(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), new Object[]{this}, -1702666806, iColorUtilsCompanion, 1702666806);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(PixChargeAmountFragment pixChargeAmountFragment, Unit unit) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(pixChargeAmountFragment, unit);
        }
        ColorUtils(pixChargeAmountFragment, unit);
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(PixChargeAmountFragment pixChargeAmountFragment, PixChargeFlowViewModelState pixChargeFlowViewModelState) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(pixChargeAmountFragment, pixChargeFlowViewModelState);
        }
        IsEnabledMessageCompanion(pixChargeAmountFragment, pixChargeFlowViewModelState);
        throw null;
    }
}
