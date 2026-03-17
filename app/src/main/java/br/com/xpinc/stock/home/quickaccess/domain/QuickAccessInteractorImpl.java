package br.com.xpinc.stock.home.quickaccess.domain;

import br.com.xpinc.stock.home.quickaccess.data.QuickAccessRepository;
import br.com.xpinc.stock.home.quickaccess.data.model.QuickAccess;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/home/quickaccess/domain/QuickAccessInteractorImpl;", "Lbr/com/xpinc/stock/home/quickaccess/domain/QuickAccessInteractor;", "Lbr/com/xpinc/stock/home/quickaccess/data/QuickAccessRepository;", "p0", "<init>", "(Lbr/com/xpinc/stock/home/quickaccess/data/QuickAccessRepository;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/home/quickaccess/data/model/QuickAccess;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/home/quickaccess/data/QuickAccessRepository;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuickAccessInteractorImpl implements QuickAccessInteractor {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final QuickAccessRepository ColorUtils;

    @Inject
    public QuickAccessInteractorImpl(QuickAccessRepository quickAccessRepository) {
        Intrinsics.checkNotNullParameter(quickAccessRepository, "");
        this.ColorUtils = quickAccessRepository;
    }

    @Override // br.com.xpinc.stock.home.quickaccess.domain.QuickAccessInteractor
    public final Single<QuickAccess> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.ColorUtils();
            throw null;
        }
        Single<QuickAccess> singleColorUtils = this.ColorUtils.ColorUtils();
        int i3 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 54 / 0;
        }
        return singleColorUtils;
    }
}
