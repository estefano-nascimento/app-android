package br.com.xpinc.preferencecenter.categories.data;

import br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategoriesVO;
import br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterPermitAllRequest;
import io.reactivex.Completable;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\t\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/preferencecenter/categories/data/PreferenceCenterCategoriesRepositoryImpl;", "Lbr/com/xpinc/preferencecenter/categories/data/PreferenceCenterCategoriesRepository;", "Lbr/com/xpinc/preferencecenter/categories/data/PreferenceCenterCategoriesService;", "p0", "<init>", "(Lbr/com/xpinc/preferencecenter/categories/data/PreferenceCenterCategoriesService;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterCategoriesVO;", "IsEnabledMessage", "(I)Lio/reactivex/Single;", "Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterPermitAllRequest;", "p1", "Lio/reactivex/Completable;", "(Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterPermitAllRequest;I)Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/preferencecenter/categories/data/PreferenceCenterCategoriesService;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreferenceCenterCategoriesRepositoryImpl implements PreferenceCenterCategoriesRepository {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final PreferenceCenterCategoriesService ColorUtilsCompanion;

    @Inject
    public PreferenceCenterCategoriesRepositoryImpl(PreferenceCenterCategoriesService preferenceCenterCategoriesService) {
        Intrinsics.checkNotNullParameter(preferenceCenterCategoriesService, "");
        this.ColorUtilsCompanion = preferenceCenterCategoriesService;
    }

    @Override // br.com.xpinc.preferencecenter.categories.data.PreferenceCenterCategoriesRepository
    public final Single<PreferenceCenterCategoriesVO> IsEnabledMessage(int p0) {
        Single<PreferenceCenterCategoriesVO> singleIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            singleIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage(p0);
            int i3 = 74 / 0;
        } else {
            singleIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage(p0);
        }
        int i4 = ColorUtils + 109;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return singleIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.preferencecenter.categories.data.PreferenceCenterCategoriesRepository
    public final Completable IsEnabledMessage(PreferenceCenterPermitAllRequest p0, int p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return this.ColorUtilsCompanion.IsEnabledMessage(p0, p1);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Completable completableIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage(p0, p1);
        int i3 = 43 / 0;
        return completableIsEnabledMessage;
    }
}
