package br.com.xpinc.finance.transference.scheduled_list.domain.interactor;

import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00022\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/domain/interactor/ITransferenceScheduledListInteractor;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "", "p0", "", "", "p1", "", "ColorUtilsCompanion", "(JLjava/util/List;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ITransferenceScheduledListInteractor {
    Single<Boolean> ColorUtilsCompanion(long p0, List<String> p1);

    Single<FutureWithdrawalVO> IsEnabledMessageCompanion();
}
