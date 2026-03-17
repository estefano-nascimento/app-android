package br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
import androidx.fragment.app.FragmentActivity;
import androidx.view.MutableLiveData;
import androidx.view.ViewModelProvider;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.acquisition.analytics.domain.AcquisitionAnalyticsExtensionsKt;
import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventVO;
import br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics;
import br.com.xpinc.acquisition.base.error.exception.AcquisitionUnauthorizedThrowable;
import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.base.model.events.AcquisitionEvent;
import br.com.xpinc.acquisition.base.model.order.AcquisitionOrderEvent;
import br.com.xpinc.acquisition.checkout.fixedincome.databinding.FixedIncomeConfirmationFragmentBinding;
import br.com.xpinc.acquisition.checkout.fixedincome.databinding.FixedIncomeConfirmationFragmentContentBinding;
import br.com.xpinc.acquisition.checkout.fixedincome.main.presentation.FixedIncomeMainViewModel;
import br.com.xpinc.acquisition.commons.layout.AcquisitionState;
import br.com.xpinc.acquisition.commons.layout.AcquisitionUIState;
import br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueView;
import br.com.xpinc.acquisition.components.titlevalue.model.AcquisitionTitleValueVO;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import com.xpinc.soma.alerts.SomaAlert;
import javax.inject.Inject;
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

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ;2\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0003J!\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00120\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u0016J\u000f\u0010\u001b\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u001d\u0010\u001e\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00130\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020 H\u0002¢\u0006\u0004\b\u001c\u0010!J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\"H\u0002¢\u0006\u0004\b\u0018\u0010#J\u001d\u0010\u001e\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00140$H\u0002¢\u0006\u0004\b\u001e\u0010%R\u0018\u0010\u0018\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001b\u0010\u001e\u001a\u00020)8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010*\u001a\u0004\b'\u0010+R\u001b\u0010/\u001a\u00020,8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010-\u001a\u0004\b\u001e\u0010.R\u001b\u0010'\u001a\u0002008CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u00101\u001a\u0004\b/\u00102R\"\u00104\u001a\u0002038\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b/\u0010:"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/presentation/FixedIncomeConfirmationFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "WakelockPlusApi", "Lbr/com/xpinc/mobile/commons/livedata/SafeObserver;", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;", "Messages_gKt", "()Lbr/com/xpinc/mobile/commons/livedata/SafeObserver;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderEvent;", "WakelockPlusApiCompanion", "onDestroyView", "ColorUtilsCompanion", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Success;", "FlutterError", "(Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Success;)V", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$ScreenView;", "(Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$ScreenView;)V", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)V", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Error;", "(Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Error;)V", "Lbr/com/xpinc/acquisition/checkout/fixedincome/databinding/FixedIncomeConfirmationFragmentBinding;", "ColorUtils", "Lbr/com/xpinc/acquisition/checkout/fixedincome/databinding/FixedIncomeConfirmationFragmentBinding;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/presentation/FixedIncomeConfirmationViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/presentation/FixedIncomeConfirmationViewModel;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/FixedIncomeMainViewModel;", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "()Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/FixedIncomeMainViewModel;", "IsEnabledMessage", "", "Lkotlin/Lazy;", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "analytics", "Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "getAnalytics", "()Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "setAnalytics", "(Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;)V", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeConfirmationFragment extends BaseMvvmFragment {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.property1(new PropertyReference1Impl(FixedIncomeConfirmationFragment.class, "confirmationViewModel", "getConfirmationViewModel()Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/presentation/FixedIncomeConfirmationViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(FixedIncomeConfirmationFragment.class, "sharedViewModel", "getSharedViewModel()Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/FixedIncomeMainViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private FixedIncomeConfirmationFragmentBinding IsEnabledMessageCompanion;
    private final FragmentViewModelDelegate FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private AcquisitionAnalyticsEventVO ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationFragment$$ExternalSyntheticLambda3
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 37;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                FixedIncomeConfirmationFragment.ColorUtilsCompanion(this.ColorUtils);
                throw null;
            }
            String strColorUtilsCompanion = FixedIncomeConfirmationFragment.ColorUtilsCompanion(this.ColorUtils);
            int i3 = ColorUtilsCompanion + 5;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return strColorUtilsCompanion;
        }
    });

    @Inject
    public IAcquisitionAnalytics analytics;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~(i6 | i5);
        int i8 = ~(i5 | i2);
        int i9 = i7 | i8;
        int i10 = ~i6;
        int i11 = ~i5;
        int i12 = (~(i10 | i2)) | (~(i10 | i11)) | (~(i11 | i2));
        int i13 = ~i2;
        int i14 = i12 | (~(i13 | i6 | i5));
        int i15 = (~(i13 | i11)) | i6 | i8;
        int i16 = i6 + i5 + i4 + (1962400304 * i) + (1167700406 * i3);
        int i17 = i16 * i16;
        int i18 = ((i6 * (-1019457937)) - 559939584) + ((-1019457937) * i5) + (2001489518 * i9) + (i14 * (-2001489518)) + ((-2001489518) * i15) + (1274019840 * i4) + ((-1660944384) * i) + ((-325058560) * i3) + (867827712 * i17);
        int i19 = ((i6 * (-1629562239)) - 1134582380) + (i5 * (-1629562239)) + (i9 * (-910)) + (i14 * 910) + (i15 * 910) + (i4 * (-1629561329)) + (i * (-1621399344)) + (i3 * (-873382486)) + (i17 * 1407582208);
        int i20 = i18 + (i19 * i19 * (-1895432192));
        return i20 != 1 ? i20 != 2 ? i20 != 3 ? i20 != 4 ? FlutterError(objArr) : ColorUtils(objArr) : IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr);
    }

    public FixedIncomeConfirmationFragment() {
        final FixedIncomeConfirmationFragment fixedIncomeConfirmationFragment = this;
        this.FlutterError = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(FixedIncomeConfirmationViewModel.class), fixedIncomeConfirmationFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationFragment$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = FlutterError + 51;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = fixedIncomeConfirmationFragment.getFactory();
                int i4 = ColorUtils + 45;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return factory;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 57;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i4 = FlutterError + 23;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return daggerViewModelFactoryColorUtilsCompanion;
                }
                throw null;
            }
        });
        this.IsEnabledMessage = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(FixedIncomeMainViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory factoryIsEnabledMessage;
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 37;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    factoryIsEnabledMessage = IsEnabledMessage();
                    int i3 = 27 / 0;
                } else {
                    factoryIsEnabledMessage = IsEnabledMessage();
                }
                int i4 = FlutterError + 101;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return factoryIsEnabledMessage;
            }

            private ViewModelProvider.Factory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = FlutterError + 117;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return fixedIncomeConfirmationFragment.requireBaseActivity().getVmFactory();
                }
                fixedIncomeConfirmationFragment.requireBaseActivity().getVmFactory();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    public static final /* synthetic */ FixedIncomeMainViewModel FlutterError(FixedIncomeConfirmationFragment fixedIncomeConfirmationFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 17;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeMainViewModel fixedIncomeMainViewModelFlutterError = fixedIncomeConfirmationFragment.FlutterError();
        int i4 = WakelockPlusApi + 35;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return fixedIncomeMainViewModelFlutterError;
    }

    static {
        int i = ToggleMessageCompanion + 51;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private final FixedIncomeConfirmationViewModel ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModel = (FixedIncomeConfirmationViewModel) this.FlutterError.FlutterError(this, ColorUtilsCompanion[0]);
        int i4 = ToggleMessage + 113;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return fixedIncomeConfirmationViewModel;
    }

    private final FixedIncomeMainViewModel FlutterError() {
        ActivityVMFragmentDelegate activityVMFragmentDelegate;
        FixedIncomeConfirmationFragment fixedIncomeConfirmationFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            activityVMFragmentDelegate = this.IsEnabledMessage;
            fixedIncomeConfirmationFragment = this;
            kProperty = ColorUtilsCompanion[1];
        } else {
            activityVMFragmentDelegate = this.IsEnabledMessage;
            fixedIncomeConfirmationFragment = this;
            kProperty = ColorUtilsCompanion[1];
        }
        FixedIncomeMainViewModel fixedIncomeMainViewModel = (FixedIncomeMainViewModel) activityVMFragmentDelegate.IsEnabledMessage(fixedIncomeConfirmationFragment, kProperty);
        int i3 = ToggleMessage + 31;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return fixedIncomeMainViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final String ColorUtils(FixedIncomeConfirmationFragment fixedIncomeConfirmationFragment) {
        String string;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeConfirmationFragment, "");
        Bundle arguments = fixedIncomeConfirmationFragment.getArguments();
        if (arguments != null) {
            int i2 = WakelockPlusApi + 101;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            string = arguments.getString("URL_PATH_EXTRA");
            if (i3 == 0) {
                int i4 = 34 / 0;
            }
            int i5 = ToggleMessage + 117;
            WakelockPlusApi = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 5 % 5;
            }
        } else {
            string = null;
        }
        if (string != null) {
            return string;
        }
        int i7 = WakelockPlusApi + 23;
        ToggleMessage = i7 % 128;
        int i8 = i7 % 2;
        return "";
    }

    private final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 81;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (String) this.ColorUtils.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final IAcquisitionAnalytics getAnalytics() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 27;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        IAcquisitionAnalytics iAcquisitionAnalytics = this.analytics;
        Object obj = null;
        if (iAcquisitionAnalytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 75;
        int i6 = i5 % 128;
        ToggleMessage = i6;
        int i7 = i5 % 2;
        int i8 = i6 + 103;
        WakelockPlusApi = i8 % 128;
        if (i8 % 2 == 0) {
            return iAcquisitionAnalytics;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        ViewFlipper viewFlipperColorUtilsCompanion;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FixedIncomeConfirmationFragmentBinding fixedIncomeConfirmationFragmentBindingFlutterError = FixedIncomeConfirmationFragmentBinding.FlutterError(p0);
        this.IsEnabledMessageCompanion = fixedIncomeConfirmationFragmentBindingFlutterError;
        if (fixedIncomeConfirmationFragmentBindingFlutterError != null) {
            int i2 = ToggleMessage + 73;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            viewFlipperColorUtilsCompanion = fixedIncomeConfirmationFragmentBindingFlutterError.ColorUtilsCompanion();
        } else {
            int i4 = WakelockPlusApi + 97;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            viewFlipperColorUtilsCompanion = null;
        }
        return viewFlipperColorUtilsCompanion;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        WakelockPlusApi();
        int i4 = ToggleMessage + 119;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 119;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils().FlutterError().observe(getViewLifecycleOwner(), Messages_gKt());
        ColorUtils().IsEnabledMessage().observe(getViewLifecycleOwner(), IsEnabledMessageCompanion());
        FlutterError().FlutterError().observe(getViewLifecycleOwner(), WakelockPlusApiCompanion());
        int i4 = ToggleMessage + 87;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private final SafeObserver<AcquisitionState<AcquisitionScreenVO, AcquisitionErrorVO>> Messages_gKt() {
        int i = 2 % 2;
        SafeObserver<AcquisitionState<AcquisitionScreenVO, AcquisitionErrorVO>> safeObserver = new SafeObserver<>(new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationFragment$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 29;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = FixedIncomeConfirmationFragment.IsEnabledMessageCompanion(this.ColorUtils, (AcquisitionState) obj);
                if (i4 == 0) {
                    int i5 = 50 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        });
        int i2 = WakelockPlusApi + 33;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 15 / 0;
        }
        return safeObserver;
    }

    private static final Unit ColorUtils(FixedIncomeConfirmationFragment fixedIncomeConfirmationFragment, AcquisitionState acquisitionState) {
        ViewFlipper viewFlipper;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeConfirmationFragment, "");
        Intrinsics.checkNotNullParameter(acquisitionState, "");
        FixedIncomeConfirmationFragmentBinding fixedIncomeConfirmationFragmentBinding = fixedIncomeConfirmationFragment.IsEnabledMessageCompanion;
        Object obj = null;
        if (fixedIncomeConfirmationFragmentBinding != null) {
            int i2 = WakelockPlusApi + 89;
            ToggleMessage = i2 % 128;
            if (i2 % 2 == 0) {
                ViewFlipper viewFlipper2 = fixedIncomeConfirmationFragmentBinding.ColorUtilsCompanion;
                obj.hashCode();
                throw null;
            }
            ViewFlipper viewFlipper3 = fixedIncomeConfirmationFragmentBinding.ColorUtilsCompanion;
            if (viewFlipper3 != null) {
                viewFlipper3.setDisplayedChild(acquisitionState.IsEnabledMessageCompanion());
            }
        }
        if (acquisitionState instanceof AcquisitionState.Success) {
            int i3 = ToggleMessage + 25;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            IsEnabledMessageCompanion(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -821358398, 821358401, new Object[]{fixedIncomeConfirmationFragment, (AcquisitionState.Success) acquisitionState});
        } else if (!(!(acquisitionState instanceof AcquisitionState.Error))) {
            AcquisitionState.Error<AcquisitionErrorVO> error = (AcquisitionState.Error) acquisitionState;
            if (error.ColorUtilsCompanion() instanceof AcquisitionUnauthorizedThrowable) {
                int i5 = ToggleMessage + 81;
                WakelockPlusApi = i5 % 128;
                if (i5 % 2 != 0) {
                    FixedIncomeConfirmationFragmentBinding fixedIncomeConfirmationFragmentBinding2 = fixedIncomeConfirmationFragment.IsEnabledMessageCompanion;
                    obj.hashCode();
                    throw null;
                }
                FixedIncomeConfirmationFragmentBinding fixedIncomeConfirmationFragmentBinding3 = fixedIncomeConfirmationFragment.IsEnabledMessageCompanion;
                if (fixedIncomeConfirmationFragmentBinding3 != null && (viewFlipper = fixedIncomeConfirmationFragmentBinding3.ColorUtilsCompanion) != null) {
                    int i6 = ToggleMessage + 9;
                    WakelockPlusApi = i6 % 128;
                    if (i6 % 2 != 0) {
                        viewFlipper.setDisplayedChild(AcquisitionUIState.IsEnabledMessage.FlutterError());
                        obj.hashCode();
                        throw null;
                    }
                    viewFlipper.setDisplayedChild(AcquisitionUIState.IsEnabledMessage.FlutterError());
                }
            } else {
                fixedIncomeConfirmationFragment.FlutterError(error);
            }
        } else if (acquisitionState instanceof AcquisitionState.NotAuthorized) {
            fixedIncomeConfirmationFragment.ColorUtilsCompanion();
        }
        return Unit.INSTANCE;
    }

    private final SafeObserver<AcquisitionEvent> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        SafeObserver<AcquisitionEvent> safeObserver = new SafeObserver<>(new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationFragment$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 115;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                FixedIncomeConfirmationFragment fixedIncomeConfirmationFragment = this.ColorUtils;
                AcquisitionEvent acquisitionEvent = (AcquisitionEvent) obj;
                if (i4 == 0) {
                    return FixedIncomeConfirmationFragment.ColorUtilsCompanion(fixedIncomeConfirmationFragment, acquisitionEvent);
                }
                FixedIncomeConfirmationFragment.ColorUtilsCompanion(fixedIncomeConfirmationFragment, acquisitionEvent);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ToggleMessage + 45;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return safeObserver;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        FixedIncomeConfirmationFragment fixedIncomeConfirmationFragment = (FixedIncomeConfirmationFragment) objArr[0];
        AcquisitionEvent acquisitionEvent = (AcquisitionEvent) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(fixedIncomeConfirmationFragment, "");
            Intrinsics.checkNotNullParameter(acquisitionEvent, "");
            boolean z = acquisitionEvent instanceof AcquisitionEvent.ActionEvent;
            throw null;
        }
        Intrinsics.checkNotNullParameter(fixedIncomeConfirmationFragment, "");
        Intrinsics.checkNotNullParameter(acquisitionEvent, "");
        if (acquisitionEvent instanceof AcquisitionEvent.ActionEvent) {
            fixedIncomeConfirmationFragment.FlutterError().ColorUtils().setValue(((AcquisitionEvent.ActionEvent) acquisitionEvent).getAction());
        } else if (acquisitionEvent instanceof AcquisitionEvent.RequestScreen) {
            fixedIncomeConfirmationFragment.ColorUtils().FlutterError(fixedIncomeConfirmationFragment.IsEnabledMessage());
            int i3 = WakelockPlusApi + 25;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
        } else if (acquisitionEvent instanceof AcquisitionEvent.TryAgainOrder) {
            int i5 = ToggleMessage + 83;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            fixedIncomeConfirmationFragment.ColorUtils().FlutterError(((AcquisitionEvent.TryAgainOrder) acquisitionEvent).getOrderRequest(), fixedIncomeConfirmationFragment.FlutterError().ColorUtilsCompanion(), fixedIncomeConfirmationFragment.FlutterError().IsEnabledMessageCompanion());
        } else if (acquisitionEvent instanceof AcquisitionEvent.Analytics.ScreenView) {
            int i7 = ToggleMessage + 51;
            WakelockPlusApi = i7 % 128;
            if (i7 % 2 != 0) {
                fixedIncomeConfirmationFragment.ColorUtilsCompanion((AcquisitionEvent.Analytics.ScreenView) acquisitionEvent);
                int i8 = 18 / 0;
            } else {
                fixedIncomeConfirmationFragment.ColorUtilsCompanion((AcquisitionEvent.Analytics.ScreenView) acquisitionEvent);
            }
        } else {
            if (!(acquisitionEvent instanceof AcquisitionEvent.Analytics.Ecommerce)) {
                return Unit.INSTANCE;
            }
            fixedIncomeConfirmationFragment.IsEnabledMessageCompanion(((AcquisitionEvent.Analytics.Ecommerce) acquisitionEvent).getEvent());
        }
        fixedIncomeConfirmationFragment.ColorUtils().IsEnabledMessage().setValue(AcquisitionEvent.Idle.INSTANCE);
        return Unit.INSTANCE;
    }

    private final SafeObserver<AcquisitionOrderEvent> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        SafeObserver<AcquisitionOrderEvent> safeObserver = new SafeObserver<>(new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationFragment$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 35;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) FixedIncomeConfirmationFragment.IsEnabledMessageCompanion(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 846014093, -846014089, new Object[]{this.FlutterError, (AcquisitionOrderEvent) obj});
                int i5 = ColorUtils + 71;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit;
                }
                throw null;
            }
        });
        int i2 = WakelockPlusApi + 65;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return safeObserver;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        FixedIncomeConfirmationFragment fixedIncomeConfirmationFragment = (FixedIncomeConfirmationFragment) objArr[0];
        AcquisitionOrderEvent acquisitionOrderEvent = (AcquisitionOrderEvent) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeConfirmationFragment, "");
        Intrinsics.checkNotNullParameter(acquisitionOrderEvent, "");
        if (!(acquisitionOrderEvent instanceof AcquisitionOrderEvent.SendOrder)) {
            Unit unit = Unit.INSTANCE;
            int i2 = ToggleMessage + 91;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            return unit;
        }
        int i4 = WakelockPlusApi + 31;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        fixedIncomeConfirmationFragment.ColorUtils().FlutterError(((AcquisitionOrderEvent.SendOrder) acquisitionOrderEvent).getOrderRequest(), fixedIncomeConfirmationFragment.FlutterError().ColorUtilsCompanion(), fixedIncomeConfirmationFragment.FlutterError().IsEnabledMessageCompanion());
        fixedIncomeConfirmationFragment.FlutterError().FlutterError().setValue(AcquisitionOrderEvent.Idle.INSTANCE);
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onDestroyView();
        this.IsEnabledMessageCompanion = null;
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessage + 99;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 16 / 0;
        }
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SomaAlert.Companion companion = SomaAlert.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
        SomaAlert.Companion.IsEnabledMessage(fragmentActivityRequireActivity, null, "Assinatura eletrônica incorreta. Por favor, tente novamente.", SomaAlert.Mode.Type.ColorUtilsCompanion, null, 0L, true, 50).show();
        int i4 = ToggleMessage + 69;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 66 / 0;
        }
    }

    private static final Unit ColorUtils(FixedIncomeConfirmationFragment fixedIncomeConfirmationFragment, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 3;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeConfirmationFragment, "");
        fixedIncomeConfirmationFragment.FlutterError().ColorUtils().setValue(acquisitionActionVO);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 53;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        FixedIncomeConfirmationFragmentContentBinding fixedIncomeConfirmationFragmentContentBinding;
        LinearLayout linearLayout;
        FixedIncomeConfirmationFragmentContentBinding fixedIncomeConfirmationFragmentContentBinding2;
        LinearLayout linearLayout2;
        final FixedIncomeConfirmationFragment fixedIncomeConfirmationFragment = (FixedIncomeConfirmationFragment) objArr[0];
        AcquisitionState.Success success = (AcquisitionState.Success) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        fixedIncomeConfirmationFragment.FlutterError().IsEnabledMessage().setValue(((AcquisitionScreenVO) success.FlutterError()).getHeader());
        fixedIncomeConfirmationFragment.ColorUtilsCompanion = ((AcquisitionScreenVO) success.FlutterError()).getAnalytics().getEcommerce();
        Context context = fixedIncomeConfirmationFragment.getContext();
        if (context == null) {
            return null;
        }
        AcquisitionComponentAdapter acquisitionComponentAdapter = new AcquisitionComponentAdapter(context);
        acquisitionComponentAdapter.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationFragment$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 119;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                FixedIncomeConfirmationFragment fixedIncomeConfirmationFragment2 = this.FlutterError;
                AcquisitionActionVO acquisitionActionVO = (AcquisitionActionVO) obj;
                if (i6 != 0) {
                    return FixedIncomeConfirmationFragment.ColorUtilsCompanion(fixedIncomeConfirmationFragment2, acquisitionActionVO);
                }
                Unit unitColorUtilsCompanion = FixedIncomeConfirmationFragment.ColorUtilsCompanion(fixedIncomeConfirmationFragment2, acquisitionActionVO);
                int i7 = 35 / 0;
                return unitColorUtilsCompanion;
            }
        });
        acquisitionComponentAdapter.FlutterError(new AcquisitionTitleValueView.Listener() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationFragment$onSuccessState$1$1$2
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueView.Listener
            public final void IsEnabledMessageCompanion(AcquisitionTitleValueVO p0) {
                AcquisitionActionVO action;
                int i4 = 2 % 2;
                MutableLiveData<AcquisitionActionVO> mutableLiveDataColorUtils = FixedIncomeConfirmationFragment.FlutterError(this.IsEnabledMessage).ColorUtils();
                if (p0 != null) {
                    int i5 = ColorUtils + 61;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    action = p0.getAction();
                    int i7 = FlutterError + 119;
                    ColorUtils = i7 % 128;
                    int i8 = i7 % 2;
                } else {
                    action = null;
                }
                mutableLiveDataColorUtils.setValue(action);
                int i9 = ColorUtils + 61;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
            }
        });
        for (View view : acquisitionComponentAdapter.IsEnabledMessage(((AcquisitionScreenVO) success.FlutterError()).getComponentsList())) {
            int i4 = WakelockPlusApi + 107;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            FixedIncomeConfirmationFragmentBinding fixedIncomeConfirmationFragmentBinding = fixedIncomeConfirmationFragment.IsEnabledMessageCompanion;
            if (fixedIncomeConfirmationFragmentBinding != null && (fixedIncomeConfirmationFragmentContentBinding2 = fixedIncomeConfirmationFragmentBinding.IsEnabledMessageCompanion) != null && (linearLayout2 = fixedIncomeConfirmationFragmentContentBinding2.FlutterError) != null) {
                linearLayout2.addView(view);
            }
        }
        for (View view2 : acquisitionComponentAdapter.IsEnabledMessage(((AcquisitionScreenVO) success.FlutterError()).getFooterButtons())) {
            FixedIncomeConfirmationFragmentBinding fixedIncomeConfirmationFragmentBinding2 = fixedIncomeConfirmationFragment.IsEnabledMessageCompanion;
            if (fixedIncomeConfirmationFragmentBinding2 != null && (fixedIncomeConfirmationFragmentContentBinding = fixedIncomeConfirmationFragmentBinding2.IsEnabledMessageCompanion) != null && (linearLayout = fixedIncomeConfirmationFragmentContentBinding.IsEnabledMessageCompanion) != null) {
                linearLayout.addView(view2);
            }
        }
        return null;
    }

    private final void ColorUtilsCompanion(AcquisitionEvent.Analytics.ScreenView p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 21;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        getAnalytics().IsEnabledMessage(AcquisitionAnalyticsExtensionsKt.ColorUtils(this, p0.getEvent()));
        int i4 = ToggleMessage + 111;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessageCompanion(AcquisitionAnalyticsEventVO p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 7;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        getAnalytics().IsEnabledMessage(p0);
        int i4 = ToggleMessage + 19;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Unit unit;
        FixedIncomeConfirmationFragment fixedIncomeConfirmationFragment = (FixedIncomeConfirmationFragment) objArr[0];
        AcquisitionActionVO acquisitionActionVO = (AcquisitionActionVO) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 79;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(fixedIncomeConfirmationFragment, "");
            fixedIncomeConfirmationFragment.ColorUtils().ColorUtils(acquisitionActionVO);
            unit = Unit.INSTANCE;
            int i3 = 44 / 0;
        } else {
            Intrinsics.checkNotNullParameter(fixedIncomeConfirmationFragment, "");
            fixedIncomeConfirmationFragment.ColorUtils().ColorUtils(acquisitionActionVO);
            unit = Unit.INSTANCE;
        }
        int i4 = ToggleMessage + 113;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0041 A[PHI: r0
      0x0041: PHI (r0v5 br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO) = 
      (r0v4 br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO)
      (r0v8 br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO)
     binds: [B:12:0x003f, B:9:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void FlutterError(br.com.xpinc.acquisition.commons.layout.AcquisitionState.Error<br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO> r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationFragment.WakelockPlusApi
            r2 = 55
            int r1 = r1 + r2
            int r3 = r1 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationFragment.ToggleMessage = r3
            int r1 = r1 % r0
            br.com.xpinc.acquisition.checkout.fixedincome.databinding.FixedIncomeConfirmationFragmentBinding r1 = r5.IsEnabledMessageCompanion
            if (r1 == 0) goto L49
            br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView r1 = r1.ColorUtils
            if (r1 == 0) goto L49
            int r3 = br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationFragment.WakelockPlusApi
            int r3 = r3 + 23
            int r4 = r3 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationFragment.ToggleMessage = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L32
            br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics r0 = r5.getAnalytics()
            r1.setAnalytics(r0)
            java.lang.Object r0 = r6.IsEnabledMessage()
            br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO r0 = (br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO) r0
            int r2 = r2 / 0
            if (r0 == 0) goto L49
            goto L41
        L32:
            br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics r0 = r5.getAnalytics()
            r1.setAnalytics(r0)
            java.lang.Object r0 = r6.IsEnabledMessage()
            br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO r0 = (br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO) r0
            if (r0 == 0) goto L49
        L41:
            br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationFragment$$ExternalSyntheticLambda0 r2 = new br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationFragment$$ExternalSyntheticLambda0
            r2.<init>()
            r1.IsEnabledMessageCompanion(r0, r2)
        L49:
            java.lang.Throwable r6 = r6.ColorUtilsCompanion()
            if (r6 == 0) goto L5d
            br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics r0 = r5.getAnalytics()
            br.com.xpinc.acquisition.analytics.model.AcquisitionSendErrorEventVO r1 = new br.com.xpinc.acquisition.analytics.model.AcquisitionSendErrorEventVO
            java.lang.String r2 = "ConfirmationScreen"
            r1.<init>(r6, r2)
            r0.ColorUtils(r1)
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationFragment.FlutterError(br.com.xpinc.acquisition.commons.layout.AcquisitionState$Error):void");
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/presentation/FixedIncomeConfirmationFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Unit unit;
        FixedIncomeConfirmationFragment fixedIncomeConfirmationFragment = (FixedIncomeConfirmationFragment) objArr[0];
        AcquisitionOrderEvent acquisitionOrderEvent = (AcquisitionOrderEvent) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            unit = (Unit) IsEnabledMessageCompanion(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 309289579, -309289578, new Object[]{fixedIncomeConfirmationFragment, acquisitionOrderEvent});
            int i3 = 26 / 0;
        } else {
            unit = (Unit) IsEnabledMessageCompanion(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 309289579, -309289578, new Object[]{fixedIncomeConfirmationFragment, acquisitionOrderEvent});
        }
        int i4 = ToggleMessage + 109;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void setAnalytics(IAcquisitionAnalytics iAcquisitionAnalytics) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 97;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iAcquisitionAnalytics, "");
        this.analytics = iAcquisitionAnalytics;
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApi + 75;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void FlutterError(AcquisitionState.Success<AcquisitionScreenVO> p0) {
        IsEnabledMessageCompanion(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -821358398, 821358401, new Object[]{this, p0});
    }

    private static final Unit FlutterError(FixedIncomeConfirmationFragment fixedIncomeConfirmationFragment, AcquisitionOrderEvent acquisitionOrderEvent) {
        return (Unit) IsEnabledMessageCompanion(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 309289579, -309289578, new Object[]{fixedIncomeConfirmationFragment, acquisitionOrderEvent});
    }

    private static final Unit ColorUtils(FixedIncomeConfirmationFragment fixedIncomeConfirmationFragment, AcquisitionEvent acquisitionEvent) {
        return (Unit) IsEnabledMessageCompanion(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -1682421113, 1682421113, new Object[]{fixedIncomeConfirmationFragment, acquisitionEvent});
    }

    private static final Unit IsEnabledMessage(FixedIncomeConfirmationFragment fixedIncomeConfirmationFragment, AcquisitionActionVO acquisitionActionVO) {
        return (Unit) IsEnabledMessageCompanion(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 1626644352, -1626644350, new Object[]{fixedIncomeConfirmationFragment, acquisitionActionVO});
    }

    public static /* synthetic */ Unit FlutterError(FixedIncomeConfirmationFragment fixedIncomeConfirmationFragment, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessageCompanion(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 1626644352, -1626644350, new Object[]{fixedIncomeConfirmationFragment, acquisitionActionVO});
        int i4 = WakelockPlusApi + 13;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(FixedIncomeConfirmationFragment fixedIncomeConfirmationFragment, AcquisitionState acquisitionState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 43;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(fixedIncomeConfirmationFragment, acquisitionState);
        int i4 = WakelockPlusApi + 71;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(FixedIncomeConfirmationFragment fixedIncomeConfirmationFragment, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(fixedIncomeConfirmationFragment, acquisitionActionVO);
        int i4 = WakelockPlusApi + 55;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(FixedIncomeConfirmationFragment fixedIncomeConfirmationFragment, AcquisitionEvent acquisitionEvent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) IsEnabledMessageCompanion(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -1682421113, 1682421113, new Object[]{fixedIncomeConfirmationFragment, acquisitionEvent});
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(FixedIncomeConfirmationFragment fixedIncomeConfirmationFragment, AcquisitionOrderEvent acquisitionOrderEvent) {
        return (Unit) IsEnabledMessageCompanion(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 846014093, -846014089, new Object[]{fixedIncomeConfirmationFragment, acquisitionOrderEvent});
    }

    public static /* synthetic */ String ColorUtilsCompanion(FixedIncomeConfirmationFragment fixedIncomeConfirmationFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = ColorUtils(fixedIncomeConfirmationFragment);
        int i4 = ToggleMessage + 81;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return strColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
