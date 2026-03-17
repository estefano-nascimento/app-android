package br.com.xpinc.preferencecenter.categories.presentation;

import br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategoriesVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class PreferenceCenterCategoriesActivity$bindObservers$1 extends FunctionReferenceImpl implements Function1<PreferenceCenterCategoriesVO, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    public final void FlutterError(PreferenceCenterCategoriesVO preferenceCenterCategoriesVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(preferenceCenterCategoriesVO, "");
        Object[] objArr = {(PreferenceCenterCategoriesActivity) this.receiver, preferenceCenterCategoriesVO};
        PreferenceCenterCategoriesActivity.IsEnabledMessage(-49789009, 49789011, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), objArr, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
        int i4 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 24 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(PreferenceCenterCategoriesVO preferenceCenterCategoriesVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(preferenceCenterCategoriesVO);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    PreferenceCenterCategoriesActivity$bindObservers$1(Object obj) {
        super(1, obj, PreferenceCenterCategoriesActivity.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterCategoriesVO;)V", 0);
    }
}
