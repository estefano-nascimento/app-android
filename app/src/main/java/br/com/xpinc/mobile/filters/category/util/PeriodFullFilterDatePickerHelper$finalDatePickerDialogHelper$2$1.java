package br.com.xpinc.mobile.filters.category.util;

import br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class PeriodFullFilterDatePickerHelper$finalDatePickerDialogHelper$2$1 extends FunctionReferenceImpl implements Function1<SomaXpCategoryFilterItemVO, Unit> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void FlutterError(SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            PeriodFullFilterDatePickerHelper.FlutterError((PeriodFullFilterDatePickerHelper) this.receiver, somaXpCategoryFilterItemVO);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PeriodFullFilterDatePickerHelper.FlutterError((PeriodFullFilterDatePickerHelper) this.receiver, somaXpCategoryFilterItemVO);
        int i3 = ColorUtils + 9;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 36 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(somaXpCategoryFilterItemVO);
        if (i3 == 0) {
            return Unit.INSTANCE;
        }
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    PeriodFullFilterDatePickerHelper$finalDatePickerDialogHelper$2$1(Object obj) {
        super(1, obj, PeriodFullFilterDatePickerHelper.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;)V", 0);
    }
}
