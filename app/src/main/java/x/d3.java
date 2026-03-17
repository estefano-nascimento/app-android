package x;

import java.util.Comparator;
import java.util.Map;
import kotlin.comparisons.ComparisonsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class d3<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        String str = (String) ((Map) t2).get("lvl");
        Integer intOrNull = str != null ? StringsKt.toIntOrNull(str) : null;
        String str2 = (String) ((Map) t).get("lvl");
        return ComparisonsKt.compareValues(intOrNull, str2 != null ? StringsKt.toIntOrNull(str2) : null);
    }
}
