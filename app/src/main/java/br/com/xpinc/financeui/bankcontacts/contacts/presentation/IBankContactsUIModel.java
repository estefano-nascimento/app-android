package br.com.xpinc.financeui.bankcontacts.contacts.presentation;

import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.HeaderLobbyOptionsVO;
import br.com.xpinc.financeui.bankcontacts.contacts.model.BetweenMyAccountsText;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/IBankContactsUIModel;", "", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/HeaderLobbyOptionsVO;", "IsEnabledMessage", "()Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/HeaderLobbyOptionsVO;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/model/BetweenMyAccountsText;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/financeui/bankcontacts/contacts/model/BetweenMyAccountsText;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IBankContactsUIModel {
    HeaderLobbyOptionsVO IsEnabledMessage();

    BetweenMyAccountsText IsEnabledMessageCompanion();
}
