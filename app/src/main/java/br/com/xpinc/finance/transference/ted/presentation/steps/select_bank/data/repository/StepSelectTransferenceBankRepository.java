package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.data.repository;

import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import br.com.xpinc.finance.transference.service.model.TEDBanksResponse;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/data/repository/StepSelectTransferenceBankRepository;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/data/repository/IStepSelectTransferenceBankRepository;", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;", "p0", "<init>", "(Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/model/TEDBanksResponse;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "FlutterError", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StepSelectTransferenceBankRepository implements IStepSelectTransferenceBankRepository {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ITransferenceRequestHandler ColorUtils;

    @Inject
    public StepSelectTransferenceBankRepository(ITransferenceRequestHandler iTransferenceRequestHandler) {
        Intrinsics.checkNotNullParameter(iTransferenceRequestHandler, "");
        this.ColorUtils = iTransferenceRequestHandler;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.data.repository.IStepSelectTransferenceBankRepository
    public final Single<TEDBanksResponse> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils.FlutterError();
        }
        this.ColorUtils.FlutterError();
        throw null;
    }
}
