package br.com.xpinc.mobile.commons.session.balanceprovider;

import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.AccountBalance;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.AccountBalanceResult;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.FutureEntriesBalanceResult;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\tH&¢\u0006\u0004\b\u000e\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/balanceprovider/IBalanceProvider;", "", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "()Lio/reactivex/Completable;", "Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalance;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "Lio/reactivex/Observable;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalanceResult;", "ColorUtils", "()Lio/reactivex/Observable;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/FutureEntriesBalanceResult;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IBalanceProvider {
    Observable<AccountBalanceResult> ColorUtils();

    Single<AccountBalance> ColorUtilsCompanion();

    Observable<FutureEntriesBalanceResult> IsEnabledMessage();

    Completable IsEnabledMessageCompanion();
}
