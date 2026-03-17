package br.com.xpinc.stock.services.serviceswidget.data;

import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.services.serviceswidget.data.model.ServicesWidget;
import br.com.xpinc.stock.services.serviceswidget.di.ApigeeServicesWidgetService;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u000b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/services/serviceswidget/data/ServicesWidgetRepositoryImpl;", "Lbr/com/xpinc/stock/services/serviceswidget/data/ServicesWidgetRepository;", "Lbr/com/xpinc/stock/services/serviceswidget/data/ServicesWidgetService;", "p0", "p1", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p2", "<init>", "(Lbr/com/xpinc/stock/services/serviceswidget/data/ServicesWidgetService;Lbr/com/xpinc/stock/services/serviceswidget/data/ServicesWidgetService;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/serviceswidget/data/model/ServicesWidget;", "IsEnabledMessage", "()Lio/reactivex/Single;", "FlutterError", "Lbr/com/xpinc/stock/services/serviceswidget/data/ServicesWidgetService;", "ColorUtilsCompanion", "ColorUtils", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ServicesWidgetRepositoryImpl implements ServicesWidgetRepository {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final ServicesWidgetService ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ServicesWidgetService ColorUtilsCompanion;
    private final RemoteConfigRepository IsEnabledMessage;

    @Inject
    public ServicesWidgetRepositoryImpl(ServicesWidgetService servicesWidgetService, @ApigeeServicesWidgetService ServicesWidgetService servicesWidgetService2, RemoteConfigRepository remoteConfigRepository) {
        Intrinsics.checkNotNullParameter(servicesWidgetService, "");
        Intrinsics.checkNotNullParameter(servicesWidgetService2, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        this.ColorUtilsCompanion = servicesWidgetService;
        this.ColorUtils = servicesWidgetService2;
        this.IsEnabledMessage = remoteConfigRepository;
    }

    @Override // br.com.xpinc.stock.services.serviceswidget.data.ServicesWidgetRepository
    public final Single<ServicesWidget> IsEnabledMessage() {
        int i = 2 % 2;
        if (this.IsEnabledMessage.IsEnabledMessage("stocks_home_services_products_use_apigee")) {
            int i2 = ColorUtilsCompanion + 27;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return this.ColorUtils.IsEnabledMessageCompanion();
        }
        Single<ServicesWidget> singleIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 31;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessageCompanion;
    }
}
