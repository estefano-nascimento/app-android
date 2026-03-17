package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository;

import br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler;
import br.com.xpinc.finance.digitalaccount.service.model.BannerResponse;
import br.com.xpinc.finance.digitalaccount.service.model.BannerTypeResponse;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountHomeBanner;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeBannerRepository;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/repository/InvestmentAccountHomeBannerRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeBannerRepository;", "Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p1", "<init>", "(Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountHomeBanner;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;", "IsEnabledMessage", "FlutterError", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountHomeBannerRepository implements IInvestmentAccountHomeBannerRepository {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SchedulerFacade ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IDigitalAccountRequestHandler IsEnabledMessage;

    @Inject
    public InvestmentAccountHomeBannerRepository(IDigitalAccountRequestHandler iDigitalAccountRequestHandler, SchedulerFacade schedulerFacade) {
        Intrinsics.checkNotNullParameter(iDigitalAccountRequestHandler, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        this.IsEnabledMessage = iDigitalAccountRequestHandler;
        this.ColorUtilsCompanion = schedulerFacade;
    }

    private static final InvestmentAccountHomeBanner FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        InvestmentAccountHomeBanner investmentAccountHomeBanner = (InvestmentAccountHomeBanner) function1.invoke(obj);
        int i4 = ColorUtils + 85;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountHomeBanner;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeBannerRepository
    public final Single<InvestmentAccountHomeBanner> ColorUtilsCompanion() {
        int i = 2 % 2;
        Single<BannerResponse> singleSubscribeOn = this.IsEnabledMessage.ColorUtils().subscribeOn(this.ColorUtilsCompanion.ColorUtils());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository.InvestmentAccountHomeBannerRepository$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 7;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeBanner investmentAccountHomeBannerFlutterError = InvestmentAccountHomeBannerRepository.FlutterError((BannerResponse) obj);
                int i5 = IsEnabledMessage + 23;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return investmentAccountHomeBannerFlutterError;
            }
        };
        Single map = singleSubscribeOn.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository.InvestmentAccountHomeBannerRepository$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 71;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeBanner investmentAccountHomeBannerIsEnabledMessage = InvestmentAccountHomeBannerRepository.IsEnabledMessage(function1, obj);
                int i5 = FlutterError + 15;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return investmentAccountHomeBannerIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtilsCompanion + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        throw null;
    }

    private static final InvestmentAccountHomeBanner IsEnabledMessage(BannerResponse bannerResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bannerResponse, "");
        switch (WhenMappings.$EnumSwitchMapping$0[bannerResponse.getBannerType().ordinal()]) {
            case 1:
                return InvestmentAccountHomeBanner.Gone;
            case 2:
                return InvestmentAccountHomeBanner.OfferAwaitingList;
            case 3:
                return InvestmentAccountHomeBanner.AlreadyInAwaitingList;
            case 4:
                InvestmentAccountHomeBanner investmentAccountHomeBanner = InvestmentAccountHomeBanner.Activation;
                int i2 = ColorUtilsCompanion + 15;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return investmentAccountHomeBanner;
            case 5:
                InvestmentAccountHomeBanner investmentAccountHomeBanner2 = InvestmentAccountHomeBanner.AlreadyActive;
                int i4 = ColorUtils + 53;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return investmentAccountHomeBanner2;
                }
                int i5 = 4 % 4;
                return investmentAccountHomeBanner2;
            case 6:
                return InvestmentAccountHomeBanner.Pending;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[BannerTypeResponse.values().length];
            try {
                iArr[BannerTypeResponse.Gone.ordinal()] = 1;
                int i = IsEnabledMessageCompanion + 35;
                ColorUtils = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BannerTypeResponse.OfferAwaitingList.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BannerTypeResponse.AlreadyInAwaitingList.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BannerTypeResponse.Activation.ordinal()] = 4;
                int i3 = ColorUtils + 35;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                int i5 = 2 % 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BannerTypeResponse.AlreadyActive.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[BannerTypeResponse.Pending.ordinal()] = 6;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ InvestmentAccountHomeBanner FlutterError(BannerResponse bannerResponse) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeBanner investmentAccountHomeBannerIsEnabledMessage = IsEnabledMessage(bannerResponse);
        int i4 = ColorUtilsCompanion + 47;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountHomeBannerIsEnabledMessage;
    }

    public static /* synthetic */ InvestmentAccountHomeBanner IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeBanner investmentAccountHomeBannerFlutterError = FlutterError(function1, obj);
        if (i3 == 0) {
            int i4 = 68 / 0;
        }
        int i5 = ColorUtils + 13;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return investmentAccountHomeBannerFlutterError;
        }
        throw null;
    }
}
