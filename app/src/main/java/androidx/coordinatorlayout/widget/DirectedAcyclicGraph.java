package androidx.coordinatorlayout.widget;

import androidx.collection.SimpleArrayMap;
import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class DirectedAcyclicGraph<T> {
    final Pools.Pool<ArrayList<T>> FlutterError = new Pools.SimplePool(10);
    final SimpleArrayMap<T, ArrayList<T>> ColorUtils = new SimpleArrayMap<>();
    final ArrayList<T> IsEnabledMessage = new ArrayList<>();
    final HashSet<T> ColorUtilsCompanion = new HashSet<>();

    final void FlutterError(T t, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (arrayList.contains(t)) {
            return;
        }
        if (hashSet.contains(t)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(t);
        ArrayList<T> arrayList2 = this.ColorUtils.get(t);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                FlutterError(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(t);
        arrayList.add(t);
    }
}
