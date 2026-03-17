package br.com.xpinc.financeui.bankcontacts.detail.domain;

import br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact;
import br.com.xpinc.financeui.bankcontacts.detail.domain.model.BeneficiaryLimit;
import br.com.xpinc.financeui.bankcontacts.detail.domain.model.IBankContact;
import br.com.xpinc.financeui.bankcontacts.detail.domain.model.UseCaseResult;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002H&¢\u0006\u0004\b\u0007\u0010\u0005J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u0010"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IGetBankContactUseCase;", "", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/UseCaseResult;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "FlutterError", "()Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/UseCaseResult;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/BeneficiaryLimit;", "ColorUtilsCompanion", "Lio/reactivex/Single;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/IBankContact;", "IsEnabledMessage", "()Lio/reactivex/Single;", "p0", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;)V", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IGetBankContactUseCase {
    UseCaseResult<BeneficiaryLimit> ColorUtilsCompanion();

    UseCaseResult<BankContact> FlutterError();

    Single<IBankContact> IsEnabledMessage();

    void IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(BankContact p0);
}
