package br.com.xpinc.stock.analysis.watchlistdetail.domain.mapper;

import br.com.xpinc.stock.dynamic.data.model.SelectableTextVO;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;)Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class WatchListMapperKt {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public static final SimpleVO ColorUtilsCompanion(SimpleVO simpleVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(simpleVO, "");
        Object value = simpleVO.getValue();
        Intrinsics.checkNotNull(value, "");
        SelectableTextVO selectableTextVO = (SelectableTextVO) value;
        SimpleVO simpleVO2 = new SimpleVO(simpleVO.getKey(), simpleVO.getTitle(), new SelectableTextVO(selectableTextVO.getTitle(), selectableTextVO.getValue(), selectableTextVO.getQueryString(), selectableTextVO.getSelected(), selectableTextVO.getFilter(), selectableTextVO.getDescription(), selectableTextVO.getColorTextSelected(), selectableTextVO.getColorBackgroundSelected()));
        int i2 = IsEnabledMessageCompanion + 59;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return simpleVO2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
