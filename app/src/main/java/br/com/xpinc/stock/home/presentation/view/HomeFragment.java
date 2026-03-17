package br.com.xpinc.stock.home.presentation.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.view.ViewModelProvider;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.extensions.FragmentManagerExtensionsKt;
import br.com.xpinc.stock.commonsui.onboarding.presentation.view.StockOnboardingActivity;
import br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletFragment;
import br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel.AutomatedWalletViewModel;
import br.com.xpinc.stock.home.content.presentation.view.ContentFragment;
import br.com.xpinc.stock.home.content.presentation.viewmodel.ContentViewModel;
import br.com.xpinc.stock.home.data.model.Widget;
import br.com.xpinc.stock.home.data.model.WidgetKeys;
import br.com.xpinc.stock.home.databinding.HomeFragmentBinding;
import br.com.xpinc.stock.home.domain.model.SimpleBanner;
import br.com.xpinc.stock.home.footerlinks.presentation.view.FooterLinksFragment;
import br.com.xpinc.stock.home.footerlinks.presentation.viewmodel.FooterLinksViewModel;
import br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment;
import br.com.xpinc.stock.home.investment.presentation.viewmodel.InvestmentViewModel;
import br.com.xpinc.stock.home.myadvisory.presentation.view.MyAdvisoryFragment;
import br.com.xpinc.stock.home.myadvisory.presentation.viewmodel.MyAdvisoryViewModel;
import br.com.xpinc.stock.home.presentation.viewmodel.HomeViewModel;
import br.com.xpinc.stock.home.presentation.viewmodel.ScreenState;
import br.com.xpinc.stock.home.products.presentation.view.ProductsFragment;
import br.com.xpinc.stock.home.products.presentation.viewmodel.ProductsViewModel;
import br.com.xpinc.stock.home.quickaccess.presentation.view.QuickAccessFragment;
import br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.QuickAccessViewModel;
import br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment;
import br.com.xpinc.stock.services.serviceswidget.presentation.viewmodel.ServicesWidgetViewModel;
import com.dynatrace.android.callback.Callback;
import com.google.android.play.core.integrity.f;
import com.xpinc.soma.banners.expandable.button.SomaBannerExpandableButton;
import com.xpinc.soma.banners.expandable.button.SomaBannerExpandableButtonVO;
import com.xpinc.soma.utils.ViewExtentionKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CancellableContinuationKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 ;2\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u001d\u0010\u0017\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0003R\u0018\u0010 \u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001fR\u001b\u0010\u0017\u001a\u00020!8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\"\u001a\u0004\b#\u0010$R\u001b\u0010)\u001a\u00020%8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u001b\u0010\u001a\u001a\u00020*8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b\u001a\u0010,R\u001b\u0010+\u001a\u00020-8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b#\u0010'\u001a\u0004\b.\u0010/R\u001b\u0010\u001c\u001a\u0002008CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010'\u001a\u0004\b\u0017\u00101R\u001b\u0010&\u001a\u0002028CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b \u00103R\u001b\u00106\u001a\u0002048CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010'\u001a\u0004\b)\u00105R\u001b\u0010.\u001a\u0002078CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b6\u0010'\u001a\u0004\b+\u00108R\u001b\u0010#\u001a\u0002098CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b.\u0010'\u001a\u0004\b6\u0010:"}, d2 = {"Lbr/com/xpinc/stock/home/presentation/view/HomeFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCodec", "", "Lbr/com/xpinc/stock/home/data/model/Widget;", "FlutterError", "(Ljava/util/List;)V", "Lbr/com/xpinc/stock/home/domain/model/SimpleBanner;", "ColorUtils", "(Lbr/com/xpinc/stock/home/domain/model/SimpleBanner;)V", "Messages_gKt", "ArtificialStackFrames", "Lbr/com/xpinc/stock/home/databinding/HomeFragmentBinding;", "Lbr/com/xpinc/stock/home/databinding/HomeFragmentBinding;", "IsEnabledMessage", "Lbr/com/xpinc/stock/home/presentation/viewmodel/HomeViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "ToggleMessageCompanion", "()Lbr/com/xpinc/stock/home/presentation/viewmodel/HomeViewModel;", "Lbr/com/xpinc/stock/home/quickaccess/presentation/viewmodel/QuickAccessViewModel;", "ToggleMessage", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "()Lbr/com/xpinc/stock/home/quickaccess/presentation/viewmodel/QuickAccessViewModel;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/home/automatedwallet/presentation/viewmodel/AutomatedWalletViewModel;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/home/automatedwallet/presentation/viewmodel/AutomatedWalletViewModel;", "Lbr/com/xpinc/stock/services/serviceswidget/presentation/viewmodel/ServicesWidgetViewModel;", "WakelockPlusApi", "()Lbr/com/xpinc/stock/services/serviceswidget/presentation/viewmodel/ServicesWidgetViewModel;", "Lbr/com/xpinc/stock/home/myadvisory/presentation/viewmodel/MyAdvisoryViewModel;", "()Lbr/com/xpinc/stock/home/myadvisory/presentation/viewmodel/MyAdvisoryViewModel;", "Lbr/com/xpinc/stock/home/footerlinks/presentation/viewmodel/FooterLinksViewModel;", "()Lbr/com/xpinc/stock/home/footerlinks/presentation/viewmodel/FooterLinksViewModel;", "Lbr/com/xpinc/stock/home/content/presentation/viewmodel/ContentViewModel;", "()Lbr/com/xpinc/stock/home/content/presentation/viewmodel/ContentViewModel;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentViewModel;", "()Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentViewModel;", "Lbr/com/xpinc/stock/home/products/presentation/viewmodel/ProductsViewModel;", "()Lbr/com/xpinc/stock/home/products/presentation/viewmodel/ProductsViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HomeFragment extends BaseMvvmFragment {
    private static int ArtificialStackFrames = 0;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private HomeFragmentBinding IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate ToggleMessage;
    private final ActivityVMFragmentDelegate Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final FragmentViewModelDelegate FlutterError;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage = {Reflection.property1(new PropertyReference1Impl(HomeFragment.class, "viewModel", "getViewModel()Lbr/com/xpinc/stock/home/presentation/viewmodel/HomeViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(HomeFragment.class, "quickAccessViewModel", "getQuickAccessViewModel()Lbr/com/xpinc/stock/home/quickaccess/presentation/viewmodel/QuickAccessViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(HomeFragment.class, "automatedWalletViewModel", "getAutomatedWalletViewModel()Lbr/com/xpinc/stock/home/automatedwallet/presentation/viewmodel/AutomatedWalletViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(HomeFragment.class, "servicesWidgetViewModel", "getServicesWidgetViewModel()Lbr/com/xpinc/stock/services/serviceswidget/presentation/viewmodel/ServicesWidgetViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(HomeFragment.class, "myAdvisoryViewModel", "getMyAdvisoryViewModel()Lbr/com/xpinc/stock/home/myadvisory/presentation/viewmodel/MyAdvisoryViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(HomeFragment.class, "footerLinksViewModel", "getFooterLinksViewModel()Lbr/com/xpinc/stock/home/footerlinks/presentation/viewmodel/FooterLinksViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(HomeFragment.class, "contentViewModel", "getContentViewModel()Lbr/com/xpinc/stock/home/content/presentation/viewmodel/ContentViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(HomeFragment.class, "investmentViewModel", "getInvestmentViewModel()Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(HomeFragment.class, "productsViewModel", "getProductsViewModel()Lbr/com/xpinc/stock/home/products/presentation/viewmodel/ProductsViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static /* synthetic */ Object IsEnabledMessage(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = (~(i7 | i3)) | i5;
        int i9 = ~i3;
        int i10 = i7 | i5;
        int i11 = (~(i2 | i9 | i5)) | (~(i10 | i3));
        int i12 = (~i10) | (~(i9 | (~i5)));
        int i13 = i5 + i3 + i6 + (1353909401 * i) + ((-1351514252) * i4);
        int i14 = i13 * i13;
        int i15 = (1883508457 * i5) + 799145984 + ((-1483212659) * i3) + (2050486552 * i8) + (i11 * 1122240372) + (1122240372 * i12) + ((-360972288) * i6) + (337379328 * i) + ((-1540358144) * i4) + (669122560 * i14);
        int i16 = ((i5 * 521834465) - 1171472169) + (i3 * 521833829) + (i8 * (-424)) + (i11 * 212) + (i12 * 212) + (i6 * 521834041) + (i * 1123214353) + (i4 * (-684621612)) + (i14 * 1028784128);
        int i17 = i15 + (i16 * i16 * 1635647488);
        return i17 != 1 ? i17 != 2 ? i17 != 3 ? FlutterError(objArr) : ColorUtils(objArr) : IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr);
    }

    public HomeFragment() {
        final HomeFragment homeFragment = this;
        this.FlutterError = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(HomeViewModel.class), homeFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.home.presentation.view.HomeFragment$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            private DaggerViewModelFactory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = FlutterError + 85;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = homeFragment.getFactory();
                int i4 = ColorUtilsCompanion + 105;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessage;
                int i = 2 % 2;
                int i2 = FlutterError + 15;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    daggerViewModelFactoryIsEnabledMessage = IsEnabledMessage();
                    int i3 = 7 / 0;
                } else {
                    daggerViewModelFactoryIsEnabledMessage = IsEnabledMessage();
                }
                int i4 = FlutterError + 67;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return daggerViewModelFactoryIsEnabledMessage;
                }
                throw null;
            }
        });
        this.IsEnabledMessageCompanion = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(QuickAccessViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.stock.home.presentation.view.HomeFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 83;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    IsEnabledMessage();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                ViewModelProvider.Factory factoryIsEnabledMessage = IsEnabledMessage();
                int i3 = IsEnabledMessageCompanion + 113;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                return factoryIsEnabledMessage;
            }

            private ViewModelProvider.Factory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 49;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = homeFragment.requireBaseActivity().getVmFactory();
                int i4 = IsEnabledMessageCompanion + 87;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return vmFactory;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.ColorUtils = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(AutomatedWalletViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.stock.home.presentation.view.HomeFragment$special$$inlined$appActivityViewModel$2
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 15;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    ColorUtilsCompanion();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                ViewModelProvider.Factory factoryColorUtilsCompanion = ColorUtilsCompanion();
                int i3 = ColorUtils + 9;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                return factoryColorUtilsCompanion;
            }

            private ViewModelProvider.Factory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 57;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = homeFragment.requireBaseActivity().getVmFactory();
                int i4 = ColorUtilsCompanion + 107;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }
        });
        this.ColorUtilsCompanion = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(ServicesWidgetViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.stock.home.presentation.view.HomeFragment$special$$inlined$appActivityViewModel$3
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 119;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryColorUtils = ColorUtils();
                int i4 = IsEnabledMessage + 5;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return factoryColorUtils;
            }

            private ViewModelProvider.Factory ColorUtils() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 113;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    return homeFragment.requireBaseActivity().getVmFactory();
                }
                homeFragment.requireBaseActivity().getVmFactory();
                throw null;
            }
        });
        this.Messages_gKt = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(MyAdvisoryViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.stock.home.presentation.view.HomeFragment$special$$inlined$appActivityViewModel$4
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 37;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryFlutterError = FlutterError();
                int i4 = FlutterError + 75;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return factoryFlutterError;
            }

            private ViewModelProvider.Factory FlutterError() {
                int i = 2 % 2;
                int i2 = FlutterError + 111;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = homeFragment.requireBaseActivity().getVmFactory();
                int i4 = IsEnabledMessage + 95;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }
        });
        this.ToggleMessage = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(FooterLinksViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.stock.home.presentation.view.HomeFragment$special$$inlined$appActivityViewModel$5
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 87;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryFlutterError = FlutterError();
                int i4 = IsEnabledMessageCompanion + 43;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return factoryFlutterError;
            }

            private ViewModelProvider.Factory FlutterError() {
                int i = 2 % 2;
                int i2 = FlutterError + 3;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = homeFragment.requireBaseActivity().getVmFactory();
                int i4 = FlutterError + 81;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return vmFactory;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.WakelockPlusApiCompanion = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(ContentViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.stock.home.presentation.view.HomeFragment$special$$inlined$appActivityViewModel$6
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 3;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    return IsEnabledMessageCompanion();
                }
                IsEnabledMessageCompanion();
                throw null;
            }

            private ViewModelProvider.Factory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtils + 13;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    return homeFragment.requireBaseActivity().getVmFactory();
                }
                homeFragment.requireBaseActivity().getVmFactory();
                throw null;
            }
        });
        this.WakelockPlusApi = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(InvestmentViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.stock.home.presentation.view.HomeFragment$special$$inlined$appActivityViewModel$7
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 21;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryColorUtilsCompanion = ColorUtilsCompanion();
                int i4 = ColorUtils + 103;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return factoryColorUtilsCompanion;
            }

            private ViewModelProvider.Factory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtils + 53;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = homeFragment.requireBaseActivity().getVmFactory();
                int i4 = ColorUtils + 113;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return vmFactory;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.ToggleMessageCompanion = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(ProductsViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.stock.home.presentation.view.HomeFragment$special$$inlined$appActivityViewModel$8
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 83;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryColorUtilsCompanion = ColorUtilsCompanion();
                int i4 = IsEnabledMessage + 49;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return factoryColorUtilsCompanion;
                }
                throw null;
            }

            private ViewModelProvider.Factory ColorUtilsCompanion() {
                DaggerViewModelFactory vmFactory;
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 21;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    vmFactory = homeFragment.requireBaseActivity().getVmFactory();
                    int i3 = 8 / 0;
                } else {
                    vmFactory = homeFragment.requireBaseActivity().getVmFactory();
                }
                int i4 = ColorUtilsCompanion + 27;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 25 / 0;
                }
                return vmFactory;
            }
        });
    }

    static {
        int i = ArtificialStackFrames + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
        int i2 = i % 2;
    }

    private final HomeViewModel ToggleMessageCompanion() {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        HomeFragment homeFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 101;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            fragmentViewModelDelegate = this.FlutterError;
            homeFragment = this;
            kProperty = IsEnabledMessage[0];
        } else {
            fragmentViewModelDelegate = this.FlutterError;
            homeFragment = this;
            kProperty = IsEnabledMessage[0];
        }
        return (HomeViewModel) fragmentViewModelDelegate.FlutterError(homeFragment, kProperty);
    }

    private final QuickAccessViewModel ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 117;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        QuickAccessViewModel quickAccessViewModel = (QuickAccessViewModel) this.IsEnabledMessageCompanion.IsEnabledMessage(this, IsEnabledMessage[1]);
        int i4 = WakelockPlusApiCodec + 117;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return quickAccessViewModel;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        ActivityVMFragmentDelegate activityVMFragmentDelegate;
        HomeFragment homeFragment;
        KProperty<?> kProperty;
        HomeFragment homeFragment2 = (HomeFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 7;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            activityVMFragmentDelegate = homeFragment2.ColorUtils;
            homeFragment = homeFragment2;
            kProperty = IsEnabledMessage[3];
        } else {
            activityVMFragmentDelegate = homeFragment2.ColorUtils;
            homeFragment = homeFragment2;
            kProperty = IsEnabledMessage[2];
        }
        AutomatedWalletViewModel automatedWalletViewModel = (AutomatedWalletViewModel) activityVMFragmentDelegate.IsEnabledMessage(homeFragment, kProperty);
        int i3 = WakelockPlusApiCodec + 23;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return automatedWalletViewModel;
    }

    private final ServicesWidgetViewModel WakelockPlusApi() {
        ActivityVMFragmentDelegate activityVMFragmentDelegate;
        HomeFragment homeFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 75;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            activityVMFragmentDelegate = this.ColorUtilsCompanion;
            homeFragment = this;
            kProperty = IsEnabledMessage[5];
        } else {
            activityVMFragmentDelegate = this.ColorUtilsCompanion;
            homeFragment = this;
            kProperty = IsEnabledMessage[3];
        }
        return (ServicesWidgetViewModel) activityVMFragmentDelegate.IsEnabledMessage(homeFragment, kProperty);
    }

    private final MyAdvisoryViewModel FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 107;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        MyAdvisoryViewModel myAdvisoryViewModel = (MyAdvisoryViewModel) this.Messages_gKt.IsEnabledMessage(this, IsEnabledMessage[4]);
        int i4 = WakelockPlusApiCompanioncodec2 + 23;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 91 / 0;
        }
        return myAdvisoryViewModel;
    }

    private final FooterLinksViewModel IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 57;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        FooterLinksViewModel footerLinksViewModel = (FooterLinksViewModel) this.ToggleMessage.IsEnabledMessage(this, IsEnabledMessage[5]);
        int i4 = WakelockPlusApiCompanioncodec2 + 15;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return footerLinksViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final ContentViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 23;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ContentViewModel contentViewModel = (ContentViewModel) this.WakelockPlusApiCompanion.IsEnabledMessage(this, IsEnabledMessage[6]);
        int i4 = WakelockPlusApiCodec + 37;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return contentViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final InvestmentViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 119;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        InvestmentViewModel investmentViewModel = (InvestmentViewModel) this.WakelockPlusApi.IsEnabledMessage(this, IsEnabledMessage[7]);
        int i4 = WakelockPlusApiCodec + 123;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return investmentViewModel;
    }

    private final ProductsViewModel WakelockPlusApiCompanion() {
        ActivityVMFragmentDelegate activityVMFragmentDelegate;
        HomeFragment homeFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 35;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            activityVMFragmentDelegate = this.ToggleMessageCompanion;
            homeFragment = this;
            kProperty = IsEnabledMessage[119];
        } else {
            activityVMFragmentDelegate = this.ToggleMessageCompanion;
            homeFragment = this;
            kProperty = IsEnabledMessage[8];
        }
        ProductsViewModel productsViewModel = (ProductsViewModel) activityVMFragmentDelegate.IsEnabledMessage(homeFragment, kProperty);
        int i3 = WakelockPlusApiCompanioncodec2 + 103;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 != 0) {
            return productsViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 37;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        ToggleMessageCompanion().ColorUtilsCompanion();
        ToggleMessageCompanion().IsEnabledMessage();
        int i4 = WakelockPlusApiCodec + 103;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 125;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        HomeFragmentBinding homeFragmentBindingColorUtilsCompanion = HomeFragmentBinding.ColorUtilsCompanion(p0, p1);
        this.IsEnabledMessage = homeFragmentBindingColorUtilsCompanion;
        ScrollView scrollViewColorUtilsCompanion = homeFragmentBindingColorUtilsCompanion.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(scrollViewColorUtilsCompanion, "");
        WakelockPlusApiCodec();
        ScrollView scrollView = scrollViewColorUtilsCompanion;
        int i4 = WakelockPlusApiCompanioncodec2 + 93;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 62 / 0;
        }
        return scrollView;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 43;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            WakelockPlusApiCompanionExternalSyntheticLambda1();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        WakelockPlusApiCompanionExternalSyntheticLambda1();
        int i3 = WakelockPlusApiCodec + 101;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 29;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.IsEnabledMessage = null;
        if (i3 != 0) {
            int i4 = 83 / 0;
        }
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 81;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        int i4 = i2 % 2;
        HomeFragmentBinding homeFragmentBinding = this.IsEnabledMessage;
        if (homeFragmentBinding == null) {
            int i5 = i3 + 115;
            WakelockPlusApiCodec = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
            return;
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "");
        int id = homeFragmentBinding.WakelockPlusApi.getId();
        QuickAccessFragment.Companion companion = QuickAccessFragment.INSTANCE;
        FragmentManagerExtensionsKt.ColorUtilsCompanion(childFragmentManager, id, QuickAccessFragment.Companion.ColorUtils(), Reflection.getOrCreateKotlinClass(QuickAccessFragment.class).getSimpleName());
        FragmentManager childFragmentManager2 = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager2, "");
        int id2 = homeFragmentBinding.IsEnabledMessageCompanion.getId();
        InvestmentFragment.Companion companion2 = InvestmentFragment.INSTANCE;
        FragmentManagerExtensionsKt.ColorUtilsCompanion(childFragmentManager2, id2, InvestmentFragment.Companion.FlutterError(), Reflection.getOrCreateKotlinClass(InvestmentFragment.class).getSimpleName());
        FragmentManager childFragmentManager3 = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager3, "");
        int id3 = homeFragmentBinding.ToggleMessage.getId();
        ProductsFragment.Companion companion3 = ProductsFragment.INSTANCE;
        FragmentManagerExtensionsKt.ColorUtilsCompanion(childFragmentManager3, id3, ProductsFragment.Companion.IsEnabledMessageCompanion(), Reflection.getOrCreateKotlinClass(ProductsFragment.class).getSimpleName());
        FragmentManager childFragmentManager4 = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager4, "");
        int id4 = homeFragmentBinding.IsEnabledMessage.getId();
        AutomatedWalletFragment.Companion companion4 = AutomatedWalletFragment.INSTANCE;
        FragmentManagerExtensionsKt.ColorUtilsCompanion(childFragmentManager4, id4, AutomatedWalletFragment.Companion.IsEnabledMessage(), Reflection.getOrCreateKotlinClass(AutomatedWalletFragment.class).getSimpleName());
        FragmentManager childFragmentManager5 = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager5, "");
        int id5 = homeFragmentBinding.ToggleMessageCompanion.getId();
        ServicesWidgetFragment.Companion companion5 = ServicesWidgetFragment.INSTANCE;
        FragmentManagerExtensionsKt.ColorUtilsCompanion(childFragmentManager5, id5, ServicesWidgetFragment.Companion.ColorUtils(), Reflection.getOrCreateKotlinClass(ServicesWidgetFragment.class).getSimpleName());
        FragmentManager childFragmentManager6 = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager6, "");
        int id6 = homeFragmentBinding.Messages_gKt.getId();
        MyAdvisoryFragment.Companion companion6 = MyAdvisoryFragment.INSTANCE;
        FragmentManagerExtensionsKt.ColorUtilsCompanion(childFragmentManager6, id6, MyAdvisoryFragment.Companion.IsEnabledMessageCompanion(), Reflection.getOrCreateKotlinClass(MyAdvisoryFragment.class).getSimpleName());
        FragmentManager childFragmentManager7 = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager7, "");
        int id7 = homeFragmentBinding.ColorUtilsCompanion.getId();
        FooterLinksFragment.Companion companion7 = FooterLinksFragment.INSTANCE;
        FragmentManagerExtensionsKt.ColorUtilsCompanion(childFragmentManager7, id7, FooterLinksFragment.Companion.FlutterError(), Reflection.getOrCreateKotlinClass(FooterLinksFragment.class).getSimpleName());
        FragmentManager childFragmentManager8 = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager8, "");
        int id8 = homeFragmentBinding.FlutterError.getId();
        ContentFragment.Companion companion8 = ContentFragment.INSTANCE;
        FragmentManagerExtensionsKt.ColorUtilsCompanion(childFragmentManager8, id8, ContentFragment.Companion.FlutterError(), Reflection.getOrCreateKotlinClass(ContentFragment.class).getSimpleName());
    }

    private final void WakelockPlusApiCodec() {
        int i = 2 % 2;
        ToggleMessageCompanion().FlutterError().observe(getViewLifecycleOwner(), new HomeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.home.presentation.view.HomeFragment$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 105;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return (Unit) HomeFragment.IsEnabledMessage(new Object[]{this.FlutterError, (ScreenState) obj}, CancellableContinuationKt.ColorUtilsCompanion(), CancellableContinuationKt.ColorUtilsCompanion(), -439947853, CancellableContinuationKt.ColorUtilsCompanion(), 439947856, CancellableContinuationKt.ColorUtilsCompanion());
                }
                throw null;
            }
        }));
        int i2 = WakelockPlusApiCodec + 37;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        HomeFragment homeFragment = (HomeFragment) objArr[0];
        ScreenState screenState = (ScreenState) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 5;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(homeFragment, "");
        if (!Intrinsics.areEqual(screenState, ScreenState.Loading.INSTANCE)) {
            if (screenState instanceof ScreenState.ShowTutorial) {
                if (((ScreenState.ShowTutorial) screenState).IsEnabledMessageCompanion()) {
                    int i4 = WakelockPlusApiCompanioncodec2 + 75;
                    WakelockPlusApiCodec = i4 % 128;
                    int i5 = i4 % 2;
                    homeFragment.ArtificialStackFrames();
                }
            } else if (screenState instanceof ScreenState.Success) {
                int i6 = WakelockPlusApiCompanioncodec2 + 67;
                WakelockPlusApiCodec = i6 % 128;
                int i7 = i6 % 2;
                IsEnabledMessage(new Object[]{homeFragment, ((ScreenState.Success) screenState).IsEnabledMessageCompanion().getWidgets()}, CancellableContinuationKt.ColorUtilsCompanion(), CancellableContinuationKt.ColorUtilsCompanion(), -1825702046, CancellableContinuationKt.ColorUtilsCompanion(), 1825702047, CancellableContinuationKt.ColorUtilsCompanion());
            } else if (screenState instanceof ScreenState.SuccessSimpleBanner) {
                homeFragment.ColorUtils(((ScreenState.SuccessSimpleBanner) screenState).IsEnabledMessage());
                int i8 = WakelockPlusApiCodec + 53;
                WakelockPlusApiCompanioncodec2 = i8 % 128;
                int i9 = i8 % 2;
            } else {
                if (!Intrinsics.areEqual(screenState, ScreenState.ErrorSimpleBanner.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                int i10 = WakelockPlusApiCompanioncodec2 + 67;
                WakelockPlusApiCodec = i10 % 128;
                if (i10 % 2 == 0) {
                    homeFragment.Messages_gKt();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                homeFragment.Messages_gKt();
            }
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        FrameLayout frameLayout4;
        FrameLayout frameLayout5;
        FrameLayout frameLayout6;
        SomaBannerExpandableButton somaBannerExpandableButton;
        HomeFragment homeFragment = (HomeFragment) objArr[0];
        int i = 2 % 2;
        List list = (List) objArr[1];
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Widget) it.next()).getKey());
            int i2 = WakelockPlusApiCompanioncodec2 + 59;
            WakelockPlusApiCodec = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 4 % 3;
            }
        }
        Set mutableSet = CollectionsKt.toMutableSet(arrayList);
        if (mutableSet.remove(WidgetKeys.QUICK_ACCESS)) {
            homeFragment.ToggleMessage().IsEnabledMessage();
        } else {
            HomeFragmentBinding homeFragmentBinding = homeFragment.IsEnabledMessage;
            if (homeFragmentBinding != null && (frameLayout = homeFragmentBinding.WakelockPlusApi) != null) {
                int i4 = WakelockPlusApiCodec + 5;
                WakelockPlusApiCompanioncodec2 = i4 % 128;
                int i5 = i4 % 2;
                frameLayout.setVisibility(8);
            }
        }
        if (mutableSet.remove(WidgetKeys.AUTOMATED_WALLETS)) {
            ((AutomatedWalletViewModel) IsEnabledMessage(new Object[]{homeFragment}, CancellableContinuationKt.ColorUtilsCompanion(), CancellableContinuationKt.ColorUtilsCompanion(), 2145580044, CancellableContinuationKt.ColorUtilsCompanion(), -2145580042, CancellableContinuationKt.ColorUtilsCompanion())).IsEnabledMessage();
        } else {
            HomeFragmentBinding homeFragmentBinding2 = homeFragment.IsEnabledMessage;
            if (homeFragmentBinding2 != null && (frameLayout2 = homeFragmentBinding2.IsEnabledMessage) != null) {
                frameLayout2.setVisibility(8);
            }
        }
        if (mutableSet.remove(WidgetKeys.SERVICES)) {
            homeFragment.WakelockPlusApi().FlutterError(true);
        } else {
            HomeFragmentBinding homeFragmentBinding3 = homeFragment.IsEnabledMessage;
            if (homeFragmentBinding3 != null && (frameLayout3 = homeFragmentBinding3.ToggleMessageCompanion) != null) {
                frameLayout3.setVisibility(8);
            }
        }
        if (mutableSet.remove(WidgetKeys.ADVISOR)) {
            homeFragment.FlutterError().FlutterError();
        } else {
            HomeFragmentBinding homeFragmentBinding4 = homeFragment.IsEnabledMessage;
            if (homeFragmentBinding4 != null) {
                int i6 = WakelockPlusApiCodec + 51;
                WakelockPlusApiCompanioncodec2 = i6 % 128;
                int i7 = i6 % 2;
                FrameLayout frameLayout7 = homeFragmentBinding4.Messages_gKt;
                if (frameLayout7 != null) {
                    frameLayout7.setVisibility(8);
                }
            }
        }
        if (mutableSet.remove(WidgetKeys.PRODUCTS)) {
            homeFragment.WakelockPlusApiCompanion().IsEnabledMessage();
        } else {
            HomeFragmentBinding homeFragmentBinding5 = homeFragment.IsEnabledMessage;
            if (homeFragmentBinding5 != null && (frameLayout4 = homeFragmentBinding5.ToggleMessage) != null) {
                frameLayout4.setVisibility(8);
            }
        }
        if (mutableSet.remove(WidgetKeys.FOOTER_LINKS)) {
            homeFragment.IsEnabledMessage().IsEnabledMessage();
        } else {
            HomeFragmentBinding homeFragmentBinding6 = homeFragment.IsEnabledMessage;
            if (homeFragmentBinding6 != null) {
                int i8 = WakelockPlusApiCompanioncodec2 + 35;
                WakelockPlusApiCodec = i8 % 128;
                int i9 = i8 % 2;
                FrameLayout frameLayout8 = homeFragmentBinding6.ColorUtilsCompanion;
                if (frameLayout8 != null) {
                    frameLayout8.setVisibility(8);
                }
            }
        }
        if (mutableSet.remove(WidgetKeys.CONTENT)) {
            homeFragment.IsEnabledMessageCompanion().IsEnabledMessage();
        } else {
            HomeFragmentBinding homeFragmentBinding7 = homeFragment.IsEnabledMessage;
            if (homeFragmentBinding7 != null && (frameLayout5 = homeFragmentBinding7.FlutterError) != null) {
                int i10 = WakelockPlusApiCodec + 23;
                WakelockPlusApiCompanioncodec2 = i10 % 128;
                int i11 = i10 % 2;
                frameLayout5.setVisibility(8);
            }
        }
        if (mutableSet.remove(WidgetKeys.INVESTMENT)) {
            InvestmentViewModel.ColorUtils(f.FlutterError(), new Object[]{homeFragment.ColorUtilsCompanion()}, f.FlutterError(), f.FlutterError(), -611935591, 611935594, f.FlutterError());
        } else {
            HomeFragmentBinding homeFragmentBinding8 = homeFragment.IsEnabledMessage;
            if (homeFragmentBinding8 != null && (frameLayout6 = homeFragmentBinding8.IsEnabledMessageCompanion) != null) {
                frameLayout6.setVisibility(8);
            }
        }
        if (mutableSet.remove(WidgetKeys.SIMPLE_BANNER)) {
            homeFragment.ToggleMessageCompanion().ColorUtils();
            return null;
        }
        HomeFragmentBinding homeFragmentBinding9 = homeFragment.IsEnabledMessage;
        if (homeFragmentBinding9 != null && (somaBannerExpandableButton = homeFragmentBinding9.ColorUtils) != null) {
            int i12 = WakelockPlusApiCodec + 65;
            WakelockPlusApiCompanioncodec2 = i12 % 128;
            int i13 = i12 % 2;
            ViewExtentionKt.IsEnabledMessageCompanion(somaBannerExpandableButton);
            if (i13 != 0) {
                throw null;
            }
        }
        return null;
    }

    private final void ColorUtils(final SimpleBanner p0) {
        SomaBannerExpandableButton somaBannerExpandableButton;
        int i = 2 % 2;
        HomeFragmentBinding homeFragmentBinding = this.IsEnabledMessage;
        if (homeFragmentBinding != null && (somaBannerExpandableButton = homeFragmentBinding.ColorUtils) != null) {
            int i2 = WakelockPlusApiCodec + 115;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            if (i2 % 2 != 0) {
                somaBannerExpandableButton.setExpanded(true);
            } else {
                somaBannerExpandableButton.setExpanded(false);
            }
            int i3 = WakelockPlusApiCodec + 9;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
        }
        HomeFragmentBinding homeFragmentBinding2 = this.IsEnabledMessage;
        if (homeFragmentBinding2 != null) {
            int i5 = WakelockPlusApiCompanioncodec2 + 49;
            WakelockPlusApiCodec = i5 % 128;
            int i6 = i5 % 2;
            SomaBannerExpandableButton somaBannerExpandableButton2 = homeFragmentBinding2.ColorUtils;
            if (somaBannerExpandableButton2 != null) {
                somaBannerExpandableButton2.setSomaBannerExpandableButtonVO(new SomaBannerExpandableButtonVO(null, p0.getDescription(), null, null, null, p0.getButton().getTitle(), 29, null));
                int i7 = WakelockPlusApiCompanioncodec2 + 5;
                WakelockPlusApiCodec = i7 % 128;
                int i8 = i7 % 2;
            }
        }
        HomeFragmentBinding homeFragmentBinding3 = this.IsEnabledMessage;
        if (homeFragmentBinding3 != null) {
            int i9 = WakelockPlusApiCodec + 25;
            WakelockPlusApiCompanioncodec2 = i9 % 128;
            int i10 = i9 % 2;
            SomaBannerExpandableButton somaBannerExpandableButton3 = homeFragmentBinding3.ColorUtils;
            if (somaBannerExpandableButton3 != null) {
                somaBannerExpandableButton3.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.home.presentation.view.HomeFragment$$ExternalSyntheticLambda1
                    private static int ColorUtils = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i11 = 2 % 2;
                        int i12 = ColorUtils + 79;
                        IsEnabledMessageCompanion = i12 % 128;
                        if (i12 % 2 == 0) {
                            HomeFragment.IsEnabledMessage(p0, this, view);
                            Object obj = null;
                            obj.hashCode();
                            throw null;
                        }
                        HomeFragment.IsEnabledMessage(p0, this, view);
                        int i13 = IsEnabledMessageCompanion + 21;
                        ColorUtils = i13 % 128;
                        int i14 = i13 % 2;
                    }
                });
            }
        }
    }

    private static final void IsEnabledMessage(SimpleBanner simpleBanner, HomeFragment homeFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 95;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(simpleBanner, "");
            Intrinsics.checkNotNullParameter(homeFragment, "");
            DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(simpleBanner.getButton().getUrl())), homeFragment.requireBaseActivity());
        } else {
            Intrinsics.checkNotNullParameter(simpleBanner, "");
            Intrinsics.checkNotNullParameter(homeFragment, "");
            DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(simpleBanner.getButton().getUrl())), homeFragment.requireBaseActivity());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        HomeFragmentBinding homeFragmentBinding = this.IsEnabledMessage;
        if (homeFragmentBinding != null) {
            int i2 = WakelockPlusApiCompanioncodec2 + 35;
            WakelockPlusApiCodec = i2 % 128;
            int i3 = i2 % 2;
            SomaBannerExpandableButton somaBannerExpandableButton = homeFragmentBinding.ColorUtils;
            if (somaBannerExpandableButton != null) {
                int i4 = WakelockPlusApiCodec + 25;
                WakelockPlusApiCompanioncodec2 = i4 % 128;
                somaBannerExpandableButton.setVisibility(i4 % 2 != 0 ? 87 : 8);
            }
        }
    }

    private final void ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 51;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        StockOnboardingActivity.Companion companion = StockOnboardingActivity.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
        startActivity(StockOnboardingActivity.Companion.FlutterError(fragmentActivityRequireActivity, ToggleMessageCompanion().IsEnabledMessageCompanion()));
        int i4 = WakelockPlusApiCodec + 19;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/home/presentation/view/HomeFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/home/presentation/view/HomeFragment;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/home/presentation/view/HomeFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        public static HomeFragment IsEnabledMessageCompanion() {
            int i = 2 % 2;
            HomeFragment homeFragment = new HomeFragment();
            int i2 = ColorUtilsCompanion + 115;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return homeFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        HomeFragment homeFragment = (HomeFragment) objArr[0];
        ScreenState screenState = (ScreenState) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 87;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessage(new Object[]{homeFragment, screenState}, CancellableContinuationKt.ColorUtilsCompanion(), CancellableContinuationKt.ColorUtilsCompanion(), -1389508098, CancellableContinuationKt.ColorUtilsCompanion(), 1389508098, CancellableContinuationKt.ColorUtilsCompanion());
        int i4 = WakelockPlusApiCompanioncodec2 + 123;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void FlutterError(List<Widget> p0) {
        IsEnabledMessage(new Object[]{this, p0}, CancellableContinuationKt.ColorUtilsCompanion(), CancellableContinuationKt.ColorUtilsCompanion(), -1825702046, CancellableContinuationKt.ColorUtilsCompanion(), 1825702047, CancellableContinuationKt.ColorUtilsCompanion());
    }

    private static final Unit ColorUtilsCompanion(HomeFragment homeFragment, ScreenState screenState) {
        return (Unit) IsEnabledMessage(new Object[]{homeFragment, screenState}, CancellableContinuationKt.ColorUtilsCompanion(), CancellableContinuationKt.ColorUtilsCompanion(), -1389508098, CancellableContinuationKt.ColorUtilsCompanion(), 1389508098, CancellableContinuationKt.ColorUtilsCompanion());
    }

    private static /* synthetic */ void ColorUtilsCompanion(SimpleBanner simpleBanner, HomeFragment homeFragment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 69;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessage(simpleBanner, homeFragment);
                Callback.onClick_exit();
            } else {
                IsEnabledMessage(simpleBanner, homeFragment);
                Callback.onClick_exit();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final AutomatedWalletViewModel ColorUtils() {
        return (AutomatedWalletViewModel) IsEnabledMessage(new Object[]{this}, CancellableContinuationKt.ColorUtilsCompanion(), CancellableContinuationKt.ColorUtilsCompanion(), 2145580044, CancellableContinuationKt.ColorUtilsCompanion(), -2145580042, CancellableContinuationKt.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessage(HomeFragment homeFragment, ScreenState screenState) {
        return (Unit) IsEnabledMessage(new Object[]{homeFragment, screenState}, CancellableContinuationKt.ColorUtilsCompanion(), CancellableContinuationKt.ColorUtilsCompanion(), -439947853, CancellableContinuationKt.ColorUtilsCompanion(), 439947856, CancellableContinuationKt.ColorUtilsCompanion());
    }

    public static /* synthetic */ void IsEnabledMessage(SimpleBanner simpleBanner, HomeFragment homeFragment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 55;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(simpleBanner, homeFragment, view);
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCodec + 65;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 65 / 0;
        }
    }
}
