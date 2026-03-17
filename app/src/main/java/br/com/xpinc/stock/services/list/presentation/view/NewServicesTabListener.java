package br.com.xpinc.stock.services.list.presentation.view;

import br.com.xpinc.stock.services.list.data.model.NewServicesTabAnalyticsItem;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\fJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/view/NewServicesTabListener;", "", "", "p0", "", "p1", "p2", "Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabAnalyticsItem;", "p3", "", "IsEnabledMessage", "(ILjava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabAnalyticsItem;)V", "(Ljava/lang/String;)V", "ColorUtils", "(Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabAnalyticsItem;Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface NewServicesTabListener {
    void ColorUtils(NewServicesTabAnalyticsItem p0, String p1);

    void IsEnabledMessage(int p0, String p1, String p2, NewServicesTabAnalyticsItem p3);

    void IsEnabledMessage(String p0);
}
