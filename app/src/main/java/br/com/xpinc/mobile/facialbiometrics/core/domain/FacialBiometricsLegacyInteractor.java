package br.com.xpinc.mobile.facialbiometrics.core.domain;

import br.com.xpinc.mobile.facialbiometrics.configuration.models.OtpToken;
import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import br.com.xpinc.mobile.facialbiometrics.core.data.models.request.SendChallengeRequest;
import br.com.xpinc.mobile.facialbiometrics.core.data.models.response.ChallengeDataResponse;
import br.com.xpinc.mobile.facialbiometrics.network.RequestResult;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\nJ+\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/core/domain/FacialBiometricsLegacyInteractor;", "", "", "p0", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;", "p1", "Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/network/RequestResult;", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/response/ChallengeDataResponse;", "FlutterError", "(Ljava/lang/String;Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;)Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/request/SendChallengeRequest;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$BiometrySuccess;", "ColorUtils", "(Ljava/lang/String;Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/request/SendChallengeRequest;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface FacialBiometricsLegacyInteractor {
    Single<RequestResult<FacialBiometricsResult.BiometrySuccess>> ColorUtils(String p0, SendChallengeRequest p1);

    Single<RequestResult<ChallengeDataResponse>> FlutterError(String p0, OtpToken p1);
}
