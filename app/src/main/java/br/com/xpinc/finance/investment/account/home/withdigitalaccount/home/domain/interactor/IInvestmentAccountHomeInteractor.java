package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor;

import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model.InvestmentAccountHomeNavigationToDigitalAccount;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model.InvestmentAccountPortfolio;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import br.com.xpinc.financecomponenents.patterns.HomeDeeplink;
import br.com.xpinc.financecomponenents.patterns.IEyeToggleCommand;
import br.com.xpinc.financecomponenents.patterns.IShowDisclaimerStrategy;
import br.com.xpinc.financecomponenents.recycler.home.model.IHomeSection;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.AccountBalanceResult;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0005H&¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u0005H&¢\u0006\u0004\b\u0007\u0010\u000bJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0005H&¢\u0006\u0004\b\u0015\u0010\u000bJ\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0012H&¢\u0006\u0004\b\u001a\u0010\u0014J\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0005H&¢\u0006\u0004\b\u001c\u0010\u000bJ\u000f\u0010\u001e\u001a\u00020\u001dH&¢\u0006\u0004\b\u001e\u0010\u001f"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/interactor/IInvestmentAccountHomeInteractor;", "Lbr/com/xpinc/financecomponenents/patterns/IEyeToggleCommand;", "Lbr/com/xpinc/financecomponenents/patterns/IShowDisclaimerStrategy;", "Lbr/com/xpinc/financecomponenents/patterns/HomeDeeplink;", "p0", "Lio/reactivex/Single;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/financecomponenents/patterns/HomeDeeplink;)Lio/reactivex/Single;", "", "WakelockPlusApi", "()Lio/reactivex/Single;", "", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSection;", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/model/InvestmentAccountPortfolio;", "ArtificialStackFrames", "()Lio/reactivex/Flowable;", "Lio/reactivex/Completable;", "FlutterError", "()Lio/reactivex/Completable;", "IsEnabledMessage", "Lio/reactivex/Observable;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalanceResult;", "ToggleMessageCompanion", "()Lio/reactivex/Observable;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "ColorUtils", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/model/InvestmentAccountHomeNavigationToDigitalAccount;", "Messages_gKt", "()Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/model/InvestmentAccountHomeNavigationToDigitalAccount;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IInvestmentAccountHomeInteractor extends IEyeToggleCommand, IShowDisclaimerStrategy {
    Flowable<InvestmentAccountPortfolio> ArtificialStackFrames();

    Single<FutureWithdrawalVO> ColorUtils();

    Single<List<IHomeSection>> ColorUtilsCompanion();

    Single<String> ColorUtilsCompanion(HomeDeeplink p0);

    Completable FlutterError();

    Single<Boolean> IsEnabledMessage();

    Completable IsEnabledMessageCompanion();

    InvestmentAccountHomeNavigationToDigitalAccount Messages_gKt();

    Observable<AccountBalanceResult> ToggleMessageCompanion();

    Single<Boolean> WakelockPlusApi();
}
