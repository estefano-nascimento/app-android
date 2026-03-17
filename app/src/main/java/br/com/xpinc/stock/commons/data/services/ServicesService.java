package br.com.xpinc.stock.commons.data.services;

import br.com.xpinc.stock.commons.data.model.ServicesResponse;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Headers;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/commons/data/services/ServicesService;", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/stock/commons/data/model/ServicesResponse;", "getServices", "()Lio/reactivex/Single;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ServicesService {
    public static final String API_VERSION_HEADER = "X-Api-Version: v1";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Headers(FlutterError = {"X-Api-Version: v1"})
    @GET(ColorUtilsCompanion = "/xpinc-mobile-rv-services-bff/v1/services")
    Single<Response<ServicesResponse>> getServices();

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/commons/data/services/ServicesService$Companion;", "", "<init>", "()V", "", "API_VERSION_HEADER", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String API_VERSION_HEADER = "X-Api-Version: v1";
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        static {
            int i = FlutterError + 99;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                int i2 = 22 / 0;
            }
        }
    }
}
