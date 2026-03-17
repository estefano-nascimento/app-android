package br.com.xpinc.stock.exchange.domain.mapper;

import android.content.res.Resources;
import br.com.xpinc.stock.exchange.domain.extension.StringExtensionKt;
import br.com.xpinc.stock.exchange.domain.model.Custody;
import br.com.xpinc.stock.exchange.domain.model.Limit;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.exchange.domain.model.StockPosition;
import br.com.xpinc.stock.exchange.domain.model.TradeModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.model.OrderTimeInForce;
import rico.com.br.library.bull.socketsdk.data.model.Side;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\r\u001a\u0004\u0018\u00010\u0010*\u00020\u000f¢\u0006\u0004\b\r\u0010\u0011\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u000b*\u00020\f¢\u0006\u0004\b\u0005\u0010\u0012\u001a\u0013\u0010\t\u001a\u0004\u0018\u00010\u000f*\u00020\u0010¢\u0006\u0004\b\t\u0010\u0013\u001a\u0011\u0010\r\u001a\u00020\u0015*\u00020\u0014¢\u0006\u0004\b\r\u0010\u0016\u001aC\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0017*\b\u0012\u0004\u0012\u00020\u00000\u00172\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001e\u001a-\u0010\t\u001a\u00020\u001c*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00182\b\u0010\u0004\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001a¢\u0006\u0004\b\t\u0010\u001f"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "Ljava/util/Locale;", "p0", "Landroid/content/res/Resources;", "p1", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;Ljava/util/Locale;Landroid/content/res/Resources;)Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "Lrico/com/br/library/bull/socketsdk/data/model/Order;", "Lbr/com/xpinc/stock/exchange/domain/model/Order;", "FlutterError", "(Lrico/com/br/library/bull/socketsdk/data/model/Order;)Lbr/com/xpinc/stock/exchange/domain/model/Order;", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "Lrico/com/br/library/bull/socketsdk/data/model/Side;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/exchange/domain/model/Side;)Lrico/com/br/library/bull/socketsdk/data/model/Side;", "Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;", "(Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;)Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;", "(Lrico/com/br/library/bull/socketsdk/data/model/Side;)Lbr/com/xpinc/stock/exchange/domain/model/Side;", "(Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;)Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "Lrico/com/br/library/bull/socketsdk/data/model/Limit;", "Lbr/com/xpinc/stock/exchange/domain/model/Limit;", "(Lrico/com/br/library/bull/socketsdk/data/model/Limit;)Lbr/com/xpinc/stock/exchange/domain/model/Limit;", "", "Lbr/com/xpinc/stock/exchange/domain/model/Custody;", "p2", "", "p3", "Lbr/com/xpinc/stock/exchange/domain/model/StockPosition;", "IsEnabledMessageCompanion", "(Ljava/util/List;Landroid/content/res/Resources;Ljava/util/Locale;Ljava/util/List;Z)Ljava/util/List;", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;Lbr/com/xpinc/stock/exchange/domain/model/Custody;Lbr/com/xpinc/stock/exchange/domain/model/Custody;Z)Lbr/com/xpinc/stock/exchange/domain/model/StockPosition;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ExchangeModelMapperKt {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final br.com.xpinc.stock.exchange.domain.model.Quote ColorUtilsCompanion(br.com.xpinc.stock.exchange.domain.model.Quote r61, java.util.Locale r62, android.content.res.Resources r63) {
        /*
            Method dump skipped, instruction units count: 555
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.domain.mapper.ExchangeModelMapperKt.ColorUtilsCompanion(br.com.xpinc.stock.exchange.domain.model.Quote, java.util.Locale, android.content.res.Resources):br.com.xpinc.stock.exchange.domain.model.Quote");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final br.com.xpinc.stock.exchange.domain.model.Order FlutterError(rico.com.br.library.bull.socketsdk.data.model.Order r65) {
        /*
            Method dump skipped, instruction units count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.domain.mapper.ExchangeModelMapperKt.FlutterError(rico.com.br.library.bull.socketsdk.data.model.Order):br.com.xpinc.stock.exchange.domain.model.Order");
    }

    public static final Limit IsEnabledMessage(rico.com.br.library.bull.socketsdk.data.model.Limit limit) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(limit, "");
        Limit limit2 = new Limit(limit.getCheckSpecial(), limit.getClientCode(), limit.getCurrentAccountBalance(), limit.getDirectionalHazard(), limit.getExposition(), limit.getHedge(), limit.getTotalPatrimony(), limit.getWarrantiesAvailable(), limit.getWarrantiesUsed());
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return limit2;
    }

    public static final List<StockPosition> IsEnabledMessageCompanion(List<Quote> list, Resources resources, Locale locale, List<Custody> list2, boolean z) {
        Object obj;
        Object next;
        Object next2;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(locale, "");
        Intrinsics.checkNotNullParameter(list2, "");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Quote quoteColorUtilsCompanion = ColorUtilsCompanion((Quote) it.next(), locale, resources);
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = list2.iterator();
            int i2 = IsEnabledMessage + 75;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            while (it2.hasNext()) {
                int i4 = IsEnabledMessage + 21;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    next2 = it2.next();
                    int i5 = 30 / 0;
                    if (!(!Intrinsics.areEqual(((Custody) next2).getStock(), r2.getName()))) {
                        arrayList2.add(next2);
                    }
                } else {
                    next2 = it2.next();
                    if (!(!Intrinsics.areEqual(((Custody) next2).getStock(), r2.getName()))) {
                        arrayList2.add(next2);
                    }
                }
            }
            ArrayList arrayList3 = arrayList2;
            Iterator it3 = arrayList3.iterator();
            int i6 = ColorUtilsCompanion + 37;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            while (true) {
                obj = null;
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
                if (((Custody) next).getModule() == TradeModule.SWING_TRADE) {
                    break;
                }
            }
            Custody custody = (Custody) next;
            Iterator it4 = arrayList3.iterator();
            int i8 = IsEnabledMessage + 55;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            while (true) {
                if (it4.hasNext()) {
                    Object next3 = it4.next();
                    if (((Custody) next3).getModule() == TradeModule.DAY_TRADE) {
                        obj = next3;
                        break;
                    }
                }
            }
            arrayList.add(FlutterError(quoteColorUtilsCompanion, custody, (Custody) obj, z));
        }
        return arrayList;
    }

    public static final StockPosition FlutterError(Quote quote, Custody custody, Custody custody2, boolean z) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(quote, "");
        String name = quote.getName();
        Intrinsics.checkNotNull(name);
        StockPosition stockPosition = new StockPosition(name, quote.getValue(), null, null, quote.getMultiplier(), Boolean.valueOf(z), custody, custody2, null, null, null, null, null, 7948, null);
        int i2 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 82 / 0;
        }
        return stockPosition;
    }

    public static final Side IsEnabledMessage(br.com.xpinc.stock.exchange.domain.model.Side side) {
        String lowerCase;
        Object[] enumConstants;
        int length;
        int i;
        Object obj;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(side, "");
            lowerCase = StringExtensionKt.ColorUtilsCompanion(side.name()).toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "");
            enumConstants = Side.class.getEnumConstants();
            Intrinsics.checkNotNullExpressionValue(enumConstants, "");
            length = enumConstants.length;
            i = 1;
        } else {
            Intrinsics.checkNotNullParameter(side, "");
            lowerCase = StringExtensionKt.ColorUtilsCompanion(side.name()).toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "");
            enumConstants = Side.class.getEnumConstants();
            Intrinsics.checkNotNullExpressionValue(enumConstants, "");
            length = enumConstants.length;
            i = 0;
        }
        while (true) {
            if (i >= length) {
                obj = null;
                break;
            }
            obj = enumConstants[i];
            Intrinsics.checkNotNullExpressionValue(StringExtensionKt.ColorUtilsCompanion(((Enum) obj).name()).toLowerCase(), "");
            if (!(!Intrinsics.areEqual(r6, lowerCase))) {
                break;
            }
            int i4 = IsEnabledMessage + 91;
            ColorUtilsCompanion = i4 % 128;
            i = i4 % 2 == 0 ? i + 66 : i + 1;
        }
        return (Side) ((Enum) obj);
    }

    public static final OrderTimeInForce IsEnabledMessage(br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce orderTimeInForce) {
        Object obj;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(orderTimeInForce, "");
        String lowerCase = StringExtensionKt.ColorUtilsCompanion(orderTimeInForce.name()).toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        Object[] enumConstants = OrderTimeInForce.class.getEnumConstants();
        Intrinsics.checkNotNullExpressionValue(enumConstants, "");
        int length = enumConstants.length;
        int i2 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = 0;
        while (true) {
            obj = null;
            if (i4 >= length) {
                break;
            }
            int i5 = IsEnabledMessage + 63;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                String lowerCase2 = StringExtensionKt.ColorUtilsCompanion(((Enum) enumConstants[i4]).name()).toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "");
                Intrinsics.areEqual(lowerCase2, lowerCase);
                obj.hashCode();
                throw null;
            }
            obj = enumConstants[i4];
            String lowerCase3 = StringExtensionKt.ColorUtilsCompanion(((Enum) obj).name()).toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "");
            if (Intrinsics.areEqual(lowerCase3, lowerCase)) {
                break;
            }
            i4++;
        }
        return (OrderTimeInForce) ((Enum) obj);
    }

    private static br.com.xpinc.stock.exchange.domain.model.Side ColorUtilsCompanion(Side side) {
        String lowerCase;
        Object[] enumConstants;
        int length;
        int i;
        Object obj;
        Object obj2;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(side, "");
            lowerCase = StringExtensionKt.ColorUtilsCompanion(side.name()).toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "");
            enumConstants = br.com.xpinc.stock.exchange.domain.model.Side.class.getEnumConstants();
            Intrinsics.checkNotNullExpressionValue(enumConstants, "");
            length = enumConstants.length;
            i = 1;
        } else {
            Intrinsics.checkNotNullParameter(side, "");
            lowerCase = StringExtensionKt.ColorUtilsCompanion(side.name()).toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "");
            enumConstants = br.com.xpinc.stock.exchange.domain.model.Side.class.getEnumConstants();
            Intrinsics.checkNotNullExpressionValue(enumConstants, "");
            length = enumConstants.length;
            i = 0;
        }
        while (true) {
            obj = null;
            if (i >= length) {
                obj2 = null;
                break;
            }
            obj2 = enumConstants[i];
            String lowerCase2 = StringExtensionKt.ColorUtilsCompanion(((Enum) obj2).name()).toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "");
            if (Intrinsics.areEqual(lowerCase2, lowerCase)) {
                break;
            }
            i++;
            int i4 = IsEnabledMessage + 31;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        br.com.xpinc.stock.exchange.domain.model.Side side2 = (br.com.xpinc.stock.exchange.domain.model.Side) ((Enum) obj2);
        int i6 = ColorUtilsCompanion + 7;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return side2;
        }
        obj.hashCode();
        throw null;
    }

    private static br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce FlutterError(OrderTimeInForce orderTimeInForce) {
        String lowerCase;
        Object[] enumConstants;
        int length;
        Object obj;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(orderTimeInForce, "");
            lowerCase = StringExtensionKt.ColorUtilsCompanion(orderTimeInForce.name()).toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "");
            enumConstants = br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce.class.getEnumConstants();
            Intrinsics.checkNotNullExpressionValue(enumConstants, "");
            length = enumConstants.length;
        } else {
            Intrinsics.checkNotNullParameter(orderTimeInForce, "");
            lowerCase = StringExtensionKt.ColorUtilsCompanion(orderTimeInForce.name()).toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "");
            enumConstants = br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce.class.getEnumConstants();
            Intrinsics.checkNotNullExpressionValue(enumConstants, "");
            length = enumConstants.length;
        }
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                obj = null;
                break;
            }
            int i4 = IsEnabledMessage + 97;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            obj = enumConstants[i3];
            String lowerCase2 = StringExtensionKt.ColorUtilsCompanion(((Enum) obj).name()).toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "");
            if (Intrinsics.areEqual(lowerCase2, lowerCase)) {
                break;
            }
            i3++;
        }
        return (br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce) ((Enum) obj);
    }
}
