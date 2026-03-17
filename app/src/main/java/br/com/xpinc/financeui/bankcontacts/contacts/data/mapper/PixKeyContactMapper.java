package br.com.xpinc.financeui.bankcontacts.contacts.data.mapper;

import br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact;
import br.com.xpinc.financecomponenents.patterns.IListMapper;
import br.com.xpinc.financeui.bankcontacts.service.model.PixKeyContactResponse;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/data/mapper/PixKeyContactMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IListMapper;", "Lbr/com/xpinc/financeui/bankcontacts/service/model/PixKeyContactResponse;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/PixKeyContact;", "<init>", "()V", "", "p0", "ColorUtils", "(Ljava/util/List;)Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixKeyContactMapper implements IListMapper<PixKeyContactResponse, PixKeyContact> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Inject
    public PixKeyContactMapper() {
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ Object IsEnabledMessageCompanion(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj2 = null;
        List list = (List) obj;
        if (i2 % 2 == 0) {
            ColorUtils(list);
            throw null;
        }
        List<PixKeyContact> listColorUtils = ColorUtils(list);
        int i3 = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return listColorUtils;
        }
        obj2.hashCode();
        throw null;
    }

    private static List<PixKeyContact> ColorUtils(List<PixKeyContactResponse> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        List<PixKeyContactResponse> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (PixKeyContactResponse pixKeyContactResponse : list) {
            String accountId = pixKeyContactResponse.getAccountId();
            String nickName = pixKeyContactResponse.getNickName();
            arrayList.add(new PixKeyContact(accountId, pixKeyContactResponse.getKey(), pixKeyContactResponse.getType(), nickName));
            int i2 = IsEnabledMessageCompanion + 77;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
        }
        ArrayList arrayList2 = arrayList;
        int i4 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 82 / 0;
        }
        return arrayList2;
    }
}
