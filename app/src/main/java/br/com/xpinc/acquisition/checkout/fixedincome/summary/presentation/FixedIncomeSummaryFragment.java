package br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewFlipper;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import br.com.xpinc.acquisition.analytics.domain.AcquisitionAnalyticsExtensionsKt;
import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventVO;
import br.com.xpinc.acquisition.analytics.model.AcquisitionComponentAnalyticsVO;
import br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics;
import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.base.model.events.AcquisitionEvent;
import br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeSuccessBinding;
import br.com.xpinc.acquisition.checkout.fixedincome.main.presentation.FixedIncomeMainViewModel;
import br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.mapper.FixedIncomeSummaryFooterButtonMapper;
import br.com.xpinc.acquisition.commons.layout.AcquisitionState;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import com.google.android.gms.internal.gtm.zznx;
import com.qualtrics.digital.AbstractC0374c;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 >2\u00020\u0001:\u0001>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J-\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J!\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00140\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00150\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010\u001c\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b\u001c\u0010#J\u001d\u0010\u0017\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00160$H\u0002¢\u0006\u0004\b\u0017\u0010%R\u0018\u0010\u001c\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010'R\u001b\u0010\u001a\u001a\u00020(8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010)\u001a\u0004\b\u001c\u0010*R\u001b\u0010\u001f\u001a\u00020+8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010,\u001a\u0004\b\u001f\u0010-R\u001b\u0010\u0017\u001a\u00020.8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010,\u001a\u0004\b\"\u0010/R\"\u00101\u001a\u0002008\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010="}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/presentation/FixedIncomeSummaryFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "", "onDestroyView", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "WakelockPlusApiCompanion", "WakelockPlusApi", "Lbr/com/xpinc/mobile/commons/livedata/SafeObserver;", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;", "IsEnabledMessage", "()Lbr/com/xpinc/mobile/commons/livedata/SafeObserver;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent;", "ColorUtils", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Success;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Success;)V", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$ScreenView;", "FlutterError", "(Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$ScreenView;)V", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "ColorUtilsCompanion", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)V", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Error;", "(Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Error;)V", "Lbr/com/xpinc/acquisition/checkout/fixedincome/databinding/FragmentFixedIncomeSuccessBinding;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/databinding/FragmentFixedIncomeSuccessBinding;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/presentation/FixedIncomeSummaryViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/presentation/FixedIncomeSummaryViewModel;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/FixedIncomeMainViewModel;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/FixedIncomeMainViewModel;", "", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "analytics", "Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "getAnalytics", "()Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "setAnalytics", "(Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;)V", "Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/presentation/mapper/FixedIncomeSummaryFooterButtonMapper;", "footerButtonMapper", "Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/presentation/mapper/FixedIncomeSummaryFooterButtonMapper;", "getFooterButtonMapper", "()Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/presentation/mapper/FixedIncomeSummaryFooterButtonMapper;", "setFooterButtonMapper", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/presentation/mapper/FixedIncomeSummaryFooterButtonMapper;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeSummaryFragment extends BaseMvvmFragment {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment$$ExternalSyntheticLambda0
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 125;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Object[] objArr = {this.IsEnabledMessage};
            String str = (String) FixedIncomeSummaryFragment.ColorUtils(DigestSignatureSpi.SHA512_256.ColorUtils(), -1350453258, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), 1350453261, objArr);
            int i4 = ColorUtilsCompanion + 71;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }
    });

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private FragmentFixedIncomeSuccessBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FragmentViewModelDelegate ColorUtils;

    @Inject
    public IAcquisitionAnalytics analytics;

    @Inject
    public FixedIncomeSummaryFooterButtonMapper footerButtonMapper;
    static final /* synthetic */ KProperty<Object>[] FlutterError = {Reflection.property1(new PropertyReference1Impl(FixedIncomeSummaryFragment.class, "successViewModel", "getSuccessViewModel()Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/presentation/FixedIncomeSummaryViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i2;
        int i8 = ~i4;
        int i9 = ~(i7 | i8);
        int i10 = ~(i7 | i6);
        int i11 = ~i6;
        int i12 = i11 | i2;
        int i13 = ~(i4 | i12);
        int i14 = i9 | i10 | i13;
        int i15 = i13 | (~(i7 | i11 | i8));
        int i16 = (~i12) | i10;
        int i17 = i2 + i6 + i3 + ((-573665793) * i5) + ((-1595597844) * i);
        int i18 = i17 * i17;
        int i19 = ((-1787860089) * i2) + 959184896 + (1033409659 * i6) + ((-1473697548) * i14) + (1473697548 * i15) + ((-1410634874) * i16) + ((-377225216) * i3) + (1316749312 * i5) + (833617920 * i) + (497221632 * i18);
        int i20 = ((i2 * 2143800573) - 1595758) + (i6 * 2143800249) + (i14 * (-324)) + (i15 * 324) + (i16 * 162) + (i3 * 2143800411) + (i5 * 1405922725) + (i * (-1943733020)) + (i18 * 1827733504);
        int i21 = i19 + (i20 * i20 * (-911933440));
        if (i21 == 1) {
            FixedIncomeSummaryFragment fixedIncomeSummaryFragment = (FixedIncomeSummaryFragment) objArr[0];
            AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = (AcquisitionAnalyticsEventVO) objArr[1];
            int i22 = 2 % 2;
            int i23 = ToggleMessageCompanion + 85;
            Messages_gKt = i23 % 128;
            int i24 = i23 % 2;
            fixedIncomeSummaryFragment.getAnalytics().IsEnabledMessage(acquisitionAnalyticsEventVO);
            int i25 = Messages_gKt + 43;
            ToggleMessageCompanion = i25 % 128;
            int i26 = i25 % 2;
            return null;
        }
        if (i21 == 2) {
            return ColorUtilsCompanion(objArr);
        }
        if (i21 == 3) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i21 == 4) {
            FixedIncomeSummaryFragment fixedIncomeSummaryFragment2 = (FixedIncomeSummaryFragment) objArr[0];
            int i27 = 2 % 2;
            int i28 = ToggleMessageCompanion + 39;
            Messages_gKt = i28 % 128;
            int i29 = i28 % 2;
            Intrinsics.checkNotNullParameter(fixedIncomeSummaryFragment2, "");
            FragmentActivity activity = fixedIncomeSummaryFragment2.getActivity();
            if (activity != null) {
                int i30 = Messages_gKt + 29;
                ToggleMessageCompanion = i30 % 128;
                int i31 = i30 % 2;
                activity.finish();
            }
            return Unit.INSTANCE;
        }
        if (i21 == 5) {
            return FlutterError(objArr);
        }
        FixedIncomeSummaryFragment fixedIncomeSummaryFragment3 = (FixedIncomeSummaryFragment) objArr[0];
        AcquisitionActionVO acquisitionActionVO = (AcquisitionActionVO) objArr[1];
        int i32 = 2 % 2;
        int i33 = Messages_gKt + 91;
        ToggleMessageCompanion = i33 % 128;
        int i34 = i33 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeSummaryFragment3, "");
        fixedIncomeSummaryFragment3.FlutterError().ColorUtils().setValue(acquisitionActionVO);
        Unit unit = Unit.INSTANCE;
        int i35 = ToggleMessageCompanion + 51;
        Messages_gKt = i35 % 128;
        int i36 = i35 % 2;
        return unit;
    }

    public FixedIncomeSummaryFragment() {
        final FixedIncomeSummaryFragment fixedIncomeSummaryFragment = this;
        this.ColorUtils = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(FixedIncomeSummaryViewModel.class), fixedIncomeSummaryFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment$special$$inlined$appViewModel$1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 37;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = fixedIncomeSummaryFragment.getFactory();
                int i4 = IsEnabledMessage + 5;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 11;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    ColorUtilsCompanion();
                    throw null;
                }
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i3 = IsEnabledMessageCompanion + 15;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    return daggerViewModelFactoryColorUtilsCompanion;
                }
                throw null;
            }
        });
        final FixedIncomeSummaryFragment fixedIncomeSummaryFragment2 = this;
        this.FlutterError = FragmentViewModelLazyKt.IsEnabledMessage(fixedIncomeSummaryFragment2, Reflection.getOrCreateKotlinClass(FixedIncomeMainViewModel.class), new Function0<ViewModelStore>() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment$special$$inlined$activityViewModels$default$1
            private static int $ColorUtils = 0;
            private static int $IsEnabledMessageCompanion = 1;

            public final ViewModelStore FlutterError() {
                int i = 2 % 2;
                int i2 = $ColorUtils + 67;
                $IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    FragmentActivity fragmentActivityRequireActivity = fixedIncomeSummaryFragment2.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity.getStore(), "");
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                FragmentActivity fragmentActivityRequireActivity2 = fixedIncomeSummaryFragment2.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "");
                ViewModelStore store = fragmentActivityRequireActivity2.getStore();
                Intrinsics.checkNotNullExpressionValue(store, "");
                int i3 = $IsEnabledMessageCompanion + 67;
                $ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return store;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelStore invoke() {
                int i = 2 % 2;
                int i2 = $ColorUtils + 103;
                $IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                ViewModelStore viewModelStoreFlutterError = FlutterError();
                int i4 = $IsEnabledMessageCompanion + 31;
                $ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return viewModelStoreFlutterError;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            {
                super(0);
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment$special$$inlined$activityViewModels$default$2
            private static int $ColorUtils = 0;
            private static int $IsEnabledMessageCompanion = 1;

            public final ViewModelProvider.Factory ColorUtils() {
                int i = 2 % 2;
                int i2 = $IsEnabledMessageCompanion + 103;
                $ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                FragmentActivity fragmentActivityRequireActivity = fixedIncomeSummaryFragment2.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
                ViewModelProvider.Factory defaultViewModelProviderFactory = fragmentActivityRequireActivity.getDefaultViewModelProviderFactory();
                int i4 = $IsEnabledMessageCompanion + 31;
                $ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return defaultViewModelProviderFactory;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = $ColorUtils + 1;
                $IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryColorUtils = ColorUtils();
                int i4 = $IsEnabledMessageCompanion + 111;
                $ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return factoryColorUtils;
            }

            {
                super(0);
            }
        });
    }

    public static final /* synthetic */ FixedIncomeMainViewModel IsEnabledMessage(FixedIncomeSummaryFragment fixedIncomeSummaryFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeMainViewModel fixedIncomeMainViewModelFlutterError = fixedIncomeSummaryFragment.FlutterError();
        if (i3 != 0) {
            int i4 = 53 / 0;
        }
        int i5 = Messages_gKt + 69;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return fixedIncomeMainViewModelFlutterError;
    }

    static {
        int i = ToggleMessage + 87;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    private final FixedIncomeSummaryViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeSummaryViewModel fixedIncomeSummaryViewModel = (FixedIncomeSummaryViewModel) this.ColorUtils.FlutterError(this, FlutterError[0]);
        int i4 = Messages_gKt + 3;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return fixedIncomeSummaryViewModel;
    }

    private final FixedIncomeMainViewModel FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeMainViewModel fixedIncomeMainViewModel = (FixedIncomeMainViewModel) this.FlutterError.getValue();
        int i4 = Messages_gKt + 25;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return fixedIncomeMainViewModel;
    }

    private final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) this.IsEnabledMessage.getValue();
        int i4 = ToggleMessageCompanion + 89;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    private static final String ColorUtilsCompanion(FixedIncomeSummaryFragment fixedIncomeSummaryFragment) {
        int i = 2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(fixedIncomeSummaryFragment, "");
        Bundle arguments = fixedIncomeSummaryFragment.getArguments();
        String string = arguments != null ? arguments.getString("URL_PATH_EXTRA") : null;
        if (string == null) {
            int i2 = ToggleMessageCompanion + 41;
            Messages_gKt = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 84 / 0;
            }
        } else {
            str = string;
        }
        int i4 = ToggleMessageCompanion + 41;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final IAcquisitionAnalytics getAnalytics() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IAcquisitionAnalytics iAcquisitionAnalytics = this.analytics;
        if (iAcquisitionAnalytics != null) {
            return iAcquisitionAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = Messages_gKt + 23;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 46 / 0;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if ((r1 % 2) == 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
        r1 = br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment.Messages_gKt + 75;
        br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment.ToggleMessageCompanion = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if ((r1 % 2) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0037, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r1 = r1 + 39;
        br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment.ToggleMessageCompanion = r1 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.mapper.FixedIncomeSummaryFooterButtonMapper getFooterButtonMapper() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment.Messages_gKt
            int r2 = r1 + 73
            int r3 = r2 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment.ToggleMessageCompanion = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 != 0) goto L17
            br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.mapper.FixedIncomeSummaryFooterButtonMapper r2 = r5.footerButtonMapper
            r4 = 7
            int r4 = r4 / 0
            if (r2 == 0) goto L26
            goto L1b
        L17:
            br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.mapper.FixedIncomeSummaryFooterButtonMapper r2 = r5.footerButtonMapper
            if (r2 == 0) goto L26
        L1b:
            int r1 = r1 + 39
            int r4 = r1 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment.ToggleMessageCompanion = r4
            int r1 = r1 % r0
            if (r1 == 0) goto L25
            return r2
        L25:
            throw r3
        L26:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment.Messages_gKt
            int r1 = r1 + 75
            int r2 = r1 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L37
            return r3
        L37:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment.getFooterButtonMapper():br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.mapper.FixedIncomeSummaryFooterButtonMapper");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.IsEnabledMessageCompanion = null;
        int i4 = Messages_gKt + 125;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        ViewFlipper viewFlipperColorUtils;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion = FragmentFixedIncomeSuccessBinding.FlutterError(p0, p1);
        FlutterError().ToggleMessageCompanion().setValue(Boolean.TRUE);
        FixedIncomeMainViewModel.IsEnabledMessage(AbstractC0374c.IsEnabledMessage(), -620294393, 620294393, new Object[]{FlutterError()}, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage());
        FlutterError().WakelockPlusApiCompanion();
        FragmentFixedIncomeSuccessBinding fragmentFixedIncomeSuccessBinding = this.IsEnabledMessageCompanion;
        if (fragmentFixedIncomeSuccessBinding != null) {
            int i2 = ToggleMessageCompanion + 107;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            viewFlipperColorUtils = fragmentFixedIncomeSuccessBinding.ColorUtils();
            if (i3 != 0) {
                int i4 = 5 / 0;
            }
        } else {
            viewFlipperColorUtils = null;
        }
        ViewFlipper viewFlipper = viewFlipperColorUtils;
        int i5 = Messages_gKt + 105;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return viewFlipper;
        }
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        WakelockPlusApiCompanion();
        int i4 = Messages_gKt + 125;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 21;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi();
        int i4 = ToggleMessageCompanion + 43;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 52 / 0;
        }
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion().FlutterError().observe(getViewLifecycleOwner(), IsEnabledMessage());
        IsEnabledMessageCompanion().IsEnabledMessage().observe(getViewLifecycleOwner(), ColorUtils());
        int i4 = ToggleMessageCompanion + 75;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 96 / 0;
        }
    }

    private final SafeObserver<AcquisitionState<AcquisitionScreenVO, AcquisitionErrorVO>> IsEnabledMessage() {
        int i = 2 % 2;
        SafeObserver<AcquisitionState<AcquisitionScreenVO, AcquisitionErrorVO>> safeObserver = new SafeObserver<>(new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 73;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.ColorUtilsCompanion, (AcquisitionState) obj};
                Unit unit = (Unit) FixedIncomeSummaryFragment.ColorUtils(DigestSignatureSpi.SHA512_256.ColorUtils(), -197764291, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), 197764296, objArr);
                int i5 = FlutterError + 33;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        });
        int i2 = ToggleMessageCompanion + 125;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return safeObserver;
    }

    private static final Unit ColorUtilsCompanion(FixedIncomeSummaryFragment fixedIncomeSummaryFragment, AcquisitionState acquisitionState) {
        ViewFlipper viewFlipper;
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(fixedIncomeSummaryFragment, "");
            Intrinsics.checkNotNullParameter(acquisitionState, "");
            FragmentFixedIncomeSuccessBinding fragmentFixedIncomeSuccessBinding = fixedIncomeSummaryFragment.IsEnabledMessageCompanion;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(fixedIncomeSummaryFragment, "");
        Intrinsics.checkNotNullParameter(acquisitionState, "");
        FragmentFixedIncomeSuccessBinding fragmentFixedIncomeSuccessBinding2 = fixedIncomeSummaryFragment.IsEnabledMessageCompanion;
        if (fragmentFixedIncomeSuccessBinding2 != null && (viewFlipper = fragmentFixedIncomeSuccessBinding2.FlutterError) != null) {
            viewFlipper.setDisplayedChild(acquisitionState.IsEnabledMessageCompanion());
        }
        if (acquisitionState instanceof AcquisitionState.Error) {
            fixedIncomeSummaryFragment.IsEnabledMessage((AcquisitionState.Error<AcquisitionErrorVO>) acquisitionState);
        } else if (acquisitionState instanceof AcquisitionState.Success) {
            int i3 = Messages_gKt + 3;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                fixedIncomeSummaryFragment.IsEnabledMessageCompanion((AcquisitionState.Success<AcquisitionScreenVO>) acquisitionState);
                int i4 = 49 / 0;
            } else {
                fixedIncomeSummaryFragment.IsEnabledMessageCompanion((AcquisitionState.Success<AcquisitionScreenVO>) acquisitionState);
            }
        }
        return Unit.INSTANCE;
    }

    private final SafeObserver<AcquisitionEvent> ColorUtils() {
        int i = 2 % 2;
        SafeObserver<AcquisitionEvent> safeObserver = new SafeObserver<>(new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 117;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    FixedIncomeSummaryFragment.IsEnabledMessage(this.IsEnabledMessageCompanion, (AcquisitionEvent) obj);
                    throw null;
                }
                Unit unitIsEnabledMessage = FixedIncomeSummaryFragment.IsEnabledMessage(this.IsEnabledMessageCompanion, (AcquisitionEvent) obj);
                int i4 = IsEnabledMessage + 7;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ToggleMessageCompanion + 81;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return safeObserver;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        FixedIncomeSummaryFragment fixedIncomeSummaryFragment = (FixedIncomeSummaryFragment) objArr[0];
        AcquisitionEvent acquisitionEvent = (AcquisitionEvent) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeSummaryFragment, "");
        Intrinsics.checkNotNullParameter(acquisitionEvent, "");
        if (acquisitionEvent instanceof AcquisitionEvent.RequestScreen) {
            int i2 = Messages_gKt + 95;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            FixedIncomeSummaryViewModel.ColorUtils(zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils(), new Object[]{fixedIncomeSummaryFragment.IsEnabledMessageCompanion(), fixedIncomeSummaryFragment.ColorUtilsCompanion()}, -1184921467, 1184921468);
        } else if (acquisitionEvent instanceof AcquisitionEvent.ActionEvent) {
            fixedIncomeSummaryFragment.FlutterError().ColorUtils().setValue(((AcquisitionEvent.ActionEvent) acquisitionEvent).getAction());
        } else if (acquisitionEvent instanceof AcquisitionEvent.Analytics.ScreenView) {
            fixedIncomeSummaryFragment.FlutterError((AcquisitionEvent.Analytics.ScreenView) acquisitionEvent);
        } else {
            if (!(acquisitionEvent instanceof AcquisitionEvent.Analytics.Ecommerce)) {
                return Unit.INSTANCE;
            }
            int i4 = ToggleMessageCompanion + 21;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                Object[] objArr2 = {fixedIncomeSummaryFragment, ((AcquisitionEvent.Analytics.Ecommerce) acquisitionEvent).getEvent()};
                ColorUtils(DigestSignatureSpi.SHA512_256.ColorUtils(), 790962201, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), -790962200, objArr2);
                int i5 = 31 / 0;
            } else {
                Object[] objArr3 = {fixedIncomeSummaryFragment, ((AcquisitionEvent.Analytics.Ecommerce) acquisitionEvent).getEvent()};
                ColorUtils(DigestSignatureSpi.SHA512_256.ColorUtils(), 790962201, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), -790962200, objArr3);
            }
        }
        fixedIncomeSummaryFragment.IsEnabledMessageCompanion().IsEnabledMessage().setValue(AcquisitionEvent.Idle.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final Unit ColorUtils(FixedIncomeSummaryFragment fixedIncomeSummaryFragment, Pair pair) {
        AcquisitionAnalyticsEventVO selectContent;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 43;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeSummaryFragment, "");
        Intrinsics.checkNotNullParameter(pair, "");
        fixedIncomeSummaryFragment.FlutterError().ColorUtils().setValue(pair.getFirst());
        AcquisitionComponentAnalyticsVO acquisitionComponentAnalyticsVO = (AcquisitionComponentAnalyticsVO) pair.getSecond();
        if (acquisitionComponentAnalyticsVO != null) {
            selectContent = acquisitionComponentAnalyticsVO.getSelectContent();
        } else {
            int i4 = ToggleMessageCompanion + 101;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            selectContent = null;
        }
        fixedIncomeSummaryFragment.IsEnabledMessageCompanion(selectContent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessageCompanion(br.com.xpinc.acquisition.commons.layout.AcquisitionState.Success<br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO> r8) {
        /*
            Method dump skipped, instruction units count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment.IsEnabledMessageCompanion(br.com.xpinc.acquisition.commons.layout.AcquisitionState$Success):void");
    }

    private final void FlutterError(AcquisitionEvent.Analytics.ScreenView p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 95;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        getAnalytics().IsEnabledMessage(AcquisitionAnalyticsExtensionsKt.ColorUtils(this, p0.getEvent()));
        int i4 = ToggleMessageCompanion + 99;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion(AcquisitionAnalyticsEventVO p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        if (i2 % 2 == 0) {
            int i4 = 19 / 0;
            if (p0 == null) {
                return;
            }
        } else if (p0 == null) {
            return;
        }
        int i5 = i3 + 111;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        IAcquisitionAnalytics analytics = getAnalytics();
        FixedIncomeSummaryFragment fixedIncomeSummaryFragment = this;
        if (i6 == 0) {
            analytics.IsEnabledMessage(AcquisitionAnalyticsExtensionsKt.ColorUtils(fixedIncomeSummaryFragment, p0));
            return;
        }
        analytics.IsEnabledMessage(AcquisitionAnalyticsExtensionsKt.ColorUtils(fixedIncomeSummaryFragment, p0));
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(FixedIncomeSummaryFragment fixedIncomeSummaryFragment, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(fixedIncomeSummaryFragment, "");
            fixedIncomeSummaryFragment.IsEnabledMessageCompanion().ColorUtilsCompanion(acquisitionActionVO);
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(fixedIncomeSummaryFragment, "");
        fixedIncomeSummaryFragment.IsEnabledMessageCompanion().ColorUtilsCompanion(acquisitionActionVO);
        Unit unit2 = Unit.INSTANCE;
        int i3 = Messages_gKt + 27;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020 A[PHI: r1
      0x0020: PHI (r1v5 br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView) = 
      (r1v4 br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView)
      (r1v6 br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView)
     binds: [B:10:0x001e, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage(br.com.xpinc.acquisition.commons.layout.AcquisitionState.Error<br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO> r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeSuccessBinding r1 = r5.IsEnabledMessageCompanion
            r2 = 0
            if (r1 == 0) goto L54
            int r3 = br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment.ToggleMessageCompanion
            int r3 = r3 + 57
            int r4 = r3 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment.Messages_gKt = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L1c
            br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView r1 = r1.ColorUtils
            r3 = 66
            int r3 = r3 / 0
            if (r1 == 0) goto L54
            goto L20
        L1c:
            br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView r1 = r1.ColorUtils
            if (r1 == 0) goto L54
        L20:
            int r3 = br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment.Messages_gKt
            int r3 = r3 + 123
            int r4 = r3 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment.ToggleMessageCompanion = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L43
            br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics r3 = r5.getAnalytics()
            r1.setAnalytics(r3)
            java.lang.Object r3 = r6.IsEnabledMessage()
            br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO r3 = (br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO) r3
            if (r3 == 0) goto L54
            br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment$$ExternalSyntheticLambda2 r4 = new br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment$$ExternalSyntheticLambda2
            r4.<init>()
            r1.IsEnabledMessageCompanion(r3, r4)
            goto L54
        L43:
            br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics r0 = r5.getAnalytics()
            r1.setAnalytics(r0)
            java.lang.Object r6 = r6.IsEnabledMessage()
            br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO r6 = (br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO) r6
            r2.hashCode()
            throw r2
        L54:
            java.lang.Throwable r6 = r6.ColorUtilsCompanion()
            if (r6 == 0) goto L68
            br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics r1 = r5.getAnalytics()
            br.com.xpinc.acquisition.analytics.model.AcquisitionSendErrorEventVO r3 = new br.com.xpinc.acquisition.analytics.model.AcquisitionSendErrorEventVO
            java.lang.String r4 = "SuccessScreen"
            r3.<init>(r6, r4)
            r1.ColorUtils(r3)
        L68:
            int r6 = br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment.ToggleMessageCompanion
            int r6 = r6 + 117
            int r1 = r6 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment.Messages_gKt = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L74
            return
        L74:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment.IsEnabledMessage(br.com.xpinc.acquisition.commons.layout.AcquisitionState$Error):void");
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/presentation/FixedIncomeSummaryFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        FixedIncomeSummaryFragment fixedIncomeSummaryFragment = (FixedIncomeSummaryFragment) objArr[0];
        AcquisitionState acquisitionState = (AcquisitionState) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(fixedIncomeSummaryFragment, acquisitionState);
        }
        ColorUtilsCompanion(fixedIncomeSummaryFragment, acquisitionState);
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        FixedIncomeSummaryFragment fixedIncomeSummaryFragment = (FixedIncomeSummaryFragment) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(fixedIncomeSummaryFragment);
        }
        ColorUtilsCompanion(fixedIncomeSummaryFragment);
        throw null;
    }

    public final void setFooterButtonMapper(FixedIncomeSummaryFooterButtonMapper fixedIncomeSummaryFooterButtonMapper) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeSummaryFooterButtonMapper, "");
        this.footerButtonMapper = fixedIncomeSummaryFooterButtonMapper;
        int i4 = Messages_gKt + 109;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setAnalytics(IAcquisitionAnalytics iAcquisitionAnalytics) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 21;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iAcquisitionAnalytics, "");
        this.analytics = iAcquisitionAnalytics;
        int i4 = ToggleMessageCompanion + 113;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(FixedIncomeSummaryFragment fixedIncomeSummaryFragment) {
        Object[] objArr = {fixedIncomeSummaryFragment};
        return (Unit) ColorUtils(DigestSignatureSpi.SHA512_256.ColorUtils(), 1276012980, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), -1276012976, objArr);
    }

    private static final Unit ColorUtils(FixedIncomeSummaryFragment fixedIncomeSummaryFragment, AcquisitionActionVO acquisitionActionVO) {
        Object[] objArr = {fixedIncomeSummaryFragment, acquisitionActionVO};
        return (Unit) ColorUtils(DigestSignatureSpi.SHA512_256.ColorUtils(), -350692754, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), 350692754, objArr);
    }

    private static final Unit ColorUtilsCompanion(FixedIncomeSummaryFragment fixedIncomeSummaryFragment, AcquisitionEvent acquisitionEvent) {
        Object[] objArr = {fixedIncomeSummaryFragment, acquisitionEvent};
        return (Unit) ColorUtils(DigestSignatureSpi.SHA512_256.ColorUtils(), -1313375539, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), 1313375541, objArr);
    }

    private final void ColorUtilsCompanion(AcquisitionAnalyticsEventVO p0) {
        int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
        ColorUtils(DigestSignatureSpi.SHA512_256.ColorUtils(), 790962201, DigestSignatureSpi.SHA512_256.ColorUtils(), iColorUtils, DigestSignatureSpi.SHA512_256.ColorUtils(), -790962200, new Object[]{this, p0});
    }

    public static /* synthetic */ Unit FlutterError(FixedIncomeSummaryFragment fixedIncomeSummaryFragment, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 45;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(fixedIncomeSummaryFragment, acquisitionActionVO);
        }
        IsEnabledMessageCompanion(fixedIncomeSummaryFragment, acquisitionActionVO);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(FixedIncomeSummaryFragment fixedIncomeSummaryFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        Messages_gKt = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[1];
        if (i2 % 2 != 0) {
            objArr[0] = fixedIncomeSummaryFragment;
            int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
            throw null;
        }
        objArr[0] = fixedIncomeSummaryFragment;
        int iColorUtils2 = DigestSignatureSpi.SHA512_256.ColorUtils();
        Unit unit = (Unit) ColorUtils(DigestSignatureSpi.SHA512_256.ColorUtils(), 1276012980, DigestSignatureSpi.SHA512_256.ColorUtils(), iColorUtils2, DigestSignatureSpi.SHA512_256.ColorUtils(), -1276012976, objArr);
        int i3 = ToggleMessageCompanion + 125;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(FixedIncomeSummaryFragment fixedIncomeSummaryFragment, Pair pair) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(fixedIncomeSummaryFragment, pair);
        if (i3 == 0) {
            int i4 = 62 / 0;
        }
        int i5 = Messages_gKt + 39;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return unitColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(FixedIncomeSummaryFragment fixedIncomeSummaryFragment, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 37;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
        Unit unit = (Unit) ColorUtils(DigestSignatureSpi.SHA512_256.ColorUtils(), -350692754, DigestSignatureSpi.SHA512_256.ColorUtils(), iColorUtils, DigestSignatureSpi.SHA512_256.ColorUtils(), 350692754, new Object[]{fixedIncomeSummaryFragment, acquisitionActionVO});
        int i4 = Messages_gKt + 103;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessage(FixedIncomeSummaryFragment fixedIncomeSummaryFragment, AcquisitionEvent acquisitionEvent) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 21;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Object[] objArr = {fixedIncomeSummaryFragment, acquisitionEvent};
            return (Unit) ColorUtils(DigestSignatureSpi.SHA512_256.ColorUtils(), -1313375539, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), 1313375541, objArr);
        }
        Object[] objArr2 = {fixedIncomeSummaryFragment, acquisitionEvent};
        int i3 = 79 / 0;
        return (Unit) ColorUtils(DigestSignatureSpi.SHA512_256.ColorUtils(), -1313375539, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), 1313375541, objArr2);
    }

    public static /* synthetic */ String ColorUtils(FixedIncomeSummaryFragment fixedIncomeSummaryFragment) {
        Object[] objArr = {fixedIncomeSummaryFragment};
        return (String) ColorUtils(DigestSignatureSpi.SHA512_256.ColorUtils(), -1350453258, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), 1350453261, objArr);
    }

    public static /* synthetic */ Unit FlutterError(FixedIncomeSummaryFragment fixedIncomeSummaryFragment, AcquisitionState acquisitionState) {
        Object[] objArr = {fixedIncomeSummaryFragment, acquisitionState};
        return (Unit) ColorUtils(DigestSignatureSpi.SHA512_256.ColorUtils(), -197764291, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), 197764296, objArr);
    }
}
