package br.com.xpinc.finance.transfer.service.commons.strategy;

import br.com.xpinc.mobile.commons.session.balanceprovider.IBalanceProvider;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.AccountBalance;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/transfer/service/commons/strategy/AvailableBalanceToTransferRequestStrategy;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/IAvailableBalanceToTransferRequestStrategy;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/IBalanceProvider;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/session/balanceprovider/IBalanceProvider;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalance;", "FlutterError", "()Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/IBalanceProvider;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AvailableBalanceToTransferRequestStrategy implements IAvailableBalanceToTransferRequestStrategy {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IBalanceProvider IsEnabledMessage;

    @Inject
    public AvailableBalanceToTransferRequestStrategy(IBalanceProvider iBalanceProvider) {
        Intrinsics.checkNotNullParameter(iBalanceProvider, "");
        this.IsEnabledMessage = iBalanceProvider;
    }

    @Override // br.com.xpinc.finance.transfer.service.commons.strategy.IAvailableBalanceToTransferRequestStrategy
    public final Single<AccountBalance> FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Single<AccountBalance> singleColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return singleColorUtilsCompanion;
        }
        throw null;
    }
}
