package br.com.xpinc.treasury.checkout.presentation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.view.LifecycleOwner;
import androidx.view.OnBackPressedCallback;
import androidx.view.OnBackPressedDispatcher;
import androidx.view.ViewModelProvider;
import br.com.xpinc.acquisition.analytics.domain.AcquisitionAnalyticsExtensionsKt;
import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventVO;
import br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics;
import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.base.model.events.AcquisitionEvent;
import br.com.xpinc.acquisition.base.presentation.AcquisitionBaseStateHandleFragment;
import br.com.xpinc.acquisition.commons.layout.AcquisitionState;
import br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusBottomSheetVO;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import br.com.xpinc.treasury.checkout.domain.TreasuryCheckoutValidator;
import br.com.xpinc.treasury.checkout.domain.TreasuryInputQuantityValidator;
import br.com.xpinc.treasury.databinding.FragmentTreasuryCheckoutBinding;
import br.com.xpinc.treasury.databinding.FragmentTreasuryCheckoutContentBinding;
import br.com.xpinc.treasury.main.presentation.TreasuryMainViewModel;
import io.flutter.plugins.pathprovider.Messages$PathProviderApi$$ExternalSyntheticLambda6;
import io.ktor.client.request.BuildersKt;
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

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 A2\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J!\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0003J!\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a0\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u0015J\u001d\u0010\u001f\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\r2\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010!H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020$H\u0002¢\u0006\u0004\b\u0017\u0010%J\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020$H\u0002¢\u0006\u0004\b\u001f\u0010%J\u001f\u0010(\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020&2\u0006\u0010\u0007\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)R\u001b\u0010\u001f\u001a\u00020*8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010+\u001a\u0004\b,\u0010-R\u001b\u0010,\u001a\u00020.8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010/\u001a\u0004\b\u0017\u00100R\u0018\u0010\"\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b,\u00102R\"\u00104\u001a\u0002038\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0018\u0010\u0017\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b(\u0010;R\u001b\u0010(\u001a\u00020<8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010=\u001a\u0004\b\u001f\u0010>R\u001b\u0010\u0014\u001a\u00020?8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010=\u001a\u0004\b(\u0010@"}, d2 = {"Lbr/com/xpinc/treasury/checkout/presentation/TreasuryCheckoutFragment;", "Lbr/com/xpinc/acquisition/base/presentation/AcquisitionBaseStateHandleFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onDestroyView", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/livedata/SafeObserver;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent;", "ToggleMessageCompanion", "()Lbr/com/xpinc/mobile/commons/livedata/SafeObserver;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$ScreenView;", "ColorUtilsCompanion", "(Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$ScreenView;)V", "WakelockPlusApiCompanion", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;", "ToggleMessage", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Success;", "FlutterError", "(Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Success;)V", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Error;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Error;)V", "", "(Z)V", "", "Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;", "IsEnabledMessage", "(DLbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;)V", "Lbr/com/xpinc/treasury/checkout/presentation/TreasuryCheckoutViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "ColorUtils", "()Lbr/com/xpinc/treasury/checkout/presentation/TreasuryCheckoutViewModel;", "Lbr/com/xpinc/treasury/main/presentation/TreasuryMainViewModel;", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "()Lbr/com/xpinc/treasury/main/presentation/TreasuryMainViewModel;", "Lbr/com/xpinc/treasury/databinding/FragmentTreasuryCheckoutBinding;", "Lbr/com/xpinc/treasury/databinding/FragmentTreasuryCheckoutBinding;", "Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "analytics", "Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "getAnalytics", "()Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "setAnalytics", "(Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;)V", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "", "Lkotlin/Lazy;", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/components/adapter/AcquisitionComponentAdapter;", "()Lbr/com/xpinc/acquisition/components/adapter/AcquisitionComponentAdapter;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasuryCheckoutFragment extends AcquisitionBaseStateHandleFragment {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private FragmentTreasuryCheckoutBinding IsEnabledMessageCompanion;
    private final FragmentViewModelDelegate FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private AcquisitionAnalyticsEventVO ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate ColorUtils;

    @Inject
    public IAcquisitionAnalytics analytics;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessageCompanion = {Reflection.property1(new PropertyReference1Impl(TreasuryCheckoutFragment.class, "checkoutVM", "getCheckoutVM()Lbr/com/xpinc/treasury/checkout/presentation/TreasuryCheckoutViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(TreasuryCheckoutFragment.class, "mainVM", "getMainVM()Lbr/com/xpinc/treasury/main/presentation/TreasuryMainViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment$$ExternalSyntheticLambda4
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 27;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            String strColorUtils = TreasuryCheckoutFragment.ColorUtils(this.FlutterError);
            if (i3 == 0) {
                int i4 = 49 / 0;
            }
            return strColorUtils;
        }
    });

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment$$ExternalSyntheticLambda5
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            AcquisitionComponentAdapter acquisitionComponentAdapterIsEnabledMessage;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 65;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                acquisitionComponentAdapterIsEnabledMessage = TreasuryCheckoutFragment.IsEnabledMessage(this.IsEnabledMessage);
                int i3 = 87 / 0;
            } else {
                acquisitionComponentAdapterIsEnabledMessage = TreasuryCheckoutFragment.IsEnabledMessage(this.IsEnabledMessage);
            }
            int i4 = ColorUtilsCompanion + 27;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return acquisitionComponentAdapterIsEnabledMessage;
        }
    });

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i3;
        int i8 = ~i4;
        int i9 = ~(i7 | i8);
        int i10 = ~i6;
        int i11 = i9 | (~(i8 | i10));
        int i12 = ~(i6 | i3 | i4);
        int i13 = i11 | i12;
        int i14 = i10 | i3;
        int i15 = i3 + i4 + i + (112060874 * i2) + ((-1891258303) * i5);
        int i16 = i15 * i15;
        int i17 = (i3 * 1286644997) + 1783103488 + (1286644997 * i4) + (i13 * (-1821943044)) + ((-651081208) * i12) + ((-1821943044) * i14) + ((-535298048) * i) + ((-1427111936) * i2) + (1712848896 * i5) + (159514624 * i16);
        int i18 = ((i3 * (-1669307009)) - 1771304782) + (i4 * (-1669307009)) + (i13 * 564) + (i12 * (-1128)) + (i14 * 564) + (i * (-1669306445)) + (i2 * (-1582645698)) + (i5 * (-198941581)) + (i16 * (-203030528));
        switch (i17 + (i18 * i18 * (-2008154112))) {
            case 1:
                return ColorUtils(objArr);
            case 2:
                return IsEnabledMessageCompanion(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return ToggleMessage(objArr);
            case 6:
                final TreasuryCheckoutFragment treasuryCheckoutFragment = (TreasuryCheckoutFragment) objArr[0];
                int i19 = 2 % 2;
                SafeObserver safeObserver = new SafeObserver(new Function1() { // from class: br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment$$ExternalSyntheticLambda6
                    private static int ColorUtils = 0;
                    private static int IsEnabledMessage = 1;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i20 = 2 % 2;
                        int i21 = IsEnabledMessage + 91;
                        ColorUtils = i21 % 128;
                        if (i21 % 2 != 0) {
                            TreasuryCheckoutFragment.ColorUtilsCompanion(this.FlutterError, (AcquisitionEvent) obj);
                            Object obj2 = null;
                            obj2.hashCode();
                            throw null;
                        }
                        Unit unitColorUtilsCompanion = TreasuryCheckoutFragment.ColorUtilsCompanion(this.FlutterError, (AcquisitionEvent) obj);
                        int i22 = IsEnabledMessage + 43;
                        ColorUtils = i22 % 128;
                        int i23 = i22 % 2;
                        return unitColorUtilsCompanion;
                    }
                });
                int i20 = Messages_gKt + 63;
                WakelockPlusApi = i20 % 128;
                int i21 = i20 % 2;
                return safeObserver;
            default:
                return FlutterError(objArr);
        }
    }

    public TreasuryCheckoutFragment() {
        final TreasuryCheckoutFragment treasuryCheckoutFragment = this;
        this.FlutterError = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(TreasuryCheckoutViewModel.class), treasuryCheckoutFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            private DaggerViewModelFactory ColorUtils() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 19;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    return treasuryCheckoutFragment.getFactory();
                }
                int i3 = 95 / 0;
                return treasuryCheckoutFragment.getFactory();
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 49;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtils = ColorUtils();
                int i4 = ColorUtils + 19;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryColorUtils;
            }
        });
        this.ColorUtils = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(TreasuryMainViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 103;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i4 = ColorUtilsCompanion + 21;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return factoryIsEnabledMessageCompanion;
            }

            private ViewModelProvider.Factory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 105;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    treasuryCheckoutFragment.requireBaseActivity().getVmFactory();
                    throw null;
                }
                DaggerViewModelFactory vmFactory = treasuryCheckoutFragment.requireBaseActivity().getVmFactory();
                int i3 = IsEnabledMessage + 29;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return vmFactory;
                }
                throw null;
            }
        });
    }

    public static final /* synthetic */ void ColorUtilsCompanion(TreasuryCheckoutFragment treasuryCheckoutFragment, double d, AcquisitionRiskGeniusBottomSheetVO acquisitionRiskGeniusBottomSheetVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        treasuryCheckoutFragment.IsEnabledMessage(d, acquisitionRiskGeniusBottomSheetVO);
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApi + 95;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 4 / 0;
        }
    }

    public static final /* synthetic */ void IsEnabledMessage(TreasuryCheckoutFragment treasuryCheckoutFragment, boolean z) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        treasuryCheckoutFragment.ColorUtilsCompanion(z);
        if (i3 == 0) {
            int i4 = 63 / 0;
        }
        int i5 = Messages_gKt + 89;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ TreasuryMainViewModel IsEnabledMessageCompanion(TreasuryCheckoutFragment treasuryCheckoutFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 5;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        TreasuryMainViewModel treasuryMainViewModelColorUtilsCompanion = treasuryCheckoutFragment.ColorUtilsCompanion();
        int i4 = WakelockPlusApi + 9;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return treasuryMainViewModelColorUtilsCompanion;
        }
        throw null;
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(TreasuryCheckoutFragment treasuryCheckoutFragment, boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 101;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        treasuryCheckoutFragment.FlutterError(z);
        int i4 = WakelockPlusApi + 45;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 30 / 0;
        }
    }

    static {
        int i = ToggleMessage + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        int i2 = i % 2;
    }

    private final TreasuryCheckoutViewModel ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        TreasuryCheckoutViewModel treasuryCheckoutViewModel = (TreasuryCheckoutViewModel) this.FlutterError.FlutterError(this, IsEnabledMessageCompanion[0]);
        int i4 = WakelockPlusApi + 93;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return treasuryCheckoutViewModel;
    }

    private final TreasuryMainViewModel ColorUtilsCompanion() {
        ActivityVMFragmentDelegate activityVMFragmentDelegate;
        TreasuryCheckoutFragment treasuryCheckoutFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            activityVMFragmentDelegate = this.ColorUtils;
            treasuryCheckoutFragment = this;
            kProperty = IsEnabledMessageCompanion[0];
        } else {
            activityVMFragmentDelegate = this.ColorUtils;
            treasuryCheckoutFragment = this;
            kProperty = IsEnabledMessageCompanion[1];
        }
        TreasuryMainViewModel treasuryMainViewModel = (TreasuryMainViewModel) activityVMFragmentDelegate.IsEnabledMessage(treasuryCheckoutFragment, kProperty);
        int i3 = WakelockPlusApi + 121;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return treasuryMainViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final IAcquisitionAnalytics getAnalytics() {
        int i = 2 % 2;
        IAcquisitionAnalytics iAcquisitionAnalytics = this.analytics;
        if (iAcquisitionAnalytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i2 = WakelockPlusApi + 109;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 121;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return iAcquisitionAnalytics;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        TreasuryCheckoutFragment treasuryCheckoutFragment = (TreasuryCheckoutFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = (String) treasuryCheckoutFragment.IsEnabledMessage.getValue();
        int i3 = Messages_gKt + 45;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 39 / 0;
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r3
      0x0027: PHI (r3v2 android.os.Bundle) = (r3v1 android.os.Bundle), (r3v12 android.os.Bundle) binds: [B:8:0x0025, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final java.lang.String FlutterError(br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment.WakelockPlusApi
            int r1 = r1 + 31
            int r2 = r1 % 128
            br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment.Messages_gKt = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            android.os.Bundle r3 = r3.getArguments()
            r1 = 66
            int r1 = r1 / 0
            if (r3 == 0) goto L2e
            goto L27
        L1e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            android.os.Bundle r3 = r3.getArguments()
            if (r3 == 0) goto L2e
        L27:
            java.lang.String r1 = "BUNDLE_URL"
            java.lang.String r3 = r3.getString(r1)
            goto L38
        L2e:
            int r3 = br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment.WakelockPlusApi
            int r3 = r3 + 27
            int r1 = r3 % 128
            br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment.Messages_gKt = r1
            int r3 = r3 % r0
            r3 = 0
        L38:
            if (r3 != 0) goto L44
            int r3 = br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment.WakelockPlusApi
            int r3 = r3 + 57
            int r1 = r3 % 128
            br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment.Messages_gKt = r1
            int r3 = r3 % r0
            goto L45
        L44:
            r2 = r3
        L45:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment.FlutterError(br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment):java.lang.String");
    }

    private final AcquisitionComponentAdapter IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionComponentAdapter acquisitionComponentAdapter = (AcquisitionComponentAdapter) this.ToggleMessageCompanion.getValue();
        int i3 = Messages_gKt + 41;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionComponentAdapter;
    }

    private static final AcquisitionComponentAdapter ColorUtilsCompanion(TreasuryCheckoutFragment treasuryCheckoutFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(treasuryCheckoutFragment, "");
        Context contextRequireContext = treasuryCheckoutFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        AcquisitionComponentAdapter acquisitionComponentAdapter = new AcquisitionComponentAdapter(contextRequireContext);
        acquisitionComponentAdapter.ColorUtils(new TreasuryInputQuantityValidator());
        acquisitionComponentAdapter.IsEnabledMessage(new TreasuryCheckoutValidator());
        int i2 = WakelockPlusApi + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionComponentAdapter;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        ConstraintLayout constraintLayoutFlutterError;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessageCompanion();
        FragmentTreasuryCheckoutBinding fragmentTreasuryCheckoutBindingColorUtils = FragmentTreasuryCheckoutBinding.ColorUtils(p0);
        this.IsEnabledMessageCompanion = fragmentTreasuryCheckoutBindingColorUtils;
        if (fragmentTreasuryCheckoutBindingColorUtils != null) {
            int i2 = Messages_gKt + 69;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            constraintLayoutFlutterError = fragmentTreasuryCheckoutBindingColorUtils.FlutterError();
            int i4 = Messages_gKt + 75;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 4 % 5;
            }
        } else {
            constraintLayoutFlutterError = null;
        }
        return constraintLayoutFlutterError;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            super.onDestroyView();
            IsEnabledMessage().IsEnabledMessageCompanion();
            this.IsEnabledMessageCompanion = null;
            int i3 = 94 / 0;
            return;
        }
        super.onDestroyView();
        IsEnabledMessage().IsEnabledMessageCompanion();
        this.IsEnabledMessageCompanion = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 67;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            Messages_gKt();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        Messages_gKt();
        int i3 = Messages_gKt + 23;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void Messages_gKt() {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutViewModel r1 = r11.ColorUtils()
            androidx.lifecycle.MutableLiveData r1 = r1.FlutterError()
            androidx.lifecycle.LifecycleOwner r2 = r11.getViewLifecycleOwner()
            br.com.xpinc.mobile.commons.livedata.SafeObserver r3 = r11.ToggleMessage()
            androidx.lifecycle.Observer r3 = (androidx.view.Observer) r3
            r1.observe(r2, r3)
            br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutViewModel r1 = r11.ColorUtils()
            androidx.lifecycle.MutableLiveData r1 = r1.IsEnabledMessage()
            androidx.lifecycle.LifecycleOwner r2 = r11.getViewLifecycleOwner()
            r3 = 1
            java.lang.Object[] r9 = new java.lang.Object[r3]
            r3 = 0
            r9[r3] = r11
            int r10 = io.flutter.plugins.pathprovider.Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion()
            int r4 = io.flutter.plugins.pathprovider.Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion()
            int r5 = io.flutter.plugins.pathprovider.Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion()
            int r8 = io.flutter.plugins.pathprovider.Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion()
            r6 = 2030282332(0x7903a65c, float:4.2722816E34)
            r7 = -2030282326(0xffffffff86fc59aa, float:-9.4923614E-35)
            java.lang.Object r3 = IsEnabledMessage(r4, r5, r6, r7, r8, r9, r10)
            br.com.xpinc.mobile.commons.livedata.SafeObserver r3 = (br.com.xpinc.mobile.commons.livedata.SafeObserver) r3
            androidx.lifecycle.Observer r3 = (androidx.view.Observer) r3
            r1.observe(r2, r3)
            br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutViewModel r1 = r11.ColorUtils()
            br.com.xpinc.acquisition.base.presentation.AcquisitionBaseStateHandleViewModel r1 = (br.com.xpinc.acquisition.base.presentation.AcquisitionBaseStateHandleViewModel) r1
            br.com.xpinc.treasury.databinding.FragmentTreasuryCheckoutBinding r2 = r11.IsEnabledMessageCompanion
            if (r2 == 0) goto L6e
            int r3 = br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment.WakelockPlusApi
            int r3 = r3 + 83
            int r4 = r3 % 128
            br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment.Messages_gKt = r4
            int r3 = r3 % r0
            br.com.xpinc.treasury.databinding.FragmentTreasuryCheckoutContentBinding r2 = r2.ColorUtilsCompanion
            if (r2 == 0) goto L6e
            int r3 = br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment.WakelockPlusApi
            int r3 = r3 + 91
            int r4 = r3 % 128
            br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment.Messages_gKt = r4
            int r3 = r3 % r0
            android.widget.LinearLayout r0 = r2.ColorUtils
            goto L6f
        L6e:
            r0 = 0
        L6f:
            r11.IsEnabledMessage(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment.Messages_gKt():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit FlutterError(br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment r11, br.com.xpinc.acquisition.base.model.events.AcquisitionEvent r12) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment.FlutterError(br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment, br.com.xpinc.acquisition.base.model.events.AcquisitionEvent):kotlin.Unit");
    }

    private final void ColorUtilsCompanion(AcquisitionEvent.Analytics.ScreenView p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        getAnalytics().IsEnabledMessage(AcquisitionAnalyticsExtensionsKt.ColorUtils(this, p0.getEvent()));
        int i4 = WakelockPlusApi + 73;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        TreasuryCheckoutFragment treasuryCheckoutFragment = (TreasuryCheckoutFragment) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 79;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = treasuryCheckoutFragment.ColorUtilsCompanion;
        if (acquisitionAnalyticsEventVO == null) {
            return null;
        }
        int i5 = i2 + 13;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        treasuryCheckoutFragment.getAnalytics().IsEnabledMessage(acquisitionAnalyticsEventVO);
        if (i6 != 0) {
            return null;
        }
        int i7 = 10 / 0;
        return null;
    }

    private final SafeObserver<AcquisitionState<AcquisitionScreenVO, AcquisitionErrorVO>> ToggleMessage() {
        int i = 2 % 2;
        SafeObserver<AcquisitionState<AcquisitionScreenVO, AcquisitionErrorVO>> safeObserver = new SafeObserver<>(new Function1() { // from class: br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 105;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                TreasuryCheckoutFragment treasuryCheckoutFragment = this.ColorUtils;
                AcquisitionState acquisitionState = (AcquisitionState) obj;
                if (i4 == 0) {
                    return TreasuryCheckoutFragment.IsEnabledMessageCompanion(treasuryCheckoutFragment, acquisitionState);
                }
                TreasuryCheckoutFragment.IsEnabledMessageCompanion(treasuryCheckoutFragment, acquisitionState);
                throw null;
            }
        });
        int i2 = WakelockPlusApi + 15;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return safeObserver;
    }

    private static final Unit ColorUtilsCompanion(TreasuryCheckoutFragment treasuryCheckoutFragment, AcquisitionState acquisitionState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 99;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasuryCheckoutFragment, "");
        Intrinsics.checkNotNullParameter(acquisitionState, "");
        FragmentTreasuryCheckoutBinding fragmentTreasuryCheckoutBinding = treasuryCheckoutFragment.IsEnabledMessageCompanion;
        if (fragmentTreasuryCheckoutBinding != null) {
            int i4 = Messages_gKt + 27;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 == 0) {
                ViewFlipper viewFlipper = fragmentTreasuryCheckoutBinding.IsEnabledMessage;
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            ViewFlipper viewFlipper2 = fragmentTreasuryCheckoutBinding.IsEnabledMessage;
            if (viewFlipper2 != null) {
                viewFlipper2.setDisplayedChild(acquisitionState.IsEnabledMessageCompanion());
            }
        }
        if (acquisitionState instanceof AcquisitionState.Error) {
            IsEnabledMessage(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), -126496537, 126496541, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{treasuryCheckoutFragment, (AcquisitionState.Error) acquisitionState}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
        } else if (acquisitionState instanceof AcquisitionState.Success) {
            IsEnabledMessage(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 380005314, -380005313, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{treasuryCheckoutFragment, (AcquisitionState.Success) acquisitionState}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        FragmentTreasuryCheckoutContentBinding fragmentTreasuryCheckoutContentBinding;
        View viewFindViewWithTag;
        AcquisitionState.Success success = (AcquisitionState.Success) objArr[0];
        TreasuryCheckoutFragment treasuryCheckoutFragment = (TreasuryCheckoutFragment) objArr[1];
        AcquisitionActionVO acquisitionActionVO = (AcquisitionActionVO) objArr[2];
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(success, "");
        Intrinsics.checkNotNullParameter(treasuryCheckoutFragment, "");
        Iterator<T> it = ((AcquisitionScreenVO) success.FlutterError()).getComponentsList().iterator();
        while (!(!it.hasNext())) {
            AcquisitionComponentVO acquisitionComponentVO = (AcquisitionComponentVO) it.next();
            FragmentTreasuryCheckoutBinding fragmentTreasuryCheckoutBinding = treasuryCheckoutFragment.IsEnabledMessageCompanion;
            if (fragmentTreasuryCheckoutBinding != null && (fragmentTreasuryCheckoutContentBinding = fragmentTreasuryCheckoutBinding.ColorUtilsCompanion) != null) {
                int i4 = WakelockPlusApi + 31;
                Messages_gKt = i4 % 128;
                int i5 = i4 % 2;
                LinearLayout linearLayout = fragmentTreasuryCheckoutContentBinding.ColorUtils;
                if (linearLayout != null && (viewFindViewWithTag = linearLayout.findViewWithTag(acquisitionComponentVO.getUniqueId())) != null) {
                    int i6 = Messages_gKt + 7;
                    WakelockPlusApi = i6 % 128;
                    if (i6 % 2 == 0) {
                        AcquisitionBaseStateHandleFragment.IsEnabledMessageCompanion(acquisitionComponentVO.getUniqueId(), viewFindViewWithTag, treasuryCheckoutFragment.ColorUtils());
                        int i7 = 21 / 0;
                    } else {
                        AcquisitionBaseStateHandleFragment.IsEnabledMessageCompanion(acquisitionComponentVO.getUniqueId(), viewFindViewWithTag, treasuryCheckoutFragment.ColorUtils());
                    }
                }
            }
        }
        TreasuryCheckoutViewModel.IsEnabledMessage(BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), new Object[]{treasuryCheckoutFragment.ColorUtils(), acquisitionActionVO}, 1006159626, -1006159624, BuildersKt.IsEnabledMessage());
        return Unit.INSTANCE;
    }

    private static final Unit IsEnabledMessage(TreasuryCheckoutFragment treasuryCheckoutFragment, double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 23;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasuryCheckoutFragment, "");
        Object[] objArr = {treasuryCheckoutFragment.ColorUtils(), Double.valueOf(d)};
        TreasuryCheckoutViewModel.IsEnabledMessage(BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), objArr, 1578554105, -1578554104, BuildersKt.IsEnabledMessage());
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 109;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x012e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtils(java.lang.Object[] r14) {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment.ColorUtils(java.lang.Object[]):java.lang.Object");
    }

    private static final Unit IsEnabledMessage(TreasuryCheckoutFragment treasuryCheckoutFragment, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(treasuryCheckoutFragment, "");
            treasuryCheckoutFragment.ColorUtils().ColorUtilsCompanion(acquisitionActionVO);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(treasuryCheckoutFragment, "");
        treasuryCheckoutFragment.ColorUtils().ColorUtilsCompanion(acquisitionActionVO);
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApi + 15;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 60 / 0;
        }
        return unit2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028 A[PHI: r3
      0x0028: PHI (r3v4 br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView) = 
      (r3v3 br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView)
      (r3v5 br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView)
     binds: [B:10:0x0026, B:7:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessage(java.lang.Object[] r6) {
        /*
            r0 = 0
            r1 = r6[r0]
            br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment r1 = (br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment) r1
            r2 = 1
            r6 = r6[r2]
            br.com.xpinc.acquisition.commons.layout.AcquisitionState$Error r6 = (br.com.xpinc.acquisition.commons.layout.AcquisitionState.Error) r6
            r2 = 2
            int r3 = r2 % r2
            br.com.xpinc.treasury.databinding.FragmentTreasuryCheckoutBinding r3 = r1.IsEnabledMessageCompanion
            if (r3 == 0) goto L4a
            int r4 = br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment.WakelockPlusApi
            int r4 = r4 + 21
            int r5 = r4 % 128
            br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment.Messages_gKt = r5
            int r4 = r4 % r2
            if (r4 == 0) goto L24
            br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView r3 = r3.IsEnabledMessageCompanion
            r4 = 52
            int r4 = r4 / r0
            if (r3 == 0) goto L4a
            goto L28
        L24:
            br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView r3 = r3.IsEnabledMessageCompanion
            if (r3 == 0) goto L4a
        L28:
            br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics r0 = r1.getAnalytics()
            r3.setAnalytics(r0)
            if (r6 == 0) goto L4a
            int r0 = br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment.Messages_gKt
            int r0 = r0 + 97
            int r4 = r0 % 128
            br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment.WakelockPlusApi = r4
            int r0 = r0 % r2
            java.lang.Object r0 = r6.IsEnabledMessage()
            br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO r0 = (br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO) r0
            if (r0 == 0) goto L4a
            br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment$$ExternalSyntheticLambda0 r4 = new br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment$$ExternalSyntheticLambda0
            r4.<init>()
            r3.IsEnabledMessageCompanion(r0, r4)
        L4a:
            if (r6 == 0) goto L69
            int r0 = br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment.Messages_gKt
            int r0 = r0 + 65
            int r3 = r0 % 128
            br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment.WakelockPlusApi = r3
            int r0 = r0 % r2
            java.lang.Throwable r6 = r6.ColorUtilsCompanion()
            if (r6 == 0) goto L69
            br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics r0 = r1.getAnalytics()
            br.com.xpinc.acquisition.analytics.model.AcquisitionSendErrorEventVO r1 = new br.com.xpinc.acquisition.analytics.model.AcquisitionSendErrorEventVO
            java.lang.String r2 = "InputValueScreen"
            r1.<init>(r6, r2)
            r0.ColorUtils(r1)
        L69:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment.IsEnabledMessage(java.lang.Object[]):java.lang.Object");
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        OnBackPressedDispatcher dispatcher = requireActivity().getDispatcher();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "");
        dispatcher.IsEnabledMessageCompanion(viewLifecycleOwner, new OnBackPressedCallback() { // from class: br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment$finishActivityOnBackPressed$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            {
                super(true);
            }

            @Override // androidx.view.OnBackPressedCallback
            public final void handleOnBackPressed() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 63;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                this.IsEnabledMessage.requireActivity().finish();
                int i5 = ColorUtils + 93;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = WakelockPlusApi + 69;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ColorUtilsCompanion(boolean p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        TreasuryMainViewModel treasuryMainViewModelColorUtilsCompanion = ColorUtilsCompanion();
        Boolean boolValueOf = Boolean.valueOf(p0);
        if (i3 == 0) {
            treasuryMainViewModelColorUtilsCompanion.IsEnabledMessage(boolValueOf);
        } else {
            treasuryMainViewModelColorUtilsCompanion.IsEnabledMessage(boolValueOf);
            int i4 = 67 / 0;
        }
    }

    private final void FlutterError(boolean p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion().ColorUtils(Boolean.valueOf(p0));
        if (i3 == 0) {
            throw null;
        }
    }

    private final void IsEnabledMessage(double p0, AcquisitionRiskGeniusBottomSheetVO p1) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils().FlutterError(p0, p1);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/treasury/checkout/presentation/TreasuryCheckoutFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        TreasuryCheckoutFragment treasuryCheckoutFragment = (TreasuryCheckoutFragment) objArr[0];
        AcquisitionActionVO acquisitionActionVO = (AcquisitionActionVO) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(treasuryCheckoutFragment, acquisitionActionVO);
        }
        IsEnabledMessage(treasuryCheckoutFragment, acquisitionActionVO);
        throw null;
    }

    public final void setAnalytics(IAcquisitionAnalytics iAcquisitionAnalytics) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 49;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iAcquisitionAnalytics, "");
        this.analytics = iAcquisitionAnalytics;
        if (i3 != 0) {
            int i4 = 35 / 0;
        }
        int i5 = WakelockPlusApi + 117;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(AcquisitionState.Success success, TreasuryCheckoutFragment treasuryCheckoutFragment, AcquisitionActionVO acquisitionActionVO) {
        return (Unit) IsEnabledMessage(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), -292491753, 292491755, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{success, treasuryCheckoutFragment, acquisitionActionVO}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
    }

    private final void FlutterError(AcquisitionState.Success<AcquisitionScreenVO> p0) {
        IsEnabledMessage(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 380005314, -380005313, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{this, p0}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
    }

    private final SafeObserver<AcquisitionEvent> ToggleMessageCompanion() {
        return (SafeObserver) IsEnabledMessage(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 2030282332, -2030282326, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{this}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
    }

    private final void IsEnabledMessageCompanion(AcquisitionState.Error<AcquisitionErrorVO> p0) {
        IsEnabledMessage(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), -126496537, 126496541, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{this, p0}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
    }

    private final void WakelockPlusApiCompanion() {
        IsEnabledMessage(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 2102254947, -2102254944, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{this}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
    }

    private final String FlutterError() {
        return (String) IsEnabledMessage(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 1400293012, -1400293007, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{this}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit ColorUtils(TreasuryCheckoutFragment treasuryCheckoutFragment, AcquisitionActionVO acquisitionActionVO) {
        return (Unit) IsEnabledMessage(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 1627927383, -1627927383, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{treasuryCheckoutFragment, acquisitionActionVO}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ String ColorUtils(TreasuryCheckoutFragment treasuryCheckoutFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError(treasuryCheckoutFragment);
        if (i3 != 0) {
            int i4 = 71 / 0;
        }
        int i5 = WakelockPlusApi + 93;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 16 / 0;
        }
        return strFlutterError;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(TreasuryCheckoutFragment treasuryCheckoutFragment, AcquisitionEvent acquisitionEvent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(treasuryCheckoutFragment, acquisitionEvent);
        int i4 = WakelockPlusApi + 15;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 47 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ Unit FlutterError(TreasuryCheckoutFragment treasuryCheckoutFragment, double d) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(treasuryCheckoutFragment, d);
        }
        IsEnabledMessage(treasuryCheckoutFragment, d);
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(TreasuryCheckoutFragment treasuryCheckoutFragment, AcquisitionState acquisitionState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(treasuryCheckoutFragment, acquisitionState);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(treasuryCheckoutFragment, acquisitionState);
        int i3 = Messages_gKt + 123;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(AcquisitionState.Success success, TreasuryCheckoutFragment treasuryCheckoutFragment, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 49;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return (Unit) IsEnabledMessage(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), -292491753, 292491755, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{success, treasuryCheckoutFragment, acquisitionActionVO}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AcquisitionComponentAdapter IsEnabledMessage(TreasuryCheckoutFragment treasuryCheckoutFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionComponentAdapter acquisitionComponentAdapterColorUtilsCompanion = ColorUtilsCompanion(treasuryCheckoutFragment);
        int i4 = WakelockPlusApi + 79;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionComponentAdapterColorUtilsCompanion;
    }
}
