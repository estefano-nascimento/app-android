package br.com.xpinc.finance.transference.ted.data.repository;

import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import br.com.xpinc.finance.transference.service.model.AccountDetailsResponse;
import br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountV2Request;
import br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountV2Response;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/data/repository/TransferenceUsingAgencyAndAccountRepository;", "Lbr/com/xpinc/finance/transference/ted/data/repository/ITransferenceUsingAgencyAndAccountRepository;", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;", "p0", "", "p1", "<init>", "(Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;Z)V", "Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Request;", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Response;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Request;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/model/AccountDetailsResponse;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "FlutterError", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;", "ColorUtils", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferenceUsingAgencyAndAccountRepository implements ITransferenceUsingAgencyAndAccountRepository {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ITransferenceRequestHandler ColorUtils;
    private final boolean IsEnabledMessage;

    @Inject
    public TransferenceUsingAgencyAndAccountRepository(ITransferenceRequestHandler iTransferenceRequestHandler, boolean z) {
        Intrinsics.checkNotNullParameter(iTransferenceRequestHandler, "");
        this.ColorUtils = iTransferenceRequestHandler;
        this.IsEnabledMessage = z;
    }

    @Override // br.com.xpinc.finance.transference.ted.data.repository.ITransferenceUsingAgencyAndAccountRepository
    public final Single<TransferenceUsingAgencyAndAccountV2Response> IsEnabledMessage(TransferenceUsingAgencyAndAccountV2Request p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        boolean z = this.IsEnabledMessage;
        if (z) {
            return this.ColorUtils.ColorUtilsCompanion(p0);
        }
        if (z) {
            throw new NoWhenBranchMatchedException();
        }
        int i4 = IsEnabledMessageCompanion + 41;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return this.ColorUtils.IsEnabledMessageCompanion(p0);
        }
        int i5 = 40 / 0;
        return this.ColorUtils.IsEnabledMessageCompanion(p0);
    }

    @Override // br.com.xpinc.finance.transference.ted.data.repository.ITransferenceUsingAgencyAndAccountRepository
    public final Single<AccountDetailsResponse> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Single<AccountDetailsResponse> singleColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
