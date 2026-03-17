package br.com.xpinc.stock.services.serviceswidget.domain;

import br.com.xpinc.stock.services.serviceswidget.domain.model.ServicesWidgetAnalyticsData;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/services/serviceswidget/domain/ServicesWidgetAnalytics;", "", "", "Lbr/com/xpinc/stock/services/serviceswidget/domain/model/ServicesWidgetAnalyticsData;", "p0", "", "IsEnabledMessageCompanion", "(Ljava/util/List;)V", "", "IsEnabledMessage", "()Ljava/lang/String;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ServicesWidgetAnalytics {
    String IsEnabledMessage();

    void IsEnabledMessageCompanion(List<ServicesWidgetAnalyticsData> p0);
}
