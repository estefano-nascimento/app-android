package androidx.content.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class LazyField extends LazyFieldLite {
    final MessageLite IsEnabledMessage;

    @Override // androidx.content.preferences.protobuf.LazyFieldLite
    public int hashCode() {
        return IsEnabledMessageCompanion(this.IsEnabledMessage).hashCode();
    }

    @Override // androidx.content.preferences.protobuf.LazyFieldLite
    public boolean equals(Object obj) {
        return IsEnabledMessageCompanion(this.IsEnabledMessage).equals(obj);
    }

    public String toString() {
        return IsEnabledMessageCompanion(this.IsEnabledMessage).toString();
    }

    static class LazyEntry<K> implements Map.Entry<K, Object> {
        Map.Entry<K, LazyField> ColorUtils;

        /* synthetic */ LazyEntry(Map.Entry entry, byte b) {
            this(entry);
        }

        private LazyEntry(Map.Entry<K, LazyField> entry) {
            this.ColorUtils = entry;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.ColorUtils.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            LazyField value = this.ColorUtils.getValue();
            if (value == null) {
                return null;
            }
            return value.IsEnabledMessageCompanion(value.IsEnabledMessage);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (!(obj instanceof MessageLite)) {
                throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
            }
            return this.ColorUtils.getValue().IsEnabledMessage((MessageLite) obj);
        }
    }

    static class LazyIterator<K> implements Iterator<Map.Entry<K, Object>> {
        private Iterator<Map.Entry<K, Object>> ColorUtilsCompanion;

        @Override // java.util.Iterator
        public /* synthetic */ Object next() {
            Map.Entry<K, Object> next = this.ColorUtilsCompanion.next();
            return next.getValue() instanceof LazyField ? new LazyEntry(next, (byte) 0) : next;
        }

        public LazyIterator(Iterator<Map.Entry<K, Object>> it) {
            this.ColorUtilsCompanion = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.ColorUtilsCompanion.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.ColorUtilsCompanion.remove();
        }
    }
}
