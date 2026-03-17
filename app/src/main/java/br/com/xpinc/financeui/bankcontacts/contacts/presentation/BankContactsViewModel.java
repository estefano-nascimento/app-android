package br.com.xpinc.financeui.bankcontacts.contacts.presentation;

import androidx.view.MutableLiveData;
import androidx.view.ViewModelKt;
import br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact;
import br.com.xpinc.finance.remoteconfig.transfer.IBetweenMyAccountsFeatureToggle;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.financeui.bankcontacts.contacts.domain.IBankContactsInteractor;
import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.HeaderLobbyOptionsVO;
import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.LobbyNavigation;
import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.UserBankContacts;
import br.com.xpinc.financeui.bankcontacts.contacts.model.BetweenMyAccountsText;
import br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModelState;
import br.com.xpinc.financeui.bankcontacts.contacts.presentation.LobbyNavigationState;
import br.com.xpinc.financeui.bankcontacts.contacts.presentation.analytics.IBankContactsAnalytics;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterResultVO;
import br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda41;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SubscribersKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0003\u0018\u0000 C2\u00020\u0001:\u0001CB9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0012J\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0012J\u0015\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u001f¢\u0006\u0004\b\u0017\u0010 J\u0017\u0010\"\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010&R\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u001a\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\"\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010,R\u0014\u0010\u0014\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010-R\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020/0.8\u0007¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b*\u00102R \u00105\u001a\b\u0012\u0004\u0012\u00020\u00160.8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00101\u001a\u0004\b4\u00102R \u00104\u001a\b\u0012\u0004\u0012\u000207068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b4\u00108\u001a\u0004\b5\u00109R \u0010$\u001a\b\u0012\u0004\u0012\u00020:0.8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00101\u001a\u0004\b;\u00102R!\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100.8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b(\u00102R!\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00100.8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b=\u0010<\u001a\u0004\b=\u00102R!\u0010;\u001a\b\u0012\u0004\u0012\u00020>0.8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b'\u0010<\u001a\u0004\b3\u00102R!\u00100\u001a\b\u0012\u0004\u0012\u00020\u00100.8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b5\u0010<\u001a\u0004\b0\u00102R!\u0010(\u001a\b\u0012\u0004\u0012\u00020?0.8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b3\u0010<\u001a\u0004\b$\u00102R\u001c\u0010B\u001a\b\u0012\u0004\u0012\u00020\u001c0@8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u001d\u0010A"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/IBankContactsInteractor;", "p0", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/IBankContactsUIModel;", "p1", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p2", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p3", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/analytics/IBankContactsAnalytics;", "p4", "Lbr/com/xpinc/finance/remoteconfig/transfer/IBetweenMyAccountsFeatureToggle;", "p5", "<init>", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/IBankContactsInteractor;Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/IBankContactsUIModel;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/analytics/IBankContactsAnalytics;Lbr/com/xpinc/finance/remoteconfig/transfer/IBetweenMyAccountsFeatureToggle;)V", "", "onCreate", "()V", "_BOUNDARY", "ToggleMessage", "ICustomTabsCallback", "", "ColorUtils", "(I)V", "Lbr/com/xpinc/mobile/filters/simple/SomaXpSimpleFilterResultVO;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/filters/simple/SomaXpSimpleFilterResultVO;)V", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;)V", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/LobbyNavigation;", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/LobbyNavigation;)V", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/UserBankContacts;", "ColorUtilsCompanion", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/UserBankContacts;)V", "Messages_gKt", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/IBankContactsInteractor;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/IBankContactsUIModel;", "FlutterError", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "WakelockPlusApiCompanioncodec2", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/analytics/IBankContactsAnalytics;", "Lbr/com/xpinc/finance/remoteconfig/transfer/IBetweenMyAccountsFeatureToggle;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsViewModelState;", "WakelockPlusApiCodec", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "WakelockPlusApiCompanion", "WakelockPlusApi", "ToggleMessageCompanion", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/HeaderLobbyOptionsVO;", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/LobbyNavigationState;", "ArtificialStackFrames", "Lkotlin/Lazy;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/xpinc/financeui/bankcontacts/contacts/model/BetweenMyAccountsText;", "", "", "Ljava/util/List;", "CoroutineDebuggingKt", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankContactsViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int CoroutineDebuggingKt = 1;
    private static int ICustomTabsCallback = 0;
    private static int ICustomTabsCallbackDefault = 1;
    private static int _CREATION;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SingleLiveEvent<Integer> ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IBetweenMyAccountsFeatureToggle ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ArtificialStackFrames;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public List<BankContact> CoroutineDebuggingKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IBankContactsAnalytics ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final IBankContactsInteractor ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final SingleLiveEvent<LobbyNavigationState> Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCodec;
    private final MutableLiveData<HeaderLobbyOptionsVO> WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final SingleLiveEvent<BankContactsViewModelState> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Lazy WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final SchedulerFacade IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final IReporter IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final IBankContactsUIModel FlutterError;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i3;
        int i8 = ~i6;
        int i9 = (~(i7 | i8)) | i4;
        int i10 = i8 | i4;
        int i11 = (~((~i4) | i3)) | (~i10);
        int i12 = (~(i6 | i7 | i4)) | (~(i10 | i3));
        int i13 = i4 + i3 + i5 + (528639218 * i) + ((-532493036) * i2);
        int i14 = i13 * i13;
        int i15 = ((i4 * 873666089) - 1460666368) + (873666089 * i3) + ((-875965520) * i9) + (437982760 * i11) + ((-437982760) * i12) + (435683328 * i5) + (1819279360 * i) + ((-1621098496) * i2) + (586088448 * i14);
        int i16 = (i4 * (-1573143961)) + 2078511484 + (i3 * (-1573143961)) + (i9 * 1872) + (i11 * (-936)) + (i12 * 936) + (i5 * (-1573143025)) + (i * 123045422) + (i2 * (-1548035028)) + (i14 * 1845559296);
        switch (i15 + (i16 * i16 * 1848705024)) {
            case 1:
                return ColorUtilsCompanion(objArr);
            case 2:
                return IsEnabledMessageCompanion(objArr);
            case 3:
                return FlutterError(objArr);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                BankContactsViewModel bankContactsViewModel = (BankContactsViewModel) objArr[0];
                Throwable th = (Throwable) objArr[1];
                int i17 = 2 % 2;
                int i18 = ICustomTabsCallback + 123;
                ICustomTabsCallbackDefault = i18 % 128;
                int i19 = i18 % 2;
                Intrinsics.checkNotNullParameter(bankContactsViewModel, "");
                Intrinsics.checkNotNullParameter(th, "");
                bankContactsViewModel.IsEnabledMessageCompanion.FlutterError(th);
                bankContactsViewModel.ToggleMessageCompanion.setValue(2);
                Unit unit = Unit.INSTANCE;
                int i20 = ICustomTabsCallbackDefault + 95;
                ICustomTabsCallback = i20 % 128;
                int i21 = i20 % 2;
                return unit;
            case 6:
                return Messages_gKt(objArr);
            case 7:
                return WakelockPlusApiCompanion(objArr);
            default:
                return ColorUtils(objArr);
        }
    }

    @Inject
    public BankContactsViewModel(IBankContactsInteractor iBankContactsInteractor, IBankContactsUIModel iBankContactsUIModel, SchedulerFacade schedulerFacade, IReporter iReporter, IBankContactsAnalytics iBankContactsAnalytics, IBetweenMyAccountsFeatureToggle iBetweenMyAccountsFeatureToggle) {
        Intrinsics.checkNotNullParameter(iBankContactsInteractor, "");
        Intrinsics.checkNotNullParameter(iBankContactsUIModel, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(iBankContactsAnalytics, "");
        Intrinsics.checkNotNullParameter(iBetweenMyAccountsFeatureToggle, "");
        this.ColorUtils = iBankContactsInteractor;
        this.FlutterError = iBankContactsUIModel;
        this.IsEnabledMessage = schedulerFacade;
        this.IsEnabledMessageCompanion = iReporter;
        this.ColorUtilsCompanion = iBankContactsAnalytics;
        this.ToggleMessage = iBetweenMyAccountsFeatureToggle;
        this.WakelockPlusApiCompanion = new SingleLiveEvent<>();
        this.ToggleMessageCompanion = new SingleLiveEvent<>();
        this.WakelockPlusApi = new MutableLiveData<>();
        this.Messages_gKt = new SingleLiveEvent<>();
        this.WakelockPlusApiCompanioncodec2 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 105;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    BankContactsViewModel.IsEnabledMessage();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                SingleLiveEvent singleLiveEventIsEnabledMessage = BankContactsViewModel.IsEnabledMessage();
                int i3 = IsEnabledMessage + 19;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return singleLiveEventIsEnabledMessage;
            }
        });
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 107;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventIsEnabledMessageCompanion = BankContactsViewModel.IsEnabledMessageCompanion();
                int i4 = ColorUtilsCompanion + 1;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventIsEnabledMessageCompanion;
            }
        });
        this.ArtificialStackFrames = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 57;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
                int iIsEnabledMessageCompanion2 = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
                SingleLiveEvent singleLiveEvent = (SingleLiveEvent) BankContactsViewModel.IsEnabledMessage(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), 1730906017, -1730906015, iIsEnabledMessageCompanion2, iIsEnabledMessageCompanion, new Object[0]);
                int i4 = IsEnabledMessageCompanion + 113;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 62 / 0;
                }
                return singleLiveEvent;
            }
        });
        this.WakelockPlusApiCodec = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 103;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventColorUtilsCompanion = BankContactsViewModel.ColorUtilsCompanion();
                int i4 = IsEnabledMessageCompanion + 89;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventColorUtilsCompanion;
            }
        });
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 61;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Object obj = null;
                Object[] objArr = new Object[0];
                int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
                int iIsEnabledMessageCompanion2 = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
                int iIsEnabledMessageCompanion3 = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
                int iIsEnabledMessageCompanion4 = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
                if (i3 == 0) {
                    obj.hashCode();
                    throw null;
                }
                SingleLiveEvent singleLiveEvent = (SingleLiveEvent) BankContactsViewModel.IsEnabledMessage(iIsEnabledMessageCompanion3, iIsEnabledMessageCompanion4, -424860078, 424860081, iIsEnabledMessageCompanion2, iIsEnabledMessageCompanion, objArr);
                int i4 = ColorUtilsCompanion + 101;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return singleLiveEvent;
                }
                throw null;
            }
        });
        this.CoroutineDebuggingKt = CollectionsKt.emptyList();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final SingleLiveEvent ICustomTabsServiceDefault() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ICustomTabsCallbackDefault + 43;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<Unit> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        SingleLiveEvent<Unit> singleLiveEvent;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 63;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCompanioncodec2.getValue();
            int i3 = 39 / 0;
        } else {
            singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCompanioncodec2.getValue();
        }
        int i4 = ICustomTabsCallback + 41;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleLiveEvent ICustomTabsCallbackStubProxy() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ICustomTabsCallbackDefault + 33;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 87 / 0;
        }
        return singleLiveEvent;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        BankContactsViewModel bankContactsViewModel = (BankContactsViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 119;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) bankContactsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.getValue();
        int i4 = ICustomTabsCallbackDefault + 123;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 12 / 0;
        }
        return singleLiveEvent;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ICustomTabsCallbackDefault + 15;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 28 / 0;
        }
        return singleLiveEvent;
    }

    public final SingleLiveEvent<BetweenMyAccountsText> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 3;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            return (SingleLiveEvent) this.ArtificialStackFrames.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleLiveEvent ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ICustomTabsCallback + 111;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 97 / 0;
        }
        return singleLiveEvent;
    }

    public final SingleLiveEvent<Unit> WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 95;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        SingleLiveEvent<Unit> singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCodec.getValue();
        int i3 = ICustomTabsCallback + 71;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        return singleLiveEvent;
    }

    private static final SingleLiveEvent CoroutineDebuggingKt() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ICustomTabsCallback + 107;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<String> Messages_gKt() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 69;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            return (SingleLiveEvent) this.WakelockPlusApiCompanionExternalSyntheticLambda1.getValue();
        }
        int i3 = 89 / 0;
        return (SingleLiveEvent) this.WakelockPlusApiCompanionExternalSyntheticLambda1.getValue();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 35;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApiCompanion().setValue(this.FlutterError.IsEnabledMessageCompanion());
            this.WakelockPlusApi.setValue(this.FlutterError.IsEnabledMessage());
            _BOUNDARY();
            this.ColorUtilsCompanion.ColorUtilsCompanion();
            int i3 = ICustomTabsCallback + 37;
            ICustomTabsCallbackDefault = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 26 / 0;
                return;
            }
            return;
        }
        WakelockPlusApiCompanion().setValue(this.FlutterError.IsEnabledMessageCompanion());
        this.WakelockPlusApi.setValue(this.FlutterError.IsEnabledMessage());
        _BOUNDARY();
        this.ColorUtilsCompanion.ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(BankContactsViewModel bankContactsViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 79;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bankContactsViewModel, "");
        bankContactsViewModel.ToggleMessageCompanion.setValue(0);
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsCallback + 97;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 36 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 43;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallback + 91;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static final Unit ColorUtilsCompanion(BankContactsViewModel bankContactsViewModel, UserBankContacts userBankContacts) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 41;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bankContactsViewModel, "");
        Intrinsics.checkNotNull(userBankContacts);
        bankContactsViewModel.ColorUtilsCompanion(userBankContacts);
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsCallback + 71;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void _BOUNDARY() {
        int i = 2 % 2;
        Single<UserBankContacts> singleObserveOn = this.ColorUtils.IsEnabledMessageCompanion().subscribeOn(this.IsEnabledMessage.ColorUtils()).observeOn(this.IsEnabledMessage.IsEnabledMessage());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 101;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = BankContactsViewModel.FlutterError(this.FlutterError);
                int i5 = ColorUtilsCompanion + 7;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 22 / 0;
                }
                return unitFlutterError;
            }
        };
        Single<UserBankContacts> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 7;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    BankContactsViewModel.IsEnabledMessage(function1, obj);
                    obj2.hashCode();
                    throw null;
                }
                BankContactsViewModel.IsEnabledMessage(function1, obj);
                int i4 = FlutterError + 103;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnSubscribe, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleDoOnSubscribe, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel$$ExternalSyntheticLambda8
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 23;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    BankContactsViewModel.FlutterError(this.ColorUtils, (Throwable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitFlutterError = BankContactsViewModel.FlutterError(this.ColorUtils, (Throwable) obj);
                int i4 = IsEnabledMessage + 49;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitFlutterError;
            }
        }, new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel$$ExternalSyntheticLambda9
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 5;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                BankContactsViewModel bankContactsViewModel = this.ColorUtils;
                UserBankContacts userBankContacts = (UserBankContacts) obj;
                if (i4 == 0) {
                    return BankContactsViewModel.IsEnabledMessageCompanion(bankContactsViewModel, userBankContacts);
                }
                BankContactsViewModel.IsEnabledMessageCompanion(bankContactsViewModel, userBankContacts);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }), getCompositeDisposable());
        int i2 = ICustomTabsCallbackDefault + 39;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 79 / 0;
        }
    }

    public final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 87;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        if (this.ToggleMessage.ColorUtils()) {
            int i4 = ICustomTabsCallbackDefault + 33;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
            Messages_gKt().setValue("/finance/transference_between_accounts");
            return;
        }
        WakelockPlusApiCodec().setValue(Unit.INSTANCE);
        int i6 = ICustomTabsCallback + 69;
        ICustomTabsCallbackDefault = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 19 / 0;
        }
    }

    public final void ICustomTabsCallback() {
        int i = 2 % 2;
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(ViewModelKt.getViewModelScope(this), null, null, new BankContactsViewModel$onSearchFocusChange$1(this, null), 3, null);
        int i2 = ICustomTabsCallbackDefault + 125;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    public final void ColorUtils(int p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 57;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        int i4 = i2 % 2;
        if (p0 == 1) {
            int i5 = i3 + 103;
            ICustomTabsCallbackDefault = i5 % 128;
            if (i5 % 2 == 0) {
                this.WakelockPlusApiCompanion.setValue(BankContactsViewModelState.HideKeyboard.INSTANCE);
                int i6 = 81 / 0;
            } else {
                this.WakelockPlusApiCompanion.setValue(BankContactsViewModelState.HideKeyboard.INSTANCE);
            }
        }
        int i7 = ICustomTabsCallback + 81;
        ICustomTabsCallbackDefault = i7 % 128;
        int i8 = i7 % 2;
    }

    private static final Unit ColorUtilsCompanion(BankContactsViewModel bankContactsViewModel, List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankContactsViewModel, "");
        SingleLiveEvent<BankContactsViewModelState> singleLiveEvent = bankContactsViewModel.WakelockPlusApiCompanion;
        Intrinsics.checkNotNull(list);
        singleLiveEvent.setValue(new BankContactsViewModelState.UpdateBankContactsList(list));
        boolean z = !list.isEmpty();
        if (z) {
            int i2 = ICustomTabsCallback + 39;
            ICustomTabsCallbackDefault = i2 % 128;
            int i3 = i2 % 2;
            ((SingleLiveEvent) IsEnabledMessage(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), -152379563, 152379567, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new Object[]{bankContactsViewModel})).setValue(Unit.INSTANCE);
        } else {
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            bankContactsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1().setValue(Unit.INSTANCE);
            int i4 = ICustomTabsCallback + 125;
            ICustomTabsCallbackDefault = i4 % 128;
            int i5 = i4 % 2;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(final br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterResultVO r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel.ICustomTabsCallbackDefault
            int r1 = r1 + 67
            int r2 = r1 % 128
            br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel.ICustomTabsCallback = r2
            int r1 = r1 % r0
            r2 = 1
            java.lang.String r3 = ""
            r4 = 0
            if (r1 == 0) goto L20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
            java.util.List<br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact> r1 = r5.CoroutineDebuggingKt
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L5e
            goto L2e
        L20:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
            java.util.List<br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact> r1 = r5.CoroutineDebuggingKt
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r1 = r1 ^ r2
            if (r1 == 0) goto L5e
        L2e:
            br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel$$ExternalSyntheticLambda10 r1 = new br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel$$ExternalSyntheticLambda10
            r1.<init>()
            io.reactivex.Single r6 = io.reactivex.Single.fromCallable(r1)
            br.com.xpinc.financecomponenents.patterns.SchedulerFacade r1 = r5.IsEnabledMessage
            io.reactivex.Scheduler r1 = r1.ColorUtilsCompanion()
            io.reactivex.Single r6 = r6.subscribeOn(r1)
            br.com.xpinc.financecomponenents.patterns.SchedulerFacade r1 = r5.IsEnabledMessage
            io.reactivex.Scheduler r1 = r1.IsEnabledMessage()
            io.reactivex.Single r6 = r6.observeOn(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r3)
            br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel$$ExternalSyntheticLambda1 r1 = new br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel$$ExternalSyntheticLambda1
            r1.<init>()
            io.reactivex.disposables.Disposable r6 = io.reactivex.rxkotlin.SubscribersKt.subscribeBy$default(r6, r4, r1, r2, r4)
            io.reactivex.disposables.CompositeDisposable r1 = r5.getCompositeDisposable()
            io.reactivex.rxkotlin.DisposableKt.addTo(r6, r1)
        L5e:
            int r6 = br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel.ICustomTabsCallback
            int r6 = r6 + 39
            int r1 = r6 % 128
            br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel.ICustomTabsCallbackDefault = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L6a
            return
        L6a:
            r4.hashCode()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel.IsEnabledMessageCompanion(br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterResultVO):void");
    }

    public final void IsEnabledMessage(BankContact p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.WakelockPlusApiCompanion.setValue(new BankContactsViewModelState.OnBankContactClick(p0));
        int i2 = ICustomTabsCallback + 121;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void ColorUtils(LobbyNavigation p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 101;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof LobbyNavigation.UsingPixHandler) {
            this.Messages_gKt.setValue(new LobbyNavigationState.NavigateUsingPixHandler(((LobbyNavigation.UsingPixHandler) p0).getNavType()));
            return;
        }
        if (!(p0 instanceof LobbyNavigation.UsingDeeplink)) {
            throw new NoWhenBranchMatchedException();
        }
        this.Messages_gKt.setValue(new LobbyNavigationState.NavigateUsingDeeplink(((LobbyNavigation.UsingDeeplink) p0).getDeeplink()));
        int i4 = ICustomTabsCallback + 121;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0024, code lost:
    
        if (r5.isEmpty() != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003d, code lost:
    
        if ((!r5.isEmpty()) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003f, code lost:
    
        r4.WakelockPlusApiCompanion.setValue(new br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModelState.UpdateBankContactsList(r4.CoroutineDebuggingKt));
        r4.ToggleMessageCompanion.setValue(1);
        r5 = br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel.ICustomTabsCallbackDefault + 5;
        br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel.ICustomTabsCallback = r5 % 128;
        r5 = r5 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
    
        r4.ToggleMessageCompanion.setValue(3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion(br.com.xpinc.financeui.bankcontacts.contacts.domain.model.UserBankContacts r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel.ICustomTabsCallback
            int r1 = r1 + 105
            int r2 = r1 % 128
            br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel.ICustomTabsCallbackDefault = r2
            int r1 = r1 % r0
            r2 = 1
            if (r1 != 0) goto L27
            br.com.xpinc.financeui.bankcontacts.contacts.presentation.analytics.IBankContactsAnalytics r1 = r4.ColorUtilsCompanion
            java.util.List r3 = r5.getErrorContacts()
            r1.ColorUtils(r3)
            java.util.List r5 = r5.getAvailableContacts()
            r4.CoroutineDebuggingKt = r5
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L5e
            goto L3f
        L27:
            br.com.xpinc.financeui.bankcontacts.contacts.presentation.analytics.IBankContactsAnalytics r1 = r4.ColorUtilsCompanion
            java.util.List r3 = r5.getErrorContacts()
            r1.ColorUtils(r3)
            java.util.List r5 = r5.getAvailableContacts()
            r4.CoroutineDebuggingKt = r5
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            r5 = r5 ^ r2
            if (r5 == 0) goto L5e
        L3f:
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModelState> r5 = r4.WakelockPlusApiCompanion
            br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModelState$UpdateBankContactsList r1 = new br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModelState$UpdateBankContactsList
            java.util.List<br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact> r3 = r4.CoroutineDebuggingKt
            r1.<init>(r3)
            r5.setValue(r1)
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<java.lang.Integer> r5 = r4.ToggleMessageCompanion
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            r5.setValue(r1)
            int r5 = br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel.ICustomTabsCallbackDefault
            int r5 = r5 + 5
            int r1 = r5 % 128
            br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel.ICustomTabsCallback = r1
            int r5 = r5 % r0
            return
        L5e:
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<java.lang.Integer> r5 = r4.ToggleMessageCompanion
            r0 = 3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5.setValue(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel.ColorUtilsCompanion(br.com.xpinc.financeui.bankcontacts.contacts.domain.model.UserBankContacts):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final java.util.List IsEnabledMessage(br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel r8, br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterResultVO r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            java.util.List<br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact> r8 = r8.CoroutineDebuggingKt
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Iterator r8 = r8.iterator()
            int r3 = br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel.ICustomTabsCallbackDefault
            int r3 = r3 + 3
            int r4 = r3 % 128
            br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel.ICustomTabsCallback = r4
            int r3 = r3 % r0
        L23:
            boolean r3 = r8.hasNext()
            if (r3 == 0) goto L73
            int r3 = br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel.ICustomTabsCallbackDefault
            int r3 = r3 + 3
            int r4 = r3 % 128
            br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel.ICustomTabsCallback = r4
            int r3 = r3 % r0
            java.lang.Object r3 = r8.next()
            r4 = r3
            br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact r4 = (br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact) r4
            java.lang.String r4 = r4.getName()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            java.lang.String r4 = br.com.xpinc.finance.extensions.FinanceStringExtKt.FlutterError(r4)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            java.lang.String r5 = r9.getQuery()
            if (r5 == 0) goto L5c
            int r6 = br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel.ICustomTabsCallbackDefault
            int r6 = r6 + 25
            int r7 = r6 % 128
            br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel.ICustomTabsCallback = r7
            int r6 = r6 % r0
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            java.lang.String r5 = br.com.xpinc.finance.extensions.FinanceStringExtKt.FlutterError(r5)
            if (r5 != 0) goto L5d
        L5c:
            r5 = r1
        L5d:
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r6 = 1
            boolean r4 = kotlin.text.StringsKt.contains(r4, r5, r6)
            if (r4 == 0) goto L23
            int r4 = br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel.ICustomTabsCallbackDefault
            int r4 = r4 + 111
            int r5 = r4 % 128
            br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel.ICustomTabsCallback = r5
            int r4 = r4 % r0
            r2.add(r3)
            goto L23
        L73:
            java.util.List r2 = (java.util.List) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel.IsEnabledMessage(br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel, br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterResultVO):java.util.List");
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        BankContactsViewModel bankContactsViewModel = (BankContactsViewModel) objArr[0];
        List list = (List) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 101;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(bankContactsViewModel, list);
        int i4 = ICustomTabsCallbackDefault + 61;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 5;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            return CoroutineDebuggingKt();
        }
        CoroutineDebuggingKt();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 91;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) IsEnabledMessage(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), -1694293163, 1694293164, iIsEnabledMessageCompanion2, iIsEnabledMessageCompanion, new Object[0]);
        int i4 = ICustomTabsCallback + 89;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 97 / 0;
        }
        return singleLiveEvent;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        BankContactsViewModel bankContactsViewModel = (BankContactsViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault;
        int i3 = i2 + 113;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        SingleLiveEvent<LobbyNavigationState> singleLiveEvent = bankContactsViewModel.Messages_gKt;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 67;
        ICustomTabsCallback = i5 % 128;
        if (i5 % 2 == 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    public final SingleLiveEvent<BankContactsViewModelState> WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 119;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return this.WakelockPlusApiCompanion;
        }
        throw null;
    }

    public final SingleLiveEvent<Unit> WakelockPlusApiCompanionExternalSyntheticLambda0() {
        Object[] objArr = {this};
        return (SingleLiveEvent) IsEnabledMessage(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), -152379563, 152379567, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), objArr);
    }

    public final SingleLiveEvent<LobbyNavigationState> ArtificialStackFrames() {
        Object[] objArr = {this};
        return (SingleLiveEvent) IsEnabledMessage(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), 2053397373, -2053397373, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), objArr);
    }

    public final MutableLiveData<HeaderLobbyOptionsVO> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 85;
        int i3 = i2 % 128;
        ICustomTabsCallbackDefault = i3;
        int i4 = i2 % 2;
        MutableLiveData<HeaderLobbyOptionsVO> mutableLiveData = this.WakelockPlusApi;
        int i5 = i3 + 57;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final SingleLiveEvent<Integer> WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 49;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        int i4 = i2 % 2;
        SingleLiveEvent<Integer> singleLiveEvent = this.ToggleMessageCompanion;
        int i5 = i3 + 15;
        ICustomTabsCallbackDefault = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 12 / 0;
        }
        return singleLiveEvent;
    }

    private static final Unit IsEnabledMessage(BankContactsViewModel bankContactsViewModel, Throwable th) {
        Object[] objArr = {bankContactsViewModel, th};
        return (Unit) IsEnabledMessage(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), 99730226, -99730221, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), objArr);
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        IsEnabledMessage(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), -836099566, 836099573, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, new Object[]{function1, obj});
    }

    private static final SingleLiveEvent _CREATION() {
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        return (SingleLiveEvent) IsEnabledMessage(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), -1694293163, 1694293164, iIsEnabledMessageCompanion2, iIsEnabledMessageCompanion, new Object[0]);
    }

    static {
        int i = _CREATION + 33;
        CoroutineDebuggingKt = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 9;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventICustomTabsCallbackStubProxy = ICustomTabsCallbackStubProxy();
        int i4 = ICustomTabsCallback + 95;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventICustomTabsCallbackStubProxy;
    }

    public static /* synthetic */ SingleLiveEvent FlutterError() {
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        return (SingleLiveEvent) IsEnabledMessage(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), -424860078, 424860081, iIsEnabledMessageCompanion2, iIsEnabledMessageCompanion, new Object[0]);
    }

    public static /* synthetic */ Unit FlutterError(BankContactsViewModel bankContactsViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 17;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(bankContactsViewModel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(bankContactsViewModel);
        int i3 = ICustomTabsCallback + 89;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ SingleLiveEvent ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 27;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventICustomTabsCallbackDefault = ICustomTabsCallbackDefault();
        int i4 = ICustomTabsCallbackDefault + 47;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventICustomTabsCallbackDefault;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(BankContactsViewModel bankContactsViewModel, UserBankContacts userBankContacts) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 63;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(bankContactsViewModel, userBankContacts);
        if (i3 != 0) {
            int i4 = 51 / 0;
        }
        int i5 = ICustomTabsCallback + 27;
        ICustomTabsCallbackDefault = i5 % 128;
        int i6 = i5 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 95;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventICustomTabsServiceDefault = ICustomTabsServiceDefault();
        int i4 = ICustomTabsCallbackDefault + 43;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventICustomTabsServiceDefault;
    }

    public static /* synthetic */ Unit FlutterError(BankContactsViewModel bankContactsViewModel, List list) {
        Object[] objArr = {bankContactsViewModel, list};
        return (Unit) IsEnabledMessage(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), 154571084, -154571078, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), objArr);
    }

    public static /* synthetic */ List IsEnabledMessageCompanion(BankContactsViewModel bankContactsViewModel, SomaXpSimpleFilterResultVO somaXpSimpleFilterResultVO) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 1;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        List listIsEnabledMessage = IsEnabledMessage(bankContactsViewModel, somaXpSimpleFilterResultVO);
        int i4 = ICustomTabsCallback + 39;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return listIsEnabledMessage;
    }

    public static /* synthetic */ SingleLiveEvent ColorUtils() {
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        return (SingleLiveEvent) IsEnabledMessage(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), 1730906017, -1730906015, iIsEnabledMessageCompanion2, iIsEnabledMessageCompanion, new Object[0]);
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 93;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        IsEnabledMessage(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), -836099566, 836099573, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, new Object[]{function1, obj});
        int i4 = ICustomTabsCallbackDefault + 115;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit FlutterError(BankContactsViewModel bankContactsViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 85;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        Unit unit = (Unit) IsEnabledMessage(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), 99730226, -99730221, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, new Object[]{bankContactsViewModel, th});
        int i4 = ICustomTabsCallback + 31;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 78 / 0;
        }
        return unit;
    }
}
