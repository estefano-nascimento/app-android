package br.com.xpinc.riskgenius.geniusenable.data.service;

import br.com.xpinc.riskgenius.geniusenable.data.model.GeniusValidationResponse;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.http.GET;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lbr/com/xpinc/riskgenius/geniusenable/data/service/GeniusValidationService;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/riskgenius/geniusenable/data/model/GeniusValidationResponse;", "IsEnabledMessage", "()Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface GeniusValidationService {
    @GET(ColorUtilsCompanion = "experiencia-helper-api/v1/feature-toogle/genio")
    Single<GeniusValidationResponse> IsEnabledMessage();
}
