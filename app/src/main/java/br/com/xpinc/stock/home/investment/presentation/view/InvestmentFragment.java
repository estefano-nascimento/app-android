package br.com.xpinc.stock.home.investment.presentation.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.FragmentManagerExtensionsKt;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.stock.R;
import br.com.xpinc.stock.analysis.assetlist.presentation.view.StockAssetsListFragment;
import br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.AssetsListState;
import br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.StockAssetsListViewModel;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.StockAnalysisWatchlistCreateActivity;
import br.com.xpinc.stock.analysis.watchlist.presentation.StockAnalysisWatchlistActivity;
import br.com.xpinc.stock.commons.navigation.flutter.StocksFlutterRoutes;
import br.com.xpinc.stock.home.investment.databinding.InvestmentFragmentBinding;
import br.com.xpinc.stock.home.investment.domain.model.AssetList;
import br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentFilterAdapter;
import br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionOption;
import br.com.xpinc.stock.home.investment.presentation.view.adapter.OnInvestmentFilterListener;
import br.com.xpinc.stock.home.investment.presentation.view.adapter.OnWatchlistFilterListener;
import br.com.xpinc.stock.home.investment.presentation.viewmodel.InvestmentBlockState;
import br.com.xpinc.stock.home.investment.presentation.viewmodel.InvestmentViewModel;
import br.com.xpinc.stock.searchasset.presentation.SearchAssetActivity;
import com.dynatrace.android.callback.Callback;
import com.google.android.play.core.integrity.f;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import com.xpinc.soma.bottomnavigation.SomaBottomSheetDialog;
import com.xpinc.soma.utils.ViewExtentionKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 82\u00020\u00012\u00020\u00022\u00020\u0003:\u00018B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0005J!\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00192\b\u0010\t\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u0017\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u0017\u0010\u001dJ%\u0010\u001c\u001a\u00020\u000f2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\t\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010 J\u0017\u0010!\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u001aH\u0002¢\u0006\u0004\b!\u0010\u001dJ\u000f\u0010\"\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010#\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010$\u001a\u00020\u000fH\u0002¢\u0006\u0004\b$\u0010\u0005R\u0016\u0010!\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010&R\u001b\u0010\u001c\u001a\u00020'8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b!\u0010*R\u001b\u0010-\u001a\u00020+8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010)\u001a\u0004\b\u001c\u0010,R\u001b\u0010\u0017\u001a\u00020.8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b(\u00100R\"\u00102\u001a\u0002018\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107"}, d2 = {"Lbr/com/xpinc/stock/home/investment/presentation/view/InvestmentFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "Lbr/com/xpinc/stock/home/investment/presentation/view/adapter/OnInvestmentFilterListener;", "Lbr/com/xpinc/stock/home/investment/presentation/view/adapter/OnWatchlistFilterListener;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "Landroid/content/Intent;", "onActivityResult", "(IILandroid/content/Intent;)V", "Messages_gKt", "IsEnabledMessage", "ToggleMessageCompanion", "Lbr/com/xpinc/stock/home/investment/domain/model/InvestmentLists;", "", "(Lbr/com/xpinc/stock/home/investment/domain/model/InvestmentLists;Ljava/lang/String;)V", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "", "Lbr/com/xpinc/stock/home/investment/domain/model/AssetList;", "(Ljava/util/List;Ljava/lang/String;)V", "IsEnabledMessageCompanion", "WakelockPlusApi", "ToggleMessage", "WakelockPlusApiCompanion", "Lbr/com/xpinc/stock/home/investment/databinding/InvestmentFragmentBinding;", "Lbr/com/xpinc/stock/home/investment/databinding/InvestmentFragmentBinding;", "Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentViewModel;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentViewModel;", "Lbr/com/xpinc/stock/analysis/assetlist/presentation/viewmodel/StockAssetsListViewModel;", "()Lbr/com/xpinc/stock/analysis/assetlist/presentation/viewmodel/StockAssetsListViewModel;", "FlutterError", "Lbr/com/xpinc/stock/home/investment/presentation/view/adapter/InvestmentFilterAdapter;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/stock/home/investment/presentation/view/adapter/InvestmentFilterAdapter;", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "flutterCrossingManager", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "getFlutterCrossingManager", "()Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "setFlutterCrossingManager", "(Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentFragment extends BaseMvvmFragment implements OnInvestmentFilterListener, OnWatchlistFilterListener {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FragmentViewModelDelegate ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final FragmentViewModelDelegate FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$$ExternalSyntheticLambda5
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 47;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            InvestmentFilterAdapter investmentFilterAdapterFlutterError = InvestmentFragment.FlutterError(this.IsEnabledMessage);
            int i4 = FlutterError + 57;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return investmentFilterAdapterFlutterError;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private InvestmentFragmentBinding IsEnabledMessageCompanion;

    @Inject
    public FlutterCrossingManager flutterCrossingManager;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessageCompanion = {Reflection.property1(new PropertyReference1Impl(InvestmentFragment.class, "viewModel", "getViewModel()Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(InvestmentFragment.class, "assetsListViewModel", "getAssetsListViewModel()Lbr/com/xpinc/stock/analysis/assetlist/presentation/viewmodel/StockAssetsListViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = (~(i7 | i6)) | i9 | (~(i8 | i6));
        int i11 = ~i6;
        int i12 = (~(i11 | i8 | i)) | (~(i7 | i11 | i5));
        int i13 = i + i5 + i3 + ((-195996979) * i4) + ((-904719387) * i2);
        int i14 = i13 * i13;
        int i15 = (i * 1886715248) + 940376064 + (1886715248 * i5) + (i10 * (-42925423)) + (i9 * (-42925423)) + ((-42925423) * i12) + (1843789824 * i3) + ((-1389494272) * i4) + (1623064576 * i2) + (1510801408 * i14);
        int i16 = (i * 1590984816) + 1398186415 + (i5 * 1590984816) + (i10 * 737) + (i9 * 737) + (i12 * 737) + (i3 * 1590985553) + (i4 * (-1025631779)) + (i2 * 1121679989) + (i14 * 622657536);
        switch (i15 + (i16 * i16 * (-1928134656))) {
            case 1:
                return ColorUtilsCompanion(objArr);
            case 2:
                return IsEnabledMessageCompanion(objArr);
            case 3:
                return FlutterError(objArr);
            case 4:
                return ColorUtils(objArr);
            case 5:
                return WakelockPlusApi(objArr);
            case 6:
                return Messages_gKt(objArr);
            case 7:
                return WakelockPlusApiCompanion(objArr);
            default:
                return IsEnabledMessage(objArr);
        }
    }

    public InvestmentFragment() {
        final InvestmentFragment investmentFragment = this;
        InvestmentFragment investmentFragment2 = investmentFragment;
        this.ColorUtilsCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(InvestmentViewModel.class), investmentFragment2, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtils + 35;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    return investmentFragment.getFactory();
                }
                investmentFragment.getFactory();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 109;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i4 = ColorUtils + 59;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return daggerViewModelFactoryColorUtilsCompanion;
                }
                throw null;
            }
        });
        this.FlutterError = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(StockAssetsListViewModel.class), investmentFragment2, new InvestmentFragment$special$$inlined$appViewModel$2(investmentFragment));
    }

    static {
        int i = Messages_gKt + 99;
        ToggleMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        InvestmentFragment investmentFragment = (InvestmentFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 77;
        WakelockPlusApiCompanion = i2 % 128;
        InvestmentViewModel investmentViewModel = (InvestmentViewModel) (i2 % 2 != 0 ? investmentFragment.ColorUtilsCompanion.FlutterError(investmentFragment, IsEnabledMessageCompanion[1]) : investmentFragment.ColorUtilsCompanion.FlutterError(investmentFragment, IsEnabledMessageCompanion[0]));
        int i3 = WakelockPlusApi + 97;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return investmentViewModel;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        InvestmentFragment investmentFragment = (InvestmentFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        WakelockPlusApiCompanion = i2 % 128;
        return (StockAssetsListViewModel) (i2 % 2 != 0 ? investmentFragment.FlutterError.FlutterError(investmentFragment, IsEnabledMessageCompanion[0]) : investmentFragment.FlutterError.FlutterError(investmentFragment, IsEnabledMessageCompanion[1]));
    }

    private final InvestmentFilterAdapter ColorUtils() {
        InvestmentFilterAdapter investmentFilterAdapter;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            investmentFilterAdapter = (InvestmentFilterAdapter) this.IsEnabledMessage.getValue();
            int i3 = 49 / 0;
        } else {
            investmentFilterAdapter = (InvestmentFilterAdapter) this.IsEnabledMessage.getValue();
        }
        int i4 = WakelockPlusApi + 41;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return investmentFilterAdapter;
        }
        throw null;
    }

    private static final InvestmentFilterAdapter ColorUtils(InvestmentFragment investmentFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentFragment, "");
        InvestmentFilterAdapter investmentFilterAdapter = new InvestmentFilterAdapter(investmentFragment, investmentFragment);
        int i2 = WakelockPlusApiCompanion + 45;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return investmentFilterAdapter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final FlutterCrossingManager getFlutterCrossingManager() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterCrossingManager flutterCrossingManager = this.flutterCrossingManager;
        if (flutterCrossingManager != null) {
            return flutterCrossingManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = WakelockPlusApi + 21;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final void WakelockPlusApiCompanion(InvestmentFragment investmentFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 13;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentFragment, "");
        ((InvestmentViewModel) ColorUtilsCompanion(new Object[]{investmentFragment}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils())).WakelockPlusApi();
        investmentFragment.WakelockPlusApi();
        int i4 = WakelockPlusApiCompanion + 65;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        String str = "";
        InvestmentFragment investmentFragment = (InvestmentFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentFragment, "");
        InvestmentViewModel investmentViewModel = (InvestmentViewModel) ColorUtilsCompanion(new Object[]{investmentFragment}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils());
        String strIsEnabledMessage = ((InvestmentViewModel) ColorUtilsCompanion(new Object[]{investmentFragment}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils())).IsEnabledMessage();
        if (strIsEnabledMessage == null) {
            int i4 = WakelockPlusApi + 89;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            str = strIsEnabledMessage;
        }
        investmentViewModel.ColorUtilsCompanion(str);
        investmentFragment.WakelockPlusApiCompanion();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtils(java.lang.Object[] r7) {
        /*
            r0 = 0
            r1 = r7[r0]
            br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment r1 = (br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment) r1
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
            int r7 = br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment.WakelockPlusApiCompanion
            int r7 = r7 + 125
            int r5 = r7 % 128
            br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment.WakelockPlusApi = r5
            int r7 = r7 % r3
            r5 = 0
            java.lang.String r6 = ""
            if (r7 != 0) goto L38
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r6)
            br.com.xpinc.stock.home.investment.databinding.InvestmentFragmentBinding r7 = br.com.xpinc.stock.home.investment.databinding.InvestmentFragmentBinding.IsEnabledMessageCompanion(r2, r4)
            r1.IsEnabledMessageCompanion = r7
            r1.Messages_gKt()
            br.com.xpinc.stock.home.investment.databinding.InvestmentFragmentBinding r7 = r1.IsEnabledMessageCompanion
            r2 = 58
            int r2 = r2 / r0
            if (r7 != 0) goto L4c
            goto L48
        L38:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r6)
            br.com.xpinc.stock.home.investment.databinding.InvestmentFragmentBinding r7 = br.com.xpinc.stock.home.investment.databinding.InvestmentFragmentBinding.IsEnabledMessageCompanion(r2, r4)
            r1.IsEnabledMessageCompanion = r7
            r1.Messages_gKt()
            br.com.xpinc.stock.home.investment.databinding.InvestmentFragmentBinding r7 = r1.IsEnabledMessageCompanion
            if (r7 != 0) goto L4c
        L48:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r7 = r5
        L4c:
            androidx.constraintlayout.widget.ConstraintLayout r7 = r7.IsEnabledMessageCompanion
            br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$$ExternalSyntheticLambda3 r0 = new br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$$ExternalSyntheticLambda3
            r0.<init>()
            r7.setOnClickListener(r0)
            br.com.xpinc.stock.home.investment.databinding.InvestmentFragmentBinding r7 = r1.IsEnabledMessageCompanion
            if (r7 != 0) goto L67
            int r7 = br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment.WakelockPlusApi
            int r7 = r7 + 65
            int r0 = r7 % 128
            br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment.WakelockPlusApiCompanion = r0
            int r7 = r7 % r3
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r7 = r5
        L67:
            com.xpinc.soma.typography.LinkText r7 = r7.WakelockPlusApi
            br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$$ExternalSyntheticLambda4 r0 = new br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$$ExternalSyntheticLambda4
            r0.<init>()
            r7.setOnClickListener(r0)
            br.com.xpinc.stock.home.investment.databinding.InvestmentFragmentBinding r7 = r1.IsEnabledMessageCompanion
            if (r7 != 0) goto L79
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            goto L7a
        L79:
            r5 = r7
        L7a:
            androidx.constraintlayout.widget.ConstraintLayout r7 = r5.ColorUtils()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r6)
            android.view.View r7 = (android.view.View) r7
            int r0 = br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment.WakelockPlusApiCompanion
            int r0 = r0 + 111
            int r1 = r0 % 128
            br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment.WakelockPlusApi = r1
            int r0 = r0 % r3
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment.ColorUtils(java.lang.Object[]):java.lang.Object");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 33;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "");
        InvestmentFragmentBinding investmentFragmentBinding = this.IsEnabledMessageCompanion;
        if (investmentFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApi + 83;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 3 % 3;
            }
            investmentFragmentBinding = null;
        }
        int id = investmentFragmentBinding.IsEnabledMessage.getId();
        StockAssetsListFragment.Companion companion = StockAssetsListFragment.INSTANCE;
        FragmentManagerExtensionsKt.ColorUtilsCompanion(childFragmentManager, id, StockAssetsListFragment.Companion.FlutterError(), Reflection.getOrCreateKotlinClass(StockAssetsListFragment.class).getSimpleName());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int p0, int p1, Intent p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 49;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            super.onActivityResult(p0, p1, p2);
            if (p1 == -1) {
                InvestmentViewModel.ColorUtils(f.FlutterError(), new Object[]{(InvestmentViewModel) ColorUtilsCompanion(new Object[]{this}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils())}, f.FlutterError(), f.FlutterError(), -611935591, 611935594, f.FlutterError());
                int i3 = WakelockPlusApiCompanion + 43;
                WakelockPlusApi = i3 % 128;
                int i4 = i3 % 2;
                return;
            }
            return;
        }
        super.onActivityResult(p0, p1, p2);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessage(br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment r11, br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.AssetsListState r12) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment.IsEnabledMessage(br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment, br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.AssetsListState):kotlin.Unit");
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        ((StockAssetsListViewModel) ColorUtilsCompanion(new Object[]{this}, -1737121892, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1737121897, R.drawable.ColorUtils())).ColorUtilsCompanion().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 13;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return (Unit) InvestmentFragment.ColorUtilsCompanion(new Object[]{this.FlutterError, (AssetsListState) obj}, -584757655, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 584757657, R.drawable.ColorUtils());
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        ((InvestmentViewModel) ColorUtilsCompanion(new Object[]{this}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils())).ColorUtils().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 47;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = InvestmentFragment.ColorUtilsCompanion(this.ColorUtilsCompanion, (InvestmentBlockState) obj);
                int i5 = ColorUtils + 23;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        }));
        int i2 = WakelockPlusApi + 37;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtils(final InvestmentFragment investmentFragment, InvestmentBlockState investmentBlockState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentFragment, "");
        InvestmentFragmentBinding investmentFragmentBinding = null;
        if (Intrinsics.areEqual(investmentBlockState, InvestmentBlockState.Loading.INSTANCE)) {
            InvestmentFragmentBinding investmentFragmentBinding2 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding2 == null) {
                int i2 = WakelockPlusApiCompanion + 91;
                WakelockPlusApi = i2 % 128;
                if (i2 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding2 = null;
            }
            FrameLayout frameLayoutIsEnabledMessageCompanion = investmentFragmentBinding2.ToggleMessageCompanion.IsEnabledMessageCompanion();
            Intrinsics.checkNotNullExpressionValue(frameLayoutIsEnabledMessageCompanion, "");
            ViewExtentionKt.FlutterError(frameLayoutIsEnabledMessageCompanion);
            InvestmentFragmentBinding investmentFragmentBinding3 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding3 = null;
            }
            investmentFragmentBinding3.ToggleMessageCompanion.IsEnabledMessage.IsEnabledMessage();
            InvestmentFragmentBinding investmentFragmentBinding4 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding4 = null;
            }
            LinearLayoutCompat linearLayoutCompat = investmentFragmentBinding4.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(linearLayoutCompat, "");
            ViewExtentionKt.IsEnabledMessageCompanion(linearLayoutCompat);
            InvestmentFragmentBinding investmentFragmentBinding5 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                investmentFragmentBinding = investmentFragmentBinding5;
            }
            SomaXpFeedbackMessageView somaXpFeedbackMessageView = investmentFragmentBinding.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaXpFeedbackMessageView, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaXpFeedbackMessageView);
            InvestmentViewModel.ColorUtils(f.FlutterError(), new Object[]{(InvestmentViewModel) ColorUtilsCompanion(new Object[]{investmentFragment}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils())}, f.FlutterError(), f.FlutterError(), 1417166406, -1417166399, f.FlutterError());
        } else if (Intrinsics.areEqual(investmentBlockState, InvestmentBlockState.AssetsLoading.INSTANCE)) {
            investmentFragment.IsEnabledMessage();
            InvestmentFragmentBinding investmentFragmentBinding6 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding6 = null;
            }
            LinearLayoutCompat linearLayoutCompat2 = investmentFragmentBinding6.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(linearLayoutCompat2, "");
            ViewExtentionKt.FlutterError(linearLayoutCompat2);
            InvestmentFragmentBinding investmentFragmentBinding7 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding7 = null;
            }
            FrameLayout frameLayout = investmentFragmentBinding7.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            ViewExtentionKt.FlutterError(frameLayout);
            InvestmentFragmentBinding investmentFragmentBinding8 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding8 = null;
            }
            SomaXpFeedbackMessageView somaXpFeedbackMessageView2 = investmentFragmentBinding8.FlutterError;
            Intrinsics.checkNotNullExpressionValue(somaXpFeedbackMessageView2, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaXpFeedbackMessageView2);
            InvestmentFragmentBinding investmentFragmentBinding9 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                investmentFragmentBinding = investmentFragmentBinding9;
            }
            SomaXpFeedbackMessageView somaXpFeedbackMessageView3 = investmentFragmentBinding.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaXpFeedbackMessageView3, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaXpFeedbackMessageView3);
            ((StockAssetsListViewModel) ColorUtilsCompanion(new Object[]{investmentFragment}, -1737121892, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1737121897, R.drawable.ColorUtils())).IsEnabledMessage();
            InvestmentViewModel.ColorUtils(f.FlutterError(), new Object[]{(InvestmentViewModel) ColorUtilsCompanion(new Object[]{investmentFragment}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils())}, f.FlutterError(), f.FlutterError(), 1417166406, -1417166399, f.FlutterError());
        } else if (!(!(investmentBlockState instanceof InvestmentBlockState.Success))) {
            int i3 = WakelockPlusApiCompanion + 7;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            investmentFragment.IsEnabledMessage();
            InvestmentFragmentBinding investmentFragmentBinding10 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding10 = null;
            }
            LinearLayoutCompat linearLayoutCompat3 = investmentFragmentBinding10.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(linearLayoutCompat3, "");
            ViewExtentionKt.FlutterError(linearLayoutCompat3);
            InvestmentFragmentBinding investmentFragmentBinding11 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding11 = null;
            }
            SomaXpFeedbackMessageView somaXpFeedbackMessageView4 = investmentFragmentBinding11.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaXpFeedbackMessageView4, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaXpFeedbackMessageView4);
            InvestmentFragmentBinding investmentFragmentBinding12 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding12 = null;
            }
            SomaXpFeedbackMessageView somaXpFeedbackMessageView5 = investmentFragmentBinding12.FlutterError;
            Intrinsics.checkNotNullExpressionValue(somaXpFeedbackMessageView5, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaXpFeedbackMessageView5);
            InvestmentFragmentBinding investmentFragmentBinding13 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                investmentFragmentBinding = investmentFragmentBinding13;
            }
            FrameLayout frameLayout2 = investmentFragmentBinding.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(frameLayout2, "");
            ViewExtentionKt.FlutterError(frameLayout2);
            InvestmentBlockState.Success success = (InvestmentBlockState.Success) investmentBlockState;
            investmentFragment.IsEnabledMessage(success.IsEnabledMessageCompanion(), success.IsEnabledMessage());
            ((InvestmentViewModel) ColorUtilsCompanion(new Object[]{investmentFragment}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils())).ToggleMessageCompanion();
        } else if (investmentBlockState instanceof InvestmentBlockState.EmptyWatchlist) {
            investmentFragment.IsEnabledMessage(((InvestmentBlockState.EmptyWatchlist) investmentBlockState).FlutterError(), (String) null);
            investmentFragment.ToggleMessageCompanion();
            ((InvestmentViewModel) ColorUtilsCompanion(new Object[]{investmentFragment}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils())).ToggleMessageCompanion();
        } else if (Intrinsics.areEqual(investmentBlockState, InvestmentBlockState.Empty.INSTANCE)) {
            investmentFragment.IsEnabledMessage();
            InvestmentFragmentBinding investmentFragmentBinding14 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding14 = null;
            }
            LinearLayoutCompat linearLayoutCompat4 = investmentFragmentBinding14.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(linearLayoutCompat4, "");
            ViewExtentionKt.FlutterError(linearLayoutCompat4);
            InvestmentFragmentBinding investmentFragmentBinding15 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding15 = null;
            }
            FrameLayout frameLayout3 = investmentFragmentBinding15.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(frameLayout3, "");
            ViewExtentionKt.FlutterError(frameLayout3);
            InvestmentFragmentBinding investmentFragmentBinding16 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding16 = null;
            }
            SomaXpFeedbackMessageView somaXpFeedbackMessageView6 = investmentFragmentBinding16.FlutterError;
            Intrinsics.checkNotNullExpressionValue(somaXpFeedbackMessageView6, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaXpFeedbackMessageView6);
            InvestmentFragmentBinding investmentFragmentBinding17 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                investmentFragmentBinding = investmentFragmentBinding17;
            }
            SomaXpFeedbackMessageView somaXpFeedbackMessageView7 = investmentFragmentBinding.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaXpFeedbackMessageView7, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaXpFeedbackMessageView7);
            ((StockAssetsListViewModel) ColorUtilsCompanion(new Object[]{investmentFragment}, -1737121892, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1737121897, R.drawable.ColorUtils())).ColorUtilsCompanion(CollectionsKt.emptyList());
            ((InvestmentViewModel) ColorUtilsCompanion(new Object[]{investmentFragment}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils())).ToggleMessageCompanion();
        } else if (Intrinsics.areEqual(investmentBlockState, InvestmentBlockState.Error.INSTANCE)) {
            investmentFragment.IsEnabledMessage();
            InvestmentFragmentBinding investmentFragmentBinding18 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding18 = null;
            }
            LinearLayoutCompat linearLayoutCompat5 = investmentFragmentBinding18.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(linearLayoutCompat5, "");
            ViewExtentionKt.IsEnabledMessageCompanion(linearLayoutCompat5);
            InvestmentFragmentBinding investmentFragmentBinding19 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding19 = null;
            }
            FrameLayout frameLayout4 = investmentFragmentBinding19.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(frameLayout4, "");
            ViewExtentionKt.IsEnabledMessageCompanion(frameLayout4);
            InvestmentFragmentBinding investmentFragmentBinding20 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding20 == null) {
                int i5 = WakelockPlusApiCompanion + 29;
                WakelockPlusApi = i5 % 128;
                if (i5 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding20 = null;
            }
            SomaXpFeedbackMessageView somaXpFeedbackMessageView8 = investmentFragmentBinding20.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaXpFeedbackMessageView8, "");
            ViewExtentionKt.FlutterError(somaXpFeedbackMessageView8);
            InvestmentFragmentBinding investmentFragmentBinding21 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding21 = null;
            }
            investmentFragmentBinding21.ColorUtils.setFeedbackMessageTitle(investmentFragment.getString(br.com.xpinc.stock.home.investment.R.string.WakelockPlusApiCompanion));
            InvestmentFragmentBinding investmentFragmentBinding22 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding22 = null;
            }
            investmentFragmentBinding22.ColorUtils.setFeedbackMessageSubtitle(investmentFragment.getString(br.com.xpinc.stock.home.investment.R.string.ColorUtils));
            InvestmentFragmentBinding investmentFragmentBinding23 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding23 == null) {
                int i6 = WakelockPlusApiCompanion + 17;
                WakelockPlusApi = i6 % 128;
                if (i6 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding23 = null;
            }
            investmentFragmentBinding23.ColorUtils.setFeedbackMessageState(SomaXpFeedbackMessageView.State.WakelockPlusApiCompanion);
            InvestmentFragmentBinding investmentFragmentBinding24 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding24 == null) {
                int i7 = WakelockPlusApi + 19;
                WakelockPlusApiCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                investmentFragmentBinding = investmentFragmentBinding24;
            }
            investmentFragmentBinding.ColorUtils.setFeedbackMessageIconAction(new Function0() { // from class: br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i8 = 2 % 2;
                    int i9 = ColorUtils + 93;
                    FlutterError = i9 % 128;
                    int i10 = i9 % 2;
                    InvestmentFragment investmentFragment2 = this.ColorUtilsCompanion;
                    if (i10 != 0) {
                        return InvestmentFragment.IsEnabledMessageCompanion(investmentFragment2);
                    }
                    InvestmentFragment.IsEnabledMessageCompanion(investmentFragment2);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
            ((InvestmentViewModel) ColorUtilsCompanion(new Object[]{investmentFragment}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils())).ToggleMessage();
        } else {
            if (!Intrinsics.areEqual(investmentBlockState, InvestmentBlockState.AssetsError.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            investmentFragment.IsEnabledMessage();
            InvestmentFragmentBinding investmentFragmentBinding25 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding25 == null) {
                int i8 = WakelockPlusApiCompanion + 33;
                WakelockPlusApi = i8 % 128;
                int i9 = i8 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding25 = null;
            }
            LinearLayoutCompat linearLayoutCompat6 = investmentFragmentBinding25.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(linearLayoutCompat6, "");
            ViewExtentionKt.FlutterError(linearLayoutCompat6);
            InvestmentFragmentBinding investmentFragmentBinding26 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding26 = null;
            }
            FrameLayout frameLayout5 = investmentFragmentBinding26.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(frameLayout5, "");
            ViewExtentionKt.IsEnabledMessageCompanion(frameLayout5);
            InvestmentFragmentBinding investmentFragmentBinding27 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding27 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding27 = null;
            }
            SomaXpFeedbackMessageView somaXpFeedbackMessageView9 = investmentFragmentBinding27.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaXpFeedbackMessageView9, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaXpFeedbackMessageView9);
            InvestmentFragmentBinding investmentFragmentBinding28 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding28 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding28 = null;
            }
            SomaXpFeedbackMessageView somaXpFeedbackMessageView10 = investmentFragmentBinding28.FlutterError;
            Intrinsics.checkNotNullExpressionValue(somaXpFeedbackMessageView10, "");
            ViewExtentionKt.FlutterError(somaXpFeedbackMessageView10);
            InvestmentFragmentBinding investmentFragmentBinding29 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding29 == null) {
                int i10 = WakelockPlusApi + 123;
                WakelockPlusApiCompanion = i10 % 128;
                if (i10 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding29 = null;
            }
            investmentFragmentBinding29.FlutterError.setFeedbackMessageTitle(investmentFragment.getString(br.com.xpinc.stock.home.investment.R.string.WakelockPlusApiCompanion));
            InvestmentFragmentBinding investmentFragmentBinding30 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding30 == null) {
                int i11 = WakelockPlusApi + 11;
                WakelockPlusApiCompanion = i11 % 128;
                if (i11 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i12 = 34 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                }
                investmentFragmentBinding30 = null;
            }
            investmentFragmentBinding30.FlutterError.setFeedbackMessageSubtitle(investmentFragment.getString(br.com.xpinc.stock.home.investment.R.string.ColorUtils));
            InvestmentFragmentBinding investmentFragmentBinding31 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding31 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding31 = null;
            }
            investmentFragmentBinding31.FlutterError.setFeedbackMessageState(SomaXpFeedbackMessageView.State.WakelockPlusApiCompanion);
            InvestmentFragmentBinding investmentFragmentBinding32 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding32 == null) {
                int i13 = WakelockPlusApiCompanion + 85;
                WakelockPlusApi = i13 % 128;
                int i14 = i13 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding32 = null;
            }
            investmentFragmentBinding32.FlutterError.setFeedbackMessageIconAction(new Function0() { // from class: br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$$ExternalSyntheticLambda2
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i15 = 2 % 2;
                    int i16 = FlutterError + 103;
                    ColorUtilsCompanion = i16 % 128;
                    if (i16 % 2 != 0) {
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    Unit unit = (Unit) InvestmentFragment.ColorUtilsCompanion(new Object[]{this.ColorUtils}, 368261911, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -368261905, R.drawable.ColorUtils());
                    int i17 = ColorUtilsCompanion + 53;
                    FlutterError = i17 % 128;
                    if (i17 % 2 == 0) {
                        int i18 = 6 / 0;
                    }
                    return unit;
                }
            });
            InvestmentFragmentBinding investmentFragmentBinding33 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding33 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding33 = null;
            }
            investmentFragmentBinding33.FlutterError.setFeedbackMessageSecondaryActionText(null);
            InvestmentFragmentBinding investmentFragmentBinding34 = investmentFragment.IsEnabledMessageCompanion;
            if (investmentFragmentBinding34 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                investmentFragmentBinding34 = null;
            }
            investmentFragmentBinding34.FlutterError.setSecondaryActionClickListener(null);
            ((InvestmentViewModel) ColorUtilsCompanion(new Object[]{investmentFragment}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils())).ToggleMessage();
        }
        Unit unit = Unit.INSTANCE;
        int i15 = WakelockPlusApiCompanion + 79;
        WakelockPlusApi = i15 % 128;
        if (i15 % 2 == 0) {
            int i16 = 26 / 0;
        }
        return unit;
    }

    private static final Unit Messages_gKt(InvestmentFragment investmentFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 63;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentFragment, "");
        ((InvestmentViewModel) ColorUtilsCompanion(new Object[]{investmentFragment}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils())).Messages_gKt();
        InvestmentViewModel.ColorUtils(f.FlutterError(), new Object[]{(InvestmentViewModel) ColorUtilsCompanion(new Object[]{investmentFragment}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils()), null, 3}, f.FlutterError(), f.FlutterError(), -830465684, 830465684, f.FlutterError());
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 113;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ToggleMessageCompanion(InvestmentFragment investmentFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 33;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(investmentFragment, "");
            InvestmentViewModel.ColorUtils(f.FlutterError(), new Object[]{(InvestmentViewModel) ColorUtilsCompanion(new Object[]{investmentFragment}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils()), null, 2}, f.FlutterError(), f.FlutterError(), -830465684, 830465684, f.FlutterError());
        } else {
            Intrinsics.checkNotNullParameter(investmentFragment, "");
            InvestmentViewModel.ColorUtils(f.FlutterError(), new Object[]{(InvestmentViewModel) ColorUtilsCompanion(new Object[]{investmentFragment}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils()), null, 3}, f.FlutterError(), f.FlutterError(), -830465684, 830465684, f.FlutterError());
        }
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        InvestmentFragmentBinding investmentFragmentBinding = this.IsEnabledMessageCompanion;
        InvestmentFragmentBinding investmentFragmentBinding2 = null;
        if (investmentFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApi + 85;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            investmentFragmentBinding = null;
        }
        FrameLayout frameLayoutIsEnabledMessageCompanion = investmentFragmentBinding.ToggleMessageCompanion.IsEnabledMessageCompanion();
        Intrinsics.checkNotNullExpressionValue(frameLayoutIsEnabledMessageCompanion, "");
        ViewExtentionKt.IsEnabledMessageCompanion(frameLayoutIsEnabledMessageCompanion);
        InvestmentFragmentBinding investmentFragmentBinding3 = this.IsEnabledMessageCompanion;
        if (investmentFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            investmentFragmentBinding2 = investmentFragmentBinding3;
        }
        investmentFragmentBinding2.ToggleMessageCompanion.IsEnabledMessage.IsEnabledMessageCompanion();
    }

    private static final Unit WakelockPlusApi(InvestmentFragment investmentFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentFragment, "");
        investmentFragment.ToggleMessage();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 117;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        IsEnabledMessage();
        InvestmentFragmentBinding investmentFragmentBinding = this.IsEnabledMessageCompanion;
        InvestmentFragmentBinding investmentFragmentBinding2 = null;
        if (investmentFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            investmentFragmentBinding = null;
        }
        FrameLayout frameLayout = investmentFragmentBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        ViewExtentionKt.IsEnabledMessageCompanion(frameLayout);
        InvestmentFragmentBinding investmentFragmentBinding3 = this.IsEnabledMessageCompanion;
        if (investmentFragmentBinding3 == null) {
            int i2 = WakelockPlusApiCompanion + 77;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            investmentFragmentBinding3 = null;
        }
        SomaXpFeedbackMessageView somaXpFeedbackMessageView = investmentFragmentBinding3.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaXpFeedbackMessageView, "");
        ViewExtentionKt.IsEnabledMessageCompanion(somaXpFeedbackMessageView);
        InvestmentFragmentBinding investmentFragmentBinding4 = this.IsEnabledMessageCompanion;
        if (investmentFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            investmentFragmentBinding4 = null;
        }
        SomaXpFeedbackMessageView somaXpFeedbackMessageView2 = investmentFragmentBinding4.FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaXpFeedbackMessageView2, "");
        ViewExtentionKt.FlutterError(somaXpFeedbackMessageView2);
        InvestmentFragmentBinding investmentFragmentBinding5 = this.IsEnabledMessageCompanion;
        if (investmentFragmentBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApi + 71;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            investmentFragmentBinding5 = null;
        }
        LinearLayoutCompat linearLayoutCompat = investmentFragmentBinding5.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(linearLayoutCompat, "");
        ViewExtentionKt.FlutterError(linearLayoutCompat);
        InvestmentFragmentBinding investmentFragmentBinding6 = this.IsEnabledMessageCompanion;
        if (investmentFragmentBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            investmentFragmentBinding6 = null;
        }
        investmentFragmentBinding6.FlutterError.setFeedbackMessageSecondaryActionText(getString(br.com.xpinc.stock.home.investment.R.string.FlutterError));
        InvestmentFragmentBinding investmentFragmentBinding7 = this.IsEnabledMessageCompanion;
        if (investmentFragmentBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            investmentFragmentBinding7 = null;
        }
        investmentFragmentBinding7.FlutterError.setSecondaryActionClickListener(new Function0() { // from class: br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unitColorUtilsCompanion;
                int i6 = 2 % 2;
                int i7 = ColorUtils + 83;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    unitColorUtilsCompanion = InvestmentFragment.ColorUtilsCompanion(this.IsEnabledMessage);
                    int i8 = 25 / 0;
                } else {
                    unitColorUtilsCompanion = InvestmentFragment.ColorUtilsCompanion(this.IsEnabledMessage);
                }
                int i9 = ColorUtils + 105;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    int i10 = 70 / 0;
                }
                return unitColorUtilsCompanion;
            }
        });
        InvestmentFragmentBinding investmentFragmentBinding8 = this.IsEnabledMessageCompanion;
        if (investmentFragmentBinding8 == null) {
            int i6 = WakelockPlusApi + 33;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            investmentFragmentBinding8 = null;
        }
        investmentFragmentBinding8.FlutterError.setFeedbackMessageTitle(getString(br.com.xpinc.stock.home.investment.R.string.ColorUtilsCompanion));
        InvestmentFragmentBinding investmentFragmentBinding9 = this.IsEnabledMessageCompanion;
        if (investmentFragmentBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            investmentFragmentBinding9 = null;
        }
        investmentFragmentBinding9.FlutterError.setFeedbackMessageSubtitle(getString(br.com.xpinc.stock.home.investment.R.string.IsEnabledMessage));
        InvestmentFragmentBinding investmentFragmentBinding10 = this.IsEnabledMessageCompanion;
        if (investmentFragmentBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            investmentFragmentBinding2 = investmentFragmentBinding10;
        }
        investmentFragmentBinding2.FlutterError.setFeedbackMessageState(SomaXpFeedbackMessageView.State.IsEnabledMessage);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041 A[PHI: r1
      0x0041: PHI (r1v11 br.com.xpinc.stock.home.investment.databinding.InvestmentFragmentBinding) = 
      (r1v9 br.com.xpinc.stock.home.investment.databinding.InvestmentFragmentBinding)
      (r1v12 br.com.xpinc.stock.home.investment.databinding.InvestmentFragmentBinding)
     binds: [B:17:0x003b, B:14:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage(br.com.xpinc.stock.home.investment.domain.model.InvestmentLists r13, java.lang.String r14) {
        /*
            r12 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.stock.home.investment.databinding.InvestmentFragmentBinding r1 = r12.IsEnabledMessageCompanion
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L1e
            int r1 = br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment.WakelockPlusApiCompanion
            int r1 = r1 + 89
            int r4 = r1 % 128
            br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment.WakelockPlusApi = r4
            int r1 = r1 % r0
            if (r1 == 0) goto L1a
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r1 = r2
            goto L1e
        L1a:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            throw r2
        L1e:
            androidx.recyclerview.widget.RecyclerView r1 = r1.Messages_gKt
            androidx.recyclerview.widget.RecyclerView$Adapter r1 = r1.getAdapter()
            r4 = 0
            if (r1 != 0) goto L4d
            int r1 = br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment.WakelockPlusApiCompanion
            int r1 = r1 + 121
            int r5 = r1 % 128
            br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment.WakelockPlusApi = r5
            int r1 = r1 % r0
            if (r1 != 0) goto L39
            br.com.xpinc.stock.home.investment.databinding.InvestmentFragmentBinding r1 = r12.IsEnabledMessageCompanion
            r5 = 5
            int r5 = r5 / r4
            if (r1 != 0) goto L41
            goto L3d
        L39:
            br.com.xpinc.stock.home.investment.databinding.InvestmentFragmentBinding r1 = r12.IsEnabledMessageCompanion
            if (r1 != 0) goto L41
        L3d:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            goto L42
        L41:
            r2 = r1
        L42:
            androidx.recyclerview.widget.RecyclerView r1 = r2.Messages_gKt
            br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentFilterAdapter r2 = r12.ColorUtils()
            androidx.recyclerview.widget.RecyclerView$Adapter r2 = (androidx.recyclerview.widget.RecyclerView.Adapter) r2
            r1.setAdapter(r2)
        L4d:
            br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentFilterAdapter r1 = r12.ColorUtils()
            r1.IsEnabledMessageCompanion(r13, r14)
            r14 = 1
            java.lang.Object[] r5 = new java.lang.Object[r14]
            r5[r4] = r12
            int r11 = br.com.xpinc.stock.R.drawable.ColorUtils()
            int r8 = br.com.xpinc.stock.R.drawable.ColorUtils()
            int r9 = br.com.xpinc.stock.R.drawable.ColorUtils()
            int r7 = br.com.xpinc.stock.R.drawable.ColorUtils()
            r6 = -1737121892(0xffffffff98759f9c, float:-3.174609E-24)
            r10 = 1737121897(0x678a6069, float:1.30693E24)
            java.lang.Object r14 = ColorUtilsCompanion(r5, r6, r7, r8, r9, r10, r11)
            br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.StockAssetsListViewModel r14 = (br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.StockAssetsListViewModel) r14
            java.util.List r13 = r13.firstFiveStockAssetItemVO()
            r14.ColorUtilsCompanion(r13)
            br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentFilterAdapter r13 = r12.ColorUtils()
            r13.ColorUtilsCompanion()
            int r13 = br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment.WakelockPlusApiCompanion
            int r13 = r13 + 75
            int r14 = r13 % 128
            br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment.WakelockPlusApi = r14
            int r13 = r13 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment.IsEnabledMessage(br.com.xpinc.stock.home.investment.domain.model.InvestmentLists, java.lang.String):void");
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        InvestmentFragment investmentFragment = (InvestmentFragment) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 41;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        ((StockAssetsListViewModel) ColorUtilsCompanion(new Object[]{investmentFragment}, -1737121892, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1737121897, R.drawable.ColorUtils())).IsEnabledMessageCompanion(str);
        ((InvestmentViewModel) ColorUtilsCompanion(new Object[]{investmentFragment}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils())).FlutterError(str);
        InvestmentViewModel.ColorUtils(f.FlutterError(), new Object[]{(InvestmentViewModel) ColorUtilsCompanion(new Object[]{investmentFragment}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils()), str, 2}, f.FlutterError(), f.FlutterError(), -830465684, 830465684, f.FlutterError());
        int i4 = WakelockPlusApiCompanion + 25;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // br.com.xpinc.stock.home.investment.presentation.view.adapter.OnInvestmentFilterListener
    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 61;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ((StockAssetsListViewModel) ColorUtilsCompanion(new Object[]{this}, -1737121892, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1737121897, R.drawable.ColorUtils())).IsEnabledMessageCompanion(p0);
        ((InvestmentViewModel) ColorUtilsCompanion(new Object[]{this}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils())).FlutterError(p0);
        ((InvestmentViewModel) ColorUtilsCompanion(new Object[]{this}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils())).IsEnabledMessage(p0, true);
        int i4 = WakelockPlusApi + 39;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(InvestmentFragment investmentFragment, SomaBottomSheetDialog somaBottomSheetDialog) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 101;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentFragment, "");
        Intrinsics.checkNotNullParameter(somaBottomSheetDialog, "");
        investmentFragment.ToggleMessage();
        somaBottomSheetDialog.dismiss();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 13;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
        return unit;
    }

    @Override // br.com.xpinc.stock.home.investment.presentation.view.adapter.OnWatchlistFilterListener
    public final void ColorUtilsCompanion(List<AssetList> p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        InvestmentWatchlistSelection investmentWatchlistSelection = new InvestmentWatchlistSelection(requireBaseActivity(), null, 2, 0 == true ? 1 : 0);
        List<AssetList> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        int i2 = WakelockPlusApi + 45;
        while (true) {
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (!it.hasNext()) {
                investmentWatchlistSelection.setValues(p1, arrayList);
                SomaBottomSheetDialog.Builder builder = new SomaBottomSheetDialog.Builder();
                String string = requireBaseActivity().getString(br.com.xpinc.stock.home.investment.R.string.WakelockPlusApi);
                Intrinsics.checkNotNullExpressionValue(string, "");
                Intrinsics.checkNotNullParameter(string, "");
                builder.IsEnabledMessage = string;
                InvestmentWatchlistSelection investmentWatchlistSelection2 = investmentWatchlistSelection;
                Intrinsics.checkNotNullParameter(investmentWatchlistSelection2, "");
                builder.FlutterError = investmentWatchlistSelection2;
                final SomaBottomSheetDialog somaBottomSheetDialogColorUtils = builder.ColorUtils(requireBaseActivity());
                somaBottomSheetDialogColorUtils.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$$ExternalSyntheticLambda8
                    private static int ColorUtils = 1;
                    private static int ColorUtilsCompanion;

                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        int i4 = 2 % 2;
                        int i5 = ColorUtilsCompanion + 45;
                        ColorUtils = i5 % 128;
                        int i6 = i5 % 2;
                        InvestmentFragment.FlutterError();
                        if (i6 == 0) {
                            Object obj = null;
                            obj.hashCode();
                            throw null;
                        }
                        int i7 = ColorUtils + 101;
                        ColorUtilsCompanion = i7 % 128;
                        if (i7 % 2 != 0) {
                            int i8 = 45 / 0;
                        }
                    }
                });
                somaBottomSheetDialogColorUtils.show();
                investmentWatchlistSelection.setOnCreateWatchlistSelected(new Function0() { // from class: br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$$ExternalSyntheticLambda9
                    private static int IsEnabledMessage = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i4 = 2 % 2;
                        int i5 = IsEnabledMessageCompanion + 3;
                        IsEnabledMessage = i5 % 128;
                        int i6 = i5 % 2;
                        Unit unitColorUtilsCompanion = InvestmentFragment.ColorUtilsCompanion(this.FlutterError, somaBottomSheetDialogColorUtils);
                        int i7 = IsEnabledMessage + 87;
                        IsEnabledMessageCompanion = i7 % 128;
                        int i8 = i7 % 2;
                        return unitColorUtilsCompanion;
                    }
                });
                investmentWatchlistSelection.setOnWatchlistSelected(new Function1() { // from class: br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$$ExternalSyntheticLambda10
                    private static int ColorUtils = 1;
                    private static int IsEnabledMessageCompanion;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i4 = 2 % 2;
                        int i5 = ColorUtils + 119;
                        IsEnabledMessageCompanion = i5 % 128;
                        int i6 = i5 % 2;
                        Unit unitIsEnabledMessage = InvestmentFragment.IsEnabledMessage(this.FlutterError, somaBottomSheetDialogColorUtils, (String) obj);
                        int i7 = ColorUtils + 51;
                        IsEnabledMessageCompanion = i7 % 128;
                        if (i7 % 2 == 0) {
                            return unitIsEnabledMessage;
                        }
                        throw null;
                    }
                });
                return;
            }
            AssetList assetList = (AssetList) it.next();
            arrayList.add(new InvestmentWatchlistSelectionOption(assetList.getId(), assetList.getTitle(), null, 4, null));
            i2 = WakelockPlusApi + 111;
        }
    }

    private static final Unit IsEnabledMessageCompanion(InvestmentFragment investmentFragment, SomaBottomSheetDialog somaBottomSheetDialog, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(investmentFragment, "");
            Intrinsics.checkNotNullParameter(somaBottomSheetDialog, "");
            Intrinsics.checkNotNullParameter(str, "");
            investmentFragment.IsEnabledMessageCompanion(str);
            somaBottomSheetDialog.dismiss();
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(investmentFragment, "");
        Intrinsics.checkNotNullParameter(somaBottomSheetDialog, "");
        Intrinsics.checkNotNullParameter(str, "");
        investmentFragment.IsEnabledMessageCompanion(str);
        somaBottomSheetDialog.dismiss();
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanion + 17;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 23;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object[] objArr = {ColorUtils(), p0};
        InvestmentFilterAdapter.FlutterError(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1599491258, 1599491259, objArr, RxAppBarLayout.ColorUtilsCompanion());
        ((StockAssetsListViewModel) ColorUtilsCompanion(new Object[]{this}, -1737121892, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1737121897, R.drawable.ColorUtils())).IsEnabledMessageCompanion(p0);
        ((InvestmentViewModel) ColorUtilsCompanion(new Object[]{this}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils())).FlutterError(p0);
        ((InvestmentViewModel) ColorUtilsCompanion(new Object[]{this}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils())).IsEnabledMessage(p0, true);
        int i4 = WakelockPlusApiCompanion + 63;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 72 / 0;
        }
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        StockAssetsListViewModel.ColorUtilsCompanion(new Object[]{(StockAssetsListViewModel) ColorUtilsCompanion(new Object[]{this}, -1737121892, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1737121897, R.drawable.ColorUtils())}, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), -1332555025, R.animator.FlutterError(), 1332555029);
        if (!((InvestmentViewModel) ColorUtilsCompanion(new Object[]{this}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils())).ColorUtilsCompanion()) {
            SearchAssetActivity.Companion companion_ = SearchAssetActivity.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
            startActivity(SearchAssetActivity.Companion.IsEnabledMessage(fragmentActivityRequireActivity));
            return;
        }
        int i2 = WakelockPlusApi + 121;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterCrossingManager flutterCrossingManager = getFlutterCrossingManager();
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "");
            FlutterCrossingManager.DefaultImpls.crossToFlutter$default(flutterCrossingManager, fragmentActivityRequireActivity2, StocksFlutterRoutes.StocksSearchAssetToDetail.INSTANCE.IsEnabledMessageCompanion(), true, 5, null);
        } else {
            FlutterCrossingManager flutterCrossingManager2 = getFlutterCrossingManager();
            FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "");
            FlutterCrossingManager.DefaultImpls.crossToFlutter$default(flutterCrossingManager2, fragmentActivityRequireActivity3, StocksFlutterRoutes.StocksSearchAssetToDetail.INSTANCE.IsEnabledMessageCompanion(), false, 4, null);
        }
        int i3 = WakelockPlusApiCompanion + 59;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void ToggleMessage() {
        Intent intentColorUtils;
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 65;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            StockAssetsListViewModel.ColorUtilsCompanion(new Object[]{(StockAssetsListViewModel) ColorUtilsCompanion(new Object[]{this}, -1737121892, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1737121897, R.drawable.ColorUtils())}, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), -1332555025, R.animator.FlutterError(), 1332555029);
            StockAnalysisWatchlistCreateActivity.Companion companion = StockAnalysisWatchlistCreateActivity.FlutterError;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
            intentColorUtils = StockAnalysisWatchlistCreateActivity.Companion.ColorUtils(fragmentActivityRequireActivity);
            i = 55;
        } else {
            StockAssetsListViewModel.ColorUtilsCompanion(new Object[]{(StockAssetsListViewModel) ColorUtilsCompanion(new Object[]{this}, -1737121892, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1737121897, R.drawable.ColorUtils())}, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), -1332555025, R.animator.FlutterError(), 1332555029);
            StockAnalysisWatchlistCreateActivity.Companion companion2 = StockAnalysisWatchlistCreateActivity.FlutterError;
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "");
            intentColorUtils = StockAnalysisWatchlistCreateActivity.Companion.ColorUtils(fragmentActivityRequireActivity2);
            i = 103;
        }
        startActivityForResult(intentColorUtils, i);
        int i4 = WakelockPlusApiCompanion + 41;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void WakelockPlusApiCompanion() {
        Intent intentColorUtilsCompanion;
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 81;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            StockAssetsListViewModel.ColorUtilsCompanion(new Object[]{(StockAssetsListViewModel) ColorUtilsCompanion(new Object[]{this}, -1737121892, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1737121897, R.drawable.ColorUtils())}, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), -1332555025, R.animator.FlutterError(), 1332555029);
            StockAnalysisWatchlistActivity.Companion companion = StockAnalysisWatchlistActivity.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
            intentColorUtilsCompanion = StockAnalysisWatchlistActivity.Companion.ColorUtilsCompanion(fragmentActivityRequireActivity, ((InvestmentViewModel) ColorUtilsCompanion(new Object[]{this}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils())).IsEnabledMessage());
            i = 102;
        } else {
            StockAssetsListViewModel.ColorUtilsCompanion(new Object[]{(StockAssetsListViewModel) ColorUtilsCompanion(new Object[]{this}, -1737121892, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1737121897, R.drawable.ColorUtils())}, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), -1332555025, R.animator.FlutterError(), 1332555029);
            StockAnalysisWatchlistActivity.Companion companion2 = StockAnalysisWatchlistActivity.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "");
            intentColorUtilsCompanion = StockAnalysisWatchlistActivity.Companion.ColorUtilsCompanion(fragmentActivityRequireActivity2, ((InvestmentViewModel) ColorUtilsCompanion(new Object[]{this}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils())).IsEnabledMessage());
            i = 105;
        }
        startActivityForResult(intentColorUtilsCompanion, i);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/home/investment/presentation/view/InvestmentFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/home/investment/presentation/view/InvestmentFragment;", "FlutterError", "()Lbr/com/xpinc/stock/home/investment/presentation/view/InvestmentFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @JvmStatic
        public static InvestmentFragment FlutterError() {
            int i = 2 % 2;
            InvestmentFragment investmentFragment = new InvestmentFragment();
            int i2 = ColorUtilsCompanion + 105;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 40 / 0;
            }
            return investmentFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        InvestmentFragment investmentFragment = (InvestmentFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 23;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(investmentFragment);
        int i4 = WakelockPlusApi + 93;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitToggleMessageCompanion;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        InvestmentFragment investmentFragment = (InvestmentFragment) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 37;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                WakelockPlusApiCompanion(investmentFragment);
                return null;
            }
            WakelockPlusApiCompanion(investmentFragment);
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        InvestmentFragment investmentFragment = (InvestmentFragment) objArr[0];
        AssetsListState assetsListState = (AssetsListState) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessage(investmentFragment, assetsListState);
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(investmentFragment, assetsListState);
        int i3 = WakelockPlusApiCompanion + 79;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    public final void setFlutterCrossingManager(FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(flutterCrossingManager, "");
        this.flutterCrossingManager = flutterCrossingManager;
        if (i3 != 0) {
            int i4 = 92 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 55;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 59 / 0;
        }
    }

    @Override // br.com.xpinc.stock.home.investment.presentation.view.adapter.OnInvestmentFilterListener
    public final void ColorUtilsCompanion(String p0) {
        ColorUtilsCompanion(new Object[]{this, p0}, -1630256450, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1630256451, R.drawable.ColorUtils());
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        return (View) ColorUtilsCompanion(new Object[]{this, p0, p1, p2}, 812313724, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -812313720, R.drawable.ColorUtils());
    }

    private static final void ToggleMessage(InvestmentFragment investmentFragment) {
        ColorUtilsCompanion(new Object[]{investmentFragment}, -1788595623, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1788595623, R.drawable.ColorUtils());
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(InvestmentFragment investmentFragment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 39;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtilsCompanion(new Object[]{investmentFragment}, -1788595623, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1788595623, R.drawable.ColorUtils());
                return;
            }
            ColorUtilsCompanion(new Object[]{investmentFragment}, -1788595623, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1788595623, R.drawable.ColorUtils());
            Callback.onClick_exit();
            Object obj = null;
            obj.hashCode();
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    private final InvestmentViewModel IsEnabledMessageCompanion() {
        return (InvestmentViewModel) ColorUtilsCompanion(new Object[]{this}, 189972258, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -189972251, R.drawable.ColorUtils());
    }

    private final StockAssetsListViewModel ColorUtilsCompanion() {
        return (StockAssetsListViewModel) ColorUtilsCompanion(new Object[]{this}, -1737121892, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1737121897, R.drawable.ColorUtils());
    }

    public static /* synthetic */ void IsEnabledMessage(InvestmentFragment investmentFragment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 43;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(new Object[]{investmentFragment, view}, 630056633, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -630056630, R.drawable.ColorUtils());
        int i4 = WakelockPlusApi + 107;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void FlutterError(InvestmentFragment investmentFragment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 35;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(investmentFragment, view);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(InvestmentFragment investmentFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 103;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(investmentFragment);
        if (i3 == 0) {
            int i4 = 65 / 0;
        }
        return unitWakelockPlusApi;
    }

    public static /* synthetic */ InvestmentFilterAdapter FlutterError(InvestmentFragment investmentFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(investmentFragment);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        InvestmentFilterAdapter investmentFilterAdapterColorUtils = ColorUtils(investmentFragment);
        int i3 = WakelockPlusApi + 3;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 85 / 0;
        }
        return investmentFilterAdapterColorUtils;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(InvestmentFragment investmentFragment, InvestmentBlockState investmentBlockState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(investmentFragment, investmentBlockState);
        if (i3 == 0) {
            int i4 = 98 / 0;
        }
        return unitColorUtils;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(InvestmentFragment investmentFragment, SomaBottomSheetDialog somaBottomSheetDialog) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(investmentFragment, somaBottomSheetDialog);
        }
        IsEnabledMessageCompanion(investmentFragment, somaBottomSheetDialog);
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(InvestmentFragment investmentFragment, SomaBottomSheetDialog somaBottomSheetDialog, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 95;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(investmentFragment, somaBottomSheetDialog, str);
        int i4 = WakelockPlusApi + 63;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(InvestmentFragment investmentFragment) {
        return (Unit) ColorUtilsCompanion(new Object[]{investmentFragment}, 368261911, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -368261905, R.drawable.ColorUtils());
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(InvestmentFragment investmentFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 49;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return Messages_gKt(investmentFragment);
        }
        Messages_gKt(investmentFragment);
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(InvestmentFragment investmentFragment, AssetsListState assetsListState) {
        return (Unit) ColorUtilsCompanion(new Object[]{investmentFragment, assetsListState}, -584757655, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 584757657, R.drawable.ColorUtils());
    }
}
