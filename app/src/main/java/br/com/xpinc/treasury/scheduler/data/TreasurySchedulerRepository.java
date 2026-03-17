package br.com.xpinc.treasury.scheduler.data;

import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionValidateDateResponse;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010"}, d2 = {"Lbr/com/xpinc/treasury/scheduler/data/TreasurySchedulerRepository;", "Lbr/com/xpinc/treasury/scheduler/data/ITreasurySchedulerRepository;", "Lbr/com/xpinc/treasury/scheduler/data/ITreasurySchedulerService;", "p0", "<init>", "(Lbr/com/xpinc/treasury/scheduler/data/ITreasurySchedulerService;)V", "", "", "p1", "Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;", "IsEnabledMessageCompanion", "(Ljava/lang/String;D)Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionValidateDateResponse;", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/treasury/scheduler/data/ITreasurySchedulerService;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasurySchedulerRepository implements ITreasurySchedulerRepository {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ITreasurySchedulerService FlutterError;

    @Inject
    public TreasurySchedulerRepository(ITreasurySchedulerService iTreasurySchedulerService) {
        Intrinsics.checkNotNullParameter(iTreasurySchedulerService, "");
        this.FlutterError = iTreasurySchedulerService;
    }

    @Override // br.com.xpinc.treasury.scheduler.data.ITreasurySchedulerRepository
    public final Single<AcquisitionConfigResponse> IsEnabledMessageCompanion(String p0, double p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return this.FlutterError.ColorUtilsCompanion(p0, p1);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Single<AcquisitionConfigResponse> singleColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(p0, p1);
        int i3 = 82 / 0;
        return singleColorUtilsCompanion;
    }

    @Override // br.com.xpinc.treasury.scheduler.data.ITreasurySchedulerRepository
    public final Single<AcquisitionValidateDateResponse> ColorUtils(String p0, String p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            this.FlutterError.FlutterError(p0, p1);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Single<AcquisitionValidateDateResponse> singleFlutterError = this.FlutterError.FlutterError(p0, p1);
        int i3 = FlutterError + 15;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return singleFlutterError;
        }
        throw null;
    }
}
