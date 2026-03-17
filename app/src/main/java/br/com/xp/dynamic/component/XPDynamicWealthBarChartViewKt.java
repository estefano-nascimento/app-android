package br.com.xp.dynamic.component;

import br.com.xp.components.chart.bar.BarChartItem;
import br.com.xp.dynamic.data.model.BarChartItemVO;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "Lbr/com/xp/dynamic/data/model/BarChartItemVO;", "Lbr/com/xp/components/chart/bar/BarChartItem;", "toBarChartItem", "(Ljava/util/List;)Ljava/util/List;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicWealthBarChartViewKt {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public static final /* synthetic */ List access$toBarChartItem(List list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return toBarChartItem(list);
        }
        toBarChartItem(list);
        throw null;
    }

    private static final List<BarChartItem> toBarChartItem(List<BarChartItemVO> list) {
        int i = 2 % 2;
        List<BarChartItemVO> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        int i2 = ColorUtilsCompanion + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        for (BarChartItemVO barChartItemVO : list2) {
            arrayList.add(new BarChartItem(barChartItemVO.getValue(), barChartItemVO.getLabel(), barChartItemVO.getEnabled()));
        }
        ArrayList arrayList2 = arrayList;
        int i4 = ColorUtilsCompanion + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return arrayList2;
    }
}
