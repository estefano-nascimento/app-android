package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.ViewModelProvider;
import br.com.xpinc.finance.activation.advertisement.presentation.modal.DigitalAccountAdvertisementBottomSheetFragment;
import br.com.xpinc.finance.extensions.FinanceDeepLinkExtKt;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.R;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.databinding.FragmentInvestmentAccountHomeWithoutActivationBinding;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.Banner;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.CustomerServiceHandler;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutItem;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutListAdapter;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.state.InvestmentAccountHomeWithoutActivationIntent;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.state.InvestmentAccountHomeWithoutActivationSingleEvent;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.state.InvestmentAccountHomeWithoutActivationState;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.InvestmentAccountHomeWithoutActivationViewModel;
import br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListActivity;
import br.com.xpinc.financecomponenents.bottomsheet.futureinformation.FutureInformationBottomSheetDialogFragment;
import br.com.xpinc.financecomponenents.cell.futureinformation.FinanceFutureInformationView;
import br.com.xpinc.financecomponenents.comingsoon.analytics.ComingSoonAnalytics$$ExternalSyntheticLambda0;
import br.com.xpinc.financecomponenents.divider.MarginItemDecoration;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.mobile.soma.sheetaction.ActionView;
import br.com.xpinc.mobile.soma.sheetaction.ActionViewData;
import br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator;
import com.google.android.material.chip.Chip;
import com.xpinc.soma.alerts.SomaAlert;
import com.xpinc.soma.banners.databinding.SomaBannerImageBinding;
import com.xpinc.soma.banners.image.SomaBannerImage;
import com.xpinc.soma.banners.image.model.SomaBannerImageResVO;
import com.xpinc.soma.toggles.EyeToggleListener;
import com.xpinc.soma.toolbar.SomaToolbar;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SubscribersKt;
import io.reactivex.subjects.PublishSubject;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 ;2\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u001e2\u0006\u0010\u0007\u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\"H\u0002¢\u0006\u0004\b \u0010#J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020$H\u0002¢\u0006\u0004\b\u0017\u0010%R\"\u0010'\u001a\u00020&8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001b\u0010 \u001a\u00020-8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010.\u001a\u0004\b\u001c\u0010/R\u0018\u0010\u001c\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0017\u00101R\u0014\u0010\u0013\u001a\u0002008CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u00102R\u001b\u0010\u0017\u001a\u0002038CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b4\u00106R\u001e\u00104\u001a\f\u0012\b\u0012\u0006*\u00020\u00120\u0012078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b \u00108R\u0014\u0010\u001a\u001a\u0002098\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010:"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/InvestmentAccountHomeWithoutActivationFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Lio/reactivex/Observable;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent;", "FlutterError", "()Lio/reactivex/Observable;", "onDestroyView", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutItem;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutItem;)V", "WakelockPlusApi", "ToggleMessage", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationSingleEvent;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationSingleEvent;)V", "", "Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "ColorUtils", "(ILcom/xpinc/soma/alerts/SomaAlert$Mode$Type;)V", "Lcom/xpinc/soma/banners/image/model/SomaBannerImageResVO;", "(Lcom/xpinc/soma/banners/image/model/SomaBannerImageResVO;)V", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/Banner;", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/Banner;)V", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "navigator", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "getNavigator", "()Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "setNavigator", "(Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;)V", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/viewmodel/InvestmentAccountHomeWithoutActivationViewModel;", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "()Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/viewmodel/InvestmentAccountHomeWithoutActivationViewModel;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/databinding/FragmentInvestmentAccountHomeWithoutActivationBinding;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/databinding/FragmentInvestmentAccountHomeWithoutActivationBinding;", "()Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/databinding/FragmentInvestmentAccountHomeWithoutActivationBinding;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutListAdapter;", "ColorUtilsCompanion", "Lkotlin/Lazy;", "()Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutListAdapter;", "Lio/reactivex/subjects/PublishSubject;", "Lio/reactivex/subjects/PublishSubject;", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountHomeWithoutActivationFragment extends BaseMvvmFragment {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final PublishSubject<InvestmentAccountHomeWithoutActivationIntent> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.InvestmentAccountHomeWithoutActivationFragment$$ExternalSyntheticLambda3
        private static int ColorUtils = 1;
        private static int FlutterError;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 31;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            ShortcutListAdapter shortcutListAdapterIsEnabledMessage = InvestmentAccountHomeWithoutActivationFragment.IsEnabledMessage(this.IsEnabledMessageCompanion);
            if (i3 != 0) {
                int i4 = 53 / 0;
            }
            return shortcutListAdapterIsEnabledMessage;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private FragmentInvestmentAccountHomeWithoutActivationBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CompositeDisposable ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate ColorUtils;

    @Inject
    public Navigator navigator;
    static final /* synthetic */ KProperty<Object>[] FlutterError = {Reflection.property1(new PropertyReference1Impl(InvestmentAccountHomeWithoutActivationFragment.class, "vm", "getVm()Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/viewmodel/InvestmentAccountHomeWithoutActivationViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~(i7 | i3);
        int i9 = (~(i7 | i4)) | i8;
        int i10 = ~i3;
        int i11 = ~i4;
        int i12 = i9 | (~(i10 | i11 | i6));
        int i13 = ~(i7 | i10 | i11);
        int i14 = i10 | i6;
        int i15 = (~(i4 | i14)) | i13;
        int i16 = (~i14) | i8;
        int i17 = i6 + i3 + i2 + ((-327997910) * i5) + ((-604038433) * i);
        int i18 = i17 * i17;
        int i19 = ((i6 * 234895570) - 128974848) + (234895570 * i3) + (i12 * 695176798) + (695176798 * i15) + ((-347588399) * i16) + (582483968 * i2) + (36700160 * i5) + ((-297271296) * i) + (1302134784 * i18);
        int i20 = (i6 * (-238133666)) + 182491156 + (i3 * (-238133666)) + (i12 * (-1294)) + (i15 * (-1294)) + (i16 * 647) + (i2 * (-238134313)) + (i5 * (-1022231738)) + (i * 4118089) + (i18 * (-35979264));
        switch (i19 + (i20 * i20 * 1404239872)) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return ToggleMessage(objArr);
            case 6:
                return ToggleMessageCompanion(objArr);
            case 7:
                return WakelockPlusApi(objArr);
            case 8:
                return WakelockPlusApiCompanion(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/InvestmentAccountHomeWithoutActivationFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public InvestmentAccountHomeWithoutActivationFragment() {
        final InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment = this;
        this.ColorUtils = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(InvestmentAccountHomeWithoutActivationViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.InvestmentAccountHomeWithoutActivationFragment$special$$inlined$appActivityViewModel$1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 91;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryColorUtils = ColorUtils();
                int i4 = IsEnabledMessage + 11;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 27 / 0;
                }
                return factoryColorUtils;
            }

            private ViewModelProvider.Factory ColorUtils() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 33;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = investmentAccountHomeWithoutActivationFragment.requireBaseActivity().getVmFactory();
                int i4 = IsEnabledMessage + 25;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return vmFactory;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        PublishSubject<InvestmentAccountHomeWithoutActivationIntent> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
        this.ColorUtilsCompanion = publishSubjectIsEnabledMessage;
        this.ToggleMessage = new CompositeDisposable();
    }

    public static final /* synthetic */ PublishSubject WakelockPlusApi(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 121;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<InvestmentAccountHomeWithoutActivationIntent> publishSubject = investmentAccountHomeWithoutActivationFragment.ColorUtilsCompanion;
        if (i3 == 0) {
            int i4 = 67 / 0;
        }
        return publishSubject;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment = (InvestmentAccountHomeWithoutActivationFragment) objArr[0];
        ShortcutItem shortcutItem = (ShortcutItem) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        investmentAccountHomeWithoutActivationFragment.IsEnabledMessage(shortcutItem);
        if (i3 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    public final Navigator getNavigator() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        Navigator navigator = this.navigator;
        if (navigator != null) {
            int i5 = i3 + 5;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            return navigator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i7 = ToggleMessageCompanion + 97;
        Messages_gKt = i7 % 128;
        int i8 = i7 % 2;
        return null;
    }

    static {
        int i = ToggleMessage + 33;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private final InvestmentAccountHomeWithoutActivationViewModel IsEnabledMessageCompanion() {
        ActivityVMFragmentDelegate activityVMFragmentDelegate;
        InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            activityVMFragmentDelegate = this.ColorUtils;
            investmentAccountHomeWithoutActivationFragment = this;
            kProperty = FlutterError[0];
        } else {
            activityVMFragmentDelegate = this.ColorUtils;
            investmentAccountHomeWithoutActivationFragment = this;
            kProperty = FlutterError[0];
        }
        InvestmentAccountHomeWithoutActivationViewModel investmentAccountHomeWithoutActivationViewModel = (InvestmentAccountHomeWithoutActivationViewModel) activityVMFragmentDelegate.IsEnabledMessage(investmentAccountHomeWithoutActivationFragment, kProperty);
        int i3 = Messages_gKt + 7;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 32 / 0;
        }
        return investmentAccountHomeWithoutActivationViewModel;
    }

    private final FragmentInvestmentAccountHomeWithoutActivationBinding ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNull(this.IsEnabledMessageCompanion);
            throw null;
        }
        FragmentInvestmentAccountHomeWithoutActivationBinding fragmentInvestmentAccountHomeWithoutActivationBinding = this.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(fragmentInvestmentAccountHomeWithoutActivationBinding);
        int i3 = ToggleMessageCompanion + 1;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return fragmentInvestmentAccountHomeWithoutActivationBinding;
    }

    private final ShortcutListAdapter ColorUtilsCompanion() {
        ShortcutListAdapter shortcutListAdapter;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            shortcutListAdapter = (ShortcutListAdapter) this.IsEnabledMessage.getValue();
            int i3 = 60 / 0;
        } else {
            shortcutListAdapter = (ShortcutListAdapter) this.IsEnabledMessage.getValue();
        }
        int i4 = Messages_gKt + 23;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 11 / 0;
        }
        return shortcutListAdapter;
    }

    private static final ShortcutListAdapter ICustomTabsCallbackDefault(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationFragment, "");
        ShortcutListAdapter shortcutListAdapter = new ShortcutListAdapter(new InvestmentAccountHomeWithoutActivationFragment$shortcutListAdapter$2$1(investmentAccountHomeWithoutActivationFragment));
        int i2 = Messages_gKt + 97;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return shortcutListAdapter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ToggleMessageCompanion(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationFragment, "");
        investmentAccountHomeWithoutActivationFragment.ColorUtilsCompanion.onNext(InvestmentAccountHomeWithoutActivationIntent.OnSettingsClick.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 65;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        final InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment = (InvestmentAccountHomeWithoutActivationFragment) objArr[0];
        LayoutInflater layoutInflater = (LayoutInflater) objArr[1];
        ViewGroup viewGroup = (ViewGroup) objArr[2];
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(layoutInflater, "");
        FragmentInvestmentAccountHomeWithoutActivationBinding fragmentInvestmentAccountHomeWithoutActivationBinding = (FragmentInvestmentAccountHomeWithoutActivationBinding) DataBindingUtil.inflate(layoutInflater, R.layout.FlutterError, viewGroup, false);
        fragmentInvestmentAccountHomeWithoutActivationBinding.setLifecycleOwner(investmentAccountHomeWithoutActivationFragment.getViewLifecycleOwner());
        fragmentInvestmentAccountHomeWithoutActivationBinding.ICustomTabsCallbackStubProxy.setTitle(investmentAccountHomeWithoutActivationFragment.getString(R.string.ToggleMessage));
        SomaToolbar somaToolbar = fragmentInvestmentAccountHomeWithoutActivationBinding.ICustomTabsCallbackStubProxy;
        Drawable drawable = ContextCompat.getDrawable(investmentAccountHomeWithoutActivationFragment.requireContext(), R.drawable.FlutterError);
        int color = ContextCompat.getColor(investmentAccountHomeWithoutActivationFragment.requireContext(), R.color.ColorUtils);
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        }
        somaToolbar.setRightActionIcon(drawable, investmentAccountHomeWithoutActivationFragment.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda1), new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.InvestmentAccountHomeWithoutActivationFragment$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 45;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                Unit unit = (Unit) InvestmentAccountHomeWithoutActivationFragment.ColorUtils(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{this.FlutterError}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -631205657, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 631205660);
                int i7 = IsEnabledMessage + 13;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                return unit;
            }
        });
        investmentAccountHomeWithoutActivationFragment.IsEnabledMessageCompanion = fragmentInvestmentAccountHomeWithoutActivationBinding;
        View root = investmentAccountHomeWithoutActivationFragment.ColorUtils().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        int i4 = ToggleMessageCompanion + 45;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            WakelockPlusApi();
            ToggleMessage();
            ColorUtils(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{this}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -1163860414, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1163860414);
            IsEnabledMessageCompanion().ColorUtils((Observable<InvestmentAccountHomeWithoutActivationIntent>) ColorUtils(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{this}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1843635337, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -1843635330));
            return;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        WakelockPlusApi();
        ToggleMessage();
        ColorUtils(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{this}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -1163860414, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1163860414);
        IsEnabledMessageCompanion().ColorUtils((Observable<InvestmentAccountHomeWithoutActivationIntent>) ColorUtils(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{this}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1843635337, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -1843635330));
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        this.ColorUtilsCompanion.onNext(InvestmentAccountHomeWithoutActivationIntent.ViewResumed.INSTANCE);
        int i4 = ToggleMessageCompanion + 51;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment = (InvestmentAccountHomeWithoutActivationFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Observable observableMerge = Observable.merge(Observable.just(InvestmentAccountHomeWithoutActivationIntent.Load.INSTANCE), investmentAccountHomeWithoutActivationFragment.ColorUtilsCompanion);
            Intrinsics.checkNotNullExpressionValue(observableMerge, "");
            int i3 = Messages_gKt + 121;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return observableMerge;
            }
            throw null;
        }
        Intrinsics.checkNotNullExpressionValue(Observable.merge(Observable.just(InvestmentAccountHomeWithoutActivationIntent.Load.INSTANCE), investmentAccountHomeWithoutActivationFragment.ColorUtilsCompanion), "");
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 79;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.ToggleMessage.ColorUtilsCompanion();
        this.IsEnabledMessageCompanion = null;
        int i4 = Messages_gKt + 101;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessage(ShortcutItem p0) {
        int i = 2 % 2;
        this.ColorUtilsCompanion.onNext(new InvestmentAccountHomeWithoutActivationIntent.ShorcutClick(p0));
        int i2 = Messages_gKt + 55;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 97 / 0;
        }
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda1(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationFragment, "");
        FutureInformationBottomSheetDialogFragment futureInformationBottomSheetDialogFragment = new FutureInformationBottomSheetDialogFragment();
        futureInformationBottomSheetDialogFragment.show(investmentAccountHomeWithoutActivationFragment.getChildFragmentManager(), futureInformationBottomSheetDialogFragment.getTag());
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessageCompanion + 109;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final Unit ICustomTabsCallback(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationFragment, "");
        investmentAccountHomeWithoutActivationFragment.ColorUtilsCompanion.onNext(InvestmentAccountHomeWithoutActivationIntent.FutureStatementClick.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 79;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        FragmentInvestmentAccountHomeWithoutActivationBinding fragmentInvestmentAccountHomeWithoutActivationBindingColorUtils = ColorUtils();
        FinanceFutureInformationView financeFutureInformationView = fragmentInvestmentAccountHomeWithoutActivationBindingColorUtils.WakelockPlusApiCompanion;
        financeFutureInformationView.setOnFutureDialogCallback(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.InvestmentAccountHomeWithoutActivationFragment$$ExternalSyntheticLambda10
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 13;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment = this.FlutterError;
                if (i4 == 0) {
                    return InvestmentAccountHomeWithoutActivationFragment.WakelockPlusApiCompanion(investmentAccountHomeWithoutActivationFragment);
                }
                InvestmentAccountHomeWithoutActivationFragment.WakelockPlusApiCompanion(investmentAccountHomeWithoutActivationFragment);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        financeFutureInformationView.setOnFutureLinkCallback(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.InvestmentAccountHomeWithoutActivationFragment$$ExternalSyntheticLambda11
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 33;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = InvestmentAccountHomeWithoutActivationFragment.FlutterError(this.FlutterError);
                int i5 = IsEnabledMessageCompanion + 21;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        });
        RecyclerView recyclerView = fragmentInvestmentAccountHomeWithoutActivationBindingColorUtils.WakelockPlusApiCompanioncodec2;
        recyclerView.setAdapter(ColorUtilsCompanion());
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        recyclerView.addItemDecoration(new MarginItemDecoration(contextRequireContext));
        ActionView actionViewIsEnabledMessageCompanion = fragmentInvestmentAccountHomeWithoutActivationBindingColorUtils.ColorUtils.IsEnabledMessageCompanion();
        String string = getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda0);
        ActionView.TypeStyle typeStyle = ActionView.TypeStyle.IsEnabledMessageCompanion;
        int i2 = R.drawable.IsEnabledMessage;
        actionViewIsEnabledMessageCompanion.ColorUtils(new ActionView.ActionViewVO(string, typeStyle, 0, Integer.valueOf(i2), new ActionViewData.Menu(""), 4, null));
        int i3 = Messages_gKt + 23;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void WakelockPlusApiCodec(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment) {
        boolean z;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 53;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationFragment, "");
            PublishSubject<InvestmentAccountHomeWithoutActivationIntent> publishSubject = investmentAccountHomeWithoutActivationFragment.ColorUtilsCompanion;
            FinanceFutureInformationView financeFutureInformationView = investmentAccountHomeWithoutActivationFragment.ColorUtils().WakelockPlusApiCompanion;
            Intrinsics.checkNotNullExpressionValue(financeFutureInformationView, "");
            financeFutureInformationView.getVisibility();
            throw null;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationFragment, "");
        PublishSubject<InvestmentAccountHomeWithoutActivationIntent> publishSubject2 = investmentAccountHomeWithoutActivationFragment.ColorUtilsCompanion;
        FinanceFutureInformationView financeFutureInformationView2 = investmentAccountHomeWithoutActivationFragment.ColorUtils().WakelockPlusApiCompanion;
        Intrinsics.checkNotNullExpressionValue(financeFutureInformationView2, "");
        if (financeFutureInformationView2.getVisibility() == 0) {
            int i3 = Messages_gKt + 109;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            z = true;
        } else {
            int i5 = Messages_gKt + 87;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            z = false;
        }
        publishSubject2.onNext(new InvestmentAccountHomeWithoutActivationIntent.ToggleBalanceDetails(!z));
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment = (InvestmentAccountHomeWithoutActivationFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationFragment, "");
            investmentAccountHomeWithoutActivationFragment.ColorUtilsCompanion.onNext(InvestmentAccountHomeWithoutActivationIntent.PendingTransactionsClick.INSTANCE);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationFragment, "");
        investmentAccountHomeWithoutActivationFragment.ColorUtilsCompanion.onNext(InvestmentAccountHomeWithoutActivationIntent.PendingTransactionsClick.INSTANCE);
        int i3 = ToggleMessageCompanion + 11;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 105;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationFragment, "");
            investmentAccountHomeWithoutActivationFragment.ColorUtilsCompanion.onNext(InvestmentAccountHomeWithoutActivationIntent.CopyBankAccount.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationFragment, "");
        investmentAccountHomeWithoutActivationFragment.ColorUtilsCompanion.onNext(InvestmentAccountHomeWithoutActivationIntent.CopyBankAccount.INSTANCE);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApiCompanioncodec2(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationFragment, "");
            investmentAccountHomeWithoutActivationFragment.ColorUtilsCompanion.onNext(InvestmentAccountHomeWithoutActivationIntent.CopyBankBranch.INSTANCE);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationFragment, "");
        investmentAccountHomeWithoutActivationFragment.ColorUtilsCompanion.onNext(InvestmentAccountHomeWithoutActivationIntent.CopyBankBranch.INSTANCE);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessageCompanion + 91;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 62 / 0;
        }
        return unit2;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        ColorUtils().ToggleMessage.setOnEyeToggleChangeListener(new EyeToggleListener() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.InvestmentAccountHomeWithoutActivationFragment$setupClickListeners$1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // com.xpinc.soma.toggles.EyeToggleListener
            public final void IsEnabledMessageCompanion(boolean p0) {
                int i2 = 2 % 2;
                InvestmentAccountHomeWithoutActivationFragment.WakelockPlusApi(this.FlutterError).onNext(new InvestmentAccountHomeWithoutActivationIntent.OnEyeToggle(p0));
                int i3 = IsEnabledMessageCompanion + 19;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 77 / 0;
                }
            }
        });
        ColorUtils().WakelockPlusApiCompanionExternalSyntheticLambda0.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.InvestmentAccountHomeWithoutActivationFragment$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 53;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeWithoutActivationFragment.IsEnabledMessageCompanion(this.ColorUtilsCompanion, view);
                int i5 = FlutterError + 115;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        SomaXpPullToRefreshView.FlutterError(-1308673843, 1308673843, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{ColorUtils().ICustomTabsService, new SomaXpPullToRefreshView.OnRefreshListener() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.InvestmentAccountHomeWithoutActivationFragment$setupClickListeners$3
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView.OnRefreshListener
            public final void IsEnabledMessageCompanion() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 77;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeWithoutActivationFragment.WakelockPlusApi(this.ColorUtils).onNext(InvestmentAccountHomeWithoutActivationIntent.Refresh.INSTANCE);
                int i5 = IsEnabledMessageCompanion + 117;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
        ColorUtils().ToggleMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.InvestmentAccountHomeWithoutActivationFragment$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 5;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeWithoutActivationFragment.IsEnabledMessage(this.IsEnabledMessageCompanion, view);
                if (i4 != 0) {
                    throw null;
                }
            }
        });
        ColorUtils().IsEnabledMessage.setOnBankAccountCopied(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.InvestmentAccountHomeWithoutActivationFragment$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 61;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment = this.FlutterError;
                if (i4 == 0) {
                    return InvestmentAccountHomeWithoutActivationFragment.IsEnabledMessageCompanion(investmentAccountHomeWithoutActivationFragment);
                }
                InvestmentAccountHomeWithoutActivationFragment.IsEnabledMessageCompanion(investmentAccountHomeWithoutActivationFragment);
                throw null;
            }
        });
        ColorUtils().IsEnabledMessage.setOnBankBranchCopied(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.InvestmentAccountHomeWithoutActivationFragment$$ExternalSyntheticLambda7
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 33;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    InvestmentAccountHomeWithoutActivationFragment.ColorUtils(this.IsEnabledMessageCompanion);
                    throw null;
                }
                Unit unitColorUtils = InvestmentAccountHomeWithoutActivationFragment.ColorUtils(this.IsEnabledMessageCompanion);
                int i4 = FlutterError + 49;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtils;
            }
        });
        ColorUtils().FlutterError.setRetryClickListener(new SomaXpErrorView.RetryClickListener() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.InvestmentAccountHomeWithoutActivationFragment$setupClickListeners$7
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // br.com.xpinc.mobile.soma.error.SomaXpErrorView.RetryClickListener
            public final void IsEnabledMessageCompanion() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 39;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeWithoutActivationFragment.WakelockPlusApi(this.FlutterError).onNext(InvestmentAccountHomeWithoutActivationIntent.Retry.INSTANCE);
                int i5 = ColorUtils + 27;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        int i2 = Messages_gKt + 49;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit FlutterError(Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 81;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 65;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessageCompanion(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment, ActionViewData actionViewData) {
        CustomerServiceHandler customerServiceHandler;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 109;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationFragment, "");
            Intrinsics.checkNotNullParameter(actionViewData, "");
            boolean z = actionViewData.getEntity() instanceof CustomerServiceHandler;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationFragment, "");
        Intrinsics.checkNotNullParameter(actionViewData, "");
        Object entity = actionViewData.getEntity();
        if (entity instanceof CustomerServiceHandler) {
            customerServiceHandler = (CustomerServiceHandler) entity;
        } else {
            int i3 = Messages_gKt + 45;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            customerServiceHandler = null;
        }
        if (!(!(customerServiceHandler instanceof CustomerServiceHandler.FEEDBACK))) {
            investmentAccountHomeWithoutActivationFragment.ColorUtilsCompanion.onNext(InvestmentAccountHomeWithoutActivationIntent.FeedbackClick.INSTANCE);
        } else if (customerServiceHandler instanceof CustomerServiceHandler.FAQ) {
            int i5 = ToggleMessageCompanion + 37;
            Messages_gKt = i5 % 128;
            if (i5 % 2 != 0) {
                investmentAccountHomeWithoutActivationFragment.ColorUtilsCompanion.onNext(InvestmentAccountHomeWithoutActivationIntent.FaqHelpClick.INSTANCE);
                throw null;
            }
            investmentAccountHomeWithoutActivationFragment.ColorUtilsCompanion.onNext(InvestmentAccountHomeWithoutActivationIntent.FaqHelpClick.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment = (InvestmentAccountHomeWithoutActivationFragment) objArr[0];
        int i = 2 % 2;
        DisposableKt.addTo(SubscribersKt.subscribeBy$default(investmentAccountHomeWithoutActivationFragment.IsEnabledMessageCompanion().IsEnabledMessageCompanion(), new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.InvestmentAccountHomeWithoutActivationFragment$$ExternalSyntheticLambda8
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 113;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = InvestmentAccountHomeWithoutActivationFragment.ColorUtilsCompanion((Throwable) obj);
                int i5 = ColorUtils + 51;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        }, (Function0) null, new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.InvestmentAccountHomeWithoutActivationFragment$$ExternalSyntheticLambda9
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 61;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment2 = this.IsEnabledMessageCompanion;
                InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState = (InvestmentAccountHomeWithoutActivationState) obj;
                if (i4 == 0) {
                    return InvestmentAccountHomeWithoutActivationFragment.ColorUtils(investmentAccountHomeWithoutActivationFragment2, investmentAccountHomeWithoutActivationState);
                }
                Unit unitColorUtils = InvestmentAccountHomeWithoutActivationFragment.ColorUtils(investmentAccountHomeWithoutActivationFragment2, investmentAccountHomeWithoutActivationState);
                int i5 = 74 / 0;
                return unitColorUtils;
            }
        }, 2, (Object) null), investmentAccountHomeWithoutActivationFragment.ToggleMessage);
        int i2 = ToggleMessageCompanion + 121;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0268  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessage(final br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.InvestmentAccountHomeWithoutActivationFragment r21, br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.state.InvestmentAccountHomeWithoutActivationState r22) {
        /*
            Method dump skipped, instruction units count: 825
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.InvestmentAccountHomeWithoutActivationFragment.IsEnabledMessage(br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.InvestmentAccountHomeWithoutActivationFragment, br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.state.InvestmentAccountHomeWithoutActivationState):kotlin.Unit");
    }

    private final void IsEnabledMessageCompanion(InvestmentAccountHomeWithoutActivationSingleEvent p0) {
        int i = 2 % 2;
        if (p0 instanceof InvestmentAccountHomeWithoutActivationSingleEvent.NavigateToWithdrawListEvent) {
            TransferenceScheduledListActivity.Companion companion = TransferenceScheduledListActivity.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
            startActivity(TransferenceScheduledListActivity.Companion.ColorUtilsCompanion(contextRequireContext, ((InvestmentAccountHomeWithoutActivationSingleEvent.NavigateToWithdrawListEvent) p0).IsEnabledMessage()));
            return;
        }
        String str = null;
        if (!(p0 instanceof InvestmentAccountHomeWithoutActivationSingleEvent.NavigateEvent)) {
            if (p0 instanceof InvestmentAccountHomeWithoutActivationSingleEvent.NavigateToFeedbackByUserEvent) {
                return;
            }
            int i2 = ToggleMessageCompanion + 45;
            Messages_gKt = i2 % 128;
            if (i2 % 2 != 0) {
                boolean z = p0 instanceof InvestmentAccountHomeWithoutActivationSingleEvent.ShowActivationBottomSheetEvent;
                str.hashCode();
                throw null;
            }
            if (p0 instanceof InvestmentAccountHomeWithoutActivationSingleEvent.ShowActivationBottomSheetEvent) {
                DigitalAccountAdvertisementBottomSheetFragment digitalAccountAdvertisementBottomSheetFragment = new DigitalAccountAdvertisementBottomSheetFragment();
                FragmentManager childFragmentManager = getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "");
                digitalAccountAdvertisementBottomSheetFragment.IsEnabledMessageCompanion(childFragmentManager, ((InvestmentAccountHomeWithoutActivationSingleEvent.ShowActivationBottomSheetEvent) p0).ColorUtils());
                return;
            }
            if (!(p0 instanceof InvestmentAccountHomeWithoutActivationSingleEvent.ToastEvent)) {
                throw new NoWhenBranchMatchedException();
            }
            InvestmentAccountHomeWithoutActivationSingleEvent.ToastEvent toastEvent = (InvestmentAccountHomeWithoutActivationSingleEvent.ToastEvent) p0;
            ColorUtils(toastEvent.IsEnabledMessageCompanion(), toastEvent.ColorUtils());
            return;
        }
        int i3 = ToggleMessageCompanion + 75;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        try {
            String strIsEnabledMessageCompanion = ((InvestmentAccountHomeWithoutActivationSingleEvent.NavigateEvent) p0).IsEnabledMessageCompanion();
            String str2 = strIsEnabledMessageCompanion;
            if (!(str2 == null || StringsKt.isBlank(str2))) {
                str = strIsEnabledMessageCompanion;
            }
            if (str != null) {
                FinanceDeepLinkExtKt.FlutterError(getContext(), str);
            }
            NavDirection navDirectionColorUtils = ((InvestmentAccountHomeWithoutActivationSingleEvent.NavigateEvent) p0).ColorUtils();
            if (navDirectionColorUtils != null) {
                int i5 = Messages_gKt + 107;
                ToggleMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                Navigator navigator = getNavigator();
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "");
                startActivity(navigator.IsEnabledMessageCompanion(contextRequireContext2, navDirectionColorUtils));
                Unit unit = Unit.INSTANCE;
            }
        } catch (Exception unused) {
            ColorUtils(R.string.WakelockPlusApi, SomaAlert.Mode.Type.ColorUtilsCompanion);
            Unit unit2 = Unit.INSTANCE;
        }
    }

    private final void ColorUtils(int p0, SomaAlert.Mode.Type p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SomaAlert.Companion companion = SomaAlert.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
        String string = getString(p0);
        Intrinsics.checkNotNullExpressionValue(string, "");
        SomaAlert.Companion.IsEnabledMessage(fragmentActivityRequireActivity, null, string, p1, SomaAlert.Gravity.Type.ColorUtils, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, false, 66).show();
        int i4 = ToggleMessageCompanion + 17;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void Messages_gKt(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationFragment, "");
        investmentAccountHomeWithoutActivationFragment.ColorUtilsCompanion.onNext(InvestmentAccountHomeWithoutActivationIntent.OnWaitListBannerClick.INSTANCE);
        int i4 = Messages_gKt + 53;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final void ToggleMessage(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationFragment, "");
        investmentAccountHomeWithoutActivationFragment.ColorUtilsCompanion.onNext(InvestmentAccountHomeWithoutActivationIntent.OnWaitListBannerClick.INSTANCE);
        int i4 = Messages_gKt + 85;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils(SomaBannerImageResVO p0) {
        int i;
        int i2 = 2 % 2;
        ColorUtils().CoroutineDebuggingKt.setSomaBannerImageResVO(p0);
        SomaBannerImageBinding somaBannerImageBinding = ColorUtils().CoroutineDebuggingKt.ColorUtils;
        somaBannerImageBinding.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.InvestmentAccountHomeWithoutActivationFragment$$ExternalSyntheticLambda12
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 71;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                InvestmentAccountHomeWithoutActivationFragment.ColorUtilsCompanion(this.IsEnabledMessageCompanion, view);
                int i6 = ColorUtils + 23;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    throw null;
                }
            }
        });
        somaBannerImageBinding.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.InvestmentAccountHomeWithoutActivationFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 121;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                InvestmentAccountHomeWithoutActivationFragment.FlutterError(this.IsEnabledMessageCompanion, view);
                int i6 = IsEnabledMessage + 103;
                ColorUtils = i6 % 128;
                if (i6 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        Chip chip = somaBannerImageBinding.ColorUtilsCompanion;
        if (p0.getSomaChipResVO() != null) {
            int i3 = Messages_gKt + 117;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            i = 0;
        } else {
            int i5 = Messages_gKt + 119;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            i = 8;
        }
        chip.setVisibility(i);
        somaBannerImageBinding.IsEnabledMessageCompanion.setVisibility(p0.getCallToActionDescriptionRes() == null ? 8 : 0);
        int i7 = Messages_gKt + 63;
        ToggleMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        int i = 0;
        InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment = (InvestmentAccountHomeWithoutActivationFragment) objArr[0];
        Banner banner = (Banner) objArr[1];
        int i2 = 2 % 2;
        SomaBannerImage somaBannerImage = investmentAccountHomeWithoutActivationFragment.ColorUtils().CoroutineDebuggingKt;
        Intrinsics.checkNotNullExpressionValue(somaBannerImage, "");
        SomaBannerImage somaBannerImage2 = somaBannerImage;
        if (banner.getShowWaitListBanner()) {
            int i3 = Messages_gKt + 99;
            int i4 = i3 % 128;
            ToggleMessageCompanion = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 41;
            Messages_gKt = i6 % 128;
            int i7 = i6 % 2;
        } else {
            i = 8;
        }
        somaBannerImage2.setVisibility(i);
        return null;
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment = (InvestmentAccountHomeWithoutActivationFragment) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 9;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                Messages_gKt(investmentAccountHomeWithoutActivationFragment);
                Callback.onClick_exit();
                return null;
            }
            Messages_gKt(investmentAccountHomeWithoutActivationFragment);
            Callback.onClick_exit();
            int i4 = 51 / 0;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment = (InvestmentAccountHomeWithoutActivationFragment) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                WakelockPlusApiCodec(investmentAccountHomeWithoutActivationFragment);
                return null;
            }
            WakelockPlusApiCodec(investmentAccountHomeWithoutActivationFragment);
            Callback.onClick_exit();
            obj.hashCode();
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment = (InvestmentAccountHomeWithoutActivationFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(investmentAccountHomeWithoutActivationFragment);
        int i4 = ToggleMessageCompanion + 101;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitToggleMessageCompanion;
    }

    public final void setNavigator(Navigator navigator) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 69;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(navigator, "");
        this.navigator = navigator;
        int i4 = Messages_gKt + 87;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        return (View) ColorUtils(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{this, p0, p1, p2}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -169803725, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 169803730);
    }

    private static final void ArtificialStackFrames(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment) {
        ColorUtils(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{investmentAccountHomeWithoutActivationFragment}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 2107258182, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -2107258180);
    }

    private final void IsEnabledMessage(Banner p0) {
        ColorUtils(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{this, p0}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -958876465, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 958876466);
    }

    private final void IsEnabledMessage() {
        ColorUtils(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{this}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -1163860414, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1163860414);
    }

    private final Observable<InvestmentAccountHomeWithoutActivationIntent> FlutterError() {
        return (Observable) ColorUtils(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{this}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1843635337, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -1843635330);
    }

    private static /* synthetic */ void ToggleMessage(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{investmentAccountHomeWithoutActivationFragment}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 2107258182, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -2107258180);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 45;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void WakelockPlusApi(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ToggleMessage(investmentAccountHomeWithoutActivationFragment);
                Callback.onClick_exit();
            } else {
                ToggleMessage(investmentAccountHomeWithoutActivationFragment);
                Callback.onClick_exit();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApiCompanionExternalSyntheticLambda1(investmentAccountHomeWithoutActivationFragment);
            throw null;
        }
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(investmentAccountHomeWithoutActivationFragment);
        int i3 = Messages_gKt + 81;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 43 / 0;
        }
        return unitWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static /* synthetic */ Unit ColorUtils(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment, InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(investmentAccountHomeWithoutActivationFragment, investmentAccountHomeWithoutActivationState);
        if (i3 != 0) {
            int i4 = 40 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(investmentAccountHomeWithoutActivationFragment);
        int i4 = Messages_gKt + 65;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static /* synthetic */ ShortcutListAdapter IsEnabledMessage(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ShortcutListAdapter shortcutListAdapterICustomTabsCallbackDefault = ICustomTabsCallbackDefault(investmentAccountHomeWithoutActivationFragment);
        int i4 = ToggleMessageCompanion + 55;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 80 / 0;
        }
        return shortcutListAdapterICustomTabsCallbackDefault;
    }

    public static /* synthetic */ void IsEnabledMessage(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(investmentAccountHomeWithoutActivationFragment, view);
        if (i3 != 0) {
            int i4 = 35 / 0;
        }
    }

    public static /* synthetic */ Unit ColorUtils(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(investmentAccountHomeWithoutActivationFragment);
        if (i3 == 0) {
            int i4 = 68 / 0;
        }
        return unitWakelockPlusApiCompanioncodec2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 123;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{investmentAccountHomeWithoutActivationFragment, view}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -1876130428, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1876130434);
            int i3 = 99 / 0;
        } else {
            ColorUtils(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{investmentAccountHomeWithoutActivationFragment, view}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -1876130428, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1876130434);
        }
        int i4 = Messages_gKt + 73;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment) {
        return (Unit) ColorUtils(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{investmentAccountHomeWithoutActivationFragment}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -631205657, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 631205660);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(th);
            throw null;
        }
        Unit unitFlutterError = FlutterError(th);
        int i3 = Messages_gKt + 35;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 71 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ Unit FlutterError(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 53;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallback = ICustomTabsCallback(investmentAccountHomeWithoutActivationFragment);
        if (i3 != 0) {
            int i4 = 43 / 0;
        }
        int i5 = Messages_gKt + 113;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return unitICustomTabsCallback;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment, ActionViewData actionViewData) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(investmentAccountHomeWithoutActivationFragment, actionViewData);
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
        int i5 = ToggleMessageCompanion + 17;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{investmentAccountHomeWithoutActivationFragment, view}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1479217550, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -1479217546);
            int i3 = 32 / 0;
        } else {
            ColorUtils(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{investmentAccountHomeWithoutActivationFragment, view}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1479217550, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -1479217546);
        }
        int i4 = Messages_gKt + 29;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void FlutterError(InvestmentAccountHomeWithoutActivationFragment investmentAccountHomeWithoutActivationFragment, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(investmentAccountHomeWithoutActivationFragment, view);
        int i4 = Messages_gKt + 119;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
