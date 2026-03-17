package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.data;

import br.com.xpinc.finance.service.core.model.XPDigitalAccountResponse;
import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import br.com.xpinc.finance.transference.service.model.AccountDetailsResponse;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/data/AccountDetailsRepository;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/data/IAccountDetailsRepository;", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;", "p0", "<init>", "(Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;)V", "", "", "p1", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountResponse;", "Lbr/com/xpinc/finance/transference/service/model/AccountDetailsResponse;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AccountDetailsRepository implements IAccountDetailsRepository {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ITransferenceRequestHandler ColorUtils;

    @Inject
    public AccountDetailsRepository(ITransferenceRequestHandler iTransferenceRequestHandler) {
        Intrinsics.checkNotNullParameter(iTransferenceRequestHandler, "");
        this.ColorUtils = iTransferenceRequestHandler;
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.data.IAccountDetailsRepository
    public final Single<XPDigitalAccountResponse<AccountDetailsResponse>> ColorUtils(String str) {
        ITransferenceRequestHandler iTransferenceRequestHandler;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            iTransferenceRequestHandler = this.ColorUtils;
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            iTransferenceRequestHandler = this.ColorUtils;
        }
        Single<XPDigitalAccountResponse<AccountDetailsResponse>> singleColorUtilsCompanion = iTransferenceRequestHandler.ColorUtilsCompanion(3, str);
        int i3 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 89 / 0;
        }
        return singleColorUtilsCompanion;
    }
}
