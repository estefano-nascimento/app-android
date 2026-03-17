package br.com.xpinc.treasury.confirmation.presentation;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.view.MutableLiveData;
import androidx.view.ViewModelProvider;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.acquisition.analytics.domain.AcquisitionAnalyticsExtensionsKt;
import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventVO;
import br.com.xpinc.acquisition.analytics.model.AcquisitionSendErrorEventVO;
import br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics;
import br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView;
import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.base.model.events.AcquisitionEvent;
import br.com.xpinc.acquisition.base.model.order.AcquisitionOrderEvent;
import br.com.xpinc.acquisition.commons.layout.AcquisitionState;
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
import br.com.xpinc.mobile.soma.toggle.BuildConfig;
import br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentBinding;
import br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding;
import br.com.xpinc.treasury.main.presentation.TreasuryMainViewModel;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.alerts.SomaAlert;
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
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 @2\u00020\u0001:\u0001@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J!\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00130\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u0017J\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u0017J\u000f\u0010\u001d\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001d\u0010\u0003J\u001d\u0010\u001f\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00140\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020!H\u0002¢\u0006\u0004\b\u0018\u0010\"J\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020#H\u0002¢\u0006\u0004\b\u001f\u0010$J\u001d\u0010&\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00150%H\u0002¢\u0006\u0004\b&\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010)R\u001b\u0010&\u001a\u00020+8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b&\u0010-R\u001b\u0010\u0018\u001a\u00020.8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b*\u00101R\u001b\u00105\u001a\u0002028CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u00103\u001a\u0004\b/\u00104R\u001b\u0010\u001f\u001a\u0002068CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b&\u00103\u001a\u0004\b5\u00107R\u001b\u0010\u001a\u001a\u0002028CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u00103\u001a\u0004\b\u001f\u00104R\"\u00109\u001a\u0002088\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0018\u0010\u0010\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b5\u0010?"}, d2 = {"Lbr/com/xpinc/treasury/confirmation/presentation/TreasuryConfirmationFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "ToggleMessageCompanion", "WakelockPlusApiCodec", "Lbr/com/xpinc/mobile/commons/livedata/SafeObserver;", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;", "ToggleMessage", "()Lbr/com/xpinc/mobile/commons/livedata/SafeObserver;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent;", "Messages_gKt", "Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderEvent;", "WakelockPlusApiCompanion", "onDestroyView", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Success;", "FlutterError", "(Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Success;)V", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$ScreenView;", "(Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$ScreenView;)V", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)V", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Error;", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Error;)V", "Lbr/com/xpinc/treasury/databinding/TreasuryConfirmationFragmentBinding;", "Lbr/com/xpinc/treasury/databinding/TreasuryConfirmationFragmentBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/treasury/confirmation/presentation/TreasuryConfirmationViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xpinc/treasury/confirmation/presentation/TreasuryConfirmationViewModel;", "Lbr/com/xpinc/treasury/main/presentation/TreasuryMainViewModel;", "WakelockPlusApi", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "()Lbr/com/xpinc/treasury/main/presentation/TreasuryMainViewModel;", "", "Lkotlin/Lazy;", "()Ljava/lang/String;", "ColorUtils", "", "()D", "Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "analytics", "Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "getAnalytics", "()Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "setAnalytics", "(Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;)V", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasuryConfirmationFragment extends BaseMvvmFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    static final /* synthetic */ KProperty<Object>[] FlutterError = {Reflection.property1(new PropertyReference1Impl(TreasuryConfirmationFragment.class, "confirmationViewModel", "getConfirmationViewModel()Lbr/com/xpinc/treasury/confirmation/presentation/TreasuryConfirmationViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(TreasuryConfirmationFragment.class, "sharedViewModel", "getSharedViewModel()Lbr/com/xpinc/treasury/main/presentation/TreasuryMainViewModel;", 0))};
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanion = 1;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private AcquisitionAnalyticsEventVO ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final FragmentViewModelDelegate IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private TreasuryConfirmationFragmentBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate IsEnabledMessageCompanion;

    @Inject
    public IAcquisitionAnalytics analytics;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment$$ExternalSyntheticLambda3
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 27;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return (String) TreasuryConfirmationFragment.IsEnabledMessageCompanion(-2021728963, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{this.ColorUtilsCompanion}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 2021728968);
            }
            throw null;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment$$ExternalSyntheticLambda4
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 27;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Double dValueOf = Double.valueOf(TreasuryConfirmationFragment.ColorUtilsCompanion(this.ColorUtils));
            int i4 = ColorUtilsCompanion + 1;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return dValueOf;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    });
    private final Lazy Messages_gKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment$$ExternalSyntheticLambda5
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 51;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String strColorUtils = TreasuryConfirmationFragment.ColorUtils(this.ColorUtils);
            if (i3 == 0) {
                int i4 = 11 / 0;
            }
            return strColorUtils;
        }
    });

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        TreasuryConfirmationFragment treasuryConfirmationFragment;
        KProperty<?> kProperty;
        int i7 = i6 | i | (~i4);
        int i8 = (~((~i6) | i)) | (~(i6 | i4));
        int i9 = (~(i4 | (~i))) | i6;
        int i10 = i6 + i + i2 + ((-1069702238) * i3) + (1645725337 * i5);
        int i11 = i10 * i10;
        int i12 = ((i6 * 2084108943) - 1824784384) + (2084108943 * i) + (i7 * (-929364622)) + (929364622 * i8) + ((-929364622) * i9) + (1154744320 * i2) + ((-1977090048) * i3) + (448004096 * i5) + (1807155200 * i11);
        int i13 = (i6 * (-999696423)) + 1136243370 + (i * (-999696423)) + (i7 * 830) + (i8 * (-830)) + (i9 * 830) + (i2 * (-999695593)) + (i3 * 636963214) + (i5 * (-1077364033)) + (i11 * 980484096);
        switch (i12 + (i13 * i13 * 1287192576)) {
            case 1:
                return ColorUtils(objArr);
            case 2:
                TreasuryConfirmationFragment treasuryConfirmationFragment2 = (TreasuryConfirmationFragment) objArr[0];
                int i14 = 2 % 2;
                int i15 = WakelockPlusApiCompanion + 119;
                ToggleMessageCompanion = i15 % 128;
                if (i15 % 2 != 0) {
                    fragmentViewModelDelegate = treasuryConfirmationFragment2.IsEnabledMessage;
                    treasuryConfirmationFragment = treasuryConfirmationFragment2;
                    kProperty = FlutterError[0];
                } else {
                    fragmentViewModelDelegate = treasuryConfirmationFragment2.IsEnabledMessage;
                    treasuryConfirmationFragment = treasuryConfirmationFragment2;
                    kProperty = FlutterError[0];
                }
                return (TreasuryConfirmationViewModel) fragmentViewModelDelegate.FlutterError(treasuryConfirmationFragment, kProperty);
            case 3:
                return IsEnabledMessageCompanion(objArr);
            case 4:
                return FlutterError(objArr);
            case 5:
                return IsEnabledMessage(objArr);
            case 6:
                return ToggleMessage(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    public TreasuryConfirmationFragment() {
        final TreasuryConfirmationFragment treasuryConfirmationFragment = this;
        this.IsEnabledMessage = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(TreasuryConfirmationViewModel.class), treasuryConfirmationFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment$special$$inlined$appViewModel$1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 119;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = treasuryConfirmationFragment.getFactory();
                int i4 = FlutterError + 119;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 53;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i4 = FlutterError + 89;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return daggerViewModelFactoryColorUtilsCompanion;
                }
                throw null;
            }
        });
        this.IsEnabledMessageCompanion = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(TreasuryMainViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 107;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryFlutterError = FlutterError();
                int i4 = ColorUtils + 33;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return factoryFlutterError;
            }

            private ViewModelProvider.Factory FlutterError() {
                int i = 2 % 2;
                int i2 = ColorUtils + 61;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = treasuryConfirmationFragment.requireBaseActivity().getVmFactory();
                int i4 = IsEnabledMessageCompanion + 13;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }
        });
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        TreasuryConfirmationFragment treasuryConfirmationFragment = (TreasuryConfirmationFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 23;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            treasuryConfirmationFragment.ColorUtilsCompanion();
            obj.hashCode();
            throw null;
        }
        TreasuryMainViewModel treasuryMainViewModelColorUtilsCompanion = treasuryConfirmationFragment.ColorUtilsCompanion();
        int i3 = WakelockPlusApiCompanion + 97;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return treasuryMainViewModelColorUtilsCompanion;
        }
        throw null;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = WakelockPlusApiCodec + 57;
        WakelockPlusApiCompanioncodec2 = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    private final TreasuryMainViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 29;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TreasuryMainViewModel treasuryMainViewModel = (TreasuryMainViewModel) this.IsEnabledMessageCompanion.IsEnabledMessage(this, FlutterError[1]);
        int i4 = WakelockPlusApiCompanion + 97;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 84 / 0;
        }
        return treasuryMainViewModel;
    }

    private final String WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (String) this.ColorUtils.getValue();
        }
        throw null;
    }

    private static final String WakelockPlusApiCompanion(TreasuryConfirmationFragment treasuryConfirmationFragment) {
        String string;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(treasuryConfirmationFragment, "");
            treasuryConfirmationFragment.getArguments();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(treasuryConfirmationFragment, "");
        Bundle arguments = treasuryConfirmationFragment.getArguments();
        if (arguments != null) {
            int i3 = ToggleMessageCompanion + 79;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            string = arguments.getString("URL_PATH_EXTRA");
            if (i4 == 0) {
                int i5 = 54 / 0;
            }
        } else {
            string = null;
        }
        if (string != null) {
            return string;
        }
        int i6 = ToggleMessageCompanion + 13;
        WakelockPlusApiCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return "";
        }
        obj.hashCode();
        throw null;
    }

    private final double ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 45;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        double dDoubleValue = ((Number) this.FlutterError.getValue()).doubleValue();
        int i4 = ToggleMessageCompanion + 67;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return dDoubleValue;
        }
        throw null;
    }

    private static final double FlutterError(TreasuryConfirmationFragment treasuryConfirmationFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(treasuryConfirmationFragment, "");
            treasuryConfirmationFragment.getArguments();
            throw null;
        }
        Intrinsics.checkNotNullParameter(treasuryConfirmationFragment, "");
        Bundle arguments = treasuryConfirmationFragment.getArguments();
        if (arguments == null) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        int i3 = ToggleMessageCompanion + 29;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return arguments.getDouble("QUANTITY_EXTRA");
    }

    private final String FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) this.Messages_gKt.getValue();
        int i4 = ToggleMessageCompanion + 87;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    private static final String WakelockPlusApi(TreasuryConfirmationFragment treasuryConfirmationFragment) {
        String string;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 91;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasuryConfirmationFragment, "");
        Bundle arguments = treasuryConfirmationFragment.getArguments();
        if (arguments != null) {
            string = arguments.getString("SCHEDULE_DATE_EXTRA");
        } else {
            int i4 = ToggleMessageCompanion + 75;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            string = null;
        }
        return string == null ? "" : string;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r2 = r2 + 109;
        br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment.ToggleMessageCompanion = r2 % 128;
        r2 = r2 % 2;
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
            int r1 = br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment.ToggleMessageCompanion
            int r1 = r1 + 81
            int r2 = r1 % 128
            br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics r1 = r4.analytics
            r3 = 79
            int r3 = r3 / 0
            if (r1 == 0) goto L23
            goto L1b
        L17:
            br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics r1 = r4.analytics
            if (r1 == 0) goto L23
        L1b:
            int r2 = r2 + 109
            int r3 = r2 % 128
            br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment.ToggleMessageCompanion = r3
            int r2 = r2 % r0
            return r1
        L23:
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment.getAnalytics():br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b A[PHI: r4
      0x002b: PHI (r4v2 br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentBinding) = 
      (r4v1 br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentBinding)
      (r4v7 br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentBinding)
     binds: [B:8:0x0029, B:5:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r4, android.view.ViewGroup r5, android.os.Bundle r6) {
        /*
            r3 = this;
            r5 = 2
            int r6 = r5 % r5
            int r6 = br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment.WakelockPlusApiCompanion
            r0 = 61
            int r6 = r6 + r0
            int r1 = r6 % 128
            br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment.ToggleMessageCompanion = r1
            int r6 = r6 % r5
            java.lang.String r1 = ""
            r2 = 0
            if (r6 == 0) goto L20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentBinding r4 = br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentBinding.IsEnabledMessageCompanion(r4)
            r3.ColorUtilsCompanion = r4
            int r0 = r0 / 0
            if (r4 == 0) goto L30
            goto L2b
        L20:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentBinding r4 = br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentBinding.IsEnabledMessageCompanion(r4)
            r3.ColorUtilsCompanion = r4
            if (r4 == 0) goto L30
        L2b:
            android.widget.ViewFlipper r4 = r4.IsEnabledMessageCompanion()
            goto L31
        L30:
            r4 = r2
        L31:
            android.view.View r4 = (android.view.View) r4
            int r6 = br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment.ToggleMessageCompanion
            int r6 = r6 + 101
            int r0 = r6 % 128
            br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment.WakelockPlusApiCompanion = r0
            int r6 = r6 % r5
            if (r6 == 0) goto L3f
            return r4
        L3f:
            r2.hashCode()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            ToggleMessageCompanion();
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            ToggleMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCodec();
        int i4 = WakelockPlusApiCompanion + 115;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ((TreasuryConfirmationViewModel) IsEnabledMessageCompanion(1742171470, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{this}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1742171468)).FlutterError().observe(getViewLifecycleOwner(), ToggleMessage());
        ((TreasuryConfirmationViewModel) IsEnabledMessageCompanion(1742171470, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{this}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1742171468)).IsEnabledMessage().observe(getViewLifecycleOwner(), (SafeObserver) IsEnabledMessageCompanion(374135451, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{this}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -374135447));
        Object[] objArr = {ColorUtilsCompanion()};
        ((MutableLiveData) TreasuryMainViewModel.ColorUtilsCompanion(1492006778, BuildersKt.IsEnabledMessage(), -1492006776, BuildersKt.IsEnabledMessage(), objArr, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage())).observe(getViewLifecycleOwner(), WakelockPlusApiCompanion());
        int i4 = WakelockPlusApiCompanion + 119;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 32 / 0;
        }
    }

    private final SafeObserver<AcquisitionState<AcquisitionScreenVO, AcquisitionErrorVO>> ToggleMessage() {
        int i = 2 % 2;
        SafeObserver<AcquisitionState<AcquisitionScreenVO, AcquisitionErrorVO>> safeObserver = new SafeObserver<>(new Function1() { // from class: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 69;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                TreasuryConfirmationFragment treasuryConfirmationFragment = this.IsEnabledMessageCompanion;
                AcquisitionState acquisitionState = (AcquisitionState) obj;
                if (i4 == 0) {
                    return TreasuryConfirmationFragment.ColorUtils(treasuryConfirmationFragment, acquisitionState);
                }
                TreasuryConfirmationFragment.ColorUtils(treasuryConfirmationFragment, acquisitionState);
                throw null;
            }
        });
        int i2 = WakelockPlusApiCompanion + 83;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return safeObserver;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0057 A[PHI: r7
      0x0057: PHI (r7v4 br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentBinding) = 
      (r7v3 br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentBinding)
      (r7v6 br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentBinding)
     binds: [B:22:0x0055, B:19:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtilsCompanion(br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment r7, br.com.xpinc.acquisition.commons.layout.AcquisitionState r8) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment.WakelockPlusApiCompanion
            int r1 = r1 + 67
            int r2 = r1 % 128
            br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L98
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r2)
            br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentBinding r1 = r7.ColorUtilsCompanion
            if (r1 == 0) goto L25
            android.widget.ViewFlipper r1 = r1.ColorUtils
            if (r1 == 0) goto L25
            int r2 = r8.IsEnabledMessageCompanion()
            r1.setDisplayedChild(r2)
        L25:
            boolean r1 = r8 instanceof br.com.xpinc.acquisition.commons.layout.AcquisitionState.Success
            if (r1 == 0) goto L2f
            br.com.xpinc.acquisition.commons.layout.AcquisitionState$Success r8 = (br.com.xpinc.acquisition.commons.layout.AcquisitionState.Success) r8
            r7.FlutterError(r8)
            goto L95
        L2f:
            boolean r1 = r8 instanceof br.com.xpinc.acquisition.commons.layout.AcquisitionState.Error
            r2 = 1
            r1 = r1 ^ r2
            if (r1 == r2) goto L85
            br.com.xpinc.acquisition.commons.layout.AcquisitionState$Error r8 = (br.com.xpinc.acquisition.commons.layout.AcquisitionState.Error) r8
            java.lang.Throwable r1 = r8.ColorUtilsCompanion()
            boolean r1 = r1 instanceof br.com.xpinc.acquisition.base.error.exception.AcquisitionUnauthorizedThrowable
            r3 = 0
            if (r1 == 0) goto L65
            int r8 = br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment.WakelockPlusApiCompanion
            int r8 = r8 + 115
            int r1 = r8 % 128
            br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment.ToggleMessageCompanion = r1
            int r8 = r8 % r0
            if (r8 == 0) goto L53
            br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentBinding r7 = r7.ColorUtilsCompanion
            r8 = 48
            int r8 = r8 / r3
            if (r7 == 0) goto L95
            goto L57
        L53:
            br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentBinding r7 = r7.ColorUtilsCompanion
            if (r7 == 0) goto L95
        L57:
            android.widget.ViewFlipper r7 = r7.ColorUtils
            if (r7 == 0) goto L95
            br.com.xpinc.acquisition.commons.layout.AcquisitionUIState r8 = br.com.xpinc.acquisition.commons.layout.AcquisitionUIState.IsEnabledMessage
            int r8 = r8.FlutterError()
            r7.setDisplayedChild(r8)
            goto L95
        L65:
            java.lang.Object[] r4 = new java.lang.Object[r0]
            r4[r3] = r7
            r4[r2] = r8
            int r3 = br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion()
            int r1 = br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion()
            int r2 = br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion()
            int r5 = br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion()
            r6 = -845993826(0xffffffffcd93289e, float:-3.0861408E8)
            r0 = 845993826(0x326cd762, float:1.378598E-8)
            IsEnabledMessageCompanion(r0, r1, r2, r3, r4, r5, r6)
            goto L95
        L85:
            boolean r8 = r8 instanceof br.com.xpinc.acquisition.commons.layout.AcquisitionState.NotAuthorized
            if (r8 == 0) goto L95
            int r8 = br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment.WakelockPlusApiCompanion
            int r8 = r8 + 49
            int r1 = r8 % 128
            br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment.ToggleMessageCompanion = r1
            int r8 = r8 % r0
            r7.IsEnabledMessageCompanion()
        L95:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L98:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r2)
            br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentBinding r7 = r7.ColorUtilsCompanion
            r7 = 0
            r7.hashCode()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment.ColorUtilsCompanion(br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment, br.com.xpinc.acquisition.commons.layout.AcquisitionState):kotlin.Unit");
    }

    private final void IsEnabledMessageCompanion() {
        SomaAlert.Mode.Type type;
        FragmentActivity fragmentActivity;
        FrameLayout frameLayout;
        String str;
        SomaAlert.Gravity.Type type2;
        long j;
        boolean z;
        int i;
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 35;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            SomaAlert.Companion companion = SomaAlert.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
            type = SomaAlert.Mode.Type.ColorUtilsCompanion;
            fragmentActivity = fragmentActivityRequireActivity;
            frameLayout = null;
            str = "Assinatura eletrônica incorreta. Por favor, tente novamente.";
            type2 = null;
            j = 1;
            z = false;
            i = 46;
        } else {
            SomaAlert.Companion companion2 = SomaAlert.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "");
            type = SomaAlert.Mode.Type.ColorUtilsCompanion;
            fragmentActivity = fragmentActivityRequireActivity2;
            frameLayout = null;
            str = "Assinatura eletrônica incorreta. Por favor, tente novamente.";
            type2 = null;
            j = 0;
            z = true;
            i = 50;
        }
        SomaAlert.Companion.IsEnabledMessage(fragmentActivity, frameLayout, str, type, type2, j, z, i).show();
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final TreasuryConfirmationFragment treasuryConfirmationFragment = (TreasuryConfirmationFragment) objArr[0];
        int i = 2 % 2;
        SafeObserver safeObserver = new SafeObserver(new Function1() { // from class: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 13;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = TreasuryConfirmationFragment.FlutterError(this.FlutterError, (AcquisitionEvent) obj);
                int i5 = ColorUtilsCompanion + 83;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        });
        int i2 = ToggleMessageCompanion + 109;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return safeObserver;
    }

    private static final Unit IsEnabledMessage(TreasuryConfirmationFragment treasuryConfirmationFragment, AcquisitionEvent acquisitionEvent) {
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(treasuryConfirmationFragment, "");
        Intrinsics.checkNotNullParameter(acquisitionEvent, "");
        if (!(acquisitionEvent instanceof AcquisitionEvent.ActionEvent)) {
            if (acquisitionEvent instanceof AcquisitionEvent.RequestScreen) {
                TreasuryConfirmationViewModel.ColorUtilsCompanion(BuildConfig.ColorUtilsCompanion(), -1855683008, new Object[]{(TreasuryConfirmationViewModel) IsEnabledMessageCompanion(1742171470, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{treasuryConfirmationFragment}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1742171468), treasuryConfirmationFragment.WakelockPlusApi(), Double.valueOf(treasuryConfirmationFragment.ColorUtils()), treasuryConfirmationFragment.FlutterError()}, 1855683008, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
            } else if (acquisitionEvent instanceof AcquisitionEvent.Analytics.ScreenView) {
                treasuryConfirmationFragment.IsEnabledMessageCompanion((AcquisitionEvent.Analytics.ScreenView) acquisitionEvent);
            } else {
                if (!(acquisitionEvent instanceof AcquisitionEvent.Analytics.Ecommerce)) {
                    return Unit.INSTANCE;
                }
                treasuryConfirmationFragment.FlutterError(((AcquisitionEvent.Analytics.Ecommerce) acquisitionEvent).getEvent());
                i = ToggleMessageCompanion + 45;
                WakelockPlusApiCompanion = i % 128;
            }
            ((TreasuryConfirmationViewModel) IsEnabledMessageCompanion(1742171470, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{treasuryConfirmationFragment}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1742171468)).IsEnabledMessage().setValue(AcquisitionEvent.Idle.INSTANCE);
            return Unit.INSTANCE;
        }
        treasuryConfirmationFragment.ColorUtilsCompanion().IsEnabledMessage().setValue(((AcquisitionEvent.ActionEvent) acquisitionEvent).getAction());
        i = WakelockPlusApiCompanion + 35;
        ToggleMessageCompanion = i % 128;
        int i3 = i % 2;
        ((TreasuryConfirmationViewModel) IsEnabledMessageCompanion(1742171470, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{treasuryConfirmationFragment}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1742171468)).IsEnabledMessage().setValue(AcquisitionEvent.Idle.INSTANCE);
        return Unit.INSTANCE;
    }

    private final SafeObserver<AcquisitionOrderEvent> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        SafeObserver<AcquisitionOrderEvent> safeObserver = new SafeObserver<>(new Function1() { // from class: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment$$ExternalSyntheticLambda6
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 1;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                TreasuryConfirmationFragment treasuryConfirmationFragment = this.ColorUtilsCompanion;
                AcquisitionOrderEvent acquisitionOrderEvent = (AcquisitionOrderEvent) obj;
                if (i4 != 0) {
                    return TreasuryConfirmationFragment.IsEnabledMessage(treasuryConfirmationFragment, acquisitionOrderEvent);
                }
                TreasuryConfirmationFragment.IsEnabledMessage(treasuryConfirmationFragment, acquisitionOrderEvent);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = WakelockPlusApiCompanion + 5;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return safeObserver;
        }
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(TreasuryConfirmationFragment treasuryConfirmationFragment, AcquisitionOrderEvent acquisitionOrderEvent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(treasuryConfirmationFragment, "");
        Intrinsics.checkNotNullParameter(acquisitionOrderEvent, "");
        if (!(acquisitionOrderEvent instanceof AcquisitionOrderEvent.SendOrder)) {
            return Unit.INSTANCE;
        }
        int i2 = ToggleMessageCompanion + 57;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ((TreasuryConfirmationViewModel) IsEnabledMessageCompanion(1742171470, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{treasuryConfirmationFragment}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1742171468)).IsEnabledMessage(((AcquisitionOrderEvent.SendOrder) acquisitionOrderEvent).getOrderRequest(), treasuryConfirmationFragment.ColorUtilsCompanion().ColorUtils(), treasuryConfirmationFragment.ColorUtilsCompanion().IsEnabledMessageCompanion());
            Object[] objArr = {treasuryConfirmationFragment.ColorUtilsCompanion()};
            ((MutableLiveData) TreasuryMainViewModel.ColorUtilsCompanion(1492006778, BuildersKt.IsEnabledMessage(), -1492006776, BuildersKt.IsEnabledMessage(), objArr, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage())).setValue(AcquisitionOrderEvent.Idle.INSTANCE);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        ((TreasuryConfirmationViewModel) IsEnabledMessageCompanion(1742171470, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{treasuryConfirmationFragment}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1742171468)).IsEnabledMessage(((AcquisitionOrderEvent.SendOrder) acquisitionOrderEvent).getOrderRequest(), treasuryConfirmationFragment.ColorUtilsCompanion().ColorUtils(), treasuryConfirmationFragment.ColorUtilsCompanion().IsEnabledMessageCompanion());
        Object[] objArr2 = {treasuryConfirmationFragment.ColorUtilsCompanion()};
        ((MutableLiveData) TreasuryMainViewModel.ColorUtilsCompanion(1492006778, BuildersKt.IsEnabledMessage(), -1492006776, BuildersKt.IsEnabledMessage(), objArr2, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage())).setValue(AcquisitionOrderEvent.Idle.INSTANCE);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessageCompanion + 3;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        TreasuryConfirmationFragment treasuryConfirmationFragment = (TreasuryConfirmationFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 103;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        treasuryConfirmationFragment.ColorUtilsCompanion = null;
        int i4 = WakelockPlusApiCompanion + 83;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final Unit ColorUtils(TreasuryConfirmationFragment treasuryConfirmationFragment, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 27;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasuryConfirmationFragment, "");
        treasuryConfirmationFragment.ColorUtilsCompanion().IsEnabledMessage().setValue(acquisitionActionVO);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 117;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void FlutterError(AcquisitionState.Success<AcquisitionScreenVO> p0) {
        TreasuryConfirmationFragmentContentBinding treasuryConfirmationFragmentContentBinding;
        LinearLayout linearLayout;
        int i = 2 % 2;
        ColorUtilsCompanion().FlutterError().setValue(p0.FlutterError().getHeader());
        this.ToggleMessageCompanion = p0.FlutterError().getAnalytics().getEcommerce();
        Context context = getContext();
        if (context == null) {
            return;
        }
        AcquisitionComponentAdapter acquisitionComponentAdapter = new AcquisitionComponentAdapter(context);
        acquisitionComponentAdapter.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 113;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = TreasuryConfirmationFragment.IsEnabledMessageCompanion(this.ColorUtils, (AcquisitionActionVO) obj);
                int i5 = IsEnabledMessageCompanion + 1;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        acquisitionComponentAdapter.FlutterError(new AcquisitionTitleValueView.Listener() { // from class: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment$onSuccessState$1$1$2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueView.Listener
            public final void IsEnabledMessageCompanion(AcquisitionTitleValueVO p02) {
                AcquisitionActionVO action;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 105;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                MutableLiveData<AcquisitionActionVO> mutableLiveDataIsEnabledMessage = ((TreasuryMainViewModel) TreasuryConfirmationFragment.IsEnabledMessageCompanion(242872865, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{this.IsEnabledMessage}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -242872862)).IsEnabledMessage();
                if (p02 != null) {
                    int i5 = ColorUtilsCompanion + 121;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    action = p02.getAction();
                    if (i6 == 0) {
                        int i7 = 90 / 0;
                    }
                } else {
                    action = null;
                }
                mutableLiveDataIsEnabledMessage.setValue(action);
            }
        });
        Iterator<T> it = acquisitionComponentAdapter.IsEnabledMessage(p0.FlutterError().getComponentsList()).iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                for (View view : acquisitionComponentAdapter.IsEnabledMessage(p0.FlutterError().getFooterButtons())) {
                    TreasuryConfirmationFragmentBinding treasuryConfirmationFragmentBinding = this.ColorUtilsCompanion;
                    if (treasuryConfirmationFragmentBinding != null && (treasuryConfirmationFragmentContentBinding = treasuryConfirmationFragmentBinding.FlutterError) != null) {
                        int i2 = WakelockPlusApiCompanion + 9;
                        ToggleMessageCompanion = i2 % 128;
                        int i3 = i2 % 2;
                        LinearLayout linearLayout2 = treasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion;
                        if (linearLayout2 != null) {
                            int i4 = WakelockPlusApiCompanion + 109;
                            ToggleMessageCompanion = i4 % 128;
                            int i5 = i4 % 2;
                            linearLayout2.addView(view);
                            if (i5 != 0) {
                                throw null;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                return;
            }
            int i6 = WakelockPlusApiCompanion + 17;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            View view2 = (View) it.next();
            TreasuryConfirmationFragmentBinding treasuryConfirmationFragmentBinding2 = this.ColorUtilsCompanion;
            if (treasuryConfirmationFragmentBinding2 != null) {
                int i8 = WakelockPlusApiCompanion + 75;
                ToggleMessageCompanion = i8 % 128;
                if (i8 % 2 != 0) {
                    TreasuryConfirmationFragmentContentBinding treasuryConfirmationFragmentContentBinding2 = treasuryConfirmationFragmentBinding2.FlutterError;
                    obj.hashCode();
                    throw null;
                }
                TreasuryConfirmationFragmentContentBinding treasuryConfirmationFragmentContentBinding3 = treasuryConfirmationFragmentBinding2.FlutterError;
                if (treasuryConfirmationFragmentContentBinding3 != null && (linearLayout = treasuryConfirmationFragmentContentBinding3.ColorUtilsCompanion) != null) {
                    int i9 = ToggleMessageCompanion + 49;
                    WakelockPlusApiCompanion = i9 % 128;
                    if (i9 % 2 == 0) {
                        linearLayout.addView(view2);
                        throw null;
                    }
                    linearLayout.addView(view2);
                }
            }
        }
    }

    private final void IsEnabledMessageCompanion(AcquisitionEvent.Analytics.ScreenView p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IAcquisitionAnalytics analytics = getAnalytics();
        if (i3 != 0) {
            analytics.IsEnabledMessage(AcquisitionAnalyticsExtensionsKt.ColorUtils(this, p0.getEvent()));
        } else {
            analytics.IsEnabledMessage(AcquisitionAnalyticsExtensionsKt.ColorUtils(this, p0.getEvent()));
            throw null;
        }
    }

    private final void FlutterError(AcquisitionAnalyticsEventVO p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        getAnalytics().IsEnabledMessage(p0);
        int i4 = ToggleMessageCompanion + 51;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(TreasuryConfirmationFragment treasuryConfirmationFragment, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 37;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasuryConfirmationFragment, "");
        ((TreasuryConfirmationViewModel) IsEnabledMessageCompanion(1742171470, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{treasuryConfirmationFragment}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1742171468)).ColorUtilsCompanion(acquisitionActionVO);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 29;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        AcquisitionErrorView acquisitionErrorView;
        final TreasuryConfirmationFragment treasuryConfirmationFragment = (TreasuryConfirmationFragment) objArr[0];
        AcquisitionState.Error error = (AcquisitionState.Error) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 93;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        TreasuryConfirmationFragmentBinding treasuryConfirmationFragmentBinding = treasuryConfirmationFragment.ColorUtilsCompanion;
        if (treasuryConfirmationFragmentBinding != null && (acquisitionErrorView = treasuryConfirmationFragmentBinding.IsEnabledMessageCompanion) != null) {
            acquisitionErrorView.setAnalytics(treasuryConfirmationFragment.getAnalytics());
            AcquisitionErrorVO acquisitionErrorVO = (AcquisitionErrorVO) error.IsEnabledMessage();
            if (acquisitionErrorVO != null) {
                acquisitionErrorView.IsEnabledMessageCompanion(acquisitionErrorVO, new Function1() { // from class: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment$$ExternalSyntheticLambda7
                    private static int ColorUtils = 1;
                    private static int ColorUtilsCompanion;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i4 = 2 % 2;
                        int i5 = ColorUtils + 71;
                        ColorUtilsCompanion = i5 % 128;
                        if (i5 % 2 == 0) {
                            return (Unit) TreasuryConfirmationFragment.IsEnabledMessageCompanion(1241977019, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{this.IsEnabledMessage, (AcquisitionActionVO) obj}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1241977018);
                        }
                        throw null;
                    }
                });
            }
        }
        Throwable thColorUtilsCompanion = error.ColorUtilsCompanion();
        if (thColorUtilsCompanion != null) {
            treasuryConfirmationFragment.getAnalytics().ColorUtils(new AcquisitionSendErrorEventVO(thColorUtilsCompanion, "ConfirmationScreen"));
        }
        int i4 = WakelockPlusApiCompanion + 63;
        ToggleMessageCompanion = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/treasury/confirmation/presentation/TreasuryConfirmationFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        TreasuryConfirmationFragment treasuryConfirmationFragment = (TreasuryConfirmationFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 71;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strWakelockPlusApiCompanion = WakelockPlusApiCompanion(treasuryConfirmationFragment);
        if (i3 == 0) {
            int i4 = 53 / 0;
        }
        return strWakelockPlusApiCompanion;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        TreasuryConfirmationFragment treasuryConfirmationFragment = (TreasuryConfirmationFragment) objArr[0];
        AcquisitionActionVO acquisitionActionVO = (AcquisitionActionVO) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(treasuryConfirmationFragment, acquisitionActionVO);
        int i4 = ToggleMessageCompanion + 87;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setAnalytics(IAcquisitionAnalytics iAcquisitionAnalytics) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iAcquisitionAnalytics, "");
        this.analytics = iAcquisitionAnalytics;
        int i4 = WakelockPlusApiCompanion + 29;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 96 / 0;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        IsEnabledMessageCompanion(-1115857991, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{this}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1115857997);
    }

    private final SafeObserver<AcquisitionEvent> Messages_gKt() {
        return (SafeObserver) IsEnabledMessageCompanion(374135451, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{this}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -374135447);
    }

    private final void IsEnabledMessage(AcquisitionState.Error<AcquisitionErrorVO> p0) {
        IsEnabledMessageCompanion(845993826, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{this, p0}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -845993826);
    }

    private final TreasuryConfirmationViewModel IsEnabledMessage() {
        return (TreasuryConfirmationViewModel) IsEnabledMessageCompanion(1742171470, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{this}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1742171468);
    }

    public static final /* synthetic */ TreasuryMainViewModel IsEnabledMessage(TreasuryConfirmationFragment treasuryConfirmationFragment) {
        return (TreasuryMainViewModel) IsEnabledMessageCompanion(242872865, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{treasuryConfirmationFragment}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -242872862);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(TreasuryConfirmationFragment treasuryConfirmationFragment, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 35;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils(treasuryConfirmationFragment, acquisitionActionVO);
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtils = ColorUtils(treasuryConfirmationFragment, acquisitionActionVO);
        int i3 = ToggleMessageCompanion + 99;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return unitColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ String IsEnabledMessageCompanion(TreasuryConfirmationFragment treasuryConfirmationFragment) {
        return (String) IsEnabledMessageCompanion(-2021728963, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{treasuryConfirmationFragment}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 2021728968);
    }

    public static /* synthetic */ double ColorUtilsCompanion(TreasuryConfirmationFragment treasuryConfirmationFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        double dFlutterError = FlutterError(treasuryConfirmationFragment);
        int i4 = ToggleMessageCompanion + 63;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return dFlutterError;
    }

    public static /* synthetic */ String ColorUtils(TreasuryConfirmationFragment treasuryConfirmationFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strWakelockPlusApi = WakelockPlusApi(treasuryConfirmationFragment);
        int i4 = ToggleMessageCompanion + 91;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strWakelockPlusApi;
    }

    public static /* synthetic */ Unit FlutterError(TreasuryConfirmationFragment treasuryConfirmationFragment, AcquisitionEvent acquisitionEvent) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 71;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(treasuryConfirmationFragment, acquisitionEvent);
        if (i3 == 0) {
            int i4 = 6 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 115;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessage(TreasuryConfirmationFragment treasuryConfirmationFragment, AcquisitionOrderEvent acquisitionOrderEvent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 101;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(treasuryConfirmationFragment, acquisitionOrderEvent);
        int i4 = WakelockPlusApiCompanion + 25;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessage(TreasuryConfirmationFragment treasuryConfirmationFragment, AcquisitionActionVO acquisitionActionVO) {
        return (Unit) IsEnabledMessageCompanion(1241977019, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{treasuryConfirmationFragment, acquisitionActionVO}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1241977018);
    }

    public static /* synthetic */ Unit ColorUtils(TreasuryConfirmationFragment treasuryConfirmationFragment, AcquisitionState acquisitionState) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(treasuryConfirmationFragment, acquisitionState);
        int i4 = ToggleMessageCompanion + 3;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }
}
