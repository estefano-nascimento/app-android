package br.com.xpinc.preferencecenter.categories.domain;

import br.com.xpinc.preferencecenter.R;
import br.com.xpinc.preferencecenter.categories.data.PreferenceCenterCategoriesRepository;
import br.com.xpinc.preferencecenter.categories.domain.model.CheckBoxDataVO;
import br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategoriesVO;
import br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategory;
import br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterPermitAllRequest;
import br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterPermitCategoryItem;
import br.com.xpinc.preferencecenter.core.data.PreferenceCenterRemoteConfigRepository;
import io.reactivex.Completable;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0018R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a"}, d2 = {"Lbr/com/xpinc/preferencecenter/categories/domain/PreferenceCenterCategoriesInteractorImpl;", "Lbr/com/xpinc/preferencecenter/categories/domain/PreferenceCenterCategoriesInteractor;", "Lbr/com/xpinc/preferencecenter/categories/data/PreferenceCenterCategoriesRepository;", "p0", "Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterRemoteConfigRepository;", "p1", "<init>", "(Lbr/com/xpinc/preferencecenter/categories/data/PreferenceCenterCategoriesRepository;Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterRemoteConfigRepository;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterCategoriesVO;", "ColorUtils", "()Lio/reactivex/Single;", "", "", "Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterCategory;", "Lio/reactivex/Completable;", "FlutterError", "(ZLjava/util/List;)Lio/reactivex/Completable;", "Lbr/com/xpinc/preferencecenter/categories/domain/model/CheckBoxDataVO;", "IsEnabledMessage", "(Z)Lbr/com/xpinc/preferencecenter/categories/domain/model/CheckBoxDataVO;", "", "IsEnabledMessageCompanion", "(Z)I", "Lbr/com/xpinc/preferencecenter/categories/data/PreferenceCenterCategoriesRepository;", "ColorUtilsCompanion", "Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterRemoteConfigRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreferenceCenterCategoriesInteractorImpl implements PreferenceCenterCategoriesInteractor {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final PreferenceCenterCategoriesRepository FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final PreferenceCenterRemoteConfigRepository IsEnabledMessage;

    @Inject
    public PreferenceCenterCategoriesInteractorImpl(PreferenceCenterCategoriesRepository preferenceCenterCategoriesRepository, PreferenceCenterRemoteConfigRepository preferenceCenterRemoteConfigRepository) {
        Intrinsics.checkNotNullParameter(preferenceCenterCategoriesRepository, "");
        Intrinsics.checkNotNullParameter(preferenceCenterRemoteConfigRepository, "");
        this.FlutterError = preferenceCenterCategoriesRepository;
        this.IsEnabledMessage = preferenceCenterRemoteConfigRepository;
    }

    @Override // br.com.xpinc.preferencecenter.categories.domain.PreferenceCenterCategoriesInteractor
    public final Single<PreferenceCenterCategoriesVO> ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Single<PreferenceCenterCategoriesVO> singleIsEnabledMessage = this.FlutterError.IsEnabledMessage(this.IsEnabledMessage.IsEnabledMessage());
        int i4 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 45 / 0;
        }
        return singleIsEnabledMessage;
    }

    @Override // br.com.xpinc.preferencecenter.categories.domain.PreferenceCenterCategoriesInteractor
    public final Completable FlutterError(boolean p0, List<PreferenceCenterCategory> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        List<PreferenceCenterCategory> list = p1;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        int i2 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            arrayList.add(new PreferenceCenterPermitCategoryItem(((PreferenceCenterCategory) it.next()).getId(), p0));
            int i4 = IsEnabledMessageCompanion + 47;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        return this.FlutterError.IsEnabledMessage(new PreferenceCenterPermitAllRequest(arrayList), this.IsEnabledMessage.IsEnabledMessage());
    }

    @Override // br.com.xpinc.preferencecenter.categories.domain.PreferenceCenterCategoriesInteractor
    public final CheckBoxDataVO IsEnabledMessage(boolean p0) {
        int i = 2 % 2;
        CheckBoxDataVO checkBoxDataVO = new CheckBoxDataVO(p0, IsEnabledMessageCompanion(p0));
        int i2 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return checkBoxDataVO;
    }

    private static int IsEnabledMessageCompanion(boolean p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (!p0) {
            return R.drawable.IsEnabledMessageCompanion;
        }
        int i4 = R.drawable.FlutterError;
        int i5 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }
}
