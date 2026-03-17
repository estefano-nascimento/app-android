package br.com.xpinc.finance.digitalaccount.home.domain.interactor;

import br.com.xpinc.finance.digitalaccount.home.data.model.InvestmentAccountWidgetPortfolio;
import br.com.xpinc.finance.digitalaccount.home.data.repository.IDigitalAccountHomeRepository;
import br.com.xpinc.finance.digitalaccount.home.domain.delegate.IDigitalAccountStateDelegate;
import br.com.xpinc.finance.digitalaccount.home.domain.mapper.IOverdraftMapper;
import br.com.xpinc.finance.digitalaccount.home.domain.mapper.IToInvestmentAccountWidgetPortfolioMapper;
import br.com.xpinc.finance.digitalaccount.home.domain.model.DigitalAccountState;
import br.com.xpinc.finance.digitalaccount.home.domain.model.Overdraft;
import br.com.xpinc.finance.digitalaccount.home.domain.pattern.IClipboardStrategy;
import br.com.xpinc.finance.digitalaccount.home.domain.pattern.IDigitalAccountHomeSectionFactory;
import br.com.xpinc.finance.digitalaccount.home.presentation.pattern.clipboard.ClipboardData;
import br.com.xpinc.finance.digitalaccount.service.model.DebitCardStatusResponse;
import br.com.xpinc.finance.digitalaccount.service.model.DigitalAccountDataResponse;
import br.com.xpinc.finance.digitalaccount.service.model.OverdraftResponse;
import br.com.xpinc.finance.digitalaccount.service.model.PortabilityWidgetDataResponse;
import br.com.xpinc.finance.financecomponents.allowlist.debitcard.IDebitCardFeatureFlag;
import br.com.xpinc.finance.financecomponents.allowlist.directdebit.IDirectDebitFeatureFlag;
import br.com.xpinc.finance.financecomponents.allowlist.insurance.IInsuranceFeatureFlag;
import br.com.xpinc.finance.financecomponents.allowlist.payment.IVehicularDebitsFeatureFlag;
import br.com.xpinc.finance.investment.account.shared.portfolio.FinancePortfolioProviderUseCase;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.shared.model.DebitCardStatus;
import br.com.xpinc.financecomponenents.patterns.HomeDeeplink;
import br.com.xpinc.financecomponenents.patterns.IDeeplinkFactory;
import br.com.xpinc.financecomponenents.patterns.IEyeToggleCommand;
import br.com.xpinc.financecomponenents.patterns.IShowDisclaimerStrategy;
import br.com.xpinc.financecomponenents.recycler.home.model.IHomeSection;
import br.com.xpinc.mobile.commons.flavor.Flavor;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.model.UserPortfolio;
import br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0081\u0001\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0002\u0012\u0006\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0004\b'\u0010(J\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*2\u0006\u0010\u0006\u001a\u00020)H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u00100\u001a\f\u0012\b\u0012\u0006*\u00020/0/0.H\u0016¢\u0006\u0004\b0\u00101J\u001b\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000203020*H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\"H\u0016¢\u0006\u0004\b6\u0010$J\u0015\u00108\u001a\b\u0012\u0004\u0012\u0002070*H\u0016¢\u0006\u0004\b8\u00105J\u0015\u0010:\u001a\b\u0012\u0004\u0012\u0002090*H\u0016¢\u0006\u0004\b:\u00105JA\u0010'\u001a\b\u0012\u0004\u0012\u000203022\u0006\u0010\u0006\u001a\u00020+2\u0006\u0010\b\u001a\u00020+2\b\u0010\n\u001a\u0004\u0018\u00010;2\b\u0010\f\u001a\u0004\u0018\u00010<2\u0006\u0010\u000e\u001a\u000207H\u0002¢\u0006\u0004\b'\u0010=J\u001f\u0010>\u001a\b\u0012\u0004\u0012\u000203022\b\u0010\u0006\u001a\u0004\u0018\u00010<H\u0002¢\u0006\u0004\b>\u0010?J\u0010\u0010,\u001a\u00020@H\u0096\u0001¢\u0006\u0004\b,\u0010AJ\u0016\u0010C\u001a\b\u0012\u0004\u0012\u0002070BH\u0096\u0001¢\u0006\u0004\bC\u0010DJ\u0010\u0010E\u001a\u00020\"H\u0096\u0001¢\u0006\u0004\bE\u0010$J\u0016\u0010>\u001a\b\u0012\u0004\u0012\u00020F0.H\u0096\u0001¢\u0006\u0004\b>\u00101J\u0018\u00106\u001a\u00020\"2\u0006\u0010\u0006\u001a\u000207H\u0096\u0001¢\u0006\u0004\b6\u0010GJ\u0016\u0010H\u001a\b\u0012\u0004\u0012\u0002070*H\u0096\u0001¢\u0006\u0004\bH\u00105R\u0014\u0010,\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u00106\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u00104\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010MR\u0014\u0010'\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010NR\u0014\u0010>\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010OR\u0014\u0010E\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010PR\u0014\u00100\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010QR\u0014\u00108\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010RR\u0014\u0010:\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010SR\u0014\u0010C\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010TR\u0014\u0010K\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010#\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010W"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/interactor/DigitalAccountHomeInteractor;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/interactor/IDigitalAccountHomeInteractor;", "Lbr/com/xpinc/financecomponenents/patterns/IEyeToggleCommand;", "Lbr/com/xpinc/financecomponenents/patterns/IShowDisclaimerStrategy;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/IDigitalAccountStateDelegate;", "Lbr/com/xpinc/finance/investment/account/shared/portfolio/FinancePortfolioProviderUseCase;", "p0", "Lbr/com/xpinc/finance/digitalaccount/home/data/repository/IDigitalAccountHomeRepository;", "p1", "Lbr/com/xpinc/finance/digitalaccount/home/domain/pattern/IDigitalAccountHomeSectionFactory;", "p2", "Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/IToInvestmentAccountWidgetPortfolioMapper;", "p3", "Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/IOverdraftMapper;", "p4", "Lbr/com/xpinc/financecomponenents/patterns/IDeeplinkFactory;", "p5", "Lbr/com/xpinc/finance/digitalaccount/home/domain/pattern/IClipboardStrategy;", "p6", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "p7", "Lbr/com/xpinc/finance/financecomponents/allowlist/debitcard/IDebitCardFeatureFlag;", "p8", "Lbr/com/xpinc/finance/financecomponents/allowlist/directdebit/IDirectDebitFeatureFlag;", "p9", "Lbr/com/xpinc/finance/financecomponents/allowlist/payment/IVehicularDebitsFeatureFlag;", "p10", "Lbr/com/xpinc/finance/financecomponents/allowlist/insurance/IInsuranceFeatureFlag;", "p11", "p12", "p13", "p14", "<init>", "(Lbr/com/xpinc/finance/investment/account/shared/portfolio/FinancePortfolioProviderUseCase;Lbr/com/xpinc/finance/digitalaccount/home/data/repository/IDigitalAccountHomeRepository;Lbr/com/xpinc/finance/digitalaccount/home/domain/pattern/IDigitalAccountHomeSectionFactory;Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/IToInvestmentAccountWidgetPortfolioMapper;Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/IOverdraftMapper;Lbr/com/xpinc/financecomponenents/patterns/IDeeplinkFactory;Lbr/com/xpinc/finance/digitalaccount/home/domain/pattern/IClipboardStrategy;Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;Lbr/com/xpinc/finance/financecomponents/allowlist/debitcard/IDebitCardFeatureFlag;Lbr/com/xpinc/finance/financecomponents/allowlist/directdebit/IDirectDebitFeatureFlag;Lbr/com/xpinc/finance/financecomponents/allowlist/payment/IVehicularDebitsFeatureFlag;Lbr/com/xpinc/finance/financecomponents/allowlist/insurance/IInsuranceFeatureFlag;Lbr/com/xpinc/financecomponenents/patterns/IShowDisclaimerStrategy;Lbr/com/xpinc/financecomponenents/patterns/IEyeToggleCommand;Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/IDigitalAccountStateDelegate;)V", "Lio/reactivex/Completable;", "WakelockPlusApiCompanioncodec2", "()Lio/reactivex/Completable;", "Lio/reactivex/Maybe;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/ClipboardData;", "ColorUtils", "()Lio/reactivex/Maybe;", "Lbr/com/xpinc/financecomponenents/patterns/HomeDeeplink;", "Lio/reactivex/Single;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/financecomponenents/patterns/HomeDeeplink;)Lio/reactivex/Single;", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/finance/digitalaccount/home/data/model/InvestmentAccountWidgetPortfolio;", "ToggleMessageCompanion", "()Lio/reactivex/Flowable;", "", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSection;", "IsEnabledMessage", "()Lio/reactivex/Single;", "IsEnabledMessageCompanion", "", "WakelockPlusApi", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/Overdraft;", "Messages_gKt", "Lbr/com/xpinc/finance/digitalaccount/service/model/DebitCardStatusResponse;", "Lbr/com/xpinc/finance/digitalaccount/service/model/PortabilityWidgetDataResponse;", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/digitalaccount/service/model/DebitCardStatusResponse;Lbr/com/xpinc/finance/digitalaccount/service/model/PortabilityWidgetDataResponse;Z)Ljava/util/List;", "FlutterError", "(Lbr/com/xpinc/finance/digitalaccount/service/model/PortabilityWidgetDataResponse;)Ljava/util/List;", "", "()V", "Lio/reactivex/Observable;", "WakelockPlusApiCompanion", "()Lio/reactivex/Observable;", "ToggleMessage", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/DigitalAccountState;", "(Z)Lio/reactivex/Completable;", "WakelockPlusApiCodec", "ArtificialStackFrames", "Lbr/com/xpinc/finance/investment/account/shared/portfolio/FinancePortfolioProviderUseCase;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lbr/com/xpinc/finance/digitalaccount/home/data/repository/IDigitalAccountHomeRepository;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/pattern/IDigitalAccountHomeSectionFactory;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/IToInvestmentAccountWidgetPortfolioMapper;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/IOverdraftMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IDeeplinkFactory;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/pattern/IClipboardStrategy;", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "Lbr/com/xpinc/finance/financecomponents/allowlist/debitcard/IDebitCardFeatureFlag;", "Lbr/com/xpinc/finance/financecomponents/allowlist/directdebit/IDirectDebitFeatureFlag;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/xpinc/finance/financecomponents/allowlist/payment/IVehicularDebitsFeatureFlag;", "Lbr/com/xpinc/finance/financecomponents/allowlist/insurance/IInsuranceFeatureFlag;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountHomeInteractor implements IDigitalAccountHomeInteractor, IEyeToggleCommand, IShowDisclaimerStrategy, IDigitalAccountStateDelegate {
    private static int ICustomTabsCallbackDefault = 0;
    private static int _BOUNDARY = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final FinancePortfolioProviderUseCase ColorUtilsCompanion;
    private final /* synthetic */ IEyeToggleCommand ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IDebitCardFeatureFlag Messages_gKt;
    private final /* synthetic */ IDigitalAccountStateDelegate FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IClipboardStrategy ToggleMessageCompanion;
    private final /* synthetic */ IShowDisclaimerStrategy IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final IDigitalAccountHomeSectionFactory IsEnabledMessage;
    private final IDeeplinkFactory ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final IOverdraftMapper FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final IInsuranceFeatureFlag WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final IToInvestmentAccountWidgetPortfolioMapper ColorUtils;
    private final IDirectDebitFeatureFlag WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final IVehicularDebitsFeatureFlag WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final IDigitalAccountHomeRepository IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final SelectedFlavor WakelockPlusApi;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~(i7 | i3);
        int i9 = ~i5;
        int i10 = (~(i9 | i2)) | i8;
        int i11 = ~i3;
        int i12 = i11 | i2;
        int i13 = i10 | (~i12);
        int i14 = i7 | i5;
        int i15 = i8 | (~i14);
        int i16 = (~(i3 | i14)) | (~(i7 | i9 | i11)) | (~(i12 | i5));
        int i17 = i2 + i5 + i4 + ((-1254723898) * i) + ((-1667789834) * i6);
        int i18 = i17 * i17;
        int i19 = ((-534547663) * i2) + 1379663872 + ((-481802647) * i5) + ((-17581672) * i13) + (35163344 * i15) + (17581672 * i16) + ((-499384320) * i4) + ((-1033371648) * i) + ((-106430464) * i6) + (1552875520 * i18);
        int i20 = ((i2 * (-402395399)) - 1316031342) + (i5 * (-402392591)) + (i13 * (-936)) + (i15 * 1872) + (i16 * 936) + (i4 * (-402393527)) + (i * (-1219896714)) + (i6 * (-610841306)) + (i18 * (-825819136));
        switch (i19 + (i20 * i20 * (-1063190528))) {
            case 1:
                return ColorUtilsCompanion(objArr);
            case 2:
                return ColorUtils(objArr);
            case 3:
                return FlutterError(objArr);
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                DigitalAccountHomeInteractor digitalAccountHomeInteractor = (DigitalAccountHomeInteractor) objArr[0];
                int i21 = 2 % 2;
                int i22 = _BOUNDARY + 61;
                ICustomTabsCallbackDefault = i22 % 128;
                int i23 = i22 % 2;
                Completable completableColorUtils = digitalAccountHomeInteractor.ColorUtilsCompanion.ColorUtils();
                int i24 = ICustomTabsCallbackDefault + 87;
                _BOUNDARY = i24 % 128;
                int i25 = i24 % 2;
                return completableColorUtils;
            case 6:
                return WakelockPlusApiCompanion(objArr);
            default:
                return IsEnabledMessage(objArr);
        }
    }

    @Inject
    public DigitalAccountHomeInteractor(FinancePortfolioProviderUseCase financePortfolioProviderUseCase, IDigitalAccountHomeRepository iDigitalAccountHomeRepository, IDigitalAccountHomeSectionFactory iDigitalAccountHomeSectionFactory, IToInvestmentAccountWidgetPortfolioMapper iToInvestmentAccountWidgetPortfolioMapper, IOverdraftMapper iOverdraftMapper, IDeeplinkFactory iDeeplinkFactory, IClipboardStrategy iClipboardStrategy, SelectedFlavor selectedFlavor, IDebitCardFeatureFlag iDebitCardFeatureFlag, IDirectDebitFeatureFlag iDirectDebitFeatureFlag, IVehicularDebitsFeatureFlag iVehicularDebitsFeatureFlag, IInsuranceFeatureFlag iInsuranceFeatureFlag, IShowDisclaimerStrategy iShowDisclaimerStrategy, IEyeToggleCommand iEyeToggleCommand, IDigitalAccountStateDelegate iDigitalAccountStateDelegate) {
        Intrinsics.checkNotNullParameter(financePortfolioProviderUseCase, "");
        Intrinsics.checkNotNullParameter(iDigitalAccountHomeRepository, "");
        Intrinsics.checkNotNullParameter(iDigitalAccountHomeSectionFactory, "");
        Intrinsics.checkNotNullParameter(iToInvestmentAccountWidgetPortfolioMapper, "");
        Intrinsics.checkNotNullParameter(iOverdraftMapper, "");
        Intrinsics.checkNotNullParameter(iDeeplinkFactory, "");
        Intrinsics.checkNotNullParameter(iClipboardStrategy, "");
        Intrinsics.checkNotNullParameter(selectedFlavor, "");
        Intrinsics.checkNotNullParameter(iDebitCardFeatureFlag, "");
        Intrinsics.checkNotNullParameter(iDirectDebitFeatureFlag, "");
        Intrinsics.checkNotNullParameter(iVehicularDebitsFeatureFlag, "");
        Intrinsics.checkNotNullParameter(iInsuranceFeatureFlag, "");
        Intrinsics.checkNotNullParameter(iShowDisclaimerStrategy, "");
        Intrinsics.checkNotNullParameter(iEyeToggleCommand, "");
        Intrinsics.checkNotNullParameter(iDigitalAccountStateDelegate, "");
        this.ColorUtils = iEyeToggleCommand;
        this.IsEnabledMessageCompanion = iShowDisclaimerStrategy;
        this.FlutterError = iDigitalAccountStateDelegate;
        this.ColorUtilsCompanion = financePortfolioProviderUseCase;
        this.IsEnabledMessageCompanion = iDigitalAccountHomeRepository;
        this.IsEnabledMessage = iDigitalAccountHomeSectionFactory;
        this.ColorUtils = iToInvestmentAccountWidgetPortfolioMapper;
        this.FlutterError = iOverdraftMapper;
        this.ToggleMessage = iDeeplinkFactory;
        this.ToggleMessageCompanion = iClipboardStrategy;
        this.WakelockPlusApi = selectedFlavor;
        this.Messages_gKt = iDebitCardFeatureFlag;
        this.WakelockPlusApiCompanion = iDirectDebitFeatureFlag;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = iVehicularDebitsFeatureFlag;
        this.WakelockPlusApiCompanioncodec2 = iInsuranceFeatureFlag;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.interactor.IDigitalAccountHomeInteractor
    public final Completable WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 41;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Completable completableDelay = Completable.complete().delay(7L, TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(completableDelay, "");
        int i4 = _BOUNDARY + 5;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return completableDelay;
    }

    private static final ClipboardData ColorUtils(DigitalAccountHomeInteractor digitalAccountHomeInteractor) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 85;
        ICustomTabsCallbackDefault = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountHomeInteractor, "");
            digitalAccountHomeInteractor.ToggleMessageCompanion.ColorUtilsCompanion();
            throw null;
        }
        Intrinsics.checkNotNullParameter(digitalAccountHomeInteractor, "");
        ClipboardData clipboardDataColorUtilsCompanion = digitalAccountHomeInteractor.ToggleMessageCompanion.ColorUtilsCompanion();
        int i3 = ICustomTabsCallbackDefault + 61;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 != 0) {
            return clipboardDataColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.interactor.IDigitalAccountHomeInteractor
    public final Maybe<ClipboardData> ColorUtils() {
        int i = 2 % 2;
        Maybe<ClipboardData> maybeFromCallable = Maybe.fromCallable(new Callable() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.interactor.DigitalAccountHomeInteractor$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                ClipboardData clipboardDataColorUtilsCompanion;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 1;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    clipboardDataColorUtilsCompanion = DigitalAccountHomeInteractor.ColorUtilsCompanion(this.IsEnabledMessage);
                    int i4 = 81 / 0;
                } else {
                    clipboardDataColorUtilsCompanion = DigitalAccountHomeInteractor.ColorUtilsCompanion(this.IsEnabledMessage);
                }
                int i5 = ColorUtils + 107;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return clipboardDataColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(maybeFromCallable, "");
        int i2 = _BOUNDARY + 101;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        return maybeFromCallable;
    }

    private static final String IsEnabledMessageCompanion(DigitalAccountHomeInteractor digitalAccountHomeInteractor, HomeDeeplink homeDeeplink) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 35;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(digitalAccountHomeInteractor, "");
            Intrinsics.checkNotNullParameter(homeDeeplink, "");
            digitalAccountHomeInteractor.ToggleMessage.ColorUtils(homeDeeplink);
            throw null;
        }
        Intrinsics.checkNotNullParameter(digitalAccountHomeInteractor, "");
        Intrinsics.checkNotNullParameter(homeDeeplink, "");
        String strColorUtils = digitalAccountHomeInteractor.ToggleMessage.ColorUtils(homeDeeplink);
        int i3 = _BOUNDARY + 47;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        return strColorUtils;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.interactor.IDigitalAccountHomeInteractor
    public final Single<String> ColorUtilsCompanion(final HomeDeeplink p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<String> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.interactor.DigitalAccountHomeInteractor$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 111;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                String strFlutterError = DigitalAccountHomeInteractor.FlutterError(this.IsEnabledMessageCompanion, p0);
                int i5 = IsEnabledMessage + 45;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 84 / 0;
                }
                return strFlutterError;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i2 = _BOUNDARY + 83;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            return singleFromCallable;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final InvestmentAccountWidgetPortfolio Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 103;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        InvestmentAccountWidgetPortfolio investmentAccountWidgetPortfolio = (InvestmentAccountWidgetPortfolio) function1.invoke(obj);
        int i4 = _BOUNDARY + 111;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            return investmentAccountWidgetPortfolio;
        }
        throw null;
    }

    private static final InvestmentAccountWidgetPortfolio IsEnabledMessageCompanion(DigitalAccountHomeInteractor digitalAccountHomeInteractor, Throwable th) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 107;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountHomeInteractor, "");
            Intrinsics.checkNotNullParameter(th, "");
            digitalAccountHomeInteractor.ColorUtils.IsEnabledMessage();
            throw null;
        }
        Intrinsics.checkNotNullParameter(digitalAccountHomeInteractor, "");
        Intrinsics.checkNotNullParameter(th, "");
        InvestmentAccountWidgetPortfolio investmentAccountWidgetPortfolioIsEnabledMessage = digitalAccountHomeInteractor.ColorUtils.IsEnabledMessage();
        int i3 = ICustomTabsCallbackDefault + 91;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 != 0) {
            return investmentAccountWidgetPortfolioIsEnabledMessage;
        }
        throw null;
    }

    private static final InvestmentAccountWidgetPortfolio WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 5;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (InvestmentAccountWidgetPortfolio) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        InvestmentAccountWidgetPortfolio investmentAccountWidgetPortfolio = (InvestmentAccountWidgetPortfolio) function1.invoke(obj);
        int i3 = 87 / 0;
        return investmentAccountWidgetPortfolio;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.interactor.IDigitalAccountHomeInteractor
    public final Flowable<InvestmentAccountWidgetPortfolio> ToggleMessageCompanion() {
        int i = 2 % 2;
        Flowable<UserPortfolio> flowableIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage();
        final DigitalAccountHomeInteractor$observePortfolioChanges$1 digitalAccountHomeInteractor$observePortfolioChanges$1 = new DigitalAccountHomeInteractor$observePortfolioChanges$1(this.ColorUtils);
        Flowable<R> map = flowableIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.interactor.DigitalAccountHomeInteractor$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 41;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountWidgetPortfolio investmentAccountWidgetPortfolioFlutterError = DigitalAccountHomeInteractor.FlutterError(digitalAccountHomeInteractor$observePortfolioChanges$1, obj);
                int i5 = FlutterError + 29;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return investmentAccountWidgetPortfolioFlutterError;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.interactor.DigitalAccountHomeInteractor$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 29;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    return (InvestmentAccountWidgetPortfolio) DigitalAccountHomeInteractor.IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -227137998, new Object[]{this.ColorUtils, (Throwable) obj}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 227138002, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
                }
                int i4 = 18 / 0;
                return (InvestmentAccountWidgetPortfolio) DigitalAccountHomeInteractor.IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -227137998, new Object[]{this.ColorUtils, (Throwable) obj}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 227138002, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
            }
        };
        Flowable<InvestmentAccountWidgetPortfolio> flowableOnErrorReturn = map.onErrorReturn(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.interactor.DigitalAccountHomeInteractor$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 109;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountWidgetPortfolio investmentAccountWidgetPortfolioIsEnabledMessageCompanion = DigitalAccountHomeInteractor.IsEnabledMessageCompanion(function1, obj);
                int i5 = IsEnabledMessageCompanion + 115;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return investmentAccountWidgetPortfolioIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableOnErrorReturn, "");
        int i2 = ICustomTabsCallbackDefault + 39;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        return flowableOnErrorReturn;
    }

    private static final List ToggleMessage(Function1 function1, Object obj) {
        List list;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 109;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            list = (List) function1.invoke(obj);
            int i3 = 30 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            list = (List) function1.invoke(obj);
        }
        int i4 = ICustomTabsCallbackDefault + 123;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.interactor.IDigitalAccountHomeInteractor
    public final Single<List<IHomeSection>> IsEnabledMessage() {
        int i = 2 % 2;
        Single<XPDigitalAccountBody<DigitalAccountDataResponse>> singleIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.interactor.DigitalAccountHomeInteractor$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 105;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return (List) DigitalAccountHomeInteractor.IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1048510396, new Object[]{this.FlutterError, (XPDigitalAccountBody) obj}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1048510397, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
                }
                throw null;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.interactor.DigitalAccountHomeInteractor$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 25;
                ColorUtilsCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    DigitalAccountHomeInteractor.IsEnabledMessage(function1, obj);
                    obj2.hashCode();
                    throw null;
                }
                List listIsEnabledMessage = DigitalAccountHomeInteractor.IsEnabledMessage(function1, obj);
                int i4 = IsEnabledMessage + 71;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return listIsEnabledMessage;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = _BOUNDARY + 71;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        int iOrdinal;
        boolean z;
        DigitalAccountHomeInteractor digitalAccountHomeInteractor = (DigitalAccountHomeInteractor) objArr[0];
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeInteractor, "");
        Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
        DigitalAccountDataResponse digitalAccountDataResponse = (DigitalAccountDataResponse) xPDigitalAccountBody.getResult();
        DebitCardStatusResponse debitStatus = digitalAccountDataResponse.getDebitStatus();
        if (debitStatus != null) {
            int i2 = ICustomTabsCallbackDefault + 37;
            _BOUNDARY = i2 % 128;
            if (i2 % 2 == 0) {
                debitStatus.ordinal();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iOrdinal = debitStatus.ordinal();
        } else {
            iOrdinal = -1;
        }
        IDebitCardFeatureFlag iDebitCardFeatureFlag = digitalAccountHomeInteractor.Messages_gKt;
        iDebitCardFeatureFlag.IsEnabledMessage(iOrdinal);
        DebitCardStatus.Companion companion = DebitCardStatus.INSTANCE;
        iDebitCardFeatureFlag.FlutterError(DebitCardStatus.Companion.ColorUtilsCompanion(iOrdinal) == DebitCardStatus.Active);
        if (digitalAccountDataResponse.getAvailableOverdraft() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            int i3 = _BOUNDARY + 93;
            ICustomTabsCallbackDefault = i3 % 128;
            int i4 = i3 % 2;
            z = true;
        } else {
            z = false;
        }
        return (List) IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1955975411, new Object[]{digitalAccountHomeInteractor, digitalAccountDataResponse.getBranch(), digitalAccountDataResponse.getBankAccount(), digitalAccountDataResponse.getDebitStatus(), ((DigitalAccountDataResponse) xPDigitalAccountBody.getResult()).getPortabilityInfo(), Boolean.valueOf(z)}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1955975411, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
    }

    private static final Boolean IsEnabledMessageCompanion(XPDigitalAccountBody xPDigitalAccountBody) {
        boolean z;
        int i = 2 % 2;
        int i2 = _BOUNDARY + 109;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
        if (((DigitalAccountDataResponse) xPDigitalAccountBody.getResult()).getDebitStatus() != DebitCardStatusResponse.Inactive) {
            int i4 = _BOUNDARY;
            int i5 = i4 + 9;
            ICustomTabsCallbackDefault = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 77;
            ICustomTabsCallbackDefault = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 5 / 2;
            }
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    private static final Boolean WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 97;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Boolean) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i3 = 87 / 0;
        return bool;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.interactor.IDigitalAccountHomeInteractor
    public final Single<Boolean> WakelockPlusApi() {
        int i = 2 % 2;
        Single<XPDigitalAccountBody<DigitalAccountDataResponse>> singleIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.interactor.DigitalAccountHomeInteractor$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 123;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolColorUtilsCompanion = DigitalAccountHomeInteractor.ColorUtilsCompanion((XPDigitalAccountBody) obj);
                if (i4 != 0) {
                    int i5 = 98 / 0;
                }
                int i6 = ColorUtils + 75;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return boolColorUtilsCompanion;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.interactor.DigitalAccountHomeInteractor$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 97;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolColorUtils = DigitalAccountHomeInteractor.ColorUtils(function1, obj);
                int i5 = IsEnabledMessage + 81;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 40 / 0;
                }
                return boolColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ICustomTabsCallbackDefault + 11;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Overdraft ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 111;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Overdraft overdraft = (Overdraft) function1.invoke(obj);
        int i4 = ICustomTabsCallbackDefault + 43;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return overdraft;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.interactor.IDigitalAccountHomeInteractor
    public final Single<Overdraft> Messages_gKt() {
        int i = 2 % 2;
        Single<OverdraftResponse> singleFlutterError = this.IsEnabledMessageCompanion.FlutterError();
        final DigitalAccountHomeInteractor$getOverdraft$1 digitalAccountHomeInteractor$getOverdraft$1 = new DigitalAccountHomeInteractor$getOverdraft$1(this.FlutterError);
        Single<Overdraft> singleOnErrorReturn = singleFlutterError.map(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.interactor.DigitalAccountHomeInteractor$$ExternalSyntheticLambda10
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 13;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    DigitalAccountHomeInteractor.ColorUtilsCompanion(digitalAccountHomeInteractor$getOverdraft$1, obj);
                    throw null;
                }
                Overdraft overdraftColorUtilsCompanion = DigitalAccountHomeInteractor.ColorUtilsCompanion(digitalAccountHomeInteractor$getOverdraft$1, obj);
                int i4 = ColorUtils + 57;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return overdraftColorUtilsCompanion;
            }
        }).onErrorReturn(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.interactor.DigitalAccountHomeInteractor$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 107;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Overdraft overdraft = (Overdraft) DigitalAccountHomeInteractor.IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1413514537, new Object[]{this.IsEnabledMessage, (Throwable) obj}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1413514534, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
                int i4 = ColorUtilsCompanion + 47;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return overdraft;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleOnErrorReturn, "");
        int i2 = _BOUNDARY + 13;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        return singleOnErrorReturn;
    }

    private static final Overdraft ColorUtilsCompanion(DigitalAccountHomeInteractor digitalAccountHomeInteractor, Throwable th) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 79;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(digitalAccountHomeInteractor, "");
            Intrinsics.checkNotNullParameter(th, "");
            return digitalAccountHomeInteractor.FlutterError.FlutterError();
        }
        Intrinsics.checkNotNullParameter(digitalAccountHomeInteractor, "");
        Intrinsics.checkNotNullParameter(th, "");
        digitalAccountHomeInteractor.FlutterError.FlutterError();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        DigitalAccountHomeInteractor digitalAccountHomeInteractor = (DigitalAccountHomeInteractor) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        DebitCardStatusResponse debitCardStatusResponse = (DebitCardStatusResponse) objArr[3];
        PortabilityWidgetDataResponse portabilityWidgetDataResponse = (PortabilityWidgetDataResponse) objArr[4];
        boolean zBooleanValue = ((Boolean) objArr[5]).booleanValue();
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        boolean z = debitCardStatusResponse == DebitCardStatusResponse.Inactive;
        boolean z2 = debitCardStatusResponse == DebitCardStatusResponse.Active;
        boolean zFlutterError = digitalAccountHomeInteractor.WakelockPlusApiCompanioncodec2.FlutterError();
        arrayList.addAll(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) digitalAccountHomeInteractor.IsEnabledMessage.ColorUtilsCompanion("shortcut"), (Iterable) digitalAccountHomeInteractor.IsEnabledMessage.ColorUtilsCompanion("last_transactions_section")), (Iterable) digitalAccountHomeInteractor.FlutterError(portabilityWidgetDataResponse)), (Iterable) digitalAccountHomeInteractor.IsEnabledMessage.ColorUtilsCompanion("service_title")), (Iterable) digitalAccountHomeInteractor.IsEnabledMessage.IsEnabledMessageCompanion(z2, digitalAccountHomeInteractor.WakelockPlusApiCompanion.ColorUtils(), digitalAccountHomeInteractor.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage(), zBooleanValue)), (Iterable) digitalAccountHomeInteractor.IsEnabledMessage.IsEnabledMessageCompanion(str, str2)));
        if (z) {
            arrayList.addAll(digitalAccountHomeInteractor.IsEnabledMessage.ColorUtilsCompanion("banner_section"));
        }
        if (zFlutterError) {
            int i2 = ICustomTabsCallbackDefault + 65;
            _BOUNDARY = i2 % 128;
            if (i2 % 2 == 0) {
                arrayList.addAll(digitalAccountHomeInteractor.IsEnabledMessage.FlutterError());
                int i3 = 1 / 0;
            } else {
                arrayList.addAll(digitalAccountHomeInteractor.IsEnabledMessage.FlutterError());
            }
        }
        if (digitalAccountHomeInteractor.WakelockPlusApi.IsEnabledMessage() == Flavor.WakelockPlusApiCompanioncodec2) {
            int i4 = _BOUNDARY + 107;
            ICustomTabsCallbackDefault = i4 % 128;
            int i5 = i4 % 2;
            arrayList.addAll(CollectionsKt.plus((Collection) digitalAccountHomeInteractor.IsEnabledMessage.ColorUtilsCompanion("assistance_title"), (Iterable) digitalAccountHomeInteractor.IsEnabledMessage.ColorUtilsCompanion("assistance")));
        }
        return arrayList;
    }

    private final List<IHomeSection> FlutterError(PortabilityWidgetDataResponse p0) {
        int i = 2 % 2;
        if (p0 == null) {
            return CollectionsKt.emptyList();
        }
        int i2 = ICustomTabsCallbackDefault + 17;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            p0.getStatus().getDescription().length();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (p0.getStatus().getDescription().length() <= 0) {
            int i3 = _BOUNDARY + 87;
            ICustomTabsCallbackDefault = i3 % 128;
            int i4 = i3 % 2;
            if (p0.getDaysLeft().length() <= 0) {
                List<IHomeSection> listEmptyList = CollectionsKt.emptyList();
                int i5 = _BOUNDARY + 73;
                ICustomTabsCallbackDefault = i5 % 128;
                if (i5 % 2 == 0) {
                    return listEmptyList;
                }
                int i6 = 3 % 5;
                return listEmptyList;
            }
        }
        return this.IsEnabledMessage.ColorUtilsCompanion(p0.getStatus().getDescription(), p0.getDaysLeft());
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        DigitalAccountHomeInteractor digitalAccountHomeInteractor = (DigitalAccountHomeInteractor) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 61;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountWidgetPortfolio investmentAccountWidgetPortfolioIsEnabledMessageCompanion = IsEnabledMessageCompanion(digitalAccountHomeInteractor, th);
        if (i3 == 0) {
            int i4 = 60 / 0;
        }
        int i5 = ICustomTabsCallbackDefault + 1;
        _BOUNDARY = i5 % 128;
        if (i5 % 2 != 0) {
            return investmentAccountWidgetPortfolioIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        DigitalAccountHomeInteractor digitalAccountHomeInteractor = (DigitalAccountHomeInteractor) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 125;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(digitalAccountHomeInteractor, th);
        }
        ColorUtilsCompanion(digitalAccountHomeInteractor, th);
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        DigitalAccountHomeInteractor digitalAccountHomeInteractor = (DigitalAccountHomeInteractor) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        int i2 = _BOUNDARY + 19;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Completable completableIsEnabledMessageCompanion = digitalAccountHomeInteractor.ColorUtils.IsEnabledMessageCompanion(zBooleanValue);
        int i4 = ICustomTabsCallbackDefault + 101;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return completableIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        DigitalAccountHomeInteractor digitalAccountHomeInteractor = (DigitalAccountHomeInteractor) objArr[0];
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) objArr[1];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 53;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        List list = (List) IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1237604456, new Object[]{digitalAccountHomeInteractor, xPDigitalAccountBody}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1237604462, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
        int i3 = ICustomTabsCallbackDefault + 111;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        return list;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IShowDisclaimerStrategy
    public final Single<Boolean> WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 49;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Single<Boolean> singleWakelockPlusApiCodec = this.IsEnabledMessageCompanion.WakelockPlusApiCodec();
        int i4 = ICustomTabsCallbackDefault + 51;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return singleWakelockPlusApiCodec;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IEyeToggleCommand
    public final Completable IsEnabledMessageCompanion(boolean p0) {
        return (Completable) IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1947593997, new Object[]{this, Boolean.valueOf(p0)}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1947593999, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.delegate.IDigitalAccountStateDelegate
    public final Flowable<DigitalAccountState> FlutterError() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 111;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        IDigitalAccountStateDelegate iDigitalAccountStateDelegate = this.FlutterError;
        if (i3 == 0) {
            return iDigitalAccountStateDelegate.FlutterError();
        }
        iDigitalAccountStateDelegate.FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IShowDisclaimerStrategy
    public final Completable ToggleMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 5;
        _BOUNDARY = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.ToggleMessage();
            throw null;
        }
        Completable completableToggleMessage = this.IsEnabledMessageCompanion.ToggleMessage();
        int i3 = ICustomTabsCallbackDefault + 79;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 != 0) {
            return completableToggleMessage;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IEyeToggleCommand
    public final Observable<Boolean> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 105;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Observable<Boolean> observableWakelockPlusApiCompanion = this.ColorUtils.WakelockPlusApiCompanion();
        if (i3 == 0) {
            int i4 = 19 / 0;
        }
        return observableWakelockPlusApiCompanion;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.interactor.IDigitalAccountHomeInteractor
    public final Completable IsEnabledMessageCompanion() {
        return (Completable) IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 263198508, new Object[]{this}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -263198503, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.delegate.IDigitalAccountStateDelegate
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 117;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            this.FlutterError.ColorUtilsCompanion();
            int i3 = 99 / 0;
        } else {
            this.FlutterError.ColorUtilsCompanion();
        }
        int i4 = _BOUNDARY + 89;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 62 / 0;
        }
    }

    private static final List FlutterError(DigitalAccountHomeInteractor digitalAccountHomeInteractor, XPDigitalAccountBody xPDigitalAccountBody) {
        return (List) IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1237604456, new Object[]{digitalAccountHomeInteractor, xPDigitalAccountBody}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1237604462, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
    }

    private final List<IHomeSection> ColorUtils(String p0, String p1, DebitCardStatusResponse p2, PortabilityWidgetDataResponse p3, boolean p4) {
        return (List) IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1955975411, new Object[]{this, p0, p1, p2, p3, Boolean.valueOf(p4)}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1955975411, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ InvestmentAccountWidgetPortfolio IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 79;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountWidgetPortfolio investmentAccountWidgetPortfolioWakelockPlusApi = WakelockPlusApi(function1, obj);
        int i4 = ICustomTabsCallbackDefault + 65;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountWidgetPortfolioWakelockPlusApi;
    }

    public static /* synthetic */ Overdraft FlutterError(DigitalAccountHomeInteractor digitalAccountHomeInteractor, Throwable th) {
        return (Overdraft) IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1413514537, new Object[]{digitalAccountHomeInteractor, th}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1413514534, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Boolean ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 103;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCompanion(function1, obj);
            throw null;
        }
        Boolean boolWakelockPlusApiCompanion = WakelockPlusApiCompanion(function1, obj);
        int i3 = _BOUNDARY + 81;
        ICustomTabsCallbackDefault = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 63 / 0;
        }
        return boolWakelockPlusApiCompanion;
    }

    public static /* synthetic */ List ColorUtilsCompanion(DigitalAccountHomeInteractor digitalAccountHomeInteractor, XPDigitalAccountBody xPDigitalAccountBody) {
        return (List) IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1048510396, new Object[]{digitalAccountHomeInteractor, xPDigitalAccountBody}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1048510397, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ String FlutterError(DigitalAccountHomeInteractor digitalAccountHomeInteractor, HomeDeeplink homeDeeplink) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 45;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(digitalAccountHomeInteractor, homeDeeplink);
        if (i3 == 0) {
            int i4 = 18 / 0;
        }
        int i5 = ICustomTabsCallbackDefault + 103;
        _BOUNDARY = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 43 / 0;
        }
        return strIsEnabledMessageCompanion;
    }

    public static /* synthetic */ List IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 43;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        List listToggleMessage = ToggleMessage(function1, obj);
        int i4 = _BOUNDARY + 121;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 95 / 0;
        }
        return listToggleMessage;
    }

    public static /* synthetic */ InvestmentAccountWidgetPortfolio IsEnabledMessage(DigitalAccountHomeInteractor digitalAccountHomeInteractor, Throwable th) {
        return (InvestmentAccountWidgetPortfolio) IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -227137998, new Object[]{digitalAccountHomeInteractor, th}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 227138002, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Boolean ColorUtilsCompanion(XPDigitalAccountBody xPDigitalAccountBody) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 47;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessageCompanion = IsEnabledMessageCompanion(xPDigitalAccountBody);
        int i4 = ICustomTabsCallbackDefault + 35;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 1 / 0;
        }
        return boolIsEnabledMessageCompanion;
    }

    public static /* synthetic */ InvestmentAccountWidgetPortfolio FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 37;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountWidgetPortfolio investmentAccountWidgetPortfolioMessages_gKt = Messages_gKt(function1, obj);
        int i4 = ICustomTabsCallbackDefault + 111;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return investmentAccountWidgetPortfolioMessages_gKt;
        }
        throw null;
    }

    public static /* synthetic */ Overdraft ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 113;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            return ToggleMessageCompanion(function1, obj);
        }
        ToggleMessageCompanion(function1, obj);
        throw null;
    }

    public static /* synthetic */ ClipboardData ColorUtilsCompanion(DigitalAccountHomeInteractor digitalAccountHomeInteractor) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 29;
        ICustomTabsCallbackDefault = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils(digitalAccountHomeInteractor);
            obj.hashCode();
            throw null;
        }
        ClipboardData clipboardDataColorUtils = ColorUtils(digitalAccountHomeInteractor);
        int i3 = ICustomTabsCallbackDefault + 59;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 != 0) {
            return clipboardDataColorUtils;
        }
        throw null;
    }
}
