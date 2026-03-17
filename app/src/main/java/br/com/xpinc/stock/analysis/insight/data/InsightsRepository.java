package br.com.xpinc.stock.analysis.insight.data;

import br.com.xpinc.stock.analysis.insight.data.model.InsightContentResponse;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u0010\u0003\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/analysis/insight/data/InsightsRepository;", "", "", "p0", "Lio/reactivex/Single;", "", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightContentResponse;", "(I)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface InsightsRepository {
    Single<InsightContentResponse> ColorUtilsCompanion(int p0);

    Single<Integer> ColorUtilsCompanion(String p0);
}
