package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository;

import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountPortfolio;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomePortfolioRepository;
import br.com.xpinc.finance.investment.account.shared.portfolio.FinancePortfolioProviderUseCase;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.model.UserPortfolio;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/repository/InvestmentAccountHomePortfolioRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomePortfolioRepository;", "Lbr/com/xpinc/finance/investment/account/shared/portfolio/FinancePortfolioProviderUseCase;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/UserPortfolio;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;", "p1", "<init>", "(Lbr/com/xpinc/finance/investment/account/shared/portfolio/FinancePortfolioProviderUseCase;Lbr/com/xpinc/financecomponenents/patterns/IMapper;)V", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "()Lio/reactivex/Completable;", "Lio/reactivex/Observable;", "IsEnabledMessage", "()Lio/reactivex/Observable;", "ColorUtils", "Lbr/com/xpinc/finance/investment/account/shared/portfolio/FinancePortfolioProviderUseCase;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountHomePortfolioRepository implements IInvestmentAccountHomePortfolioRepository {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FinancePortfolioProviderUseCase IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IMapper<UserPortfolio, InvestmentAccountPortfolio> IsEnabledMessage;

    @Inject
    public InvestmentAccountHomePortfolioRepository(FinancePortfolioProviderUseCase financePortfolioProviderUseCase, IMapper<UserPortfolio, InvestmentAccountPortfolio> iMapper) {
        Intrinsics.checkNotNullParameter(financePortfolioProviderUseCase, "");
        Intrinsics.checkNotNullParameter(iMapper, "");
        this.IsEnabledMessageCompanion = financePortfolioProviderUseCase;
        this.IsEnabledMessage = iMapper;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomePortfolioRepository
    public final Completable IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Completable completableColorUtils = this.IsEnabledMessageCompanion.ColorUtils();
        int i4 = FlutterError + 111;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return completableColorUtils;
    }

    private static final InvestmentAccountPortfolio ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (InvestmentAccountPortfolio) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomePortfolioRepository
    public final Observable<InvestmentAccountPortfolio> IsEnabledMessage() {
        int i = 2 % 2;
        Flowable<UserPortfolio> flowableIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage();
        final InvestmentAccountHomePortfolioRepository$listenPortfolioChanges$1 investmentAccountHomePortfolioRepository$listenPortfolioChanges$1 = new InvestmentAccountHomePortfolioRepository$listenPortfolioChanges$1(this.IsEnabledMessage);
        Observable<InvestmentAccountPortfolio> observable = flowableIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository.InvestmentAccountHomePortfolioRepository$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 85;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountPortfolio investmentAccountPortfolioColorUtils = InvestmentAccountHomePortfolioRepository.ColorUtils(investmentAccountHomePortfolioRepository$listenPortfolioChanges$1, obj);
                int i5 = IsEnabledMessage + 1;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return investmentAccountPortfolioColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).toObservable();
        Intrinsics.checkNotNullExpressionValue(observable, "");
        int i2 = FlutterError + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return observable;
    }

    public static /* synthetic */ InvestmentAccountPortfolio ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountPortfolio investmentAccountPortfolioColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i4 = ColorUtilsCompanion + 109;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountPortfolioColorUtilsCompanion;
    }
}
