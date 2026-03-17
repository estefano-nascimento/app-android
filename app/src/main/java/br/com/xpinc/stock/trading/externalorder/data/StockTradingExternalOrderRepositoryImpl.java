package br.com.xpinc.stock.trading.externalorder.data;

import br.com.xpinc.stock.trading.externalorder.data.model.StockTradingExternalOrderResponse;
import br.com.xpinc.stock.trading.externalorder.data.model.StockTradingExternalOrderResponseKt;
import br.com.xpinc.stock.trading.externalorder.domain.model.StockTradingExternalOrder;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\t\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b*\b\u0012\u0004\u0012\u00020\b0\u00070\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/trading/externalorder/data/StockTradingExternalOrderRepositoryImpl;", "Lbr/com/xpinc/stock/trading/externalorder/data/StockTradingExternalOrderRepository;", "Lbr/com/xpinc/stock/trading/externalorder/data/StockTradingExternalOrderService;", "p0", "<init>", "(Lbr/com/xpinc/stock/trading/externalorder/data/StockTradingExternalOrderService;)V", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/stock/trading/externalorder/domain/model/StockTradingExternalOrder;", "FlutterError", "()Lio/reactivex/Single;", "IsEnabledMessage", "Lbr/com/xpinc/stock/trading/externalorder/data/StockTradingExternalOrderService;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingExternalOrderRepositoryImpl implements StockTradingExternalOrderRepository {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final StockTradingExternalOrderService ColorUtils;

    @Inject
    public StockTradingExternalOrderRepositoryImpl(StockTradingExternalOrderService stockTradingExternalOrderService) {
        Intrinsics.checkNotNullParameter(stockTradingExternalOrderService, "");
        this.ColorUtils = stockTradingExternalOrderService;
    }

    private static final List ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (List) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.externalorder.data.StockTradingExternalOrderRepository
    public final Single<List<StockTradingExternalOrder>> FlutterError() {
        int i = 2 % 2;
        Single<List<StockTradingExternalOrderResponse>> singleFlutterError = this.ColorUtils.FlutterError();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.externalorder.data.StockTradingExternalOrderRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 21;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                List listColorUtilsCompanion = StockTradingExternalOrderRepositoryImpl.ColorUtilsCompanion((List) obj);
                int i5 = ColorUtilsCompanion + 103;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return listColorUtilsCompanion;
            }
        };
        Single map = singleFlutterError.map(new Function() { // from class: br.com.xpinc.stock.trading.externalorder.data.StockTradingExternalOrderRepositoryImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 61;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                List listIsEnabledMessage = StockTradingExternalOrderRepositoryImpl.IsEnabledMessage(function1, obj);
                int i5 = FlutterError + 125;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return listIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        throw null;
    }

    private static final List FlutterError(List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 4 % 5;
        }
        while (it.hasNext()) {
            int i4 = IsEnabledMessageCompanion + 81;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            arrayList.add(StockTradingExternalOrderResponseKt.FlutterError((StockTradingExternalOrderResponse) it.next()));
        }
        return arrayList;
    }

    public static /* synthetic */ List ColorUtilsCompanion(List list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        List listFlutterError = FlutterError(list);
        if (i3 == 0) {
            int i4 = 8 / 0;
        }
        return listFlutterError;
    }

    public static /* synthetic */ List IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List listColorUtils = ColorUtils(function1, obj);
        int i4 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return listColorUtils;
    }
}
