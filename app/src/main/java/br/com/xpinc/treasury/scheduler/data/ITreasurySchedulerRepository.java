package br.com.xpinc.treasury.scheduler.data;

import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionValidateDateResponse;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J%\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/treasury/scheduler/data/ITreasurySchedulerRepository;", "", "", "p0", "", "p1", "Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;", "IsEnabledMessageCompanion", "(Ljava/lang/String;D)Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionValidateDateResponse;", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ITreasurySchedulerRepository {
    Single<AcquisitionValidateDateResponse> ColorUtils(String p0, String p1);

    Single<AcquisitionConfigResponse> IsEnabledMessageCompanion(String p0, double p1);
}
