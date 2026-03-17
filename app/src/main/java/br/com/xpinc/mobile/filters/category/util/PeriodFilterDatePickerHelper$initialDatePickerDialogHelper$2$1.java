package br.com.xpinc.mobile.filters.category.util;

import br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class PeriodFilterDatePickerHelper$initialDatePickerDialogHelper$2$1 extends FunctionReferenceImpl implements Function1<SomaXpCategoryFilterItemVO, Unit> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public final void IsEnabledMessage(SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            PeriodFilterDatePickerHelper.ColorUtilsCompanion((PeriodFilterDatePickerHelper) this.receiver, somaXpCategoryFilterItemVO);
            throw null;
        }
        PeriodFilterDatePickerHelper.ColorUtilsCompanion((PeriodFilterDatePickerHelper) this.receiver, somaXpCategoryFilterItemVO);
        int i3 = IsEnabledMessageCompanion + 95;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 39 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(somaXpCategoryFilterItemVO);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 61;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    PeriodFilterDatePickerHelper$initialDatePickerDialogHelper$2$1(Object obj) {
        super(1, obj, PeriodFilterDatePickerHelper.class, "ColorUtils", "ColorUtils(Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;)V", 0);
    }
}
