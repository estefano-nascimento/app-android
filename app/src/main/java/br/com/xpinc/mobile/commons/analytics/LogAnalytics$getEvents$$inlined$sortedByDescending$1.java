package br.com.xpinc.mobile.commons.analytics;

import java.util.Comparator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\n\u0010\u0001\u001a\u0006*\u00028\u00008\u00002\n\u0010\u0002\u001a\u0006*\u00028\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "p0", "p1", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I"}, k = 3, mv = {2, 0, 0}, xi = 48)
public final class LogAnalytics$getEvents$$inlined$sortedByDescending$1<T> implements Comparator {
    private static int $FlutterError = 0;
    private static int $IsEnabledMessage = 1;

    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        int i = 2 % 2;
        int i2 = $IsEnabledMessage + 103;
        $FlutterError = i2 % 128;
        Map.Entry entry = (Map.Entry) t2;
        if (i2 % 2 == 0) {
            return ComparisonsKt.compareValues((Long) entry.getKey(), (Long) ((Map.Entry) t).getKey());
        }
        ComparisonsKt.compareValues((Long) entry.getKey(), (Long) ((Map.Entry) t).getKey());
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
