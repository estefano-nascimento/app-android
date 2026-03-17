package br.com.xpinc.finance.transfer.service.commons.strategy;

import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import br.com.xpinc.finance.transference.service.model.DigitalAccountLimitResponse;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/transfer/service/commons/strategy/CheckLimitStrategy;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/ICheckLimitStrategy;", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;", "p0", "<init>", "(Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;)V", "", "", "p1", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountLimitResponse;", "IsEnabledMessageCompanion", "(DI)Lio/reactivex/Single;", "", "p2", "ColorUtilsCompanion", "(DLjava/lang/String;I)Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CheckLimitStrategy implements ICheckLimitStrategy {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ITransferenceRequestHandler IsEnabledMessage;

    @Inject
    public CheckLimitStrategy(ITransferenceRequestHandler iTransferenceRequestHandler) {
        Intrinsics.checkNotNullParameter(iTransferenceRequestHandler, "");
        this.IsEnabledMessage = iTransferenceRequestHandler;
    }

    @Override // br.com.xpinc.finance.transfer.service.commons.strategy.ICheckLimitStrategy
    public final Single<DigitalAccountLimitResponse> IsEnabledMessageCompanion(double p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.IsEnabledMessage(p0, p1);
            throw null;
        }
        Single<DigitalAccountLimitResponse> singleIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage(p0, p1);
        int i3 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return singleIsEnabledMessage;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.transfer.service.commons.strategy.ICheckLimitStrategy
    public final Single<DigitalAccountLimitResponse> ColorUtilsCompanion(double p0, String p1, int p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Single<DigitalAccountLimitResponse> singleColorUtils = this.IsEnabledMessage.ColorUtils(p0, p1, p2);
        int i4 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return singleColorUtils;
        }
        throw null;
    }
}
