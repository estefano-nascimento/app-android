package br.com.xpinc.finance.transfer.service.commons.strategy;

import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import br.com.xpinc.finance.transference.service.model.DigitalAccountValidationDateResponse;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\t0\b2\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\n\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/transfer/service/commons/strategy/DigitalAccountValidateDateRequestStrategy;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/IValidateDateRequestStrategy;", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountValidationDateResponse;", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;", "p0", "<init>", "(Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "IsEnabledMessage", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountValidateDateRequestStrategy implements IValidateDateRequestStrategy<DigitalAccountValidationDateResponse> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ITransferenceRequestHandler ColorUtils;

    @Inject
    public DigitalAccountValidateDateRequestStrategy(ITransferenceRequestHandler iTransferenceRequestHandler) {
        Intrinsics.checkNotNullParameter(iTransferenceRequestHandler, "");
        this.ColorUtils = iTransferenceRequestHandler;
    }

    @Override // br.com.xpinc.finance.transfer.service.commons.strategy.IValidateDateRequestStrategy
    public final Single<XPDigitalAccountBody<DigitalAccountValidationDateResponse>> ColorUtils(String p0) {
        Single<XPDigitalAccountBody<DigitalAccountValidationDateResponse>> singleColorUtils;
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            singleColorUtils = this.ColorUtils.ColorUtils(p0);
            int i3 = 81 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            singleColorUtils = this.ColorUtils.ColorUtils(p0);
        }
        int i4 = ColorUtils + 77;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtils;
    }
}
