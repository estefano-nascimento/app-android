package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.data;

import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest;
import br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountResponse;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/data/ToThirdPartyTransferenceRepository;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/data/IToThirdPartyTransferenceRepository;", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;", "p0", "<init>", "(Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;)V", "Lbr/com/xpinc/finance/transference/service/model/TransferenceToOtherXPAccountRequest;", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceToOtherXPAccountResponse;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/service/model/TransferenceToOtherXPAccountRequest;)Lio/reactivex/Single;", "IsEnabledMessage", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ToThirdPartyTransferenceRepository implements IToThirdPartyTransferenceRepository {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final ITransferenceRequestHandler IsEnabledMessage;

    @Inject
    public ToThirdPartyTransferenceRepository(ITransferenceRequestHandler iTransferenceRequestHandler) {
        Intrinsics.checkNotNullParameter(iTransferenceRequestHandler, "");
        this.IsEnabledMessage = iTransferenceRequestHandler;
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.data.IToThirdPartyTransferenceRepository
    public final Single<XPDigitalAccountBody<TransferenceToOtherXPAccountResponse>> IsEnabledMessageCompanion(TransferenceToOtherXPAccountRequest p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return this.IsEnabledMessage.FlutterError(p0);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.FlutterError(p0);
        throw null;
    }
}
