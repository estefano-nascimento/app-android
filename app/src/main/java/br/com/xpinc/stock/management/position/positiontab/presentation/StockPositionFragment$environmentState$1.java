package br.com.xpinc.stock.management.position.positiontab.presentation;

import br.com.xpinc.stock.dynamic.data.model.OptionFilterVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StockPositionFragment$environmentState$1 extends FunctionReferenceImpl implements Function1<OptionFilterVO, Unit> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public final void ColorUtilsCompanion(OptionFilterVO optionFilterVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(optionFilterVO, "");
        ((StockPositionFragmentViewModel) this.receiver).ColorUtilsCompanion(optionFilterVO);
        int i4 = ColorUtils + 59;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(OptionFilterVO optionFilterVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(optionFilterVO);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 47;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    StockPositionFragment$environmentState$1(Object obj) {
        super(1, obj, StockPositionFragmentViewModel.class, "onFilterSelected", "onFilterSelected(Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;)V", 0);
    }
}
