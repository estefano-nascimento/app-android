package br.com.xpinc.acquisition.checkout.fixedincome.term.presentation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.view.ViewModelProvider;
import br.com.xpinc.acquisition.analytics.domain.AcquisitionAnalyticsExtensionsKt;
import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventVO;
import br.com.xpinc.acquisition.analytics.model.AcquisitionSendErrorEventVO;
import br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics;
import br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView;
import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.base.model.events.AcquisitionEvent;
import br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermBinding;
import br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermContentBinding;
import br.com.xpinc.acquisition.checkout.fixedincome.main.presentation.FixedIncomeMainViewModel;
import br.com.xpinc.acquisition.checkout.fixedincome.term.presentation.viewmodel.FixedIncomeTermViewModel;
import br.com.xpinc.acquisition.commons.layout.AcquisitionState;
import br.com.xpinc.acquisition.components.documentview.model.AcquisitionDocumentViewVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import br.com.xpinc.acquisition.widgets.pdf.presentation.OnPdfListener;
import br.com.xpinc.acquisition.widgets.pdf.presentation.PdfViewerWidgetFragment;
import br.com.xpinc.acquisition.widgets.pdf.presentation.model.PdfViewerWidgetData;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.dynamiclink.domain.SelectedDynamicLinkEnvironmentImpl_Factory;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import com.xpinc.soma.utils.ViewExtentionKt;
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
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 >2\u00020\u00012\u00020\u0002:\u0001>B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0004J!\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00170\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0013\u0010\u001cJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001bJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u000eH\u0002¢\u0006\u0004\b \u0010\u0004J\u001d\u0010\u0013\u001a\u00020\u000e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00190!H\u0002¢\u0006\u0004\b\u0013\u0010\"J\u0017\u0010$\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020&H\u0002¢\u0006\u0004\b\u0012\u0010'J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020(H\u0002¢\u0006\u0004\b\u0013\u0010)R\u0018\u0010\u0012\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010+R\u001b\u0010\u0013\u001a\u00020,8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b$\u0010/R\u001b\u0010\u0014\u001a\u0002008CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u00101\u001a\u0004\b-\u00102R\u001b\u0010-\u001a\u0002038CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b$\u00104\u001a\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010="}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/term/presentation/FixedIncomeTermFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "Lbr/com/xpinc/acquisition/widgets/pdf/presentation/OnPdfListener;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "IsEnabledMessage", "ColorUtilsCompanion", "ColorUtils", "WakelockPlusApi", "Lbr/com/xpinc/mobile/commons/livedata/SafeObserver;", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;", "ToggleMessageCompanion", "()Lbr/com/xpinc/mobile/commons/livedata/SafeObserver;", "(Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;)V", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent;", "Messages_gKt", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanion", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Error;", "(Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Error;)V", "Lbr/com/xpinc/acquisition/components/documentview/model/AcquisitionDocumentViewVO;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/components/documentview/model/AcquisitionDocumentViewVO;)V", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$ScreenView;", "(Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$ScreenView;)V", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)V", "Lbr/com/xpinc/acquisition/checkout/fixedincome/databinding/FragmentFixedIncomeTermBinding;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/databinding/FragmentFixedIncomeTermBinding;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/term/presentation/viewmodel/FixedIncomeTermViewModel;", "FlutterError", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xpinc/acquisition/checkout/fixedincome/term/presentation/viewmodel/FixedIncomeTermViewModel;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/FixedIncomeMainViewModel;", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "()Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/FixedIncomeMainViewModel;", "", "Lkotlin/Lazy;", "ToggleMessage", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "analytics", "Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "getAnalytics", "()Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "setAnalytics", "(Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeTermFragment extends BaseMvvmFragment implements OnPdfListener {
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.property1(new PropertyReference1Impl(FixedIncomeTermFragment.class, "fixedIncomeTermViewModel", "getFixedIncomeTermViewModel()Lbr/com/xpinc/acquisition/checkout/fixedincome/term/presentation/viewmodel/FixedIncomeTermViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(FixedIncomeTermFragment.class, "sharedViewModel", "getSharedViewModel()Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/FixedIncomeMainViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private FragmentFixedIncomeTermBinding IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FragmentViewModelDelegate ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.term.presentation.FixedIncomeTermFragment$$ExternalSyntheticLambda1
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 15;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            String strIsEnabledMessageCompanion = FixedIncomeTermFragment.IsEnabledMessageCompanion(this.ColorUtils);
            int i4 = IsEnabledMessageCompanion + 17;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return strIsEnabledMessageCompanion;
        }
    });

    @Inject
    public IAcquisitionAnalytics analytics;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i4;
        int i8 = ~i;
        int i9 = ~(i7 | i8);
        int i10 = ~(i7 | i5);
        int i11 = ~i5;
        int i12 = i11 | i4;
        int i13 = ~(i | i12);
        int i14 = i9 | i10 | i13;
        int i15 = i13 | (~(i7 | i11 | i8));
        int i16 = (~i12) | i10;
        int i17 = i4 + i5 + i3 + ((-573665793) * i6) + ((-1595597844) * i2);
        int i18 = i17 * i17;
        int i19 = ((-1787860089) * i4) + 959184896 + (1033409659 * i5) + ((-1473697548) * i14) + (1473697548 * i15) + ((-1410634874) * i16) + ((-377225216) * i3) + (1316749312 * i6) + (833617920 * i2) + (497221632 * i18);
        int i20 = ((i4 * 2143800573) - 1595758) + (i5 * 2143800249) + (i14 * (-324)) + (i15 * 324) + (i16 * 162) + (i3 * 2143800411) + (i6 * 1405922725) + (i2 * (-1943733020)) + (i18 * 1827733504);
        int i21 = i19 + (i20 * i20 * (-911933440));
        if (i21 == 1) {
            return ColorUtils(objArr);
        }
        if (i21 == 2) {
            return FlutterError(objArr);
        }
        if (i21 == 3) {
            return IsEnabledMessage(objArr);
        }
        if (i21 == 4) {
            return ColorUtilsCompanion(objArr);
        }
        if (i21 != 5) {
            return IsEnabledMessageCompanion(objArr);
        }
        FixedIncomeTermFragment fixedIncomeTermFragment = (FixedIncomeTermFragment) objArr[0];
        int i22 = 2 % 2;
        int i23 = Messages_gKt + 49;
        ToggleMessage = i23 % 128;
        int i24 = i23 % 2;
        fixedIncomeTermFragment.WakelockPlusApiCompanion();
        int i25 = ToggleMessage + 113;
        Messages_gKt = i25 % 128;
        int i26 = i25 % 2;
        return null;
    }

    public FixedIncomeTermFragment() {
        final FixedIncomeTermFragment fixedIncomeTermFragment = this;
        this.ColorUtilsCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(FixedIncomeTermViewModel.class), fixedIncomeTermFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.term.presentation.FixedIncomeTermFragment$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 83;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    fixedIncomeTermFragment.getFactory();
                    throw null;
                }
                DaggerViewModelFactory factory = fixedIncomeTermFragment.getFactory();
                int i3 = ColorUtilsCompanion + 71;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 95;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i4 = ColorUtilsCompanion + 9;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return daggerViewModelFactoryColorUtilsCompanion;
                }
                throw null;
            }
        });
        this.ColorUtils = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(FixedIncomeMainViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.term.presentation.FixedIncomeTermFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 25;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryColorUtils = ColorUtils();
                int i4 = IsEnabledMessage + 109;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return factoryColorUtils;
            }

            private ViewModelProvider.Factory ColorUtils() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 53;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = fixedIncomeTermFragment.requireBaseActivity().getVmFactory();
                int i4 = ColorUtilsCompanion + 81;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }
        });
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        FixedIncomeTermFragment fixedIncomeTermFragment = (FixedIncomeTermFragment) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 121;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return fixedIncomeTermFragment.FlutterError();
        }
        fixedIncomeTermFragment.FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = WakelockPlusApi + 41;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private final FixedIncomeTermViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeTermViewModel fixedIncomeTermViewModel = (FixedIncomeTermViewModel) this.ColorUtilsCompanion.FlutterError(this, ColorUtils[0]);
        int i4 = ToggleMessage + 67;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return fixedIncomeTermViewModel;
    }

    private final FixedIncomeMainViewModel FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 73;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeMainViewModel fixedIncomeMainViewModel = (FixedIncomeMainViewModel) this.ColorUtils.IsEnabledMessage(this, ColorUtils[1]);
        int i4 = ToggleMessage + 33;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return fixedIncomeMainViewModel;
    }

    private static final String ColorUtilsCompanion(FixedIncomeTermFragment fixedIncomeTermFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeTermFragment, "");
        Bundle arguments = fixedIncomeTermFragment.getArguments();
        String string = null;
        if (arguments != null) {
            int i4 = Messages_gKt + 105;
            ToggleMessage = i4 % 128;
            if (i4 % 2 == 0) {
                arguments.getString("URL_PATH_EXTRA");
                string.hashCode();
                throw null;
            }
            string = arguments.getString("URL_PATH_EXTRA");
        } else {
            int i5 = ToggleMessage + 65;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
        }
        return string == null ? "" : string;
    }

    private final String ToggleMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 55;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return (String) this.FlutterError.getValue();
        }
        int i3 = 84 / 0;
        return (String) this.FlutterError.getValue();
    }

    public final IAcquisitionAnalytics getAnalytics() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 61;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        IAcquisitionAnalytics iAcquisitionAnalytics = this.analytics;
        if (iAcquisitionAnalytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 71;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return iAcquisitionAnalytics;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003d A[PHI: r5
      0x003d: PHI (r5v8 br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermBinding) = 
      (r5v7 br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermBinding)
      (r5v13 br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermBinding)
     binds: [B:21:0x003b, B:18:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessage(java.lang.Object[] r5) {
        /*
            r0 = 0
            r1 = r5[r0]
            br.com.xpinc.acquisition.checkout.fixedincome.term.presentation.FixedIncomeTermFragment r1 = (br.com.xpinc.acquisition.checkout.fixedincome.term.presentation.FixedIncomeTermFragment) r1
            r2 = 1
            r2 = r5[r2]
            android.view.LayoutInflater r2 = (android.view.LayoutInflater) r2
            r3 = 2
            r4 = r5[r3]
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            r4 = 3
            r5 = r5[r4]
            android.os.Bundle r5 = (android.os.Bundle) r5
            int r5 = r3 % r3
            int r5 = br.com.xpinc.acquisition.checkout.fixedincome.term.presentation.FixedIncomeTermFragment.ToggleMessage
            int r5 = r5 + 77
            int r4 = r5 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.term.presentation.FixedIncomeTermFragment.Messages_gKt = r4
            int r5 = r5 % r3
            java.lang.String r4 = ""
            if (r5 == 0) goto L32
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r4)
            br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermBinding r5 = br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermBinding.ColorUtils(r2)
            r1.IsEnabledMessage = r5
            r1 = 70
            int r1 = r1 / r0
            if (r5 == 0) goto L42
            goto L3d
        L32:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r4)
            br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermBinding r5 = br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermBinding.ColorUtils(r2)
            r1.IsEnabledMessage = r5
            if (r5 == 0) goto L42
        L3d:
            android.widget.ViewFlipper r5 = r5.ColorUtilsCompanion()
            goto L43
        L42:
            r5 = 0
        L43:
            android.view.View r5 = (android.view.View) r5
            int r0 = br.com.xpinc.acquisition.checkout.fixedincome.term.presentation.FixedIncomeTermFragment.ToggleMessage
            int r0 = r0 + 85
            int r1 = r0 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.term.presentation.FixedIncomeTermFragment.Messages_gKt = r1
            int r0 = r0 % r3
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.checkout.fixedincome.term.presentation.FixedIncomeTermFragment.IsEnabledMessage(java.lang.Object[]):java.lang.Object");
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        FixedIncomeTermFragment fixedIncomeTermFragment = (FixedIncomeTermFragment) objArr[0];
        View view = (View) objArr[1];
        Bundle bundle = (Bundle) objArr[2];
        int i = 2 % 2;
        int i2 = Messages_gKt + 79;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(view, "");
            super.onViewCreated(view, bundle);
            fixedIncomeTermFragment.WakelockPlusApi();
            return null;
        }
        Intrinsics.checkNotNullParameter(view, "");
        super.onViewCreated(view, bundle);
        fixedIncomeTermFragment.WakelockPlusApi();
        int i3 = 33 / 0;
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.IsEnabledMessage = null;
        int i4 = Messages_gKt + 83;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.acquisition.widgets.pdf.presentation.OnPdfListener
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1();
        int i4 = ToggleMessage + 71;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.acquisition.widgets.pdf.presentation.OnPdfListener
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion();
        if (i3 != 0) {
            int i4 = 66 / 0;
        }
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion().FlutterError().observe(getViewLifecycleOwner(), ToggleMessageCompanion());
            IsEnabledMessageCompanion().IsEnabledMessage().observe(getViewLifecycleOwner(), Messages_gKt());
            int i3 = Messages_gKt + 23;
            ToggleMessage = i3 % 128;
            if (i3 % 2 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        IsEnabledMessageCompanion().FlutterError().observe(getViewLifecycleOwner(), ToggleMessageCompanion());
        IsEnabledMessageCompanion().IsEnabledMessage().observe(getViewLifecycleOwner(), Messages_gKt());
        obj.hashCode();
        throw null;
    }

    private final SafeObserver<AcquisitionState<AcquisitionScreenVO, AcquisitionErrorVO>> ToggleMessageCompanion() {
        int i = 2 % 2;
        SafeObserver<AcquisitionState<AcquisitionScreenVO, AcquisitionErrorVO>> safeObserver = new SafeObserver<>(new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.term.presentation.FixedIncomeTermFragment$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 67;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = FixedIncomeTermFragment.IsEnabledMessage(this.ColorUtils, (AcquisitionState) obj);
                int i5 = ColorUtilsCompanion + 69;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        });
        int i2 = Messages_gKt + 33;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return safeObserver;
        }
        throw null;
    }

    private static final Unit ColorUtilsCompanion(FixedIncomeTermFragment fixedIncomeTermFragment, AcquisitionState acquisitionState) {
        ViewFlipper viewFlipper;
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeTermFragment, "");
        Intrinsics.checkNotNullParameter(acquisitionState, "");
        FragmentFixedIncomeTermBinding fragmentFixedIncomeTermBinding = fixedIncomeTermFragment.IsEnabledMessage;
        Object obj = null;
        if (fragmentFixedIncomeTermBinding != null && (viewFlipper = fragmentFixedIncomeTermBinding.ColorUtils) != null) {
            int i4 = ToggleMessage + 75;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                viewFlipper.setDisplayedChild(acquisitionState.IsEnabledMessageCompanion());
                obj.hashCode();
                throw null;
            }
            viewFlipper.setDisplayedChild(acquisitionState.IsEnabledMessageCompanion());
        }
        if (acquisitionState instanceof AcquisitionState.Success) {
            int i5 = Messages_gKt + 7;
            ToggleMessage = i5 % 128;
            if (i5 % 2 == 0) {
                ColorUtils(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -1793816603, 1793816603, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), new Object[]{fixedIncomeTermFragment, (AcquisitionScreenVO) ((AcquisitionState.Success) acquisitionState).FlutterError()});
                int i6 = 19 / 0;
            } else {
                ColorUtils(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -1793816603, 1793816603, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), new Object[]{fixedIncomeTermFragment, (AcquisitionScreenVO) ((AcquisitionState.Success) acquisitionState).FlutterError()});
            }
        } else if (acquisitionState instanceof AcquisitionState.Error) {
            int i7 = ToggleMessage + 109;
            Messages_gKt = i7 % 128;
            if (i7 % 2 != 0) {
                fixedIncomeTermFragment.ColorUtilsCompanion((AcquisitionState.Error<AcquisitionErrorVO>) acquisitionState);
                obj.hashCode();
                throw null;
            }
            fixedIncomeTermFragment.ColorUtilsCompanion((AcquisitionState.Error<AcquisitionErrorVO>) acquisitionState);
        }
        Unit unit = Unit.INSTANCE;
        int i8 = ToggleMessage + 63;
        Messages_gKt = i8 % 128;
        if (i8 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit ColorUtils(FixedIncomeTermFragment fixedIncomeTermFragment, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeTermFragment, "");
        fixedIncomeTermFragment.FlutterError().ColorUtils().setValue(acquisitionActionVO);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 95;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 31 / 0;
        }
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x00ee A[PHI: r1
      0x00ee: PHI (r1v4 br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermContentBinding) = 
      (r1v3 br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermContentBinding)
      (r1v5 br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermContentBinding)
     binds: [B:105:0x00ec, B:102:0x00e7] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessageCompanion(java.lang.Object[] r9) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.checkout.fixedincome.term.presentation.FixedIncomeTermFragment.IsEnabledMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    private final SafeObserver<AcquisitionEvent> Messages_gKt() {
        int i = 2 % 2;
        SafeObserver<AcquisitionEvent> safeObserver = new SafeObserver<>(new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.term.presentation.FixedIncomeTermFragment$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitFlutterError;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 5;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    unitFlutterError = FixedIncomeTermFragment.FlutterError(this.ColorUtils, (AcquisitionEvent) obj);
                    int i4 = 28 / 0;
                } else {
                    unitFlutterError = FixedIncomeTermFragment.FlutterError(this.ColorUtils, (AcquisitionEvent) obj);
                }
                int i5 = IsEnabledMessageCompanion + 19;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        });
        int i2 = ToggleMessage + 85;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return safeObserver;
    }

    private static final Unit ColorUtils(FixedIncomeTermFragment fixedIncomeTermFragment, AcquisitionEvent acquisitionEvent) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeTermFragment, "");
        Intrinsics.checkNotNullParameter(acquisitionEvent, "");
        if (acquisitionEvent instanceof AcquisitionEvent.ActionEvent) {
            fixedIncomeTermFragment.FlutterError().ColorUtils().setValue(((AcquisitionEvent.ActionEvent) acquisitionEvent).getAction());
        } else if (acquisitionEvent instanceof AcquisitionEvent.RequestScreen) {
            fixedIncomeTermFragment.IsEnabledMessageCompanion().ColorUtilsCompanion(fixedIncomeTermFragment.ToggleMessage());
        } else if (acquisitionEvent instanceof AcquisitionEvent.Analytics.ScreenView) {
            fixedIncomeTermFragment.IsEnabledMessage((AcquisitionEvent.Analytics.ScreenView) acquisitionEvent);
        } else {
            if (!(acquisitionEvent instanceof AcquisitionEvent.Analytics.Ecommerce)) {
                return Unit.INSTANCE;
            }
            int i4 = ToggleMessage + 43;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                ColorUtils(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -1321210911, 1321210913, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), new Object[]{fixedIncomeTermFragment, ((AcquisitionEvent.Analytics.Ecommerce) acquisitionEvent).getEvent()});
                throw null;
            }
            ColorUtils(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -1321210911, 1321210913, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), new Object[]{fixedIncomeTermFragment, ((AcquisitionEvent.Analytics.Ecommerce) acquisitionEvent).getEvent()});
        }
        fixedIncomeTermFragment.IsEnabledMessageCompanion().IsEnabledMessage().setValue(AcquisitionEvent.Idle.INSTANCE);
        return Unit.INSTANCE;
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 87;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FragmentFixedIncomeTermBinding fragmentFixedIncomeTermBinding = this.IsEnabledMessage;
        if (fragmentFixedIncomeTermBinding != null) {
            LinearLayout linearLayout = fragmentFixedIncomeTermBinding.IsEnabledMessage.FlutterError;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "");
            ViewExtentionKt.FlutterError(linearLayout);
        }
        int i3 = Messages_gKt + 49;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        FragmentFixedIncomeTermBinding fragmentFixedIncomeTermBinding = this.IsEnabledMessage;
        if (fragmentFixedIncomeTermBinding != null) {
            int i5 = i3 + 123;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            LinearLayout linearLayout = fragmentFixedIncomeTermBinding.IsEnabledMessage.FlutterError;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "");
            ViewExtentionKt.IsEnabledMessageCompanion(linearLayout);
        }
    }

    private static final Unit FlutterError(FixedIncomeTermFragment fixedIncomeTermFragment, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeTermFragment, "");
        fixedIncomeTermFragment.IsEnabledMessageCompanion().ColorUtilsCompanion(acquisitionActionVO);
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 61;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private final void ColorUtilsCompanion(AcquisitionState.Error<AcquisitionErrorVO> p0) {
        int i = 2 % 2;
        FragmentFixedIncomeTermBinding fragmentFixedIncomeTermBinding = this.IsEnabledMessage;
        if (fragmentFixedIncomeTermBinding != null) {
            int i2 = ToggleMessage + 115;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionErrorView acquisitionErrorView = fragmentFixedIncomeTermBinding.IsEnabledMessageCompanion;
            if (acquisitionErrorView != null) {
                int i4 = Messages_gKt + 115;
                ToggleMessage = i4 % 128;
                int i5 = i4 % 2;
                acquisitionErrorView.setAnalytics(getAnalytics());
                AcquisitionErrorVO acquisitionErrorVOIsEnabledMessage = p0.IsEnabledMessage();
                if (acquisitionErrorVOIsEnabledMessage != null) {
                    FlutterError().ToggleMessage().setValue(acquisitionErrorVOIsEnabledMessage.getToolbar());
                    acquisitionErrorView.IsEnabledMessageCompanion(acquisitionErrorVOIsEnabledMessage, new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.term.presentation.FixedIncomeTermFragment$$ExternalSyntheticLambda3
                        private static int FlutterError = 1;
                        private static int IsEnabledMessageCompanion;

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i6 = 2 % 2;
                            int i7 = IsEnabledMessageCompanion + 63;
                            FlutterError = i7 % 128;
                            int i8 = i7 % 2;
                            FixedIncomeTermFragment fixedIncomeTermFragment = this.IsEnabledMessage;
                            AcquisitionActionVO acquisitionActionVO = (AcquisitionActionVO) obj;
                            if (i8 != 0) {
                                return FixedIncomeTermFragment.IsEnabledMessageCompanion(fixedIncomeTermFragment, acquisitionActionVO);
                            }
                            FixedIncomeTermFragment.IsEnabledMessageCompanion(fixedIncomeTermFragment, acquisitionActionVO);
                            Object obj2 = null;
                            obj2.hashCode();
                            throw null;
                        }
                    });
                }
            }
        }
        Throwable thColorUtilsCompanion = p0.ColorUtilsCompanion();
        if (thColorUtilsCompanion != null) {
            getAnalytics().ColorUtils(new AcquisitionSendErrorEventVO(thColorUtilsCompanion, "TermScreen"));
            int i6 = Messages_gKt + 85;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    private final void IsEnabledMessage(AcquisitionEvent.Analytics.ScreenView p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 103;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        getAnalytics().IsEnabledMessage(AcquisitionAnalyticsExtensionsKt.ColorUtils(this, p0.getEvent()));
        int i4 = Messages_gKt + 99;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        FixedIncomeTermFragment fixedIncomeTermFragment = (FixedIncomeTermFragment) objArr[0];
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = (AcquisitionAnalyticsEventVO) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            fixedIncomeTermFragment.getAnalytics().IsEnabledMessage(acquisitionAnalyticsEventVO);
            return null;
        }
        fixedIncomeTermFragment.getAnalytics().IsEnabledMessage(acquisitionAnalyticsEventVO);
        int i3 = 51 / 0;
        return null;
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/term/presentation/FixedIncomeTermFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void IsEnabledMessageCompanion(AcquisitionDocumentViewVO p0) {
        FragmentFixedIncomeTermContentBinding fragmentFixedIncomeTermContentBinding;
        FragmentContainerView fragmentContainerView;
        int i = 2 % 2;
        FragmentFixedIncomeTermBinding fragmentFixedIncomeTermBinding = this.IsEnabledMessage;
        if (fragmentFixedIncomeTermBinding == null || (fragmentFixedIncomeTermContentBinding = fragmentFixedIncomeTermBinding.IsEnabledMessage) == null || (fragmentContainerView = fragmentFixedIncomeTermContentBinding.IsEnabledMessageCompanion) == null) {
            return;
        }
        int id = fragmentContainerView.getId();
        Object obj = null;
        if (getChildFragmentManager().ToggleMessage.ColorUtilsCompanion().size() > 0) {
            int i2 = Messages_gKt + 27;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0) {
                WakelockPlusApiCompanionExternalSyntheticLambda1();
                return;
            } else {
                WakelockPlusApiCompanionExternalSyntheticLambda1();
                obj.hashCode();
                throw null;
            }
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "");
        BackStackRecord backStackRecord = new BackStackRecord(childFragmentManager);
        Intrinsics.checkNotNullExpressionValue(backStackRecord, "");
        PdfViewerWidgetFragment.Companion companion = PdfViewerWidgetFragment.INSTANCE;
        PdfViewerWidgetFragment pdfViewerWidgetFragmentColorUtils = PdfViewerWidgetFragment.Companion.ColorUtils(new PdfViewerWidgetData(p0.getUrl()));
        pdfViewerWidgetFragmentColorUtils.FlutterError(this);
        Unit unit = Unit.INSTANCE;
        backStackRecord.ColorUtils(id, pdfViewerWidgetFragmentColorUtils, null, 1);
        backStackRecord.ICustomTabsCallbackStub = 4099;
        if (!backStackRecord.ToggleMessage) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        backStackRecord.ColorUtils = true;
        backStackRecord.ArtificialStackFrames = null;
        int i3 = Messages_gKt + 91;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        backStackRecord.FlutterError();
        if (i4 == 0) {
            throw null;
        }
    }

    public final void setAnalytics(IAcquisitionAnalytics iAcquisitionAnalytics) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iAcquisitionAnalytics, "");
        this.analytics = iAcquisitionAnalytics;
        if (i3 != 0) {
            int i4 = 99 / 0;
        }
        int i5 = ToggleMessage + 101;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        ColorUtils(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -373312863, 373312864, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), new Object[]{this, p0, p1});
    }

    @Override // br.com.xpinc.acquisition.widgets.pdf.presentation.OnPdfListener
    public final void ColorUtils() {
        ColorUtils(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 1456087674, -1456087669, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), new Object[]{this});
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        return (View) ColorUtils(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 1183976325, -1183976322, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), new Object[]{this, p0, p1, p2});
    }

    private final void ColorUtilsCompanion(AcquisitionScreenVO p0) {
        ColorUtils(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -1793816603, 1793816603, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), new Object[]{this, p0});
    }

    private final void ColorUtilsCompanion(AcquisitionAnalyticsEventVO p0) {
        ColorUtils(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -1321210911, 1321210913, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), new Object[]{this, p0});
    }

    public static final /* synthetic */ FixedIncomeMainViewModel IsEnabledMessage(FixedIncomeTermFragment fixedIncomeTermFragment) {
        return (FixedIncomeMainViewModel) ColorUtils(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 1427888565, -1427888561, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), new Object[]{fixedIncomeTermFragment});
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(FixedIncomeTermFragment fixedIncomeTermFragment, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 83;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(fixedIncomeTermFragment, acquisitionActionVO);
            throw null;
        }
        Unit unitColorUtils = ColorUtils(fixedIncomeTermFragment, acquisitionActionVO);
        int i3 = ToggleMessage + 25;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ String IsEnabledMessageCompanion(FixedIncomeTermFragment fixedIncomeTermFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = ColorUtilsCompanion(fixedIncomeTermFragment);
        int i4 = ToggleMessage + 13;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtilsCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessage(FixedIncomeTermFragment fixedIncomeTermFragment, AcquisitionState acquisitionState) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 89;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(fixedIncomeTermFragment, acquisitionState);
        if (i3 != 0) {
            int i4 = 72 / 0;
        }
        int i5 = ToggleMessage + 59;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(FixedIncomeTermFragment fixedIncomeTermFragment, AcquisitionEvent acquisitionEvent) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 79;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(fixedIncomeTermFragment, acquisitionEvent);
        int i4 = ToggleMessage + 103;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(FixedIncomeTermFragment fixedIncomeTermFragment, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(fixedIncomeTermFragment, acquisitionActionVO);
        int i4 = Messages_gKt + 65;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
