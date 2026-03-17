package br.com.xp.productoperations.suitability.data;

import br.com.xp.productoperations.suitability.data.service.SuitabilityService;
import br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoResponse;
import br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J?\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f0\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013"}, d2 = {"Lbr/com/xp/productoperations/suitability/data/SuitabilityChangeRepository;", "Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IRepository;", "Lbr/com/xp/productoperations/suitability/data/service/SuitabilityService;", "p0", "<init>", "(Lbr/com/xp/productoperations/suitability/data/service/SuitabilityService;)V", "", "", "p1", "p2", "p3", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfoResponse;", "IsEnabledMessageCompanion", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "Lbr/com/xp/productoperations/suitability/data/service/SuitabilityService;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SuitabilityChangeRepository implements SuitabilityChangeContract.IRepository {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SuitabilityService ColorUtils;

    @Inject
    public SuitabilityChangeRepository(SuitabilityService suitabilityService) {
        Intrinsics.checkNotNullParameter(suitabilityService, "");
        this.ColorUtils = suitabilityService;
    }

    @Override // br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract.IRepository
    public final Single<Response<SuitabilityInfoResponse>> IsEnabledMessageCompanion(String p0, double p1, String p2, String p3) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Single<Response<SuitabilityInfoResponse>> singleFlutterError = this.ColorUtils.FlutterError(p0, p1, p2, p3);
        int i4 = FlutterError + 49;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return singleFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract.IRepository
    public final Single<Boolean> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Single<Boolean> singleIsEnabledMessage = this.ColorUtils.IsEnabledMessage();
        int i4 = FlutterError + 47;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return singleIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
