package br.com.xpinc.financecomponenents.patterns;

import br.com.xpinc.financecomponenents.recycler.home.model.IHomeSections;
import br.com.xpinc.financecomponenents.recycler.home.model.OutRectSpacing;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/financecomponenents/patterns/IMarginStrategy;", "", "", "p0", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSections;", "p1", "Lbr/com/xpinc/financecomponenents/recycler/home/model/OutRectSpacing;", "IsEnabledMessage", "(ILbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSections;)Lbr/com/xpinc/financecomponenents/recycler/home/model/OutRectSpacing;", "p2", "IsEnabledMessageCompanion", "(ILbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSections;Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSections;)Lbr/com/xpinc/financecomponenents/recycler/home/model/OutRectSpacing;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IMarginStrategy {
    OutRectSpacing IsEnabledMessage(int p0, IHomeSections p1);

    OutRectSpacing IsEnabledMessageCompanion(int p0, IHomeSections p1, IHomeSections p2);
}
