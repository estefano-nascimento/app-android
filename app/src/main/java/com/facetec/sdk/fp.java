package com.facetec.sdk;

import android.os.SystemClock;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Random;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class fp<K, V> extends AbstractMap<K, V> implements Serializable {
    private static final Comparator<Comparable> c = new AnonymousClass4();
    private static /* synthetic */ boolean f = true;
    private final Comparator<? super K> a;
    final c<K, V> b;
    int d;
    int e;
    private final boolean g;
    private fp<K, V>.b h;
    private c<K, V> i;
    private fp<K, V>.a j;

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.e;
    }

    /* JADX INFO: renamed from: com.facetec.sdk.fp$4, reason: invalid class name */
    public final class AnonymousClass4 implements Comparator<Comparable> {
        public static int IsEnabledMessage;
        public static int IsEnabledMessageCompanion;

        AnonymousClass4() {
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }

        public static int ColorUtils() {
            int i = IsEnabledMessage;
            int i2 = i % 5905911;
            IsEnabledMessage = i + 1;
            if (i2 != 0) {
                return IsEnabledMessageCompanion;
            }
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            IsEnabledMessageCompanion = iMaxMemory;
            return iMaxMemory;
        }
    }

    public fp() {
        this(c, true);
    }

    public fp(byte b2) {
        this(c, false);
    }

    private fp(Comparator<? super K> comparator, boolean z) {
        this.e = 0;
        this.d = 0;
        this.a = comparator == null ? c : comparator;
        this.g = z;
        this.b = new c<>(z);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        c<K, V> cVarE = e(obj);
        if (cVarE != null) {
            return cVarE.g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return e(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k, V v) {
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        if (v == null && !this.g) {
            throw new NullPointerException("value == null");
        }
        c<K, V> cVarE = e(k, true);
        V v2 = cVarE.g;
        cVarE.g = v;
        return v2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.i = null;
        this.e = 0;
        this.d++;
        c<K, V> cVar = this.b;
        cVar.c = cVar;
        cVar.b = cVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        c<K, V> cVarB = b(obj);
        if (cVarB != null) {
            return cVarB.g;
        }
        return null;
    }

    private c<K, V> e(K k, boolean z) {
        int iCompare;
        c<K, V> cVar;
        Comparator<? super K> comparator = this.a;
        c<K, V> cVar2 = this.i;
        if (cVar2 != null) {
            Comparable comparable = comparator == c ? (Comparable) k : null;
            while (true) {
                if (comparable != null) {
                    iCompare = comparable.compareTo(cVar2.i);
                } else {
                    iCompare = comparator.compare(k, cVar2.i);
                }
                if (iCompare != 0) {
                    c<K, V> cVar3 = iCompare < 0 ? cVar2.d : cVar2.e;
                    if (cVar3 == null) {
                        break;
                    }
                    cVar2 = cVar3;
                } else {
                    return cVar2;
                }
            }
        } else {
            iCompare = 0;
        }
        if (!z) {
            return null;
        }
        c<K, V> cVar4 = this.b;
        if (cVar2 == null) {
            if (comparator == c && !(k instanceof Comparable)) {
                StringBuilder sb = new StringBuilder();
                sb.append(k.getClass().getName());
                sb.append(" is not Comparable");
                throw new ClassCastException(sb.toString());
            }
            cVar = new c<>(this.g, cVar2, k, cVar4, cVar4.c);
            this.i = cVar;
        } else {
            cVar = new c<>(this.g, cVar2, k, cVar4, cVar4.c);
            if (iCompare < 0) {
                cVar2.d = cVar;
            } else {
                cVar2.e = cVar;
            }
            c((c) cVar2, true);
        }
        this.e++;
        this.d++;
        return cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private c<K, V> e(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return e(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    final c<K, V> a(Map.Entry<?, ?> entry) {
        c<K, V> cVarE = e(entry.getKey());
        if (cVarE == null) {
            return null;
        }
        V v = cVarE.g;
        Object value = entry.getValue();
        if (v == value || (v != null && v.equals(value))) {
            return cVarE;
        }
        return null;
    }

    final void d(c<K, V> cVar, boolean z) {
        int i;
        if (z) {
            cVar.c.b = cVar.b;
            cVar.b.c = cVar.c;
        }
        c<K, V> cVar2 = cVar.d;
        c<K, V> cVar3 = cVar.e;
        c<K, V> cVar4 = cVar.a;
        int i2 = 0;
        if (cVar2 != null && cVar3 != null) {
            if (cVar2.j > cVar3.j) {
                c<K, V> cVar5 = cVar2.e;
                while (cVar5 != null) {
                    c<K, V> cVar6 = cVar5;
                    cVar5 = cVar5.e;
                    cVar2 = cVar6;
                }
            } else {
                while (true) {
                    c<K, V> cVar7 = cVar3.d;
                    if (cVar7 == null) {
                        break;
                    } else {
                        cVar3 = cVar7;
                    }
                }
                cVar2 = cVar3;
            }
            d(cVar2, false);
            c<K, V> cVar8 = cVar.d;
            if (cVar8 != null) {
                i = cVar8.j;
                cVar2.d = cVar8;
                cVar8.a = cVar2;
                cVar.d = null;
            } else {
                i = 0;
            }
            c<K, V> cVar9 = cVar.e;
            if (cVar9 != null) {
                i2 = cVar9.j;
                cVar2.e = cVar9;
                cVar9.a = cVar2;
                cVar.e = null;
            }
            cVar2.j = Math.max(i, i2) + 1;
            c(cVar, cVar2);
            return;
        }
        if (cVar2 != null) {
            c(cVar, cVar2);
            cVar.d = null;
        } else if (cVar3 != null) {
            c(cVar, cVar3);
            cVar.e = null;
        } else {
            c(cVar, (c) null);
        }
        c((c) cVar4, false);
        this.e--;
        this.d++;
    }

    final c<K, V> b(Object obj) {
        c<K, V> cVarE = e(obj);
        if (cVarE != null) {
            d(cVarE, true);
        }
        return cVarE;
    }

    private void c(c<K, V> cVar, c<K, V> cVar2) {
        c<K, V> cVar3 = cVar.a;
        cVar.a = null;
        if (cVar2 != null) {
            cVar2.a = cVar3;
        }
        if (cVar3 == null) {
            this.i = cVar2;
            return;
        }
        if (cVar3.d == cVar) {
            cVar3.d = cVar2;
        } else {
            if (!f && cVar3.e != cVar) {
                throw new AssertionError();
            }
            cVar3.e = cVar2;
        }
    }

    private void c(c<K, V> cVar, boolean z) {
        while (cVar != null) {
            c<K, V> cVar2 = cVar.d;
            c<K, V> cVar3 = cVar.e;
            int i = cVar2 != null ? cVar2.j : 0;
            int i2 = cVar3 != null ? cVar3.j : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                c<K, V> cVar4 = cVar3.d;
                c<K, V> cVar5 = cVar3.e;
                int i4 = (cVar4 != null ? cVar4.j : 0) - (cVar5 != null ? cVar5.j : 0);
                if (i4 == -1 || (i4 == 0 && !z)) {
                    c(cVar);
                } else {
                    if (!f && i4 != 1) {
                        throw new AssertionError();
                    }
                    e((c) cVar3);
                    c(cVar);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                c<K, V> cVar6 = cVar2.d;
                c<K, V> cVar7 = cVar2.e;
                int i5 = (cVar6 != null ? cVar6.j : 0) - (cVar7 != null ? cVar7.j : 0);
                if (i5 == 1 || (i5 == 0 && !z)) {
                    e((c) cVar);
                } else {
                    if (!f && i5 != -1) {
                        throw new AssertionError();
                    }
                    c(cVar2);
                    e((c) cVar);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                cVar.j = i + 1;
                if (z) {
                    return;
                }
            } else {
                if (!f && i3 != -1 && i3 != 1) {
                    throw new AssertionError();
                }
                cVar.j = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            cVar = cVar.a;
        }
    }

    private void c(c<K, V> cVar) {
        c<K, V> cVar2 = cVar.d;
        c<K, V> cVar3 = cVar.e;
        c<K, V> cVar4 = cVar3.d;
        c<K, V> cVar5 = cVar3.e;
        cVar.e = cVar4;
        if (cVar4 != null) {
            cVar4.a = cVar;
        }
        c(cVar, cVar3);
        cVar3.d = cVar;
        cVar.a = cVar3;
        cVar.j = Math.max(cVar2 != null ? cVar2.j : 0, cVar4 != null ? cVar4.j : 0) + 1;
        cVar3.j = Math.max(cVar.j, cVar5 != null ? cVar5.j : 0) + 1;
    }

    private void e(c<K, V> cVar) {
        c<K, V> cVar2 = cVar.d;
        c<K, V> cVar3 = cVar.e;
        c<K, V> cVar4 = cVar2.d;
        c<K, V> cVar5 = cVar2.e;
        cVar.d = cVar5;
        if (cVar5 != null) {
            cVar5.a = cVar;
        }
        c(cVar, cVar2);
        cVar2.e = cVar;
        cVar.a = cVar2;
        cVar.j = Math.max(cVar3 != null ? cVar3.j : 0, cVar5 != null ? cVar5.j : 0) + 1;
        cVar2.j = Math.max(cVar.j, cVar4 != null ? cVar4.j : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        fp<K, V>.b bVar = this.h;
        if (bVar != null) {
            return bVar;
        }
        fp<K, V>.b bVar2 = new b();
        this.h = bVar2;
        return bVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        fp<K, V>.a aVar = this.j;
        if (aVar != null) {
            return aVar;
        }
        fp<K, V>.a aVar2 = new a();
        this.j = aVar2;
        return aVar2;
    }

    static final class c<K, V> implements Map.Entry<K, V> {
        public static int f;
        public static int h;
        c<K, V> a;
        c<K, V> b;
        c<K, V> c;
        c<K, V> d;
        c<K, V> e;
        V g;
        final K i;
        int j;
        private boolean k;

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.i;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.g;
        }

        c(boolean z) {
            this.i = null;
            this.k = z;
            this.c = this;
            this.b = this;
        }

        c(boolean z, c<K, V> cVar, K k, c<K, V> cVar2, c<K, V> cVar3) {
            this.a = cVar;
            this.i = k;
            this.k = z;
            this.j = 1;
            this.b = cVar2;
            this.c = cVar3;
            cVar3.b = this;
            cVar2.c = this;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v) {
            if (v == null && !this.k) {
                throw new NullPointerException("value == null");
            }
            V v2 = this.g;
            this.g = v;
            return v2;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k = this.i;
            if (k == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k.equals(entry.getKey())) {
                return false;
            }
            V v = this.g;
            return v == null ? entry.getValue() == null : v.equals(entry.getValue());
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k = this.i;
            int iHashCode = k == null ? 0 : k.hashCode();
            V v = this.g;
            return iHashCode ^ (v != null ? v.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.i);
            sb.append("=");
            sb.append(this.g);
            return sb.toString();
        }

        public static int e() {
            int i = h;
            h = i + 1;
            if (i % 6842201 != 0) {
                return f;
            }
            int iNextInt = new Random().nextInt();
            f = iNextInt;
            return iNextInt;
        }
    }

    abstract class e<T> implements Iterator<T> {
        private c<K, V> a = null;
        private int b;
        private c<K, V> c;

        e() {
            this.c = fp.this.b.b;
            this.b = fp.this.d;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.c != fp.this.b;
        }

        final c<K, V> e() {
            c<K, V> cVar = this.c;
            if (cVar == fp.this.b) {
                throw new NoSuchElementException();
            }
            if (fp.this.d != this.b) {
                throw new ConcurrentModificationException();
            }
            this.c = cVar.b;
            this.a = cVar;
            return cVar;
        }

        @Override // java.util.Iterator
        public final void remove() {
            c<K, V> cVar = this.a;
            if (cVar == null) {
                throw new IllegalStateException();
            }
            fp.this.d(cVar, true);
            this.a = null;
            this.b = fp.this.d;
        }
    }

    final class b extends AbstractSet<Map.Entry<K, V>> {
        public static int d;
        public static int e;

        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return fp.this.e;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new fp<K, V>.e<Map.Entry<K, V>>() { // from class: com.facetec.sdk.fp.b.1
                {
                    fp fpVar = fp.this;
                }

                @Override // java.util.Iterator
                public final /* synthetic */ Object next() {
                    return e();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && fp.this.a((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            c<K, V> cVarA;
            if (!(obj instanceof Map.Entry) || (cVarA = fp.this.a((Map.Entry) obj)) == null) {
                return false;
            }
            fp.this.d(cVarA, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            fp.this.clear();
        }

        public static int e() {
            int i = d;
            d = i + 1;
            if (i % 7764644 != 0) {
                return e;
            }
            int iNextInt = new Random().nextInt(1923462786);
            e = iNextInt;
            return iNextInt;
        }
    }

    final class a extends AbstractSet<K> {
        public static int a;
        public static int b;

        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return fp.this.e;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new fp<K, V>.e<K>() { // from class: com.facetec.sdk.fp.a.2
                {
                    fp fpVar = fp.this;
                }

                @Override // java.util.Iterator
                public final K next() {
                    return e().i;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return fp.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            return fp.this.b(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            fp.this.clear();
        }

        public static int c() {
            int i = b;
            b = i + 1;
            if (i % 8165410 != 0) {
                return a;
            }
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            a = iUptimeMillis;
            return iUptimeMillis;
        }
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Deserialization is unsupported");
    }
}
