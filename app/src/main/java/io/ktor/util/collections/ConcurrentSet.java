package io.ktor.util.collections;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import io.ktor.http.ContentDisposition;
import io.ktor.http.LinkHeader;
import io.ktor.util.Hash;
import io.ktor.util.InternalAPI;
import io.ktor.util.Lock;
import io.ktor.utils.io.NativeUtilsJvmKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableSet;

/* JADX INFO: loaded from: classes11.dex */
@InternalAPI
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010)\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B'\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ\u001d\u0010\u0016\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0012J\u001a\u0010\u0018\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u000eJ\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001eH\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b!\u0010\u000eJ\u001d\u0010\"\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\"\u0010\u0012J\u001d\u0010#\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b#\u0010\u0012J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010*\u001a\u00020\u00198WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u001b"}, d2 = {"Lio/ktor/util/collections/ConcurrentSet;", "", "Key", "", "Lio/ktor/util/Lock;", "lock", "Lio/ktor/util/collections/ConcurrentMap;", "", "delegate", "<init>", "(Lio/ktor/util/Lock;Lio/ktor/util/collections/ConcurrentMap;)V", "element", "", ProductAction.ACTION_ADD, "(Ljava/lang/Object;)Z", "", "elements", "addAll", "(Ljava/util/Collection;)Z", "clear", "()V", "contains", "containsAll", "other", "equals", "", "hashCode", "()I", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", ProductAction.ACTION_REMOVE, "removeAll", "retainAll", "", "toString", "()Ljava/lang/String;", "Lio/ktor/util/collections/ConcurrentMap;", "Lio/ktor/util/Lock;", "getSize", ContentDisposition.Parameters.Size}, k = 1, mv = {1, 4, 1})
public final class ConcurrentSet<Key> implements Set<Key>, KMutableSet {
    private final ConcurrentMap<Key, Unit> delegate;
    private final Lock lock;

    public ConcurrentSet(Lock lock, ConcurrentMap<Key, Unit> concurrentMap) {
        Intrinsics.checkNotNullParameter(lock, "");
        Intrinsics.checkNotNullParameter(concurrentMap, "");
        this.lock = lock;
        this.delegate = concurrentMap;
        NativeUtilsJvmKt.makeShared(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return getSize();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ConcurrentSet(Lock lock, ConcurrentMap concurrentMap, int i, DefaultConstructorMarker defaultConstructorMarker) {
        lock = (i & 1) != 0 ? new Lock() : lock;
        this(lock, (i & 2) != 0 ? new ConcurrentMap(lock, 0, 2, null) : concurrentMap);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection<? extends Key> elements) {
        boolean z;
        Intrinsics.checkNotNullParameter(elements, "");
        Iterator<? extends Key> it = elements.iterator();
        while (true) {
            while (it.hasNext()) {
                z = add(it.next()) || z;
            }
            return z;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.delegate.clear();
    }

    /* JADX INFO: renamed from: io.ktor.util.collections.ConcurrentSet$iterator$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010'\n\u0002\b\u0004\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR,\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\n0\u00018\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e"}, d2 = {"Lio/ktor/util/collections/ConcurrentSet$iterator$1;", "", "", "hasNext", "()Z", LinkHeader.Rel.Next, "()Ljava/lang/Object;", "", ProductAction.ACTION_REMOVE, "()V", "", "iterator", "Ljava/util/Iterator;", "getIterator", "()Ljava/util/Iterator;"}, k = 1, mv = {1, 4, 1})
    public static final class AnonymousClass1 implements Iterator<Key>, KMutableIterator {
        private final Iterator<Map.Entry<Key, Unit>> iterator;

        AnonymousClass1() {
            this.iterator = ConcurrentSet.this.delegate.iterator$ktor_utils();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.iterator.hasNext();
        }

        @Override // java.util.Iterator
        public final Key next() {
            return this.iterator.next().getKey();
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.iterator.remove();
        }

        public final Iterator<Map.Entry<Key, Unit>> getIterator() {
            return this.iterator;
        }
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator<Key> iterator() {
        return new AnonymousClass1();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object element) {
        if (element == null) {
            return false;
        }
        Intrinsics.checkNotNullParameter(element, "");
        return Intrinsics.areEqual(this.delegate.remove(element), Unit.INSTANCE);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "");
        Collection<? extends Object> collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!remove(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "");
        Iterator<Key> it = iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (!elements.contains(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public final int getSize() {
        return this.delegate.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object element) {
        if (element == null) {
            return false;
        }
        Intrinsics.checkNotNullParameter(element, "");
        return this.delegate.containsKey(element);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "");
        Collection<? extends Object> collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!this.delegate.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.delegate.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Key element) {
        Intrinsics.checkNotNullParameter(element, "");
        Lock lock = this.lock;
        try {
            lock.lock();
            boolean zContainsKey = this.delegate.containsKey(element);
            this.delegate.put(element, Unit.INSTANCE);
            lock.unlock();
            return !zContainsKey;
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    public final String toString() {
        Lock lock = this.lock;
        try {
            lock.lock();
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            int i = 0;
            for (Key key : this) {
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                sb.append(String.valueOf(key));
                if (i != size() - 1) {
                    sb.append(", ");
                }
                i++;
            }
            sb.append("]");
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            return string;
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object other) {
        Lock lock = this.lock;
        try {
            lock.lock();
            boolean z = false;
            if (other != null && (other instanceof Set) && ((Set) other).size() == size()) {
                Iterator<Key> it = iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                    if (!((Set) other).contains(it.next())) {
                        break;
                    }
                }
            }
            return z;
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        Lock lock = this.lock;
        try {
            lock.lock();
            Iterator<Key> it = iterator();
            int iCombine = 7;
            while (it.hasNext()) {
                iCombine = Hash.INSTANCE.combine(Integer.valueOf(it.next().hashCode()), Integer.valueOf(iCombine));
            }
            return iCombine;
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.toArray(this, tArr);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    public ConcurrentSet() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
