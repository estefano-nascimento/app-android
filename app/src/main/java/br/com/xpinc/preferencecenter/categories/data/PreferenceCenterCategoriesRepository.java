package br.com.xpinc.preferencecenter.categories.data;

import br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategoriesVO;
import br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterPermitAllRequest;
import io.reactivex.Completable;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u0006\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u000b"}, d2 = {"Lbr/com/xpinc/preferencecenter/categories/data/PreferenceCenterCategoriesRepository;", "", "", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterCategoriesVO;", "IsEnabledMessage", "(I)Lio/reactivex/Single;", "Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterPermitAllRequest;", "p1", "Lio/reactivex/Completable;", "(Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterPermitAllRequest;I)Lio/reactivex/Completable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PreferenceCenterCategoriesRepository {
    Completable IsEnabledMessage(PreferenceCenterPermitAllRequest p0, int p1);

    Single<PreferenceCenterCategoriesVO> IsEnabledMessage(int p0);
}
