package br.com.xpinc.mobile.filters.category.util;

import br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class PeriodFullFilterDatePickerHelper$initialDatePickerDialogHelper$2$1 extends FunctionReferenceImpl implements Function1<SomaXpCategoryFilterItemVO, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    public final void ColorUtils(SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            PeriodFullFilterDatePickerHelper.FlutterError((PeriodFullFilterDatePickerHelper) this.receiver, somaXpCategoryFilterItemVO);
            int i3 = 11 / 0;
        } else {
            PeriodFullFilterDatePickerHelper.FlutterError((PeriodFullFilterDatePickerHelper) this.receiver, somaXpCategoryFilterItemVO);
        }
        int i4 = ColorUtilsCompanion + 21;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(somaXpCategoryFilterItemVO);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 85 / 0;
        }
        return unit;
    }

    PeriodFullFilterDatePickerHelper$initialDatePickerDialogHelper$2$1(Object obj) {
        super(1, obj, PeriodFullFilterDatePickerHelper.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;)V", 0);
    }
}
