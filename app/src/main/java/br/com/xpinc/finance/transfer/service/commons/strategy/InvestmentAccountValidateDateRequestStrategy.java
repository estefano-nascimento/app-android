package br.com.xpinc.finance.transfer.service.commons.strategy;

import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import br.com.xpinc.finance.transference.service.model.BusinessDayValidationResponse;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\t0\b2\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/transfer/service/commons/strategy/InvestmentAccountValidateDateRequestStrategy;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/IValidateDateRequestStrategy;", "Lbr/com/xpinc/finance/transference/service/model/BusinessDayValidationResponse;", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;", "p0", "<init>", "(Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountValidateDateRequestStrategy implements IValidateDateRequestStrategy<BusinessDayValidationResponse> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ITransferenceRequestHandler ColorUtilsCompanion;

    @Inject
    public InvestmentAccountValidateDateRequestStrategy(ITransferenceRequestHandler iTransferenceRequestHandler) {
        Intrinsics.checkNotNullParameter(iTransferenceRequestHandler, "");
        this.ColorUtilsCompanion = iTransferenceRequestHandler;
    }

    @Override // br.com.xpinc.finance.transfer.service.commons.strategy.IValidateDateRequestStrategy
    public final Single<XPDigitalAccountBody<BusinessDayValidationResponse>> ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return this.ColorUtilsCompanion.ColorUtilsCompanion(p0);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.ColorUtilsCompanion(p0);
        throw null;
    }
}
