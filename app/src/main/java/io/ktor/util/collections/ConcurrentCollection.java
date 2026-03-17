package io.ktor.util.collections;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import io.ktor.http.ContentDisposition;
import io.ktor.util.InternalAPI;
import io.ktor.util.Lock;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableCollection;

/* JADX INFO: loaded from: classes11.dex */
@InternalAPI
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010)\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\b\u0017\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u000bJ\u001d\u0010\u0014\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001a\u0010\u000bJ\u001d\u0010\u001b\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u001b\u0010\u000fJ\u001d\u0010\u001c\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u001c\u0010\u000fR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!"}, d2 = {"Lio/ktor/util/collections/ConcurrentCollection;", "E", "", "delegate", "Lio/ktor/util/Lock;", "lock", "<init>", "(Ljava/util/Collection;Lio/ktor/util/Lock;)V", "element", "", ProductAction.ACTION_ADD, "(Ljava/lang/Object;)Z", "", "elements", "addAll", "(Ljava/util/Collection;)Z", "", "clear", "()V", "contains", "containsAll", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", ProductAction.ACTION_REMOVE, "removeAll", "retainAll", "Ljava/util/Collection;", "Lio/ktor/util/Lock;", "", "getSize", "()I", ContentDisposition.Parameters.Size}, k = 1, mv = {1, 4, 1})
public class ConcurrentCollection<E> implements Collection<E>, KMutableCollection {
    private final Collection<E> delegate;
    private final Lock lock;

    public ConcurrentCollection(Collection<E> collection, Lock lock) {
        Intrinsics.checkNotNullParameter(collection, "");
        Intrinsics.checkNotNullParameter(lock, "");
        this.delegate = collection;
        this.lock = lock;
    }

    @Override // java.util.Collection
    public final int size() {
        return getSize();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return this.delegate.iterator();
    }

    public int getSize() {
        Lock lock = this.lock;
        try {
            lock.lock();
            return this.delegate.size();
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.Collection
    public boolean contains(Object element) {
        Lock lock = this.lock;
        try {
            lock.lock();
            return this.delegate.contains(element);
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "");
        Lock lock = this.lock;
        try {
            lock.lock();
            return this.delegate.containsAll(elements);
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        Lock lock = this.lock;
        try {
            lock.lock();
            return this.delegate.isEmpty();
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.Collection
    public boolean add(E element) {
        Lock lock = this.lock;
        try {
            lock.lock();
            return this.delegate.add(element);
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "");
        Lock lock = this.lock;
        try {
            lock.lock();
            return this.delegate.addAll(elements);
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.Collection
    public void clear() {
        Lock lock = this.lock;
        try {
            lock.lock();
            this.delegate.clear();
            Unit unit = Unit.INSTANCE;
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.Collection
    public boolean remove(Object element) {
        Lock lock = this.lock;
        try {
            lock.lock();
            return this.delegate.remove(element);
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "");
        Lock lock = this.lock;
        try {
            lock.lock();
            return this.delegate.removeAll(elements);
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "");
        Lock lock = this.lock;
        try {
            lock.lock();
            return this.delegate.retainAll(elements);
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.toArray(this, tArr);
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.toArray(this);
    }
}
