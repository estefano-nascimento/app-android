package br.com.xpinc.stock.analysis.watchlistdetail.data.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightRendered;", "", "", "rendered", "<init>", "(Ljava/lang/String;)V", "Ljava/lang/String;", "getRendered", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InsightRendered {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final String rendered;

    public InsightRendered(String str) {
        this.rendered = str;
    }

    public final String getRendered() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 71;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.rendered;
        int i5 = i2 + 117;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }
}
