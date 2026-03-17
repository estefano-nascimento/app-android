package br.com.xpinc.financeui.bankcontacts.contacts.domain;

import br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact;
import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.UserBankContacts;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class BankContactsInteractor$getBankContacts$3 extends FunctionReferenceImpl implements Function1<List<? extends BankContact>, UserBankContacts> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    public final UserBankContacts ColorUtils(List<BankContact> list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        UserBankContacts userBankContactsColorUtils = BankContactsInteractor.ColorUtils((BankContactsInteractor) this.receiver, list);
        int i4 = ColorUtilsCompanion + 113;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 56 / 0;
        }
        return userBankContactsColorUtils;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ UserBankContacts invoke(List<? extends BankContact> list) {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        UserBankContacts userBankContactsColorUtils = ColorUtils(list);
        if (i3 == 0) {
            int i4 = 49 / 0;
        }
        return userBankContactsColorUtils;
    }

    BankContactsInteractor$getBankContacts$3(Object obj) {
        super(1, obj, BankContactsInteractor.class, "filterBankContactsWithError", "filterBankContactsWithError(Ljava/util/List;)Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/UserBankContacts;", 0);
    }
}
