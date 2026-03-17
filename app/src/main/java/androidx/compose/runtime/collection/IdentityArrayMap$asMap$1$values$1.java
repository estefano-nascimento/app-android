package androidx.compose.runtime.collection;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.SequencesKt;

/* JADX INFO: Add missing generic type declarations: [Value] */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010(\n\u0002\b\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/runtime/collection/IdentityArrayMap$asMap$1$values$1;", "", "p0", "", "contains", "(Ljava/lang/Object;)Z", "containsAll", "(Ljava/util/Collection;)Z", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class IdentityArrayMap$asMap$1$values$1<Value> implements Collection<Value>, KMappedMarker {
    final /* synthetic */ IdentityArrayMap<Key, Value> IsEnabledMessage;

    IdentityArrayMap$asMap$1$values$1(IdentityArrayMap<Key, Value> identityArrayMap) {
        this.IsEnabledMessage = identityArrayMap;
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return this.IsEnabledMessage.IsEnabledMessageCompanion;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator<Value> iterator() {
        return SequencesKt.sequence(new IdentityArrayMap$asMap$1$values$1$iterator$1(this.IsEnabledMessage, null)).iterator();
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection<? extends Object> p0) {
        Iterator<? extends Object> it = p0.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean contains(Object p0) {
        int i = this.IsEnabledMessage.IsEnabledMessageCompanion;
        for (int i2 = 0; i2 < i; i2++) {
            if (Intrinsics.areEqual(this.IsEnabledMessage.FlutterError[i2], p0)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.IsEnabledMessage.IsEnabledMessageCompanion == 0;
    }

    @Override // java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.toArray(this, tArr);
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate<? super Value> predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection<? extends Value> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean add(Value value) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
