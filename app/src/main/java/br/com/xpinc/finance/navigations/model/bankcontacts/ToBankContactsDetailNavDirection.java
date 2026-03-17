package br.com.xpinc.finance.navigations.model.bankcontacts;

import br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u0003R(\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00048\u0007@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/bankcontacts/ToBankContactsDetailNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "<init>", "()V", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "data", "set", "(Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;)Lbr/com/xpinc/finance/navigations/model/bankcontacts/ToBankContactsDetailNavDirection;", "", "clear", "p0", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "getData", "()Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ToBankContactsDetailNavDirection implements NavDirection {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    public static final ToBankContactsDetailNavDirection INSTANCE = new ToBankContactsDetailNavDirection();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private static BankContact data;

    private ToBankContactsDetailNavDirection() {
    }

    public final ToBankContactsDetailNavDirection set(BankContact data2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(data2, "");
        if (i3 != 0) {
            data = data2;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ToBankContactsDetailNavDirection toBankContactsDetailNavDirection = INSTANCE;
        data = data2;
        int i4 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return toBankContactsDetailNavDirection;
    }

    public final BankContact getData() {
        BankContact bankContact;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 83;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            bankContact = data;
            int i4 = 75 / 0;
        } else {
            bankContact = data;
        }
        int i5 = i2 + 41;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 64 / 0;
        }
        return bankContact;
    }

    public final void clear() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (data != null) {
            int i5 = i2 + 125;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            data = null;
            if (i6 != 0) {
                int i7 = 25 / 0;
            }
        }
    }

    static {
        int i = ColorUtilsCompanion + 83;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
