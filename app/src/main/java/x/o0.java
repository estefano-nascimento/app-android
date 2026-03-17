package x;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class o0<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return ComparisonsKt.compareValues(((p) t).IsEnabledMessage(), ((p) t2).IsEnabledMessage());
    }
}
