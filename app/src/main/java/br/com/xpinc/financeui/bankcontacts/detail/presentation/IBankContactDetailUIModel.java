package br.com.xpinc.financeui.bankcontacts.detail.presentation;

import br.com.xpinc.financeui.bankcontacts.detail.domain.model.IBankContact;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankContactListItem;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/IBankContactDetailUIModel;", "", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/IBankContact;", "p0", "", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankContactListItem;", "ColorUtils", "(Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/IBankContact;)Ljava/util/List;", "", "ColorUtilsCompanion", "(I)Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IBankContactDetailUIModel {
    List<BankContactListItem> ColorUtils(IBankContact p0);

    List<BankContactListItem> ColorUtilsCompanion(int p0);
}
