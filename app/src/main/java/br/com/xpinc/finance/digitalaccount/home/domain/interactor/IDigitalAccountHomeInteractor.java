package br.com.xpinc.finance.digitalaccount.home.domain.interactor;

import br.com.xpinc.finance.digitalaccount.home.data.model.InvestmentAccountWidgetPortfolio;
import br.com.xpinc.finance.digitalaccount.home.domain.delegate.IDigitalAccountStateDelegate;
import br.com.xpinc.finance.digitalaccount.home.domain.model.Overdraft;
import br.com.xpinc.finance.digitalaccount.home.presentation.pattern.clipboard.ClipboardData;
import br.com.xpinc.financecomponenents.patterns.HomeDeeplink;
import br.com.xpinc.financecomponenents.patterns.IEyeToggleCommand;
import br.com.xpinc.financecomponenents.patterns.IShowDisclaimerStrategy;
import br.com.xpinc.financecomponenents.recycler.home.model.IHomeSection;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H&¢\u0006\u0004\b\u0015\u0010\u0006J\u001b\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\rH&¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\rH&¢\u0006\u0004\b\u001b\u0010\u0019J\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\rH&¢\u0006\u0004\b\u001d\u0010\u0019"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/interactor/IDigitalAccountHomeInteractor;", "Lbr/com/xpinc/financecomponenents/patterns/IEyeToggleCommand;", "Lbr/com/xpinc/financecomponenents/patterns/IShowDisclaimerStrategy;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/IDigitalAccountStateDelegate;", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "()Lio/reactivex/Completable;", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/finance/digitalaccount/home/data/model/InvestmentAccountWidgetPortfolio;", "ToggleMessageCompanion", "()Lio/reactivex/Flowable;", "Lbr/com/xpinc/financecomponenents/patterns/HomeDeeplink;", "p0", "Lio/reactivex/Single;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/financecomponenents/patterns/HomeDeeplink;)Lio/reactivex/Single;", "Lio/reactivex/Maybe;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/ClipboardData;", "ColorUtils", "()Lio/reactivex/Maybe;", "WakelockPlusApiCompanioncodec2", "", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSection;", "IsEnabledMessage", "()Lio/reactivex/Single;", "", "WakelockPlusApi", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/Overdraft;", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IDigitalAccountHomeInteractor extends IEyeToggleCommand, IShowDisclaimerStrategy, IDigitalAccountStateDelegate {
    Maybe<ClipboardData> ColorUtils();

    Single<String> ColorUtilsCompanion(HomeDeeplink p0);

    Single<List<IHomeSection>> IsEnabledMessage();

    Completable IsEnabledMessageCompanion();

    Single<Overdraft> Messages_gKt();

    Flowable<InvestmentAccountWidgetPortfolio> ToggleMessageCompanion();

    Single<Boolean> WakelockPlusApi();

    Completable WakelockPlusApiCompanioncodec2();
}
