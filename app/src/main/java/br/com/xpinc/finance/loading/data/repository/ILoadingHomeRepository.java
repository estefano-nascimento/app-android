package br.com.xpinc.finance.loading.data.repository;

import br.com.xpinc.finance.digitalaccount.service.model.DigitalAccountDataResponse;
import br.com.xpinc.finance.digitalaccount.service.model.FinanceNavigationResponse;
import br.com.xpinc.finance.digitalaccount.service.model.IsFlutterHomeAvailableResponse;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import io.reactivex.Completable;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002H&¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0002H&¢\u0006\u0004\b\r\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/loading/data/repository/ILoadingHomeRepository;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/digitalaccount/service/model/DigitalAccountDataResponse;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "Lbr/com/xpinc/finance/digitalaccount/service/model/FinanceNavigationResponse;", "IsEnabledMessage", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "()Lio/reactivex/Completable;", "Lbr/com/xpinc/finance/digitalaccount/service/model/IsFlutterHomeAvailableResponse;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ILoadingHomeRepository {
    Single<IsFlutterHomeAvailableResponse> ColorUtils();

    Single<XPDigitalAccountBody<DigitalAccountDataResponse>> ColorUtilsCompanion();

    Single<FinanceNavigationResponse> IsEnabledMessage();

    Completable IsEnabledMessageCompanion();
}
