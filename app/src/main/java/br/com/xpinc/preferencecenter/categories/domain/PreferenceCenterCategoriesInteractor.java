package br.com.xpinc.preferencecenter.categories.domain;

import br.com.xpinc.preferencecenter.categories.domain.model.CheckBoxDataVO;
import br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategoriesVO;
import br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategory;
import io.reactivex.Completable;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/preferencecenter/categories/domain/PreferenceCenterCategoriesInteractor;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterCategoriesVO;", "ColorUtils", "()Lio/reactivex/Single;", "", "p0", "", "Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterCategory;", "p1", "Lio/reactivex/Completable;", "FlutterError", "(ZLjava/util/List;)Lio/reactivex/Completable;", "Lbr/com/xpinc/preferencecenter/categories/domain/model/CheckBoxDataVO;", "IsEnabledMessage", "(Z)Lbr/com/xpinc/preferencecenter/categories/domain/model/CheckBoxDataVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PreferenceCenterCategoriesInteractor {
    Single<PreferenceCenterCategoriesVO> ColorUtils();

    Completable FlutterError(boolean p0, List<PreferenceCenterCategory> p1);

    CheckBoxDataVO IsEnabledMessage(boolean p0);
}
