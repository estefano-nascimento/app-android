package androidx.content.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class Internal {
    public static final byte[] ColorUtils;
    public static final ByteBuffer ColorUtilsCompanion;
    public static final CodedInputStream FlutterError;
    static final Charset IsEnabledMessage = Charset.forName("UTF-8");
    static final Charset IsEnabledMessageCompanion = Charset.forName("ISO-8859-1");

    public interface BooleanList extends ProtobufList<Boolean> {
    }

    public interface DoubleList extends ProtobufList<Double> {
    }

    public interface EnumLite {
        int FlutterError();
    }

    public interface EnumLiteMap<T extends EnumLite> {
        T IsEnabledMessageCompanion(int i);
    }

    public interface EnumVerifier {
        boolean ColorUtilsCompanion(int i);
    }

    public interface FloatList extends ProtobufList<Float> {
    }

    public interface IntList extends ProtobufList<Integer> {
    }

    public interface LongList extends ProtobufList<Long> {
    }

    public interface ProtobufList<E> extends List<E>, RandomAccess {
        void ColorUtils();

        ProtobufList<E> IsEnabledMessage(int i);

        boolean IsEnabledMessageCompanion();
    }

    public static int ColorUtilsCompanion(boolean z) {
        return z ? 1231 : 1237;
    }

    public static int IsEnabledMessage(long j) {
        return (int) (j ^ (j >>> 32));
    }

    static <T> T IsEnabledMessage(T t) {
        return t;
    }

    private Internal() {
    }

    static {
        byte[] bArr = new byte[0];
        ColorUtils = bArr;
        ColorUtilsCompanion = ByteBuffer.wrap(bArr);
        FlutterError = CodedInputStream.ColorUtilsCompanion(bArr);
    }

    static <T> T FlutterError(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    public static boolean FlutterError(byte[] bArr) {
        return Utf8.IsEnabledMessage(bArr);
    }

    public static byte[] IsEnabledMessageCompanion(String str) {
        return str.getBytes(IsEnabledMessage);
    }

    public static String ColorUtilsCompanion(byte[] bArr) {
        return new String(bArr, IsEnabledMessage);
    }

    public static int IsEnabledMessage(byte[] bArr) {
        int length = bArr.length;
        for (byte b : bArr) {
            length = (length * 31) + b;
        }
        if (length == 0) {
            return 1;
        }
        return length;
    }

    static int IsEnabledMessage(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = i2; i4 < i2 + i3; i4++) {
            i = (i * 31) + bArr[i4];
        }
        return i;
    }

    static Object IsEnabledMessage(Object obj, Object obj2) {
        return ((MessageLite) obj).ICustomTabsCallbackStub().IsEnabledMessage((MessageLite) obj2).ColorUtils();
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static class ListAdapter<F, T> extends AbstractList<T> {
        private final List<F> FlutterError;
        private final Converter<F, T> IsEnabledMessage;

        public interface Converter<F, T> {
            T ColorUtilsCompanion();
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int i) {
            Converter<F, T> converter = this.IsEnabledMessage;
            this.FlutterError.get(i);
            return converter.ColorUtilsCompanion();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.FlutterError.size();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static class MapAdapter<K, V, RealValue> extends AbstractMap<K, V> {
        private final Map<K, RealValue> ColorUtils;
        private final Converter<RealValue, V> FlutterError;

        public interface Converter<A, B> {
            B IsEnabledMessage(A a);

            A IsEnabledMessageCompanion(B b);
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.Internal$MapAdapter$1, reason: invalid class name */
        static final class AnonymousClass1<T> implements Converter<Integer, T> {
            final /* synthetic */ EnumLiteMap ColorUtilsCompanion;
            final /* synthetic */ EnumLite IsEnabledMessageCompanion;

            @Override // androidx.datastore.preferences.protobuf.Internal.MapAdapter.Converter
            public final /* synthetic */ Object IsEnabledMessage(Integer num) {
                EnumLite enumLiteIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(num.intValue());
                return enumLiteIsEnabledMessageCompanion == null ? this.IsEnabledMessageCompanion : enumLiteIsEnabledMessageCompanion;
            }

            @Override // androidx.datastore.preferences.protobuf.Internal.MapAdapter.Converter
            public final /* synthetic */ Integer IsEnabledMessageCompanion(Object obj) {
                return Integer.valueOf(((EnumLite) obj).FlutterError());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object obj) {
            RealValue realvalue = this.ColorUtils.get(obj);
            if (realvalue == null) {
                return null;
            }
            return this.FlutterError.IsEnabledMessage(realvalue);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.util.AbstractMap, java.util.Map
        public V put(K k, V v) {
            RealValue realvaluePut = this.ColorUtils.put(k, this.FlutterError.IsEnabledMessageCompanion(v));
            if (realvaluePut == null) {
                return null;
            }
            return this.FlutterError.IsEnabledMessage(realvaluePut);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            return new SetAdapter(this.ColorUtils.entrySet());
        }

        class SetAdapter extends AbstractSet<Map.Entry<K, V>> {
            private final Set<Map.Entry<K, RealValue>> FlutterError;

            public SetAdapter(Set<Map.Entry<K, RealValue>> set) {
                this.FlutterError = set;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return new IteratorAdapter(this.FlutterError.iterator());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.FlutterError.size();
            }
        }

        class IteratorAdapter implements Iterator<Map.Entry<K, V>> {
            private final Iterator<Map.Entry<K, RealValue>> ColorUtils;

            public IteratorAdapter(Iterator<Map.Entry<K, RealValue>> it) {
                this.ColorUtils = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.ColorUtils.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.ColorUtils.remove();
            }

            @Override // java.util.Iterator
            public /* synthetic */ Object next() {
                return new EntryAdapter(this.ColorUtils.next());
            }
        }

        class EntryAdapter implements Map.Entry<K, V> {
            private final Map.Entry<K, RealValue> IsEnabledMessage;

            public EntryAdapter(Map.Entry<K, RealValue> entry) {
                this.IsEnabledMessage = entry;
            }

            @Override // java.util.Map.Entry
            public K getKey() {
                return this.IsEnabledMessage.getKey();
            }

            @Override // java.util.Map.Entry
            public V getValue() {
                return (V) MapAdapter.this.FlutterError.IsEnabledMessage(this.IsEnabledMessage.getValue());
            }

            @Override // java.util.Map.Entry
            public V setValue(V v) {
                RealValue value = this.IsEnabledMessage.setValue((RealValue) MapAdapter.this.FlutterError.IsEnabledMessageCompanion(v));
                if (value == null) {
                    return null;
                }
                return (V) MapAdapter.this.FlutterError.IsEnabledMessage(value);
            }

            @Override // java.util.Map.Entry
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (obj instanceof Map.Entry) {
                    return getKey().equals(((Map.Entry) obj).getKey()) && getValue().equals(getValue());
                }
                return false;
            }

            @Override // java.util.Map.Entry
            public int hashCode() {
                return this.IsEnabledMessage.hashCode();
            }
        }
    }
}
