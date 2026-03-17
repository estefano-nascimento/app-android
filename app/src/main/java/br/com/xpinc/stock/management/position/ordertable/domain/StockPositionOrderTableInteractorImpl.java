package br.com.xpinc.stock.management.position.ordertable.domain;

import android.content.res.Resources;
import br.com.xpinc.stock.management.position.ordertable.data.StockPositionOrderTableRepository;
import br.com.xpinc.stock.management.position.ordertable.domain.model.OrderTableItems;
import br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\n0\rH\u0016¢\u0006\u0004\b\u000b\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u000e2\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J9\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012j\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014`\u00152\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\n0\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001aR\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001bR\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001c"}, d2 = {"Lbr/com/xpinc/stock/management/position/ordertable/domain/StockPositionOrderTableInteractorImpl;", "Lbr/com/xpinc/stock/management/position/ordertable/domain/StockPositionOrderTableInteractor;", "Lbr/com/xpinc/stock/management/position/ordertable/data/StockPositionOrderTableRepository;", "p0", "Landroid/content/res/Resources;", "p1", "<init>", "(Lbr/com/xpinc/stock/management/position/ordertable/data/StockPositionOrderTableRepository;Landroid/content/res/Resources;)V", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/stock/management/position/ordertable/domain/model/OrderTableItems;", "IsEnabledMessage", "()Lio/reactivex/Single;", "", "", "(Ljava/util/List;)Lio/reactivex/Single;", "FlutterError", "(Ljava/util/List;)Z", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/IsEnabledMessage;", "ColorUtils", "(Ljava/util/List;)Ljava/util/HashMap;", "IsEnabledMessageCompanion", "()Ljava/util/List;", "Lbr/com/xpinc/stock/management/position/ordertable/data/StockPositionOrderTableRepository;", "Landroid/content/res/Resources;", "Ljava/util/List;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionOrderTableInteractorImpl implements StockPositionOrderTableInteractor {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final StockPositionOrderTableRepository IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Resources ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private List<OrderTableItems> IsEnabledMessageCompanion;

    @Inject
    public StockPositionOrderTableInteractorImpl(StockPositionOrderTableRepository stockPositionOrderTableRepository, Resources resources) {
        Intrinsics.checkNotNullParameter(stockPositionOrderTableRepository, "");
        Intrinsics.checkNotNullParameter(resources, "");
        this.IsEnabledMessage = stockPositionOrderTableRepository;
        this.ColorUtils = resources;
        this.IsEnabledMessageCompanion = CollectionsKt.emptyList();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/management/position/ordertable/domain/StockPositionOrderTableInteractorImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final List FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    @Override // br.com.xpinc.stock.management.position.ordertable.domain.StockPositionOrderTableInteractor
    public final Single<List<OrderTableItems>> IsEnabledMessage() {
        int i = 2 % 2;
        Single<List<StockPositionTypeColumnEnum>> singleColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.ordertable.domain.StockPositionOrderTableInteractorImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                List listIsEnabledMessageCompanion;
                int i2 = 2 % 2;
                int i3 = FlutterError + 107;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    listIsEnabledMessageCompanion = StockPositionOrderTableInteractorImpl.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (List) obj);
                    int i4 = 84 / 0;
                } else {
                    listIsEnabledMessageCompanion = StockPositionOrderTableInteractorImpl.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (List) obj);
                }
                int i5 = FlutterError + 105;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return listIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.stock.management.position.ordertable.domain.StockPositionOrderTableInteractorImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 61;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                List listIsEnabledMessage = StockPositionOrderTableInteractorImpl.IsEnabledMessage(function1, obj);
                int i5 = IsEnabledMessageCompanion + 115;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 41 / 0;
                }
                return listIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final List IsEnabledMessage(StockPositionOrderTableInteractorImpl stockPositionOrderTableInteractorImpl, List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionOrderTableInteractorImpl, "");
        Intrinsics.checkNotNullParameter(list, "");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            StockPositionTypeColumnEnum stockPositionTypeColumnEnum = (StockPositionTypeColumnEnum) it.next();
            String string = stockPositionOrderTableInteractorImpl.ColorUtils.getString(stockPositionTypeColumnEnum.getTitle());
            Intrinsics.checkNotNullExpressionValue(string, "");
            arrayList.add(new OrderTableItems(true, string));
            linkedHashMap.put(stockPositionOrderTableInteractorImpl.ColorUtils.getString(stockPositionTypeColumnEnum.getTitle()), Boolean.TRUE);
        }
        Iterator<T> it2 = stockPositionOrderTableInteractorImpl.IsEnabledMessageCompanion().iterator();
        while (!(!it2.hasNext())) {
            OrderTableItems orderTableItems = (OrderTableItems) it2.next();
            if (!linkedHashMap.containsKey(orderTableItems.getTitle())) {
                orderTableItems.setChecked(false);
                arrayList.add(orderTableItems);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            int i2 = IsEnabledMessageCompanion + 35;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            arrayList3.add(OrderTableItems.copy$default((OrderTableItems) it3.next(), false, null, 3, null));
        }
        stockPositionOrderTableInteractorImpl.IsEnabledMessageCompanion = arrayList3;
        int i4 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return arrayList;
    }

    @Override // br.com.xpinc.stock.management.position.ordertable.domain.StockPositionOrderTableInteractor
    public final Single<Boolean> IsEnabledMessage(List<OrderTableItems> p0) {
        OrderTableItems orderTableItems;
        boolean z;
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        List<OrderTableItems> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        int i3 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        while (it.hasNext()) {
            int i5 = ColorUtilsCompanion + 37;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                orderTableItems = (OrderTableItems) it.next();
                z = true;
                i = 5;
            } else {
                orderTableItems = (OrderTableItems) it.next();
                z = false;
                i = 3;
            }
            arrayList.add(OrderTableItems.copy$default(orderTableItems, z, null, i, null));
        }
        this.IsEnabledMessageCompanion = arrayList;
        Single<Boolean> singleColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(ColorUtils(p0));
        int i6 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return singleColorUtilsCompanion;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.ordertable.domain.StockPositionOrderTableInteractor
    public final boolean FlutterError(List<OrderTableItems> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zAreEqual = Intrinsics.areEqual(p0, this.IsEnabledMessageCompanion);
        int i4 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zAreEqual;
    }

    private final HashMap<String, Object> ColorUtils(List<OrderTableItems> p0) {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = p0.iterator();
        while (!(!it.hasNext())) {
            Object next = it.next();
            if (((OrderTableItems) next).isChecked()) {
                int i2 = ColorUtilsCompanion + 125;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                arrayList2.add(next);
                int i4 = IsEnabledMessageCompanion + 5;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        }
        ArrayList arrayList3 = arrayList2;
        ArrayList<String> arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            int i6 = ColorUtilsCompanion + 83;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            arrayList4.add(((OrderTableItems) it2.next()).getTitle());
        }
        for (String str : arrayList4) {
            StockPositionTypeColumnEnum[] stockPositionTypeColumnEnumArrValues = StockPositionTypeColumnEnum.values();
            ArrayList arrayList5 = new ArrayList(stockPositionTypeColumnEnumArrValues.length);
            for (StockPositionTypeColumnEnum stockPositionTypeColumnEnum : stockPositionTypeColumnEnumArrValues) {
                if (Intrinsics.areEqual(this.ColorUtils.getString(stockPositionTypeColumnEnum.getTitle()), str)) {
                    int i8 = IsEnabledMessageCompanion + 73;
                    ColorUtilsCompanion = i8 % 128;
                    if (i8 % 2 != 0) {
                        arrayList.add(stockPositionTypeColumnEnum.toString());
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    arrayList.add(stockPositionTypeColumnEnum.toString());
                }
                arrayList5.add(Unit.INSTANCE);
            }
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("orderTable", arrayList);
        return map;
    }

    private List<OrderTableItems> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        List mutableList = ArraysKt.toMutableList(StockPositionTypeColumnEnum.values());
        ArrayList arrayList = new ArrayList();
        Iterator it = mutableList.iterator();
        while (it.hasNext()) {
            String string = this.ColorUtils.getString(((StockPositionTypeColumnEnum) it.next()).getTitle());
            Intrinsics.checkNotNullExpressionValue(string, "");
            arrayList.add(new OrderTableItems(true, string));
            int i2 = IsEnabledMessageCompanion + 29;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        return arrayList;
    }

    static {
        int i = WakelockPlusApi + 35;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ List IsEnabledMessageCompanion(StockPositionOrderTableInteractorImpl stockPositionOrderTableInteractorImpl, List list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(stockPositionOrderTableInteractorImpl, list);
            throw null;
        }
        List listIsEnabledMessage = IsEnabledMessage(stockPositionOrderTableInteractorImpl, list);
        int i3 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return listIsEnabledMessage;
    }

    public static /* synthetic */ List IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        List listFlutterError = FlutterError(function1, obj);
        if (i3 != 0) {
            int i4 = 6 / 0;
        }
        return listFlutterError;
    }
}
