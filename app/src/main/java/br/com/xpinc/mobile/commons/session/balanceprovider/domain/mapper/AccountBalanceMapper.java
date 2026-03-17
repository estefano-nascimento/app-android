package br.com.xpinc.mobile.commons.session.balanceprovider.domain.mapper;

import br.com.xpinc.mobile.commons.session.balanceprovider.data.service.model.DigitalAccountBalanceResponse;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.AccountBalance;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/mapper/AccountBalanceMapper;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/mapper/IAccountBalanceMapper;", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/data/service/model/DigitalAccountBalanceResponse;", "p0", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalance;", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/commons/session/balanceprovider/data/service/model/DigitalAccountBalanceResponse;)Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalance;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AccountBalanceMapper implements IAccountBalanceMapper {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    @Inject
    public AccountBalanceMapper() {
    }

    @Override // br.com.xpinc.mobile.commons.session.balanceprovider.domain.mapper.IAccountBalanceMapper
    public final AccountBalance ColorUtilsCompanion(DigitalAccountBalanceResponse p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        try {
            List listSplit$default = StringsKt.split$default((CharSequence) p0.getDigitalAccountBalance(), new String[]{" "}, false, 0, 6, (Object) null);
            AccountBalance accountBalance = new AccountBalance((String) listSplit$default.get(0), (String) listSplit$default.get(1), p0.getDigitalAccountBalance());
            int i2 = IsEnabledMessageCompanion + 95;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return accountBalance;
        } catch (Exception unused) {
            return new AccountBalance("R$", "", "");
        }
    }
}
