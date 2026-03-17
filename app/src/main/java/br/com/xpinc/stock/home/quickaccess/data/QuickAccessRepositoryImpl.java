package br.com.xpinc.stock.home.quickaccess.data;

import br.com.xpinc.stock.home.quickaccess.data.model.QuickAccess;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/home/quickaccess/data/QuickAccessRepositoryImpl;", "Lbr/com/xpinc/stock/home/quickaccess/data/QuickAccessRepository;", "Lbr/com/xpinc/stock/home/quickaccess/data/QuickAccessService;", "p0", "<init>", "(Lbr/com/xpinc/stock/home/quickaccess/data/QuickAccessService;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/home/quickaccess/data/model/QuickAccess;", "ColorUtils", "()Lio/reactivex/Single;", "Lbr/com/xpinc/stock/home/quickaccess/data/QuickAccessService;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuickAccessRepositoryImpl implements QuickAccessRepository {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final QuickAccessService IsEnabledMessage;

    @Inject
    public QuickAccessRepositoryImpl(QuickAccessService quickAccessService) {
        Intrinsics.checkNotNullParameter(quickAccessService, "");
        this.IsEnabledMessage = quickAccessService;
    }

    @Override // br.com.xpinc.stock.home.quickaccess.data.QuickAccessRepository
    public final Single<QuickAccess> ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.FlutterError();
            throw null;
        }
        Single<QuickAccess> singleFlutterError = this.IsEnabledMessage.FlutterError();
        int i3 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return singleFlutterError;
    }
}
