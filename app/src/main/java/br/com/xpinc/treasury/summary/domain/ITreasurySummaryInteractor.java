package br.com.xpinc.treasury.summary.domain;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J/\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/treasury/summary/domain/ITreasurySummaryInteractor;", "", "", "p0", "", "p1", "p2", "Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "IsEnabledMessageCompanion", "(Ljava/lang/String;DLjava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ITreasurySummaryInteractor {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    Single<AcquisitionScreenVO> IsEnabledMessageCompanion(String p0, double p1, String p2);
}
