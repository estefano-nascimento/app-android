package br.com.xpinc.treasury.summary.data;

import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/treasury/summary/data/TreasurySummaryRepository;", "Lbr/com/xpinc/treasury/summary/data/ITreasurySummaryRepository;", "Lbr/com/xpinc/treasury/summary/data/ITreasurySummaryService;", "p0", "<init>", "(Lbr/com/xpinc/treasury/summary/data/ITreasurySummaryService;)V", "", "", "p1", "p2", "Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;", "IsEnabledMessageCompanion", "(Ljava/lang/String;DLjava/lang/String;)Lio/reactivex/Single;", "FlutterError", "Lbr/com/xpinc/treasury/summary/data/ITreasurySummaryService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasurySummaryRepository implements ITreasurySummaryRepository {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ITreasurySummaryService IsEnabledMessageCompanion;

    @Inject
    public TreasurySummaryRepository(ITreasurySummaryService iTreasurySummaryService) {
        Intrinsics.checkNotNullParameter(iTreasurySummaryService, "");
        this.IsEnabledMessageCompanion = iTreasurySummaryService;
    }

    @Override // br.com.xpinc.treasury.summary.data.ITreasurySummaryRepository
    public final Single<AcquisitionConfigResponse> IsEnabledMessageCompanion(String p0, double p1, String p2) {
        Single<AcquisitionConfigResponse> singleIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            singleIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(p0, p1, p2);
            int i3 = 73 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            singleIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(p0, p1, p2);
        }
        int i4 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessage;
    }
}
