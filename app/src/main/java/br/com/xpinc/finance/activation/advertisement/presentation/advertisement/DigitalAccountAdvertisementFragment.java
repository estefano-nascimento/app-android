package br.com.xpinc.finance.activation.advertisement.presentation.advertisement;

import android.content.Context;
import android.content.Intent;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import androidx.view.LifecycleOwner;
import androidx.view.MutableLiveData;
import androidx.viewpager2.widget.ViewPager2;
import br.com.xpinc.finance.activation.advertisement.R;
import br.com.xpinc.finance.activation.advertisement.databinding.FragmentDigitalAccountAdvertisementBinding;
import br.com.xpinc.finance.activation.advertisement.presentation.model.DigitalAccountAdvertisementIntent;
import br.com.xpinc.finance.activation.advertisement.presentation.model.PageVO;
import br.com.xpinc.finance.activation.advertisement.presentation.viewpager.AdvertisementAdapter;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.financecomponenents.DebounceClickListener;
import br.com.xpinc.financecomponenents.FinanceButtonState;
import br.com.xpinc.financecomponenents.ScreenState;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import br.com.xpinc.mobile.soma.textfield.SomaXpContactInfoView$$ExternalSyntheticLambda0;
import br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding;
import br.com.xpinc.viewbinding.FragmentInflaterViewBindingDelegate;
import br.com.xpinc.viewbinding.FragmentViewBindingDelegateKt;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.xpinc.soma.buttons.SomaLoadingButton;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 72\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u000f\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0015\u0010\u0018J\u001d\u0010\u0010\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00170\u0019H\u0002¢\u0006\u0004\b\u0010\u0010\u001aJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u0010\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u0003R\"\u0010\u001f\u001a\u00020\u001e8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010&\u001a\u00020%8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001b\u0010\u0010\u001a\u00020,8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b\u0015\u0010/R\u001b\u0010\u000f\u001a\u0002008CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u00101\u001a\u0004\b-\u00102R\u0016\u0010-\u001a\u0002038\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000f\u00104R\u001e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u0001058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001d\u00106"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/advertisement/DigitalAccountAdvertisementFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onDestroyView", "FlutterError", "IsEnabledMessage", "ToggleMessageCompanion", "Lbr/com/xpinc/financecomponenents/ScreenState;", "(Lbr/com/xpinc/financecomponenents/ScreenState;)V", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)V", "Lbr/com/xpinc/finance/activation/advertisement/presentation/model/PageVO;", "(Lbr/com/xpinc/finance/activation/advertisement/presentation/model/PageVO;)V", "", "(Ljava/util/List;)V", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "(Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;)V", "ColorUtils", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "navigator", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "getNavigator", "()Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "setNavigator", "(Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;)V", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "runningAppStrategy", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "getRunningAppStrategy", "()Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "setRunningAppStrategy", "(Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;)V", "Lbr/com/xpinc/finance/activation/advertisement/presentation/advertisement/DigitalAccountAdvertisementViewModel;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xpinc/finance/activation/advertisement/presentation/advertisement/DigitalAccountAdvertisementViewModel;", "Lbr/com/xpinc/finance/activation/advertisement/databinding/FragmentDigitalAccountAdvertisementBinding;", "Lbr/com/xpinc/viewbinding/FragmentInflaterViewBindingDelegate;", "()Lbr/com/xpinc/finance/activation/advertisement/databinding/FragmentDigitalAccountAdvertisementBinding;", "", "Z", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountAdvertisementFragment extends BaseMvvmFragment {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Function0<Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final FragmentViewModelDelegate IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FragmentInflaterViewBindingDelegate FlutterError = FragmentViewBindingDelegateKt.ColorUtilsCompanion(DigitalAccountAdvertisementFragment$binding$2.ColorUtils);

    @Inject
    public Navigator navigator;

    @Inject
    public IRunningAppStrategy runningAppStrategy;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessageCompanion = {Reflection.property1(new PropertyReference1Impl(DigitalAccountAdvertisementFragment.class, "vm", "getVm()Lbr/com/xpinc/finance/activation/advertisement/presentation/advertisement/DigitalAccountAdvertisementViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(DigitalAccountAdvertisementFragment.class, "binding", "getBinding()Lbr/com/xpinc/finance/activation/advertisement/databinding/FragmentDigitalAccountAdvertisementBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i2;
        int i9 = i5 | i7 | i8;
        int i10 = (~(i7 | i2)) | (~(i8 | i5));
        int i11 = (~(i2 | i5)) | (~(i7 | (~i5) | i8));
        int i12 = i5 + i4 + i6 + ((-160716491) * i) + (1883135422 * i3);
        int i13 = i12 * i12;
        int i14 = (((-1835184368) * i5) - 666828800) + ((-962678542) * i4) + ((-1711230735) * i9) + (i10 * 1711230735) + (1711230735 * i11) + (748552192 * i6) + ((-1967783936) * i) + ((-2092695552) * i3) + ((-870252544) * i13);
        int i15 = (i5 * 1975847376) + 750996803 + (i4 * 1975845642) + (i9 * (-867)) + (i10 * 867) + (i11 * 867) + (i6 * 1975846509) + (i * (-526956143)) + (i3 * 972447206) + (i13 * (-1341325312));
        int i16 = i14 + (i15 * i15 * 1929838592);
        if (i16 == 1) {
            return FlutterError(objArr);
        }
        if (i16 == 2) {
            return ColorUtilsCompanion(objArr);
        }
        if (i16 == 3) {
            return ColorUtils(objArr);
        }
        if (i16 != 4) {
            return i16 != 5 ? IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr);
        }
        final DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment = (DigitalAccountAdvertisementFragment) objArr[0];
        int i17 = 2 % 2;
        new TabLayoutMediator(digitalAccountAdvertisementFragment.ColorUtilsCompanion().ColorUtilsCompanion, digitalAccountAdvertisementFragment.ColorUtilsCompanion().ToggleMessage, new TabLayoutMediator.TabConfigurationStrategy() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementFragment$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i18) {
                int i19 = 2 % 2;
                int i20 = FlutterError + 107;
                IsEnabledMessage = i20 % 128;
                int i21 = i20 % 2;
                DigitalAccountAdvertisementFragment.IsEnabledMessageCompanion(tab);
                if (i21 == 0) {
                    int i22 = 4 / 0;
                }
            }
        }).attach();
        digitalAccountAdvertisementFragment.ColorUtilsCompanion().ToggleMessage.FlutterError.FlutterError.add(new ViewPager2.OnPageChangeCallback() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementFragment$setUpTabIndicator$2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int p0) {
                int i18 = 2 % 2;
                super.onPageSelected(p0);
                ((DigitalAccountAdvertisementViewModel) DigitalAccountAdvertisementFragment.ColorUtilsCompanion(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 1540699598, new Object[]{this.FlutterError}, -1540699597, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion())).IsEnabledMessage(new DigitalAccountAdvertisementIntent.PageSelected(p0));
                int i19 = ColorUtilsCompanion + 79;
                IsEnabledMessageCompanion = i19 % 128;
                if (i19 % 2 != 0) {
                    int i20 = 0 / 0;
                }
            }
        });
        int i18 = WakelockPlusApi + 43;
        Messages_gKt = i18 % 128;
        int i19 = i18 % 2;
        return null;
    }

    public DigitalAccountAdvertisementFragment() {
        final DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment = this;
        this.IsEnabledMessage = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(DigitalAccountAdvertisementViewModel.class), digitalAccountAdvertisementFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementFragment$special$$inlined$appViewModel$1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = FlutterError + 77;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = digitalAccountAdvertisementFragment.getFactory();
                int i4 = IsEnabledMessageCompanion + 35;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 123;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessage = IsEnabledMessage();
                int i4 = FlutterError + 25;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryIsEnabledMessage;
            }
        });
    }

    public static final /* synthetic */ void ColorUtils(DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment, NavDirection navDirection) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountAdvertisementFragment.IsEnabledMessage(navDirection);
        if (i3 == 0) {
            int i4 = 89 / 0;
        }
    }

    public static final /* synthetic */ void ColorUtils(DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountAdvertisementFragment.IsEnabledMessage((List<PageVO>) list);
        if (i3 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment = (DigitalAccountAdvertisementFragment) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 75;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return digitalAccountAdvertisementFragment.IsEnabledMessageCompanion();
        }
        digitalAccountAdvertisementFragment.IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void FlutterError(DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        digitalAccountAdvertisementFragment.IsEnabledMessageCompanion(str);
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 9;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void FlutterError(DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment, boolean z) {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 9;
        WakelockPlusApi = i3 % 128;
        digitalAccountAdvertisementFragment.ColorUtilsCompanion = i3 % 2 != 0;
        int i4 = i2 + 119;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment = (DigitalAccountAdvertisementFragment) objArr[0];
        ScreenState screenState = (ScreenState) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        digitalAccountAdvertisementFragment.FlutterError(screenState);
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = Messages_gKt + 11;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public static final /* synthetic */ void IsEnabledMessage(DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment, Function0 function0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 3;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountAdvertisementFragment.IsEnabledMessageCompanion = function0;
        if (i3 != 0) {
            int i4 = 3 / 0;
        }
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment, PageVO pageVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountAdvertisementFragment.IsEnabledMessageCompanion(pageVO);
        if (i3 != 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/advertisement/DigitalAccountAdvertisementFragment$Companion;", "", "<init>", "()V", "", "p0", "p1", "p2", "Lkotlin/Function0;", "", "p3", "Lbr/com/xpinc/finance/activation/advertisement/presentation/advertisement/DigitalAccountAdvertisementFragment;", "ColorUtils", "(ZZLkotlin/jvm/functions/Function0;)Lbr/com/xpinc/finance/activation/advertisement/presentation/advertisement/DigitalAccountAdvertisementFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static DigitalAccountAdvertisementFragment ColorUtils(boolean z, boolean z2, Function0<Unit> function0) {
            int i = 2 % 2;
            DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment = new DigitalAccountAdvertisementFragment();
            DigitalAccountAdvertisementFragment.IsEnabledMessage(digitalAccountAdvertisementFragment, function0);
            DigitalAccountAdvertisementFragment.FlutterError(digitalAccountAdvertisementFragment, true);
            digitalAccountAdvertisementFragment.setArguments(BundleKt.ColorUtils(TuplesKt.to("isSignUpWaitList", Boolean.valueOf(z)), TuplesKt.to("isEligibleForDebitCard", Boolean.valueOf(z2))));
            int i2 = IsEnabledMessage + 11;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return digitalAccountAdvertisementFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final Navigator getNavigator() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 21;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return navigator;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if ((r2 % 2) == 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0015, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001a, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        r2 = r2 + 31;
        br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementFragment.WakelockPlusApi = r2 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy getRunningAppStrategy() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementFragment.WakelockPlusApi
            int r1 = r1 + 81
            int r2 = r1 % 128
            br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementFragment.Messages_gKt = r2
            int r1 = r1 % r0
            r3 = 0
            if (r1 == 0) goto L18
            br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy r1 = r5.runningAppStrategy
            r4 = 40
            int r4 = r4 / 0
            if (r1 == 0) goto L27
            goto L1c
        L18:
            br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy r1 = r5.runningAppStrategy
            if (r1 == 0) goto L27
        L1c:
            int r2 = r2 + 31
            int r4 = r2 % 128
            br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementFragment.WakelockPlusApi = r4
            int r2 = r2 % r0
            if (r2 == 0) goto L26
            return r1
        L26:
            throw r3
        L27:
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementFragment.getRunningAppStrategy():br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy");
    }

    static {
        int i = WakelockPlusApiCompanion + 29;
        ToggleMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private final DigitalAccountAdvertisementViewModel IsEnabledMessageCompanion() {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 17;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            fragmentViewModelDelegate = this.IsEnabledMessage;
            digitalAccountAdvertisementFragment = this;
            kProperty = IsEnabledMessageCompanion[1];
        } else {
            fragmentViewModelDelegate = this.IsEnabledMessage;
            digitalAccountAdvertisementFragment = this;
            kProperty = IsEnabledMessageCompanion[0];
        }
        return (DigitalAccountAdvertisementViewModel) fragmentViewModelDelegate.FlutterError(digitalAccountAdvertisementFragment, kProperty);
    }

    private final FragmentDigitalAccountAdvertisementBinding ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FragmentDigitalAccountAdvertisementBinding fragmentDigitalAccountAdvertisementBinding = (FragmentDigitalAccountAdvertisementBinding) this.FlutterError.IsEnabledMessageCompanion(this, IsEnabledMessageCompanion[1]);
        int i4 = WakelockPlusApi + 3;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return fragmentDigitalAccountAdvertisementBinding;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.ColorUtilsCompanion) {
            int i2 = WakelockPlusApi + 47;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            FlutterError();
        }
        ColorUtilsCompanion(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -257271221, new Object[]{this}, 257271221, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
        ToggleMessageCompanion();
        ConstraintLayout constraintLayoutIsEnabledMessage = ColorUtilsCompanion().IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutIsEnabledMessage, "");
        ConstraintLayout constraintLayout = constraintLayoutIsEnabledMessage;
        int i4 = Messages_gKt + 19;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.IsEnabledMessageCompanion = null;
        int i4 = WakelockPlusApi + 63;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        ColorUtilsCompanion().ColorUtils.setOutlineProvider(new ViewOutlineProvider() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementFragment$drawRoundedCorners$1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View p0, Outline p1) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 59;
                int i4 = i3 % 128;
                IsEnabledMessageCompanion = i4;
                int i5 = i3 % 2;
                if (p1 != null) {
                    int i6 = i4 + 67;
                    IsEnabledMessage = i6 % 128;
                    int i7 = i6 % 2;
                    Intrinsics.checkNotNull(p0);
                    p1.setRoundRect(0, 0, p0.getWidth(), p0.getHeight() + this.ColorUtils.getResources().getDimensionPixelOffset(R.dimen.FlutterError), this.ColorUtils.getResources().getDimension(R.dimen.FlutterError));
                    int i8 = IsEnabledMessage + 51;
                    IsEnabledMessageCompanion = i8 % 128;
                    int i9 = i8 % 2;
                }
            }
        });
        ColorUtilsCompanion().ColorUtils.setClipToOutline(true);
        int i2 = WakelockPlusApi + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtils(DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment, FinanceButtonState financeButtonState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountAdvertisementFragment, "");
            digitalAccountAdvertisementFragment.ColorUtilsCompanion().FlutterError.setLoading(financeButtonState instanceof FinanceButtonState.Loading);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(digitalAccountAdvertisementFragment, "");
        digitalAccountAdvertisementFragment.ColorUtilsCompanion().FlutterError.setLoading(financeButtonState instanceof FinanceButtonState.Loading);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        IsEnabledMessageCompanion().WakelockPlusApi().observe(getViewLifecycleOwner(), new DigitalAccountAdvertisementFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 113;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = DigitalAccountAdvertisementFragment.IsEnabledMessage(this.IsEnabledMessage, (FinanceButtonState) obj);
                int i5 = ColorUtilsCompanion + 71;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        }));
        SingleLiveEvent<ScreenState> singleLiveEventToggleMessageCompanion = IsEnabledMessageCompanion().ToggleMessageCompanion();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "");
        singleLiveEventToggleMessageCompanion.observe(viewLifecycleOwner, new DigitalAccountAdvertisementFragment$sam$androidx_lifecycle_Observer$0(new DigitalAccountAdvertisementFragment$startListeners$2(this)));
        SingleLiveEvent<NavDirection> singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda1 = IsEnabledMessageCompanion().WakelockPlusApiCompanionExternalSyntheticLambda1();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "");
        singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda1.observe(viewLifecycleOwner2, new DigitalAccountAdvertisementFragment$sam$androidx_lifecycle_Observer$0(new DigitalAccountAdvertisementFragment$startListeners$3(this)));
        SingleLiveEvent<String> singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda0 = IsEnabledMessageCompanion().WakelockPlusApiCompanionExternalSyntheticLambda0();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "");
        singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda0.observe(viewLifecycleOwner3, new DigitalAccountAdvertisementFragment$sam$androidx_lifecycle_Observer$0(new DigitalAccountAdvertisementFragment$startListeners$4(this)));
        ((MutableLiveData) DigitalAccountAdvertisementViewModel.FlutterError(new Object[]{IsEnabledMessageCompanion()}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1577028337, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1577028339, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion())).observe(getViewLifecycleOwner(), new DigitalAccountAdvertisementFragment$sam$androidx_lifecycle_Observer$0(new DigitalAccountAdvertisementFragment$startListeners$5(this)));
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) DigitalAccountAdvertisementViewModel.FlutterError(new Object[]{IsEnabledMessageCompanion()}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1338783657, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1338783649, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "");
        singleLiveEvent.observe(viewLifecycleOwner4, new DigitalAccountAdvertisementFragment$sam$androidx_lifecycle_Observer$0(new DigitalAccountAdvertisementFragment$startListeners$6(this)));
        SingleLiveEvent<Unit> singleLiveEventToggleMessage = IsEnabledMessageCompanion().ToggleMessage();
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner5, "");
        singleLiveEventToggleMessage.observe(viewLifecycleOwner5, new DigitalAccountAdvertisementFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementFragment$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 117;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) DigitalAccountAdvertisementFragment.ColorUtilsCompanion(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 704025848, new Object[]{this.IsEnabledMessageCompanion, (Unit) obj}, -704025846, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
                int i5 = ColorUtils + 99;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        }));
        int i2 = WakelockPlusApi + 41;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment, Unit unit) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountAdvertisementFragment, "");
        Intrinsics.checkNotNullParameter(unit, "");
        Function0<Unit> function0 = digitalAccountAdvertisementFragment.IsEnabledMessageCompanion;
        if (function0 != null) {
            function0.invoke();
        } else {
            FragmentActivity activity = digitalAccountAdvertisementFragment.getActivity();
            if (activity != null) {
                int i2 = Messages_gKt + 27;
                WakelockPlusApi = i2 % 128;
                if (i2 % 2 == 0) {
                    activity.onBackPressed();
                    throw null;
                }
                activity.onBackPressed();
            }
        }
        Unit unit2 = Unit.INSTANCE;
        int i3 = Messages_gKt + 3;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        throw null;
    }

    private final void FlutterError(ScreenState p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion().IsEnabledMessage.setDisplayedChild(p0.ordinal());
        int i4 = Messages_gKt + 75;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(p0));
        if (i3 == 0) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
            DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, contextRequireContext);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "");
        DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, contextRequireContext2);
        int i4 = WakelockPlusApi + 23;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessageCompanion(PageVO p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            int color = ContextCompat.getColor(requireContext(), p0.getCloseTintRes());
            FragmentDigitalAccountAdvertisementBinding fragmentDigitalAccountAdvertisementBindingColorUtilsCompanion = ColorUtilsCompanion();
            TabLayout.Tab tabAt = fragmentDigitalAccountAdvertisementBindingColorUtilsCompanion.ColorUtilsCompanion.getTabAt(p0.getPosition());
            if (tabAt != null) {
                tabAt.setIcon(p0.getDotRes());
            }
            fragmentDigitalAccountAdvertisementBindingColorUtilsCompanion.IsEnabledMessageCompanion.setColorFilter(color, PorterDuff.Mode.SRC_IN);
            int i3 = Messages_gKt + 51;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        ContextCompat.getColor(requireContext(), p0.getCloseTintRes());
        ColorUtilsCompanion().ColorUtilsCompanion.getTabAt(p0.getPosition());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(List<PageVO> p0) {
        int i = 2 % 2;
        FragmentDigitalAccountAdvertisementBinding fragmentDigitalAccountAdvertisementBindingColorUtilsCompanion = ColorUtilsCompanion();
        ViewPager2 viewPager2 = fragmentDigitalAccountAdvertisementBindingColorUtilsCompanion.ToggleMessage;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
        viewPager2.setAdapter(new AdvertisementAdapter(fragmentActivityRequireActivity, p0, getRunningAppStrategy().WakelockPlusApiCompanion()));
        fragmentDigitalAccountAdvertisementBindingColorUtilsCompanion.ToggleMessage.setOrientation(0);
        ColorUtilsCompanion(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -709672727, new Object[]{this}, 709672731, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
        int i2 = WakelockPlusApi + 7;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void IsEnabledMessage(NavDirection p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Navigator navigator = getNavigator();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        startActivity(navigator.IsEnabledMessageCompanion(contextRequireContext, p0));
        Function0<Unit> function0 = this.IsEnabledMessageCompanion;
        if (function0 != null) {
            function0.invoke();
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            int i4 = Messages_gKt + 49;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            activity.finish();
            if (i5 == 0) {
                int i6 = 16 / 0;
            }
        }
    }

    private static final Unit ColorUtils(DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountAdvertisementFragment, "");
            digitalAccountAdvertisementFragment.IsEnabledMessageCompanion().IsEnabledMessage(DigitalAccountAdvertisementIntent.CloseButtonClicked.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(digitalAccountAdvertisementFragment, "");
        digitalAccountAdvertisementFragment.IsEnabledMessageCompanion().IsEnabledMessage(DigitalAccountAdvertisementIntent.CloseButtonClicked.INSTANCE);
        int i3 = 36 / 0;
        return Unit.INSTANCE;
    }

    private static final Unit IsEnabledMessage(DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountAdvertisementFragment, "");
        digitalAccountAdvertisementFragment.IsEnabledMessageCompanion().IsEnabledMessage(DigitalAccountAdvertisementIntent.ActionButtonClicked.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 59;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        final DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment = (DigitalAccountAdvertisementFragment) objArr[0];
        int i = 2 % 2;
        DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
        AppCompatImageView appCompatImageView = digitalAccountAdvertisementFragment.ColorUtilsCompanion().IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        DebounceClickListener.Companion.IsEnabledMessage(appCompatImageView, new Function0() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementFragment$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 27;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    return (Unit) DigitalAccountAdvertisementFragment.ColorUtilsCompanion(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 1216358007, new Object[]{this.ColorUtilsCompanion}, -1216358004, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
                }
                int i4 = 52 / 0;
                return (Unit) DigitalAccountAdvertisementFragment.ColorUtilsCompanion(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 1216358007, new Object[]{this.ColorUtilsCompanion}, -1216358004, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
            }
        });
        DebounceClickListener.Companion companion2 = DebounceClickListener.INSTANCE;
        SomaLoadingButton somaLoadingButton = digitalAccountAdvertisementFragment.ColorUtilsCompanion().FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaLoadingButton, "");
        DebounceClickListener.Companion.IsEnabledMessage(somaLoadingButton, new Function0() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementFragment$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 125;
                ColorUtils = i3 % 128;
                Object obj = null;
                if (i3 % 2 == 0) {
                    DigitalAccountAdvertisementFragment.FlutterError(this.FlutterError);
                    obj.hashCode();
                    throw null;
                }
                Unit unitFlutterError = DigitalAccountAdvertisementFragment.FlutterError(this.FlutterError);
                int i4 = ColorUtils + 125;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitFlutterError;
                }
                obj.hashCode();
                throw null;
            }
        });
        int i2 = Messages_gKt + 35;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 25 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment = (DigitalAccountAdvertisementFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 35;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(digitalAccountAdvertisementFragment);
        int i4 = WakelockPlusApi + 41;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 95 / 0;
        }
        return unitColorUtils;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment = (DigitalAccountAdvertisementFragment) objArr[0];
        Unit unit = (Unit) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 121;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(digitalAccountAdvertisementFragment, unit);
        int i4 = WakelockPlusApi + 63;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public final void setRunningAppStrategy(IRunningAppStrategy iRunningAppStrategy) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iRunningAppStrategy, "");
        this.runningAppStrategy = iRunningAppStrategy;
        int i4 = Messages_gKt + 91;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setNavigator(Navigator navigator) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(navigator, "");
        this.navigator = navigator;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 57;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 55 / 0;
        }
    }

    private static final void ColorUtils(TabLayout.Tab tab) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(tab, "");
        if (i3 == 0) {
            int i4 = 61 / 0;
        }
    }

    private final void IsEnabledMessage() {
        ColorUtilsCompanion(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -709672727, new Object[]{this}, 709672731, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
    }

    private final void ColorUtils() {
        ColorUtilsCompanion(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -257271221, new Object[]{this}, 257271221, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
    }

    public static final /* synthetic */ DigitalAccountAdvertisementViewModel IsEnabledMessageCompanion(DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment) {
        return (DigitalAccountAdvertisementViewModel) ColorUtilsCompanion(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 1540699598, new Object[]{digitalAccountAdvertisementFragment}, -1540699597, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(TabLayout.Tab tab) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(tab);
        int i4 = WakelockPlusApi + 67;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment) {
        return (Unit) ColorUtilsCompanion(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 1216358007, new Object[]{digitalAccountAdvertisementFragment}, -1216358004, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit ColorUtils(DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment, Unit unit) {
        return (Unit) ColorUtilsCompanion(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 704025848, new Object[]{digitalAccountAdvertisementFragment, unit}, -704025846, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit FlutterError(DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 3;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(digitalAccountAdvertisementFragment);
        int i4 = Messages_gKt + 57;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment, FinanceButtonState financeButtonState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 3;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(digitalAccountAdvertisementFragment, financeButtonState);
        int i4 = Messages_gKt + 93;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 6 / 0;
        }
        return unitColorUtils;
    }
}
