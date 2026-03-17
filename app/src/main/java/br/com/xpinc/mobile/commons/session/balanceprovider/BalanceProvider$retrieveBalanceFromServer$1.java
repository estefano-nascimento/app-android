package br.com.xpinc.mobile.commons.session.balanceprovider;

import br.com.xpinc.mobile.commons.session.balanceprovider.data.service.model.DigitalAccountBalanceResponse;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.mapper.IAccountBalanceMapper;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.AccountBalance;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class BalanceProvider$retrieveBalanceFromServer$1 extends FunctionReferenceImpl implements Function1<DigitalAccountBalanceResponse, AccountBalance> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public final AccountBalance IsEnabledMessage(DigitalAccountBalanceResponse digitalAccountBalanceResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountBalanceResponse, "");
        AccountBalance accountBalanceColorUtilsCompanion = ((IAccountBalanceMapper) this.receiver).ColorUtilsCompanion(digitalAccountBalanceResponse);
        int i4 = IsEnabledMessage + 25;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return accountBalanceColorUtilsCompanion;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ AccountBalance invoke(DigitalAccountBalanceResponse digitalAccountBalanceResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AccountBalance accountBalanceIsEnabledMessage = IsEnabledMessage(digitalAccountBalanceResponse);
        int i4 = IsEnabledMessage + 99;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return accountBalanceIsEnabledMessage;
    }

    BalanceProvider$retrieveBalanceFromServer$1(Object obj) {
        super(1, obj, IAccountBalanceMapper.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Lbr/com/xpinc/mobile/commons/session/balanceprovider/data/service/model/DigitalAccountBalanceResponse;)Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalance;", 0);
    }
}
