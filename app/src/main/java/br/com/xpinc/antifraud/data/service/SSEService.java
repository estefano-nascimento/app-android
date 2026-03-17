package br.com.xpinc.antifraud.data.service;

import br.com.xpinc.antifraud.data.models.SSEData;
import com.appsflyer.AppsFlyerProperties;
import io.reactivex.Flowable;
import kotlin.Metadata;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.Streaming;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J3\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/antifraud/data/service/SSEService;", "", "", "p0", "p1", "", "p2", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/antifraud/data/models/SSEData;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;Z)Lio/reactivex/Flowable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface SSEService {

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    @Headers(FlutterError = {"Content-Type:application/json", "Accept:text/event-stream", "Cache-Control:no-cache"})
    @Streaming
    @GET(ColorUtilsCompanion = "/v1/sse")
    Flowable<SSEData> FlutterError(@Header(IsEnabledMessageCompanion = AppsFlyerProperties.CHANNEL) String p0, @Header(IsEnabledMessageCompanion = "productId") String p1, @Header(IsEnabledMessageCompanion = "IsLogged") boolean p2);
}
