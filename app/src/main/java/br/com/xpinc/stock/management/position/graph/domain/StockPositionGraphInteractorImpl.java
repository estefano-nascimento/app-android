package br.com.xpinc.stock.management.position.graph.domain;

import br.com.xpinc.stock.exchange.data.model.AveragePriceStatusEnum;
import br.com.xpinc.stock.exchange.domain.model.StockPosition;
import br.com.xpinc.stock.management.position.graph.domain.mapper.StockPositionGraphMapperKt;
import br.com.xpinc.stock.management.position.graph.domain.model.StockPositionGraph;
import br.com.xpinc.stock.management.position.graph.domain.model.StockPositionMaxMinGraph;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugins.webviewflutter.PigeonApiWebResourceError;
import io.reactivex.Observable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\r\u0018\u0000 &2\u00020\u0001:\u0001&B+\b\u0007\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000e\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0003\u0012\u0004\u0012\u00020\r0\u000b0\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\u00102\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\f0\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0013\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0003\u0012\u0004\u0012\u00020\r0\u000b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0015\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0003\u0012\u0004\u0012\u00020\r0\u000b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J/\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0003\u0012\u0004\u0012\u00020\r0\u000b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u00192\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u00192\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u001d\u0010\u0018J\u001d\u0010\u001e\u001a\u00020\u00192\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u001e\u0010\u001bJ\u001d\u0010\u000e\u001a\u00020\u00192\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u001bJ\u001d\u0010\u001f\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u001f\u0010\u0018J\u001d\u0010 \u001a\u00020\u00192\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b \u0010\u001bJ\u001d\u0010!\u001a\u00020\u00192\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b!\u0010\u001bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u000e\u0010\"J\u000f\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\b \u0010#J\u001f\u0010!\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u0019H\u0002¢\u0006\u0004\b!\u0010$R \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010%R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010%"}, d2 = {"Lbr/com/xpinc/stock/management/position/graph/domain/StockPositionGraphInteractorImpl;", "Lbr/com/xpinc/stock/management/position/graph/domain/StockPositionGraphInteractor;", "Lio/reactivex/subjects/BehaviorSubject;", "", "Lbr/com/xpinc/stock/exchange/domain/model/StockPosition;", "p0", "", "p1", "<init>", "(Lio/reactivex/subjects/BehaviorSubject;Lio/reactivex/subjects/BehaviorSubject;)V", "Lio/reactivex/Observable;", "Lkotlin/Pair;", "Lbr/com/xpinc/stock/management/position/graph/domain/model/StockPositionGraph;", "Lbr/com/xpinc/stock/management/position/graph/domain/model/StockPositionMaxMinGraph;", "IsEnabledMessage", "()Lio/reactivex/Observable;", "", "IsEnabledMessageCompanion", "(Ljava/util/List;)Z", "WakelockPlusApi", "(Ljava/util/List;)Lkotlin/Pair;", "WakelockPlusApiCompanion", "ToggleMessage", "WakelockPlusApiCompanioncodec2", "(Ljava/util/List;)Lbr/com/xpinc/stock/management/position/graph/domain/model/StockPositionMaxMinGraph;", "", "ToggleMessageCompanion", "(Ljava/util/List;)D", "ColorUtilsCompanion", "WakelockPlusApiCodec", "Messages_gKt", "WakelockPlusApiCompanionExternalSyntheticLambda1", "FlutterError", "ColorUtils", "(DD)Lbr/com/xpinc/stock/management/position/graph/domain/model/StockPositionMaxMinGraph;", "()Lbr/com/xpinc/stock/management/position/graph/domain/model/StockPositionMaxMinGraph;", "(DD)D", "Lio/reactivex/subjects/BehaviorSubject;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionGraphInteractorImpl implements StockPositionGraphInteractor {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    private final BehaviorSubject<List<StockPosition>> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final BehaviorSubject<String> IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = ~i;
        int i11 = i9 | (~(i10 | i5));
        int i12 = (~(i5 | i7)) | (~(i8 | i10));
        int i13 = ~(i4 | i);
        int i14 = i12 | i13;
        int i15 = i13 | i11;
        int i16 = i4 + i + i6 + ((-1585779005) * i3) + (640148872 * i2);
        int i17 = i16 * i16;
        int i18 = (i4 * 308833806) + 153878528 + (308833806 * i) + ((-448846874) * i11) + ((-224423437) * i14) + (224423437 * i15) + (84410368 * i6) + (1159200768 * i3) + ((-734003200) * i2) + (2089549824 * i17);
        int i19 = (i4 * (-1291220770)) + 263398195 + (i * (-1291220770)) + (i11 * (-1802)) + (i14 * (-901)) + (i15 * 901) + (i6 * (-1291221671)) + (i3 * (-1079815989)) + (i2 * 669414472) + (i17 * 145489920);
        int i20 = i18 + (i19 * i19 * (-1699479552));
        if (i20 == 1) {
            return FlutterError(objArr);
        }
        if (i20 != 2) {
            return i20 != 3 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr);
        }
        List list = (List) objArr[0];
        String str = (String) objArr[1];
        int i21 = 2 % 2;
        int i22 = ColorUtils + 35;
        ColorUtilsCompanion = i22 % 128;
        int i23 = i22 % 2;
        Pair pairIsEnabledMessage = IsEnabledMessage(list, str);
        int i24 = ColorUtilsCompanion + 45;
        ColorUtils = i24 % 128;
        int i25 = i24 % 2;
        return pairIsEnabledMessage;
    }

    @Inject
    public StockPositionGraphInteractorImpl(BehaviorSubject<List<StockPosition>> behaviorSubject, BehaviorSubject<String> behaviorSubject2) {
        Intrinsics.checkNotNullParameter(behaviorSubject, "");
        Intrinsics.checkNotNullParameter(behaviorSubject2, "");
        this.FlutterError = behaviorSubject;
        this.IsEnabledMessageCompanion = behaviorSubject2;
    }

    private static final Pair IsEnabledMessage(List list, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str, "");
        Pair pair = new Pair(list, str);
        int i2 = ColorUtils + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pair;
    }

    private static final Pair FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Pair) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractor
    public final Observable<Pair<List<StockPositionGraph>, StockPositionMaxMinGraph>> IsEnabledMessage() {
        int i = 2 % 2;
        Observable observableCombineLatest = Observable.combineLatest(this.FlutterError, this.IsEnabledMessageCompanion, new BiFunction() { // from class: br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractorImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 23;
                ColorUtilsCompanion = i3 % 128;
                Object obj3 = null;
                List list = (List) obj;
                String str = (String) obj2;
                if (i3 % 2 == 0) {
                    int iColorUtils = PigeonApiWebResourceError.ColorUtils();
                    int iColorUtils2 = PigeonApiWebResourceError.ColorUtils();
                    throw null;
                }
                int iColorUtils3 = PigeonApiWebResourceError.ColorUtils();
                int iColorUtils4 = PigeonApiWebResourceError.ColorUtils();
                Pair pair = (Pair) StockPositionGraphInteractorImpl.ColorUtilsCompanion(-823550075, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), new Object[]{list, str}, 823550077, iColorUtils3, iColorUtils4);
                int i4 = ColorUtilsCompanion + 65;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return pair;
                }
                obj3.hashCode();
                throw null;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractorImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 53;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Pair pairIsEnabledMessage = StockPositionGraphInteractorImpl.IsEnabledMessage(this.IsEnabledMessageCompanion, (Pair) obj);
                int i5 = IsEnabledMessage + 45;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return pairIsEnabledMessage;
            }
        };
        Observable<Pair<List<StockPositionGraph>, StockPositionMaxMinGraph>> map = observableCombineLatest.map(new Function() { // from class: br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractorImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 77;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 == 0) {
                    return StockPositionGraphInteractorImpl.IsEnabledMessage(function12, obj);
                }
                StockPositionGraphInteractorImpl.IsEnabledMessage(function12, obj);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtilsCompanion + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockPositionGraphInteractorImpl stockPositionGraphInteractorImpl = (StockPositionGraphInteractorImpl) objArr[0];
        Pair pair = (Pair) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionGraphInteractorImpl, "");
        Intrinsics.checkNotNullParameter(pair, "");
        List<StockPosition> list = (List) pair.component1();
        String str = (String) pair.component2();
        Object obj = null;
        if (Intrinsics.areEqual(str, "DG")) {
            int i2 = ColorUtils + 121;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return stockPositionGraphInteractorImpl.WakelockPlusApi(list);
            }
            stockPositionGraphInteractorImpl.WakelockPlusApi(list);
            obj.hashCode();
            throw null;
        }
        if (!Intrinsics.areEqual(str, "PG")) {
            return stockPositionGraphInteractorImpl.ToggleMessage(list);
        }
        int i3 = ColorUtils + 15;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return stockPositionGraphInteractorImpl.WakelockPlusApiCompanion(list);
        }
        stockPositionGraphInteractorImpl.WakelockPlusApiCompanion(list);
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractor
    public final boolean IsEnabledMessageCompanion(List<StockPositionGraph> p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            boolean z = p0 instanceof Collection;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        List<StockPositionGraph> list = p0;
        if ((list instanceof Collection) && !(!list.isEmpty())) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int i3 = ColorUtilsCompanion + 47;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                ((StockPositionGraph) it.next()).getAveragePriceStatusEnum();
                AveragePriceStatusEnum averagePriceStatusEnum = AveragePriceStatusEnum.PROCESSING;
                throw null;
            }
            StockPositionGraph stockPositionGraph = (StockPositionGraph) it.next();
            if (stockPositionGraph.getAveragePriceStatusEnum() == AveragePriceStatusEnum.PROCESSING || stockPositionGraph.getAveragePriceStatusEnum() == AveragePriceStatusEnum.UNDEFINED) {
                return true;
            }
        }
        return false;
    }

    private final Pair<List<StockPositionGraph>, StockPositionMaxMinGraph> WakelockPlusApi(List<StockPosition> p0) {
        int i = 2 % 2;
        List<StockPosition> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        int i2 = ColorUtils + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        while (!(!it.hasNext())) {
            int i4 = ColorUtils + 49;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            arrayList.add(StockPositionGraphMapperKt.FlutterError((StockPosition) it.next()));
        }
        Pair<List<StockPositionGraph>, StockPositionMaxMinGraph> pair = new Pair<>(StockPositionGraphMapperKt.ColorUtils(arrayList), WakelockPlusApiCompanioncodec2(p0));
        int i6 = ColorUtilsCompanion + 5;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return pair;
    }

    private final Pair<List<StockPositionGraph>, StockPositionMaxMinGraph> WakelockPlusApiCompanion(List<StockPosition> p0) {
        int i = 2 % 2;
        List<StockPosition> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        int i2 = ColorUtils + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 5 / 5;
        }
        while (it.hasNext()) {
            arrayList.add(StockPositionGraphMapperKt.IsEnabledMessage((StockPosition) it.next()));
            int i4 = ColorUtilsCompanion + 13;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        return new Pair<>(StockPositionGraphMapperKt.FlutterError(arrayList), WakelockPlusApiCodec(p0));
    }

    private final Pair<List<StockPositionGraph>, StockPositionMaxMinGraph> ToggleMessage(List<StockPosition> p0) {
        int i = 2 % 2;
        List<StockPosition> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int i2 = ColorUtilsCompanion + 9;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                arrayList.add(StockPositionGraphMapperKt.ColorUtils((StockPosition) it.next()));
                int i3 = 28 / 0;
            } else {
                arrayList.add(StockPositionGraphMapperKt.ColorUtils((StockPosition) it.next()));
            }
        }
        Pair<List<StockPositionGraph>, StockPositionMaxMinGraph> pair = new Pair<>(StockPositionGraphMapperKt.FlutterError(arrayList), WakelockPlusApiCompanionExternalSyntheticLambda1(p0));
        int i4 = ColorUtilsCompanion + 115;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return pair;
    }

    private final StockPositionMaxMinGraph WakelockPlusApiCompanioncodec2(List<StockPosition> p0) {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = p0.iterator();
        while (it.hasNext()) {
            int i2 = ColorUtils + 61;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                ((StockPosition) it.next()).getDayTradeVariation();
                throw null;
            }
            Object next = it.next();
            if (((StockPosition) next).getDayTradeVariation() != null) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            return IsEnabledMessage(ColorUtilsCompanion(arrayList2), ToggleMessageCompanion(arrayList2));
        }
        int i3 = ColorUtils + 17;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private static double ToggleMessageCompanion(List<StockPosition> p0) {
        Object next;
        Double dayTradeVariation;
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Iterator<T> it = p0.iterator();
        boolean zHasNext = it.hasNext();
        double dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (zHasNext) {
            next = it.next();
            if (it.hasNext()) {
                Double dayTradeVariation2 = ((StockPosition) next).getDayTradeVariation();
                double dDoubleValue2 = dayTradeVariation2 != null ? dayTradeVariation2.doubleValue() : 0.0d;
                do {
                    Object next2 = it.next();
                    Double dayTradeVariation3 = ((StockPosition) next2).getDayTradeVariation();
                    double dDoubleValue3 = dayTradeVariation3 != null ? dayTradeVariation3.doubleValue() : 0.0d;
                    if (Double.compare(dDoubleValue2, dDoubleValue3) > 0) {
                        next = next2;
                        dDoubleValue2 = dDoubleValue3;
                    }
                } while (it.hasNext());
            }
        } else {
            int i4 = ColorUtils;
            int i5 = i4 + 97;
            ColorUtilsCompanion = i5 % 128;
            next = null;
            if (i5 % 2 == 0) {
                throw null;
            }
            int i6 = i4 + 67;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        StockPosition stockPosition = (StockPosition) next;
        if (stockPosition != null && (dayTradeVariation = stockPosition.getDayTradeVariation()) != null) {
            int i8 = ColorUtilsCompanion + 111;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            dDoubleValue = dayTradeVariation.doubleValue();
        }
        return Math.abs(dDoubleValue);
    }

    private static double ColorUtilsCompanion(List<StockPosition> p0) {
        Object obj;
        double dDoubleValue;
        Double dayTradeVariation;
        int i = 2 % 2;
        Iterator<T> it = p0.iterator();
        boolean zHasNext = it.hasNext();
        double dDoubleValue2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (zHasNext) {
            Object next = it.next();
            if (it.hasNext()) {
                Double dayTradeVariation2 = ((StockPosition) next).getDayTradeVariation();
                double dDoubleValue3 = dayTradeVariation2 != null ? dayTradeVariation2.doubleValue() : 0.0d;
                do {
                    Object next2 = it.next();
                    Double dayTradeVariation3 = ((StockPosition) next2).getDayTradeVariation();
                    if (dayTradeVariation3 != null) {
                        dDoubleValue = dayTradeVariation3.doubleValue();
                        int i2 = ColorUtils + 119;
                        ColorUtilsCompanion = i2 % 128;
                        if (i2 % 2 == 0) {
                            int i3 = 3 % 4;
                        }
                    } else {
                        int i4 = ColorUtils + 33;
                        ColorUtilsCompanion = i4 % 128;
                        if (i4 % 2 == 0) {
                            int i5 = 3 % 4;
                        }
                        dDoubleValue = 0.0d;
                    }
                    if (Double.compare(dDoubleValue3, dDoubleValue) < 0) {
                        next = next2;
                        dDoubleValue3 = dDoubleValue;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            int i6 = ColorUtils + 19;
            ColorUtilsCompanion = i6 % 128;
            obj = null;
            if (i6 % 2 == 0) {
                int i7 = 18 / 0;
            }
        }
        StockPosition stockPosition = (StockPosition) obj;
        if (stockPosition != null && (dayTradeVariation = stockPosition.getDayTradeVariation()) != null) {
            dDoubleValue2 = dayTradeVariation.doubleValue();
        }
        return Math.abs(dDoubleValue2);
    }

    private final StockPositionMaxMinGraph WakelockPlusApiCodec(List<StockPosition> p0) {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = p0.iterator();
        while (it.hasNext()) {
            int i2 = ColorUtils + 81;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                ((StockPosition) it.next()).getOpeningPositionVariation();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Object next = it.next();
            if (((StockPosition) next).getOpeningPositionVariation() != null) {
                arrayList.add(next);
                int i3 = ColorUtils + 49;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
            }
        }
        ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            return IsEnabledMessage(IsEnabledMessage(arrayList2), Messages_gKt(arrayList2));
        }
        StockPositionMaxMinGraph stockPositionMaxMinGraphFlutterError = FlutterError();
        int i5 = ColorUtilsCompanion + 29;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return stockPositionMaxMinGraphFlutterError;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d A[PHI: r11
      0x002d: PHI (r11v10 java.util.Iterator) = (r11v2 java.util.Iterator), (r11v12 java.util.Iterator) binds: [B:8:0x002b, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static double Messages_gKt(java.util.List<br.com.xpinc.stock.exchange.domain.model.StockPosition> r11) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractorImpl.ColorUtils
            int r1 = r1 + 47
            int r2 = r1 % 128
            br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractorImpl.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L21
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
            boolean r1 = r11.hasNext()
            r4 = 20
            int r4 = r4 / 0
            if (r1 != 0) goto L2d
            goto L71
        L21:
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L71
        L2d:
            java.lang.Object r1 = r11.next()
            boolean r4 = r11.hasNext()
            if (r4 == 0) goto L7d
            r4 = r1
            br.com.xpinc.stock.exchange.domain.model.StockPosition r4 = (br.com.xpinc.stock.exchange.domain.model.StockPosition) r4
            java.lang.Double r4 = r4.getOpeningPositionVariation()
            if (r4 == 0) goto L45
            double r4 = r4.doubleValue()
            goto L46
        L45:
            r4 = r2
        L46:
            java.lang.Object r6 = r11.next()
            r7 = r6
            br.com.xpinc.stock.exchange.domain.model.StockPosition r7 = (br.com.xpinc.stock.exchange.domain.model.StockPosition) r7
            java.lang.Double r7 = r7.getOpeningPositionVariation()
            if (r7 == 0) goto L61
            double r7 = r7.doubleValue()
            int r9 = br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractorImpl.ColorUtilsCompanion
            int r9 = r9 + 35
            int r10 = r9 % 128
            br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractorImpl.ColorUtils = r10
            int r9 = r9 % r0
            goto L62
        L61:
            r7 = r2
        L62:
            int r9 = java.lang.Double.compare(r4, r7)
            if (r9 <= 0) goto L6a
            r1 = r6
            r4 = r7
        L6a:
            boolean r6 = r11.hasNext()
            if (r6 != 0) goto L46
            goto L7d
        L71:
            int r11 = br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractorImpl.ColorUtilsCompanion
            int r11 = r11 + 85
            int r1 = r11 % 128
            br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractorImpl.ColorUtils = r1
            int r11 = r11 % r0
            r1 = 0
            if (r11 != 0) goto La6
        L7d:
            br.com.xpinc.stock.exchange.domain.model.StockPosition r1 = (br.com.xpinc.stock.exchange.domain.model.StockPosition) r1
            if (r1 == 0) goto La1
            java.lang.Double r11 = r1.getOpeningPositionVariation()
            if (r11 == 0) goto La1
            int r1 = br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractorImpl.ColorUtils
            int r1 = r1 + 5
            int r2 = r1 % 128
            br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractorImpl.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            double r2 = r11.doubleValue()
            int r11 = br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractorImpl.ColorUtils
            int r11 = r11 + 111
            int r1 = r11 % 128
            br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractorImpl.ColorUtilsCompanion = r1
            int r11 = r11 % r0
            if (r11 != 0) goto La1
            int r0 = r0 / 4
        La1:
            double r0 = java.lang.Math.abs(r2)
            return r0
        La6:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractorImpl.Messages_gKt(java.util.List):double");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052 A[PHI: r5
      0x0052: PHI (r5v7 java.lang.Double) = (r5v6 java.lang.Double), (r5v17 java.lang.Double) binds: [B:13:0x0050, B:10:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static double IsEnabledMessage(java.util.List<br.com.xpinc.stock.exchange.domain.model.StockPosition> r11) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractorImpl.ColorUtilsCompanion
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractorImpl.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
            boolean r1 = r11.hasNext()
            r2 = 0
            r3 = 0
            if (r1 != 0) goto L26
            int r11 = br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractorImpl.ColorUtils
            int r11 = r11 + 47
            int r1 = r11 % 128
            br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractorImpl.ColorUtilsCompanion = r1
            int r11 = r11 % r0
            goto L8c
        L26:
            java.lang.Object r1 = r11.next()
            boolean r5 = r11.hasNext()
            if (r5 == 0) goto L8b
            int r5 = br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractorImpl.ColorUtils
            int r5 = r5 + 13
            int r6 = r5 % 128
            br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractorImpl.ColorUtilsCompanion = r6
            int r5 = r5 % r0
            if (r5 != 0) goto L49
            r5 = r1
            br.com.xpinc.stock.exchange.domain.model.StockPosition r5 = (br.com.xpinc.stock.exchange.domain.model.StockPosition) r5
            java.lang.Double r5 = r5.getOpeningPositionVariation()
            r6 = 33
            int r6 = r6 / 0
            if (r5 == 0) goto L57
            goto L52
        L49:
            r5 = r1
            br.com.xpinc.stock.exchange.domain.model.StockPosition r5 = (br.com.xpinc.stock.exchange.domain.model.StockPosition) r5
            java.lang.Double r5 = r5.getOpeningPositionVariation()
            if (r5 == 0) goto L57
        L52:
            double r5 = r5.doubleValue()
            goto L58
        L57:
            r5 = r3
        L58:
            java.lang.Object r7 = r11.next()
            r8 = r7
            br.com.xpinc.stock.exchange.domain.model.StockPosition r8 = (br.com.xpinc.stock.exchange.domain.model.StockPosition) r8
            java.lang.Double r8 = r8.getOpeningPositionVariation()
            if (r8 == 0) goto L6a
            double r8 = r8.doubleValue()
            goto L6b
        L6a:
            r8 = r3
        L6b:
            int r10 = java.lang.Double.compare(r5, r8)
            if (r10 >= 0) goto L83
            int r1 = br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractorImpl.ColorUtilsCompanion
            int r1 = r1 + 19
            int r5 = r1 % 128
            br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractorImpl.ColorUtils = r5
            int r1 = r1 % r0
            if (r1 != 0) goto L7f
            r1 = r7
            r5 = r8
            goto L83
        L7f:
            r2.hashCode()
            throw r2
        L83:
            boolean r7 = r11.hasNext()
            r7 = r7 ^ 1
            if (r7 == 0) goto L58
        L8b:
            r2 = r1
        L8c:
            br.com.xpinc.stock.exchange.domain.model.StockPosition r2 = (br.com.xpinc.stock.exchange.domain.model.StockPosition) r2
            if (r2 == 0) goto L9a
            java.lang.Double r11 = r2.getOpeningPositionVariation()
            if (r11 == 0) goto L9a
            double r3 = r11.doubleValue()
        L9a:
            double r0 = java.lang.Math.abs(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractorImpl.IsEnabledMessage(java.util.List):double");
    }

    private final StockPositionMaxMinGraph WakelockPlusApiCompanionExternalSyntheticLambda1(List<StockPosition> p0) {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        int i2 = ColorUtils + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        for (Object obj : p0) {
            if (((StockPosition) obj).getTotalPositionVariation() != null) {
                int i4 = ColorUtils + 15;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            int iColorUtils = PigeonApiWebResourceError.ColorUtils();
            int iColorUtils2 = PigeonApiWebResourceError.ColorUtils();
            return IsEnabledMessage(((Double) ColorUtilsCompanion(1373229536, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), new Object[]{arrayList2}, -1373229536, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils())).doubleValue(), ((Double) ColorUtilsCompanion(1682272049, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), new Object[]{arrayList2}, -1682272046, iColorUtils, iColorUtils2)).doubleValue());
        }
        int i6 = ColorUtils + 29;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Double totalPositionVariation;
        double dDoubleValue;
        double dDoubleValue2;
        int i = 2 % 2;
        Iterator it = ((List) objArr[0]).iterator();
        boolean zHasNext = it.hasNext();
        Object obj = null;
        double dDoubleValue3 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (zHasNext) {
            Object next = it.next();
            if (it.hasNext()) {
                int i2 = ColorUtils + 87;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    ((StockPosition) next).getTotalPositionVariation();
                    throw null;
                }
                Double totalPositionVariation2 = ((StockPosition) next).getTotalPositionVariation();
                if (totalPositionVariation2 != null) {
                    int i3 = ColorUtilsCompanion + 99;
                    ColorUtils = i3 % 128;
                    if (i3 % 2 != 0) {
                        dDoubleValue = totalPositionVariation2.doubleValue();
                        int i4 = 65 / 0;
                    } else {
                        dDoubleValue = totalPositionVariation2.doubleValue();
                    }
                } else {
                    int i5 = ColorUtils + 21;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    dDoubleValue = 0.0d;
                }
                do {
                    Object next2 = it.next();
                    Double totalPositionVariation3 = ((StockPosition) next2).getTotalPositionVariation();
                    if (totalPositionVariation3 != null) {
                        dDoubleValue2 = totalPositionVariation3.doubleValue();
                    } else {
                        int i7 = ColorUtilsCompanion + 5;
                        ColorUtils = i7 % 128;
                        int i8 = i7 % 2;
                        dDoubleValue2 = 0.0d;
                    }
                    if (Double.compare(dDoubleValue, dDoubleValue2) > 0) {
                        next = next2;
                        dDoubleValue = dDoubleValue2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        }
        StockPosition stockPosition = (StockPosition) obj;
        if (stockPosition != null && (totalPositionVariation = stockPosition.getTotalPositionVariation()) != null) {
            dDoubleValue3 = totalPositionVariation.doubleValue();
        }
        return Double.valueOf(Math.abs(dDoubleValue3));
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        double dDoubleValue;
        Double totalPositionVariation;
        int i = 2 % 2;
        Iterator it = ((List) objArr[0]).iterator();
        boolean zHasNext = it.hasNext();
        Object obj = null;
        double dDoubleValue2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (zHasNext) {
            Object next = it.next();
            if (it.hasNext()) {
                Double totalPositionVariation2 = ((StockPosition) next).getTotalPositionVariation();
                double dDoubleValue3 = totalPositionVariation2 != null ? totalPositionVariation2.doubleValue() : 0.0d;
                do {
                    Object next2 = it.next();
                    Double totalPositionVariation3 = ((StockPosition) next2).getTotalPositionVariation();
                    if (totalPositionVariation3 != null) {
                        int i2 = ColorUtils + 83;
                        ColorUtilsCompanion = i2 % 128;
                        if (i2 % 2 == 0) {
                            totalPositionVariation3.doubleValue();
                            throw null;
                        }
                        dDoubleValue = totalPositionVariation3.doubleValue();
                    } else {
                        dDoubleValue = 0.0d;
                    }
                    if (Double.compare(dDoubleValue3, dDoubleValue) < 0) {
                        int i3 = ColorUtils + 45;
                        ColorUtilsCompanion = i3 % 128;
                        int i4 = i3 % 2;
                        next = next2;
                        dDoubleValue3 = dDoubleValue;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            int i5 = ColorUtils + 17;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
        }
        StockPosition stockPosition = (StockPosition) obj;
        if (stockPosition != null) {
            int i6 = ColorUtils + 67;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0 ? (totalPositionVariation = stockPosition.getTotalPositionVariation()) != null : (totalPositionVariation = stockPosition.getTotalPositionVariation()) != null) {
                dDoubleValue2 = totalPositionVariation.doubleValue();
            }
        }
        return Double.valueOf(Math.abs(dDoubleValue2));
    }

    private static StockPositionMaxMinGraph IsEnabledMessage(double p0, double p1) {
        int i = 2 % 2;
        double dColorUtils = ColorUtils(p0, p1);
        StockPositionMaxMinGraph stockPositionMaxMinGraph = new StockPositionMaxMinGraph(dColorUtils, -dColorUtils);
        int i2 = ColorUtils + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 60 / 0;
        }
        return stockPositionMaxMinGraph;
    }

    private static StockPositionMaxMinGraph FlutterError() {
        int i = 2 % 2;
        StockPositionMaxMinGraph stockPositionMaxMinGraph = new StockPositionMaxMinGraph(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        int i2 = ColorUtils + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockPositionMaxMinGraph;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/management/position/graph/domain/StockPositionGraphInteractorImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static double FlutterError(List<StockPosition> p0) {
        return ((Double) ColorUtilsCompanion(1682272049, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), new Object[]{p0}, -1682272046, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils())).doubleValue();
    }

    private static double ColorUtils(List<StockPosition> p0) {
        return ((Double) ColorUtilsCompanion(1373229536, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), new Object[]{p0}, -1373229536, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils())).doubleValue();
    }

    private static double ColorUtils(double p0, double p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (p0 > p1) {
            return p0;
        }
        int i5 = i3 + 13;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 67 / 0;
        }
        return p1;
    }

    private static final Pair ColorUtils(StockPositionGraphInteractorImpl stockPositionGraphInteractorImpl, Pair pair) {
        return (Pair) ColorUtilsCompanion(-1282373339, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), new Object[]{stockPositionGraphInteractorImpl, pair}, 1282373340, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    static {
        int i = Messages_gKt + 37;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Pair IsEnabledMessage(StockPositionGraphInteractorImpl stockPositionGraphInteractorImpl, Pair pair) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = PigeonApiWebResourceError.ColorUtils();
        int iColorUtils2 = PigeonApiWebResourceError.ColorUtils();
        Pair pair2 = (Pair) ColorUtilsCompanion(-1282373339, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), new Object[]{stockPositionGraphInteractorImpl, pair}, 1282373340, iColorUtils, iColorUtils2);
        int i4 = ColorUtils + 53;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 46 / 0;
        }
        return pair2;
    }

    public static /* synthetic */ Pair IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Pair pairFlutterError = FlutterError(function1, obj);
        int i4 = ColorUtils + 113;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 9 / 0;
        }
        return pairFlutterError;
    }

    public static /* synthetic */ Pair ColorUtils(List list, String str) {
        return (Pair) ColorUtilsCompanion(-823550075, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), new Object[]{list, str}, 823550077, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }
}
