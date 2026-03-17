package br.com.xpinc.finance.digitalaccount.home.data.repository;

import br.com.xpinc.finance.digitalaccount.service.model.DigitalAccountDataResponse;
import br.com.xpinc.finance.digitalaccount.service.model.LastTransactionsResponse;
import br.com.xpinc.finance.digitalaccount.service.model.OverdraftResponse;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.AccountBalanceResult;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.FutureEntriesBalanceResult;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007H&¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0002H&¢\u0006\u0004\b\u0017\u0010\u0006J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00180\u0002H&¢\u0006\u0004\b\u0014\u0010\u0006J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0002H&¢\u0006\u0004\b\u001a\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/data/repository/IDigitalAccountHomeRepository;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/digitalaccount/service/model/DigitalAccountDataResponse;", "IsEnabledMessage", "()Lio/reactivex/Single;", "Lio/reactivex/Observable;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalanceResult;", "Messages_gKt", "()Lio/reactivex/Observable;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/FutureEntriesBalanceResult;", "WakelockPlusApi", "Lio/reactivex/Completable;", "ColorUtils", "()Lio/reactivex/Completable;", "", "p0", "p1", "Lio/reactivex/Flowable;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Flowable;", "Lbr/com/xpinc/finance/digitalaccount/service/model/LastTransactionsResponse;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/digitalaccount/service/model/OverdraftResponse;", "", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IDigitalAccountHomeRepository {
    Completable ColorUtils();

    Single<LastTransactionsResponse> ColorUtilsCompanion();

    Flowable<String> FlutterError(String p0, String p1);

    Single<OverdraftResponse> FlutterError();

    Single<XPDigitalAccountBody<DigitalAccountDataResponse>> IsEnabledMessage();

    Single<Double> IsEnabledMessageCompanion();

    Observable<AccountBalanceResult> Messages_gKt();

    Observable<FutureEntriesBalanceResult> WakelockPlusApi();
}
