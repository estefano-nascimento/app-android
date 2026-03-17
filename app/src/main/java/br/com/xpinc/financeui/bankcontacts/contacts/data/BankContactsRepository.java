package br.com.xpinc.financeui.bankcontacts.contacts.data;

import br.com.xpinc.financeui.bankcontacts.service.IBankContactsService;
import br.com.xpinc.financeui.bankcontacts.service.model.BankContactResponse;
import br.com.xpinc.financeui.bankcontacts.service.model.ProductFilterEnum;
import io.reactivex.Single;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/data/BankContactsRepository;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/data/IBankContactsRepository;", "Lbr/com/xpinc/financeui/bankcontacts/service/IBankContactsService;", "p0", "<init>", "(Lbr/com/xpinc/financeui/bankcontacts/service/IBankContactsService;)V", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/financeui/bankcontacts/service/model/BankContactResponse;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xpinc/financeui/bankcontacts/service/IBankContactsService;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankContactsRepository implements IBankContactsRepository {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IBankContactsService ColorUtilsCompanion;

    @Inject
    public BankContactsRepository(IBankContactsService iBankContactsService) {
        Intrinsics.checkNotNullParameter(iBankContactsService, "");
        this.ColorUtilsCompanion = iBankContactsService;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.contacts.data.IBankContactsRepository
    public final Single<List<BankContactResponse>> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Single<List<BankContactResponse>> singleColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(ProductFilterEnum.ALL);
        int i4 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleColorUtilsCompanion;
        }
        throw null;
    }
}
