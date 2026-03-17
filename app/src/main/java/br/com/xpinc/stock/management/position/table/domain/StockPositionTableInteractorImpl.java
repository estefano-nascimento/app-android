package br.com.xpinc.stock.management.position.table.domain;

import android.content.res.Resources;
import br.com.xpinc.stock.exchange.data.model.AveragePriceStatusEnum;
import br.com.xpinc.stock.exchange.domain.model.StockPosition;
import br.com.xpinc.stock.management.R;
import br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum;
import br.com.xpinc.stock.management.position.table.data.StockTableRepository;
import br.com.xpinc.stock.management.position.table.domain.model.Cell;
import br.com.xpinc.stock.management.position.table.domain.model.ColumnHeader;
import br.com.xpinc.stock.management.position.table.domain.model.RowHeader;
import br.com.xpinc.stock.management.position.table.domain.model.StockTypeColumn;
import br.com.xpinc.stock.management.position.table.domain.model.TableVO;
import com.google.android.gms.measurement.internal.zzga;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B;\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00020\u00162\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00180\u00162\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u0010\u001a\u00020\u00192\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u001c2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u001eJ#\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0004\u001a\u00020\u001d2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b \u0010!J\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0\u0002H\u0002¢\u0006\u0004\b \u0010#R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010$R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0010\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010'R\u0014\u0010%\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010("}, d2 = {"Lbr/com/xpinc/stock/management/position/table/domain/StockPositionTableInteractorImpl;", "Lbr/com/xpinc/stock/management/position/table/domain/StockPositionTableInteractor;", "", "Lbr/com/xpinc/stock/management/position/table/domain/model/StockTypeColumn;", "p0", "Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/stock/exchange/domain/model/StockPosition;", "p1", "Lbr/com/xpinc/stock/management/position/table/data/StockTableRepository;", "p2", "Landroid/content/res/Resources;", "p3", "<init>", "(Ljava/util/List;Lio/reactivex/subjects/BehaviorSubject;Lbr/com/xpinc/stock/management/position/table/data/StockTableRepository;Landroid/content/res/Resources;)V", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/management/position/table/domain/model/TableVO;", "IsEnabledMessageCompanion", "()Lio/reactivex/Observable;", "", "", "IsEnabledMessage", "(Lbr/com/xpinc/stock/management/position/table/domain/model/StockTypeColumn;Ljava/lang/Double;Lbr/com/xpinc/stock/exchange/domain/model/StockPosition;)Ljava/lang/String;", "", "Lbr/com/xpinc/stock/management/position/table/domain/model/Cell;", "Lbr/com/xpinc/stock/management/position/table/domain/model/RowHeader;", "", "ColorUtilsCompanion", "(Ljava/util/List;Ljava/util/List;Lbr/com/xpinc/stock/exchange/domain/model/StockPosition;)V", "", "Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;", "(Ljava/util/Map;Lbr/com/xpinc/stock/exchange/domain/model/StockPosition;)V", "", "FlutterError", "(Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;Ljava/lang/Double;)Ljava/lang/Integer;", "Lbr/com/xpinc/stock/management/position/table/domain/model/ColumnHeader;", "()Ljava/util/List;", "Ljava/util/List;", "ColorUtils", "Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/stock/management/position/table/data/StockTableRepository;", "Landroid/content/res/Resources;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionTableInteractorImpl implements StockPositionTableInteractor {
    private static int ColorUtilsCompanion = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final BehaviorSubject<List<StockPosition>> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final StockTableRepository IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Resources ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final List<StockTypeColumn> IsEnabledMessage;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i4;
        int i9 = ~(i7 | i8);
        int i10 = ~i;
        int i11 = ~(i10 | i8);
        int i12 = i9 | i11 | (~(i3 | i | i4));
        int i13 = i7 | i10;
        int i14 = i9 | (~i13) | i11;
        int i15 = (~(i4 | i)) | (~(i13 | i8)) | (~(i3 | i4));
        int i16 = i3 + i + i6 + ((-298151579) * i2) + ((-427515960) * i5);
        int i17 = i16 * i16;
        int i18 = (i3 * (-431502880)) + 875560960 + ((-431502880) * i) + ((-1881159201) * i12) + ((-532648894) * i14) + (1881159201 * i15) + (1449656320 * i6) + ((-16252928) * i2) + (423624704 * i5) + (1109590016 * i17);
        int i19 = ((i3 * (-2003555040)) - 1632655964) + (i * (-2003555040)) + (i12 * (-423)) + (i14 * 846) + (i15 * 423) + (i6 * (-2003554617)) + (i2 * 1812671363) + (i5 * (-1519508360)) + (i17 * (-1288372224));
        return i18 + ((i19 * i19) * (-1796407296)) != 1 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Inject
    public StockPositionTableInteractorImpl(List<StockTypeColumn> list, BehaviorSubject<List<StockPosition>> behaviorSubject, StockTableRepository stockTableRepository, Resources resources) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(behaviorSubject, "");
        Intrinsics.checkNotNullParameter(stockTableRepository, "");
        Intrinsics.checkNotNullParameter(resources, "");
        this.IsEnabledMessage = list;
        this.ColorUtilsCompanion = behaviorSubject;
        this.IsEnabledMessageCompanion = stockTableRepository;
        this.ColorUtils = resources;
    }

    private static final TableVO IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (TableVO) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.table.domain.StockPositionTableInteractor
    public final Observable<TableVO> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        BehaviorSubject<List<StockPosition>> behaviorSubject = this.ColorUtilsCompanion;
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.table.domain.StockPositionTableInteractorImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 55;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                TableVO tableVOFlutterError = StockPositionTableInteractorImpl.FlutterError(this.IsEnabledMessageCompanion, (List) obj);
                int i5 = ColorUtilsCompanion + 101;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return tableVOFlutterError;
                }
                throw null;
            }
        };
        Observable map = behaviorSubject.map(new Function() { // from class: br.com.xpinc.stock.management.position.table.domain.StockPositionTableInteractorImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 11;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                TableVO tableVOColorUtilsCompanion = StockPositionTableInteractorImpl.ColorUtilsCompanion(function1, obj);
                if (i4 != 0) {
                    int i5 = 60 / 0;
                }
                return tableVOColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtilsCompanion + 89;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockPositionTableInteractorImpl stockPositionTableInteractorImpl = (StockPositionTableInteractorImpl) objArr[0];
        List<StockPosition> list = (List) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionTableInteractorImpl, "");
        Intrinsics.checkNotNullParameter(list, "");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (StockPosition stockPosition : list) {
            ArrayList arrayList3 = new ArrayList();
            IsEnabledMessageCompanion(linkedHashMap, stockPosition);
            for (StockTypeColumn stockTypeColumn : stockPositionTableInteractorImpl.IsEnabledMessage) {
                Double d = (Double) linkedHashMap.get(stockTypeColumn.getType());
                arrayList3.add(new Cell(stockPositionTableInteractorImpl.IsEnabledMessage(stockTypeColumn, d, stockPosition), FlutterError(stockTypeColumn.getType(), d), stockTypeColumn.getType()));
            }
            arrayList.add(arrayList3);
            ColorUtilsCompanion(arrayList, arrayList2, stockPosition);
            int i2 = ColorUtilsCompanion + 119;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
        }
        return new TableVO(arrayList2, (List) IsEnabledMessage(545468128, zzga.ColorUtils(), -545468128, new Object[]{stockPositionTableInteractorImpl}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils()), arrayList);
    }

    private final String IsEnabledMessage(StockTypeColumn p0, Double p1, StockPosition p2) {
        int description;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            if (p0.getType() != StockPositionTypeColumnEnum.OPENING_AVERAGE) {
                return p0.getType().FlutterError(p1);
            }
            if (p1 == null) {
                Resources resources = this.ColorUtils;
                AveragePriceStatusEnum averagePriceStatus = p2.getAveragePriceStatus();
                if (averagePriceStatus != null) {
                    int i3 = Messages_gKt + 3;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    description = averagePriceStatus.getDescription();
                } else {
                    description = AveragePriceStatusEnum.PROCESSING.getDescription();
                }
                String string = resources.getString(description);
                Intrinsics.checkNotNull(string);
                return string;
            }
            return p0.getType().FlutterError(p1);
        }
        p0.getType();
        StockPositionTypeColumnEnum stockPositionTypeColumnEnum = StockPositionTypeColumnEnum.OPENING_AVERAGE;
        throw null;
    }

    private static void ColorUtilsCompanion(List<List<Cell>> p0, List<RowHeader> p1, StockPosition p2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        AveragePriceStatusEnum averagePriceStatus = p2.getAveragePriceStatus();
        boolean z = true;
        if (averagePriceStatus != null) {
            int i4 = ColorUtilsCompanion + 53;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            if (WhenMappings.$EnumSwitchMapping$0[averagePriceStatus.ordinal()] == 1) {
                int i6 = Messages_gKt + 109;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                z = false;
            }
        }
        p1.add(new RowHeader(p2.getStock(), p0, z));
    }

    private static void IsEnabledMessageCompanion(Map<StockPositionTypeColumnEnum, Double> p0, StockPosition p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        p0.put(StockPositionTypeColumnEnum.TOTAL_QUANTITY, p1.getTotalQuantity());
        p0.put(StockPositionTypeColumnEnum.CURRENT_PRICE, p1.getLastPrice());
        p0.put(StockPositionTypeColumnEnum.TOTAL_AVERAGE_PRICE, p1.getTotalAveragePrice());
        p0.put(StockPositionTypeColumnEnum.TOTAL_POSITION, p1.getTotalPosition());
        p0.put(StockPositionTypeColumnEnum.TOTAL_POSITION_VARIATION, p1.getTotalPositionVariation());
        p0.put(StockPositionTypeColumnEnum.TOTAL_PROFIT_LOSS, p1.getTotalProfitLoss());
        p0.put(StockPositionTypeColumnEnum.OPENING_QUANTITY, p1.getOpeningQuantity());
        p0.put(StockPositionTypeColumnEnum.OPENING_AVERAGE, p1.getAveragePrice());
        p0.put(StockPositionTypeColumnEnum.OPENING_POSITION, p1.getOpeningPosition());
        p0.put(StockPositionTypeColumnEnum.OPENING_POSITION_VARIATION, p1.getOpeningPositionVariation());
        p0.put(StockPositionTypeColumnEnum.OPENING_PROFIT_LOSS, p1.getOpeningProfitLoss());
        p0.put(StockPositionTypeColumnEnum.DAY_TRADE_QUANTITY, p1.getDayTradeQuantity());
        p0.put(StockPositionTypeColumnEnum.DAY_TRADE_AVERAGE, p1.getDayTradeAverage());
        p0.put(StockPositionTypeColumnEnum.DAY_TRADE_POSITION, p1.getDayTradePosition());
        p0.put(StockPositionTypeColumnEnum.DAY_TRADE_VARIATION, p1.getDayTradeVariation());
        p0.put(StockPositionTypeColumnEnum.PROJECTED_PROFIT_LOSS, p1.getProjectedProfitLoss());
        p0.put(StockPositionTypeColumnEnum.DAY_TRADE_REALIZED_PROFIT_LOSS, p1.getDayTradeRealizedProfitLoss());
        p0.put(StockPositionTypeColumnEnum.DAY_TRADE_PROFIT_LOSS, p1.getDayTradeProfitLoss());
        int i4 = ColorUtilsCompanion + 41;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static Integer FlutterError(StockPositionTypeColumnEnum p0, Double p1) {
        int i;
        int i2 = 2 % 2;
        if (!p0.getHasChangeColor() || p1 == null) {
            int i3 = Messages_gKt + 109;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return null;
        }
        int i5 = Messages_gKt + 41;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0 ? p1.doubleValue() < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : p1.doubleValue() < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            i = R.color.IsEnabledMessageCompanion;
            int i6 = ColorUtilsCompanion + 117;
            Messages_gKt = i6 % 128;
            int i7 = i6 % 2;
        } else {
            int i8 = Messages_gKt + 95;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            i = R.color.FlutterError;
        }
        return Integer.valueOf(i);
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Object next;
        StockPositionTableInteractorImpl stockPositionTableInteractorImpl = (StockPositionTableInteractorImpl) objArr[0];
        int i = 2 % 2;
        List<ColumnHeader> listColorUtilsCompanion = stockPositionTableInteractorImpl.IsEnabledMessageCompanion.ColorUtilsCompanion();
        ArrayList arrayList = new ArrayList();
        for (StockTypeColumn stockTypeColumn : stockPositionTableInteractorImpl.IsEnabledMessage) {
            Iterator<T> it = listColorUtilsCompanion.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                int i2 = Messages_gKt + 91;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                next = it.next();
                if (((ColumnHeader) next).getTypeColumnEnum() == stockTypeColumn.getType()) {
                    break;
                }
            }
            ColumnHeader columnHeader = (ColumnHeader) next;
            if (columnHeader != null) {
                int i4 = Messages_gKt + 53;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                arrayList.add(columnHeader);
                int i6 = ColorUtilsCompanion + 1;
                Messages_gKt = i6 % 128;
                int i7 = i6 % 2;
            }
        }
        return arrayList;
    }

    private final List<ColumnHeader> FlutterError() {
        return (List) IsEnabledMessage(545468128, zzga.ColorUtils(), -545468128, new Object[]{this}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils());
    }

    private static final TableVO ColorUtils(StockPositionTableInteractorImpl stockPositionTableInteractorImpl, List list) {
        return (TableVO) IsEnabledMessage(1692688087, zzga.ColorUtils(), -1692688086, new Object[]{stockPositionTableInteractorImpl, list}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils());
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        static {
            int[] iArr = new int[AveragePriceStatusEnum.values().length];
            try {
                iArr[AveragePriceStatusEnum.PROCESSED.ordinal()] = 1;
                int i = ColorUtilsCompanion + 97;
                FlutterError = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = ColorUtilsCompanion + 61;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public static /* synthetic */ TableVO FlutterError(StockPositionTableInteractorImpl stockPositionTableInteractorImpl, List list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        TableVO tableVO = (TableVO) IsEnabledMessage(1692688087, zzga.ColorUtils(), -1692688086, new Object[]{stockPositionTableInteractorImpl, list}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils());
        int i3 = ColorUtilsCompanion + 77;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return tableVO;
    }

    public static /* synthetic */ TableVO ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(function1, obj);
            throw null;
        }
        TableVO tableVOIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i3 = Messages_gKt + 113;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 42 / 0;
        }
        return tableVOIsEnabledMessage;
    }
}
