package br.com.xpinc.stock.trading.order.presentation.view;

import br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StockTradingOrderFragment$showRetryFeedback$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ((StockTradingOrderViewModel) this.receiver).WakelockPlusApi();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ((StockTradingOrderViewModel) this.receiver).WakelockPlusApi();
        int i3 = ColorUtils + 11;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 9 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ColorUtils();
        if (i3 != 0) {
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i4 = ColorUtils + 1;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    StockTradingOrderFragment$showRetryFeedback$1$1(Object obj) {
        super(0, obj, StockTradingOrderViewModel.class, "retry", "retry()V", 0);
    }
}
