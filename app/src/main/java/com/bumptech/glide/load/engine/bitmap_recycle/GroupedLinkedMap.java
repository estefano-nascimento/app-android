package com.bumptech.glide.load.engine.bitmap_recycle;

import com.bumptech.glide.load.engine.bitmap_recycle.Poolable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class GroupedLinkedMap<K extends Poolable, V> {
    private final LinkedEntry<K, V> IsEnabledMessageCompanion = new LinkedEntry<>();
    private final Map<K, LinkedEntry<K, V>> ColorUtils = new HashMap();

    GroupedLinkedMap() {
    }

    public final void IsEnabledMessage(K k, V v) {
        LinkedEntry<K, V> linkedEntry = this.ColorUtils.get(k);
        if (linkedEntry == null) {
            linkedEntry = new LinkedEntry<>(k);
            IsEnabledMessageCompanion(linkedEntry);
            this.ColorUtils.put(k, linkedEntry);
        } else {
            k.ColorUtilsCompanion();
        }
        if (linkedEntry.ColorUtils == null) {
            linkedEntry.ColorUtils = new ArrayList();
        }
        linkedEntry.ColorUtils.add(v);
    }

    public final V FlutterError(K k) {
        LinkedEntry<K, V> linkedEntry = this.ColorUtils.get(k);
        if (linkedEntry == null) {
            linkedEntry = new LinkedEntry<>(k);
            this.ColorUtils.put(k, linkedEntry);
        } else {
            k.ColorUtilsCompanion();
        }
        IsEnabledMessage(linkedEntry);
        List<V> list = linkedEntry.ColorUtils;
        int size = list != null ? list.size() : 0;
        if (size > 0) {
            return linkedEntry.ColorUtils.remove(size - 1);
        }
        return null;
    }

    public final V IsEnabledMessageCompanion() {
        LinkedEntry linkedEntry = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
        while (true) {
            if (linkedEntry.equals(this.IsEnabledMessageCompanion)) {
                return null;
            }
            List<V> list = linkedEntry.ColorUtils;
            int size = list != null ? list.size() : 0;
            V vRemove = size > 0 ? linkedEntry.ColorUtils.remove(size - 1) : null;
            if (vRemove != null) {
                return vRemove;
            }
            linkedEntry.IsEnabledMessageCompanion.ColorUtilsCompanion = linkedEntry.ColorUtilsCompanion;
            linkedEntry.ColorUtilsCompanion.IsEnabledMessageCompanion = linkedEntry.IsEnabledMessageCompanion;
            this.ColorUtils.remove(linkedEntry.FlutterError);
            ((Poolable) linkedEntry.FlutterError).ColorUtilsCompanion();
            linkedEntry = linkedEntry.IsEnabledMessageCompanion;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        LinkedEntry linkedEntry = this.IsEnabledMessageCompanion.ColorUtilsCompanion;
        boolean z = false;
        while (!linkedEntry.equals(this.IsEnabledMessageCompanion)) {
            sb.append('{');
            sb.append(linkedEntry.FlutterError);
            sb.append(':');
            List<V> list = linkedEntry.ColorUtils;
            sb.append(list != null ? list.size() : 0);
            sb.append("}, ");
            linkedEntry = linkedEntry.ColorUtilsCompanion;
            z = true;
        }
        if (z) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }

    static class LinkedEntry<K, V> {
        List<V> ColorUtils;
        LinkedEntry<K, V> ColorUtilsCompanion;
        final K FlutterError;
        LinkedEntry<K, V> IsEnabledMessageCompanion;

        LinkedEntry() {
            this(null);
        }

        LinkedEntry(K k) {
            this.IsEnabledMessageCompanion = this;
            this.ColorUtilsCompanion = this;
            this.FlutterError = k;
        }
    }

    private void IsEnabledMessage(LinkedEntry<K, V> linkedEntry) {
        linkedEntry.IsEnabledMessageCompanion.ColorUtilsCompanion = linkedEntry.ColorUtilsCompanion;
        linkedEntry.ColorUtilsCompanion.IsEnabledMessageCompanion = linkedEntry.IsEnabledMessageCompanion;
        linkedEntry.IsEnabledMessageCompanion = this.IsEnabledMessageCompanion;
        linkedEntry.ColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion;
        linkedEntry.ColorUtilsCompanion.IsEnabledMessageCompanion = linkedEntry;
        linkedEntry.IsEnabledMessageCompanion.ColorUtilsCompanion = linkedEntry;
    }

    private void IsEnabledMessageCompanion(LinkedEntry<K, V> linkedEntry) {
        linkedEntry.IsEnabledMessageCompanion.ColorUtilsCompanion = linkedEntry.ColorUtilsCompanion;
        linkedEntry.ColorUtilsCompanion.IsEnabledMessageCompanion = linkedEntry.IsEnabledMessageCompanion;
        linkedEntry.IsEnabledMessageCompanion = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
        linkedEntry.ColorUtilsCompanion = this.IsEnabledMessageCompanion;
        linkedEntry.ColorUtilsCompanion.IsEnabledMessageCompanion = linkedEntry;
        linkedEntry.IsEnabledMessageCompanion.ColorUtilsCompanion = linkedEntry;
    }
}
