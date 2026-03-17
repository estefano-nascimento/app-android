package br.com.xpinc.treasury.summary.presentation;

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
import br.com.xpinc.acquisition.commons.layout.AcquisitionState;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl_Factory;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import br.com.xpinc.treasury.databinding.FragmentTreasurySummaryBinding;
import br.com.xpinc.treasury.main.presentation.TreasuryMainViewModel;
import br.com.xpinc.treasury.summary.presentation.mapper.TreasurySummaryFooterButtonMapper;
import com.appsamurai.storyly.storylypresenter.storylylayer.x;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.ktor.client.request.BuildersKt;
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

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 B2\u00020\u0001:\u0001BB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J-\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J!\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00130\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00140\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001b\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b\"\u0010!J\u001d\u0010$\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00150#H\u0002¢\u0006\u0004\b$\u0010%R\u0018\u0010$\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010'R\u001b\u0010+\u001a\u00020(8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010)\u001a\u0004\b\u001b\u0010*R\u001b\u0010\u001b\u001a\u00020,8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010-\u001a\u0004\b+\u0010.R\u001b\u0010\"\u001a\u00020/8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b \u00101R\u001b\u0010 \u001a\u0002028CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b \u0010-\u001a\u0004\b$\u00103R\u001b\u0010\u0011\u001a\u00020/8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b+\u0010-\u001a\u0004\b\"\u00101R\"\u00105\u001a\u0002048\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A"}, d2 = {"Lbr/com/xpinc/treasury/summary/presentation/TreasurySummaryFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "", "onDestroyView", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "WakelockPlusApi", "Lbr/com/xpinc/mobile/commons/livedata/SafeObserver;", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;", "ToggleMessage", "()Lbr/com/xpinc/mobile/commons/livedata/SafeObserver;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Success;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Success;)V", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$ScreenView;", "(Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$ScreenView;)V", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)V", "ColorUtils", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Error;", "FlutterError", "(Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Error;)V", "Lbr/com/xpinc/treasury/databinding/FragmentTreasurySummaryBinding;", "Lbr/com/xpinc/treasury/databinding/FragmentTreasurySummaryBinding;", "Lbr/com/xpinc/treasury/summary/presentation/TreasurySummaryViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xpinc/treasury/summary/presentation/TreasurySummaryViewModel;", "ColorUtilsCompanion", "Lbr/com/xpinc/treasury/main/presentation/TreasuryMainViewModel;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/treasury/main/presentation/TreasuryMainViewModel;", "", "Messages_gKt", "()Ljava/lang/String;", "", "()D", "Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "analytics", "Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "getAnalytics", "()Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "setAnalytics", "(Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;)V", "Lbr/com/xpinc/treasury/summary/presentation/mapper/TreasurySummaryFooterButtonMapper;", "footerButtonMapper", "Lbr/com/xpinc/treasury/summary/presentation/mapper/TreasurySummaryFooterButtonMapper;", "getFooterButtonMapper", "()Lbr/com/xpinc/treasury/summary/presentation/mapper/TreasurySummaryFooterButtonMapper;", "setFooterButtonMapper", "(Lbr/com/xpinc/treasury/summary/presentation/mapper/TreasurySummaryFooterButtonMapper;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasurySummaryFragment extends BaseMvvmFragment {
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.property1(new PropertyReference1Impl(TreasurySummaryFragment.class, "successViewModel", "getSuccessViewModel()Lbr/com/xpinc/treasury/summary/presentation/TreasurySummaryViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private FragmentTreasurySummaryBinding FlutterError;
    private final Lazy IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final FragmentViewModelDelegate ColorUtilsCompanion;

    @Inject
    public IAcquisitionAnalytics analytics;

    @Inject
    public TreasurySummaryFooterButtonMapper footerButtonMapper;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.treasury.summary.presentation.TreasurySummaryFragment$$ExternalSyntheticLambda3
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 69;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = (String) TreasurySummaryFragment.ColorUtils(-157908769, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 157908771, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{this.IsEnabledMessage});
            int i4 = FlutterError + 29;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    });
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.treasury.summary.presentation.TreasurySummaryFragment$$ExternalSyntheticLambda4
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 107;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Double dValueOf = Double.valueOf(TreasurySummaryFragment.FlutterError(this.ColorUtilsCompanion));
            int i4 = FlutterError + 81;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return dValueOf;
        }
    });

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy WakelockPlusApi = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.treasury.summary.presentation.TreasurySummaryFragment$$ExternalSyntheticLambda5
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 21;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            String strIsEnabledMessage = TreasurySummaryFragment.IsEnabledMessage(this.IsEnabledMessage);
            int i4 = ColorUtils + 119;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return strIsEnabledMessage;
        }
    });

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i;
        int i8 = (~(i7 | i3)) | i4;
        int i9 = ~i4;
        int i10 = ~(i7 | i9);
        int i11 = ~i3;
        int i12 = i10 | (~(i9 | i11));
        int i13 = (~(i3 | i9)) | (~(i7 | i11));
        int i14 = i + i4 + i2 + (417615942 * i5) + (566850886 * i6);
        int i15 = i14 * i14;
        int i16 = ((-370608051) * i) + 147849216 + ((-2147356519) * i4) + (i8 * 1776748468) + (i12 * 1776748468) + (1776748468 * i13) + (1406140416 * i2) + ((-354418688) * i5) + ((-85983232) * i6) + ((-608960512) * i15);
        int i17 = (i * (-1357469509)) + 140661806 + (i4 * (-1357469617)) + (i8 * 108) + (i12 * 108) + (i13 * 108) + (i2 * (-1357469401)) + (i5 * 1137340586) + (i6 * 304092074) + (i15 * 1282146304);
        switch (i16 + (i17 * i17 * 1158414336)) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return ColorUtilsCompanion(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return ToggleMessage(objArr);
            case 6:
                return WakelockPlusApiCompanion(objArr);
            default:
                return FlutterError(objArr);
        }
    }

    public TreasurySummaryFragment() {
        final TreasurySummaryFragment treasurySummaryFragment = this;
        this.ColorUtilsCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(TreasurySummaryViewModel.class), treasurySummaryFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.treasury.summary.presentation.TreasurySummaryFragment$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                DaggerViewModelFactory factory;
                int i = 2 % 2;
                int i2 = ColorUtils + 61;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    factory = treasurySummaryFragment.getFactory();
                    int i3 = 21 / 0;
                } else {
                    factory = treasurySummaryFragment.getFactory();
                }
                int i4 = ColorUtils + 21;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 27;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i4 = ColorUtilsCompanion + 19;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return daggerViewModelFactoryColorUtilsCompanion;
                }
                throw null;
            }
        });
        final TreasurySummaryFragment treasurySummaryFragment2 = this;
        this.IsEnabledMessageCompanion = FragmentViewModelLazyKt.IsEnabledMessage(treasurySummaryFragment2, Reflection.getOrCreateKotlinClass(TreasuryMainViewModel.class), new Function0<ViewModelStore>() { // from class: br.com.xpinc.treasury.summary.presentation.TreasurySummaryFragment$special$$inlined$activityViewModels$default$1
            private static int $ColorUtils = 1;
            private static int $ColorUtilsCompanion;

            public final ViewModelStore ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = $ColorUtils + 7;
                $ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    FragmentActivity fragmentActivityRequireActivity = treasurySummaryFragment2.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity.getStore(), "");
                    throw null;
                }
                FragmentActivity fragmentActivityRequireActivity2 = treasurySummaryFragment2.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "");
                ViewModelStore store = fragmentActivityRequireActivity2.getStore();
                Intrinsics.checkNotNullExpressionValue(store, "");
                return store;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelStore invoke() {
                ViewModelStore viewModelStoreColorUtilsCompanion;
                int i = 2 % 2;
                int i2 = $ColorUtilsCompanion + 37;
                $ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    viewModelStoreColorUtilsCompanion = ColorUtilsCompanion();
                    int i3 = 34 / 0;
                } else {
                    viewModelStoreColorUtilsCompanion = ColorUtilsCompanion();
                }
                int i4 = $ColorUtilsCompanion + 25;
                $ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return viewModelStoreColorUtilsCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            {
                super(0);
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.treasury.summary.presentation.TreasurySummaryFragment$special$$inlined$activityViewModels$default$2
            private static int $ColorUtilsCompanion = 0;
            private static int $FlutterError = 1;

            public final ViewModelProvider.Factory FlutterError() {
                int i = 2 % 2;
                int i2 = $ColorUtilsCompanion + 67;
                $FlutterError = i2 % 128;
                int i3 = i2 % 2;
                FragmentActivity fragmentActivityRequireActivity = treasurySummaryFragment2.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
                ViewModelProvider.Factory defaultViewModelProviderFactory = fragmentActivityRequireActivity.getDefaultViewModelProviderFactory();
                int i4 = $FlutterError + 99;
                $ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return defaultViewModelProviderFactory;
                }
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = $ColorUtilsCompanion + 85;
                $FlutterError = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryFlutterError = FlutterError();
                int i4 = $ColorUtilsCompanion + 121;
                $FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return factoryFlutterError;
            }

            {
                super(0);
            }
        });
    }

    public static final /* synthetic */ TreasuryMainViewModel IsEnabledMessageCompanion(TreasurySummaryFragment treasurySummaryFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 17;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            treasurySummaryFragment.ColorUtilsCompanion();
            throw null;
        }
        TreasuryMainViewModel treasuryMainViewModelColorUtilsCompanion = treasurySummaryFragment.ColorUtilsCompanion();
        int i3 = ToggleMessage + 123;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return treasuryMainViewModelColorUtilsCompanion;
        }
        throw null;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 101;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    private final TreasurySummaryViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 67;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TreasurySummaryViewModel treasurySummaryViewModel = (TreasurySummaryViewModel) this.ColorUtilsCompanion.FlutterError(this, ColorUtils[0]);
        int i4 = ToggleMessage + 87;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return treasurySummaryViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final TreasuryMainViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (TreasuryMainViewModel) this.IsEnabledMessageCompanion.getValue();
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        TreasurySummaryFragment treasurySummaryFragment = (TreasurySummaryFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 11;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (String) treasurySummaryFragment.ColorUtils.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final String ToggleMessageCompanion(TreasurySummaryFragment treasurySummaryFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasurySummaryFragment, "");
        Bundle arguments = treasurySummaryFragment.getArguments();
        String string = arguments != null ? arguments.getString("URL_PATH_EXTRA") : null;
        if (string != null) {
            return string;
        }
        int i4 = ToggleMessageCompanion + 109;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return "";
    }

    private final double FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ((Number) this.IsEnabledMessage.getValue()).doubleValue();
        }
        ((Number) this.IsEnabledMessage.getValue()).doubleValue();
        throw null;
    }

    private static final double Messages_gKt(TreasurySummaryFragment treasurySummaryFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 89;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(treasurySummaryFragment, "");
            treasurySummaryFragment.getArguments();
            throw null;
        }
        Intrinsics.checkNotNullParameter(treasurySummaryFragment, "");
        Bundle arguments = treasurySummaryFragment.getArguments();
        if (arguments != null) {
            return arguments.getDouble("QUANTITY_EXTRA");
        }
        int i3 = ToggleMessageCompanion + 63;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        String str;
        TreasurySummaryFragment treasurySummaryFragment = (TreasurySummaryFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            str = (String) treasurySummaryFragment.WakelockPlusApi.getValue();
            int i3 = 36 / 0;
        } else {
            str = (String) treasurySummaryFragment.WakelockPlusApi.getValue();
        }
        int i4 = ToggleMessageCompanion + 65;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    private static final String ToggleMessage(TreasurySummaryFragment treasurySummaryFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 3;
        ToggleMessage = i2 % 128;
        String string = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(treasurySummaryFragment, "");
            treasurySummaryFragment.getArguments();
            string.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(treasurySummaryFragment, "");
        Bundle arguments = treasurySummaryFragment.getArguments();
        if (arguments != null) {
            string = arguments.getString("SCHEDULE_DATE_EXTRA");
        } else {
            int i3 = ToggleMessageCompanion + 39;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
        }
        if (string != null) {
            return string;
        }
        int i5 = ToggleMessage + 87;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return "";
    }

    public final IAcquisitionAnalytics getAnalytics() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 93;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        IAcquisitionAnalytics iAcquisitionAnalytics = this.analytics;
        if (iAcquisitionAnalytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 13;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return iAcquisitionAnalytics;
        }
        throw null;
    }

    public final TreasurySummaryFooterButtonMapper getFooterButtonMapper() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 93;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        TreasurySummaryFooterButtonMapper treasurySummaryFooterButtonMapper = this.footerButtonMapper;
        if (treasurySummaryFooterButtonMapper != null) {
            return treasurySummaryFooterButtonMapper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = ToggleMessage + 91;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onDestroyView();
        this.FlutterError = null;
        if (i3 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        TreasurySummaryFragment treasurySummaryFragment = (TreasurySummaryFragment) objArr[0];
        LayoutInflater layoutInflater = (LayoutInflater) objArr[1];
        ViewGroup viewGroup = (ViewGroup) objArr[2];
        int i = 2 % 2;
        int i2 = ToggleMessage + 1;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(layoutInflater, "");
        treasurySummaryFragment.FlutterError = FragmentTreasurySummaryBinding.ColorUtils(layoutInflater, viewGroup);
        treasurySummaryFragment.ColorUtilsCompanion().WakelockPlusApi().setValue(Boolean.TRUE);
        treasurySummaryFragment.ColorUtilsCompanion().Messages_gKt();
        Object[] objArr2 = {treasurySummaryFragment.ColorUtilsCompanion()};
        TreasuryMainViewModel.ColorUtilsCompanion(895415457, BuildersKt.IsEnabledMessage(), -895415456, BuildersKt.IsEnabledMessage(), objArr2, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
        FragmentTreasurySummaryBinding fragmentTreasurySummaryBinding = treasurySummaryFragment.FlutterError;
        ViewFlipper viewFlipperIsEnabledMessageCompanion = null;
        if (fragmentTreasurySummaryBinding != null) {
            int i4 = ToggleMessage + 45;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                fragmentTreasurySummaryBinding.IsEnabledMessageCompanion();
                throw null;
            }
            viewFlipperIsEnabledMessageCompanion = fragmentTreasurySummaryBinding.IsEnabledMessageCompanion();
        }
        return viewFlipperIsEnabledMessageCompanion;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 47;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            ColorUtils(-2062687868, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 2062687874, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{this});
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        ColorUtils(-2062687868, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 2062687874, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{this});
        int i3 = ToggleMessageCompanion + 125;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        TreasurySummaryFragment treasurySummaryFragment = (TreasurySummaryFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        treasurySummaryFragment.IsEnabledMessageCompanion().FlutterError().observe(treasurySummaryFragment.getViewLifecycleOwner(), treasurySummaryFragment.ToggleMessage());
        treasurySummaryFragment.IsEnabledMessageCompanion().IsEnabledMessage().observe(treasurySummaryFragment.getViewLifecycleOwner(), treasurySummaryFragment.WakelockPlusApiCompanion());
        int i4 = ToggleMessage + 35;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private final SafeObserver<AcquisitionState<AcquisitionScreenVO, AcquisitionErrorVO>> ToggleMessage() {
        int i = 2 % 2;
        SafeObserver<AcquisitionState<AcquisitionScreenVO, AcquisitionErrorVO>> safeObserver = new SafeObserver<>(new Function1() { // from class: br.com.xpinc.treasury.summary.presentation.TreasurySummaryFragment$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 105;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                TreasurySummaryFragment treasurySummaryFragment = this.IsEnabledMessage;
                AcquisitionState acquisitionState = (AcquisitionState) obj;
                if (i4 == 0) {
                    return TreasurySummaryFragment.IsEnabledMessageCompanion(treasurySummaryFragment, acquisitionState);
                }
                TreasurySummaryFragment.IsEnabledMessageCompanion(treasurySummaryFragment, acquisitionState);
                throw null;
            }
        });
        int i2 = ToggleMessage + 77;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 41 / 0;
        }
        return safeObserver;
    }

    private static final Unit FlutterError(TreasurySummaryFragment treasurySummaryFragment, AcquisitionState acquisitionState) {
        ViewFlipper viewFlipper;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 61;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(treasurySummaryFragment, "");
            Intrinsics.checkNotNullParameter(acquisitionState, "");
            FragmentTreasurySummaryBinding fragmentTreasurySummaryBinding = treasurySummaryFragment.FlutterError;
            throw null;
        }
        Intrinsics.checkNotNullParameter(treasurySummaryFragment, "");
        Intrinsics.checkNotNullParameter(acquisitionState, "");
        FragmentTreasurySummaryBinding fragmentTreasurySummaryBinding2 = treasurySummaryFragment.FlutterError;
        if (fragmentTreasurySummaryBinding2 != null && (viewFlipper = fragmentTreasurySummaryBinding2.ColorUtils) != null) {
            viewFlipper.setDisplayedChild(acquisitionState.IsEnabledMessageCompanion());
        }
        if (acquisitionState instanceof AcquisitionState.Error) {
            int i3 = ToggleMessage + 61;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            ColorUtils(918381166, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -918381166, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{treasurySummaryFragment, (AcquisitionState.Error) acquisitionState});
            int i5 = ToggleMessageCompanion + 39;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
        } else if (acquisitionState instanceof AcquisitionState.Success) {
            treasurySummaryFragment.IsEnabledMessageCompanion((AcquisitionState.Success<AcquisitionScreenVO>) acquisitionState);
        }
        return Unit.INSTANCE;
    }

    private final SafeObserver<AcquisitionEvent> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        SafeObserver<AcquisitionEvent> safeObserver = new SafeObserver<>(new Function1() { // from class: br.com.xpinc.treasury.summary.presentation.TreasurySummaryFragment$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 67;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                TreasurySummaryFragment treasurySummaryFragment = this.IsEnabledMessage;
                AcquisitionEvent acquisitionEvent = (AcquisitionEvent) obj;
                if (i4 == 0) {
                    return TreasurySummaryFragment.ColorUtils(treasurySummaryFragment, acquisitionEvent);
                }
                TreasurySummaryFragment.ColorUtils(treasurySummaryFragment, acquisitionEvent);
                throw null;
            }
        });
        int i2 = ToggleMessage + 35;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return safeObserver;
    }

    private static final Unit IsEnabledMessage(TreasurySummaryFragment treasurySummaryFragment, AcquisitionEvent acquisitionEvent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(treasurySummaryFragment, "");
        Intrinsics.checkNotNullParameter(acquisitionEvent, "");
        if (acquisitionEvent instanceof AcquisitionEvent.RequestScreen) {
            int i2 = ToggleMessageCompanion + 43;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0) {
                TreasurySummaryViewModel treasurySummaryViewModelIsEnabledMessageCompanion = treasurySummaryFragment.IsEnabledMessageCompanion();
                String str = (String) ColorUtils(1877253676, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -1877253675, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{treasurySummaryFragment});
                double dFlutterError = treasurySummaryFragment.FlutterError();
                TreasurySummaryViewModel.ColorUtilsCompanion(new Object[]{treasurySummaryViewModelIsEnabledMessageCompanion, str, Double.valueOf(dFlutterError), (String) ColorUtils(-505677894, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 505677897, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{treasurySummaryFragment})}, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), -659523938, 659523939);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            TreasurySummaryViewModel.ColorUtilsCompanion(new Object[]{treasurySummaryFragment.IsEnabledMessageCompanion(), (String) ColorUtils(1877253676, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -1877253675, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{treasurySummaryFragment}), Double.valueOf(treasurySummaryFragment.FlutterError()), (String) ColorUtils(-505677894, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 505677897, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{treasurySummaryFragment})}, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), -659523938, 659523939);
        } else if (acquisitionEvent instanceof AcquisitionEvent.ActionEvent) {
            treasurySummaryFragment.ColorUtilsCompanion().IsEnabledMessage().setValue(((AcquisitionEvent.ActionEvent) acquisitionEvent).getAction());
        } else if (acquisitionEvent instanceof AcquisitionEvent.Analytics.ScreenView) {
            treasurySummaryFragment.IsEnabledMessageCompanion((AcquisitionEvent.Analytics.ScreenView) acquisitionEvent);
            int i3 = ToggleMessageCompanion + 77;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
        } else {
            if (!(acquisitionEvent instanceof AcquisitionEvent.Analytics.Ecommerce)) {
                return Unit.INSTANCE;
            }
            int i5 = ToggleMessage + 109;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            treasurySummaryFragment.IsEnabledMessage(((AcquisitionEvent.Analytics.Ecommerce) acquisitionEvent).getEvent());
        }
        treasurySummaryFragment.IsEnabledMessageCompanion().IsEnabledMessage().setValue(AcquisitionEvent.Idle.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final Unit WakelockPlusApiCompanion(TreasurySummaryFragment treasurySummaryFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasurySummaryFragment, "");
        FragmentActivity activity = treasurySummaryFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 51;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(TreasurySummaryFragment treasurySummaryFragment, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(treasurySummaryFragment, "");
            treasurySummaryFragment.ColorUtilsCompanion().IsEnabledMessage().setValue(acquisitionActionVO);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(treasurySummaryFragment, "");
        treasurySummaryFragment.ColorUtilsCompanion().IsEnabledMessage().setValue(acquisitionActionVO);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessageCompanion + 99;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 1 / 0;
        }
        return unit2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        AcquisitionAnalyticsEventVO selectContent;
        TreasurySummaryFragment treasurySummaryFragment = (TreasurySummaryFragment) objArr[0];
        Pair pair = (Pair) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(treasurySummaryFragment, "");
        Intrinsics.checkNotNullParameter(pair, "");
        treasurySummaryFragment.ColorUtilsCompanion().IsEnabledMessage().setValue(pair.getFirst());
        AcquisitionComponentAnalyticsVO acquisitionComponentAnalyticsVO = (AcquisitionComponentAnalyticsVO) pair.getSecond();
        if (acquisitionComponentAnalyticsVO != null) {
            int i2 = ToggleMessageCompanion + 51;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            selectContent = acquisitionComponentAnalyticsVO.getSelectContent();
            int i4 = ToggleMessageCompanion + 3;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        } else {
            selectContent = null;
        }
        treasurySummaryFragment.ColorUtils(selectContent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessageCompanion(br.com.xpinc.acquisition.commons.layout.AcquisitionState.Success<br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO> r9) {
        /*
            Method dump skipped, instruction units count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.treasury.summary.presentation.TreasurySummaryFragment.IsEnabledMessageCompanion(br.com.xpinc.acquisition.commons.layout.AcquisitionState$Success):void");
    }

    private final void IsEnabledMessageCompanion(AcquisitionEvent.Analytics.ScreenView p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            getAnalytics().IsEnabledMessage(AcquisitionAnalyticsExtensionsKt.ColorUtils(this, p0.getEvent()));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        getAnalytics().IsEnabledMessage(AcquisitionAnalyticsExtensionsKt.ColorUtils(this, p0.getEvent()));
        int i3 = ToggleMessage + 47;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void IsEnabledMessage(AcquisitionAnalyticsEventVO p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        getAnalytics().IsEnabledMessage(p0);
        int i4 = ToggleMessage + 81;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtils(AcquisitionAnalyticsEventVO p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (p0 != null) {
            getAnalytics().IsEnabledMessage(AcquisitionAnalyticsExtensionsKt.ColorUtils(this, p0));
        }
        int i3 = ToggleMessage + 59;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit ColorUtilsCompanion(TreasurySummaryFragment treasurySummaryFragment, AcquisitionActionVO acquisitionActionVO) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(treasurySummaryFragment, "");
            treasurySummaryFragment.IsEnabledMessageCompanion().ColorUtilsCompanion(acquisitionActionVO);
            unit = Unit.INSTANCE;
            int i3 = 45 / 0;
        } else {
            Intrinsics.checkNotNullParameter(treasurySummaryFragment, "");
            treasurySummaryFragment.IsEnabledMessageCompanion().ColorUtilsCompanion(acquisitionActionVO);
            unit = Unit.INSTANCE;
        }
        int i4 = ToggleMessage + 95;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 23 / 0;
        }
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043 A[PHI: r4
      0x0043: PHI (r4v5 br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO) = 
      (r4v4 br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO)
      (r4v8 br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO)
     binds: [B:12:0x0041, B:9:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object FlutterError(java.lang.Object[] r6) {
        /*
            r0 = 0
            r1 = r6[r0]
            br.com.xpinc.treasury.summary.presentation.TreasurySummaryFragment r1 = (br.com.xpinc.treasury.summary.presentation.TreasurySummaryFragment) r1
            r2 = 1
            r6 = r6[r2]
            br.com.xpinc.acquisition.commons.layout.AcquisitionState$Error r6 = (br.com.xpinc.acquisition.commons.layout.AcquisitionState.Error) r6
            r2 = 2
            int r3 = r2 % r2
            br.com.xpinc.treasury.databinding.FragmentTreasurySummaryBinding r3 = r1.FlutterError
            if (r3 == 0) goto L4b
            br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView r3 = r3.IsEnabledMessage
            if (r3 == 0) goto L4b
            int r4 = br.com.xpinc.treasury.summary.presentation.TreasurySummaryFragment.ToggleMessageCompanion
            int r4 = r4 + 13
            int r5 = r4 % 128
            br.com.xpinc.treasury.summary.presentation.TreasurySummaryFragment.ToggleMessage = r5
            int r4 = r4 % r2
            if (r4 == 0) goto L33
            br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics r4 = r1.getAnalytics()
            r3.setAnalytics(r4)
            java.lang.Object r4 = r6.IsEnabledMessage()
            br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO r4 = (br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO) r4
            r5 = 81
            int r5 = r5 / r0
            if (r4 == 0) goto L4b
            goto L43
        L33:
            br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics r0 = r1.getAnalytics()
            r3.setAnalytics(r0)
            java.lang.Object r0 = r6.IsEnabledMessage()
            r4 = r0
            br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO r4 = (br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO) r4
            if (r4 == 0) goto L4b
        L43:
            br.com.xpinc.treasury.summary.presentation.TreasurySummaryFragment$$ExternalSyntheticLambda2 r0 = new br.com.xpinc.treasury.summary.presentation.TreasurySummaryFragment$$ExternalSyntheticLambda2
            r0.<init>()
            r3.IsEnabledMessageCompanion(r4, r0)
        L4b:
            java.lang.Throwable r6 = r6.ColorUtilsCompanion()
            if (r6 == 0) goto L68
            br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics r0 = r1.getAnalytics()
            br.com.xpinc.acquisition.analytics.model.AcquisitionSendErrorEventVO r1 = new br.com.xpinc.acquisition.analytics.model.AcquisitionSendErrorEventVO
            java.lang.String r3 = "SummaryScreen"
            r1.<init>(r6, r3)
            r0.ColorUtils(r1)
            int r6 = br.com.xpinc.treasury.summary.presentation.TreasurySummaryFragment.ToggleMessage
            int r6 = r6 + 59
            int r0 = r6 % 128
            br.com.xpinc.treasury.summary.presentation.TreasurySummaryFragment.ToggleMessageCompanion = r0
            int r6 = r6 % r2
        L68:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.treasury.summary.presentation.TreasurySummaryFragment.FlutterError(java.lang.Object[]):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/treasury/summary/presentation/TreasurySummaryFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        TreasurySummaryFragment treasurySummaryFragment = (TreasurySummaryFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 33;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ToggleMessageCompanion(treasurySummaryFragment);
            throw null;
        }
        String strToggleMessageCompanion = ToggleMessageCompanion(treasurySummaryFragment);
        int i3 = ToggleMessageCompanion + 119;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return strToggleMessageCompanion;
        }
        throw null;
    }

    public final void setFooterButtonMapper(TreasurySummaryFooterButtonMapper treasurySummaryFooterButtonMapper) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 101;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasurySummaryFooterButtonMapper, "");
        this.footerButtonMapper = treasurySummaryFooterButtonMapper;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setAnalytics(IAcquisitionAnalytics iAcquisitionAnalytics) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iAcquisitionAnalytics, "");
        this.analytics = iAcquisitionAnalytics;
        if (i3 != 0) {
            int i4 = 51 / 0;
        }
        int i5 = ToggleMessageCompanion + 23;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        return (View) ColorUtils(598836375, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -598836370, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{this, p0, p1, p2});
    }

    private final void WakelockPlusApi() {
        ColorUtils(-2062687868, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 2062687874, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{this});
    }

    private static final Unit ColorUtilsCompanion(TreasurySummaryFragment treasurySummaryFragment, Pair pair) {
        return (Unit) ColorUtils(-1937971299, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1937971303, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{treasurySummaryFragment, pair});
    }

    private final void FlutterError(AcquisitionState.Error<AcquisitionErrorVO> p0) {
        ColorUtils(918381166, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -918381166, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{this, p0});
    }

    private final String IsEnabledMessage() {
        return (String) ColorUtils(1877253676, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -1877253675, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{this});
    }

    private final String ColorUtils() {
        return (String) ColorUtils(-505677894, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 505677897, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{this});
    }

    public static /* synthetic */ Unit IsEnabledMessage(TreasurySummaryFragment treasurySummaryFragment, Pair pair) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ToggleMessage + 35;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            unit = (Unit) ColorUtils(-1937971299, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1937971303, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{treasurySummaryFragment, pair});
            int i3 = 61 / 0;
        } else {
            unit = (Unit) ColorUtils(-1937971299, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1937971303, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{treasurySummaryFragment, pair});
        }
        int i4 = ToggleMessage + 15;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(TreasurySummaryFragment treasurySummaryFragment, AcquisitionState acquisitionState) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(treasurySummaryFragment, acquisitionState);
        int i4 = ToggleMessageCompanion + 91;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ double FlutterError(TreasurySummaryFragment treasurySummaryFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 25;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Messages_gKt(treasurySummaryFragment);
            obj.hashCode();
            throw null;
        }
        double dMessages_gKt = Messages_gKt(treasurySummaryFragment);
        int i3 = ToggleMessageCompanion + 67;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return dMessages_gKt;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ String IsEnabledMessage(TreasurySummaryFragment treasurySummaryFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 37;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ToggleMessage(treasurySummaryFragment);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String strToggleMessage = ToggleMessage(treasurySummaryFragment);
        int i3 = ToggleMessageCompanion + 75;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return strToggleMessage;
    }

    public static /* synthetic */ String ColorUtils(TreasurySummaryFragment treasurySummaryFragment) {
        return (String) ColorUtils(-157908769, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 157908771, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{treasurySummaryFragment});
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(TreasurySummaryFragment treasurySummaryFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 119;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(treasurySummaryFragment);
        int i4 = ToggleMessage + 103;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApiCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(TreasurySummaryFragment treasurySummaryFragment, AcquisitionEvent acquisitionEvent) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(treasurySummaryFragment, acquisitionEvent);
        if (i3 == 0) {
            int i4 = 30 / 0;
        }
        int i5 = ToggleMessage + 65;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 89 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit ColorUtils(TreasurySummaryFragment treasurySummaryFragment, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 59;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(treasurySummaryFragment, acquisitionActionVO);
        int i4 = ToggleMessageCompanion + 23;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(TreasurySummaryFragment treasurySummaryFragment, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(treasurySummaryFragment, acquisitionActionVO);
        }
        FlutterError(treasurySummaryFragment, acquisitionActionVO);
        throw null;
    }
}
