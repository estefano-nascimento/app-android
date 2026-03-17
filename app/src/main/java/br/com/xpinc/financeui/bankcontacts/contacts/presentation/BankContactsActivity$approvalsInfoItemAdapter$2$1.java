package br.com.xpinc.financeui.bankcontacts.contacts.presentation;

import br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class BankContactsActivity$approvalsInfoItemAdapter$2$1 extends FunctionReferenceImpl implements Function1<BankContact, Unit> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    public final void ColorUtils(BankContact bankContact) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bankContact, "");
        ((BankContactsViewModel) this.receiver).IsEnabledMessage(bankContact);
        int i4 = ColorUtils + 75;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(BankContact bankContact) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ColorUtils(bankContact);
        if (i3 == 0) {
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 85;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    BankContactsActivity$approvalsInfoItemAdapter$2$1(Object obj) {
        super(1, obj, BankContactsViewModel.class, "onContactClick", "onContactClick(Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;)V", 0);
    }
}
