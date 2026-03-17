package br.com.xpinc.treasury.scheduler.presentation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.MutableLiveData;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import br.com.xpinc.acquisition.analytics.domain.AcquisitionAnalyticsExtensionsKt;
import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventVO;
import br.com.xpinc.acquisition.analytics.model.AcquisitionSendErrorEventVO;
import br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics;
import br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView;
import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.base.model.AcquisitionValidateDateResponse;
import br.com.xpinc.acquisition.base.model.events.AcquisitionEvent;
import br.com.xpinc.acquisition.base.model.order.ValidateDateEvent;
import br.com.xpinc.acquisition.commons.formatter.DateExtKt;
import br.com.xpinc.acquisition.commons.layout.AcquisitionState;
import br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter;
import br.com.xpinc.acquisition.components.datepicker.presentation.DatePickerView;
import br.com.xpinc.acquisition.components.datepickerinput.model.AcquisitionDatePickerVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionRequestBodyVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueView;
import br.com.xpinc.acquisition.components.titlevalue.model.AcquisitionTitleValueVO;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.soma.toggle.BuildConfig;
import br.com.xpinc.treasury.databinding.FragmentTreasurySchedulerBinding;
import br.com.xpinc.treasury.databinding.FragmentTreasurySchedulerContentBinding;
import br.com.xpinc.treasury.main.presentation.TreasuryMainViewModel;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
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

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 M2\u00020\u0001:\u0001MB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J-\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J!\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00140\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00150\u001bH\u0002¢\u0006\u0004\b\u001a\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020#2\u0006\u0010\t\u001a\u00020#H\u0002¢\u0006\u0004\b\u001a\u0010$J\u001f\u0010&\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020%2\u0006\u0010\t\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J'\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020%2\u0006\u0010\t\u001a\u00020#2\u0006\u0010\u000b\u001a\u00020#H\u0002¢\u0006\u0004\b\u001a\u0010(J!\u0010)\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010#2\u0006\u0010\t\u001a\u00020#H\u0002¢\u0006\u0004\b)\u0010$J\u001d\u0010\u001a\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00160*H\u0002¢\u0006\u0004\b\u001a\u0010+J\u0015\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u0013H\u0002¢\u0006\u0004\b-\u0010\u0018J'\u0010)\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020#2\u0006\u0010\t\u001a\u00020#2\u0006\u0010\u000b\u001a\u00020#H\u0002¢\u0006\u0004\b)\u0010.J\u001f\u0010)\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020/2\u0006\u0010\t\u001a\u00020#H\u0002¢\u0006\u0004\b)\u00100J\u001f\u0010&\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u0002012\u0006\u0010\t\u001a\u00020#H\u0002¢\u0006\u0004\b&\u00102R\u0018\u0010)\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u00104R\u001b\u0010!\u001a\u0002058CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u00106\u001a\u0004\b!\u00107R\u001b\u0010\u001e\u001a\u00020#8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b8\u00106\u001a\u0004\b\u001e\u00109R\u001b\u0010&\u001a\u00020:8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u00106\u001a\u0004\b)\u0010;R\u001b\u0010\u001a\u001a\u00020<8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b&\u0010=\u001a\u0004\b&\u0010>R\"\u0010@\u001a\u00020?8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010G\u001a\u00020F8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010L"}, d2 = {"Lbr/com/xpinc/treasury/scheduler/presentation/TreasurySchedulerFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "", "onDestroyView", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "ToggleMessage", "WakelockPlusApi", "Lbr/com/xpinc/mobile/commons/livedata/SafeObserver;", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;", "WakelockPlusApiCompanion", "()Lbr/com/xpinc/mobile/commons/livedata/SafeObserver;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Success;", "(Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Success;)V", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$ScreenView;", "ColorUtils", "(Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$ScreenView;)V", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "ColorUtilsCompanion", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)V", "", "(Ljava/lang/String;Ljava/lang/String;)V", "", "FlutterError", "(JLjava/lang/String;)V", "(JLjava/lang/String;Ljava/lang/String;)V", "IsEnabledMessage", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Error;", "(Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Error;)V", "Lbr/com/xpinc/acquisition/base/model/order/ValidateDateEvent;", "Messages_gKt", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/acquisition/base/model/AcquisitionValidateDateResponse;", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionValidateDateResponse;Ljava/lang/String;)V", "", "(ZLjava/lang/String;)V", "Lbr/com/xpinc/treasury/databinding/FragmentTreasurySchedulerBinding;", "Lbr/com/xpinc/treasury/databinding/FragmentTreasurySchedulerBinding;", "Lbr/com/xpinc/treasury/main/presentation/TreasuryMainViewModel;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/treasury/main/presentation/TreasuryMainViewModel;", "ToggleMessageCompanion", "()Ljava/lang/String;", "", "()D", "Lbr/com/xpinc/treasury/scheduler/presentation/TreasurySchedulerViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xpinc/treasury/scheduler/presentation/TreasurySchedulerViewModel;", "Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "analytics", "Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "getAnalytics", "()Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "setAnalytics", "(Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;)V", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "remoteConfig", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "getRemoteConfig", "()Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "setRemoteConfig", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasurySchedulerFragment extends BaseMvvmFragment {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.property1(new PropertyReference1Impl(TreasurySchedulerFragment.class, "successViewModel", "getSuccessViewModel()Lbr/com/xpinc/treasury/scheduler/presentation/TreasurySchedulerViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FragmentViewModelDelegate IsEnabledMessageCompanion;
    private FragmentTreasurySchedulerBinding IsEnabledMessage;

    @Inject
    public IAcquisitionAnalytics analytics;

    @Inject
    public RemoteConfig remoteConfig;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment$$ExternalSyntheticLambda6
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 9;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            String strFlutterError = TreasurySchedulerFragment.FlutterError(this.IsEnabledMessageCompanion);
            int i4 = ColorUtilsCompanion + 87;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return strFlutterError;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment$$ExternalSyntheticLambda7
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Double dValueOf;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 23;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                Object[] objArr = {this.IsEnabledMessageCompanion};
                dValueOf = Double.valueOf(((Double) TreasurySchedulerFragment.IsEnabledMessageCompanion(1085991062, -1085991061, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion())).doubleValue());
                int i3 = 90 / 0;
            } else {
                Object[] objArr2 = {this.IsEnabledMessageCompanion};
                dValueOf = Double.valueOf(((Double) TreasurySchedulerFragment.IsEnabledMessageCompanion(1085991062, -1085991061, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr2, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion())).doubleValue());
            }
            int i4 = ColorUtils + 49;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return dValueOf;
        }
    });

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~(i7 | i);
        int i9 = ~i;
        int i10 = ~((~i4) | i9);
        int i11 = ~(i9 | i2);
        int i12 = i10 | i11;
        int i13 = (~(i4 | i7)) | i11 | i8;
        int i14 = i + i2 + i3 + ((-168536539) * i6) + (1787681333 * i5);
        int i15 = i14 * i14;
        int i16 = ((-1349843359) * i) + 1460535296 + ((-923239215) * i2) + ((-1716058528) * i8) + (i12 * (-1289454384)) + ((-1289454384) * i13) + (366215168 * i3) + (1604583424 * i6) + (216268800 * i5) + (1778253824 * i15);
        int i17 = (i * (-925914073)) + 175428941 + (i2 * (-925912777)) + (i8 * (-864)) + (i12 * 432) + (i13 * 432) + (i3 * (-925913209)) + (i6 * 1252505731) + (i5 * 30625011) + (i15 * (-2030960640));
        switch (i16 + (i17 * i17 * 899809280)) {
            case 1:
                return ColorUtils(objArr);
            case 2:
                return ColorUtilsCompanion(objArr);
            case 3:
                return IsEnabledMessage(objArr);
            case 4:
                return FlutterError(objArr);
            case 5:
                return WakelockPlusApi(objArr);
            case 6:
                return ToggleMessage(objArr);
            case 7:
                return WakelockPlusApiCompanion(objArr);
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    public TreasurySchedulerFragment() {
        final TreasurySchedulerFragment treasurySchedulerFragment = this;
        this.ColorUtilsCompanion = FragmentViewModelLazyKt.IsEnabledMessage(treasurySchedulerFragment, Reflection.getOrCreateKotlinClass(TreasuryMainViewModel.class), new Function0<ViewModelStore>() { // from class: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment$special$$inlined$activityViewModels$default$1
            private static int $FlutterError = 1;
            private static int $IsEnabledMessage;

            public final ViewModelStore ColorUtils() {
                int i = 2 % 2;
                int i2 = $FlutterError + 33;
                $IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    FragmentActivity fragmentActivityRequireActivity = treasurySchedulerFragment.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity.getStore(), "");
                    throw null;
                }
                FragmentActivity fragmentActivityRequireActivity2 = treasurySchedulerFragment.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "");
                ViewModelStore store = fragmentActivityRequireActivity2.getStore();
                Intrinsics.checkNotNullExpressionValue(store, "");
                return store;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelStore invoke() {
                ViewModelStore viewModelStoreColorUtils;
                int i = 2 % 2;
                int i2 = $IsEnabledMessage + 77;
                $FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    viewModelStoreColorUtils = ColorUtils();
                    int i3 = 94 / 0;
                } else {
                    viewModelStoreColorUtils = ColorUtils();
                }
                int i4 = $IsEnabledMessage + 115;
                $FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return viewModelStoreColorUtils;
                }
                throw null;
            }

            {
                super(0);
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment$special$$inlined$activityViewModels$default$2
            private static int $FlutterError = 0;
            private static int $IsEnabledMessageCompanion = 1;

            public final ViewModelProvider.Factory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = $IsEnabledMessageCompanion + 67;
                $FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    FragmentActivity fragmentActivityRequireActivity = treasurySchedulerFragment.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
                    return fragmentActivityRequireActivity.getDefaultViewModelProviderFactory();
                }
                FragmentActivity fragmentActivityRequireActivity2 = treasurySchedulerFragment.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "");
                ViewModelProvider.Factory defaultViewModelProviderFactory = fragmentActivityRequireActivity2.getDefaultViewModelProviderFactory();
                int i3 = 71 / 0;
                return defaultViewModelProviderFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = $FlutterError + 9;
                $IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i4 = $IsEnabledMessageCompanion + 121;
                $FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return factoryIsEnabledMessageCompanion;
            }

            {
                super(0);
            }
        });
        final TreasurySchedulerFragment treasurySchedulerFragment2 = this;
        this.IsEnabledMessageCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(TreasurySchedulerViewModel.class), treasurySchedulerFragment2, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 59;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = treasurySchedulerFragment2.getFactory();
                int i4 = ColorUtilsCompanion + 71;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return factory;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 111;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    IsEnabledMessageCompanion();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i3 = ColorUtilsCompanion + 43;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                return daggerViewModelFactoryIsEnabledMessageCompanion;
            }
        });
    }

    public static final /* synthetic */ TreasuryMainViewModel ColorUtilsCompanion(TreasurySchedulerFragment treasurySchedulerFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            treasurySchedulerFragment.ColorUtilsCompanion();
            throw null;
        }
        TreasuryMainViewModel treasuryMainViewModelColorUtilsCompanion = treasurySchedulerFragment.ColorUtilsCompanion();
        int i3 = ToggleMessage + 111;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 15 / 0;
        }
        return treasuryMainViewModelColorUtilsCompanion;
    }

    private final TreasuryMainViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        TreasuryMainViewModel treasuryMainViewModel = (TreasuryMainViewModel) this.ColorUtilsCompanion.getValue();
        int i3 = Messages_gKt + 81;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return treasuryMainViewModel;
        }
        throw null;
    }

    private final String ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) this.ColorUtils.getValue();
        int i4 = ToggleMessage + 79;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    private static final String IsEnabledMessageCompanion(TreasurySchedulerFragment treasurySchedulerFragment) {
        String string;
        int i = 2 % 2;
        int i2 = ToggleMessage + 59;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasurySchedulerFragment, "");
        Bundle arguments = treasurySchedulerFragment.getArguments();
        if (arguments != null) {
            int i4 = ToggleMessage + 43;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            string = arguments.getString("URL_PATH_EXTRA");
            if (i5 == 0) {
                int i6 = 41 / 0;
            }
        } else {
            string = null;
        }
        if (string != null) {
            return string;
        }
        int i7 = Messages_gKt + 55;
        ToggleMessage = i7 % 128;
        int i8 = i7 % 2;
        return "";
    }

    private final double IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 75;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return ((Number) this.FlutterError.getValue()).doubleValue();
        }
        ((Number) this.FlutterError.getValue()).doubleValue();
        throw null;
    }

    private static final double IsEnabledMessage(TreasurySchedulerFragment treasurySchedulerFragment) {
        double d;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(treasurySchedulerFragment, "");
        Bundle arguments = treasurySchedulerFragment.getArguments();
        if (arguments != null) {
            int i2 = ToggleMessage + 35;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                arguments.getDouble("QUANTITY_EXTRA");
                throw null;
            }
            d = arguments.getDouble("QUANTITY_EXTRA");
        } else {
            d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        int i3 = ToggleMessage + 85;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 84 / 0;
        }
        return d;
    }

    static {
        int i = WakelockPlusApiCompanion + 7;
        WakelockPlusApi = i % 128;
        if (i % 2 != 0) {
            int i2 = 6 / 0;
        }
    }

    private final TreasurySchedulerViewModel FlutterError() {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        TreasurySchedulerFragment treasurySchedulerFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ToggleMessage + 103;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            fragmentViewModelDelegate = this.IsEnabledMessageCompanion;
            treasurySchedulerFragment = this;
            kProperty = ColorUtilsCompanion[1];
        } else {
            fragmentViewModelDelegate = this.IsEnabledMessageCompanion;
            treasurySchedulerFragment = this;
            kProperty = ColorUtilsCompanion[0];
        }
        return (TreasurySchedulerViewModel) fragmentViewModelDelegate.FlutterError(treasurySchedulerFragment, kProperty);
    }

    public final IAcquisitionAnalytics getAnalytics() {
        int i = 2 % 2;
        IAcquisitionAnalytics iAcquisitionAnalytics = this.analytics;
        if (iAcquisitionAnalytics != null) {
            int i2 = ToggleMessage + 1;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            return iAcquisitionAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = Messages_gKt + 75;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 98 / 0;
        }
        return null;
    }

    public final RemoteConfig getRemoteConfig() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        RemoteConfig remoteConfig = this.remoteConfig;
        if (remoteConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 79;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return remoteConfig;
        }
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 109;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onDestroyView();
        this.IsEnabledMessage = null;
        if (i3 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003e A[PHI: r7
      0x003e: PHI (r7v8 br.com.xpinc.treasury.databinding.FragmentTreasurySchedulerBinding) = 
      (r7v7 br.com.xpinc.treasury.databinding.FragmentTreasurySchedulerBinding)
      (r7v13 br.com.xpinc.treasury.databinding.FragmentTreasurySchedulerBinding)
     binds: [B:8:0x003c, B:5:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object WakelockPlusApi(java.lang.Object[] r7) {
        /*
            r0 = 0
            r1 = r7[r0]
            br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment r1 = (br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment) r1
            r2 = 1
            r2 = r7[r2]
            android.view.LayoutInflater r2 = (android.view.LayoutInflater) r2
            r3 = 2
            r4 = r7[r3]
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            r5 = 3
            r7 = r7[r5]
            android.os.Bundle r7 = (android.os.Bundle) r7
            int r7 = r3 % r3
            int r7 = br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment.Messages_gKt
            int r7 = r7 + 37
            int r5 = r7 % 128
            br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment.ToggleMessage = r5
            int r7 = r7 % r3
            java.lang.String r5 = ""
            r6 = 0
            if (r7 == 0) goto L33
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            br.com.xpinc.treasury.databinding.FragmentTreasurySchedulerBinding r7 = br.com.xpinc.treasury.databinding.FragmentTreasurySchedulerBinding.FlutterError(r2, r4)
            r1.IsEnabledMessage = r7
            r1 = 26
            int r1 = r1 / r0
            if (r7 == 0) goto L4c
            goto L3e
        L33:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            br.com.xpinc.treasury.databinding.FragmentTreasurySchedulerBinding r7 = br.com.xpinc.treasury.databinding.FragmentTreasurySchedulerBinding.FlutterError(r2, r4)
            r1.IsEnabledMessage = r7
            if (r7 == 0) goto L4c
        L3e:
            int r0 = br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment.ToggleMessage
            int r0 = r0 + 121
            int r1 = r0 % 128
            br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment.Messages_gKt = r1
            int r0 = r0 % r3
            android.widget.ViewFlipper r7 = r7.FlutterError()
            goto L4d
        L4c:
            r7 = r6
        L4d:
            android.view.View r7 = (android.view.View) r7
            int r0 = br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment.Messages_gKt
            int r0 = r0 + 97
            int r1 = r0 % 128
            br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment.ToggleMessage = r1
            int r0 = r0 % r3
            if (r0 != 0) goto L5b
            return r7
        L5b:
            r6.hashCode()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment.WakelockPlusApi(java.lang.Object[]):java.lang.Object");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
            IsEnabledMessageCompanion(-781657007, 781657013, BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{this}, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
            return;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        int iColorUtilsCompanion2 = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(-781657007, 781657013, BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion2, new Object[]{this}, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
        throw null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        TreasurySchedulerFragment treasurySchedulerFragment = (TreasurySchedulerFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 79;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        treasurySchedulerFragment.WakelockPlusApi();
        if (i3 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        TreasurySchedulerViewModel treasurySchedulerViewModelFlutterError = FlutterError();
        treasurySchedulerViewModelFlutterError.FlutterError().observe(getViewLifecycleOwner(), WakelockPlusApiCompanion());
        treasurySchedulerViewModelFlutterError.IsEnabledMessage().observe(getViewLifecycleOwner(), IsEnabledMessageCompanion());
        treasurySchedulerViewModelFlutterError.ColorUtils().observe(getViewLifecycleOwner(), Messages_gKt());
        int i4 = ToggleMessage + 13;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final SafeObserver<AcquisitionState<AcquisitionScreenVO, AcquisitionErrorVO>> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        SafeObserver<AcquisitionState<AcquisitionScreenVO, AcquisitionErrorVO>> safeObserver = new SafeObserver<>(new Function1() { // from class: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 65;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                TreasurySchedulerFragment treasurySchedulerFragment = this.IsEnabledMessageCompanion;
                AcquisitionState acquisitionState = (AcquisitionState) obj;
                if (i4 != 0) {
                    return TreasurySchedulerFragment.IsEnabledMessageCompanion(treasurySchedulerFragment, acquisitionState);
                }
                TreasurySchedulerFragment.IsEnabledMessageCompanion(treasurySchedulerFragment, acquisitionState);
                throw null;
            }
        });
        int i2 = Messages_gKt + 11;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return safeObserver;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        TreasurySchedulerFragment treasurySchedulerFragment = (TreasurySchedulerFragment) objArr[0];
        AcquisitionState acquisitionState = (AcquisitionState) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(treasurySchedulerFragment, "");
        Intrinsics.checkNotNullParameter(acquisitionState, "");
        FragmentTreasurySchedulerBinding fragmentTreasurySchedulerBinding = treasurySchedulerFragment.IsEnabledMessage;
        if (fragmentTreasurySchedulerBinding != null) {
            int i2 = ToggleMessage + 91;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                ViewFlipper viewFlipper = fragmentTreasurySchedulerBinding.FlutterError;
                throw null;
            }
            ViewFlipper viewFlipper2 = fragmentTreasurySchedulerBinding.FlutterError;
            if (viewFlipper2 != null) {
                viewFlipper2.setDisplayedChild(acquisitionState.IsEnabledMessageCompanion());
            }
        }
        if (!(true ^ (acquisitionState instanceof AcquisitionState.Error))) {
            treasurySchedulerFragment.IsEnabledMessageCompanion((AcquisitionState.Error<AcquisitionErrorVO>) acquisitionState);
        } else if (acquisitionState instanceof AcquisitionState.Success) {
            int i3 = Messages_gKt + 27;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            treasurySchedulerFragment.IsEnabledMessageCompanion((AcquisitionState.Success<AcquisitionScreenVO>) acquisitionState);
        }
        Unit unit = Unit.INSTANCE;
        int i5 = ToggleMessage + 21;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private final SafeObserver<AcquisitionEvent> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        SafeObserver<AcquisitionEvent> safeObserver = new SafeObserver<>(new Function1() { // from class: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 5;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = TreasurySchedulerFragment.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (AcquisitionEvent) obj);
                int i5 = FlutterError + 13;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        });
        int i2 = ToggleMessage + 19;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return safeObserver;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(TreasurySchedulerFragment treasurySchedulerFragment, AcquisitionEvent acquisitionEvent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(treasurySchedulerFragment, "");
        Intrinsics.checkNotNullParameter(acquisitionEvent, "");
        if (acquisitionEvent instanceof AcquisitionEvent.RequestScreen) {
            treasurySchedulerFragment.FlutterError().FlutterError(treasurySchedulerFragment.ColorUtils(), treasurySchedulerFragment.IsEnabledMessage());
        } else if (acquisitionEvent instanceof AcquisitionEvent.ActionEvent) {
            treasurySchedulerFragment.ColorUtilsCompanion().IsEnabledMessage().setValue(((AcquisitionEvent.ActionEvent) acquisitionEvent).getAction());
        } else if (acquisitionEvent instanceof AcquisitionEvent.Analytics.ScreenView) {
            int i2 = Messages_gKt + 43;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0) {
                treasurySchedulerFragment.ColorUtils((AcquisitionEvent.Analytics.ScreenView) acquisitionEvent);
                int i3 = 86 / 0;
            } else {
                treasurySchedulerFragment.ColorUtils((AcquisitionEvent.Analytics.ScreenView) acquisitionEvent);
            }
        } else {
            if (!(acquisitionEvent instanceof AcquisitionEvent.Analytics.Ecommerce)) {
                return Unit.INSTANCE;
            }
            int i4 = ToggleMessage + 77;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            treasurySchedulerFragment.ColorUtilsCompanion(((AcquisitionEvent.Analytics.Ecommerce) acquisitionEvent).getEvent());
        }
        treasurySchedulerFragment.FlutterError().IsEnabledMessage().setValue(AcquisitionEvent.Idle.INSTANCE);
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        TreasurySchedulerFragment treasurySchedulerFragment = (TreasurySchedulerFragment) objArr[0];
        AcquisitionDatePickerVO acquisitionDatePickerVO = (AcquisitionDatePickerVO) objArr[1];
        int i = 2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(treasurySchedulerFragment, "");
        String uniqueId = acquisitionDatePickerVO != null ? acquisitionDatePickerVO.getUniqueId() : null;
        if (uniqueId == null) {
            int i2 = ToggleMessage + 37;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            uniqueId = "";
        }
        String endpoint = acquisitionDatePickerVO != null ? acquisitionDatePickerVO.getEndpoint() : null;
        if (endpoint == null) {
            int i3 = Messages_gKt;
            int i4 = i3 + 11;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 107;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
        } else {
            str = endpoint;
        }
        treasurySchedulerFragment.IsEnabledMessageCompanion(uniqueId, str);
        return Unit.INSTANCE;
    }

    private static final Unit FlutterError(TreasurySchedulerFragment treasurySchedulerFragment, AcquisitionActionVO acquisitionActionVO) {
        AcquisitionActionVO acquisitionActionVOCopy$default;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(treasurySchedulerFragment, "");
        AcquisitionRequestBodyVO acquisitionRequestBodyVO = new AcquisitionRequestBodyVO(null, null, String.valueOf(treasurySchedulerFragment.IsEnabledMessage()), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 268435451, null);
        TreasurySchedulerViewModel treasurySchedulerViewModelFlutterError = treasurySchedulerFragment.FlutterError();
        if (acquisitionActionVO != null) {
            int i2 = ToggleMessage + 61;
            Messages_gKt = i2 % 128;
            acquisitionActionVOCopy$default = i2 % 2 == 0 ? AcquisitionActionVO.copy$default(acquisitionActionVO, null, null, null, null, acquisitionRequestBodyVO, false, null, 28, null) : AcquisitionActionVO.copy$default(acquisitionActionVO, null, null, null, null, acquisitionRequestBodyVO, false, null, 111, null);
        } else {
            int i3 = ToggleMessage + 51;
            Messages_gKt = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 2 / 2;
            }
            acquisitionActionVOCopy$default = null;
        }
        treasurySchedulerViewModelFlutterError.IsEnabledMessageCompanion(acquisitionActionVOCopy$default);
        return Unit.INSTANCE;
    }

    private static final Unit FlutterError(TreasurySchedulerFragment treasurySchedulerFragment, String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasurySchedulerFragment, "");
        if (str != null) {
            int i4 = ToggleMessage + 9;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            treasurySchedulerFragment.FlutterError().IsEnabledMessage(str);
        }
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessageCompanion(AcquisitionState.Success<AcquisitionScreenVO> p0) {
        FragmentTreasurySchedulerContentBinding fragmentTreasurySchedulerContentBinding;
        FragmentTreasurySchedulerContentBinding fragmentTreasurySchedulerContentBinding2;
        LinearLayout linearLayout;
        int i = 2 % 2;
        ColorUtilsCompanion().FlutterError().setValue(p0.FlutterError().getHeader());
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        AcquisitionComponentAdapter acquisitionComponentAdapter = new AcquisitionComponentAdapter(contextRequireContext);
        acquisitionComponentAdapter.IsEnabledMessage(new Function1() { // from class: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 83;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr = {this.IsEnabledMessage, (AcquisitionDatePickerVO) obj};
                    return (Unit) TreasurySchedulerFragment.IsEnabledMessageCompanion(1033692496, -1033692496, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
                }
                Object[] objArr2 = {this.IsEnabledMessage, (AcquisitionDatePickerVO) obj};
                int i4 = 61 / 0;
                return (Unit) TreasurySchedulerFragment.IsEnabledMessageCompanion(1033692496, -1033692496, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr2, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
            }
        });
        acquisitionComponentAdapter.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 47;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = TreasurySchedulerFragment.ColorUtils(this.IsEnabledMessage, (AcquisitionActionVO) obj);
                int i5 = ColorUtils + 119;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        });
        acquisitionComponentAdapter.FlutterError(new Function1() { // from class: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 37;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.IsEnabledMessage, (String) obj};
                Unit unit = (Unit) TreasurySchedulerFragment.IsEnabledMessageCompanion(-1322300311, 1322300314, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
                int i5 = FlutterError + 47;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        });
        acquisitionComponentAdapter.FlutterError(new AcquisitionTitleValueView.Listener() { // from class: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment$onSuccessState$1$4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueView.Listener
            public final void IsEnabledMessageCompanion(AcquisitionTitleValueVO p02) {
                AcquisitionActionVO action;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 75;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                MutableLiveData<AcquisitionActionVO> mutableLiveDataIsEnabledMessage = TreasurySchedulerFragment.ColorUtilsCompanion(this.ColorUtils).IsEnabledMessage();
                if (p02 != null) {
                    int i5 = IsEnabledMessageCompanion + 73;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    action = p02.getAction();
                    if (i6 == 0) {
                        int i7 = 40 / 0;
                    }
                } else {
                    action = null;
                }
                mutableLiveDataIsEnabledMessage.setValue(action);
            }
        });
        for (View view : acquisitionComponentAdapter.IsEnabledMessage(p0.FlutterError().getComponentsList())) {
            int i2 = Messages_gKt + 99;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            FragmentTreasurySchedulerBinding fragmentTreasurySchedulerBinding = this.IsEnabledMessage;
            if (fragmentTreasurySchedulerBinding != null && (fragmentTreasurySchedulerContentBinding2 = fragmentTreasurySchedulerBinding.ColorUtilsCompanion) != null && (linearLayout = fragmentTreasurySchedulerContentBinding2.IsEnabledMessage) != null) {
                linearLayout.addView(view);
                int i4 = Messages_gKt + 113;
                ToggleMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        }
        for (View view2 : acquisitionComponentAdapter.IsEnabledMessage(p0.FlutterError().getFooterButtons())) {
            int i6 = Messages_gKt + 111;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
            FragmentTreasurySchedulerBinding fragmentTreasurySchedulerBinding2 = this.IsEnabledMessage;
            if (fragmentTreasurySchedulerBinding2 != null && (fragmentTreasurySchedulerContentBinding = fragmentTreasurySchedulerBinding2.ColorUtilsCompanion) != null) {
                int i8 = ToggleMessage + 93;
                Messages_gKt = i8 % 128;
                int i9 = i8 % 2;
                LinearLayout linearLayout2 = fragmentTreasurySchedulerContentBinding.IsEnabledMessageCompanion;
                if (linearLayout2 != null) {
                    linearLayout2.addView(view2);
                }
            }
        }
    }

    private final void ColorUtils(AcquisitionEvent.Analytics.ScreenView p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        ToggleMessage = i2 % 128;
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

    private final void ColorUtilsCompanion(AcquisitionAnalyticsEventVO p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        getAnalytics().IsEnabledMessage(p0);
        int i4 = ToggleMessage + 61;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(TreasurySchedulerFragment treasurySchedulerFragment, String str, String str2, long j) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasurySchedulerFragment, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        treasurySchedulerFragment.FlutterError(j, str);
        treasurySchedulerFragment.IsEnabledMessageCompanion(j, str, str2);
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 15;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion(final String p0, final String p1) {
        int i = 2 % 2;
        DatePickerView.Companion companion = DatePickerView.INSTANCE;
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "");
        DatePickerView.Companion.IsEnabledMessage(parentFragmentManager, new Function1() { // from class: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment$$ExternalSyntheticLambda9
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 69;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = TreasurySchedulerFragment.FlutterError(this.ColorUtilsCompanion, p0, p1, ((Long) obj).longValue());
                int i5 = ColorUtils + 87;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        }).IsEnabledMessage();
        int i2 = Messages_gKt + 31;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private final void FlutterError(long p0, String p1) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(DateExtKt.IsEnabledMessage(p0), p1);
        } else {
            IsEnabledMessage(DateExtKt.IsEnabledMessage(p0), p1);
            throw null;
        }
    }

    private final void IsEnabledMessageCompanion(long p0, String p1, String p2) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 79;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FlutterError().ColorUtilsCompanion(p2, DateExtKt.ColorUtilsCompanion(p0), p1);
        int i4 = Messages_gKt + 67;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e A[PHI: r2
      0x001e: PHI (r2v3 br.com.xpinc.treasury.databinding.FragmentTreasurySchedulerBinding) = 
      (r2v2 br.com.xpinc.treasury.databinding.FragmentTreasurySchedulerBinding)
      (r2v7 br.com.xpinc.treasury.databinding.FragmentTreasurySchedulerBinding)
     binds: [B:10:0x001c, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            if (r6 == 0) goto L66
            int r1 = br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment.ToggleMessage
            int r2 = r1 + 25
            int r3 = r2 % 128
            br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment.Messages_gKt = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 != 0) goto L1a
            br.com.xpinc.treasury.databinding.FragmentTreasurySchedulerBinding r2 = r5.IsEnabledMessage
            r4 = 53
            int r4 = r4 / 0
            if (r2 == 0) goto L3d
            goto L1e
        L1a:
            br.com.xpinc.treasury.databinding.FragmentTreasurySchedulerBinding r2 = r5.IsEnabledMessage
            if (r2 == 0) goto L3d
        L1e:
            int r1 = r1 + 109
            int r4 = r1 % 128
            br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment.Messages_gKt = r4
            int r1 = r1 % r0
            br.com.xpinc.treasury.databinding.FragmentTreasurySchedulerContentBinding r1 = r2.ColorUtilsCompanion
            if (r1 == 0) goto L3d
            android.widget.LinearLayout r1 = r1.IsEnabledMessage
            if (r1 == 0) goto L3d
            int r2 = br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment.ToggleMessage
            int r2 = r2 + 31
            int r4 = r2 % 128
            br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment.Messages_gKt = r4
            int r2 = r2 % r0
            android.view.View r0 = r1.findViewWithTag(r7)
            com.xpinc.soma.textfield.SomaInputLayout r0 = (com.xpinc.soma.textfield.SomaInputLayout) r0
            goto L3e
        L3d:
            r0 = r3
        L3e:
            if (r0 == 0) goto L58
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r7)
            java.lang.String r7 = "-date-picker-edit-text"
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            android.view.View r7 = r0.findViewWithTag(r7)
            r3 = r7
            com.xpinc.soma.textfield.SomaEditText r3 = (com.xpinc.soma.textfield.SomaEditText) r3
        L58:
            if (r3 == 0) goto L66
            android.text.SpannableStringBuilder r7 = new android.text.SpannableStringBuilder
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            r7.<init>(r6)
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            r3.setText(r7)
        L66:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment.IsEnabledMessage(java.lang.String, java.lang.String):void");
    }

    private static final Unit IsEnabledMessageCompanion(TreasurySchedulerFragment treasurySchedulerFragment, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasurySchedulerFragment, "");
        treasurySchedulerFragment.FlutterError().ColorUtilsCompanion(acquisitionActionVO);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 5;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void IsEnabledMessageCompanion(AcquisitionState.Error<AcquisitionErrorVO> p0) {
        AcquisitionErrorView acquisitionErrorView;
        int i = 2 % 2;
        int i2 = ToggleMessage + 109;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FragmentTreasurySchedulerBinding fragmentTreasurySchedulerBinding = this.IsEnabledMessage;
        if (fragmentTreasurySchedulerBinding != null && (acquisitionErrorView = fragmentTreasurySchedulerBinding.IsEnabledMessage) != null) {
            acquisitionErrorView.setAnalytics(getAnalytics());
            AcquisitionErrorVO acquisitionErrorVOIsEnabledMessage = p0.IsEnabledMessage();
            if (acquisitionErrorVOIsEnabledMessage != null) {
                acquisitionErrorView.IsEnabledMessageCompanion(acquisitionErrorVOIsEnabledMessage, new Function1() { // from class: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment$$ExternalSyntheticLambda5
                    private static int ColorUtils = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i4 = 2 % 2;
                        int i5 = IsEnabledMessageCompanion + 7;
                        ColorUtils = i5 % 128;
                        int i6 = i5 % 2;
                        TreasurySchedulerFragment treasurySchedulerFragment = this.FlutterError;
                        AcquisitionActionVO acquisitionActionVO = (AcquisitionActionVO) obj;
                        if (i6 == 0) {
                            return TreasurySchedulerFragment.IsEnabledMessage(treasurySchedulerFragment, acquisitionActionVO);
                        }
                        TreasurySchedulerFragment.IsEnabledMessage(treasurySchedulerFragment, acquisitionActionVO);
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                });
            }
        }
        Throwable thColorUtilsCompanion = p0.ColorUtilsCompanion();
        if (thColorUtilsCompanion != null) {
            getAnalytics().ColorUtils(new AcquisitionSendErrorEventVO(thColorUtilsCompanion, "SchedulerScreen"));
        }
        int i4 = Messages_gKt + 119;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private final SafeObserver<ValidateDateEvent> Messages_gKt() {
        int i = 2 % 2;
        SafeObserver<ValidateDateEvent> safeObserver = new SafeObserver<>(new Function1() { // from class: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 41;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = TreasurySchedulerFragment.ColorUtils(this.FlutterError, (ValidateDateEvent) obj);
                int i5 = IsEnabledMessage + 59;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtils;
                }
                throw null;
            }
        });
        int i2 = Messages_gKt + 33;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return safeObserver;
    }

    private static final Unit ColorUtilsCompanion(TreasurySchedulerFragment treasurySchedulerFragment, ValidateDateEvent validateDateEvent) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 77;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasurySchedulerFragment, "");
        Intrinsics.checkNotNullParameter(validateDateEvent, "");
        if (validateDateEvent instanceof ValidateDateEvent.ValidateDate) {
            ValidateDateEvent.ValidateDate validateDate = (ValidateDateEvent.ValidateDate) validateDateEvent;
            treasurySchedulerFragment.IsEnabledMessage(validateDate.getUrl(), validateDate.getScheduleDate(), validateDate.getUniqueId());
        } else {
            if (!(validateDateEvent instanceof ValidateDateEvent.Success)) {
                return Unit.INSTANCE;
            }
            ValidateDateEvent.Success success = (ValidateDateEvent.Success) validateDateEvent;
            treasurySchedulerFragment.IsEnabledMessage(success.getResponse(), success.getUniqueId());
            int i4 = ToggleMessage + 57;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        }
        treasurySchedulerFragment.FlutterError().ColorUtils().setValue(ValidateDateEvent.Idle.INSTANCE);
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessage(String p0, String p1, String p2) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError().IsEnabledMessage(p0, p1, p2);
            throw null;
        }
        FlutterError().IsEnabledMessage(p0, p1, p2);
        int i3 = Messages_gKt + 61;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void IsEnabledMessage(AcquisitionValidateDateResponse p0, String p1) {
        boolean z;
        int i = 2 % 2;
        int i2 = ToggleMessage + 75;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        String calendarDate = p0.getCalendarDate();
        if (calendarDate == null || calendarDate.length() == 0) {
            z = true;
        } else {
            int i4 = ToggleMessage + 23;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            z = false;
        }
        IsEnabledMessageCompanion(344562826, -344562819, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), new Object[]{this, Boolean.valueOf(!z), p1}, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
        String calendarDate2 = p0.getCalendarDate();
        if (calendarDate2 != null) {
            IsEnabledMessage(DateExtKt.ColorUtilsCompanion(calendarDate2), p1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object WakelockPlusApiCompanion(java.lang.Object[] r13) {
        /*
            r0 = 0
            r1 = r13[r0]
            br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment r1 = (br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment) r1
            r2 = 1
            r2 = r13[r2]
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r3 = 2
            r13 = r13[r3]
            java.lang.String r13 = (java.lang.String) r13
            int r4 = r3 % r3
            int r4 = br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment.Messages_gKt
            int r4 = r4 + 55
            int r5 = r4 % 128
            br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment.ToggleMessage = r5
            int r4 = r4 % r3
            br.com.xpinc.treasury.databinding.FragmentTreasurySchedulerBinding r4 = r1.IsEnabledMessage
            java.lang.String r5 = "scheduled-date-changed-text-view"
            r6 = 0
            if (r4 == 0) goto L4a
            br.com.xpinc.treasury.databinding.FragmentTreasurySchedulerContentBinding r4 = r4.ColorUtilsCompanion
            if (r4 == 0) goto L4a
            android.widget.LinearLayout r4 = r4.IsEnabledMessage
            if (r4 == 0) goto L4a
            int r7 = br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment.Messages_gKt
            int r7 = r7 + 13
            int r8 = r7 % 128
            br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment.ToggleMessage = r8
            int r7 = r7 % r3
            android.view.View r4 = r4.findViewWithTag(r5)
            com.xpinc.soma.typography.SomaTextView r4 = (com.xpinc.soma.typography.SomaTextView) r4
            int r7 = br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment.Messages_gKt
            int r7 = r7 + 119
            int r8 = r7 % 128
            br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment.ToggleMessage = r8
            int r7 = r7 % r3
            if (r7 == 0) goto L4b
            r7 = 3
            int r7 = r7 / r3
            goto L4b
        L4a:
            r4 = r6
        L4b:
            if (r4 == 0) goto L52
            android.view.ViewParent r7 = r4.getParent()
            goto L53
        L52:
            r7 = r6
        L53:
            android.widget.LinearLayout r7 = (android.widget.LinearLayout) r7
            if (r7 == 0) goto L65
            android.view.View r4 = (android.view.View) r4
            r7.removeView(r4)
            int r4 = br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment.ToggleMessage
            int r4 = r4 + 81
            int r7 = r4 % 128
            br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment.Messages_gKt = r7
            int r4 = r4 % r3
        L65:
            if (r2 != 0) goto L68
            return r6
        L68:
            android.content.Context r8 = r1.requireContext()
            java.lang.String r2 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r2)
            com.xpinc.soma.typography.SomaTextView r2 = new com.xpinc.soma.typography.SomaTextView
            r9 = 0
            r10 = 0
            r11 = 6
            r12 = 0
            r7 = r2
            r7.<init>(r8, r9, r10, r11, r12)
            android.content.Context r4 = r2.getContext()
            int r7 = br.com.xpinc.treasury.R.string.IsEnabledMessage
            java.lang.String r4 = r4.getString(r7)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r2.setText(r4)
            r2.setTag(r5)
            br.com.xpinc.treasury.databinding.FragmentTreasurySchedulerBinding r1 = r1.IsEnabledMessage
            if (r1 == 0) goto Lb7
            br.com.xpinc.treasury.databinding.FragmentTreasurySchedulerContentBinding r1 = r1.ColorUtilsCompanion
            if (r1 == 0) goto Lb7
            android.widget.LinearLayout r1 = r1.IsEnabledMessage
            if (r1 == 0) goto Lb7
            int r4 = br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment.Messages_gKt
            int r4 = r4 + 87
            int r5 = r4 % 128
            br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment.ToggleMessage = r5
            int r4 = r4 % r3
            android.view.View r13 = r1.findViewWithTag(r13)
            com.xpinc.soma.textfield.SomaInputLayout r13 = (com.xpinc.soma.textfield.SomaInputLayout) r13
            if (r4 == 0) goto Lb0
            r1 = 45
            int r1 = r1 / r0
            if (r13 == 0) goto Lb7
            goto Lb2
        Lb0:
            if (r13 == 0) goto Lb7
        Lb2:
            android.view.View r2 = (android.view.View) r2
            r13.addView(r2)
        Lb7:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment.WakelockPlusApiCompanion(java.lang.Object[]):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/treasury/scheduler/presentation/TreasurySchedulerFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        TreasurySchedulerFragment treasurySchedulerFragment = (TreasurySchedulerFragment) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(treasurySchedulerFragment, str);
        int i4 = Messages_gKt + 107;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        TreasurySchedulerFragment treasurySchedulerFragment = (TreasurySchedulerFragment) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 123;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return Double.valueOf(IsEnabledMessage(treasurySchedulerFragment));
        }
        IsEnabledMessage(treasurySchedulerFragment);
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        TreasurySchedulerFragment treasurySchedulerFragment = (TreasurySchedulerFragment) objArr[0];
        AcquisitionDatePickerVO acquisitionDatePickerVO = (AcquisitionDatePickerVO) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 67;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        Unit unit = (Unit) IsEnabledMessageCompanion(644253932, -644253930, BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{treasurySchedulerFragment, acquisitionDatePickerVO}, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
        int i4 = ToggleMessage + 83;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 31 / 0;
        }
        return unit;
    }

    public final void setRemoteConfig(RemoteConfig remoteConfig) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.remoteConfig = remoteConfig;
        int i4 = Messages_gKt + 47;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setAnalytics(IAcquisitionAnalytics iAcquisitionAnalytics) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iAcquisitionAnalytics, "");
        this.analytics = iAcquisitionAnalytics;
        if (i3 == 0) {
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        Object[] objArr = {this, p0, p1, p2};
        return (View) IsEnabledMessageCompanion(-505337736, 505337741, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
    }

    private final void FlutterError(boolean p0, String p1) {
        Object[] objArr = {this, Boolean.valueOf(p0), p1};
        IsEnabledMessageCompanion(344562826, -344562819, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
    }

    private final void ToggleMessage() {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(-781657007, 781657013, BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{this}, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
    }

    private static final Unit IsEnabledMessageCompanion(TreasurySchedulerFragment treasurySchedulerFragment, AcquisitionDatePickerVO acquisitionDatePickerVO) {
        Object[] objArr = {treasurySchedulerFragment, acquisitionDatePickerVO};
        return (Unit) IsEnabledMessageCompanion(644253932, -644253930, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
    }

    private static final Unit ColorUtilsCompanion(TreasurySchedulerFragment treasurySchedulerFragment, AcquisitionState acquisitionState) {
        Object[] objArr = {treasurySchedulerFragment, acquisitionState};
        return (Unit) IsEnabledMessageCompanion(1562579145, -1562579141, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
    }

    public static /* synthetic */ double ColorUtils(TreasurySchedulerFragment treasurySchedulerFragment) {
        Object[] objArr = {treasurySchedulerFragment};
        return ((Double) IsEnabledMessageCompanion(1085991062, -1085991061, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion())).doubleValue();
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(TreasurySchedulerFragment treasurySchedulerFragment, AcquisitionEvent acquisitionEvent) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(treasurySchedulerFragment, acquisitionEvent);
        int i4 = Messages_gKt + 119;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit FlutterError(TreasurySchedulerFragment treasurySchedulerFragment, String str, String str2, long j) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(treasurySchedulerFragment, str, str2, j);
        int i4 = Messages_gKt + 25;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(TreasurySchedulerFragment treasurySchedulerFragment, AcquisitionState acquisitionState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        Unit unit = (Unit) IsEnabledMessageCompanion(1562579145, -1562579141, BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{treasurySchedulerFragment, acquisitionState}, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
        int i4 = ToggleMessage + 29;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit ColorUtils(TreasurySchedulerFragment treasurySchedulerFragment, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 67;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(treasurySchedulerFragment, acquisitionActionVO);
        }
        FlutterError(treasurySchedulerFragment, acquisitionActionVO);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(TreasurySchedulerFragment treasurySchedulerFragment, ValidateDateEvent validateDateEvent) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(treasurySchedulerFragment, validateDateEvent);
        if (i3 == 0) {
            int i4 = 99 / 0;
        }
        int i5 = Messages_gKt + 79;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(TreasurySchedulerFragment treasurySchedulerFragment, String str) {
        Object[] objArr = {treasurySchedulerFragment, str};
        return (Unit) IsEnabledMessageCompanion(-1322300311, 1322300314, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(TreasurySchedulerFragment treasurySchedulerFragment, AcquisitionDatePickerVO acquisitionDatePickerVO) {
        Object[] objArr = {treasurySchedulerFragment, acquisitionDatePickerVO};
        return (Unit) IsEnabledMessageCompanion(1033692496, -1033692496, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessage(TreasurySchedulerFragment treasurySchedulerFragment, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(treasurySchedulerFragment, acquisitionActionVO);
        int i4 = ToggleMessage + 45;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ String FlutterError(TreasurySchedulerFragment treasurySchedulerFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 21;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(treasurySchedulerFragment);
        int i4 = Messages_gKt + 109;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessageCompanion;
    }
}
