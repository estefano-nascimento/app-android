package br.com.xpinc.antifraud.data.service;

import br.com.xpinc.antifraud.data.models.AntifraudAnalysisData;
import br.com.xpinc.antifraud.data.models.AntifraudObservabilityData;
import br.com.xpinc.antifraud.data.models.AntifraudPreAnalysisData;
import br.com.xpinc.antifraud.data.models.DeviceInfoData;
import br.com.xpinc.antifraud.data.models.SSEData;
import io.reactivex.Completable;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\nJ)\u0010\t\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\rJ\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u0004H'¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0010H'¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0010H'¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0014H'¢\u0006\u0004\b\u0013\u0010\u0015J\u0019\u0010\u000e\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0016H'¢\u0006\u0004\b\u000e\u0010\u0017J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0016H'¢\u0006\u0004\b\u0007\u0010\u0017"}, d2 = {"Lbr/com/xpinc/antifraud/data/service/AntifraudService;", "", "", "p0", "Lbr/com/xpinc/antifraud/data/models/AntifraudAnalysisData;", "p1", "Lio/reactivex/Completable;", "FlutterError", "(Ljava/lang/String;Lbr/com/xpinc/antifraud/data/models/AntifraudAnalysisData;)Lio/reactivex/Completable;", "ColorUtils", "(Lbr/com/xpinc/antifraud/data/models/AntifraudAnalysisData;)Lio/reactivex/Completable;", "Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/data/models/SSEData;", "(Ljava/lang/String;Lbr/com/xpinc/antifraud/data/models/AntifraudAnalysisData;)Lio/reactivex/Single;", "IsEnabledMessage", "(Lbr/com/xpinc/antifraud/data/models/AntifraudAnalysisData;)Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/data/models/AntifraudObservabilityData;", "ColorUtilsCompanion", "(Lbr/com/xpinc/antifraud/data/models/AntifraudObservabilityData;)Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/antifraud/data/models/AntifraudPreAnalysisData;", "(Lbr/com/xpinc/antifraud/data/models/AntifraudPreAnalysisData;)Lio/reactivex/Completable;", "Lbr/com/xpinc/antifraud/data/models/DeviceInfoData;", "(Lbr/com/xpinc/antifraud/data/models/DeviceInfoData;)Lio/reactivex/Completable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AntifraudService {
    @POST(ColorUtilsCompanion = "/xpinc-antifraud-orchestratormfa-bff/v1/not-logged/analysis/")
    Completable ColorUtils(@Body AntifraudAnalysisData p0);

    @POST(ColorUtilsCompanion = "/xpinc-antifraud-orchestratormfa-bff/v3/analysis")
    Single<SSEData> ColorUtils(@Header(IsEnabledMessageCompanion = "X-SessionId") String p0, @Body AntifraudAnalysisData p1);

    @POST(ColorUtilsCompanion = "/xpinc-antifraud-orchestratormfa-bff/v1/observability")
    Completable ColorUtilsCompanion(@Body AntifraudObservabilityData p0);

    @POST(ColorUtilsCompanion = "/xpinc-antifraud-orchestratormfa-bff/v1/not-logged/deviceInfo/")
    Completable FlutterError(@Body DeviceInfoData p0);

    @POST(ColorUtilsCompanion = "/xpinc-antifraud-orchestratormfa-bff/v1/analysis/")
    Completable FlutterError(@Header(IsEnabledMessageCompanion = "X-SessionId") String p0, @Body AntifraudAnalysisData p1);

    @POST(ColorUtilsCompanion = "/xpinc-antifraud-orchestratormfa-bff/v1/deviceInfo/")
    Completable IsEnabledMessage(@Body DeviceInfoData p0);

    @POST(ColorUtilsCompanion = "/xpinc-antifraud-orchestratormfa-bff/v3/not-logged/analysis")
    Single<SSEData> IsEnabledMessage(@Body AntifraudAnalysisData p0);

    @POST(ColorUtilsCompanion = "/xpinc-antifraud-orchestratormfa-bff/v1/not-logged/observability")
    Completable IsEnabledMessageCompanion(@Body AntifraudObservabilityData p0);

    @POST(ColorUtilsCompanion = "/xpinc-antifraud-orchestratormfa-bff/v1/preanalysis/")
    Completable IsEnabledMessageCompanion(@Body AntifraudPreAnalysisData p0);
}
