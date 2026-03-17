package br.com.xpinc.financeui.bankcontacts.contacts.domain;

import br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact;
import br.com.xpinc.financecomponenents.patterns.IListMapper;
import br.com.xpinc.financeui.bankcontacts.service.model.BankContactResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class BankContactsInteractor$getBankContacts$2 extends FunctionReferenceImpl implements Function1<List<? extends BankContactResponse>, List<? extends BankContact>> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    public final List<BankContact> ColorUtilsCompanion(List<BankContactResponse> list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(list, "");
            ((IListMapper) this.receiver).IsEnabledMessageCompanion(list);
            throw null;
        }
        Intrinsics.checkNotNullParameter(list, "");
        List<BankContact> list2 = (List) ((IListMapper) this.receiver).IsEnabledMessageCompanion(list);
        int i3 = ColorUtilsCompanion + 119;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return list2;
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ List<? extends BankContact> invoke(List<? extends BankContactResponse> list) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<BankContact> listColorUtilsCompanion = ColorUtilsCompanion(list);
        int i4 = FlutterError + 7;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 75 / 0;
        }
        return listColorUtilsCompanion;
    }

    BankContactsInteractor$getBankContacts$2(Object obj) {
        super(1, obj, IListMapper.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }
}
