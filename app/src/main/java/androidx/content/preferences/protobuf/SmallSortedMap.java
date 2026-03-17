package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.FieldSet;
import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
class SmallSortedMap<K extends Comparable<K>, V> extends AbstractMap<K, V> {
    volatile SmallSortedMap<K, V>.DescendingEntrySet ColorUtils;
    private boolean ColorUtilsCompanion;
    Map<K, V> FlutterError;
    private volatile SmallSortedMap<K, V>.EntrySet IsEnabledMessage;
    List<SmallSortedMap<K, V>.Entry> IsEnabledMessageCompanion;
    private Map<K, V> ToggleMessage;
    private final int ToggleMessageCompanion;

    /* synthetic */ SmallSortedMap(int i, byte b) {
        this(i);
    }

    static /* synthetic */ void IsEnabledMessage(SmallSortedMap smallSortedMap) {
        if (smallSortedMap.ColorUtilsCompanion) {
            throw new UnsupportedOperationException();
        }
    }

    static <FieldDescriptorType extends FieldSet.FieldDescriptorLite<FieldDescriptorType>> SmallSortedMap<FieldDescriptorType, Object> FlutterError(int i) {
        return (SmallSortedMap<FieldDescriptorType, Object>) new SmallSortedMap<FieldDescriptorType, Object>(i) { // from class: androidx.datastore.preferences.protobuf.SmallSortedMap.1
            {
                byte b = 0;
            }

            @Override // androidx.content.preferences.protobuf.SmallSortedMap, java.util.AbstractMap, java.util.Map
            public final /* synthetic */ Object put(Object obj, Object obj2) {
                return super.put((FieldSet.FieldDescriptorLite) obj, obj2);
            }

            @Override // androidx.content.preferences.protobuf.SmallSortedMap
            public final void IsEnabledMessageCompanion() {
                if (!ColorUtilsCompanion()) {
                    for (int i2 = 0; i2 < this.IsEnabledMessageCompanion.size(); i2++) {
                        SmallSortedMap<K, V>.Entry entry = this.IsEnabledMessageCompanion.get(i2);
                        if (((FieldSet.FieldDescriptorLite) entry.getKey()).ColorUtilsCompanion()) {
                            entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                        }
                    }
                    for (Map.Entry<FieldDescriptorType, Object> entry2 : ColorUtils()) {
                        if (((FieldSet.FieldDescriptorLite) entry2.getKey()).ColorUtilsCompanion()) {
                            entry2.setValue(Collections.unmodifiableList((List) entry2.getValue()));
                        }
                    }
                }
                super.IsEnabledMessageCompanion();
            }
        };
    }

    private SmallSortedMap(int i) {
        this.ToggleMessageCompanion = i;
        this.IsEnabledMessageCompanion = Collections.emptyList();
        this.FlutterError = Collections.emptyMap();
        this.ToggleMessage = Collections.emptyMap();
    }

    public void IsEnabledMessageCompanion() {
        Map<K, V> mapUnmodifiableMap;
        Map<K, V> mapUnmodifiableMap2;
        if (this.ColorUtilsCompanion) {
            return;
        }
        if (this.FlutterError.isEmpty()) {
            mapUnmodifiableMap = Collections.emptyMap();
        } else {
            mapUnmodifiableMap = Collections.unmodifiableMap(this.FlutterError);
        }
        this.FlutterError = mapUnmodifiableMap;
        if (this.ToggleMessage.isEmpty()) {
            mapUnmodifiableMap2 = Collections.emptyMap();
        } else {
            mapUnmodifiableMap2 = Collections.unmodifiableMap(this.ToggleMessage);
        }
        this.ToggleMessage = mapUnmodifiableMap2;
        this.ColorUtilsCompanion = true;
    }

    public final int FlutterError() {
        return this.IsEnabledMessageCompanion.size();
    }

    public final Map.Entry<K, V> ColorUtils(int i) {
        return this.IsEnabledMessageCompanion.get(i);
    }

    public final Iterable<Map.Entry<K, V>> ColorUtils() {
        if (this.FlutterError.isEmpty()) {
            return EmptySet.FlutterError();
        }
        return this.FlutterError.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.IsEnabledMessageCompanion.size() + this.FlutterError.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return IsEnabledMessageCompanion(comparable) >= 0 || this.FlutterError.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(comparable);
        if (iIsEnabledMessageCompanion >= 0) {
            return this.IsEnabledMessageCompanion.get(iIsEnabledMessageCompanion).getValue();
        }
        return this.FlutterError.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
    public final V put(K k, V v) {
        if (!this.ColorUtilsCompanion) {
            int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(k);
            if (iIsEnabledMessageCompanion >= 0) {
                return this.IsEnabledMessageCompanion.get(iIsEnabledMessageCompanion).setValue(v);
            }
            IsEnabledMessage();
            int i = -(iIsEnabledMessageCompanion + 1);
            if (i >= this.ToggleMessageCompanion) {
                return WakelockPlusApiCompanion().put(k, v);
            }
            int size = this.IsEnabledMessageCompanion.size();
            int i2 = this.ToggleMessageCompanion;
            if (size == i2) {
                SmallSortedMap<K, V>.Entry entryRemove = this.IsEnabledMessageCompanion.remove(i2 - 1);
                WakelockPlusApiCompanion().put(entryRemove.IsEnabledMessage, entryRemove.getValue());
            }
            this.IsEnabledMessageCompanion.add(i, new Entry(k, v));
            return null;
        }
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (!this.ColorUtilsCompanion) {
            if (!this.IsEnabledMessageCompanion.isEmpty()) {
                this.IsEnabledMessageCompanion.clear();
            }
            if (this.FlutterError.isEmpty()) {
                return;
            }
            this.FlutterError.clear();
            return;
        }
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        if (!this.ColorUtilsCompanion) {
            Comparable comparable = (Comparable) obj;
            int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(comparable);
            if (iIsEnabledMessageCompanion >= 0) {
                return IsEnabledMessage(iIsEnabledMessageCompanion);
            }
            if (this.FlutterError.isEmpty()) {
                return null;
            }
            return this.FlutterError.remove(comparable);
        }
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V IsEnabledMessage(int i) {
        if (!this.ColorUtilsCompanion) {
            V value = this.IsEnabledMessageCompanion.remove(i).getValue();
            if (!this.FlutterError.isEmpty()) {
                Iterator<Map.Entry<K, V>> it = WakelockPlusApiCompanion().entrySet().iterator();
                this.IsEnabledMessageCompanion.add(new Entry(this, it.next()));
                it.remove();
            }
            return value;
        }
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int IsEnabledMessageCompanion(K r5) {
        /*
            r4 = this;
            java.util.List<androidx.datastore.preferences.protobuf.SmallSortedMap<K, V>$Entry> r0 = r4.IsEnabledMessageCompanion
            int r0 = r0.size()
            int r1 = r0 + (-1)
            if (r1 < 0) goto L20
            java.util.List<androidx.datastore.preferences.protobuf.SmallSortedMap<K, V>$Entry> r2 = r4.IsEnabledMessageCompanion
            java.lang.Object r2 = r2.get(r1)
            androidx.datastore.preferences.protobuf.SmallSortedMap$Entry r2 = (androidx.datastore.preferences.protobuf.SmallSortedMap.Entry) r2
            K extends java.lang.Comparable<K> r2 = r2.IsEnabledMessage
            int r2 = r5.compareTo(r2)
            if (r2 <= 0) goto L1d
        L1a:
            int r0 = r0 + 1
            goto L40
        L1d:
            if (r2 != 0) goto L20
            return r1
        L20:
            r0 = 0
        L21:
            if (r0 > r1) goto L1a
            int r2 = r0 + r1
            int r2 = r2 / 2
            java.util.List<androidx.datastore.preferences.protobuf.SmallSortedMap<K, V>$Entry> r3 = r4.IsEnabledMessageCompanion
            java.lang.Object r3 = r3.get(r2)
            androidx.datastore.preferences.protobuf.SmallSortedMap$Entry r3 = (androidx.datastore.preferences.protobuf.SmallSortedMap.Entry) r3
            K extends java.lang.Comparable<K> r3 = r3.IsEnabledMessage
            int r3 = r5.compareTo(r3)
            if (r3 >= 0) goto L3a
            int r1 = r2 + (-1)
            goto L21
        L3a:
            if (r3 <= 0) goto L3f
            int r0 = r2 + 1
            goto L21
        L3f:
            return r2
        L40:
            int r5 = -r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.content.preferences.protobuf.SmallSortedMap.IsEnabledMessageCompanion(java.lang.Comparable):int");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.IsEnabledMessage == null) {
            this.IsEnabledMessage = new EntrySet(this, (byte) 0);
        }
        return this.IsEnabledMessage;
    }

    private SortedMap<K, V> WakelockPlusApiCompanion() {
        if (!this.ColorUtilsCompanion) {
            if (this.FlutterError.isEmpty() && !(this.FlutterError instanceof TreeMap)) {
                TreeMap treeMap = new TreeMap();
                this.FlutterError = treeMap;
                this.ToggleMessage = treeMap.descendingMap();
            }
            return (SortedMap) this.FlutterError;
        }
        throw new UnsupportedOperationException();
    }

    private void IsEnabledMessage() {
        if (!this.ColorUtilsCompanion) {
            if (!this.IsEnabledMessageCompanion.isEmpty() || (this.IsEnabledMessageCompanion instanceof ArrayList)) {
                return;
            }
            this.IsEnabledMessageCompanion = new ArrayList(this.ToggleMessageCompanion);
            return;
        }
        throw new UnsupportedOperationException();
    }

    class Entry implements Map.Entry<K, V>, Comparable<SmallSortedMap<K, V>.Entry> {
        final K IsEnabledMessage;
        private V IsEnabledMessageCompanion;

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return this.IsEnabledMessage.compareTo(((Entry) obj).IsEnabledMessage);
        }

        Entry(SmallSortedMap smallSortedMap, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        Entry(K k, V v) {
            this.IsEnabledMessage = k;
            this.IsEnabledMessageCompanion = v;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            SmallSortedMap.IsEnabledMessage(SmallSortedMap.this);
            V v2 = this.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = v;
            return v2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k = this.IsEnabledMessage;
            Object key = entry.getKey();
            if (k != null ? k.equals(key) : key == null) {
                V v = this.IsEnabledMessageCompanion;
                Object value = entry.getValue();
                if (v == null) {
                    if (value == null) {
                        return true;
                    }
                } else if (v.equals(value)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.IsEnabledMessage;
            int iHashCode = k == null ? 0 : k.hashCode();
            V v = this.IsEnabledMessageCompanion;
            return iHashCode ^ (v != null ? v.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.IsEnabledMessage);
            sb.append("=");
            sb.append(this.IsEnabledMessageCompanion);
            return sb.toString();
        }

        @Override // java.util.Map.Entry
        public /* bridge */ /* synthetic */ Object getKey() {
            return this.IsEnabledMessage;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.IsEnabledMessageCompanion;
        }
    }

    class EntrySet extends AbstractSet<Map.Entry<K, V>> {
        private EntrySet() {
        }

        /* synthetic */ EntrySet(SmallSortedMap smallSortedMap, byte b) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public /* synthetic */ boolean add(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (contains(entry)) {
                return false;
            }
            SmallSortedMap.this.put((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new EntryIterator(SmallSortedMap.this, (byte) 0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return SmallSortedMap.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            V v = SmallSortedMap.this.get(entry.getKey());
            Object value = entry.getValue();
            return v == value || (v != null && v.equals(value));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            SmallSortedMap.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            SmallSortedMap.this.clear();
        }
    }

    class DescendingEntrySet extends SmallSortedMap<K, V>.EntrySet {
        private DescendingEntrySet() {
            super(SmallSortedMap.this, (byte) 0);
        }

        /* synthetic */ DescendingEntrySet(SmallSortedMap smallSortedMap, byte b) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.SmallSortedMap.EntrySet, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new DescendingEntryIterator(SmallSortedMap.this, (byte) 0);
        }
    }

    class EntryIterator implements Iterator<Map.Entry<K, V>> {
        private boolean FlutterError;
        private int IsEnabledMessage;
        private Iterator<Map.Entry<K, V>> IsEnabledMessageCompanion;

        private EntryIterator() {
            this.IsEnabledMessage = -1;
        }

        /* synthetic */ EntryIterator(SmallSortedMap smallSortedMap, byte b) {
            this();
        }

        @Override // java.util.Iterator
        public /* synthetic */ Object next() {
            this.FlutterError = true;
            int i = this.IsEnabledMessage + 1;
            this.IsEnabledMessage = i;
            if (i < SmallSortedMap.this.IsEnabledMessageCompanion.size()) {
                return (Map.Entry) SmallSortedMap.this.IsEnabledMessageCompanion.get(this.IsEnabledMessage);
            }
            return IsEnabledMessageCompanion().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.IsEnabledMessage + 1 >= SmallSortedMap.this.IsEnabledMessageCompanion.size()) {
                return !SmallSortedMap.this.FlutterError.isEmpty() && IsEnabledMessageCompanion().hasNext();
            }
            return true;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.FlutterError) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.FlutterError = false;
            SmallSortedMap.IsEnabledMessage(SmallSortedMap.this);
            if (this.IsEnabledMessage < SmallSortedMap.this.IsEnabledMessageCompanion.size()) {
                SmallSortedMap smallSortedMap = SmallSortedMap.this;
                int i = this.IsEnabledMessage;
                this.IsEnabledMessage = i - 1;
                smallSortedMap.IsEnabledMessage(i);
                return;
            }
            IsEnabledMessageCompanion().remove();
        }

        private Iterator<Map.Entry<K, V>> IsEnabledMessageCompanion() {
            if (this.IsEnabledMessageCompanion == null) {
                this.IsEnabledMessageCompanion = SmallSortedMap.this.FlutterError.entrySet().iterator();
            }
            return this.IsEnabledMessageCompanion;
        }
    }

    class DescendingEntryIterator implements Iterator<Map.Entry<K, V>> {
        private Iterator<Map.Entry<K, V>> ColorUtils;
        private int IsEnabledMessageCompanion;

        private DescendingEntryIterator() {
            this.IsEnabledMessageCompanion = SmallSortedMap.this.IsEnabledMessageCompanion.size();
        }

        /* synthetic */ DescendingEntryIterator(SmallSortedMap smallSortedMap, byte b) {
            this();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i = this.IsEnabledMessageCompanion;
            return (i > 0 && i <= SmallSortedMap.this.IsEnabledMessageCompanion.size()) || FlutterError().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private Iterator<Map.Entry<K, V>> FlutterError() {
            if (this.ColorUtils == null) {
                this.ColorUtils = SmallSortedMap.this.ToggleMessage.entrySet().iterator();
            }
            return this.ColorUtils;
        }

        @Override // java.util.Iterator
        public /* synthetic */ Object next() {
            if (!FlutterError().hasNext()) {
                List list = SmallSortedMap.this.IsEnabledMessageCompanion;
                int i = this.IsEnabledMessageCompanion - 1;
                this.IsEnabledMessageCompanion = i;
                return (Map.Entry) list.get(i);
            }
            return FlutterError().next();
        }
    }

    static class EmptySet {
        private static final Iterator<Object> ColorUtils = new Iterator<Object>() { // from class: androidx.datastore.preferences.protobuf.SmallSortedMap.EmptySet.1
            @Override // java.util.Iterator
            public final boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public final Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public final void remove() {
                throw new UnsupportedOperationException();
            }
        };
        private static final Iterable<Object> IsEnabledMessageCompanion = new Iterable<Object>() { // from class: androidx.datastore.preferences.protobuf.SmallSortedMap.EmptySet.2
            @Override // java.lang.Iterable
            public final Iterator<Object> iterator() {
                return EmptySet.ColorUtils;
            }
        };

        private EmptySet() {
        }

        static <T> Iterable<T> FlutterError() {
            return (Iterable<T>) IsEnabledMessageCompanion;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SmallSortedMap)) {
            return super.equals(obj);
        }
        SmallSortedMap smallSortedMap = (SmallSortedMap) obj;
        int size = size();
        if (size != smallSortedMap.size()) {
            return false;
        }
        int size2 = this.IsEnabledMessageCompanion.size();
        if (size2 != smallSortedMap.IsEnabledMessageCompanion.size()) {
            return entrySet().equals(smallSortedMap.entrySet());
        }
        for (int i = 0; i < size2; i++) {
            if (!this.IsEnabledMessageCompanion.get(i).equals(smallSortedMap.IsEnabledMessageCompanion.get(i))) {
                return false;
            }
        }
        if (size2 != size) {
            return this.FlutterError.equals(smallSortedMap.FlutterError);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int size = this.IsEnabledMessageCompanion.size();
        int iHashCode = 0;
        for (int i = 0; i < size; i++) {
            iHashCode += this.IsEnabledMessageCompanion.get(i).hashCode();
        }
        return this.FlutterError.size() > 0 ? iHashCode + this.FlutterError.hashCode() : iHashCode;
    }

    public final boolean ColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
