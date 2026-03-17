package androidx.arch.core.internal;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SafeIterableMap<K, V> implements Iterable<Map.Entry<K, V>> {
    public Entry<K, V> ColorUtilsCompanion;
    public Entry<K, V> IsEnabledMessage;
    public final WeakHashMap<SupportRemove<K, V>, Boolean> IsEnabledMessageCompanion = new WeakHashMap<>();
    public int FlutterError = 0;

    /* JADX INFO: loaded from: classes2.dex */
    public static abstract class SupportRemove<K, V> {
        abstract void a_(Entry<K, V> entry);
    }

    protected Entry<K, V> IsEnabledMessage(K k) {
        Entry<K, V> entry = this.ColorUtilsCompanion;
        while (entry != null && !entry.FlutterError.equals(k)) {
            entry = entry.ColorUtils;
        }
        return entry;
    }

    public V ColorUtils(K k, V v) {
        Entry<K, V> entryIsEnabledMessage = IsEnabledMessage(k);
        if (entryIsEnabledMessage != null) {
            return entryIsEnabledMessage.IsEnabledMessage;
        }
        FlutterError(k, v);
        return null;
    }

    final Entry<K, V> FlutterError(K k, V v) {
        Entry<K, V> entry = new Entry<>(k, v);
        this.FlutterError++;
        Entry<K, V> entry2 = this.IsEnabledMessage;
        if (entry2 == null) {
            this.ColorUtilsCompanion = entry;
            this.IsEnabledMessage = entry;
            return entry;
        }
        entry2.ColorUtils = entry;
        entry.IsEnabledMessageCompanion = this.IsEnabledMessage;
        this.IsEnabledMessage = entry;
        return entry;
    }

    public V ColorUtils(K k) {
        Entry<K, V> entryIsEnabledMessage = IsEnabledMessage(k);
        if (entryIsEnabledMessage == null) {
            return null;
        }
        this.FlutterError--;
        if (!this.IsEnabledMessageCompanion.isEmpty()) {
            Iterator<SupportRemove<K, V>> it = this.IsEnabledMessageCompanion.keySet().iterator();
            while (it.hasNext()) {
                it.next().a_(entryIsEnabledMessage);
            }
        }
        if (entryIsEnabledMessage.IsEnabledMessageCompanion != null) {
            entryIsEnabledMessage.IsEnabledMessageCompanion.ColorUtils = entryIsEnabledMessage.ColorUtils;
        } else {
            this.ColorUtilsCompanion = entryIsEnabledMessage.ColorUtils;
        }
        if (entryIsEnabledMessage.ColorUtils != null) {
            entryIsEnabledMessage.ColorUtils.IsEnabledMessageCompanion = entryIsEnabledMessage.IsEnabledMessageCompanion;
        } else {
            this.IsEnabledMessage = entryIsEnabledMessage.IsEnabledMessageCompanion;
        }
        entryIsEnabledMessage.ColorUtils = null;
        entryIsEnabledMessage.IsEnabledMessageCompanion = null;
        return entryIsEnabledMessage.IsEnabledMessage;
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        AscendingIterator ascendingIterator = new AscendingIterator(this.ColorUtilsCompanion, this.IsEnabledMessage);
        this.IsEnabledMessageCompanion.put(ascendingIterator, Boolean.FALSE);
        return ascendingIterator;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SafeIterableMap)) {
            return false;
        }
        SafeIterableMap safeIterableMap = (SafeIterableMap) obj;
        if (this.FlutterError != safeIterableMap.FlutterError) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = safeIterableMap.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry<K, V> next = it.next();
            Map.Entry<K, V> next2 = it2.next();
            if ((next == null && next2 != null) || (next != null && !next.equals(next2))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += it.next().hashCode();
        }
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: loaded from: classes2.dex */
    static abstract class ListIterator<K, V> extends SupportRemove<K, V> implements Iterator<Map.Entry<K, V>> {
        Entry<K, V> FlutterError;
        Entry<K, V> IsEnabledMessage;

        abstract Entry<K, V> ColorUtilsCompanion(Entry<K, V> entry);

        abstract Entry<K, V> FlutterError(Entry<K, V> entry);

        @Override // java.util.Iterator
        public /* synthetic */ Object next() {
            Entry<K, V> entry = this.IsEnabledMessage;
            Entry<K, V> entry2 = this.FlutterError;
            this.IsEnabledMessage = (entry == entry2 || entry2 == null) ? null : ColorUtilsCompanion(entry);
            return entry;
        }

        ListIterator(Entry<K, V> entry, Entry<K, V> entry2) {
            this.FlutterError = entry2;
            this.IsEnabledMessage = entry;
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.SupportRemove
        public final void a_(Entry<K, V> entry) {
            Entry<K, V> entryColorUtilsCompanion = null;
            if (this.FlutterError == entry && entry == this.IsEnabledMessage) {
                this.IsEnabledMessage = null;
                this.FlutterError = null;
            }
            Entry<K, V> entry2 = this.FlutterError;
            if (entry2 == entry) {
                this.FlutterError = FlutterError(entry2);
            }
            Entry<K, V> entry3 = this.IsEnabledMessage;
            if (entry3 == entry) {
                Entry<K, V> entry4 = this.FlutterError;
                if (entry3 != entry4 && entry4 != null) {
                    entryColorUtilsCompanion = ColorUtilsCompanion(entry3);
                }
                this.IsEnabledMessage = entryColorUtilsCompanion;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.IsEnabledMessage != null;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class AscendingIterator<K, V> extends ListIterator<K, V> {
        AscendingIterator(Entry<K, V> entry, Entry<K, V> entry2) {
            super(entry, entry2);
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        final Entry<K, V> ColorUtilsCompanion(Entry<K, V> entry) {
            return entry.ColorUtils;
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        final Entry<K, V> FlutterError(Entry<K, V> entry) {
            return entry.IsEnabledMessageCompanion;
        }
    }

    public static class DescendingIterator<K, V> extends ListIterator<K, V> {
        public DescendingIterator(Entry<K, V> entry, Entry<K, V> entry2) {
            super(entry, entry2);
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        final Entry<K, V> ColorUtilsCompanion(Entry<K, V> entry) {
            return entry.IsEnabledMessageCompanion;
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        final Entry<K, V> FlutterError(Entry<K, V> entry) {
            return entry.ColorUtils;
        }
    }

    public class IteratorWithAdditions extends SupportRemove<K, V> implements Iterator<Map.Entry<K, V>> {
        private Entry<K, V> IsEnabledMessage;
        private boolean IsEnabledMessageCompanion = true;

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            if (this.IsEnabledMessageCompanion) {
                this.IsEnabledMessageCompanion = false;
                this.IsEnabledMessage = SafeIterableMap.this.ColorUtilsCompanion;
            } else {
                Entry<K, V> entry = this.IsEnabledMessage;
                this.IsEnabledMessage = entry != null ? entry.ColorUtils : null;
            }
            return this.IsEnabledMessage;
        }

        public IteratorWithAdditions() {
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.SupportRemove
        final void a_(Entry<K, V> entry) {
            Entry<K, V> entry2 = this.IsEnabledMessage;
            if (entry == entry2) {
                Entry<K, V> entry3 = entry2.IsEnabledMessageCompanion;
                this.IsEnabledMessage = entry3;
                this.IsEnabledMessageCompanion = entry3 == null;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.IsEnabledMessageCompanion) {
                return SafeIterableMap.this.ColorUtilsCompanion != null;
            }
            Entry<K, V> entry = this.IsEnabledMessage;
            return (entry == null || entry.ColorUtils == null) ? false : true;
        }
    }

    public static class Entry<K, V> implements Map.Entry<K, V> {
        Entry<K, V> ColorUtils;
        final K FlutterError;
        final V IsEnabledMessage;
        public Entry<K, V> IsEnabledMessageCompanion;

        Entry(K k, V v) {
            this.FlutterError = k;
            this.IsEnabledMessage = v;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.FlutterError);
            sb.append("=");
            sb.append(this.IsEnabledMessage);
            return sb.toString();
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) obj;
            return this.FlutterError.equals(entry.FlutterError) && this.IsEnabledMessage.equals(entry.IsEnabledMessage);
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.FlutterError.hashCode() ^ this.IsEnabledMessage.hashCode();
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.IsEnabledMessage;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.FlutterError;
        }
    }
}
