package br.com.xpinc.finance.transference.ted.data.repository;

import br.com.xpinc.finance.transference.service.model.AccountDetailsResponse;
import br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountV2Request;
import br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountV2Response;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004H&¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/data/repository/ITransferenceUsingAgencyAndAccountRepository;", "", "Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Request;", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Response;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Request;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/model/AccountDetailsResponse;", "ColorUtilsCompanion", "()Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ITransferenceUsingAgencyAndAccountRepository {
    Single<AccountDetailsResponse> ColorUtilsCompanion();

    Single<TransferenceUsingAgencyAndAccountV2Response> IsEnabledMessage(TransferenceUsingAgencyAndAccountV2Request p0);
}
