package br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.view.LifecycleOwner;
import androidx.view.MutableLiveData;
import androidx.view.OnBackPressedCallback;
import androidx.view.OnBackPressedDispatcher;
import androidx.view.ViewModelProvider;
import br.com.xpinc.acquisition.analytics.domain.AcquisitionAnalyticsExtensionsKt;
import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventVO;
import br.com.xpinc.acquisition.analytics.model.AcquisitionSendErrorEventVO;
import br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics;
import br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView;
import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.base.model.events.AcquisitionEvent;
import br.com.xpinc.acquisition.base.presentation.AcquisitionBaseStateHandleFragment;
import br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.FixedIncomeCheckoutValidator;
import br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.FixedIncomeInputQuantityValidator;
import br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.FixedIncomeRiskBottomSheetListener;
import br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeBuyCheckoutBinding;
import br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeCheckoutContentBinding;
import br.com.xpinc.acquisition.checkout.fixedincome.main.presentation.FixedIncomeMainViewModel;
import br.com.xpinc.acquisition.checkout.fixedincome.watchers.FixedIncomeQuantityWatcherControl;
import br.com.xpinc.acquisition.commons.layout.AcquisitionState;
import br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionQuantityRoundType;
import br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionCustomWatcherControl;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusBottomSheetVO;
import br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueView;
import br.com.xpinc.acquisition.components.titlevalue.model.AcquisitionTitleValueVO;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import br.com.xpinc.widgets.tabbar.R;
import com.appsamurai.storyly.storylypresenter.cart.sheet.d;
import com.qualtrics.digital.AbstractC0374c;
import java.io.Serializable;
import java.util.Iterator;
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
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 B2\u00020\u0001:\u0001BB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J!\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0003J!\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b0\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u0016J\u001d\u0010 \u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010$J\u001f\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020&2\u0006\u0010\u0007\u001a\u00020'H\u0002¢\u0006\u0004\b\u0018\u0010(J\u001f\u0010#\u001a\u00020\r2\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010)H\u0002¢\u0006\u0004\b#\u0010*J\u000f\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0003R\u001b\u0010%\u001a\u00020+8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010,\u001a\u0004\b-\u0010.R\u001b\u0010#\u001a\u00020/8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u00100\u001a\u0004\b \u00101R\u0018\u0010 \u001a\u0004\u0018\u0001028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b%\u00103R\"\u00105\u001a\u0002048\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0018\u0010-\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b#\u0010<R\u001b\u0010\u0018\u001a\u00020=8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010>\u001a\u0004\b%\u0010?R\u001b\u0010\u001e\u001a\u00020@8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b \u0010>\u001a\u0004\b#\u0010A"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/presentation/FixedIncomeCheckoutFragment;", "Lbr/com/xpinc/acquisition/base/presentation/AcquisitionBaseStateHandleFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onDestroyView", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "ToggleMessage", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/livedata/SafeObserver;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent;", "ToggleMessageCompanion", "()Lbr/com/xpinc/mobile/commons/livedata/SafeObserver;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$ScreenView;", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$ScreenView;)V", "WakelockPlusApi", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Success;", "FlutterError", "(Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Success;)V", "", "ColorUtils", "(Z)V", "IsEnabledMessageCompanion", "", "Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;", "(DLbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;)V", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Error;", "(Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Error;)V", "Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/presentation/FixedIncomeCheckoutViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "ColorUtilsCompanion", "()Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/presentation/FixedIncomeCheckoutViewModel;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/FixedIncomeMainViewModel;", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "()Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/FixedIncomeMainViewModel;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/databinding/FragmentFixedIncomeBuyCheckoutBinding;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/databinding/FragmentFixedIncomeBuyCheckoutBinding;", "Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "analytics", "Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "getAnalytics", "()Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "setAnalytics", "(Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;)V", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "", "Lkotlin/Lazy;", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/components/adapter/AcquisitionComponentAdapter;", "()Lbr/com/xpinc/acquisition/components/adapter/AcquisitionComponentAdapter;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeCheckoutFragment extends AcquisitionBaseStateHandleFragment {
    private static int ArtificialStackFrames = 1;
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.property1(new PropertyReference1Impl(FixedIncomeCheckoutFragment.class, "checkoutViewModel", "getCheckoutViewModel()Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/presentation/FixedIncomeCheckoutViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(FixedIncomeCheckoutFragment.class, "sharedViewModel", "getSharedViewModel()Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/FixedIncomeMainViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private AcquisitionAnalyticsEventVO ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FragmentViewModelDelegate IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private FragmentFixedIncomeBuyCheckoutBinding FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate ColorUtils;

    @Inject
    public IAcquisitionAnalytics analytics;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment$$ExternalSyntheticLambda0
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 65;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment = this.IsEnabledMessage;
            if (i3 != 0) {
                return FixedIncomeCheckoutFragment.FlutterError(fixedIncomeCheckoutFragment);
            }
            FixedIncomeCheckoutFragment.FlutterError(fixedIncomeCheckoutFragment);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    });

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment$$ExternalSyntheticLambda1
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 3;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionComponentAdapter acquisitionComponentAdapterIsEnabledMessage = FixedIncomeCheckoutFragment.IsEnabledMessage(this.IsEnabledMessageCompanion);
            int i4 = FlutterError + 75;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return acquisitionComponentAdapterIsEnabledMessage;
            }
            throw null;
        }
    });

    public static /* synthetic */ Object FlutterError(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = (~(i2 | i4)) | i6;
        int i8 = i4 | i2 | i6;
        int i9 = ~i2;
        int i10 = i2 + i6 + i3 + ((-421447895) * i5) + ((-859425246) * i);
        int i11 = i10 * i10;
        int i12 = (i2 * (-629045104)) + 1817116672 + ((-629045104) * i6) + (i7 * (-1407420559)) + ((-1407420559) * i8) + (1407420559 * i9) + ((-2036465664) * i3) + ((-2125594624) * i5) + (888930304 * i) + (441384960 * i11);
        int i13 = (i2 * 1303038832) + 2077918271 + (i6 * 1303038832) + (i7 * (-49)) + (i8 * (-49)) + (i9 * 49) + (i3 * 1303038783) + (i5 * 1583617559) + (i * (-1102559138)) + (i11 * 510722048);
        switch (i12 + (i13 * i13 * 607191040)) {
            case 1:
                return ColorUtilsCompanion(objArr);
            case 2:
                return IsEnabledMessageCompanion(objArr);
            case 3:
                return IsEnabledMessage(objArr);
            case 4:
                return FlutterError(objArr);
            case 5:
                return Messages_gKt(objArr);
            case 6:
                return WakelockPlusApiCompanion(objArr);
            default:
                return ColorUtils(objArr);
        }
    }

    public FixedIncomeCheckoutFragment() {
        final FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment = this;
        this.IsEnabledMessageCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(FixedIncomeCheckoutViewModel.class), fixedIncomeCheckoutFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtils + 61;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = fixedIncomeCheckoutFragment.getFactory();
                int i4 = ColorUtils + 57;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 107;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i4 = ColorUtils + 5;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 89 / 0;
                }
                return daggerViewModelFactoryIsEnabledMessageCompanion;
            }
        });
        this.ColorUtils = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(FixedIncomeMainViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 95;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryColorUtils = ColorUtils();
                int i4 = ColorUtils + 45;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return factoryColorUtils;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private ViewModelProvider.Factory ColorUtils() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 5;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = fixedIncomeCheckoutFragment.requireBaseActivity().getVmFactory();
                int i4 = ColorUtils + 101;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }
        });
    }

    public static final /* synthetic */ void ColorUtils(FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment, boolean z) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        fixedIncomeCheckoutFragment.ColorUtils(z);
        int i4 = WakelockPlusApi + 39;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void FlutterError(FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment, boolean z) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(d.g.ColorUtils(), -2044200941, new Object[]{fixedIncomeCheckoutFragment, Boolean.valueOf(z)}, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 2044200942);
        int i4 = WakelockPlusApi + 35;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void IsEnabledMessage(FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment, double d, AcquisitionRiskGeniusBottomSheetVO acquisitionRiskGeniusBottomSheetVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 13;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        fixedIncomeCheckoutFragment.IsEnabledMessage(d, acquisitionRiskGeniusBottomSheetVO);
        if (i3 != 0) {
            int i4 = 74 / 0;
        }
        int i5 = Messages_gKt + 9;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment = (FixedIncomeCheckoutFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return fixedIncomeCheckoutFragment.FlutterError();
        }
        fixedIncomeCheckoutFragment.FlutterError();
        throw null;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ToggleMessage + 47;
        ArtificialStackFrames = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    private final FixedIncomeCheckoutViewModel ColorUtilsCompanion() {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 119;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            fragmentViewModelDelegate = this.IsEnabledMessageCompanion;
            fixedIncomeCheckoutFragment = this;
            kProperty = ColorUtilsCompanion[1];
        } else {
            fragmentViewModelDelegate = this.IsEnabledMessageCompanion;
            fixedIncomeCheckoutFragment = this;
            kProperty = ColorUtilsCompanion[0];
        }
        return (FixedIncomeCheckoutViewModel) fragmentViewModelDelegate.FlutterError(fixedIncomeCheckoutFragment, kProperty);
    }

    private final FixedIncomeMainViewModel FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeMainViewModel fixedIncomeMainViewModel = (FixedIncomeMainViewModel) this.ColorUtils.IsEnabledMessage(this, ColorUtilsCompanion[1]);
        int i4 = WakelockPlusApi + 105;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return fixedIncomeMainViewModel;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if ((r1 % 2) == 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        r0 = 77 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
        r1 = br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment.Messages_gKt + 83;
        br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment.WakelockPlusApi = r1 % 128;
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if ((r1 % 2) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003b, code lost:
    
        r0.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003e, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r1 = r1 + 79;
        br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment.Messages_gKt = r1 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics getAnalytics() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment.WakelockPlusApi
            int r2 = r1 + 69
            int r3 = r2 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment.Messages_gKt = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L17
            br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics r2 = r4.analytics
            r3 = 98
            int r3 = r3 / 0
            if (r2 == 0) goto L29
            goto L1b
        L17:
            br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics r2 = r4.analytics
            if (r2 == 0) goto L29
        L1b:
            int r1 = r1 + 79
            int r3 = r1 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment.Messages_gKt = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L28
            r0 = 77
            int r0 = r0 / 0
        L28:
            return r2
        L29:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment.Messages_gKt
            int r1 = r1 + 83
            int r2 = r1 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment.WakelockPlusApi = r2
            int r1 = r1 % r0
            r0 = 0
            if (r1 == 0) goto L3b
            return r0
        L3b:
            r0.hashCode()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment.getAnalytics():br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics");
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        String str;
        FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment = (FixedIncomeCheckoutFragment) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            str = (String) fixedIncomeCheckoutFragment.IsEnabledMessage.getValue();
            int i3 = 22 / 0;
        } else {
            str = (String) fixedIncomeCheckoutFragment.IsEnabledMessage.getValue();
        }
        int i4 = WakelockPlusApi + 95;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    private static final String ColorUtilsCompanion(FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment) {
        String string;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeCheckoutFragment, "");
        Bundle arguments = fixedIncomeCheckoutFragment.getArguments();
        if (arguments != null) {
            int i2 = Messages_gKt + 115;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            string = arguments.getString("BUNDLE_URL");
        } else {
            string = null;
        }
        String str = string != null ? string : "";
        int i4 = Messages_gKt + 69;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    private final AcquisitionComponentAdapter ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 81;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        AcquisitionComponentAdapter acquisitionComponentAdapter = (AcquisitionComponentAdapter) this.WakelockPlusApiCompanion.getValue();
        int i3 = WakelockPlusApi + 51;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return acquisitionComponentAdapter;
        }
        obj.hashCode();
        throw null;
    }

    private static final AcquisitionComponentAdapter IsEnabledMessageCompanion(FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeCheckoutFragment, "");
        Context contextRequireContext = fixedIncomeCheckoutFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        AcquisitionComponentAdapter acquisitionComponentAdapter = new AcquisitionComponentAdapter(contextRequireContext);
        acquisitionComponentAdapter.ColorUtils(new FixedIncomeInputQuantityValidator());
        acquisitionComponentAdapter.IsEnabledMessage(new FixedIncomeCheckoutValidator());
        int i2 = WakelockPlusApi + 49;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 15 / 0;
        }
        return acquisitionComponentAdapter;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        ConstraintLayout constraintLayoutColorUtils;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessage();
        FragmentFixedIncomeBuyCheckoutBinding fragmentFixedIncomeBuyCheckoutBindingColorUtilsCompanion = FragmentFixedIncomeBuyCheckoutBinding.ColorUtilsCompanion(p0);
        this.FlutterError = fragmentFixedIncomeBuyCheckoutBindingColorUtilsCompanion;
        if (fragmentFixedIncomeBuyCheckoutBindingColorUtilsCompanion != null) {
            int i2 = Messages_gKt + 25;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            constraintLayoutColorUtils = fragmentFixedIncomeBuyCheckoutBindingColorUtilsCompanion.ColorUtils();
        } else {
            constraintLayoutColorUtils = null;
        }
        ConstraintLayout constraintLayout = constraintLayoutColorUtils;
        int i4 = WakelockPlusApi + 25;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 73 / 0;
        }
        return constraintLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            super.onDestroyView();
            ColorUtils().IsEnabledMessageCompanion();
            this.FlutterError = null;
        } else {
            super.onDestroyView();
            ColorUtils().IsEnabledMessageCompanion();
            this.FlutterError = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            FlutterError(d.g.ColorUtils(), -164059203, new Object[]{this}, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 164059208);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        FlutterError(d.g.ColorUtils(), -164059203, new Object[]{this}, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 164059208);
        int i3 = Messages_gKt + 25;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment = (FixedIncomeCheckoutFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        fixedIncomeCheckoutFragment.Messages_gKt();
        if (i3 == 0) {
            return null;
        }
        throw null;
    }

    private final void Messages_gKt() {
        LinearLayout linearLayout;
        FragmentFixedIncomeCheckoutContentBinding fragmentFixedIncomeCheckoutContentBinding;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion().FlutterError().observe(getViewLifecycleOwner(), WakelockPlusApiCompanion());
        ColorUtilsCompanion().IsEnabledMessage().observe(getViewLifecycleOwner(), ToggleMessageCompanion());
        FixedIncomeCheckoutViewModel fixedIncomeCheckoutViewModelColorUtilsCompanion = ColorUtilsCompanion();
        FragmentFixedIncomeBuyCheckoutBinding fragmentFixedIncomeBuyCheckoutBinding = this.FlutterError;
        if (fragmentFixedIncomeBuyCheckoutBinding == null || (fragmentFixedIncomeCheckoutContentBinding = fragmentFixedIncomeBuyCheckoutBinding.FlutterError) == null) {
            linearLayout = null;
        } else {
            int i4 = Messages_gKt + 13;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            linearLayout = fragmentFixedIncomeCheckoutContentBinding.ColorUtils;
            int i6 = Messages_gKt + 35;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
        }
        IsEnabledMessage(fixedIncomeCheckoutViewModelColorUtilsCompanion, linearLayout);
    }

    private final SafeObserver<AcquisitionEvent> ToggleMessageCompanion() {
        int i = 2 % 2;
        SafeObserver<AcquisitionEvent> safeObserver = new SafeObserver<>(new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 59;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = FixedIncomeCheckoutFragment.IsEnabledMessageCompanion(this.ColorUtils, (AcquisitionEvent) obj);
                int i5 = FlutterError + 23;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        int i2 = Messages_gKt + 101;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 40 / 0;
        }
        return safeObserver;
    }

    private static final Unit IsEnabledMessage(FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment, AcquisitionEvent acquisitionEvent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeCheckoutFragment, "");
        Intrinsics.checkNotNullParameter(acquisitionEvent, "");
        if (acquisitionEvent instanceof AcquisitionEvent.ActionEvent) {
            int i2 = WakelockPlusApi + 1;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            fixedIncomeCheckoutFragment.FlutterError().ColorUtils().setValue(((AcquisitionEvent.ActionEvent) acquisitionEvent).getAction());
        } else if (acquisitionEvent instanceof AcquisitionEvent.RequestScreen) {
            int i4 = Messages_gKt + 89;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            FixedIncomeCheckoutViewModel.FlutterError(d.g.ColorUtils(), new Object[]{fixedIncomeCheckoutFragment.ColorUtilsCompanion(), (String) FlutterError(d.g.ColorUtils(), 1979431375, new Object[]{fixedIncomeCheckoutFragment}, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1979431375)}, d.g.ColorUtils(), d.g.ColorUtils(), -319759094, d.g.ColorUtils(), 319759094);
        } else if (acquisitionEvent instanceof AcquisitionEvent.Analytics.BeginCheckout) {
            FlutterError(d.g.ColorUtils(), 1054799243, new Object[]{fixedIncomeCheckoutFragment}, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1054799239);
        } else {
            if (!(acquisitionEvent instanceof AcquisitionEvent.Analytics.ScreenView)) {
                return Unit.INSTANCE;
            }
            int i6 = WakelockPlusApi + 93;
            Messages_gKt = i6 % 128;
            if (i6 % 2 != 0) {
                fixedIncomeCheckoutFragment.IsEnabledMessage((AcquisitionEvent.Analytics.ScreenView) acquisitionEvent);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            fixedIncomeCheckoutFragment.IsEnabledMessage((AcquisitionEvent.Analytics.ScreenView) acquisitionEvent);
        }
        fixedIncomeCheckoutFragment.ColorUtilsCompanion().IsEnabledMessage().setValue(AcquisitionEvent.Idle.INSTANCE);
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessage(AcquisitionEvent.Analytics.ScreenView p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IAcquisitionAnalytics analytics = getAnalytics();
        if (i3 == 0) {
            analytics.IsEnabledMessage(AcquisitionAnalyticsExtensionsKt.ColorUtils(this, p0.getEvent()));
            return;
        }
        analytics.IsEnabledMessage(AcquisitionAnalyticsExtensionsKt.ColorUtils(this, p0.getEvent()));
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment = (FixedIncomeCheckoutFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = fixedIncomeCheckoutFragment.ColorUtilsCompanion;
        if (acquisitionAnalyticsEventVO == null) {
            return null;
        }
        int i5 = i3 + 35;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        fixedIncomeCheckoutFragment.getAnalytics().IsEnabledMessage(acquisitionAnalyticsEventVO);
        if (i6 != 0) {
            return null;
        }
        int i7 = 96 / 0;
        return null;
    }

    private final SafeObserver<AcquisitionState<AcquisitionScreenVO, AcquisitionErrorVO>> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        SafeObserver<AcquisitionState<AcquisitionScreenVO, AcquisitionErrorVO>> safeObserver = new SafeObserver<>(new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment$$ExternalSyntheticLambda6
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 11;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    FixedIncomeCheckoutFragment.IsEnabledMessage(this.ColorUtilsCompanion, (AcquisitionState) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessage = FixedIncomeCheckoutFragment.IsEnabledMessage(this.ColorUtilsCompanion, (AcquisitionState) obj);
                int i4 = FlutterError + 85;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 42 / 0;
                }
                return unitIsEnabledMessage;
            }
        });
        int i2 = Messages_gKt + 33;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return safeObserver;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessageCompanion(java.lang.Object[] r12) {
        /*
            java.lang.String r0 = ""
            r1 = 0
            r2 = r12[r1]
            br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment r2 = (br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment) r2
            r3 = 1
            r12 = r12[r3]
            br.com.xpinc.acquisition.commons.layout.AcquisitionState r12 = (br.com.xpinc.acquisition.commons.layout.AcquisitionState) r12
            r4 = 2
            int r5 = r4 % r4
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeBuyCheckoutBinding r0 = r2.FlutterError
            if (r0 == 0) goto L2d
            int r5 = br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment.Messages_gKt
            int r5 = r5 + 123
            int r6 = r5 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment.WakelockPlusApi = r6
            int r5 = r5 % r4
            android.widget.ViewFlipper r0 = r0.ColorUtilsCompanion
            if (r0 == 0) goto L2d
            int r5 = r12.IsEnabledMessageCompanion()
            r0.setDisplayedChild(r5)
        L2d:
            boolean r0 = r12 instanceof br.com.xpinc.acquisition.commons.layout.AcquisitionState.Loading
            if (r0 != 0) goto L82
            int r0 = br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment.Messages_gKt
            int r5 = r0 + 17
            int r6 = r5 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment.WakelockPlusApi = r6
            int r5 = r5 % r4
            if (r5 != 0) goto L44
            boolean r5 = r12 instanceof br.com.xpinc.acquisition.commons.layout.AcquisitionState.Error
            r6 = 59
            int r6 = r6 / r1
            if (r5 == 0) goto L71
            goto L48
        L44:
            boolean r5 = r12 instanceof br.com.xpinc.acquisition.commons.layout.AcquisitionState.Error
            if (r5 == 0) goto L71
        L48:
            int r0 = r0 + 75
            int r5 = r0 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment.WakelockPlusApi = r5
            int r0 = r0 % r4
            br.com.xpinc.acquisition.commons.layout.AcquisitionState$Error r12 = (br.com.xpinc.acquisition.commons.layout.AcquisitionState.Error) r12
            java.lang.Object[] r7 = new java.lang.Object[r4]
            r7[r1] = r2
            r7[r3] = r12
            int r9 = com.appsamurai.storyly.storylypresenter.cart.sheet.d.g.ColorUtils()
            int r8 = com.appsamurai.storyly.storylypresenter.cart.sheet.d.g.ColorUtils()
            int r10 = com.appsamurai.storyly.storylypresenter.cart.sheet.d.g.ColorUtils()
            int r5 = com.appsamurai.storyly.storylypresenter.cart.sheet.d.g.ColorUtils()
            r6 = 1289214038(0x4cd7d856, float:1.1316498E8)
            r11 = -1289214035(0xffffffffb32827ad, float:-3.9151633E-8)
            FlutterError(r5, r6, r7, r8, r9, r10, r11)
            goto L82
        L71:
            boolean r1 = r12 instanceof br.com.xpinc.acquisition.commons.layout.AcquisitionState.Success
            if (r1 == r3) goto L76
            goto L82
        L76:
            int r0 = r0 + 63
            int r1 = r0 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment.WakelockPlusApi = r1
            int r0 = r0 % r4
            br.com.xpinc.acquisition.commons.layout.AcquisitionState$Success r12 = (br.com.xpinc.acquisition.commons.layout.AcquisitionState.Success) r12
            r2.FlutterError(r12)
        L82:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            int r0 = br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment.WakelockPlusApi
            int r0 = r0 + 99
            int r1 = r0 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment.Messages_gKt = r1
            int r0 = r0 % r4
            if (r0 != 0) goto L90
            return r12
        L90:
            r12 = 0
            r12.hashCode()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment.IsEnabledMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    private static final Unit ColorUtilsCompanion(AcquisitionState.Success success, FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment, AcquisitionActionVO acquisitionActionVO) {
        FragmentFixedIncomeCheckoutContentBinding fragmentFixedIncomeCheckoutContentBinding;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(success, "");
        Intrinsics.checkNotNullParameter(fixedIncomeCheckoutFragment, "");
        Iterator<T> it = ((AcquisitionScreenVO) success.FlutterError()).getComponentsList().iterator();
        int i2 = Messages_gKt + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            int i4 = Messages_gKt + 97;
            WakelockPlusApi = i4 % 128;
            Object obj = null;
            if (i4 % 2 == 0) {
                FragmentFixedIncomeBuyCheckoutBinding fragmentFixedIncomeBuyCheckoutBinding = fixedIncomeCheckoutFragment.FlutterError;
                throw null;
            }
            AcquisitionComponentVO acquisitionComponentVO = (AcquisitionComponentVO) it.next();
            FragmentFixedIncomeBuyCheckoutBinding fragmentFixedIncomeBuyCheckoutBinding2 = fixedIncomeCheckoutFragment.FlutterError;
            if (fragmentFixedIncomeBuyCheckoutBinding2 != null && (fragmentFixedIncomeCheckoutContentBinding = fragmentFixedIncomeBuyCheckoutBinding2.FlutterError) != null) {
                int i5 = WakelockPlusApi + 23;
                Messages_gKt = i5 % 128;
                int i6 = i5 % 2;
                LinearLayout linearLayout = fragmentFixedIncomeCheckoutContentBinding.ColorUtils;
                if (linearLayout != null) {
                    int i7 = WakelockPlusApi + 43;
                    Messages_gKt = i7 % 128;
                    int i8 = i7 % 2;
                    View viewFindViewWithTag = linearLayout.findViewWithTag(acquisitionComponentVO.getUniqueId());
                    if (viewFindViewWithTag != null) {
                        int i9 = WakelockPlusApi + 73;
                        Messages_gKt = i9 % 128;
                        if (i9 % 2 != 0) {
                            AcquisitionBaseStateHandleFragment.IsEnabledMessageCompanion(acquisitionComponentVO.getUniqueId(), viewFindViewWithTag, fixedIncomeCheckoutFragment.ColorUtilsCompanion());
                            obj.hashCode();
                            throw null;
                        }
                        AcquisitionBaseStateHandleFragment.IsEnabledMessageCompanion(acquisitionComponentVO.getUniqueId(), viewFindViewWithTag, fixedIncomeCheckoutFragment.ColorUtilsCompanion());
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
        }
        FixedIncomeCheckoutViewModel.FlutterError(d.g.ColorUtils(), new Object[]{fixedIncomeCheckoutFragment.ColorUtilsCompanion(), acquisitionActionVO}, d.g.ColorUtils(), d.g.ColorUtils(), 951086289, d.g.ColorUtils(), -951086287);
        return Unit.INSTANCE;
    }

    private static final Unit FlutterError(FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment, double d) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(fixedIncomeCheckoutFragment, "");
            fixedIncomeCheckoutFragment.ColorUtilsCompanion().ColorUtils((long) d);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(fixedIncomeCheckoutFragment, "");
        fixedIncomeCheckoutFragment.ColorUtilsCompanion().ColorUtils((long) d);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private final void FlutterError(final AcquisitionState.Success<AcquisitionScreenVO> p0) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        FragmentFixedIncomeCheckoutContentBinding fragmentFixedIncomeCheckoutContentBinding;
        LinearLayout linearLayout3;
        FragmentFixedIncomeCheckoutContentBinding fragmentFixedIncomeCheckoutContentBinding2;
        int i = 2 % 2;
        FlutterError().IsEnabledMessage().setValue(p0.FlutterError().getHeader());
        this.ColorUtilsCompanion = p0.FlutterError().getAnalytics().getEcommerce();
        AcquisitionComponentAdapter acquisitionComponentAdapterColorUtils = ColorUtils();
        acquisitionComponentAdapterColorUtils.IsEnabledMessageCompanion(new FixedIncomeRiskBottomSheetListener(new FixedIncomeCheckoutFragment$onSuccessState$1$1(this), new FixedIncomeCheckoutFragment$onSuccessState$1$2(this), new FixedIncomeCheckoutFragment$onSuccessState$1$3(this)));
        AcquisitionComponentAdapter.IsEnabledMessage(new Object[]{acquisitionComponentAdapterColorUtils, new AcquisitionCustomWatcherControl[]{new FixedIncomeQuantityWatcherControl()}}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 885207593, R.string.IsEnabledMessage(), -885207583);
        Bundle arguments = getArguments();
        Object obj = null;
        Serializable serializable = arguments != null ? arguments.getSerializable("BUNDLE_QUANTITY_ROUND_TYPE") : null;
        Intrinsics.checkNotNull(serializable, "");
        AcquisitionComponentAdapter.IsEnabledMessage(new Object[]{acquisitionComponentAdapterColorUtils, (AcquisitionQuantityRoundType) serializable}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 638828776, R.string.IsEnabledMessage(), -638828769);
        acquisitionComponentAdapterColorUtils.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 121;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = FixedIncomeCheckoutFragment.IsEnabledMessageCompanion(p0, this, (AcquisitionActionVO) obj2);
                int i5 = ColorUtils + 29;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessageCompanion;
                }
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        });
        acquisitionComponentAdapterColorUtils.FlutterError(new AcquisitionTitleValueView.Listener() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment$onSuccessState$1$5
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueView.Listener
            public final void IsEnabledMessageCompanion(AcquisitionTitleValueVO p02) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 19;
                FlutterError = i3 % 128;
                AcquisitionActionVO action = null;
                if (i3 % 2 == 0) {
                    ((FixedIncomeMainViewModel) FixedIncomeCheckoutFragment.FlutterError(d.g.ColorUtils(), 694785245, new Object[]{this.IsEnabledMessageCompanion}, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -694785239)).ColorUtils();
                    action.hashCode();
                    throw null;
                }
                MutableLiveData<AcquisitionActionVO> mutableLiveDataColorUtils = ((FixedIncomeMainViewModel) FixedIncomeCheckoutFragment.FlutterError(d.g.ColorUtils(), 694785245, new Object[]{this.IsEnabledMessageCompanion}, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -694785239)).ColorUtils();
                if (p02 != null) {
                    action = p02.getAction();
                    int i4 = FlutterError + 117;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                }
                mutableLiveDataColorUtils.setValue(action);
            }
        });
        acquisitionComponentAdapterColorUtils.ColorUtils(new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 39;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = FixedIncomeCheckoutFragment.ColorUtils(this.ColorUtilsCompanion, ((Double) obj2).doubleValue());
                int i5 = FlutterError + 125;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        });
        for (View view : acquisitionComponentAdapterColorUtils.IsEnabledMessage(p0.FlutterError().getComponentsList())) {
            if (view.getId() == br.com.xpinc.acquisition.checkout.fixedincome.R.id.ICustomTabsCallbackDefault) {
                FragmentFixedIncomeBuyCheckoutBinding fragmentFixedIncomeBuyCheckoutBinding = this.FlutterError;
                if (fragmentFixedIncomeBuyCheckoutBinding != null && (fragmentFixedIncomeCheckoutContentBinding = fragmentFixedIncomeBuyCheckoutBinding.FlutterError) != null && (linearLayout3 = fragmentFixedIncomeCheckoutContentBinding.FlutterError) != null) {
                    int i2 = Messages_gKt + 77;
                    WakelockPlusApi = i2 % 128;
                    int i3 = i2 % 2;
                    linearLayout3.addView(view);
                }
            } else {
                FragmentFixedIncomeBuyCheckoutBinding fragmentFixedIncomeBuyCheckoutBinding2 = this.FlutterError;
                if (fragmentFixedIncomeBuyCheckoutBinding2 != null && (fragmentFixedIncomeCheckoutContentBinding2 = fragmentFixedIncomeBuyCheckoutBinding2.FlutterError) != null) {
                    int i4 = Messages_gKt + 69;
                    WakelockPlusApi = i4 % 128;
                    if (i4 % 2 == 0) {
                        LinearLayout linearLayout4 = fragmentFixedIncomeCheckoutContentBinding2.ColorUtils;
                        throw null;
                    }
                    LinearLayout linearLayout5 = fragmentFixedIncomeCheckoutContentBinding2.ColorUtils;
                    if (linearLayout5 != null) {
                        linearLayout5.addView(view);
                    }
                }
            }
        }
        Iterator<T> it = acquisitionComponentAdapterColorUtils.IsEnabledMessage(p0.FlutterError().getFooterButtons()).iterator();
        while (it.hasNext()) {
            int i5 = Messages_gKt + 31;
            WakelockPlusApi = i5 % 128;
            if (i5 % 2 == 0) {
                ((View) it.next()).getId();
                int i6 = br.com.xpinc.acquisition.checkout.fixedincome.R.id.ICustomTabsCallbackDefault;
                obj.hashCode();
                throw null;
            }
            View view2 = (View) it.next();
            if (view2.getId() == br.com.xpinc.acquisition.checkout.fixedincome.R.id.ICustomTabsCallbackDefault) {
                FragmentFixedIncomeBuyCheckoutBinding fragmentFixedIncomeBuyCheckoutBinding3 = this.FlutterError;
                if (fragmentFixedIncomeBuyCheckoutBinding3 != null) {
                    int i7 = WakelockPlusApi + 49;
                    Messages_gKt = i7 % 128;
                    if (i7 % 2 != 0) {
                        FragmentFixedIncomeCheckoutContentBinding fragmentFixedIncomeCheckoutContentBinding3 = fragmentFixedIncomeBuyCheckoutBinding3.FlutterError;
                        throw null;
                    }
                    FragmentFixedIncomeCheckoutContentBinding fragmentFixedIncomeCheckoutContentBinding4 = fragmentFixedIncomeBuyCheckoutBinding3.FlutterError;
                    if (fragmentFixedIncomeCheckoutContentBinding4 != null && (linearLayout = fragmentFixedIncomeCheckoutContentBinding4.FlutterError) != null) {
                        int i8 = Messages_gKt + 63;
                        WakelockPlusApi = i8 % 128;
                        int i9 = i8 % 2;
                        linearLayout.addView(view2);
                    }
                } else {
                    continue;
                }
            } else {
                FragmentFixedIncomeBuyCheckoutBinding fragmentFixedIncomeBuyCheckoutBinding4 = this.FlutterError;
                if (fragmentFixedIncomeBuyCheckoutBinding4 != null) {
                    int i10 = Messages_gKt + 31;
                    WakelockPlusApi = i10 % 128;
                    int i11 = i10 % 2;
                    FragmentFixedIncomeCheckoutContentBinding fragmentFixedIncomeCheckoutContentBinding5 = fragmentFixedIncomeBuyCheckoutBinding4.FlutterError;
                    if (fragmentFixedIncomeCheckoutContentBinding5 != null && (linearLayout2 = fragmentFixedIncomeCheckoutContentBinding5.ColorUtilsCompanion) != null) {
                        linearLayout2.addView(view2);
                    }
                }
            }
        }
    }

    private final void ColorUtils(boolean p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeMainViewModel.IsEnabledMessage(AbstractC0374c.IsEnabledMessage(), 1344949255, -1344949254, new Object[]{FlutterError(), Boolean.valueOf(p0)}, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage());
        int i4 = Messages_gKt + 79;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment = (FixedIncomeCheckoutFragment) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        fixedIncomeCheckoutFragment.FlutterError().FlutterError(Boolean.valueOf(zBooleanValue));
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = Messages_gKt + 105;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private final void IsEnabledMessage(double p0, AcquisitionRiskGeniusBottomSheetVO p1) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion().FlutterError(p0, p1);
        int i4 = Messages_gKt + 21;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessage(FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeCheckoutFragment, "");
        fixedIncomeCheckoutFragment.ColorUtilsCompanion().ColorUtilsCompanion(acquisitionActionVO);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 27;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        AcquisitionErrorVO acquisitionErrorVO;
        final FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment = (FixedIncomeCheckoutFragment) objArr[0];
        AcquisitionState.Error error = (AcquisitionState.Error) objArr[1];
        int i = 2 % 2;
        FragmentFixedIncomeBuyCheckoutBinding fragmentFixedIncomeBuyCheckoutBinding = fixedIncomeCheckoutFragment.FlutterError;
        if (fragmentFixedIncomeBuyCheckoutBinding != null) {
            int i2 = Messages_gKt + 47;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionErrorView acquisitionErrorView = fragmentFixedIncomeBuyCheckoutBinding.ColorUtils;
            if (acquisitionErrorView != null) {
                int i4 = Messages_gKt + 97;
                WakelockPlusApi = i4 % 128;
                if (i4 % 2 == 0) {
                    acquisitionErrorView.setAnalytics(fixedIncomeCheckoutFragment.getAnalytics());
                    throw null;
                }
                acquisitionErrorView.setAnalytics(fixedIncomeCheckoutFragment.getAnalytics());
                if (error != null && (acquisitionErrorVO = (AcquisitionErrorVO) error.IsEnabledMessage()) != null) {
                    fixedIncomeCheckoutFragment.FlutterError().ToggleMessage().setValue(acquisitionErrorVO.getToolbar());
                    acquisitionErrorView.IsEnabledMessageCompanion(acquisitionErrorVO, new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment$$ExternalSyntheticLambda4
                        private static int ColorUtils = 1;
                        private static int IsEnabledMessageCompanion;

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i5 = 2 % 2;
                            int i6 = IsEnabledMessageCompanion + 115;
                            ColorUtils = i6 % 128;
                            int i7 = i6 % 2;
                            Unit unitFlutterError = FixedIncomeCheckoutFragment.FlutterError(this.IsEnabledMessage, (AcquisitionActionVO) obj);
                            int i8 = IsEnabledMessageCompanion + 119;
                            ColorUtils = i8 % 128;
                            if (i8 % 2 == 0) {
                                int i9 = 49 / 0;
                            }
                            return unitFlutterError;
                        }
                    });
                }
            }
        }
        if (error != null) {
            int i5 = Messages_gKt + 11;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            Throwable thColorUtilsCompanion = error.ColorUtilsCompanion();
            if (thColorUtilsCompanion != null) {
                fixedIncomeCheckoutFragment.getAnalytics().ColorUtils(new AcquisitionSendErrorEventVO(thColorUtilsCompanion, "InputValueScreen"));
                int i7 = WakelockPlusApi + 57;
                Messages_gKt = i7 % 128;
                int i8 = i7 % 2;
            }
        }
        return null;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        OnBackPressedDispatcher dispatcher = requireActivity().getDispatcher();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "");
        dispatcher.IsEnabledMessageCompanion(viewLifecycleOwner, new OnBackPressedCallback() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment$finishActivityOnBackPressed$1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            {
                super(true);
            }

            @Override // androidx.view.OnBackPressedCallback
            public final void handleOnBackPressed() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 35;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                this.ColorUtils.requireActivity().finish();
                int i5 = FlutterError + 21;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = WakelockPlusApi + 3;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/presentation/FixedIncomeCheckoutFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setAnalytics(IAcquisitionAnalytics iAcquisitionAnalytics) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iAcquisitionAnalytics, "");
        this.analytics = iAcquisitionAnalytics;
        int i4 = WakelockPlusApi + 29;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ToggleMessage() {
        FlutterError(d.g.ColorUtils(), -164059203, new Object[]{this}, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 164059208);
    }

    private static final Unit FlutterError(FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment, AcquisitionState acquisitionState) {
        return (Unit) FlutterError(d.g.ColorUtils(), 1780220566, new Object[]{fixedIncomeCheckoutFragment, acquisitionState}, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1780220564);
    }

    private final void ColorUtils(AcquisitionState.Error<AcquisitionErrorVO> p0) {
        FlutterError(d.g.ColorUtils(), 1289214038, new Object[]{this, p0}, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1289214035);
    }

    private final void WakelockPlusApi() {
        FlutterError(d.g.ColorUtils(), 1054799243, new Object[]{this}, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1054799239);
    }

    private final String IsEnabledMessageCompanion() {
        return (String) FlutterError(d.g.ColorUtils(), 1979431375, new Object[]{this}, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1979431375);
    }

    private final void IsEnabledMessageCompanion(boolean p0) {
        FlutterError(d.g.ColorUtils(), -2044200941, new Object[]{this, Boolean.valueOf(p0)}, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 2044200942);
    }

    public static final /* synthetic */ FixedIncomeMainViewModel ColorUtils(FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment) {
        return (FixedIncomeMainViewModel) FlutterError(d.g.ColorUtils(), 694785245, new Object[]{fixedIncomeCheckoutFragment}, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -694785239);
    }

    public static /* synthetic */ String FlutterError(FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(fixedIncomeCheckoutFragment);
        }
        ColorUtilsCompanion(fixedIncomeCheckoutFragment);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment, double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(fixedIncomeCheckoutFragment, d);
            throw null;
        }
        Unit unitFlutterError = FlutterError(fixedIncomeCheckoutFragment, d);
        int i3 = WakelockPlusApi + 57;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 46 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ Unit FlutterError(FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(fixedIncomeCheckoutFragment, acquisitionActionVO);
        int i4 = Messages_gKt + 49;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment, AcquisitionEvent acquisitionEvent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(fixedIncomeCheckoutFragment, acquisitionEvent);
        int i4 = Messages_gKt + 45;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment, AcquisitionState acquisitionState) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            unit = (Unit) FlutterError(d.g.ColorUtils(), 1780220566, new Object[]{fixedIncomeCheckoutFragment, acquisitionState}, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1780220564);
            int i3 = 55 / 0;
        } else {
            unit = (Unit) FlutterError(d.g.ColorUtils(), 1780220566, new Object[]{fixedIncomeCheckoutFragment, acquisitionState}, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1780220564);
        }
        int i4 = Messages_gKt + 99;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AcquisitionComponentAdapter IsEnabledMessage(FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(fixedIncomeCheckoutFragment);
        }
        IsEnabledMessageCompanion(fixedIncomeCheckoutFragment);
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(AcquisitionState.Success success, FixedIncomeCheckoutFragment fixedIncomeCheckoutFragment, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(success, fixedIncomeCheckoutFragment, acquisitionActionVO);
        int i4 = WakelockPlusApi + 5;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }
}
