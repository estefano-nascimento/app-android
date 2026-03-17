package br.com.xpinc.finance.transference.ted.domain.interactor;

import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import io.reactivex.Completable;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/domain/interactor/ITransferenceUsingAgencyAndAccountInteractor;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "Lio/reactivex/Completable;", "IsEnabledMessage", "()Lio/reactivex/Completable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ITransferenceUsingAgencyAndAccountInteractor {
    Single<ReceiptVO> ColorUtilsCompanion();

    Completable IsEnabledMessage();
}
