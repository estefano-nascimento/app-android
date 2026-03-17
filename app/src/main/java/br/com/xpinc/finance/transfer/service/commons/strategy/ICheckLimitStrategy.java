package br.com.xpinc.finance.transfer.service.commons.strategy;

import br.com.xpinc.finance.transference.service.model.DigitalAccountLimitResponse;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J/\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/transfer/service/commons/strategy/ICheckLimitStrategy;", "", "", "p0", "", "p1", "", "p2", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountLimitResponse;", "ColorUtilsCompanion", "(DLjava/lang/String;I)Lio/reactivex/Single;", "IsEnabledMessageCompanion", "(DI)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ICheckLimitStrategy {
    Single<DigitalAccountLimitResponse> ColorUtilsCompanion(double p0, String p1, int p2);

    Single<DigitalAccountLimitResponse> IsEnabledMessageCompanion(double p0, int p1);
}
