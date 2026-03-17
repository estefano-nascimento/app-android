package br.com.xpinc.finance.transfer.service.commons.strategy;

import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import br.com.xpinc.finance.transference.service.model.WithdrawalContextResponse;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\b0\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/transfer/service/commons/strategy/InvestmentAccountWithdrawalContextRequestStrategy;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/IWithdrawalContextRequestStrategy;", "Lbr/com/xpinc/finance/transference/service/model/WithdrawalContextResponse;", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;", "p0", "<init>", "(Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountWithdrawalContextRequestStrategy implements IWithdrawalContextRequestStrategy<WithdrawalContextResponse> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ITransferenceRequestHandler ColorUtils;

    @Inject
    public InvestmentAccountWithdrawalContextRequestStrategy(ITransferenceRequestHandler iTransferenceRequestHandler) {
        Intrinsics.checkNotNullParameter(iTransferenceRequestHandler, "");
        this.ColorUtils = iTransferenceRequestHandler;
    }

    @Override // br.com.xpinc.finance.transfer.service.commons.strategy.IWithdrawalContextRequestStrategy
    public final Single<XPDigitalAccountBody<WithdrawalContextResponse>> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.ColorUtils();
            throw null;
        }
        Single<XPDigitalAccountBody<WithdrawalContextResponse>> singleColorUtils = this.ColorUtils.ColorUtils();
        int i3 = IsEnabledMessageCompanion + 53;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return singleColorUtils;
    }
}
