package br.com.xpinc.financeui.bankcontacts.detail.domain;

import br.com.xpinc.finance.navigations.model.bankcontacts.model.TransactionOptions;
import br.com.xpinc.financeui.bankcontacts.detail.domain.model.TransferenceNavigationEnum;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J%\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IGetTransferenceNavigationUseCase;", "", "", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/TransactionOptions;", "p0", "", "p1", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/TransferenceNavigationEnum;", "ColorUtils", "(Ljava/util/List;J)Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/TransferenceNavigationEnum;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IGetTransferenceNavigationUseCase {
    TransferenceNavigationEnum ColorUtils(List<? extends TransactionOptions> p0, long p1);
}
