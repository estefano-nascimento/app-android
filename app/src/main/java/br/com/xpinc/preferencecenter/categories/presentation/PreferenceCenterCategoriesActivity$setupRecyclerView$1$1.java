package br.com.xpinc.preferencecenter.categories.presentation;

import br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class PreferenceCenterCategoriesActivity$setupRecyclerView$1$1 extends FunctionReferenceImpl implements Function1<PreferenceCenterCategory, Unit> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void IsEnabledMessageCompanion(PreferenceCenterCategory preferenceCenterCategory) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(preferenceCenterCategory, "");
            ((PreferenceCenterCategoriesViewModel) this.receiver).ColorUtils(preferenceCenterCategory);
        } else {
            Intrinsics.checkNotNullParameter(preferenceCenterCategory, "");
            ((PreferenceCenterCategoriesViewModel) this.receiver).ColorUtils(preferenceCenterCategory);
            int i3 = 9 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(PreferenceCenterCategory preferenceCenterCategory) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        IsEnabledMessageCompanion(preferenceCenterCategory);
        if (i3 != 0) {
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    PreferenceCenterCategoriesActivity$setupRecyclerView$1$1(Object obj) {
        super(1, obj, PreferenceCenterCategoriesViewModel.class, "ColorUtils", "ColorUtils(Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterCategory;)V", 0);
    }
}
