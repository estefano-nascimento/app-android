package br.com.xpinc.stock.services.cancellation.domain;

import br.com.xpinc.stock.services.cancellation.domain.model.CancellationReasons;
import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/domain/CancellationInteractor;", "", "", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationReasons;", "IsEnabledMessageCompanion", "(I)Lio/reactivex/Single;", "", "p1", "p2", "", "p3", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "ColorUtilsCompanion", "(IZILjava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface CancellationInteractor {
    Single<Feedback> ColorUtilsCompanion(int p0, boolean p1, int p2, String p3);

    Single<CancellationReasons> IsEnabledMessageCompanion(int p0);
}
