package br.com.xpinc.stock.services.serviceswidget.domain;

import br.com.xpinc.stock.services.serviceswidget.data.ServicesWidgetRepository;
import br.com.xpinc.stock.services.serviceswidget.data.model.ServicesWidget;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/services/serviceswidget/domain/ServicesWidgetInteractorImpl;", "Lbr/com/xpinc/stock/services/serviceswidget/domain/ServicesWidgetInteractor;", "Lbr/com/xpinc/stock/services/serviceswidget/data/ServicesWidgetRepository;", "p0", "<init>", "(Lbr/com/xpinc/stock/services/serviceswidget/data/ServicesWidgetRepository;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/serviceswidget/data/model/ServicesWidget;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "IsEnabledMessage", "Lbr/com/xpinc/stock/services/serviceswidget/data/ServicesWidgetRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ServicesWidgetInteractorImpl implements ServicesWidgetInteractor {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final ServicesWidgetRepository IsEnabledMessage;

    @Inject
    public ServicesWidgetInteractorImpl(ServicesWidgetRepository servicesWidgetRepository) {
        Intrinsics.checkNotNullParameter(servicesWidgetRepository, "");
        this.IsEnabledMessage = servicesWidgetRepository;
    }

    @Override // br.com.xpinc.stock.services.serviceswidget.domain.ServicesWidgetInteractor
    public final Single<ServicesWidget> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage.IsEnabledMessage();
        }
        int i3 = 29 / 0;
        return this.IsEnabledMessage.IsEnabledMessage();
    }
}
