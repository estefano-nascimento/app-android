package br.com.xpinc.finance.transference.scheduled_list.data.repository;

import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import br.com.xpinc.finance.transference.service.model.CancelWithdrawalResponse;
import io.reactivex.Single;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/data/repository/TransferenceScheduledListRepository;", "Lbr/com/xpinc/finance/transference/scheduled_list/data/repository/ITransferenceScheduledListRepository;", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;", "p0", "<init>", "(Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;)V", "", "", "", "p1", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/transference/service/model/CancelWithdrawalResponse;", "FlutterError", "(JLjava/util/List;)Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferenceScheduledListRepository implements ITransferenceScheduledListRepository {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ITransferenceRequestHandler FlutterError;

    @Inject
    public TransferenceScheduledListRepository(ITransferenceRequestHandler iTransferenceRequestHandler) {
        Intrinsics.checkNotNullParameter(iTransferenceRequestHandler, "");
        this.FlutterError = iTransferenceRequestHandler;
    }

    @Override // br.com.xpinc.finance.transference.scheduled_list.data.repository.ITransferenceScheduledListRepository
    public final Single<XPDigitalAccountBody<CancelWithdrawalResponse>> FlutterError(long p0, List<String> p1) {
        Single<XPDigitalAccountBody<CancelWithdrawalResponse>> singleColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p1, "");
            singleColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(p0, p1);
            int i3 = 35 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p1, "");
            singleColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(p0, p1);
        }
        int i4 = ColorUtilsCompanion + 91;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 75 / 0;
        }
        return singleColorUtilsCompanion;
    }
}
