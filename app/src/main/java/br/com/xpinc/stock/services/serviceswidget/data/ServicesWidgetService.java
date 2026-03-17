package br.com.xpinc.stock.services.serviceswidget.data;

import br.com.xpinc.stock.services.serviceswidget.data.model.ServicesWidget;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.http.GET;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lbr/com/xpinc/stock/services/serviceswidget/data/ServicesWidgetService;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/serviceswidget/data/model/ServicesWidget;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ServicesWidgetService {
    @GET(ColorUtilsCompanion = "xpinc-mobile-rv-services-bff/v1/services/widget")
    Single<ServicesWidget> IsEnabledMessageCompanion();
}
