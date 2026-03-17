package br.com.xpinc.finance.transference.scheduled_list.data.repository;

import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.transference.service.model.CancelWithdrawalResponse;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J1\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/data/repository/ITransferenceScheduledListRepository;", "", "", "p0", "", "", "p1", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/transference/service/model/CancelWithdrawalResponse;", "FlutterError", "(JLjava/util/List;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ITransferenceScheduledListRepository {
    Single<XPDigitalAccountBody<CancelWithdrawalResponse>> FlutterError(long p0, List<String> p1);
}
