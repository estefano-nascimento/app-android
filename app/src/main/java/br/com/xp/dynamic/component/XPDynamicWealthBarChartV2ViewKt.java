package br.com.xp.dynamic.component;

import br.com.xp.components.chart.bar.BarChartItem;
import br.com.xp.dynamic.data.model.BarChartItemVO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "Lbr/com/xp/dynamic/data/model/BarChartItemVO;", "Lbr/com/xp/components/chart/bar/BarChartItem;", "toBarChartItem", "(Ljava/util/List;)Ljava/util/List;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicWealthBarChartV2ViewKt {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    public static final /* synthetic */ List access$toBarChartItem(List list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        List<BarChartItem> barChartItem = toBarChartItem(list);
        if (i3 == 0) {
            int i4 = 20 / 0;
        }
        return barChartItem;
    }

    private static final List<BarChartItem> toBarChartItem(List<BarChartItemVO> list) {
        int i = 2 % 2;
        List<BarChartItemVO> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        int i2 = ColorUtils + 19;
        while (true) {
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            if (!it.hasNext()) {
                return arrayList;
            }
            BarChartItemVO barChartItemVO = (BarChartItemVO) it.next();
            arrayList.add(new BarChartItem(barChartItemVO.getValue(), barChartItemVO.getLabel(), barChartItemVO.getEnabled()));
            i2 = ColorUtils + 39;
        }
    }
}
