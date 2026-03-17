package br.com.xpinc.financeui.bankcontacts.detail.data;

import br.com.xpinc.financeui.bankcontacts.detail.domain.model.BeneficiaryLimit;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00052\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\n"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/data/IBankContactDetailRepository;", "", "", "p0", "p1", "Lio/reactivex/Single;", "", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/BeneficiaryLimit;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IBankContactDetailRepository {
    Single<BeneficiaryLimit> ColorUtils(String p0);

    Single<Boolean> ColorUtils(String p0, String p1);

    Single<Boolean> ColorUtilsCompanion(String p0);
}
