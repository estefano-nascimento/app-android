package br.com.xpinc.stock.analysis.watchlistdetail.presentation.model;

import br.com.xpinc.stock.dynamic.data.model.OptionFilterVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/model/GraphFilterUIModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;)Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/model/GraphFilterUIModel;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class GraphFilterUIModelKt {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final GraphFilterUIModel ColorUtilsCompanion(OptionFilterVO optionFilterVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(optionFilterVO, "");
        GraphFilterUIModel graphFilterUIModel = new GraphFilterUIModel(String.valueOf(optionFilterVO.getTitle()), String.valueOf(optionFilterVO.getValue()), optionFilterVO.getQueryString());
        int i2 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return graphFilterUIModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
