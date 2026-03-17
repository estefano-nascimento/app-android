package br.com.xpinc.credit.rotativeloan.domain.repository;

import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanAutomaticPaymentEnablementModel;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanAutomaticPaymentModel;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanAutomaticPaymentRepository;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel;", "ColorUtils", "()Lio/reactivex/Single;", "", "p0", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentEnablementModel;", "IsEnabledMessage", "(Z)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface RotativeLoanAutomaticPaymentRepository {
    Single<RotativeLoanAutomaticPaymentModel> ColorUtils();

    Single<RotativeLoanAutomaticPaymentEnablementModel> IsEnabledMessage(boolean p0);
}
