package br.com.xpinc.mobile.filters.category.util;

import br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class PeriodFilterDatePickerHelper$finalDatePickerDialogHelper$2$1 extends FunctionReferenceImpl implements Function1<SomaXpCategoryFilterItemVO, Unit> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    public final void ColorUtils(SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PeriodFilterDatePickerHelper.ColorUtilsCompanion((PeriodFilterDatePickerHelper) this.receiver, somaXpCategoryFilterItemVO);
        int i4 = IsEnabledMessage + 105;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(somaXpCategoryFilterItemVO);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    PeriodFilterDatePickerHelper$finalDatePickerDialogHelper$2$1(Object obj) {
        super(1, obj, PeriodFilterDatePickerHelper.class, "ColorUtils", "ColorUtils(Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;)V", 0);
    }
}
