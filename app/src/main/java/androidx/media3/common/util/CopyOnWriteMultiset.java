package androidx.media3.common.util;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class CopyOnWriteMultiset<E> implements Iterable<E> {
    public final Object ColorUtils = new Object();
    public final Map<E, Integer> IsEnabledMessage = new HashMap();
    public Set<E> ColorUtilsCompanion = Collections.emptySet();
    public List<E> IsEnabledMessageCompanion = Collections.emptyList();

    public final Set<E> IsEnabledMessageCompanion() {
        Set<E> set;
        synchronized (this.ColorUtils) {
            set = this.ColorUtilsCompanion;
        }
        return set;
    }

    @Override // java.lang.Iterable
    public final Iterator<E> iterator() {
        Iterator<E> it;
        synchronized (this.ColorUtils) {
            it = this.IsEnabledMessageCompanion.iterator();
        }
        return it;
    }

    public final int FlutterError(E e) {
        int iIntValue;
        synchronized (this.ColorUtils) {
            iIntValue = this.IsEnabledMessage.containsKey(e) ? this.IsEnabledMessage.get(e).intValue() : 0;
        }
        return iIntValue;
    }
}
