package br.com.xpinc.stock.services.list.domain;

import br.com.xpinc.stock.services.list.data.NewServiceTabRepository;
import br.com.xpinc.stock.services.list.data.model.NewServicesTabResponse;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/services/list/domain/NewServicesTabInteractorImpl;", "Lbr/com/xpinc/stock/services/list/domain/NewServicesTabInteractor;", "Lbr/com/xpinc/stock/services/list/data/NewServiceTabRepository;", "p0", "<init>", "(Lbr/com/xpinc/stock/services/list/data/NewServiceTabRepository;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabResponse;", "FlutterError", "()Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/list/data/NewServiceTabRepository;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NewServicesTabInteractorImpl implements NewServicesTabInteractor {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final NewServiceTabRepository ColorUtilsCompanion;

    @Inject
    public NewServicesTabInteractorImpl(NewServiceTabRepository newServiceTabRepository) {
        Intrinsics.checkNotNullParameter(newServiceTabRepository, "");
        this.ColorUtilsCompanion = newServiceTabRepository;
    }

    @Override // br.com.xpinc.stock.services.list.domain.NewServicesTabInteractor
    public final Single<NewServicesTabResponse> FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtilsCompanion.getServices();
            throw null;
        }
        Single<NewServicesTabResponse> services = this.ColorUtilsCompanion.getServices();
        int i3 = ColorUtils + 123;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return services;
        }
        throw null;
    }
}
