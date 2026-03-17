package br.com.xpinc.credit.rotativeloan.domain.repository;

import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackModel;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentResumeModel;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\n\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanPaymentResumeRepository;", "", "", "p0", "p1", "Lio/reactivex/Single;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentResumeModel;", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackModel;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface RotativeLoanPaymentResumeRepository {
    Single<RotativeLoanFeedbackModel> ColorUtils(String p0, String p1);

    Single<RotativeLoanPaymentResumeModel> ColorUtilsCompanion(String p0, String p1);
}
