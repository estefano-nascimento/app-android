package br.com.xp.push.summary.data.service;

import br.com.xp.push.summary.domain.model.PendingItem;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J+\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xp/push/summary/data/service/PushSummaryService;", "", "", "p0", "Lio/reactivex/Single;", "Lretrofit2/Response;", "", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PushSummaryService {
    @GET
    Single<Response<List<PendingItem>>> ColorUtils(@Url String p0);
}
