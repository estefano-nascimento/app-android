package br.com.xpinc.stock.analysis.watchlistdetail.domain.mapper;

import br.com.xpinc.stock.analysis.watchlistdetail.data.model.WatchlistDetailPeriodicityIntervalResponse;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.WatchlistDetailPeriodicityResponse;
import br.com.xpinc.stock.analysis.watchlistdetail.domain.model.WatchlistDetailPeriodicity;
import br.com.xpinc.stock.analysis.watchlistdetail.domain.model.WatchlistDetailPeriodicityInterval;
import br.com.xpinc.stock.dynamic.data.model.OptionFilterVO;
import br.com.xpinc.stock.dynamic.data.model.SelectableTextVO;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.dynamic.domain.DynamicComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0003\u001a\u00020\u0006*\u00020\u0005H\u0000¢\u0006\u0004\b\u0003\u0010\u0007\u001a\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0000*\b\u0012\u0004\u0012\u00020\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\u0004\u001a\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0000*\b\u0012\u0004\u0012\u00020\u00060\u0000H\u0000¢\u0006\u0004\b\n\u0010\u0004"}, d2 = {"", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/WatchlistDetailPeriodicityResponse;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/model/WatchlistDetailPeriodicity;", "FlutterError", "(Ljava/util/List;)Ljava/util/List;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/WatchlistDetailPeriodicityIntervalResponse;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/model/WatchlistDetailPeriodicityInterval;", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/WatchlistDetailPeriodicityIntervalResponse;)Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/model/WatchlistDetailPeriodicityInterval;", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "ColorUtils", "IsEnabledMessageCompanion"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class WatchlistDetailPeriodicityMapperKt {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    private static WatchlistDetailPeriodicityInterval FlutterError(WatchlistDetailPeriodicityIntervalResponse watchlistDetailPeriodicityIntervalResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailPeriodicityIntervalResponse, "");
        WatchlistDetailPeriodicityInterval watchlistDetailPeriodicityInterval = new WatchlistDetailPeriodicityInterval(watchlistDetailPeriodicityIntervalResponse.getTitle(), watchlistDetailPeriodicityIntervalResponse.getPeriodicity(), watchlistDetailPeriodicityIntervalResponse.getQuantity(), watchlistDetailPeriodicityIntervalResponse.isDefault());
        int i2 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return watchlistDetailPeriodicityInterval;
        }
        throw null;
    }

    public static final List<WatchlistDetailPeriodicity> FlutterError(List<WatchlistDetailPeriodicityResponse> list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        List<WatchlistDetailPeriodicityResponse> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (WatchlistDetailPeriodicityResponse watchlistDetailPeriodicityResponse : list2) {
            String title = watchlistDetailPeriodicityResponse.getTitle();
            List<WatchlistDetailPeriodicityIntervalResponse> intervals = watchlistDetailPeriodicityResponse.getIntervals();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intervals, 10));
            Iterator<T> it = intervals.iterator();
            while (it.hasNext()) {
                int i2 = IsEnabledMessage + 89;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    arrayList2.add(FlutterError((WatchlistDetailPeriodicityIntervalResponse) it.next()));
                    int i3 = 20 / 0;
                } else {
                    arrayList2.add(FlutterError((WatchlistDetailPeriodicityIntervalResponse) it.next()));
                }
                int i4 = IsEnabledMessage + 5;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
            arrayList.add(new WatchlistDetailPeriodicity(title, arrayList2));
        }
        ArrayList arrayList3 = arrayList;
        int i6 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 0 / 0;
        }
        return arrayList3;
    }

    public static final List<SimpleVO> ColorUtils(List<WatchlistDetailPeriodicity> list) {
        Object next;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        List<WatchlistDetailPeriodicity> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (!(!it.hasNext())) {
            int i2 = IsEnabledMessage + 27;
            ColorUtilsCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                ((WatchlistDetailPeriodicity) it.next()).getIntervals().iterator();
                obj.hashCode();
                throw null;
            }
            WatchlistDetailPeriodicity watchlistDetailPeriodicity = (WatchlistDetailPeriodicity) it.next();
            Iterator<T> it2 = watchlistDetailPeriodicity.getIntervals().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                if (((WatchlistDetailPeriodicityInterval) next).isDefault()) {
                    int i3 = ColorUtilsCompanion + 37;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    break;
                }
            }
            Intrinsics.checkNotNull(next);
            WatchlistDetailPeriodicityInterval watchlistDetailPeriodicityInterval = (WatchlistDetailPeriodicityInterval) next;
            arrayList.add(new SimpleVO(DynamicComponent.ToggleMessage.ColorUtilsCompanion(), null, new SelectableTextVO(watchlistDetailPeriodicity.getTitle(), String.valueOf(watchlistDetailPeriodicityInterval.getPeriodicity()), String.valueOf(watchlistDetailPeriodicityInterval.getQuantity()), Boolean.valueOf(Intrinsics.areEqual(watchlistDetailPeriodicity.getTitle(), "1D")), IsEnabledMessageCompanion(watchlistDetailPeriodicity.getIntervals()), null, null, null, 224, null)));
        }
        ArrayList arrayList2 = arrayList;
        int i5 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 69 / 0;
        }
        return arrayList2;
    }

    private static List<SimpleVO> IsEnabledMessageCompanion(List<WatchlistDetailPeriodicityInterval> list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        List<WatchlistDetailPeriodicityInterval> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (WatchlistDetailPeriodicityInterval watchlistDetailPeriodicityInterval : list2) {
            arrayList.add(new OptionFilterVO(DynamicComponent.ToggleMessageCompanion.ColorUtilsCompanion(), watchlistDetailPeriodicityInterval.getTitle(), String.valueOf(watchlistDetailPeriodicityInterval.getPeriodicity()), String.valueOf(watchlistDetailPeriodicityInterval.getQuantity()), Boolean.valueOf(watchlistDetailPeriodicityInterval.isDefault()), null, null, null, false, 480, null));
            int i2 = IsEnabledMessage + 37;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 5 / 3;
            }
        }
        return arrayList;
    }
}
