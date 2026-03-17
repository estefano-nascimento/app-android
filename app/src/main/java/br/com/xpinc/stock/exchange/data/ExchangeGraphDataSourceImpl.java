package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.stock.exchange.data.service.ExchangeService;
import br.com.xpinc.stock.exchange.domain.ExchangeDataSource;
import br.com.xpinc.stock.exchange.domain.extension.QuoteExtensionsKt;
import br.com.xpinc.stock.exchange.domain.mapper.GraphMapperKt;
import br.com.xpinc.stock.exchange.domain.model.Graph;
import br.com.xpinc.stock.exchange.domain.model.GraphPoint;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.internal.operators.maybe.MaybeFilterSingle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0001\u0017B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\r\u001a\u0004\u0018\u00010\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/ExchangeGraphDataSourceImpl;", "Lbr/com/xpinc/stock/exchange/domain/ExchangeDataSource;", "Lbr/com/xpinc/stock/exchange/data/ExchangeGraphDataSource;", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeService;", "p0", "Ljava/util/Locale;", "p1", "<init>", "(Lbr/com/xpinc/stock/exchange/data/service/ExchangeService;Ljava/util/Locale;)V", "", "Lbr/com/xpinc/stock/exchange/domain/model/GraphPoint;", "Ljava/util/Date;", "", "FlutterError", "(Ljava/util/List;Ljava/util/Date;)Ljava/lang/Double;", "", "IsEnabledMessageCompanion", "(Ljava/util/List;Ljava/util/Date;)Ljava/util/List;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeService;", "IsEnabledMessage", "Ljava/util/Locale;", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ExchangeGraphDataSourceImpl extends ExchangeDataSource implements ExchangeGraphDataSource {
    private static final Integer ColorUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static final Map<String, Integer> IsEnabledMessage;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ExchangeService IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Locale ColorUtils;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = i | i4 | i3;
        int i8 = (~((~i3) | i4)) | i;
        int i9 = ~((~i) | i4);
        int i10 = i + i4 + i2 + (1132004924 * i5) + ((-2047965933) * i6);
        int i11 = i10 * i10;
        int i12 = ((1650805025 * i) - 289800192) + ((-1513965855) * i4) + ((-565098208) * i7) + (i8 * 565098208) + (565098208 * i9) + ((-2079064064) * i2) + (1823473664 * i5) + (830210048 * i6) + ((-1143341056) * i11);
        int i13 = ((i * (-767560105)) - 1188649921) + (i4 * (-767559017)) + (i7 * (-544)) + (i8 * 544) + (i9 * 544) + (i2 * (-767559561)) + (i5 * 1544553956) + (i6 * (-1468578859)) + (i11 * (-2108293120));
        int i14 = i12 + (i13 * i13 * (-2075787264));
        return i14 != 1 ? i14 != 2 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
    }

    @Inject
    public ExchangeGraphDataSourceImpl(ExchangeService exchangeService, Locale locale) {
        Intrinsics.checkNotNullParameter(exchangeService, "");
        Intrinsics.checkNotNullParameter(locale, "");
        this.IsEnabledMessage = exchangeService;
        this.ColorUtils = locale;
    }

    private static final Graph ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Graph graph = (Graph) function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 77;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return graph;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ExchangeGraphDataSourceImpl exchangeGraphDataSourceImpl = (ExchangeGraphDataSourceImpl) objArr[0];
        Graph graph = (Graph) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(exchangeGraphDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(graph, "");
        List listSortedWith = CollectionsKt.sortedWith(graph.getCandles(), new Comparator() { // from class: br.com.xpinc.stock.exchange.data.ExchangeGraphDataSourceImpl$getGraphForPeriodicityWithLastDay$lambda$1$$inlined$sortedBy$1
            private static int $ColorUtilsCompanion = 1;
            private static int $FlutterError;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int i2 = 2 % 2;
                int i3 = $FlutterError + 35;
                $ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                int iCompareValues = ComparisonsKt.compareValues(((GraphPoint) t).getDateDay(), ((GraphPoint) t2).getDateDay());
                int i5 = $FlutterError + 55;
                $ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return iCompareValues;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        List mutableList = CollectionsKt.toMutableList((Collection) listSortedWith);
        List mutableList2 = CollectionsKt.toMutableList((Collection) listSortedWith);
        graph.setCandles(IsEnabledMessageCompanion((List<GraphPoint>) mutableList, graph.getCandleTimeFecDate()));
        graph.setPreviousClosing(FlutterError((List<GraphPoint>) mutableList2, graph.getCandleTimeFecDate()));
        int i2 = FlutterError + 1;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return graph;
        }
        throw null;
    }

    private static final Graph IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Graph graph = (Graph) function1.invoke(obj);
        int i4 = FlutterError + 123;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return graph;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        rico.com.br.library.bull.socketsdk.data.model.Graph graph = (rico.com.br.library.bull.socketsdk.data.model.Graph) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(graph, "");
        Graph graphIsEnabledMessage = GraphMapperKt.IsEnabledMessage(graph);
        int i4 = FlutterError + 69;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return graphIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Graph FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Graph graph = (Graph) function1.invoke(obj);
        int i4 = FlutterError + 53;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return graph;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final boolean FlutterError(Date date, GraphPoint graphPoint) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(graphPoint, "");
            return Intrinsics.areEqual(graphPoint.getDateDay(), date);
        }
        Intrinsics.checkNotNullParameter(graphPoint, "");
        return !Intrinsics.areEqual(graphPoint.getDateDay(), date);
    }

    private static Double FlutterError(List<GraphPoint> p0, final Date p1) {
        int i = 2 % 2;
        CollectionsKt.retainAll((List) p0, new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangeGraphDataSourceImpl$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 7;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolValueOf = Boolean.valueOf(ExchangeGraphDataSourceImpl.ColorUtils(p1, (GraphPoint) obj));
                int i5 = FlutterError + 19;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return boolValueOf;
            }
        });
        if (!p0.isEmpty()) {
            return Double.valueOf(((GraphPoint) CollectionsKt.last((List) p0)).getClose());
        }
        int i2 = FlutterError;
        int i3 = i2 + 19;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 39;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 4 % 3;
        }
        return null;
    }

    private static List<GraphPoint> IsEnabledMessageCompanion(List<GraphPoint> p0, final Date p1) {
        int i = 2 % 2;
        CollectionsKt.retainAll((List) p0, new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangeGraphDataSourceImpl$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 63;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolValueOf = Boolean.valueOf(ExchangeGraphDataSourceImpl.IsEnabledMessage(p1, (GraphPoint) obj));
                if (i4 == 0) {
                    int i5 = 32 / 0;
                }
                return boolValueOf;
            }
        });
        int i2 = ToggleMessageCompanion + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return p0;
    }

    private static final boolean IsEnabledMessageCompanion(Date date, GraphPoint graphPoint) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(graphPoint, "");
            return Intrinsics.areEqual(graphPoint.getDateDay(), date);
        }
        Intrinsics.checkNotNullParameter(graphPoint, "");
        Intrinsics.areEqual(graphPoint.getDateDay(), date);
        throw null;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/ExchangeGraphDataSourceImpl$Companion;", "", "<init>", "()V", "", "", "", "IsEnabledMessage", "Ljava/util/Map;", "FlutterError", "ColorUtils", "Ljava/lang/Integer;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Map<String, Integer> mapMapOf = MapsKt.mapOf(TuplesKt.to("1Min", 1), TuplesKt.to("5Min", 5), TuplesKt.to("10Min", 10), TuplesKt.to("15Min", 15), TuplesKt.to("30Min", 30), TuplesKt.to("60Min", 60), TuplesKt.to("1D", 1440), TuplesKt.to("1S", 10080), TuplesKt.to("1M", 40320), TuplesKt.to("3M", 120960), TuplesKt.to("1A", 483840));
        IsEnabledMessage = mapMapOf;
        ColorUtils = mapMapOf.get("5Min");
        int i = WakelockPlusApiCompanion + 41;
        ToggleMessage = i % 128;
        if (i % 2 != 0) {
            int i2 = 5 / 0;
        }
    }

    private static final Graph ColorUtils(List list, String str, ExchangeGraphDataSourceImpl exchangeGraphDataSourceImpl, Graph graph) {
        Object next;
        double dDoubleValue;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(exchangeGraphDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(graph, "");
        Iterator it = list.iterator();
        int i2 = FlutterError + 31;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((Quote) next).getName(), str)) {
                break;
            }
        }
        Quote quote = (Quote) next;
        if (quote != null) {
            List<GraphPoint> candles = graph.getCandles();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(candles, 10));
            Iterator<T> it2 = candles.iterator();
            while (!(!it2.hasNext())) {
                GraphPoint graphPoint = (GraphPoint) it2.next();
                graphPoint.setCloseString(QuoteExtensionsKt.IsEnabledMessage(quote, graphPoint.getClose(), exchangeGraphDataSourceImpl.ColorUtils));
                graphPoint.setOpenString(QuoteExtensionsKt.IsEnabledMessage(quote, graphPoint.getOpen(), exchangeGraphDataSourceImpl.ColorUtils));
                graphPoint.setHighString(QuoteExtensionsKt.IsEnabledMessage(quote, graphPoint.getHigh(), exchangeGraphDataSourceImpl.ColorUtils));
                graphPoint.setLowString(QuoteExtensionsKt.IsEnabledMessage(quote, graphPoint.getLow(), exchangeGraphDataSourceImpl.ColorUtils));
                Double amountVolume = graphPoint.getAmountVolume();
                if (amountVolume != null) {
                    int i4 = ToggleMessageCompanion + 33;
                    FlutterError = i4 % 128;
                    if (i4 % 2 != 0) {
                        amountVolume.doubleValue();
                        throw null;
                    }
                    dDoubleValue = amountVolume.doubleValue();
                } else {
                    dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                }
                quote.setVWapString(QuoteExtensionsKt.IsEnabledMessage(quote, dDoubleValue, exchangeGraphDataSourceImpl.ColorUtils));
                arrayList.add(Unit.INSTANCE);
            }
        }
        return graph;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        List list = (List) objArr[0];
        String str = (String) objArr[1];
        ExchangeGraphDataSourceImpl exchangeGraphDataSourceImpl = (ExchangeGraphDataSourceImpl) objArr[2];
        Graph graph = (Graph) objArr[3];
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(list, str, exchangeGraphDataSourceImpl, graph);
        }
        ColorUtils(list, str, exchangeGraphDataSourceImpl, graph);
        throw null;
    }

    private static final Graph IsEnabledMessageCompanion(ExchangeGraphDataSourceImpl exchangeGraphDataSourceImpl, Graph graph) {
        return (Graph) IsEnabledMessageCompanion(-2071456250, MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), new Object[]{exchangeGraphDataSourceImpl, graph}, 2071456251, MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), MaybeFilterSingle.FilterMaybeObserver.ColorUtils());
    }

    private static final Graph FlutterError(rico.com.br.library.bull.socketsdk.data.model.Graph graph) {
        return (Graph) IsEnabledMessageCompanion(-1740207606, MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), new Object[]{graph}, 1740207606, MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), MaybeFilterSingle.FilterMaybeObserver.ColorUtils());
    }

    public static /* synthetic */ Graph ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Graph graphFlutterError = FlutterError(function1, obj);
        int i4 = ToggleMessageCompanion + 71;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 79 / 0;
        }
        return graphFlutterError;
    }

    public static /* synthetic */ Graph ColorUtils(rico.com.br.library.bull.socketsdk.data.model.Graph graph) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Graph graph2 = (Graph) IsEnabledMessageCompanion(-1740207606, MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), new Object[]{graph}, 1740207606, MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), MaybeFilterSingle.FilterMaybeObserver.ColorUtils());
        int i4 = ToggleMessageCompanion + 7;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return graph2;
    }

    public static /* synthetic */ Graph IsEnabledMessageCompanion(List list, String str, ExchangeGraphDataSourceImpl exchangeGraphDataSourceImpl, Graph graph) {
        return (Graph) IsEnabledMessageCompanion(-136105116, MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), new Object[]{list, str, exchangeGraphDataSourceImpl, graph}, 136105118, MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), MaybeFilterSingle.FilterMaybeObserver.ColorUtils());
    }

    public static /* synthetic */ Graph IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Graph graphToggleMessageCompanion = ToggleMessageCompanion(function1, obj);
        if (i3 == 0) {
            int i4 = 67 / 0;
        }
        int i5 = FlutterError + 41;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return graphToggleMessageCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Graph ColorUtilsCompanion(ExchangeGraphDataSourceImpl exchangeGraphDataSourceImpl, Graph graph) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (Graph) IsEnabledMessageCompanion(-2071456250, MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), new Object[]{exchangeGraphDataSourceImpl, graph}, 2071456251, MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), MaybeFilterSingle.FilterMaybeObserver.ColorUtils());
        }
        Object[] objArr = {exchangeGraphDataSourceImpl, graph};
        int i3 = 26 / 0;
        return (Graph) IsEnabledMessageCompanion(-2071456250, MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), objArr, 2071456251, MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), MaybeFilterSingle.FilterMaybeObserver.ColorUtils());
    }

    public static /* synthetic */ Graph ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Graph graphIsEnabledMessage = IsEnabledMessage(function1, obj);
        if (i3 != 0) {
            int i4 = 62 / 0;
        }
        return graphIsEnabledMessage;
    }

    public static /* synthetic */ boolean IsEnabledMessage(Date date, GraphPoint graphPoint) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(date, graphPoint);
        int i4 = FlutterError + 117;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return zIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ boolean ColorUtils(Date date, GraphPoint graphPoint) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zFlutterError = FlutterError(date, graphPoint);
        if (i3 == 0) {
            int i4 = 36 / 0;
        }
        int i5 = FlutterError + 109;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return zFlutterError;
    }
}
