package br.com.xpinc.financeui.bankcontacts.detail.domain;

import br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact;
import br.com.xpinc.financeui.bankcontacts.detail.domain.model.DeleteActionResult;
import io.reactivex.Completable;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IDeleteContactUseCase;", "", "", "p0", "Lio/reactivex/Completable;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Completable;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "p1", "Lio/reactivex/Single;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/DeleteActionResult;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;Ljava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IDeleteContactUseCase {
    Completable ColorUtilsCompanion(String p0);

    Single<DeleteActionResult> IsEnabledMessage(BankContact p0, String p1);
}
