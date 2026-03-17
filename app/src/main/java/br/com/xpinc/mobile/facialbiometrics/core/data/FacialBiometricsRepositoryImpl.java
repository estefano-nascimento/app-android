package br.com.xpinc.mobile.facialbiometrics.core.data;

import br.com.xpinc.mobile.facialbiometrics.core.data.models.request.ChallengeDataRequest;
import br.com.xpinc.mobile.facialbiometrics.core.data.models.request.SendChallengeRequest;
import br.com.xpinc.mobile.facialbiometrics.core.data.models.response.ChallengeDataResponse;
import br.com.xpinc.mobile.facialbiometrics.core.data.models.response.TransactionResultResponse;
import br.com.xpinc.mobile.facialbiometrics.core.data.service.FacialBiometricsService;
import io.reactivex.Single;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\n0\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/core/data/FacialBiometricsRepositoryImpl;", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/FacialBiometricsRepository;", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/service/FacialBiometricsService;", "p0", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/core/data/service/FacialBiometricsService;)V", "", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/request/ChallengeDataRequest;", "p1", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/response/ChallengeDataResponse;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/request/ChallengeDataRequest;)Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/request/SendChallengeRequest;", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/response/TransactionResultResponse;", "FlutterError", "(Ljava/lang/String;Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/request/SendChallengeRequest;)Lio/reactivex/Single;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/service/FacialBiometricsService;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialBiometricsRepositoryImpl implements FacialBiometricsRepository {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final FacialBiometricsService IsEnabledMessage;

    public FacialBiometricsRepositoryImpl(FacialBiometricsService facialBiometricsService) {
        this.IsEnabledMessage = facialBiometricsService;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.core.data.FacialBiometricsRepository
    public final Single<Response<ChallengeDataResponse>> IsEnabledMessageCompanion(String p0, ChallengeDataRequest p1) {
        Single<Response<ChallengeDataResponse>> singleError;
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        FacialBiometricsService facialBiometricsService = this.IsEnabledMessage;
        if (facialBiometricsService == null || (singleError = facialBiometricsService.ColorUtils(p0, p1)) == null) {
            singleError = Single.error(new NullPointerException("service is null"));
            Intrinsics.checkNotNullExpressionValue(singleError, "");
            int i4 = ColorUtils + 111;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = FlutterError + 71;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return singleError;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.core.data.FacialBiometricsRepository
    public final Single<Response<TransactionResultResponse>> FlutterError(String p0, SendChallengeRequest p1) {
        Single<Response<TransactionResultResponse>> singleError;
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        FacialBiometricsService facialBiometricsService = this.IsEnabledMessage;
        if (facialBiometricsService == null || (singleError = facialBiometricsService.IsEnabledMessage(p0, p1)) == null) {
            singleError = Single.error(new NullPointerException("service is null"));
            Intrinsics.checkNotNullExpressionValue(singleError, "");
        }
        int i4 = FlutterError + 31;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return singleError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
